// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue9 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxa b;

    public /* synthetic */ ue9(oxa oxaVar, byte b) {
        this.a = b;
        this.b = oxaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final oxa oxaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: ve9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        oxa oxaVar2 = oxaVar;
                        switch (b3) {
                            case 0:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(e38.K4, oxaVar2);
                                break;
                            default:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(e38.K4, oxaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: ve9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        oxa oxaVar2 = oxaVar;
                        switch (b32) {
                            case 0:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(e38.K4, oxaVar2);
                                break;
                            default:
                                oxaVar2.e = SystemClock.elapsedRealtime();
                                oxaVar2.c = false;
                                if (j2 == -1) {
                                    oxaVar2.d = false;
                                    oxaVar2.b = 0L;
                                } else {
                                    oxaVar2.b = j2;
                                    oxaVar2.d = true;
                                }
                                e38.e().k(e38.K4, oxaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
