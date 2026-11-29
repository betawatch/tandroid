// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz8 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qha b;

    public /* synthetic */ uz8(qha qhaVar, byte b) {
        this.a = b;
        this.b = qhaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final qha qhaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hm.c3(new Runnable() { // from class: vz8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        qha qhaVar2 = qhaVar;
                        switch (b3) {
                            case 0:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(op7.E4, qhaVar2);
                                break;
                            default:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(op7.E4, qhaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hm.c3(new Runnable() { // from class: vz8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        qha qhaVar2 = qhaVar;
                        switch (b32) {
                            case 0:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(op7.E4, qhaVar2);
                                break;
                            default:
                                qhaVar2.e = SystemClock.elapsedRealtime();
                                qhaVar2.c = false;
                                if (j2 == -1) {
                                    qhaVar2.d = false;
                                    qhaVar2.b = 0L;
                                } else {
                                    qhaVar2.b = j2;
                                    qhaVar2.d = true;
                                }
                                op7.e().k(op7.E4, qhaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
