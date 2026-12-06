// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ahb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhb b;

    public /* synthetic */ ahb(jhb jhbVar, byte b) {
        this.a = b;
        this.b = jhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jhb jhbVar = this.b;
        switch (b) {
            case 0:
                jhbVar.V = false;
                break;
            case 1:
                ohb ohbVar = jhbVar.a0;
                z31.h(ohbVar.c);
                super/*qy0*/.dismiss();
                break;
            case 2:
                jhbVar.w.setLoading(false);
                ohb ohbVar2 = jhbVar.a0;
                ohbVar2.A0();
                ohbVar2.h1.E(0);
                break;
            case 3:
                ohb ohbVar3 = jhbVar.a0;
                ohbVar3.C1 = 6;
                ohbVar3.h1.E(1);
                break;
            case 4:
                jhbVar.n.g(2);
                jhbVar.f.forceLayout();
                jhbVar.k();
                break;
            default:
                int i = jhbVar.a;
                ohb ohbVar4 = jhbVar.a0;
                if (i != 0) {
                    ohbVar4.onBackPressed();
                    break;
                } else {
                    ohbVar4.dismiss();
                    break;
                }
        }
    }
}
