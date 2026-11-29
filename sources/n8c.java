// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class n8c implements qpa {
    public int a;
    public boolean b;
    public final /* synthetic */ o8c c;

    public n8c(o8c o8cVar) {
        this.c = o8cVar;
    }

    @Override // qpa
    public final void L(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > hm.L(20.0f)) {
            o8c o8cVar = this.c;
            if (o8cVar.n0) {
                return;
            }
            o8cVar.u0.r0 = false;
            o8cVar.n0 = true;
        }
    }
}
