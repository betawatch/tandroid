// default package

import android.content.Context;
import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gk2 extends vk2 {
    public final /* synthetic */ int l2;
    public final /* synthetic */ int m2;
    public final /* synthetic */ ik2 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk2(ik2 ik2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = ik2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new ata(this, vk2.h2);
        this.V1 = new ata(this, vk2.i2);
        this.W1 = new ata(this, vk2.j2);
        this.X1 = new ata(this, vk2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        bwe.X(this, ave.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new u(this, (byte) 18));
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            ik2 ik2Var = this.n2;
            int length = ik2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() != 1) {
                    return isFocused();
                }
                if (keyCode == 67) {
                    int length2 = ik2Var.f[i].length();
                    vk2[] vk2VarArr = ik2Var.f;
                    if (length2 == 1) {
                        vk2VarArr[i].F();
                        ik2Var.f[i].setText("");
                        return true;
                    }
                    if (vk2VarArr[i].length() == 0 && i > 0) {
                        int i2 = i - 1;
                        vk2 vk2Var = ik2Var.f[i2];
                        vk2Var.setSelection(vk2Var.length());
                        for (int i3 = 0; i3 < i; i3++) {
                            vk2[] vk2VarArr2 = ik2Var.f;
                            if (i3 == i2) {
                                vk2VarArr2[i2].requestFocus();
                            } else {
                                vk2VarArr2[i3].clearFocus();
                            }
                        }
                        ik2Var.f[i2].F();
                        ik2Var.f[i2].setText("");
                        return true;
                    }
                }
                if (keyCode >= 7 && keyCode <= 16) {
                    String num = Integer.toString(keyCode - 7);
                    if (ik2Var.f[i].getText() != null && num.equals(ik2Var.f[i].getText().toString())) {
                        if (i >= this.m2 - 1) {
                            ik2Var.a();
                            return true;
                        }
                        ik2Var.f[i + 1].requestFocus();
                        return true;
                    }
                    if (ik2Var.f[i].length() > 0) {
                        ik2Var.f[i].F();
                    }
                    ik2Var.f[i].setText(num);
                }
                return true;
            }
        }
        return false;
    }
}
