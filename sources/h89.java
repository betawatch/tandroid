// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h89 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gqa b;

    public /* synthetic */ h89(gqa gqaVar, byte b) {
        this.a = b;
        this.b = gqaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final gqa gqaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: i89
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        gqa gqaVar2 = gqaVar;
                        switch (b3) {
                            case 0:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(xw7.J4, gqaVar2);
                                break;
                            default:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(xw7.J4, gqaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.g3(new Runnable() { // from class: i89
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        gqa gqaVar2 = gqaVar;
                        switch (b32) {
                            case 0:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(xw7.J4, gqaVar2);
                                break;
                            default:
                                gqaVar2.e = SystemClock.elapsedRealtime();
                                gqaVar2.c = false;
                                if (j2 == -1) {
                                    gqaVar2.d = false;
                                    gqaVar2.b = 0L;
                                } else {
                                    gqaVar2.b = j2;
                                    gqaVar2.d = true;
                                }
                                xw7.e().k(xw7.J4, gqaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
