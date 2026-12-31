// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s4b extends f4b {
    public qp1 H;
    public final int w;
    public final int x;
    public int y;

    public s4b(Context context, int i, int i2, gh0 gh0Var, int i3) {
        super(context, i2, gh0Var, null);
        this.w = i;
        this.x = i3;
    }

    @Override // f4b
    public final void b(g4b g4bVar) {
        int i;
        if (g4bVar == null || (i = this.y) < 0) {
            return;
        }
        g4bVar.a(this.w, this.x, i, this.H);
    }
}
