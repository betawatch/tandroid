// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e64 implements v19 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ e64(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // w19
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new d64((x19) v9Var.a);
            default:
                return new le6((Context) v9Var.a);
        }
    }
}
