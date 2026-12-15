// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l69 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ goa b;

    public /* synthetic */ l69(goa goaVar, byte b) {
        this.a = b;
        this.b = goaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final goa goaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: m69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        goa goaVar2 = goaVar;
                        switch (b3) {
                            case 0:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(sv7.G4, goaVar2);
                                break;
                            default:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(sv7.G4, goaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: m69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        goa goaVar2 = goaVar;
                        switch (b32) {
                            case 0:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(sv7.G4, goaVar2);
                                break;
                            default:
                                goaVar2.e = SystemClock.elapsedRealtime();
                                goaVar2.c = false;
                                if (j2 == -1) {
                                    goaVar2.d = false;
                                    goaVar2.b = 0L;
                                } else {
                                    goaVar2.b = j2;
                                    goaVar2.d = true;
                                }
                                sv7.e().k(sv7.G4, goaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
