// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q59 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ana b;

    public /* synthetic */ q59(ana anaVar, byte b) {
        this.a = b;
        this.b = anaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final ana anaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: r59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        ana anaVar2 = anaVar;
                        switch (b3) {
                            case 0:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(dv7.G4, anaVar2);
                                break;
                            default:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(dv7.G4, anaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: r59
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        ana anaVar2 = anaVar;
                        switch (b32) {
                            case 0:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(dv7.G4, anaVar2);
                                break;
                            default:
                                anaVar2.e = SystemClock.elapsedRealtime();
                                anaVar2.c = false;
                                if (j2 == -1) {
                                    anaVar2.d = false;
                                    anaVar2.b = 0L;
                                } else {
                                    anaVar2.b = j2;
                                    anaVar2.d = true;
                                }
                                dv7.e().k(dv7.G4, anaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
