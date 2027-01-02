// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class sn8 extends nz0 implements fq7 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public x76[] I2;
    public x76 J2;
    public final ArrayList R1;
    public int S1;
    public final w8d T1;
    public final cz4 U1;
    public final cwc V1;
    public boolean W1;
    public final hn8 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public final gk4 i2;
    public final jn8 j2;
    public yb k2;
    public g94 l2;
    public rve m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public a5c w2;
    public ztb x2;
    public boolean y2;
    public final int[] z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sn8(e eVar, int i, w8d w8dVar, cz4 cz4Var, cwc cwcVar, ave aveVar) {
        super(eVar, false, false, aveVar);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = w8dVar;
        this.S1 = i;
        this.U1 = cz4Var;
        this.V1 = cwcVar;
        this.X1 = new hn8(getContext(), null);
        PremiumPreviewFragment.z0(i, arrayList);
        if (cz4Var != null || yhf.h(i).p()) {
            this.F2.setVisibility(8);
        }
        jn8 jn8Var = new jn8(eve.uk, eve.vk, eve.wk, eve.xk, null);
        this.j2 = jn8Var;
        jn8Var.m = true;
        jn8Var.o = 1.0f;
        jn8Var.p = 0.0f;
        jn8Var.q = 0.0f;
        jn8Var.b = 0.0f;
        jn8Var.c = 0.0f;
        b1();
        this.m1.setPadding(pm.M(6.0f), 0, pm.M(6.0f), 0);
        this.m1.setOnItemClickListener(new on8(this, i, eVar, b));
        ut6.e0(i).r1();
        PremiumPreviewFragment.E0("profile");
        gk4 gk4Var = new gk4(getContext());
        this.i2 = gk4Var;
        this.c.addView(gk4Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, f2i.e(-1, jq7.V1, 87));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        return new xc(this, (byte) 18);
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131743582, null);
    }

    @Override // nz0
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.R1;
            if (i3 >= arrayList.size()) {
                this.Y1 = i4;
                this.c.getLocationOnScreen(this.z2);
                return;
            }
            zn8 zn8Var = (zn8) arrayList.get(i3);
            hn8 hn8Var = this.X1;
            hn8Var.a(zn8Var, false);
            hn8Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((zn8) arrayList.get(i3)).e = i4;
            i4 += hn8Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // nz0
    public final void L0(gla glaVar) {
        this.S1 = yhf.w0;
        xm8 xm8Var = new xm8(this.K0, getContext(), false);
        xm8Var.b(PremiumPreviewFragment.A0(this.S1, null), new cl8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        fwe.h(eve.X6, this.K0, view);
        this.F2.addView(view, f2i.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        pm.Y3(view, true, 1.0f, true, false);
        if (yhf.h(this.S1).p() || (this instanceof fo8)) {
            return;
        }
        this.F2.addView(xm8Var, f2i.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        fwe.h(eve.b5, this.K0, this.F2);
        glaVar.addView(this.F2, f2i.e(-1, 68, 80));
    }

    @Override // ny0
    public final void S(Canvas canvas) {
        View view = this.v2;
        if (view != null) {
            view.setVisibility(this.B2 ? 4 : 0);
        }
        if (this.u2 == null || !this.B2) {
            return;
        }
        View view2 = this.v2;
        View view3 = view2 == null ? this.l2 : view2;
        if (view3 == view2) {
            view2.setVisibility(0);
        }
        canvas.save();
        float[] fArr = {this.p2, this.q2};
        this.u2.getMatrix().mapPoints(fArr);
        View view4 = this.u2;
        Drawable rightDrawable = view4 instanceof nka ? ((nka) view4).getRightDrawable() : view4 instanceof nb2 ? ((nb2) view4).cb : null;
        if (rightDrawable == null) {
            canvas.restore();
            return;
        }
        int[] iArr = this.z2;
        float f = (-iArr[0]) + this.r2 + fArr[0];
        float f2 = (-iArr[1]) + this.s2 + fArr[1];
        if (pm.S1()) {
            ViewGroup view5 = this.n2.getParentLayout().getView();
            f += view5.getX() + view5.getPaddingLeft();
            f2 += view5.getY() + view5.getPaddingTop();
        }
        float intrinsicWidth = this.t2 * rightDrawable.getIntrinsicWidth();
        float measuredHeight = view3.getMeasuredHeight() * 0.8f;
        float f3 = measuredHeight / intrinsicWidth;
        float f4 = intrinsicWidth / measuredHeight;
        float measuredWidth = view3.getMeasuredWidth() / 2.0f;
        for (View view6 = view3; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
            measuredWidth += view6.getX();
        }
        float measuredHeight2 = (view3.getMeasuredHeight() / 2.0f) + ((View) view3.getParent().getParent()).getY() + ((View) view3.getParent()).getY() + view3.getY() + 0.0f;
        float V1 = pm.V1(f, measuredWidth, q33.h.getInterpolation(this.A2));
        float V12 = pm.V1(f2, measuredHeight2, this.A2);
        float f5 = this.t2;
        float f6 = this.A2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, V1, V12);
        int i = (int) V1;
        int i2 = (int) V12;
        rightDrawable.setBounds(op1.z(2, i, rightDrawable), op1.y(2, i2, rightDrawable), op1.w(2, i, rightDrawable), op1.j(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float V13 = pm.V1(f4, 1.0f, this.A2);
        canvas.scale(V13, V13, V1, V12);
        dja.q(view3.getMeasuredHeight(), 2.0f, V12, V1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void V0(rve rveVar) {
        rveVar.addView(this.v2, f2i.q(jq7.V1, jq7.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.o2;
        return num == null ? pm.R2(str, eve.o6, this.K0, null, false) : pm.P2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        dsb dsbVar;
        SpannableStringBuilder spannableStringBuilder;
        x76[] x76VarArr = this.I2;
        if (x76VarArr == null || this.J2 == null) {
            return;
        }
        ztb ztbVar = this.x2;
        byte b = 2;
        w8d w8dVar = this.T1;
        byte b2 = 0;
        if (ztbVar != null) {
            String str = ztbVar.title;
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str = str.substring(0, lastIndexOf);
            }
            this.I2[0].setText(pm.S2(md6.a0(null, null, 2131743570, pth.t(w8dVar), str), -1, 0, new mn8(this, b2), null));
            this.J2.setText(pm.X2(md6.M0(2131743568, null)));
        } else if (this.w2 != null) {
            CharSequence Z0 = Z0(md6.a0(null, null, 2131743567, wu2.m(0, w8dVar.first_name, w8dVar.last_name), "<STICKERSET>"));
            try {
                Z0 = lw3.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = Z0 instanceof SpannableStringBuilder ? (SpannableStringBuilder) Z0 : new SpannableStringBuilder(Z0);
            int indexOf = Z0.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                jpd o0 = ut6.e0(this.S1).o0(this.w2, false);
                if (o0 == null || o0.documents.isEmpty()) {
                    dsbVar = null;
                } else {
                    dsbVar = o0.documents.get(0);
                    if (o0.set != null) {
                        int i = 0;
                        while (true) {
                            if (i >= o0.documents.size()) {
                                break;
                            }
                            if (o0.documents.get(i).id == o0.set.thumb_document_id) {
                                dsbVar = o0.documents.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                }
                if (dsbVar != null) {
                    spannableStringBuilder = new SpannableStringBuilder("x");
                    spannableStringBuilder.setSpan(new pn(dsbVar, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    if (o0 != null && o0.set != null) {
                        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) o0.set.title);
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder("xxxxxx");
                    spannableStringBuilder.setSpan(new hc6(pm.M(100.0f), this.I2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new a41(this, (byte) 12), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.I2[1].setOnLinkPressListener(new nn8(this, b2));
                x76[] x76VarArr2 = this.I2;
                if (dsbVar == null) {
                    x76VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (x76VarArr2 != null) {
                    x76VarArr2[1].setText(spannableStringBuilder2);
                    if (this.I2[1].getVisibility() != 0) {
                        x76[] x76VarArr3 = this.I2;
                        if (z) {
                            x76VarArr3[1].setAlpha(0.0f);
                            this.I2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                            q33 q33Var = q33.f;
                            qm8.u(alpha, q33Var, 200L);
                            this.I2[0].animate().alpha(0.0f).setInterpolator(q33Var).setDuration(200L).withEndAction(new mn8(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new pn8(this, b2));
                            ofFloat.setInterpolator(q33Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            x76VarArr3[1].setAlpha(1.0f);
                            this.I2[1].setVisibility(0);
                            this.I2[0].setAlpha(0.0f);
                            this.I2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.J2.setText(pm.X2(md6.M0(2131743568, null)));
        } else if (this.y2) {
            x76VarArr[0].setText(pm.X2(md6.a0(null, null, 2131743569, wu2.m(0, w8dVar.first_name, w8dVar.last_name))));
            this.J2.setText(pm.X2(md6.a0(null, null, 2131743568, wu2.m(0, w8dVar.first_name, w8dVar.last_name))));
        } else {
            cz4 cz4Var = this.U1;
            if (cz4Var == null) {
                cwc cwcVar = this.V1;
                if (cwcVar != null) {
                    x76VarArr[0].setText(md6.M0(2131749945, null));
                    this.I2[0].setTextSize(1, 20.0f);
                    boolean z2 = cwcVar.limited_per_user;
                    x76 x76Var = this.J2;
                    if (z2) {
                        x76Var.setText(pm.X2(md6.H(',', "Gift2PremiumSubtitleMany", cwcVar.per_user_total)));
                    } else {
                        x76Var.setText(pm.X2(md6.M0(2131749949, null)));
                    }
                    this.J2.setTextSize(1, 14.0f);
                } else if (w8dVar == null) {
                    x76VarArr[0].setText(md6.M0(2131743582, null));
                    this.J2.setText(pm.X2(md6.M0(2131743580, null)));
                } else {
                    x76VarArr[0].setText(Z0(md6.a0(null, null, 2131743576, wu2.m(0, w8dVar.first_name, w8dVar.last_name))));
                    this.J2.setText(pm.X2(md6.M0(2131743577, null)));
                }
            } else if (this.W1) {
                x76VarArr[0].setText(Z0(md6.a0(null, null, 2131743571, w8dVar != null ? w8dVar.first_name : "", md6.G(cz4Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(Z0(md6.a0(null, null, 2131743572, w8dVar != null ? w8dVar.first_name : "")));
            } else if (w8dVar == null || TextUtils.isEmpty(w8dVar.first_name) || w8dVar.id == 777000) {
                this.I2[0].setText(Z0(md6.a0(null, null, 2131743573, md6.G(cz4Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(pm.X2(md6.M0(2131743575, null)));
            } else {
                this.I2[0].setText(Z0(md6.a0(null, null, 2131743574, w8dVar.first_name, md6.G(cz4Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(pm.X2(md6.M0(2131743575, null)));
            }
        }
        try {
            x76 x76Var2 = this.I2[0];
            x76Var2.setText(lw3.m(x76Var2.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
        } catch (Exception unused2) {
        }
    }

    public void b1() {
        int i = this.Z1;
        int i2 = i + 1;
        this.Z1 = i2;
        this.a2 = i;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
        if (yhf.h(this.S1).p() || this.U1 != null) {
            return;
        }
        int i3 = this.Z1;
        this.Z1 = i3 + 1;
        this.g2 = i3;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a5c a5cVar;
        if (i == jq7.D0 && (a5cVar = this.w2) != null && a5cVar.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        jq7.e().k(jq7.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gk4 gk4Var = this.i2;
        if (gk4Var.c) {
            gk4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override // ny0
    public final boolean g0() {
        Drawable drawable;
        if (this.u2 == null) {
            return false;
        }
        this.C2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A2 = 0.0f;
        byte b = 1;
        this.B2 = true;
        this.m2.invalidate();
        View view = this.u2;
        if (view instanceof nka) {
            drawable = ((nka) view).getRightDrawable();
        } else if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            cn cnVar = nb2Var.cb;
            nb2Var.B2();
            drawable = cnVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof nb2) {
            ((nb2) view2).B2();
        } else {
            view2.invalidate();
        }
        g94 g94Var = this.l2;
        if (g94Var != null) {
            g94Var.m(100L);
        }
        this.C2.addUpdateListener(new pn8(this, b));
        this.C2.addListener(new t38((Object) this, (Object) drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(q33.h);
        this.C2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(yhf.w0).b(this, jq7.D0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(yhf.w0).n(this, jq7.D0);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        jq7.e().k(jq7.l1, 4);
        if (this.D2) {
            pm.i3(new mn8(this, b), 200L);
        }
    }

    @Override // ny0, sh0
    public final boolean t(Dialog dialog) {
        g94 g94Var = this.l2;
        byte b = 1;
        if (g94Var != null) {
            g94Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new vc8(this, b));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public sn8(e eVar, int i, w8d w8dVar, ave aveVar) {
        this(eVar, i, w8dVar, null, null, aveVar);
    }
}
