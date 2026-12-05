// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ca8 extends ke9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ ia8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ca8(ia8 ia8Var, int i) {
        this.b = ia8Var;
        this.a = i;
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ia8 ia8Var = this.b;
        ia8Var.h();
        if (ia8Var.L != null) {
            if (ia8Var.K == null || !ia8Var.b()) {
                return;
            }
            ia8Var.K.o(false);
            return;
        }
        pa8 pa8Var = ia8Var.q0;
        f4b f4bVar = this.a ? pa8Var.c : pa8Var.b;
        if (f4bVar == null || !ia8Var.b()) {
            return;
        }
        f4bVar.a();
    }
}
