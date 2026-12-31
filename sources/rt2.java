// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ jxb d;

    public /* synthetic */ rt2(rjf rjfVar, TLObject tLObject, jxb jxbVar, byte b) {
        this.a = b;
        this.b = rjfVar;
        this.c = tLObject;
        this.d = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.d;
        TLObject tLObject = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a(tLObject, jxbVar);
                break;
            case 1:
                rjfVar.a(tLObject instanceof rrd ? ((rrd) tLObject).status : null, jxbVar);
                break;
            case 2:
                rjfVar.a(tLObject instanceof gjd ? (gjd) tLObject : null, jxbVar);
                break;
            default:
                rjfVar.a(tLObject, jxbVar);
                break;
        }
    }
}
