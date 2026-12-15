// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k69 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ foa b;

    public /* synthetic */ k69(foa foaVar, byte b) {
        this.a = b;
        this.b = foaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final foa foaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: l69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        foa foaVar2 = foaVar;
                        switch (b3) {
                            case 0:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(rv7.G4, foaVar2);
                                break;
                            default:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(rv7.G4, foaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: l69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        foa foaVar2 = foaVar;
                        switch (b32) {
                            case 0:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(rv7.G4, foaVar2);
                                break;
                            default:
                                foaVar2.e = SystemClock.elapsedRealtime();
                                foaVar2.c = false;
                                if (j2 == -1) {
                                    foaVar2.d = false;
                                    foaVar2.b = 0L;
                                } else {
                                    foaVar2.b = j2;
                                    foaVar2.d = true;
                                }
                                rv7.e().k(rv7.G4, foaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
