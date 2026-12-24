// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nic implements nya {
    public int a;
    public boolean b;
    public final /* synthetic */ oic c;

    public nic(oic oicVar) {
        this.c = oicVar;
    }

    @Override // nya
    public final void L(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > bm.M(20.0f)) {
            oic oicVar = this.c;
            if (oicVar.V) {
                return;
            }
            oicVar.f0.p0 = false;
            oicVar.V = true;
        }
    }
}
