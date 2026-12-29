// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p61 b;
    public final /* synthetic */ o61 c;

    public /* synthetic */ n61(p61 p61Var, o61 o61Var, byte b) {
        this.a = b;
        this.b = p61Var;
        this.c = o61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        o61 o61Var = this.c;
        p61 p61Var = this.b;
        switch (b) {
            case 0:
                p61Var.a.post(new n61(p61Var, o61Var, b2));
                break;
            default:
                p61Var.f0 = false;
                z92 z92Var = p61Var.a;
                z92Var.getMessageObject().N0 = true;
                o61Var.f.clear();
                z92Var.invalidate();
                break;
        }
    }
}
