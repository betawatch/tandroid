// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class to7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xjf c;

    public /* synthetic */ to7(int i, xjf xjfVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = xjfVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        final xjf xjfVar = this.c;
        final int i = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: uo7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        xjf xjfVar2 = xjfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b3) {
                            case 0:
                                svb p = tLObject2 instanceof xid ? vo7.p((xid) tLObject2) : null;
                                vo7.a(i2, p);
                                xjfVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof svb;
                                if (z) {
                                    vo7.a(i2, (svb) tLObject2);
                                }
                                if (xjfVar2 != null) {
                                    xjfVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: uo7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        xjf xjfVar2 = xjfVar;
                        int i2 = i;
                        TLObject tLObject2 = tLObject;
                        switch (b32) {
                            case 0:
                                svb p = tLObject2 instanceof xid ? vo7.p((xid) tLObject2) : null;
                                vo7.a(i2, p);
                                xjfVar2.a(Boolean.valueOf(p != null));
                                break;
                            default:
                                boolean z = tLObject2 instanceof svb;
                                if (z) {
                                    vo7.a(i2, (svb) tLObject2);
                                }
                                if (xjfVar2 != null) {
                                    xjfVar2.a(Boolean.valueOf(z));
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
