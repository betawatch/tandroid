// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class d9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;
    public final /* synthetic */ qnc c;

    public /* synthetic */ d9b(e9b e9bVar, qnc qncVar, byte b) {
        this.a = b;
        this.b = e9bVar;
        this.c = qncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qnc qncVar = this.c;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < qncVar.stories.size(); i++) {
                    e9bVar.l(nth.n(qncVar.peer), qncVar.stories.get(i));
                }
                break;
            default:
                e9bVar.g(nth.n(qncVar.peer), qncVar);
                break;
        }
    }
}
