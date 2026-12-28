// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u59 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ena b;

    public /* synthetic */ u59(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final ena enaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                nm.h3(new Runnable() { // from class: v59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        ena enaVar2 = enaVar;
                        switch (b3) {
                            case 0:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(yv7.K4, enaVar2);
                                break;
                            default:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(yv7.K4, enaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                nm.h3(new Runnable() { // from class: v59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        ena enaVar2 = enaVar;
                        switch (b32) {
                            case 0:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(yv7.K4, enaVar2);
                                break;
                            default:
                                enaVar2.e = SystemClock.elapsedRealtime();
                                enaVar2.c = false;
                                if (j2 == -1) {
                                    enaVar2.d = false;
                                    enaVar2.b = 0L;
                                } else {
                                    enaVar2.b = j2;
                                    enaVar2.d = true;
                                }
                                yv7.e().k(yv7.K4, enaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
