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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ehb extends FrameLayout implements evb {
    public boolean E;
    private Path F;
    public Paint G;
    public final hvb a;
    public final pc0 b;
    public final bf0 c;
    public final gta d;
    public final gta e;
    public final di2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public ehb(Context context, hvb hvbVar) {
        super(context);
        pc0 pc0Var = new pc0((hvb) null);
        this.b = pc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = hvbVar;
        pc0Var.r = pl.M(40.0f);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(20.0f));
        addView(bf0Var);
        gta gtaVar = new gta(context);
        this.d = gtaVar;
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(16);
        int i = lvb.j5;
        jwb.W(gtaVar, i, hvbVar);
        gtaVar.setGravity(ag6.a0 ? 5 : 3);
        rt7.i(gtaVar);
        addView(gtaVar);
        gta gtaVar2 = new gta(context);
        this.e = gtaVar2;
        gtaVar2.setTextSize(14);
        jwb.W(gtaVar2, i, hvbVar);
        gtaVar2.setGravity(ag6.a0 ? 5 : 3);
        rt7.i(gtaVar2);
        addView(gtaVar2);
        di2 di2Var = new di2(21, hvbVar, context);
        this.f = di2Var;
        int i2 = lvb.B5;
        int i3 = lvb.j7;
        di2Var.b(i2, i3, lvb.C5);
        di2Var.setDrawUnchecked(true);
        di2Var.setDrawBackgroundAsArc(10);
        addView(di2Var);
        di2Var.a(false, false);
        di2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(pl.M(20.0f));
        jwb.O(radioButton, i3, lvb.E5, hvbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        gta gtaVar = this.e;
        gta gtaVar2 = this.d;
        if (charSequence == null) {
            gtaVar2.setTranslationY(0.0f);
            gtaVar.setVisibility(8);
        } else {
            gtaVar2.setTranslationY(pl.M(-9.0f));
            gtaVar.setTranslationY(pl.M(12.0f));
            gtaVar.l(charSequence, false);
            gtaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        pc0 pc0Var = this.b;
        pc0Var.p(chat);
        int M = pl.M(ne2.c0(chat) ? 12.0f : 20.0f);
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M);
        bf0Var.g(chat, pc0Var);
        String str = chat.title;
        gta gtaVar = this.d;
        gtaVar.l(a10.f(gtaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = ne2.V(chat);
            if (i >= 1) {
                H = ag6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = ag6.M0(V ? 2131751347 : 2131754872, null);
            }
        } else {
            H = (!ne2.T(chat) || chat.megagroup) ? i >= 1 ? ag6.H(',', "Members", i - 1) : chat.has_geo ? ag6.M0(2131748385, null) : !ne2.t0(chat) ? ag6.M0(2131748384, null).toLowerCase() : ag6.M0(2131748381, null).toLowerCase() : i >= 1 ? ag6.H(',', "Subscribers", i - 1) : !ne2.t0(chat) ? ag6.M0(2131752291, null).toLowerCase() : ag6.M0(2131752280, null).toLowerCase();
        }
        setSubtitle(H);
        jwb.W(this.e, zArr[0] ? lvb.n5 : lvb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        di2 di2Var = this.f;
        if (!z) {
            di2Var.animate().cancel();
            di2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(di2Var.getAlpha() - f) > 0.1d) {
            di2Var.animate().cancel();
            di2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.f;
        if (di2Var.getVisibility() == 0) {
            di2Var.a(z, z2);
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
        hvb hvbVar = this.a;
        gta gtaVar = this.d;
        gta gtaVar2 = this.e;
        pc0 pc0Var = this.b;
        if (i == 4) {
            gtaVar.l(ag6.M0(2131744123, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, ag6.a0(null, null, 2131744119, bjc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744124, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(7);
            pc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            gtaVar.l(ag6.M0(2131744125, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, ag6.a0(null, null, 2131744119, bjc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744124, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(4);
            pc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            gtaVar.l(ag6.M0(2131744127, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, bjc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744126, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(15);
            pc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            gtaVar.l(ag6.M0(2131744115, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(a10.f(gtaVar2, bjc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ag6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ag6.M0(2131744114, null)));
            }
            jwb.W(gtaVar2, lvb.n5, hvbVar);
            pc0Var.f(6);
            pc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        bf0 bf0Var = this.c;
        bf0Var.setImageDrawable(pc0Var);
        bf0Var.setRoundRadius(pl.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (ag6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(j0f.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = ag6.a0;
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
        this.d.setLayoutParams(j0f.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = ag6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(j0f.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(j0f.d(24, 24.0f, (ag6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(j0f.d(22, 22.0f, (ag6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        no2 no2Var = new no2(2, drawable);
        drawable.setBounds(0, pl.M(1.0f), pl.M(11.0f), pl.M(12.0f));
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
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
            int v0 = lvb.v0(lvb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (ag6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(pl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        di2 di2Var = this.f;
        if (di2Var != null) {
            try {
                if (di2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? di2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? di2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = ag6.a0 ? pl.M(31.0f) : getMeasuredWidth() - pl.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = ag6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - pl.M(6.0f));
        this.F.lineTo((f * pl.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + pl.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(pl.O(1.86f));
        this.G.setColor(lvb.p1(0.3f, lvb.v0(lvb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        gta gtaVar = this.d;
        if (z) {
            gtaVar.setTypeface(pl.o());
            gtaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            gtaVar.setTypeface(pl.o());
            gtaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            gtaVar.setTypeface(null);
            gtaVar.setTranslationX((-pl.M(52.0f)) * (ag6.a0 ? -1 : 1));
            gtaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? lvb.nk : lvb.B5, lvb.j7, lvb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        pc0 pc0Var = this.b;
        pc0Var.q(user);
        int M = pl.M(20.0f);
        bf0 bf0Var = this.c;
        bf0Var.setRoundRadius(M);
        bf0Var.g(user, pc0Var);
        String r = bjc.r(user);
        gta gtaVar = this.d;
        gtaVar.l(a10.f(gtaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        hvb hvbVar = this.a;
        gta gtaVar2 = this.e;
        if (z) {
            setSubtitle(ag6.M0(2131742942, null));
            jwb.W(gtaVar2, lvb.r5, hvbVar);
        } else {
            setSubtitle(ag6.d0(nic.t0, user, zArr, null));
            jwb.W(gtaVar2, zArr[0] ? lvb.n5 : lvb.r5, hvbVar);
        }
        int i = this.s ? 0 : 8;
        di2 di2Var = this.f;
        di2Var.setVisibility(i);
        di2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // evb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(lvb.p1(0.3f, lvb.v0(lvb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
