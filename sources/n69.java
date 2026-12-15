// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n69 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ioa b;

    public /* synthetic */ n69(ioa ioaVar, byte b) {
        this.a = b;
        this.b = ioaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final ioa ioaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: o69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        ioa ioaVar2 = ioaVar;
                        switch (b3) {
                            case 0:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(uv7.G4, ioaVar2);
                                break;
                            default:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(uv7.G4, ioaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: o69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        ioa ioaVar2 = ioaVar;
                        switch (b32) {
                            case 0:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(uv7.G4, ioaVar2);
                                break;
                            default:
                                ioaVar2.e = SystemClock.elapsedRealtime();
                                ioaVar2.c = false;
                                if (j2 == -1) {
                                    ioaVar2.d = false;
                                    ioaVar2.b = 0L;
                                } else {
                                    ioaVar2.b = j2;
                                    ioaVar2.d = true;
                                }
                                uv7.e().k(uv7.G4, ioaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
