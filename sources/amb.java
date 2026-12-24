// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class amb extends FrameLayout implements h0c {
    public boolean E;
    private Path F;
    public Paint G;
    public final k0c a;
    public final ad0 b;
    public final mf0 c;
    public final xxa d;
    public final xxa e;
    public final yi2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public amb(Context context, k0c k0cVar) {
        super(context);
        ad0 ad0Var = new ad0((k0c) null);
        this.b = ad0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = k0cVar;
        ad0Var.r = bm.M(40.0f);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var);
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        xxaVar.setTypeface(bm.o());
        xxaVar.setTextSize(16);
        int i = p0c.d5;
        r1c.W(xxaVar, i, k0cVar);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        xw7.i(xxaVar);
        addView(xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.e = xxaVar2;
        xxaVar2.setTextSize(14);
        r1c.W(xxaVar2, i, k0cVar);
        xxaVar2.setGravity(wi6.a0 ? 5 : 3);
        xw7.i(xxaVar2);
        addView(xxaVar2);
        yi2 yi2Var = new yi2(21, k0cVar, context);
        this.f = yi2Var;
        int i2 = p0c.v5;
        int i3 = p0c.d7;
        yi2Var.b(i2, i3, p0c.w5);
        yi2Var.setDrawUnchecked(true);
        yi2Var.setDrawBackgroundAsArc(10);
        addView(yi2Var);
        yi2Var.a(false, false);
        yi2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(bm.M(20.0f));
        r1c.O(radioButton, i3, p0c.y5, k0cVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        xxa xxaVar = this.e;
        xxa xxaVar2 = this.d;
        if (charSequence == null) {
            xxaVar2.setTranslationY(0.0f);
            xxaVar.setVisibility(8);
        } else {
            xxaVar2.setTranslationY(bm.M(-9.0f));
            xxaVar.setTranslationY(bm.M(12.0f));
            xxaVar.l(charSequence, false);
            xxaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        ad0 ad0Var = this.b;
        ad0Var.p(chat);
        int M = bm.M(bf2.c0(chat) ? 12.0f : 20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(chat, ad0Var);
        String str = chat.title;
        xxa xxaVar = this.d;
        xxaVar.l(o40.f(xxaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = bf2.V(chat);
            if (i >= 1) {
                H = wi6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = wi6.M0(V ? 2131751346 : 2131754872, null);
            }
        } else {
            H = (!bf2.T(chat) || chat.megagroup) ? i >= 1 ? wi6.H(',', "Members", i - 1) : chat.has_geo ? wi6.M0(2131748311, null) : !bf2.t0(chat) ? wi6.M0(2131748310, null).toLowerCase() : wi6.M0(2131748307, null).toLowerCase() : i >= 1 ? wi6.H(',', "Subscribers", i - 1) : !bf2.t0(chat) ? wi6.M0(2131752290, null).toLowerCase() : wi6.M0(2131752279, null).toLowerCase();
        }
        setSubtitle(H);
        r1c.W(this.e, zArr[0] ? p0c.h5 : p0c.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        yi2 yi2Var = this.f;
        if (!z) {
            yi2Var.animate().cancel();
            yi2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(yi2Var.getAlpha() - f) > 0.1d) {
            yi2Var.animate().cancel();
            yi2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.f;
        if (yi2Var.getVisibility() == 0) {
            yi2Var.a(z, z2);
        }
        RadioButton radioButton = this.h;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, z2);
        }
    }

    public final void d(boolean z, boolean z2) {
        this.r = z;
        if (z2 != this.s) {
            this.s = z2;
            f();
        }
        if (!this.s) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
        }
        setWillNotDraw(!this.E && (this.s || !this.r));
    }

    public final void e(int i, int i2, TLRPC.User user) {
        k0c k0cVar = this.a;
        xxa xxaVar = this.d;
        xxa xxaVar2 = this.e;
        ad0 ad0Var = this.b;
        if (i == 4) {
            xxaVar.l(wi6.M0(2131744006, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(xxaVar2, wi6.a0(null, null, 2131744002, moc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(wi6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(wi6.M0(2131744007, null)));
            }
            r1c.W(xxaVar2, p0c.h5, k0cVar);
            ad0Var.f(7);
            ad0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            xxaVar.l(wi6.M0(2131744008, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(xxaVar2, wi6.a0(null, null, 2131744002, moc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(wi6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(wi6.M0(2131744007, null)));
            }
            r1c.W(xxaVar2, p0c.h5, k0cVar);
            ad0Var.f(4);
            ad0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            xxaVar.l(wi6.M0(2131744010, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(xxaVar2, moc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(wi6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(wi6.M0(2131744009, null)));
            }
            r1c.W(xxaVar2, p0c.h5, k0cVar);
            ad0Var.f(15);
            ad0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            xxaVar.l(wi6.M0(2131743998, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(o40.f(xxaVar2, moc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(wi6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(wi6.M0(2131743997, null)));
            }
            r1c.W(xxaVar2, p0c.h5, k0cVar);
            ad0Var.f(6);
            ad0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        mf0 mf0Var = this.c;
        mf0Var.setImageDrawable(ad0Var);
        mf0Var.setRoundRadius(bm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (wi6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(o6f.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = wi6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        float f4 = 20.0f;
        if (z2) {
            f = 20.0f;
        } else {
            f = this.s ? 105 : 68;
        }
        if (z2) {
            f2 = this.s ? 105 : 68;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(o6f.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = wi6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(o6f.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(o6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(o6f.d(22, 22.0f, (wi6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        gp2 gp2Var = new gp2(2, drawable);
        drawable.setBounds(0, bm.M(1.0f), bm.M(11.0f), bm.M(12.0f));
        spannableString.setSpan(gp2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.E) {
            int u0 = p0c.u0(p0c.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (wi6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(bm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.F;
        if (path == null || (paint = this.G) == null || this.s || !this.r || !this.w) {
            return;
        }
        canvas2.drawPath(path, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002b A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        RadioButton radioButton;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        boolean z2 = false;
        yi2 yi2Var = this.f;
        if (yi2Var != null) {
            try {
                if (yi2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? yi2Var.a.q : radioButton.f);
                        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        z = false;
        radioButton = this.h;
        if (radioButton != null) {
            z2 = true;
        }
        if (z) {
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(!z ? yi2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = wi6.a0 ? bm.M(31.0f) : getMeasuredWidth() - bm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = wi6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - bm.M(6.0f));
        this.F.lineTo((f * bm.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + bm.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(bm.O(1.86f));
        this.G.setColor(p0c.p1(0.3f, p0c.u0(p0c.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        xxa xxaVar = this.d;
        if (z) {
            xxaVar.setTypeface(bm.o());
            xxaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            xxaVar.setTypeface(bm.o());
            xxaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            xxaVar.setTypeface(null);
            xxaVar.setTranslationX((-bm.M(52.0f)) * (wi6.a0 ? -1 : 1));
            xxaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? p0c.fk : p0c.v5, p0c.d7, p0c.w5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        ad0 ad0Var = this.b;
        ad0Var.q(user);
        int M = bm.M(20.0f);
        mf0 mf0Var = this.c;
        mf0Var.setRoundRadius(M);
        mf0Var.g(user, ad0Var);
        String r = moc.r(user);
        xxa xxaVar = this.d;
        xxaVar.l(o40.f(xxaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        k0c k0cVar = this.a;
        xxa xxaVar2 = this.e;
        if (z) {
            setSubtitle(wi6.M0(2131742822, null));
            r1c.W(xxaVar2, p0c.l5, k0cVar);
        } else {
            setSubtitle(wi6.d0(znc.t0, user, zArr, null));
            r1c.W(xxaVar2, zArr[0] ? p0c.h5 : p0c.l5, k0cVar);
        }
        int i = this.s ? 0 : 8;
        yi2 yi2Var = this.f;
        yi2Var.setVisibility(i);
        yi2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(p0c.p1(0.3f, p0c.u0(p0c.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
