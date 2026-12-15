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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class fu8 extends wz0 implements ov7 {
    public boolean A2;
    public boolean B2;
    public FrameLayout C2;
    public final FrameLayout D2;
    public FrameLayout E2;
    public gd6[] F2;
    public gd6 G2;
    public final ArrayList O1;
    public int P1;
    public final TLRPC.User Q1;
    public final i25 R1;
    public final TL_stars.StarGift S1;
    public boolean T1;
    public final tt8 U1;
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
    public final rn4 f2;
    public final vt8 g2;
    public yb h2;
    public gc4 i2;
    public syb j2;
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
    public fu8(e eVar, int i, TLRPC.User user, i25 i25Var, TL_stars.StarGift starGift, ayb aybVar) {
        super(eVar, false, false, aybVar);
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
        this.R1 = i25Var;
        this.S1 = starGift;
        this.U1 = new tt8(getContext(), null);
        PremiumPreviewFragment.s0(i, arrayList);
        if (i25Var != null || glc.h(i).p()) {
            this.C2.setVisibility(8);
        }
        vt8 vt8Var = new vt8(eyb.uk, eyb.vk, eyb.wk, eyb.xk, null);
        this.g2 = vt8Var;
        vt8Var.m = true;
        vt8Var.o = 1.0f;
        vt8Var.p = 0.0f;
        vt8Var.q = 0.0f;
        vt8Var.b = 0.0f;
        vt8Var.c = 0.0f;
        a1();
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.j1.setOnItemClickListener(new au8(this, i, eVar, b));
        qy6.d0(i).q1();
        PremiumPreviewFragment.x0("profile");
        rn4 rn4Var = new rn4(getContext());
        this.f2 = rn4Var;
        this.c.addView(rn4Var, j3f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.D2 = frameLayout;
        this.b.addView(frameLayout, j3f.e(-1, sv7.V1, 87));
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
            ou8 ou8Var = (ou8) arrayList.get(i3);
            tt8 tt8Var = this.U1;
            tt8Var.a(ou8Var, false);
            tt8Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((ou8) arrayList.get(i3)).e = i4;
            i4 += tt8Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // wz0
    public final void K0(nwa nwaVar) {
        this.P1 = glc.t0;
        jt8 jt8Var = new jt8(this.H0, getContext(), false);
        jt8Var.b(PremiumPreviewFragment.t0(this.P1, null), new ec7(this, (byte) 28), false);
        this.C2 = new FrameLayout(getContext());
        View view = new View(getContext());
        gzb.h(eyb.X6, this.H0, view);
        this.C2.addView(view, j3f.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        bm.W3(view, true, 1.0f, true, false);
        if (glc.h(this.P1).p() || (this instanceof wu8)) {
            return;
        }
        this.C2.addView(jt8Var, j3f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        gzb.h(eyb.b5, this.H0, this.C2);
        nwaVar.addView(this.C2, j3f.e(-1, 68, 80));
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
        Drawable rightDrawable = view4 instanceof wva ? ((wva) view4).getRightDrawable() : view4 instanceof yd2 ? ((yd2) view4).Ia : null;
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
        float U1 = bm.U1(f, measuredWidth, f73.h.getInterpolation(this.x2));
        float U12 = bm.U1(f2, measuredHeight2, this.x2);
        float f5 = this.q2;
        float f6 = this.x2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, U1, U12);
        int i = (int) U1;
        int i2 = (int) U12;
        rightDrawable.setBounds(ds1.A(2, i, rightDrawable), ds1.z(2, i2, rightDrawable), ds1.x(2, i, rightDrawable), ds1.m(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.x2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float U13 = bm.U1(f4, 1.0f, this.x2);
        canvas.scale(U13, U13, U1, U12);
        qs9.m(view3.getMeasuredHeight(), 2.0f, U12, U1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void U0(syb sybVar) {
        sybVar.addView(this.s2, j3f.q(sv7.V1, sv7.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int V0() {
        return 0;
    }

    public View X0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Y0(String str) {
        Integer num = this.l2;
        return num == null ? bm.P2(str, eyb.o6, this.H0, null, false) : bm.N2(str, num.intValue(), null);
    }

    public void Z0(boolean z) {
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder;
        gd6[] gd6VarArr = this.F2;
        if (gd6VarArr == null || this.G2 == null) {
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
            this.F2[0].setText(bm.Q2(ii6.a0(null, null, 2131743775, si3.t(user), str), -1, 0, new yt8(this, b2), null));
            this.G2.setText(bm.V2(ii6.M0(2131743773, null)));
        } else if (this.t2 != null) {
            CharSequence Y0 = Y0(ii6.a0(null, null, 2131743772, by2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
            try {
                Y0 = ry3.m(Y0, this.F2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = Y0 instanceof SpannableStringBuilder ? (SpannableStringBuilder) Y0 : new SpannableStringBuilder(Y0);
            int indexOf = Y0.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                TLRPC.TL_messages_stickerSet n0 = qy6.d0(this.P1).n0(this.t2, false);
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
                    spannableStringBuilder.setSpan(new rh6(bm.M(100.0f), this.F2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new j41(this, (byte) 10), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.F2[1].setOnLinkPressListener(new zt8(this, b2));
                gd6[] gd6VarArr2 = this.F2;
                if (document == null) {
                    gd6VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (gd6VarArr2 != null) {
                    gd6VarArr2[1].setText(spannableStringBuilder2);
                    if (this.F2[1].getVisibility() != 0) {
                        gd6[] gd6VarArr3 = this.F2;
                        if (z) {
                            gd6VarArr3[1].setAlpha(0.0f);
                            this.F2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.F2[1].animate().alpha(1.0f);
                            f73 f73Var = f73.f;
                            dt8.u(alpha, f73Var, 200L);
                            this.F2[0].animate().alpha(0.0f).setInterpolator(f73Var).setDuration(200L).withEndAction(new yt8(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new bu8(this, b2));
                            ofFloat.setInterpolator(f73Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            gd6VarArr3[1].setAlpha(1.0f);
                            this.F2[1].setVisibility(0);
                            this.F2[0].setAlpha(0.0f);
                            this.F2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.G2.setText(bm.V2(ii6.M0(2131743773, null)));
        } else if (this.v2) {
            gd6VarArr[0].setText(bm.V2(ii6.a0(null, null, 2131743774, by2.m(0, user.first_name, user.last_name))));
            this.G2.setText(bm.V2(ii6.a0(null, null, 2131743773, by2.m(0, user.first_name, user.last_name))));
        } else {
            i25 i25Var = this.R1;
            if (i25Var == null) {
                TL_stars.StarGift starGift = this.S1;
                if (starGift != null) {
                    gd6VarArr[0].setText(ii6.M0(2131750016, null));
                    this.F2[0].setTextSize(1, 20.0f);
                    boolean z2 = starGift.limited_per_user;
                    gd6 gd6Var = this.G2;
                    if (z2) {
                        gd6Var.setText(bm.V2(ii6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                    } else {
                        gd6Var.setText(bm.V2(ii6.M0(2131750020, null)));
                    }
                    this.G2.setTextSize(1, 14.0f);
                } else if (user == null) {
                    gd6VarArr[0].setText(ii6.M0(2131743787, null));
                    this.G2.setText(bm.V2(ii6.M0(2131743785, null)));
                } else {
                    gd6VarArr[0].setText(Y0(ii6.a0(null, null, 2131743781, by2.m(0, user.first_name, user.last_name))));
                    this.G2.setText(bm.V2(ii6.M0(2131743782, null)));
                }
            } else if (this.T1) {
                gd6VarArr[0].setText(Y0(ii6.a0(null, null, 2131743776, user != null ? user.first_name : "", ii6.G(i25Var.d(), "GiftMonths", new Object[0]))));
                this.G2.setText(Y0(ii6.a0(null, null, 2131743777, user != null ? user.first_name : "")));
            } else if (user == null || TextUtils.isEmpty(user.first_name) || user.id == 777000) {
                this.F2[0].setText(Y0(ii6.a0(null, null, 2131743778, ii6.G(i25Var.d(), "GiftMonths", new Object[0]))));
                this.G2.setText(bm.V2(ii6.M0(2131743780, null)));
            } else {
                this.F2[0].setText(Y0(ii6.a0(null, null, 2131743779, user.first_name, ii6.G(i25Var.d(), "GiftMonths", new Object[0]))));
                this.G2.setText(bm.V2(ii6.M0(2131743780, null)));
            }
        }
        try {
            gd6 gd6Var2 = this.F2[0];
            gd6Var2.setText(ry3.m(gd6Var2.getText(), this.F2[0].getPaint().getFontMetricsInt(), false, null, 0));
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
        if (glc.h(this.P1).p() || this.R1 != null) {
            return;
        }
        int i3 = this.W1;
        this.W1 = i3 + 1;
        this.d2 = i3;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == sv7.D0 && (inputStickerSet = this.t2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            Z0(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        sv7.e().k(sv7.m1, 4);
        ValueAnimator valueAnimator = this.z2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        rn4 rn4Var = this.f2;
        if (rn4Var.c) {
            rn4Var.animate().alpha(0.0f).setDuration(150L).start();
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
        if (view instanceof wva) {
            drawable = ((wva) view).getRightDrawable();
        } else if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            om omVar = yd2Var.Ia;
            yd2Var.s2();
            drawable = omVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.r2;
        if (view2 instanceof yd2) {
            ((yd2) view2).s2();
        } else {
            view2.invalidate();
        }
        gc4 gc4Var = this.i2;
        if (gc4Var != null) {
            gc4Var.m(100L);
        }
        this.z2.addUpdateListener(new bu8(this, b));
        this.z2.addListener(new a98((Object) this, (Object) drawable, (byte) 4));
        this.z2.setDuration(600L);
        this.z2.setInterpolator(f73.h);
        this.z2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(glc.t0).b(this, sv7.D0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(glc.t0).n(this, sv7.D0);
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        sv7.e().k(sv7.l1, 4);
        if (this.A2) {
            bm.g3(new yt8(this, b), 200L);
        }
    }

    @Override // vy0, jh0
    public final boolean t(Dialog dialog) {
        gc4 gc4Var = this.i2;
        byte b = 1;
        if (gc4Var != null) {
            gc4Var.setDialogVisible(true);
        }
        this.h2.setPaused(true);
        dialog.setOnDismissListener(new zi8(this, b));
        dialog.show();
        return true;
    }

    public void W0(View view) {
    }

    public void T0(int i, View view) {
    }

    public fu8(e eVar, int i, TLRPC.User user, ayb aybVar) {
        this(eVar, i, user, null, null, aybVar);
    }
}
