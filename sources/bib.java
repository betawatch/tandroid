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
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bib extends FrameLayout implements tie {
    public boolean H;
    private Path I;
    public Paint J;
    public final wie a;
    public final sd0 b;
    public final cg0 c;
    public final hua d;
    public final hua e;
    public final ji2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public bib(Context context, wie wieVar) {
        super(context);
        sd0 sd0Var = new sd0((wie) null);
        this.b = sd0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = wieVar;
        sd0Var.r = nm.M(40.0f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var);
        hua huaVar = new hua(context);
        this.d = huaVar;
        huaVar.setTypeface(nm.o());
        huaVar.setTextSize(16);
        int i = aje.d5;
        cke.W(huaVar, i, wieVar);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        yv7.i(huaVar);
        addView(huaVar);
        hua huaVar2 = new hua(context);
        this.e = huaVar2;
        huaVar2.setTextSize(14);
        cke.W(huaVar2, i, wieVar);
        huaVar2.setGravity(ki6.a0 ? 5 : 3);
        yv7.i(huaVar2);
        addView(huaVar2);
        ji2 ji2Var = new ji2(21, wieVar, context);
        this.f = ji2Var;
        int i2 = aje.v5;
        int i3 = aje.d7;
        ji2Var.b(i2, i3, aje.w5);
        ji2Var.setDrawUnchecked(true);
        ji2Var.setDrawBackgroundAsArc(10);
        addView(ji2Var);
        ji2Var.a(false, false);
        ji2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(nm.M(20.0f));
        cke.O(radioButton, i3, aje.y5, wieVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        hua huaVar = this.e;
        hua huaVar2 = this.d;
        if (charSequence == null) {
            huaVar2.setTranslationY(0.0f);
            huaVar.setVisibility(8);
        } else {
            huaVar2.setTranslationY(nm.M(-9.0f));
            huaVar.setTranslationY(nm.M(12.0f));
            huaVar.l(charSequence, false);
            huaVar.setVisibility(0);
        }
    }

    public final void a(int i, tub tubVar) {
        String H;
        this.y = tubVar == null ? 0L : -tubVar.id;
        sd0 sd0Var = this.b;
        sd0Var.o(tubVar);
        int M = nm.M(pe2.c0(tubVar) ? 12.0f : 20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(tubVar, sd0Var);
        String str = tubVar.title;
        hua huaVar = this.d;
        huaVar.l(h50.f(huaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = tubVar.participants_count;
            }
            boolean V = pe2.V(tubVar);
            if (i >= 1) {
                H = ki6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = ki6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!pe2.T(tubVar) || tubVar.megagroup) ? i >= 1 ? ki6.H(',', "Members", i - 1) : tubVar.has_geo ? ki6.M0(2131748281, null) : !pe2.t0(tubVar) ? ki6.M0(2131748280, null).toLowerCase() : ki6.M0(2131748277, null).toLowerCase() : i >= 1 ? ki6.H(',', "Subscribers", i - 1) : !pe2.t0(tubVar) ? ki6.M0(2131752258, null).toLowerCase() : ki6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        cke.W(this.e, zArr[0] ? aje.h5 : aje.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ji2 ji2Var = this.f;
        if (!z) {
            ji2Var.animate().cancel();
            ji2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(ji2Var.getAlpha() - f) > 0.1d) {
            ji2Var.animate().cancel();
            ji2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.f;
        if (ji2Var.getVisibility() == 0) {
            ji2Var.a(z, z2);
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

    public final void e(int i, int i2, qzc qzcVar) {
        wie wieVar = this.a;
        hua huaVar = this.d;
        hua huaVar2 = this.e;
        sd0 sd0Var = this.b;
        if (i == 4) {
            huaVar.l(ki6.M0(2131743978, null), false);
            if (i2 == 1 && qzcVar != null) {
                setSubtitle(g(h50.f(huaVar2, ki6.a0(null, null, 2131743974, n6f.r(qzcVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ki6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ki6.M0(2131743979, null)));
            }
            cke.W(huaVar2, aje.h5, wieVar);
            sd0Var.f(7);
            sd0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            huaVar.l(ki6.M0(2131743980, null), false);
            if (i2 == 1 && qzcVar != null) {
                setSubtitle(g(h50.f(huaVar2, ki6.a0(null, null, 2131743974, n6f.r(qzcVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ki6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ki6.M0(2131743979, null)));
            }
            cke.W(huaVar2, aje.h5, wieVar);
            sd0Var.f(4);
            sd0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            huaVar.l(ki6.M0(2131743982, null), false);
            if (i2 == 1 && qzcVar != null) {
                setSubtitle(g(h50.f(huaVar2, n6f.r(qzcVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ki6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ki6.M0(2131743981, null)));
            }
            cke.W(huaVar2, aje.h5, wieVar);
            sd0Var.f(15);
            sd0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            huaVar.l(ki6.M0(2131743970, null), false);
            if (i2 == 1 && qzcVar != null) {
                setSubtitle(g(h50.f(huaVar2, n6f.r(qzcVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ki6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ki6.M0(2131743969, null)));
            }
            cke.W(huaVar2, aje.h5, wieVar);
            sd0Var.f(6);
            sd0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        cg0 cg0Var = this.c;
        cg0Var.setImageDrawable(sd0Var);
        cg0Var.setRoundRadius(nm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (ki6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(nqh.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = ki6.a0;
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
        this.d.setLayoutParams(nqh.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = ki6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(nqh.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(nqh.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(nqh.d(22, 22.0f, (ki6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        so2 so2Var = new so2(2, drawable);
        drawable.setBounds(0, nm.M(1.0f), nm.M(11.0f), nm.M(12.0f));
        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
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
            int u0 = aje.u0(aje.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (ki6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(nm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        ji2 ji2Var = this.f;
        if (ji2Var != null) {
            try {
                if (ji2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? ji2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? ji2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        float M = ki6.a0 ? nm.M(31.0f) : getMeasuredWidth() - nm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = ki6.a0 ? -1.0f : 1.0f;
        this.I.moveTo(M, measuredHeight - nm.M(6.0f));
        this.I.lineTo((f * nm.M(6.0f)) + M, measuredHeight);
        this.I.lineTo(M, measuredHeight + nm.M(6.0f));
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.J.setStrokeCap(Paint.Cap.ROUND);
        }
        this.J.setStrokeWidth(nm.O(1.86f));
        this.J.setColor(aje.q1(0.3f, aje.u0(aje.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof qzc;
        hua huaVar = this.d;
        if (z) {
            huaVar.setTypeface(nm.o());
            huaVar.setTranslationX(0.0f);
            setUser((qzc) obj);
        } else if (obj instanceof tub) {
            huaVar.setTypeface(nm.o());
            huaVar.setTranslationX(0.0f);
            a(0, (tub) obj);
        } else if (obj instanceof String) {
            huaVar.setTypeface(null);
            huaVar.setTranslationX((-nm.M(52.0f)) * (ki6.a0 ? -1 : 1));
            huaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? aje.fk : aje.v5, aje.d7, aje.w5);
    }

    public void setUser(qzc qzcVar) {
        this.y = qzcVar == null ? 0L : qzcVar.id;
        sd0 sd0Var = this.b;
        sd0Var.p(qzcVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(qzcVar, sd0Var);
        String r = n6f.r(qzcVar);
        hua huaVar = this.d;
        huaVar.l(h50.f(huaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        wie wieVar = this.a;
        hua huaVar2 = this.e;
        if (z) {
            setSubtitle(ki6.M0(2131742794, null));
            cke.W(huaVar2, aje.l5, wieVar);
        } else {
            setSubtitle(ki6.d0(b6f.w0, qzcVar, zArr, null));
            cke.W(huaVar2, zArr[0] ? aje.h5 : aje.l5, wieVar);
        }
        int i = this.s ? 0 : 8;
        ji2 ji2Var = this.f;
        ji2Var.setVisibility(i);
        ji2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // tie
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(aje.q1(0.3f, aje.u0(aje.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
