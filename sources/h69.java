// default package

import android.os.SystemClock;
import org.telegram.tgnet.RequestTimeDelegate;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h69 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ coa b;

    public /* synthetic */ h69(coa coaVar, byte b) {
        this.a = b;
        this.b = coaVar;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(final long j) {
        byte b = this.a;
        final coa coaVar = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                bm.f3(new Runnable() { // from class: i69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        long j2 = j;
                        coa coaVar2 = coaVar;
                        switch (b3) {
                            case 0:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(ov7.G4, coaVar2);
                                break;
                            default:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(ov7.G4, coaVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b3 = 1;
                bm.f3(new Runnable() { // from class: i69
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        long j2 = j;
                        coa coaVar2 = coaVar;
                        switch (b32) {
                            case 0:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(ov7.G4, coaVar2);
                                break;
                            default:
                                coaVar2.e = SystemClock.elapsedRealtime();
                                coaVar2.c = false;
                                if (j2 == -1) {
                                    coaVar2.d = false;
                                    coaVar2.b = 0L;
                                } else {
                                    coaVar2.b = j2;
                                    coaVar2.d = true;
                                }
                                ov7.e().k(ov7.G4, coaVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
