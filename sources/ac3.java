// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac3 implements zb6, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(bk bkVar, int i, il8 il8Var, il8 il8Var2) {
        this.b = bkVar;
        this.a = i;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        q99 q99Var;
        r99 r99Var = (r99) this.b;
        if (this.a == 5 || (q99Var = r99Var.h0) == null || !(view instanceof p99)) {
            return false;
        }
        q99Var.k(r99Var, ((p99) view).e, true, false);
        return true;
    }

    @Override // zb6
    public final void invoke(Object obj) {
        bk bkVar = (bk) this.b;
        ck ckVar = (ck) obj;
        ckVar.getClass();
        ckVar.y(bkVar, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ac3(r99 r99Var, int i) {
        this.b = r99Var;
        this.a = i;
    }
}
