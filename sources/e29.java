// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class e29 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nia b;

    public /* synthetic */ e29(nia niaVar, byte b) {
        this.a = b;
        this.b = niaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final nia niaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: f29
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        nia niaVar2 = niaVar;
                        switch (b3) {
                            case 0:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(ws7.K4, niaVar2);
                                break;
                            default:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(ws7.K4, niaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: f29
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        nia niaVar2 = niaVar;
                        switch (b32) {
                            case 0:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(ws7.K4, niaVar2);
                                break;
                            default:
                                niaVar2.e = SystemClock.elapsedRealtime();
                                niaVar2.c = false;
                                if (j2 == -1) {
                                    niaVar2.d = false;
                                    niaVar2.b = 0L;
                                } else {
                                    niaVar2.b = j2;
                                    niaVar2.d = true;
                                }
                                ws7.e().k(ws7.K4, niaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
