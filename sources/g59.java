// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g59 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tma b;

    public /* synthetic */ g59(tma tmaVar, byte b) {
        this.a = b;
        this.b = tmaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final tma tmaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                am.f3(new Runnable() { // from class: h59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        tma tmaVar2 = tmaVar;
                        switch (b3) {
                            case 0:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(ru7.G4, tmaVar2);
                                break;
                            default:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(ru7.G4, tmaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                am.f3(new Runnable() { // from class: h59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        tma tmaVar2 = tmaVar;
                        switch (b32) {
                            case 0:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(ru7.G4, tmaVar2);
                                break;
                            default:
                                tmaVar2.e = SystemClock.elapsedRealtime();
                                tmaVar2.c = false;
                                if (j2 == -1) {
                                    tmaVar2.d = false;
                                    tmaVar2.b = 0L;
                                } else {
                                    tmaVar2.b = j2;
                                    tmaVar2.d = true;
                                }
                                ru7.e().k(ru7.G4, tmaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
