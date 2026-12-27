// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l59 implements ie9 {
    public final /* synthetic */ byte a = 1;
    public final ie9 b;
    public final zo4 c;

    public l59(zo4 zo4Var, ie9 ie9Var) {
        this.c = zo4Var;
        this.b = ie9Var;
    }

    @Override // je9
    public final Object get() {
        byte b = this.a;
        zo4 zo4Var = this.c;
        ie9 ie9Var = this.b;
        switch (b) {
            case 0:
                return new k59((Context) zo4Var.b, (whe) ie9Var.get());
            default:
                return new mr9((rt) ie9Var.get(), (c23) zo4Var.b);
        }
    }

    public l59(ie9 ie9Var, zo4 zo4Var) {
        this.b = ie9Var;
        this.c = zo4Var;
    }
}
