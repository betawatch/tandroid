// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rff implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sff b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ p71 d;
    public final /* synthetic */ jxb e;

    public /* synthetic */ rff(sff sffVar, TLObject tLObject, p71 p71Var, jxb jxbVar) {
        this.a = (byte) 1;
        this.b = sffVar;
        this.c = tLObject;
        this.d = p71Var;
        this.e = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        flb flbVar = flb.b;
        jxb jxbVar = this.e;
        TLObject tLObject = this.c;
        p71 p71Var = this.d;
        sff sffVar = this.b;
        switch (b) {
            case 0:
                tff tffVar = sffVar.i;
                if (!loa.d(flbVar, tLObject) || jxbVar != null) {
                    tffVar.getClass();
                    r2 = false;
                }
                p71Var.a(Boolean.valueOf(r2));
                tffVar.getClass();
                break;
            case 1:
                tff tffVar2 = sffVar.i;
                boolean z = tLObject instanceof g8d;
                if (z) {
                    gg7.w1(tffVar2.a).d4((g8d) tLObject, false);
                }
                e51.a(tffVar2.a).b();
                p71Var.a(Boolean.valueOf(z && jxbVar == null));
                break;
            default:
                tff tffVar3 = sffVar.i;
                if (!loa.d(flbVar, tLObject) || jxbVar != null) {
                    tffVar3.getClass();
                    r2 = false;
                }
                p71Var.a(Boolean.valueOf(r2));
                tffVar3.getClass();
                break;
        }
    }

    public /* synthetic */ rff(sff sffVar, p71 p71Var, TLObject tLObject, jxb jxbVar, byte b) {
        this.a = b;
        this.b = sffVar;
        this.d = p71Var;
        this.c = tLObject;
        this.e = jxbVar;
    }
}
