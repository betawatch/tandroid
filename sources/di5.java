// default package

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di5 implements fn9, v68, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl5 b;

    public /* synthetic */ di5(nl5 nl5Var, byte b) {
        this.a = b;
        this.b = nl5Var;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        e8f e8fVar = h8fVar.a;
        r26 f = e8fVar.f(647);
        r26 f2 = e8fVar.f(8);
        nl5 nl5Var = this.b;
        sj5 sj5Var = nl5Var.z1;
        int max = Math.max(f2.d, (sj5Var.Q || sj5Var.e) ? sj5Var.getKeyboardHeight() : 0);
        ViewGroup.LayoutParams layoutParams = nl5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (sj5Var.getEmojiView() != null) {
            sj5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = nl5Var.b;
        int i = nl5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        nl5Var.b.requestLayout();
        if (max == 0 && !sj5Var.Q && !sj5Var.e && !sj5Var.R) {
            sj5Var.k();
        }
        if (max > 0) {
            wk9 wk9Var = nl5Var.C1;
            if (wk9Var == null) {
                e R = LaunchActivity.R();
                wk9Var = null;
                if (R != null) {
                    wk9 wk9Var2 = new wk9(1, nl5Var.a, nl5Var.K0, nl5Var.getContext(), R);
                    nl5Var.C1 = wk9Var2;
                    wk9Var2.setDelegate(new tk5(nl5Var));
                    nl5Var.b.addView(nl5Var.C1, hyg.e(-2, 52, 81));
                    nl5Var.C1.m(null, null, false);
                    nl5Var.y1.bringToFront();
                    nl5Var.x1.bringToFront();
                    wk9Var = nl5Var.C1;
                }
            }
            nl5Var.C1 = wk9Var;
        }
        sj5Var.Q(f2.d, false);
        nl5Var.v3.j(h8fVar);
        return h8f.b;
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        byte b = this.a;
        nl5 nl5Var = this.b;
        switch (b) {
            case 0:
                if (nl5Var.w1(view)) {
                    try {
                        nl5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof ul5) {
                    return nl5Var.w1(view);
                }
                if (!(view instanceof bo5)) {
                    return false;
                }
                nl5Var.A1();
                ti9 ti9Var = ((bo5) view).f;
                if (!ti9Var.isEnabled()) {
                    return false;
                }
                ti9Var.callOnClick();
                return true;
        }
    }

    @Override // o7
    public final void l(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        nl5 nl5Var;
        rk5 rk5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (rk5Var = (nl5Var = this.b).T4) != null && rk5Var.isShowing()) {
            nl5Var.T4.dismiss();
        }
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        qo9 N;
        nl5 nl5Var = this.b;
        ej5 ej5Var = nl5Var.d4;
        ij5 ij5Var = nl5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) nl5Var.S2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (ij5Var.b) {
                    for (int i2 = 0; i2 < ej5Var.getChildCount(); i2++) {
                        sl5 sl5Var = (sl5) ej5Var.getChildAt(i2);
                        if (hh7.F1(sl5Var.getParticipant().peer) == hh7.F1(groupCallParticipant.peer)) {
                            sl5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                } else {
                    int indexOf = (nl5Var.k2 ? nl5Var.w2 : nl5Var.S2.g).indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (N = nl5Var.I1.N(indexOf + nl5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof bo5) {
                            ((bo5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == nl5Var.L4 && !nl5Var.c4) {
                                nl5Var.b.invalidate();
                            }
                        }
                    }
                }
                ij5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
