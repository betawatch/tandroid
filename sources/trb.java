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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class trb extends FrameLayout implements c6c {
    public boolean H;
    private Path I;
    public Paint J;
    public final f6c a;
    public final ld0 b;
    public final xf0 c;
    public final t3b d;
    public final t3b e;
    public final ck2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public trb(Context context, f6c f6cVar) {
        super(context);
        ld0 ld0Var = new ld0((f6c) null);
        this.b = ld0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = f6cVar;
        ld0Var.r = cm.M(40.0f);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(20.0f));
        addView(xf0Var);
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        t3bVar.setTypeface(cm.o());
        t3bVar.setTextSize(16);
        int i = j6c.d5;
        m7c.W(t3bVar, i, f6cVar);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        v18.i(t3bVar);
        addView(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.e = t3bVar2;
        t3bVar2.setTextSize(14);
        m7c.W(t3bVar2, i, f6cVar);
        t3bVar2.setGravity(on6.a0 ? 5 : 3);
        v18.i(t3bVar2);
        addView(t3bVar2);
        ck2 ck2Var = new ck2(21, f6cVar, context);
        this.f = ck2Var;
        int i2 = j6c.v5;
        int i3 = j6c.d7;
        ck2Var.b(i2, i3, j6c.w5);
        ck2Var.setDrawUnchecked(true);
        ck2Var.setDrawBackgroundAsArc(10);
        addView(ck2Var);
        ck2Var.a(false, false);
        ck2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(cm.M(20.0f));
        m7c.O(radioButton, i3, j6c.y5, f6cVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        t3b t3bVar = this.e;
        t3b t3bVar2 = this.d;
        if (charSequence == null) {
            t3bVar2.setTranslationY(0.0f);
            t3bVar.setVisibility(8);
        } else {
            t3bVar2.setTranslationY(cm.M(-9.0f));
            t3bVar.setTranslationY(cm.M(12.0f));
            t3bVar.l(charSequence, false);
            t3bVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        ld0 ld0Var = this.b;
        ld0Var.p(chat);
        int M = cm.M(dg2.c0(chat) ? 12.0f : 20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(chat, ld0Var);
        String str = chat.title;
        t3b t3bVar = this.d;
        t3bVar.l(y40.f(t3bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = dg2.V(chat);
            if (i >= 1) {
                H = on6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = on6.M0(V ? 2131751349 : 2131754872, null);
            }
        } else {
            H = (!dg2.T(chat) || chat.megagroup) ? i >= 1 ? on6.H(',', "Members", i - 1) : chat.has_geo ? on6.M0(2131748324, null) : !dg2.t0(chat) ? on6.M0(2131748323, null).toLowerCase() : on6.M0(2131748320, null).toLowerCase() : i >= 1 ? on6.H(',', "Subscribers", i - 1) : !dg2.t0(chat) ? on6.M0(2131752293, null).toLowerCase() : on6.M0(2131752282, null).toLowerCase();
        }
        setSubtitle(H);
        m7c.W(this.e, zArr[0] ? j6c.h5 : j6c.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ck2 ck2Var = this.f;
        if (!z) {
            ck2Var.animate().cancel();
            ck2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(ck2Var.getAlpha() - f) > 0.1d) {
            ck2Var.animate().cancel();
            ck2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.f;
        if (ck2Var.getVisibility() == 0) {
            ck2Var.a(z, z2);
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
        setWillNotDraw(!this.H && (this.s || !this.r));
    }

    public final void e(int i, int i2, TLRPC.User user) {
        f6c f6cVar = this.a;
        t3b t3bVar = this.d;
        t3b t3bVar2 = this.e;
        ld0 ld0Var = this.b;
        if (i == 4) {
            t3bVar.l(on6.M0(2131744049, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, on6.a0(null, null, 2131744045, muc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744050, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(7);
            ld0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            t3bVar.l(on6.M0(2131744051, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, on6.a0(null, null, 2131744045, muc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744050, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(4);
            ld0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            t3bVar.l(on6.M0(2131744053, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, muc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744052, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(15);
            ld0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            t3bVar.l(on6.M0(2131744041, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y40.f(t3bVar2, muc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(on6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(on6.M0(2131744040, null)));
            }
            m7c.W(t3bVar2, j6c.h5, f6cVar);
            ld0Var.f(6);
            ld0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        xf0 xf0Var = this.c;
        xf0Var.setImageDrawable(ld0Var);
        xf0Var.setRoundRadius(cm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (on6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(zdf.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = on6.a0;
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
        this.d.setLayoutParams(zdf.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = on6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(zdf.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(zdf.d(24, 24.0f, (on6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(zdf.d(22, 22.0f, (on6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        mq2 mq2Var = new mq2(2, drawable);
        drawable.setBounds(0, cm.M(1.0f), cm.M(11.0f), cm.M(12.0f));
        spannableString.setSpan(mq2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.H) {
            int u0 = j6c.u0(j6c.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (on6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - cm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(cm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.I;
        if (path == null || (paint = this.J) == null || this.s || !this.r || !this.w) {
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
        ck2 ck2Var = this.f;
        if (ck2Var != null) {
            try {
                if (ck2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? ck2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? ck2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        float M = on6.a0 ? cm.M(31.0f) : getMeasuredWidth() - cm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = on6.a0 ? -1.0f : 1.0f;
        this.I.moveTo(M, measuredHeight - cm.M(6.0f));
        this.I.lineTo((f * cm.M(6.0f)) + M, measuredHeight);
        this.I.lineTo(M, measuredHeight + cm.M(6.0f));
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.J.setStrokeCap(Paint.Cap.ROUND);
        }
        this.J.setStrokeWidth(cm.O(1.86f));
        this.J.setColor(j6c.p1(0.3f, j6c.u0(j6c.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        t3b t3bVar = this.d;
        if (z) {
            t3bVar.setTypeface(cm.o());
            t3bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            t3bVar.setTypeface(cm.o());
            t3bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            t3bVar.setTypeface(null);
            t3bVar.setTranslationX((-cm.M(52.0f)) * (on6.a0 ? -1 : 1));
            t3bVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? j6c.fk : j6c.v5, j6c.d7, j6c.w5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        ld0 ld0Var = this.b;
        ld0Var.q(user);
        int M = cm.M(20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(user, ld0Var);
        String r = muc.r(user);
        t3b t3bVar = this.d;
        t3bVar.l(y40.f(t3bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        f6c f6cVar = this.a;
        t3b t3bVar2 = this.e;
        if (z) {
            setSubtitle(on6.M0(2131742867, null));
            m7c.W(t3bVar2, j6c.l5, f6cVar);
        } else {
            setSubtitle(on6.d0(ztc.w0, user, zArr, null));
            m7c.W(t3bVar2, zArr[0] ? j6c.h5 : j6c.l5, f6cVar);
        }
        int i = this.s ? 0 : 8;
        ck2 ck2Var = this.f;
        ck2Var.setVisibility(i);
        ck2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(j6c.p1(0.3f, j6c.u0(j6c.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
