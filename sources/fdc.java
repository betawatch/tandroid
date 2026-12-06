// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fdc implements jua {
    public int a;
    public boolean b;
    public final /* synthetic */ gdc c;

    public fdc(gdc gdcVar) {
        this.c = gdcVar;
    }

    @Override // jua
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > ul.M(20.0f)) {
            gdc gdcVar = this.c;
            if (gdcVar.U) {
                return;
            }
            gdcVar.e0.p0 = false;
            gdcVar.U = true;
        }
    }
}
