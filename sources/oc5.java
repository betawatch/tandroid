// default package

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc5 implements wf9, yz7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf5 b;

    public /* synthetic */ oc5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                if (xf5Var.v1(view)) {
                    try {
                        xf5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof eg5) {
                    return xf5Var.v1(view);
                }
                if (!(view instanceof mi5)) {
                    return false;
                }
                xf5Var.z1();
                jb9 jb9Var = ((mi5) view).f;
                if (!jb9Var.isEnabled()) {
                    return false;
                }
                jb9Var.callOnClick();
                return true;
        }
    }

    @Override // o7
    public final void l(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        xf5 xf5Var;
        bf5 bf5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (bf5Var = (xf5Var = this.b).Q4) != null && bf5Var.isShowing()) {
            xf5Var.Q4.dismiss();
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        odd oddVar = rddVar.a;
        xw5 f = oddVar.f(647);
        xw5 f2 = oddVar.f(8);
        xf5 xf5Var = this.b;
        de5 de5Var = xf5Var.w1;
        int max = Math.max(f2.d, (de5Var.N || de5Var.e) ? de5Var.getKeyboardHeight() : 0);
        ViewGroup.LayoutParams layoutParams = xf5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (de5Var.getEmojiView() != null) {
            de5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = xf5Var.b;
        int i = xf5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        xf5Var.b.requestLayout();
        if (max == 0 && !de5Var.N && !de5Var.e && !de5Var.O) {
            de5Var.k();
        }
        if (max > 0) {
            md9 md9Var = xf5Var.z1;
            if (md9Var == null) {
                e Q = LaunchActivity.Q();
                md9Var = null;
                if (Q != null) {
                    md9 md9Var2 = new md9(1, xf5Var.a, xf5Var.H0, xf5Var.getContext(), Q);
                    xf5Var.z1 = md9Var2;
                    md9Var2.setDelegate(new df5(xf5Var));
                    xf5Var.b.addView(xf5Var.z1, l3f.e(-2, 52, 81));
                    xf5Var.z1.m(null, null, false);
                    xf5Var.v1.bringToFront();
                    xf5Var.u1.bringToFront();
                    md9Var = xf5Var.z1;
                }
            }
            xf5Var.z1 = md9Var;
        }
        de5Var.M(f2.d, false);
        xf5Var.s3.j(rddVar);
        return rdd.b;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        hh9 M;
        xf5 xf5Var = this.b;
        pd5 pd5Var = xf5Var.a4;
        td5 td5Var = xf5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) xf5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (td5Var.b) {
                    for (int i2 = 0; i2 < pd5Var.getChildCount(); i2++) {
                        cg5 cg5Var = (cg5) pd5Var.getChildAt(i2);
                        if (db7.C1(cg5Var.getParticipant().peer) == db7.C1(groupCallParticipant.peer)) {
                            cg5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                } else {
                    int indexOf = (xf5Var.h2 ? xf5Var.t2 : xf5Var.P2.g).indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (M = xf5Var.F1.M(indexOf + xf5Var.E1.d)) != null) {
                        View view = M.a;
                        if (view instanceof mi5) {
                            ((mi5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == xf5Var.I4 && !xf5Var.Z3) {
                                xf5Var.b.invalidate();
                            }
                        }
                    }
                }
                td5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
