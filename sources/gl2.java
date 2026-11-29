// default package

import android.content.Context;
import android.view.KeyEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gl2 extends vl2 {
    public final /* synthetic */ int i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ il2 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl2(il2 il2Var, Context context, int i, int i2) {
        super(context);
        this.k2 = il2Var;
        this.i2 = i;
        this.j2 = i2;
        this.Q1 = 1.0f;
        this.R1 = new qsa(this, vl2.e2);
        this.S1 = new qsa(this, vl2.f2);
        this.T1 = new qsa(this, vl2.g2);
        this.U1 = new qsa(this, vl2.h2);
        this.V1 = true;
        this.W1 = 1.0f;
        this.X1 = 1.0f;
        this.d2 = false;
        setBackground(null);
        asb.X(this, brb.G6, null);
        setMovementMethod(null);
        addTextChangedListener(new b7(this, (byte) 15));
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            il2 il2Var = this.k2;
            int length = il2Var.f.length;
            int i = this.i2;
            if (i < length) {
                if (keyEvent.getAction() != 1) {
                    return isFocused();
                }
                if (keyCode == 67) {
                    int length2 = il2Var.f[i].length();
                    vl2[] vl2VarArr = il2Var.f;
                    if (length2 == 1) {
                        vl2VarArr[i].E();
                        il2Var.f[i].setText("");
                        return true;
                    }
                    if (vl2VarArr[i].length() == 0 && i > 0) {
                        int i2 = i - 1;
                        vl2 vl2Var = il2Var.f[i2];
                        vl2Var.setSelection(vl2Var.length());
                        for (int i3 = 0; i3 < i; i3++) {
                            vl2[] vl2VarArr2 = il2Var.f;
                            if (i3 == i2) {
                                vl2VarArr2[i2].requestFocus();
                            } else {
                                vl2VarArr2[i3].clearFocus();
                            }
                        }
                        il2Var.f[i2].E();
                        il2Var.f[i2].setText("");
                        return true;
                    }
                }
                if (keyCode >= 7 && keyCode <= 16) {
                    String num = Integer.toString(keyCode - 7);
                    if (il2Var.f[i].getText() != null && num.equals(il2Var.f[i].getText().toString())) {
                        if (i >= this.j2 - 1) {
                            il2Var.a();
                            return true;
                        }
                        il2Var.f[i + 1].requestFocus();
                        return true;
                    }
                    if (il2Var.f[i].length() > 0) {
                        il2Var.f[i].E();
                    }
                    il2Var.f[i].setText(num);
                }
                return true;
            }
        }
        return false;
    }
}
