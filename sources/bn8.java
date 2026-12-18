// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn8 implements h25, m8, ck {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    public /* synthetic */ bn8(fn8 fn8Var, byte b) {
        this.a = b;
        this.b = fn8Var;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 3:
                fn8Var.h0(fn8Var.b, fn8Var.c, z, i);
                fn8Var.finishFragment();
                break;
            default:
                fn8Var.h0(fn8Var.b, fn8Var.c, z, i);
                fn8Var.finishFragment();
                break;
        }
    }

    @Override // h25
    public final boolean d(p07 p07Var) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
        }
        return fn8Var.b.containsValue(p07Var);
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
        fn8 fn8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (fn8Var = this.b).O) != null && o8Var.isShowing()) {
            fn8Var.O.d(true);
        }
    }
}
