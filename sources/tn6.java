// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn6 b;
    public final /* synthetic */ kxb c;
    public final /* synthetic */ jxb d;
    public final /* synthetic */ TLObject e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ tn6(zn6 zn6Var, kxb kxbVar, jxb jxbVar, TLObject tLObject, boolean z, byte b) {
        this.a = b;
        this.b = zn6Var;
        this.c = kxbVar;
        this.d = jxbVar;
        this.e = tLObject;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zn6 zn6Var = this.b;
                zn6Var.getNotificationCenter().d(new tn6(zn6Var, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                this.b.o0(this.c, this.d, this.e, this.f);
                break;
        }
    }
}
