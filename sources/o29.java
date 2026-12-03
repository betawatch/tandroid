// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o29 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kka b;

    public /* synthetic */ o29(kka kkaVar, byte b) {
        this.a = b;
        this.b = kkaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final kka kkaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: p29
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        kka kkaVar2 = kkaVar;
                        switch (b3) {
                            case 0:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(ds7.E4, kkaVar2);
                                break;
                            default:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(ds7.E4, kkaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: p29
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        kka kkaVar2 = kkaVar;
                        switch (b32) {
                            case 0:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(ds7.E4, kkaVar2);
                                break;
                            default:
                                kkaVar2.e = SystemClock.elapsedRealtime();
                                kkaVar2.c = false;
                                if (j2 == -1) {
                                    kkaVar2.d = false;
                                    kkaVar2.b = 0L;
                                } else {
                                    kkaVar2.b = j2;
                                    kkaVar2.d = true;
                                }
                                ds7.e().k(ds7.E4, kkaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
