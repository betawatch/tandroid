// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb3 implements z96, k99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jb3(uk ukVar, int i, ni8 ni8Var, ni8 ni8Var2) {
        this.b = ukVar;
        this.a = i;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        w69 w69Var;
        x69 x69Var = (x69) this.b;
        if (this.a == 5 || (w69Var = x69Var.h0) == null || !(view instanceof v69)) {
            return false;
        }
        w69Var.a(x69Var, ((v69) view).e, true, false);
        return true;
    }

    @Override // z96
    public final void invoke(Object obj) {
        uk ukVar = (uk) this.b;
        vk vkVar = (vk) obj;
        vkVar.getClass();
        vkVar.w(ukVar, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jb3(x69 x69Var, int i) {
        this.b = x69Var;
        this.a = i;
    }
}
