// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class nh1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjf b;

    public /* synthetic */ nh1(xjf xjfVar, byte b) {
        this.a = b;
        this.b = xjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final xjf xjfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new oh1(tLObject, xjfVar, bvbVar));
                break;
            case 1:
                xjfVar.a(tLObject instanceof jhd ? ((jhd) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: tua
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        xjf xjfVar2 = xjfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof led)) {
                                    xjfVar2.a(0L);
                                    break;
                                } else {
                                    xjfVar2.a(Long.valueOf(((led) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    z = true;
                                    ut6.e0(yhf.w0).N1(jpdVar, true);
                                    if (!ut6.e0(yhf.w0).E0(jpdVar.set.id, true)) {
                                        ut6.e0(yhf.w0).j2(null, jpdVar, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                xjfVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: tua
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        xjf xjfVar2 = xjfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof led)) {
                                    xjfVar2.a(0L);
                                    break;
                                } else {
                                    xjfVar2.a(Long.valueOf(((led) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof jpd) {
                                    jpd jpdVar = (jpd) tLObject2;
                                    z = true;
                                    ut6.e0(yhf.w0).N1(jpdVar, true);
                                    if (!ut6.e0(yhf.w0).E0(jpdVar.set.id, true)) {
                                        ut6.e0(yhf.w0).j2(null, jpdVar, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                xjfVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
