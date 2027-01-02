// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ts6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ts6(ut6 ut6Var, int i, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = 3;
        switch (this.a) {
            case 0:
                ut6 ut6Var = this.b;
                Long[] lArr = ut6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b2 = this.c;
                lArr[b2] = valueOf;
                if (!(tLObject instanceof ked)) {
                    if (tLObject instanceof jed) {
                        jed jedVar = (jed) tLObject;
                        ut6Var.H0[b2] = jedVar.hash;
                        ut6Var.I0[b2] = jedVar.statuses;
                        ut6Var.getMessagesStorage().a.b(new oc4(ut6Var, b2, jedVar, (byte) 6));
                        pm.h3(new kt6(ut6Var, b));
                        break;
                    }
                } else {
                    ut6Var.L0[b2] = false;
                    break;
                }
                break;
            case 1:
                this.b.B1(this.c, tLObject instanceof uod ? ((uod) tLObject).gifs : null, true, 0, true);
                break;
            default:
                byte b3 = this.c;
                if (b3 == 3 || b3 == 7) {
                    if (tLObject instanceof rpd) {
                        r1 = ((rpd) tLObject).stickers;
                    }
                } else if (b3 == 2) {
                    if (tLObject instanceof bnd) {
                        r1 = ((bnd) tLObject).stickers;
                    }
                } else if (tLObject instanceof nod) {
                    r1 = ((nod) tLObject).stickers;
                }
                this.b.B1(b3, r1, false, 0, true);
                break;
        }
    }
}
