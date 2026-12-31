// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cv6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw6 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cv6(cw6 cw6Var, int i, byte b) {
        this.a = b;
        this.b = cw6Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = 3;
        switch (this.a) {
            case 0:
                cw6 cw6Var = this.b;
                Long[] lArr = cw6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b2 = this.c;
                lArr[b2] = valueOf;
                if (!(tLObject instanceof hed)) {
                    if (tLObject instanceof ged) {
                        ged gedVar = (ged) tLObject;
                        cw6Var.H0[b2] = gedVar.hash;
                        cw6Var.I0[b2] = gedVar.statuses;
                        cw6Var.getMessagesStorage().a.b(new he4(cw6Var, b2, gedVar, (byte) 7));
                        pm.h3(new rv6(cw6Var, b));
                        break;
                    }
                } else {
                    cw6Var.L0[b2] = false;
                    break;
                }
                break;
            case 1:
                this.b.B1(this.c, tLObject instanceof pod ? ((pod) tLObject).gifs : null, true, 0, true);
                break;
            default:
                byte b3 = this.c;
                if (b3 == 3 || b3 == 7) {
                    if (tLObject instanceof lpd) {
                        r2 = ((lpd) tLObject).stickers;
                    }
                } else if (b3 == 2) {
                    if (tLObject instanceof wmd) {
                        r2 = ((wmd) tLObject).stickers;
                    }
                } else if (tLObject instanceof iod) {
                    r2 = ((iod) tLObject).stickers;
                }
                this.b.B1(b3, r2, false, 0, true);
                break;
        }
    }
}
