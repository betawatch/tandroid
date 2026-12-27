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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class j19 extends e11 implements m28 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public nj6[] I2;
    public nj6 J2;
    public final ArrayList R1;
    public int S1;
    public final TLRPC.User T1;
    public final o75 U1;
    public final TL_stars.StarGift V1;
    public boolean W1;
    public final x09 X1;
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
    public final gs4 i2;
    public final z09 j2;
    public yb k2;
    public pg4 l2;
    public tqd m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public TLRPC.InputStickerSet w2;
    public TLRPC.TL_emojiStatusCollectible x2;
    public boolean y2;
    public final int[] z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j19(e eVar, int i, TLRPC.User user, o75 o75Var, TL_stars.StarGift starGift, bqd bqdVar) {
        super(eVar, false, false, bqdVar);
        byte b = 0;
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = user;
        this.S1 = i;
        this.U1 = o75Var;
        this.V1 = starGift;
        this.X1 = new x09(getContext(), null);
        PremiumPreviewFragment.z0(i, arrayList);
        if (o75Var != null || aee.h(i).p()) {
            this.F2.setVisibility(8);
        }
        z09 z09Var = new z09(fqd.uk, fqd.vk, fqd.wk, fqd.xk, null);
        this.j2 = z09Var;
        z09Var.m = true;
        z09Var.o = 1.0f;
        z09Var.p = 0.0f;
        z09Var.q = 0.0f;
        z09Var.b = 0.0f;
        z09Var.c = 0.0f;
        b1();
        this.m1.setPadding(an.M(6.0f), 0, an.M(6.0f), 0);
        this.m1.setOnItemClickListener(new e19(this, i, eVar, b));
        c57.e0(i).r1();
        PremiumPreviewFragment.E0("profile");
        gs4 gs4Var = new gs4(getContext());
        this.i2 = gs4Var;
        this.c.addView(gs4Var, hyg.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, hyg.e(-1, q28.V1, 87));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        return new zc(this, (byte) 10);
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131743680, null);
    }

    @Override // e11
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
            s19 s19Var = (s19) arrayList.get(i3);
            x09 x09Var = this.X1;
            x09Var.a(s19Var, false);
            x09Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
            ((s19) arrayList.get(i3)).e = i4;
            i4 += x09Var.getMeasuredHeight();
            i3++;
        }
    }

    @Override // e11
    public final void L0(c5b c5bVar) {
        this.S1 = aee.w0;
        n09 n09Var = new n09(this.K0, getContext(), false);
        n09Var.b(PremiumPreviewFragment.A0(this.S1, null), new py8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        hrd.h(fqd.X6, this.K0, view);
        this.F2.addView(view, hyg.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        an.Y3(view, true, 1.0f, true, false);
        if (aee.h(this.S1).p() || (this instanceof z19)) {
            return;
        }
        this.F2.addView(n09Var, hyg.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
        hrd.h(fqd.b5, this.K0, this.F2);
        c5bVar.addView(this.F2, hyg.e(-1, 68, 80));
    }

    @Override // d01
    public final void T(Canvas canvas) {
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
        Drawable rightDrawable = view4 instanceof j4b ? ((j4b) view4).getRightDrawable() : view4 instanceof vf2 ? ((vf2) view4).Pa : null;
        if (rightDrawable == null) {
            canvas.restore();
            return;
        }
        int[] iArr = this.z2;
        float f = (-iArr[0]) + this.r2 + fArr[0];
        float f2 = (-iArr[1]) + this.s2 + fArr[1];
        if (an.S1()) {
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
        float V1 = an.V1(f, measuredWidth, c93.h.getInterpolation(this.A2));
        float V12 = an.V1(f2, measuredHeight2, this.A2);
        float f5 = this.t2;
        float f6 = this.A2;
        float f7 = (f3 * f6) + ((1.0f - f6) * f5);
        canvas.save();
        canvas.scale(f7, f7, V1, V12);
        int i = (int) V1;
        int i2 = (int) V12;
        rightDrawable.setBounds(wr1.z(2, i, rightDrawable), wr1.y(2, i2, rightDrawable), wr1.w(2, i, rightDrawable), wr1.j(2, i2, rightDrawable));
        rightDrawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
        rightDrawable.draw(canvas);
        rightDrawable.setAlpha(0);
        canvas.restore();
        float V13 = an.V1(f4, 1.0f, this.A2);
        canvas.scale(V13, V13, V1, V12);
        dd9.m(view3.getMeasuredHeight(), 2.0f, V12, V1 - (view3.getMeasuredWidth() / 2.0f), canvas);
        view3.draw(canvas);
        canvas.restore();
    }

    public void V0(tqd tqdVar) {
        tqdVar.addView(this.v2, hyg.q(q28.V1, q28.V1, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.o2;
        return num == null ? an.R2(str, fqd.o6, this.K0, null, false) : an.P2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder;
        nj6[] nj6VarArr = this.I2;
        if (nj6VarArr == null || this.J2 == null) {
            return;
        }
        TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.x2;
        byte b = 2;
        TLRPC.User user = this.T1;
        byte b2 = 0;
        if (tL_emojiStatusCollectible != null) {
            String str = tL_emojiStatusCollectible.title;
            int lastIndexOf = str.lastIndexOf(32);
            if (lastIndexOf >= 0) {
                str = str.substring(0, lastIndexOf);
            }
            this.I2[0].setText(an.S2(oo6.a0(null, null, 2131743668, cm3.t(user), str), -1, 0, new c19(this, b2), null));
            this.J2.setText(an.X2(oo6.M0(2131743666, null)));
        } else if (this.w2 != null) {
            CharSequence Z0 = Z0(oo6.a0(null, null, 2131743665, a03.m(0, user.first_name, user.last_name), "<STICKERSET>"));
            try {
                Z0 = o24.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            SpannableStringBuilder spannableStringBuilder2 = Z0 instanceof SpannableStringBuilder ? (SpannableStringBuilder) Z0 : new SpannableStringBuilder(Z0);
            int indexOf = Z0.toString().indexOf("<STICKERSET>");
            if (indexOf >= 0) {
                TLRPC.TL_messages_stickerSet o0 = c57.e0(this.S1).o0(this.w2, false);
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
                    spannableStringBuilder.setSpan(new ao(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    if (o0 != null && o0.set != null) {
                        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) o0.set.title);
                    }
                } else {
                    spannableStringBuilder = new SpannableStringBuilder("xxxxxx");
                    spannableStringBuilder.setSpan(new xn6(an.M(100.0f), this.I2[0]), 0, spannableStringBuilder.length(), 33);
                }
                spannableStringBuilder2.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder);
                spannableStringBuilder2.setSpan(new t51(this, (byte) 10), indexOf, spannableStringBuilder.length() + indexOf, 33);
                this.I2[1].setOnLinkPressListener(new d19(this, b2));
                nj6[] nj6VarArr2 = this.I2;
                if (document == null) {
                    nj6VarArr2[0].setText(spannableStringBuilder2, (TextView.BufferType) null);
                } else if (nj6VarArr2 != null) {
                    nj6VarArr2[1].setText(spannableStringBuilder2);
                    if (this.I2[1].getVisibility() != 0) {
                        nj6[] nj6VarArr3 = this.I2;
                        if (z) {
                            nj6VarArr3[1].setAlpha(0.0f);
                            this.I2[1].setVisibility(0);
                            ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                            c93 c93Var = c93.f;
                            g09.u(alpha, c93Var, 200L);
                            this.I2[0].animate().alpha(0.0f).setInterpolator(c93Var).setDuration(200L).withEndAction(new c19(this, b)).start();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new f19(this, b2));
                            ofFloat.setInterpolator(c93Var);
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                        } else {
                            nj6VarArr3[1].setAlpha(1.0f);
                            this.I2[1].setVisibility(0);
                            this.I2[0].setAlpha(0.0f);
                            this.I2[0].setVisibility(8);
                        }
                    }
                }
            }
            this.J2.setText(an.X2(oo6.M0(2131743666, null)));
        } else if (this.y2) {
            nj6VarArr[0].setText(an.X2(oo6.a0(null, null, 2131743667, a03.m(0, user.first_name, user.last_name))));
            this.J2.setText(an.X2(oo6.a0(null, null, 2131743666, a03.m(0, user.first_name, user.last_name))));
        } else {
            o75 o75Var = this.U1;
            if (o75Var == null) {
                TL_stars.StarGift starGift = this.V1;
                if (starGift != null) {
                    nj6VarArr[0].setText(oo6.M0(2131749945, null));
                    this.I2[0].setTextSize(1, 20.0f);
                    boolean z2 = starGift.limited_per_user;
                    nj6 nj6Var = this.J2;
                    if (z2) {
                        nj6Var.setText(an.X2(oo6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                    } else {
                        nj6Var.setText(an.X2(oo6.M0(2131749949, null)));
                    }
                    this.J2.setTextSize(1, 14.0f);
                } else if (user == null) {
                    nj6VarArr[0].setText(oo6.M0(2131743680, null));
                    this.J2.setText(an.X2(oo6.M0(2131743678, null)));
                } else {
                    nj6VarArr[0].setText(Z0(oo6.a0(null, null, 2131743674, a03.m(0, user.first_name, user.last_name))));
                    this.J2.setText(an.X2(oo6.M0(2131743675, null)));
                }
            } else if (this.W1) {
                nj6VarArr[0].setText(Z0(oo6.a0(null, null, 2131743669, user != null ? user.first_name : "", oo6.G(o75Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(Z0(oo6.a0(null, null, 2131743670, user != null ? user.first_name : "")));
            } else if (user == null || TextUtils.isEmpty(user.first_name) || user.id == 777000) {
                this.I2[0].setText(Z0(oo6.a0(null, null, 2131743671, oo6.G(o75Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(an.X2(oo6.M0(2131743673, null)));
            } else {
                this.I2[0].setText(Z0(oo6.a0(null, null, 2131743672, user.first_name, oo6.G(o75Var.d(), "GiftMonths", new Object[0]))));
                this.J2.setText(an.X2(oo6.M0(2131743673, null)));
            }
        }
        try {
            nj6 nj6Var2 = this.I2[0];
            nj6Var2.setText(o24.m(nj6Var2.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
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
        if (aee.h(this.S1).p() || this.U1 != null) {
            return;
        }
        int i3 = this.Z1;
        this.Z1 = i3 + 1;
        this.g2 = i3;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == q28.D0 && (inputStickerSet = this.w2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        q28.e().k(q28.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        gs4 gs4Var = this.i2;
        if (gs4Var.c) {
            gs4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override // d01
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
        if (view instanceof j4b) {
            drawable = ((j4b) view).getRightDrawable();
        } else if (view instanceof vf2) {
            vf2 vf2Var = (vf2) view;
            nn nnVar = vf2Var.Pa;
            vf2Var.z2();
            drawable = nnVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof vf2) {
            ((vf2) view2).z2();
        } else {
            view2.invalidate();
        }
        pg4 pg4Var = this.l2;
        if (pg4Var != null) {
            pg4Var.m(100L);
        }
        this.C2.addUpdateListener(new f19(this, b));
        this.C2.addListener(new ag8((Object) this, (Object) drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(c93.h);
        this.C2.start();
        return false;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(aee.w0).b(this, q28.D0);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(aee.w0).n(this, q28.D0);
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        byte b = 1;
        q28.e().k(q28.l1, 4);
        if (this.D2) {
            an.i3(new c19(this, b), 200L);
        }
    }

    @Override // d01, si0
    public final boolean t(Dialog dialog) {
        pg4 pg4Var = this.l2;
        byte b = 1;
        if (pg4Var != null) {
            pg4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new aq8(this, b));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public j19(e eVar, int i, TLRPC.User user, bqd bqdVar) {
        this(eVar, i, user, null, null, bqdVar);
    }
}
