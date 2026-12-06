// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ja8 extends ue9 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ pa8 b;

    /* JADX WARN: Multi-variable type inference failed */
    public ja8(pa8 pa8Var, int i) {
        this.b = pa8Var;
        this.a = i;
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pa8 pa8Var = this.b;
        pa8Var.h();
        if (pa8Var.L != null) {
            if (pa8Var.K == null || !pa8Var.b()) {
                return;
            }
            pa8Var.K.o(false);
            return;
        }
        wa8 wa8Var = pa8Var.q0;
        o4b o4bVar = this.a ? wa8Var.c : wa8Var.b;
        if (o4bVar == null || !pa8Var.b()) {
            return;
        }
        o4bVar.a();
    }
}
