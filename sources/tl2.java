// default package

import android.content.Context;
import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class tl2 extends im2 {
    public final /* synthetic */ int l2;
    public final /* synthetic */ int m2;
    public final /* synthetic */ vl2 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl2(vl2 vl2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = vl2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new sza(this, im2.h2);
        this.V1 = new sza(this, im2.i2);
        this.W1 = new sza(this, im2.j2);
        this.X1 = new sza(this, im2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        ane.X(this, yle.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new u(this, (byte) 17));
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            vl2 vl2Var = this.n2;
            int length = vl2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() != 1) {
                    return isFocused();
                }
                if (keyCode == 67) {
                    int length2 = vl2Var.f[i].length();
                    im2[] im2VarArr = vl2Var.f;
                    if (length2 == 1) {
                        im2VarArr[i].F();
                        vl2Var.f[i].setText("");
                        return true;
                    }
                    if (im2VarArr[i].length() == 0 && i > 0) {
                        int i2 = i - 1;
                        im2 im2Var = vl2Var.f[i2];
                        im2Var.setSelection(im2Var.length());
                        for (int i3 = 0; i3 < i; i3++) {
                            im2[] im2VarArr2 = vl2Var.f;
                            if (i3 == i2) {
                                im2VarArr2[i2].requestFocus();
                            } else {
                                im2VarArr2[i3].clearFocus();
                            }
                        }
                        vl2Var.f[i2].F();
                        vl2Var.f[i2].setText("");
                        return true;
                    }
                }
                if (keyCode >= 7 && keyCode <= 16) {
                    String num = Integer.toString(keyCode - 7);
                    if (vl2Var.f[i].getText() != null && num.equals(vl2Var.f[i].getText().toString())) {
                        if (i >= this.m2 - 1) {
                            vl2Var.a();
                            return true;
                        }
                        vl2Var.f[i + 1].requestFocus();
                        return true;
                    }
                    if (vl2Var.f[i].length() > 0) {
                        vl2Var.f[i].F();
                    }
                    vl2Var.f[i].setText(num);
                }
                return true;
            }
        }
        return false;
    }
}
