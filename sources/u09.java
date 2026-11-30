// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u09 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pia b;

    public /* synthetic */ u09(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final pia piaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                hl.d3(new Runnable() { // from class: v09
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        pia piaVar2 = piaVar;
                        switch (b3) {
                            case 0:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(lq7.E4, piaVar2);
                                break;
                            default:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(lq7.E4, piaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                hl.d3(new Runnable() { // from class: v09
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        pia piaVar2 = piaVar;
                        switch (b32) {
                            case 0:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(lq7.E4, piaVar2);
                                break;
                            default:
                                piaVar2.e = SystemClock.elapsedRealtime();
                                piaVar2.c = false;
                                if (j2 == -1) {
                                    piaVar2.d = false;
                                    piaVar2.b = 0L;
                                } else {
                                    piaVar2.b = j2;
                                    piaVar2.d = true;
                                }
                                lq7.e().k(lq7.E4, piaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
