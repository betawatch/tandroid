// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pva extends qo4 {
    public final nva a;
    public final ova b;
    public float c = 1.0f;

    public pva(nva nvaVar, ova ovaVar) {
        this.a = nvaVar;
        this.b = ovaVar;
    }

    @Override // qo4
    public final float a(Object obj) {
        return this.a.get(obj) * this.c;
    }

    @Override // qo4
    public final void b(Object obj, float f) {
        this.b.b(obj, f / this.c);
    }
}
