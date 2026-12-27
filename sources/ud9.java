// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud9 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ owa b;

    public /* synthetic */ ud9(owa owaVar, byte b) {
        this.a = b;
        this.b = owaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final owa owaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                an.h3(new Runnable() { // from class: vd9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        owa owaVar2 = owaVar;
                        switch (b3) {
                            case 0:
                                owaVar2.e = SystemClock.elapsedRealtime();
                                owaVar2.c = false;
                                if (j2 == -1) {
                                    owaVar2.d = false;
                                    owaVar2.b = 0L;
                                } else {
                                    owaVar2.b = j2;
                                    owaVar2.d = true;
                                }
                                q28.e().k(q28.K4, owaVar2);
                                break;
                            default:
                                owaVar2.e = SystemClock.elapsedRealtime();
                                owaVar2.c = false;
                                if (j2 == -1) {
                                    owaVar2.d = false;
                                    owaVar2.b = 0L;
                                } else {
                                    owaVar2.b = j2;
                                    owaVar2.d = true;
                                }
                                q28.e().k(q28.K4, owaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                an.h3(new Runnable() { // from class: vd9
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        owa owaVar2 = owaVar;
                        switch (b32) {
                            case 0:
                                owaVar2.e = SystemClock.elapsedRealtime();
                                owaVar2.c = false;
                                if (j2 == -1) {
                                    owaVar2.d = false;
                                    owaVar2.b = 0L;
                                } else {
                                    owaVar2.b = j2;
                                    owaVar2.d = true;
                                }
                                q28.e().k(q28.K4, owaVar2);
                                break;
                            default:
                                owaVar2.e = SystemClock.elapsedRealtime();
                                owaVar2.c = false;
                                if (j2 == -1) {
                                    owaVar2.d = false;
                                    owaVar2.b = 0L;
                                } else {
                                    owaVar2.b = j2;
                                    owaVar2.d = true;
                                }
                                q28.e().k(q28.K4, owaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
