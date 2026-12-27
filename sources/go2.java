// default package

import android.content.Context;
import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class go2 extends vo2 {
    public final /* synthetic */ int l2;
    public final /* synthetic */ int m2;
    public final /* synthetic */ io2 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go2(io2 io2Var, Context context, int i, int i2) {
        super(context);
        this.n2 = io2Var;
        this.l2 = i;
        this.m2 = i2;
        this.T1 = 1.0f;
        this.U1 = new a8b(this, vo2.h2);
        this.V1 = new a8b(this, vo2.i2);
        this.W1 = new a8b(this, vo2.j2);
        this.X1 = new a8b(this, vo2.k2);
        this.Y1 = true;
        this.Z1 = 1.0f;
        this.a2 = 1.0f;
        this.g2 = false;
        setBackground(null);
        hrd.X(this, fqd.A6, null);
        setMovementMethod(null);
        addTextChangedListener(new d7(this, (byte) 14));
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            int keyCode = keyEvent.getKeyCode();
            io2 io2Var = this.n2;
            int length = io2Var.f.length;
            int i = this.l2;
            if (i < length) {
                if (keyEvent.getAction() != 1) {
                    return isFocused();
                }
                if (keyCode == 67) {
                    int length2 = io2Var.f[i].length();
                    vo2[] vo2VarArr = io2Var.f;
                    if (length2 == 1) {
                        vo2VarArr[i].F();
                        io2Var.f[i].setText("");
                        return true;
                    }
                    if (vo2VarArr[i].length() == 0 && i > 0) {
                        int i2 = i - 1;
                        vo2 vo2Var = io2Var.f[i2];
                        vo2Var.setSelection(vo2Var.length());
                        for (int i3 = 0; i3 < i; i3++) {
                            vo2[] vo2VarArr2 = io2Var.f;
                            if (i3 == i2) {
                                vo2VarArr2[i2].requestFocus();
                            } else {
                                vo2VarArr2[i3].clearFocus();
                            }
                        }
                        io2Var.f[i2].F();
                        io2Var.f[i2].setText("");
                        return true;
                    }
                }
                if (keyCode >= 7 && keyCode <= 16) {
                    String num = Integer.toString(keyCode - 7);
                    if (io2Var.f[i].getText() != null && num.equals(io2Var.f[i].getText().toString())) {
                        if (i >= this.m2 - 1) {
                            io2Var.a();
                            return true;
                        }
                        io2Var.f[i + 1].requestFocus();
                        return true;
                    }
                    if (io2Var.f[i].length() > 0) {
                        io2Var.f[i].F();
                    }
                    io2Var.f[i].setText(num);
                }
                return true;
            }
        }
        return false;
    }
}
