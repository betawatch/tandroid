// default package

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi5 implements ko9, x78, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl5 b;

    public /* synthetic */ oi5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        oqd oqdVar = rqdVar.a;
        b36 f = oqdVar.f(647);
        b36 f2 = oqdVar.f(8);
        yl5 yl5Var = this.b;
        dk5 dk5Var = yl5Var.z1;
        int max = Math.max(f2.d, (dk5Var.Q || dk5Var.e) ? dk5Var.getKeyboardHeight() : 0);
        ViewGroup.LayoutParams layoutParams = yl5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (dk5Var.getEmojiView() != null) {
            dk5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = yl5Var.b;
        int i = yl5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        yl5Var.b.requestLayout();
        if (max == 0 && !dk5Var.Q && !dk5Var.e && !dk5Var.R) {
            dk5Var.k();
        }
        if (max > 0) {
            bm9 bm9Var = yl5Var.C1;
            if (bm9Var == null) {
                e R = LaunchActivity.R();
                bm9Var = null;
                if (R != null) {
                    bm9 bm9Var2 = new bm9(1, yl5Var.a, yl5Var.K0, yl5Var.getContext(), R);
                    yl5Var.C1 = bm9Var2;
                    bm9Var2.setDelegate(new el5(yl5Var));
                    yl5Var.b.addView(yl5Var.C1, mgf.e(-2, 52, 81));
                    yl5Var.C1.m(null, null, false);
                    yl5Var.y1.bringToFront();
                    yl5Var.x1.bringToFront();
                    bm9Var = yl5Var.C1;
                }
            }
            yl5Var.C1 = bm9Var;
        }
        dk5Var.Q(f2.d, false);
        yl5Var.v3.j(rqdVar);
        return rqd.b;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                if (yl5Var.w1(view)) {
                    try {
                        yl5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof fm5) {
                    return yl5Var.w1(view);
                }
                if (!(view instanceof mo5)) {
                    return false;
                }
                yl5Var.A1();
                yj9 yj9Var = ((mo5) view).f;
                if (!yj9Var.isEnabled()) {
                    return false;
                }
                yj9Var.callOnClick();
                return true;
        }
    }

    @Override // o7
    public final void h(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        yl5 yl5Var;
        cl5 cl5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cl5Var = (yl5Var = this.b).T4) != null && cl5Var.isShowing()) {
            yl5Var.T4.dismiss();
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        vp9 N;
        yl5 yl5Var = this.b;
        pj5 pj5Var = yl5Var.d4;
        tj5 tj5Var = yl5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) yl5Var.S2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (tj5Var.b) {
                    for (int i2 = 0; i2 < pj5Var.getChildCount(); i2++) {
                        dm5 dm5Var = (dm5) pj5Var.getChildAt(i2);
                        if (fi7.F1(dm5Var.getParticipant().peer) == fi7.F1(groupCallParticipant.peer)) {
                            dm5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                } else {
                    int indexOf = (yl5Var.k2 ? yl5Var.w2 : yl5Var.S2.g).indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (N = yl5Var.I1.N(indexOf + yl5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof mo5) {
                            ((mo5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == yl5Var.L4 && !yl5Var.c4) {
                                yl5Var.b.invalidate();
                            }
                        }
                    }
                }
                tj5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
