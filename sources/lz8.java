// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz8 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jha b;

    public /* synthetic */ lz8(jha jhaVar, byte b) {
        this.a = b;
        this.b = jhaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final jha jhaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                gl.d3(new Runnable() { // from class: mz8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        jha jhaVar2 = jhaVar;
                        switch (b3) {
                            case 0:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(ep7.E4, jhaVar2);
                                break;
                            default:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(ep7.E4, jhaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                gl.d3(new Runnable() { // from class: mz8
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        jha jhaVar2 = jhaVar;
                        switch (b32) {
                            case 0:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(ep7.E4, jhaVar2);
                                break;
                            default:
                                jhaVar2.e = SystemClock.elapsedRealtime();
                                jhaVar2.c = false;
                                if (j2 == -1) {
                                    jhaVar2.d = false;
                                    jhaVar2.b = 0L;
                                } else {
                                    jhaVar2.b = j2;
                                    jhaVar2.d = true;
                                }
                                ep7.e().k(ep7.E4, jhaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
