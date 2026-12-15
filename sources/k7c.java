// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k7c extends dtc {
    public boolean a = false;
    public final /* synthetic */ byte b;
    public final /* synthetic */ l7c c;

    /* JADX WARN: Multi-variable type inference failed */
    public k7c(l7c l7cVar, int i) {
        this.c = l7cVar;
        this.b = i;
    }

    @Override // dtc, ctc
    public final void a() {
        this.a = true;
    }

    @Override // dtc, ctc
    public final void b() {
        this.c.a.setVisibility(0);
    }

    @Override // ctc
    public final void c() {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }
}
