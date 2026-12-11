// default package

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mb5 implements oe9, ty7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe5 b;

    public /* synthetic */ mb5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        hbd hbdVar = kbdVar.a;
        xv5 f = hbdVar.f(647);
        xv5 f2 = hbdVar.f(8);
        xe5 xe5Var = this.b;
        dd5 dd5Var = xe5Var.w1;
        int max = Math.max(f2.d, (dd5Var.N || dd5Var.e) ? dd5Var.getKeyboardHeight() : 0);
        ViewGroup.LayoutParams layoutParams = xe5Var.Q3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (dd5Var.getEmojiView() != null) {
            dd5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = xe5Var.b;
        int i = xe5Var.s0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        xe5Var.b.requestLayout();
        if (max == 0 && !dd5Var.N && !dd5Var.e && !dd5Var.O) {
            dd5Var.k();
        }
        if (max > 0) {
            ec9 ec9Var = xe5Var.z1;
            if (ec9Var == null) {
                e Q = LaunchActivity.Q();
                ec9Var = null;
                if (Q != null) {
                    ec9 ec9Var2 = new ec9(1, xe5Var.a, xe5Var.H0, xe5Var.getContext(), Q);
                    xe5Var.z1 = ec9Var2;
                    ec9Var2.setDelegate(new de5(xe5Var));
                    xe5Var.b.addView(xe5Var.z1, b1f.e(-2, 52, 81));
                    xe5Var.z1.m(null, null, false);
                    xe5Var.v1.bringToFront();
                    xe5Var.u1.bringToFront();
                    ec9Var = xe5Var.z1;
                }
            }
            xe5Var.z1 = ec9Var;
        }
        dd5Var.M(f2.d, false);
        xe5Var.s3.j(kbdVar);
        return kbd.b;
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                if (xe5Var.v1(view)) {
                    try {
                        xe5Var.F1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof ef5) {
                    return xe5Var.v1(view);
                }
                if (!(view instanceof mh5)) {
                    return false;
                }
                xe5Var.z1();
                ca9 ca9Var = ((mh5) view).f;
                if (!ca9Var.isEnabled()) {
                    return false;
                }
                ca9Var.callOnClick();
                return true;
        }
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        xe5 xe5Var;
        be5 be5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (be5Var = (xe5Var = this.b).Q4) != null && be5Var.isShowing()) {
            xe5Var.Q4.dismiss();
        }
    }

    @Override // o7
    public final void j(int i) {
        this.b.D1.getActionBarMenuOnItemClick().b(i);
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        zf9 L;
        xe5 xe5Var = this.b;
        pc5 pc5Var = xe5Var.a4;
        tc5 tc5Var = xe5Var.P3;
        for (int i = 0; i < iArr.length; i++) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) xe5Var.P2.p.get(iArr[i]);
            if (groupCallParticipant != null) {
                if (tc5Var.b) {
                    for (int i2 = 0; i2 < pc5Var.getChildCount(); i2++) {
                        cf5 cf5Var = (cf5) pc5Var.getChildAt(i2);
                        if (ca7.C1(cf5Var.getParticipant().peer) == ca7.C1(groupCallParticipant.peer)) {
                            cf5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                } else {
                    int indexOf = (xe5Var.h2 ? xe5Var.t2 : xe5Var.P2.g).indexOf(groupCallParticipant);
                    if (indexOf >= 0 && (L = xe5Var.F1.L(indexOf + xe5Var.E1.d)) != null) {
                        View view = L.a;
                        if (view instanceof mh5) {
                            ((mh5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == xe5Var.I4 && !xe5Var.Z3) {
                                xe5Var.b.invalidate();
                            }
                        }
                    }
                }
                tc5Var.i(groupCallParticipant, fArr[i] * 15.0f);
            }
        }
    }
}
