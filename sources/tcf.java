// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tcf implements bqa {
    public int a;
    public boolean b;
    public final /* synthetic */ ucf c;

    public tcf(ucf ucfVar) {
        this.c = ucfVar;
    }

    @Override // bqa
    public final void P(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > pm.M(20.0f)) {
            ucf ucfVar = this.c;
            if (ucfVar.b0) {
                return;
            }
            ucfVar.i0.s0 = false;
            ucfVar.b0 = true;
        }
    }
}
