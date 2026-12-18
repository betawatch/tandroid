// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd9 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gwa b;

    public /* synthetic */ fd9(gwa gwaVar, byte b) {
        this.a = b;
        this.b = gwaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final gwa gwaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                cm.f3(new Runnable() { // from class: gd9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        gwa gwaVar2 = gwaVar;
                        switch (b3) {
                            case 0:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(v18.G4, gwaVar2);
                                break;
                            default:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(v18.G4, gwaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                cm.f3(new Runnable() { // from class: gd9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        gwa gwaVar2 = gwaVar;
                        switch (b32) {
                            case 0:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(v18.G4, gwaVar2);
                                break;
                            default:
                                gwaVar2.e = SystemClock.elapsedRealtime();
                                gwaVar2.c = false;
                                if (j2 == -1) {
                                    gwaVar2.d = false;
                                    gwaVar2.b = 0L;
                                } else {
                                    gwaVar2.b = j2;
                                    gwaVar2.d = true;
                                }
                                v18.e().k(v18.G4, gwaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
