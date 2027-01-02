// default package

import android.content.Context;
import android.view.KeyEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kj2 extends zj2 {
    public final /* synthetic */ int l2;
    public final /* synthetic */ int m2;
    public final /* synthetic */ mj2 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj2(mj2 mj2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = mj2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new eoa(this, zj2.h2);
        this.V1 = new eoa(this, zj2.i2);
        this.W1 = new eoa(this, zj2.j2);
        this.X1 = new eoa(this, zj2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        fwe.X(this, eve.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new u(this, (byte) 18));
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            mj2 mj2Var = this.n2;
            int length = mj2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() != 1) {
                    return isFocused();
                }
                if (keyCode == 67) {
                    int length2 = mj2Var.f[i].length();
                    zj2[] zj2VarArr = mj2Var.f;
                    if (length2 == 1) {
                        zj2VarArr[i].F();
                        mj2Var.f[i].setText("");
                        return true;
                    }
                    if (zj2VarArr[i].length() == 0 && i > 0) {
                        int i2 = i - 1;
                        zj2 zj2Var = mj2Var.f[i2];
                        zj2Var.setSelection(zj2Var.length());
                        for (int i3 = 0; i3 < i; i3++) {
                            zj2[] zj2VarArr2 = mj2Var.f;
                            if (i3 == i2) {
                                zj2VarArr2[i2].requestFocus();
                            } else {
                                zj2VarArr2[i3].clearFocus();
                            }
                        }
                        mj2Var.f[i2].F();
                        mj2Var.f[i2].setText("");
                        return true;
                    }
                }
                if (keyCode >= 7 && keyCode <= 16) {
                    String num = Integer.toString(keyCode - 7);
                    if (mj2Var.f[i].getText() != null && num.equals(mj2Var.f[i].getText().toString())) {
                        if (i >= this.m2 - 1) {
                            mj2Var.a();
                            return true;
                        }
                        mj2Var.f[i + 1].requestFocus();
                        return true;
                    }
                    if (mj2Var.f[i].length() > 0) {
                        mj2Var.f[i].F();
                    }
                    mj2Var.f[i].setText(num);
                }
                return true;
            }
        }
        return false;
    }
}
