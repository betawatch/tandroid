// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m79 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zoa b;

    public /* synthetic */ m79(zoa zoaVar, byte b) {
        this.a = b;
        this.b = zoaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final zoa zoaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: n79
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        zoa zoaVar2 = zoaVar;
                        switch (b3) {
                            case 0:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(ex7.K4, zoaVar2);
                                break;
                            default:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(ex7.K4, zoaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: n79
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        zoa zoaVar2 = zoaVar;
                        switch (b32) {
                            case 0:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(ex7.K4, zoaVar2);
                                break;
                            default:
                                zoaVar2.e = SystemClock.elapsedRealtime();
                                zoaVar2.c = false;
                                if (j2 == -1) {
                                    zoaVar2.d = false;
                                    zoaVar2.b = 0L;
                                } else {
                                    zoaVar2.b = j2;
                                    zoaVar2.d = true;
                                }
                                ex7.e().k(ex7.K4, zoaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
