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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class lt8 extends wz0 implements zu7 {
    public boolean A2;
    public boolean B2;
    public FrameLayout C2;
    public final FrameLayout D2;
    public FrameLayout E2;
    public ic6[] F2;
    public ic6 G2;
    public final ArrayList O1;
    public int P1;
    public final TLRPC.User Q1;
    public final r15 R1;
    public final TL_stars.StarGift S1;
    public boolean T1;
    public final zs8 U1;
    public int V1;
    public int W1;
    public int X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public final bn4 f2;
    public final bt8 g2;
    public yb h2;
    public qb4 i2;
    public bxb j2;
    public final e k2;
    public Integer l2;
    public float m2;
    public float n2;
    public float o2;
    public float p2;
    public float q2;
    public View r2;
    public View s2;
    public TLRPC.InputStickerSet t2;
    public TLRPC.TL_emojiStatusCollectible u2;
    public boolean v2;
    public final int[] w2;
    public float x2;
    public boolean y2;
    public ValueAnimator z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt8(e eVar, int i, TLRPC.User user, r15 r15Var, TL_stars.StarGift starGift, iwb iwbVar) {
        super(eVar, false, false, iwbVar);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.O1 = arrayList;
        this.w2 = new int[2];
        this.x2 = 0.0f;
        G();
        this.k2 = eVar;
        this.q1 = 0.26f;
        this.Q1 = user;
        this.P1 = i;
        this.R1 = r15Var;
        this.S1 = starGift;
        this.U1 = new zs8(getContext(), null);
        PremiumPreviewFragment.r0(i, arrayList);
        if (r15Var != null || njc.h(i).p()) {
            this.C2.setVisibility(8);
        }
        bt8 bt8Var = new bt8(nwb.Ak, nwb.Bk, nwb.Ck, nwb.Dk, null);
        this.g2 = bt8Var;
        bt8Var.m = true;
        bt8Var.o = 1.0f;
        bt8Var.p = 0.0f;
        bt8Var.q = 0.0f;
        bt8Var.b = 0.0f;
        bt8Var.c = 0.0f;
        a1();
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.j1.setOnItemClickListener(new gt8(this, i, eVar, b));
        dy6.d0(i).q1();
        PremiumPreviewFragment.w0("profile");
        bn4 bn4Var = new bn4(getContext());
        this.f2 = bn4Var;
        this.c.addView(bn4Var, k1f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.D2 = frameLayout;
        this.b.addView(frameLayout, k1f.e(-1, dv7.V1, 87));
    }

    @Override // wz0
    public final void I0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.O1;
            if (i3 >= arrayList.size()) {
                this.V1 = i4;
                this.c.getLocationOnScreen(this.w2);
                return;
            }
            ut8 ut8Var = (ut8) arrayList.get(i3);
            zs8 zs8Var = this.U1;
            zs8Var.a(ut8Var, false);
            zs8Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((ut8) arrayList.get(i3)).e = i4;
            i4 += zs8Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // wz0
    public final void K0(hva hvaVar) {
        this.P1 = njc.t0;
        ps8 ps8Var = new ps8(this.H0, getContext(), false);
        ps8Var.b(PremiumPreviewFragment.s0(this.P1, null), new sc7(this, (byte) 27), false);
        this.C2 = new FrameLayout(getContext());
        View view = new View(getContext());
        lxb.h(nwb.d7, this.H0, view);
        this.C2.addView(view, k1f.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        bm.W3(view, true, 1.0f, true, false);
        if (njc.h(this.P1).p() || (this instanceof cu8)) {
            return;
        }
        this.C2.addView(ps8Var, k1f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        lxb.h(nwb.h5, this.H0, this.C2);
        hvaVar.addView(this.C2, k1f.e(-1, 68, 80));
    }

    @Override // vy0
    public final void T(Canvas canvas) {
        View view = this.s2;
        if (view != null) {
            view.setVisibility(this.y2 ? 4 : 0);
        }
        if (this.r2 == null || !this.y2) {
            return;
        }
        View view2 = this.s2;
        View view3 = view2 == null ? this.i2 : view2;
        if (view3 == view2) {
            view2.setVisibility(0);
        }
        canvas.save();
        float[] fArr = {this.m2, this.n2};
        this.r2.getMatrix().mapPoints(fArr);
        View view4 = this.r2;
        Drawable rightDrawable = view4 instanceof qua ? ((qua) view4).getRightDrawable() : view4 instanceof vd2 ? ((vd2) view4).Fa : null;
        if (rightDrawable == null) {
            canvas.restore();
            return;
        }
        int[] iArr = this.w2;
        float f = (-iArr[0]) + this.o2 + fArr[0];
        float f2 = (-iArr[1]) + this.p2 + fArr[1];
        if (bm.R1()) {
            ViewGroup view5 = this.k2.getParentLayout().getView();
            f += view5.getX() + view5.getPaddingLeft();
            f2 += view5.getY() + view5.getPaddingTop();
        }
        float intrinsicWidth = this.q2 * rightDrawable.getIntrinsicWidth();
        float measuredHeight = view3.getMeasuredHeight() * 0.8f;
        float f3 = measuredHeight / intrinsicWidth;
        float f4 = intrinsicWidth / measuredHeight;
        float measuredWidth = view3.getMeasuredWidth() / 2.0f;
        for (View view6 = view3; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
            measuredWidth += view6.getX();
        }
        float measuredHeight2 = (view3.getMeasuredHeight() / 2.0f) + ((View) view3.getParent().getParent()).getY() + ((View) view3.getParent()).getY() + view3.getY() + 0.0f;
        float U1 = bm.U1(f, measuredWidth, t63.h.getInterpolation(this.x2));
        float U12 = bm.U1(f2, measuredHeight2, this.x2);
        float f5 = this.q2;
        float f6 = this.x2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, U1, U12);
        int i = (int) U1;
        int i2 = (int) U12;
        rightDrawable.setBounds(nq1.A(2, i, rightDrawable), nq1.z(2, i2, rightDrawable), nq1.x(2, i, rightDrawable), nq1.k(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.x2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float U13 = bm.U1(f4, 1.0f, this.x2);
        canvas.scale(U13, U13, U1, U12);
        op9.n(view3.getMeasuredHeight(), 2.0f, U12, U1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void U0(bxb bxbVar) {
        bxbVar.addView(this.s2, k1f.q(dv7.V1, dv7.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int V0() {
        return 0;
    }

    public View X0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Y0(String str) {
        Integer num = this.l2;
        return num == null ? bm.P2(str, nwb.u6, this.H0, null, false) : bm.N2(str, num.intValue(), null);
    }

    public void Z0(boolean z) {
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder;
        ic6[] ic6VarArr = this.F2;
        if (ic6VarArr == null || this.G2 == null) {
            return;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.u2;
        byte b = 2;
        TLRPC.User user = this.Q1;
        byte b2 = 0;
        if (tL_emojiStatusCollectible != null) {
            String str = tL_emojiStatusCollectible.title;
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str = str.substring(0, lastIndexOf);
            }
            this.F2[0].setText(bm.Q2(kh6.a0(null, null, 2131743805, gi3.t(user), str), -1, 0, new et8(this, b2), null));
            this.G2.setText(bm.V2(kh6.M0(2131743803, null)));
        } else if (this.t2 != null) {
            CharSequence Y0 = Y0(kh6.a0(null, null, 2131743802, sx2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
            try {
                Y0 = dy3.m(Y0, this.F2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = Y0 instanceof SpannableStringBuilder ? (SpannableStringBuilder) Y0 : new SpannableStringBuilder(Y0);
            int indexOf = Y0.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                TLRPC.TL_messages_stickerSet n0 = dy6.d0(this.P1).n0(this.t2, false);
                if (n0 == null || n0.documents.isEmpty()) {
                    document = null;
                } else {
                    document = n0.documents.get(0);
                    if (n0.set != null) {
                        int i = 0;
                        while (true) {
                            if (i >= n0.documents.size()) {
                                break;
                            }
                            if (n0.documents.get(i).id == n0.set.thumb_document_id) {
                                document = n0.documents.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                }
                if (document != null) {
                    spannableStringBuilder = new SpannableStringBuilder("x");
                    spannableStringBuilder.setSpan(new bn(document, this.F2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    if (n0 != null && n0.set != null) {
                        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) n0.set.title);
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder("xxxxxx");
                    spannableStringBuilder.setSpan(new tg6(bm.M(100.0f), this.F2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new j41(this, (byte) 10), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.F2[1].setOnLinkPressListener(new ft8(this, b2));
                ic6[] ic6VarArr2 = this.F2;
                if (document == null) {
                    ic6VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (ic6VarArr2 != null) {
                    ic6VarArr2[1].setText(spannableStringBuilder2);
                    if (this.F2[1].getVisibility() != 0) {
                        ic6[] ic6VarArr3 = this.F2;
                        if (z) {
                            ic6VarArr3[1].setAlpha(0.0f);
                            this.F2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.F2[1].animate().alpha(1.0f);
                            t63 t63Var = t63.f;
                            js8.t(alpha, t63Var, 200L);
                            this.F2[0].animate().alpha(0.0f).setInterpolator(t63Var).setDuration(200L).withEndAction(new et8(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new ht8(this, b2));
                            ofFloat.setInterpolator(t63Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            ic6VarArr3[1].setAlpha(1.0f);
                            this.F2[1].setVisibility(0);
                            this.F2[0].setAlpha(0.0f);
                            this.F2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.G2.setText(bm.V2(kh6.M0(2131743803, null)));
        } else if (this.v2) {
            ic6VarArr[0].setText(bm.V2(kh6.a0(null, null, 2131743804, sx2.m(0, user.first_name, user.last_name))));
            this.G2.setText(bm.V2(kh6.a0(null, null, 2131743803, sx2.m(0, user.first_name, user.last_name))));
        } else {
            r15 r15Var = this.R1;
            if (r15Var == null) {
                TL_stars.StarGift starGift = this.S1;
                if (starGift != null) {
                    ic6VarArr[0].setText(kh6.M0(2131750019, null));
                    this.F2[0].setTextSize(1, 20.0f);
                    boolean z2 = starGift.limited_per_user;
                    ic6 ic6Var = this.G2;
                    if (z2) {
                        ic6Var.setText(bm.V2(kh6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                    } else {
                        ic6Var.setText(bm.V2(kh6.M0(2131750023, null)));
                    }
                    this.G2.setTextSize(1, 14.0f);
                } else if (user == null) {
                    ic6VarArr[0].setText(kh6.M0(2131743817, null));
                    this.G2.setText(bm.V2(kh6.M0(2131743815, null)));
                } else {
                    ic6VarArr[0].setText(Y0(kh6.a0(null, null, 2131743811, sx2.m(0, user.first_name, user.last_name))));
                    this.G2.setText(bm.V2(kh6.M0(2131743812, null)));
                }
            } else if (this.T1) {
                ic6VarArr[0].setText(Y0(kh6.a0(null, null, 2131743806, user != null ? user.first_name : "", kh6.G(r15Var.d(), "GiftMonths", new Object[0]))));
                this.G2.setText(Y0(kh6.a0(null, null, 2131743807, user != null ? user.first_name : "")));
            } else if (user == null || TextUtils.isEmpty(user.first_name) || user.id == 777000) {
                this.F2[0].setText(Y0(kh6.a0(null, null, 2131743808, kh6.G(r15Var.d(), "GiftMonths", new Object[0]))));
                this.G2.setText(bm.V2(kh6.M0(2131743810, null)));
            } else {
                this.F2[0].setText(Y0(kh6.a0(null, null, 2131743809, user.first_name, kh6.G(r15Var.d(), "GiftMonths", new Object[0]))));
                this.G2.setText(bm.V2(kh6.M0(2131743810, null)));
            }
        }
        try {
            ic6 ic6Var2 = this.F2[0];
            ic6Var2.setText(dy3.m(ic6Var2.getText(), this.F2[0].getPaint().getFontMetricsInt(), false, null, 0));
        } catch (Exception unused2) {
        }
    }

    public void a1() {
        int i = this.W1;
        int i2 = i + 1;
        this.W1 = i2;
        this.X1 = i;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
        if (njc.h(this.P1).p() || this.R1 != null) {
            return;
        }
        int i3 = this.W1;
        this.W1 = i3 + 1;
        this.d2 = i3;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == dv7.D0 && (inputStickerSet = this.t2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            Z0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        dv7.e().k(dv7.m1, 4);
        ValueAnimator valueAnimator = this.z2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        bn4 bn4Var = this.f2;
        if (bn4Var.c) {
            bn4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override // vy0
    public final boolean f0() {
        Drawable drawable;
        if (this.r2 == null) {
            return false;
        }
        this.z2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.x2 = 0.0f;
        byte b = 1;
        this.y2 = true;
        this.j2.invalidate();
        View view = this.r2;
        if (view instanceof qua) {
            drawable = ((qua) view).getRightDrawable();
        } else if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            om omVar = vd2Var.Fa;
            vd2Var.q2();
            drawable = omVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.r2;
        if (view2 instanceof vd2) {
            ((vd2) view2).q2();
        } else {
            view2.invalidate();
        }
        qb4 qb4Var = this.i2;
        if (qb4Var != null) {
            qb4Var.m(100L);
        }
        this.z2.addUpdateListener(new ht8(this, b));
        this.z2.addListener(new qj8((Object) this, (Object) drawable, (byte) 3));
        this.z2.setDuration(600L);
        this.z2.setInterpolator(t63.h);
        this.z2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(njc.t0).b(this, dv7.D0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(njc.t0).n(this, dv7.D0);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        dv7.e().k(dv7.l1, 4);
        if (this.A2) {
            bm.g3(new et8(this, b), 200L);
        }
    }

    @Override // vy0, ih0
    public final boolean u(Dialog dialog) {
        qb4 qb4Var = this.i2;
        byte b = 1;
        if (qb4Var != null) {
            qb4Var.setDialogVisible(true);
        }
        this.h2.setPaused(true);
        dialog.setOnDismissListener(new di8(this, b));
        dialog.show();
        return true;
    }

    public void W0(View view) {
    }

    public void T0(int i, View view) {
    }

    public lt8(e eVar, int i, TLRPC.User user, iwb iwbVar) {
        this(eVar, i, user, null, null, iwbVar);
    }
}
