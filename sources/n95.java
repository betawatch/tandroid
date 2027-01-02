// default package

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n95 implements q79, vu7, NativeInstance.AudioLevelsCallback, m8, o7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vb5 b;

    public /* synthetic */ n95(vb5 vb5Var, byte b) {
        this.a = b;
        this.b = vb5Var;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        byte b = this.a;
        vb5 vb5Var = this.b;
        switch (b) {
            case 0:
                if (vb5Var.w1(view)) {
                    try {
                        vb5Var.I1.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                }
                return false;
            default:
                if (view instanceof bc5) {
                    return vb5Var.w1(view);
                }
                if (!(view instanceof zd5)) {
                    return false;
                }
                vb5Var.A1();
                p39 p39Var = ((zd5) view).f;
                if (!p39Var.isEnabled()) {
                    return false;
                }
                p39Var.callOnClick();
                return true;
        }
    }

    @Override // o7
    public final void o(int i) {
        this.b.G1.getActionBarMenuOnItemClick().b(i);
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        vb5 vb5Var;
        cb5 cb5Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (cb5Var = (vb5Var = this.b).T4) != null && cb5Var.isShowing()) {
            vb5Var.T4.dismiss();
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        jbg jbgVar = mbgVar.a;
        wr5 f = jbgVar.f(647);
        wr5 f2 = jbgVar.f(8);
        vb5 vb5Var = this.b;
        na5 na5Var = vb5Var.z1;
        int max = Math.max(f2.d, (na5Var.Q || na5Var.e) ? na5Var.getKeyboardHeight() : 0);
        ViewGroup.LayoutParams layoutParams = vb5Var.T3.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = -f.d;
        }
        if (na5Var.getEmojiView() != null) {
            na5Var.getEmojiView().setBottomInset(f.d);
        }
        ViewGroup viewGroup = vb5Var.b;
        int i = vb5Var.v0;
        viewGroup.setPadding(f.a + i, f.b, i + f.c, f.d);
        vb5Var.b.requestLayout();
        if (max == 0 && !na5Var.Q && !na5Var.e && !na5Var.R) {
            na5Var.k();
        }
        if (max > 0) {
            o59 o59Var = vb5Var.C1;
            if (o59Var == null) {
                e R = LaunchActivity.R();
                o59Var = null;
                if (R != null) {
                    o59 o59Var2 = new o59(1, vb5Var.a, vb5Var.K0, vb5Var.getContext(), R);
                    vb5Var.C1 = o59Var2;
                    o59Var2.setDelegate(new db5(vb5Var));
                    vb5Var.b.addView(vb5Var.C1, f2i.e(-2, 52, 81));
                    vb5Var.C1.m(null, null, false);
                    vb5Var.y1.bringToFront();
                    vb5Var.x1.bringToFront();
                    o59Var = vb5Var.C1;
                }
            }
            vb5Var.C1 = o59Var;
        }
        na5Var.R(f2.d, false);
        vb5Var.v3.j(mbgVar);
        return mbg.b;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.AudioLevelsCallback
    public final void run(int[] iArr, float[] fArr, boolean[] zArr) {
        z89 N;
        vb5 vb5Var = this.b;
        pv pvVar = vb5Var.d4;
        ha5 ha5Var = vb5Var.S3;
        for (int i = 0; i < iArr.length; i++) {
            pwb pwbVar = (pwb) vb5Var.S2.p.get(iArr[i]);
            if (pwbVar != null) {
                if (ha5Var.b) {
                    for (int i2 = 0; i2 < pvVar.getChildCount(); i2++) {
                        zb5 zb5Var = (zb5) pvVar.getChildAt(i2);
                        if (n57.G1(zb5Var.getParticipant().peer) == n57.G1(pwbVar.peer)) {
                            zb5Var.setAmplitude(fArr[i] * 15.0f);
                        }
                    }
                } else {
                    int indexOf = (vb5Var.k2 ? vb5Var.w2 : vb5Var.S2.g).indexOf(pwbVar);
                    if (indexOf >= 0 && (N = vb5Var.I1.N(indexOf + vb5Var.H1.d)) != null) {
                        View view = N.a;
                        if (view instanceof zd5) {
                            ((zd5) view).setAmplitude(fArr[i] * 15.0f);
                            if (view == vb5Var.L4 && !vb5Var.c4) {
                                vb5Var.b.invalidate();
                            }
                        }
                    }
                }
                ha5Var.i(pwbVar, fArr[i] * 15.0f);
            }
        }
    }
}
