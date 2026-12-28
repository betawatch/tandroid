// default package

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be5 implements af9, c08, NativeInstance.AudioLevelsCallback, k8, m7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ be5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                if (mg5Var.w1(view)) {
                    try {
                        mg5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof sg5) {
                    return mg5Var.w1(view);
                }
                if (!(view instanceof si5)) {
                    return false;
                }
                mg5Var.A1();
                sa9 sa9Var = ((si5) view).f;
                if (!sa9Var.isEnabled()) {
                    return false;
                }
                sa9Var.callOnClick();
                return true;
        }
    }

    @Override // m7
    public final void h(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        mg5 mg5Var;
        tf5 tf5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (tf5Var = (mg5Var = this.b).T4) != null && tf5Var.isShowing()) {
            mg5Var.T4.dismiss();
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        d0g d0gVar = g0gVar.a;
        dx5 f = d0gVar.f(647);
        dx5 f2 = d0gVar.f(8);
        mg5 mg5Var = this.b;
        cf5 cf5Var = mg5Var.z1;
        int max = Math.max(f2.d, (cf5Var.Q || cf5Var.e) ? cf5Var.getKeyboardHeight() : 0);
        ViewGroup.LayoutParams layoutParams = mg5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (cf5Var.getEmojiView() != null) {
            cf5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = mg5Var.b;
        int i = mg5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        mg5Var.b.requestLayout();
        if (max == 0 && !cf5Var.Q && !cf5Var.e && !cf5Var.R) {
            cf5Var.k();
        }
        if (max > 0) {
            vc9 vc9Var = mg5Var.C1;
            if (vc9Var == null) {
                e R = LaunchActivity.R();
                vc9Var = null;
                if (R != null) {
                    vc9 vc9Var2 = new vc9(1, mg5Var.a, mg5Var.K0, mg5Var.getContext(), R);
                    mg5Var.C1 = vc9Var2;
                    vc9Var2.setDelegate(new uf5(mg5Var));
                    mg5Var.b.addView(mg5Var.C1, nqh.e(-2, 52, 81));
                    mg5Var.C1.m(null, null, false);
                    mg5Var.y1.bringToFront();
                    mg5Var.x1.bringToFront();
                    vc9Var = mg5Var.C1;
                }
            }
            mg5Var.C1 = vc9Var;
        }
        cf5Var.R(f2.d, false);
        mg5Var.v3.j(g0gVar);
        return g0g.b;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        kg9 N;
        mg5 mg5Var = this.b;
        ov ovVar = mg5Var.d4;
        we5 we5Var = mg5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            d1c d1cVar = (d1c) mg5Var.S2.p.get(iArr[i]);
            if (d1cVar != null) {
                if (we5Var.b) {
                    for (int i2 = 0; i2 < ovVar.getChildCount(); i2++) {
                        qg5 qg5Var = (qg5) ovVar.getChildAt(i2);
                        if (xa7.G1(qg5Var.getParticipant().peer) == xa7.G1(d1cVar.peer)) {
                            qg5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                } else {
                    int indexOf = (mg5Var.k2 ? mg5Var.w2 : mg5Var.S2.g).indexOf(d1cVar);
                    if (indexOf >= 0 && (N = mg5Var.I1.N(indexOf + mg5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof si5) {
                            ((si5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == mg5Var.L4 && !mg5Var.c4) {
                                mg5Var.b.invalidate();
                            }
                        }
                    }
                }
                we5Var.i(d1cVar, fArr[i] * 15.0f);
            }
        }
    }
}
