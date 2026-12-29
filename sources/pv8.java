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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class pv8 extends d01 implements ax7 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public od6[] I2;
    public od6 J2;
    public final ArrayList R1;
    public int S1;
    public final k2d T1;
    public final p35 U1;
    public final TL_stars.StarGift V1;
    public boolean W1;
    public final ev8 X1;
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
    public final mo4 i2;
    public final gv8 j2;
    public wb k2;
    public zc4 l2;
    public mme m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public oac w2;
    public TLRPC.TL_emojiStatusCollectible x2;
    public boolean y2;
    public final int[] z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv8(e eVar, int i, k2d k2dVar, p35 p35Var, TL_stars.StarGift starGift, ule uleVar) {
        super(eVar, false, false, uleVar);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = k2dVar;
        this.S1 = i;
        this.U1 = p35Var;
        this.V1 = starGift;
        this.X1 = new ev8(getContext(), null);
        PremiumPreviewFragment.z0(i, arrayList);
        if (p35Var != null || t9f.h(i).p()) {
            this.F2.setVisibility(8);
        }
        gv8 gv8Var = new gv8(yle.uk, yle.vk, yle.wk, yle.xk, null);
        this.j2 = gv8Var;
        gv8Var.m = true;
        gv8Var.o = 1.0f;
        gv8Var.p = 0.0f;
        gv8Var.q = 0.0f;
        gv8Var.b = 0.0f;
        gv8Var.c = 0.0f;
        b1();
        this.m1.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        this.m1.setOnItemClickListener(new jv8(this, i, eVar, b));
        zz6.e0(i).r1();
        PremiumPreviewFragment.E0("profile");
        mo4 mo4Var = new mo4(getContext());
        this.i2 = mo4Var;
        this.c.addView(mo4Var, euh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, euh.e(-1, ex7.V1, 87));
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 14);
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(2131743646, null);
    }

    @Override // d01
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
            zv8 zv8Var = (zv8) arrayList.get(i3);
            ev8 ev8Var = this.X1;
            ev8Var.a(zv8Var, false);
            ev8Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((zv8) arrayList.get(i3)).e = i4;
            i4 += ev8Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // d01
    public final void L0(uwa uwaVar) {
        this.S1 = t9f.w0;
        uu8 uu8Var = new uu8(this.K0, getContext(), false);
        uu8Var.b(PremiumPreviewFragment.A0(this.S1, null), new xs8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        ane.h(yle.X6, this.K0, view);
        this.F2.addView(view, euh.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        nm.Y3(view, true, 1.0f, true, false);
        if (t9f.h(this.S1).p() || (this instanceof fw8)) {
            return;
        }
        this.F2.addView(uu8Var, euh.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ane.h(yle.b5, this.K0, this.F2);
        uwaVar.addView(this.F2, euh.e(-1, 68, 80));
    }

    @Override // dz0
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
        Drawable rightDrawable = view4 instanceof bwa ? ((bwa) view4).getRightDrawable() : view4 instanceof pd2 ? ((pd2) view4).cb : null;
        if (rightDrawable == null) {
            canvas.restore();
            return;
        }
        int[] iArr = this.z2;
        float f = (-iArr[0]) + this.r2 + fArr[0];
        float f2 = (-iArr[1]) + this.s2 + fArr[1];
        if (nm.S1()) {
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
        float V1 = nm.V1(f, measuredWidth, i63.h.getInterpolation(this.A2));
        float V12 = nm.V1(f2, measuredHeight2, this.A2);
        float f5 = this.t2;
        float f6 = this.A2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, V1, V12);
        int i = (int) V1;
        int i2 = (int) V12;
        rightDrawable.setBounds(oq1.z(2, i, rightDrawable), oq1.y(2, i2, rightDrawable), oq1.w(2, i, rightDrawable), oq1.j(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float V13 = nm.V1(f4, 1.0f, this.A2);
        canvas.scale(V13, V13, V1, V12);
        y69.m(view3.getMeasuredHeight(), 2.0f, V12, V1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void V0(mme mmeVar) {
        mmeVar.addView(this.v2, euh.q(ex7.V1, ex7.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.o2;
        return num == null ? nm.R2(str, yle.o6, this.K0, null, false) : nm.P2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder;
        od6[] od6VarArr = this.I2;
        if (od6VarArr == null || this.J2 == null) {
            return;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.x2;
        byte b = 2;
        k2d k2dVar = this.T1;
        byte b2 = 0;
        if (tL_emojiStatusCollectible != null) {
            String str = tL_emojiStatusCollectible.title;
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str = str.substring(0, lastIndexOf);
            }
            this.I2[0].setText(nm.S2(fj6.a0(null, null, 2131743634, gj3.t(k2dVar), str), -1, 0, new kv8(this, b2), null));
            this.J2.setText(nm.X2(fj6.M0(2131743632, null)));
        } else if (this.w2 != null) {
            CharSequence Z0 = Z0(fj6.a0(null, null, 2131743631, jx2.m(0, k2dVar.first_name, k2dVar.last_name), "<STICKERSET>"));
            try {
                Z0 = oz3.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = Z0 instanceof SpannableStringBuilder ? (SpannableStringBuilder) Z0 : new SpannableStringBuilder(Z0);
            int indexOf = Z0.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                TLRPC.TL_messages_stickerSet o0 = zz6.e0(this.S1).o0(this.w2, false);
                if (o0 == null || o0.documents.isEmpty()) {
                    document = null;
                } else {
                    document = o0.documents.get(0);
                    if (o0.set != null) {
                        int i = 0;
                        while (true) {
                            if (i >= o0.documents.size()) {
                                break;
                            }
                            if (o0.documents.get(i).id == o0.set.thumb_document_id) {
                                document = o0.documents.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                }
                if (document != null) {
                    spannableStringBuilder = new SpannableStringBuilder("x");
                    spannableStringBuilder.setSpan(new nn(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    if (o0 != null && o0.set != null) {
                        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) o0.set.title);
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder("xxxxxx");
                    spannableStringBuilder.setSpan(new xh6(nm.M(100.0f), this.I2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new s41(this, (byte) 12), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.I2[1].setOnLinkPressListener(new lv8(this, b2));
                od6[] od6VarArr2 = this.I2;
                if (document == null) {
                    od6VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (od6VarArr2 != null) {
                    od6VarArr2[1].setText(spannableStringBuilder2);
                    if (this.I2[1].getVisibility() != 0) {
                        od6[] od6VarArr3 = this.I2;
                        if (z) {
                            od6VarArr3[1].setAlpha(0.0f);
                            this.I2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                            i63 i63Var = i63.f;
                            nu8.u(alpha, i63Var, 200L);
                            this.I2[0].animate().alpha(0.0f).setInterpolator(i63Var).setDuration(200L).withEndAction(new kv8(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new mv8(this, b2));
                            ofFloat.setInterpolator(i63Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            od6VarArr3[1].setAlpha(1.0f);
                            this.I2[1].setVisibility(0);
                            this.I2[0].setAlpha(0.0f);
                            this.I2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.J2.setText(nm.X2(fj6.M0(2131743632, null)));
        } else if (this.y2) {
            od6VarArr[0].setText(nm.X2(fj6.a0(null, null, 2131743633, jx2.m(0, k2dVar.first_name, k2dVar.last_name))));
            this.J2.setText(nm.X2(fj6.a0(null, null, 2131743632, jx2.m(0, k2dVar.first_name, k2dVar.last_name))));
        } else {
            p35 p35Var = this.U1;
            if (p35Var == null) {
                TL_stars.StarGift starGift = this.V1;
                if (starGift != null) {
                    od6VarArr[0].setText(fj6.M0(2131749945, null));
                    this.I2[0].setTextSize(1, 20.0f);
                    boolean z2 = starGift.limited_per_user;
                    od6 od6Var = this.J2;
                    if (z2) {
                        od6Var.setText(nm.X2(fj6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                    } else {
                        od6Var.setText(nm.X2(fj6.M0(2131749949, null)));
                    }
                    this.J2.setTextSize(1, 14.0f);
                } else if (k2dVar == null) {
                    od6VarArr[0].setText(fj6.M0(2131743646, null));
                    this.J2.setText(nm.X2(fj6.M0(2131743644, null)));
                } else {
                    od6VarArr[0].setText(Z0(fj6.a0(null, null, 2131743640, jx2.m(0, k2dVar.first_name, k2dVar.last_name))));
                    this.J2.setText(nm.X2(fj6.M0(2131743641, null)));
                }
            } else if (this.W1) {
                od6VarArr[0].setText(Z0(fj6.a0(null, null, 2131743635, k2dVar != null ? k2dVar.first_name : "", fj6.G(p35Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(Z0(fj6.a0(null, null, 2131743636, k2dVar != null ? k2dVar.first_name : "")));
            } else if (k2dVar == null || TextUtils.isEmpty(k2dVar.first_name) || k2dVar.id == 777000) {
                this.I2[0].setText(Z0(fj6.a0(null, null, 2131743637, fj6.G(p35Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(nm.X2(fj6.M0(2131743639, null)));
            } else {
                this.I2[0].setText(Z0(fj6.a0(null, null, 2131743638, k2dVar.first_name, fj6.G(p35Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(nm.X2(fj6.M0(2131743639, null)));
            }
        }
        try {
            od6 od6Var2 = this.I2[0];
            od6Var2.setText(oz3.m(od6Var2.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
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
        if (t9f.h(this.S1).p() || this.U1 != null) {
            return;
        }
        int i3 = this.Z1;
        this.Z1 = i3 + 1;
        this.g2 = i3;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oac oacVar;
        if (i == ex7.D0 && (oacVar = this.w2) != null && oacVar.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        ex7.e().k(ex7.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        mo4 mo4Var = this.i2;
        if (mo4Var.c) {
            mo4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override // dz0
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
        if (view instanceof bwa) {
            drawable = ((bwa) view).getRightDrawable();
        } else if (view instanceof pd2) {
            pd2 pd2Var = (pd2) view;
            an anVar = pd2Var.cb;
            pd2Var.B2();
            drawable = anVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof pd2) {
            ((pd2) view2).B2();
        } else {
            view2.invalidate();
        }
        zc4 zc4Var = this.l2;
        if (zc4Var != null) {
            zc4Var.m(100L);
        }
        this.C2.addUpdateListener(new mv8(this, b));
        this.C2.addListener(new wa8((Object) this, (Object) drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(i63.h);
        this.C2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(t9f.w0).b(this, ex7.D0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(t9f.w0).n(this, ex7.D0);
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        ex7.e().k(ex7.l1, 4);
        if (this.D2) {
            nm.i3(new kv8(this, b), 200L);
        }
    }

    @Override // dz0, zh0
    public final boolean t(Dialog dialog) {
        zc4 zc4Var = this.l2;
        byte b = 1;
        if (zc4Var != null) {
            zc4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new jk8(this, b));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public pv8(e eVar, int i, k2d k2dVar, ule uleVar) {
        this(eVar, i, k2dVar, null, null, uleVar);
    }
}
