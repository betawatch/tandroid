// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p29 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lka b;

    public /* synthetic */ p29(lka lkaVar, byte b) {
        this.a = b;
        this.b = lkaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final lka lkaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ol.d3(new Runnable() { // from class: q29
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        lka lkaVar2 = lkaVar;
                        switch (b3) {
                            case 0:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(es7.E4, lkaVar2);
                                break;
                            default:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(es7.E4, lkaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                ol.d3(new Runnable() { // from class: q29
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        lka lkaVar2 = lkaVar;
                        switch (b32) {
                            case 0:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(es7.E4, lkaVar2);
                                break;
                            default:
                                lkaVar2.e = SystemClock.elapsedRealtime();
                                lkaVar2.c = false;
                                if (j2 == -1) {
                                    lkaVar2.d = false;
                                    lkaVar2.b = 0L;
                                } else {
                                    lkaVar2.b = j2;
                                    lkaVar2.d = true;
                                }
                                es7.e().k(es7.E4, lkaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
