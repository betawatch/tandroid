// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class th1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;

    public /* synthetic */ th1(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final yjf yjfVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new uh1(tLObject, yjfVar, jxbVar));
                break;
            case 1:
                yjfVar.a(tLObject instanceof ghd ? ((ghd) tLObject).participant : null);
                break;
            case 2:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: rza
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b3 = b2;
                        yjf yjfVar2 = yjfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                if (!(tLObject2 instanceof ied)) {
                                    yjfVar2.a(0L);
                                    break;
                                } else {
                                    yjfVar2.a(Long.valueOf(((ied) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    z = true;
                                    cw6.e0(zhf.w0).N1(dpdVar, true);
                                    if (!cw6.e0(zhf.w0).E0(dpdVar.set.id, true)) {
                                        cw6.e0(zhf.w0).j2(null, dpdVar, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                yjfVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: rza
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        byte b32 = b3;
                        yjf yjfVar2 = yjfVar;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                if (!(tLObject2 instanceof ied)) {
                                    yjfVar2.a(0L);
                                    break;
                                } else {
                                    yjfVar2.a(Long.valueOf(((ied) tLObject2).stars_amount));
                                    break;
                                }
                            default:
                                if (tLObject2 instanceof dpd) {
                                    dpd dpdVar = (dpd) tLObject2;
                                    z = true;
                                    cw6.e0(zhf.w0).N1(dpdVar, true);
                                    if (!cw6.e0(zhf.w0).E0(dpdVar.set.id, true)) {
                                        cw6.e0(zhf.w0).j2(null, dpdVar, 2, null, false, false);
                                    }
                                } else {
                                    z = false;
                                }
                                yjfVar2.a(Boolean.valueOf(z));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
