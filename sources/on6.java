// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class on6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn6 b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ on6(zn6 zn6Var, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = zn6Var;
        this.c = jxbVar;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        jxb jxbVar = this.c;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                zn6Var.n0(jxbVar, tLObject);
                break;
            default:
                zn6Var.getNotificationCenter().d(new on6(zn6Var, jxbVar, tLObject, (byte) 0));
                break;
        }
    }
}
