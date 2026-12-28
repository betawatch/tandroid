// default package

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class su0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv0 b;
    public final /* synthetic */ long c;

    public /* synthetic */ su0(bv0 bv0Var, long j, byte b) {
        this.a = b;
        this.b = bv0Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final bv0 bv0Var = this.b;
                final long j = this.c;
                nm.h3(new Runnable() { // from class: uu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        long j2 = j;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var2 = bv0Var;
                        switch (b2) {
                            case 0:
                                boolean z = tLObject2 instanceof egd;
                                HashMap hashMap = bv0Var2.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j2), (egd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j2), null);
                                }
                                bv0Var2.d.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var2.a).k(yv7.I3, Long.valueOf(j2));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof egd;
                                HashMap hashMap2 = bv0Var2.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j2), (egd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j2), null);
                                }
                                bv0Var2.b.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var2.a).k(yv7.I3, Long.valueOf(j2));
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final bv0 bv0Var2 = this.b;
                final long j2 = this.c;
                nm.h3(new Runnable() { // from class: uu0
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b22 = b2;
                        long j22 = j2;
                        TLObject tLObject2 = tLObject;
                        bv0 bv0Var22 = bv0Var2;
                        switch (b22) {
                            case 0:
                                boolean z = tLObject2 instanceof egd;
                                HashMap hashMap = bv0Var22.e;
                                if (z) {
                                    hashMap.put(Long.valueOf(j22), (egd) tLObject2);
                                } else {
                                    hashMap.put(Long.valueOf(j22), null);
                                }
                                bv0Var22.d.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var22.a).k(yv7.I3, Long.valueOf(j22));
                                break;
                            default:
                                boolean z2 = tLObject2 instanceof egd;
                                HashMap hashMap2 = bv0Var22.c;
                                if (z2) {
                                    hashMap2.put(Long.valueOf(j22), (egd) tLObject2);
                                } else {
                                    hashMap2.put(Long.valueOf(j22), null);
                                }
                                bv0Var22.b.put(Long.valueOf(j22), Long.valueOf(System.currentTimeMillis()));
                                yv7.f(bv0Var22.a).k(yv7.I3, Long.valueOf(j22));
                                break;
                        }
                    }
                });
                break;
        }
    }
}
