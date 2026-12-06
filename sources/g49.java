// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g49 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ema b;

    public /* synthetic */ g49(ema emaVar, byte b) {
        this.a = b;
        this.b = emaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final ema emaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                ul.e3(new Runnable() { // from class: h49
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        ema emaVar2 = emaVar;
                        switch (b3) {
                            case 0:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(yt7.G4, emaVar2);
                                break;
                            default:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(yt7.G4, emaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                ul.e3(new Runnable() { // from class: h49
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        ema emaVar2 = emaVar;
                        switch (b32) {
                            case 0:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(yt7.G4, emaVar2);
                                break;
                            default:
                                emaVar2.e = SystemClock.elapsedRealtime();
                                emaVar2.c = false;
                                if (j2 == -1) {
                                    emaVar2.d = false;
                                    emaVar2.b = 0L;
                                } else {
                                    emaVar2.b = j2;
                                    emaVar2.d = true;
                                }
                                yt7.e().k(yt7.G4, emaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
