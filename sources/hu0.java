// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hu0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hu0(qu0 qu0Var, long j, byte b) {
        this.a = b;
        this.b = qu0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, jxb jxbVar) {
        switch (this.a) {
            case 0:
                final byte b = 1;
                final qu0 qu0Var = this.b;
                final long j = this.c;
                pm.h3(new Runnable() { // from class: ju0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        qu0 qu0Var2 = qu0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof rrd;
                                HashMap hashMap = qu0Var2.c;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (rrd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                qu0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                ws7.f(qu0Var2.a).k(ws7.I3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof rrd;
                                HashMap hashMap2 = qu0Var2.e;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (rrd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                qu0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                ws7.f(qu0Var2.a).k(ws7.I3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 0;
                final qu0 qu0Var2 = this.b;
                final long j2 = this.c;
                pm.h3(new Runnable() { // from class: ju0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        qu0 qu0Var22 = qu0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof rrd;
                                HashMap hashMap = qu0Var22.c;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (rrd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                qu0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                ws7.f(qu0Var22.a).k(ws7.I3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof rrd;
                                HashMap hashMap2 = qu0Var22.e;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (rrd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                qu0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                ws7.f(qu0Var22.a).k(ws7.I3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
