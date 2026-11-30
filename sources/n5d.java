// default package

import android.os.SystemClock;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n5d(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z zVar = (z) this.c;
                boolean z = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    boolean z2 = false;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    f5d f5dVar = zVar.R;
                    if (f5dVar != null) {
                        if (!z) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - f5dVar.C > 60000) {
                                f5dVar.C = elapsedRealtime;
                                f5dVar.B = 0;
                            }
                            if (f5dVar.n) {
                                int i = f5dVar.B;
                                f5dVar.B = i + 1;
                                if (i < 2) {
                                    z2 = true;
                                }
                            }
                            f5dVar.n();
                            if (f5dVar.d != null) {
                                o8f.n(f5dVar, z2);
                            } else if (z2) {
                                f5dVar.a();
                            }
                            if (!z2) {
                                f5dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (f5dVar.n && f5dVar.m && !f5dVar.o) {
                                z2 = true;
                            }
                            f5dVar.n();
                            if (z2) {
                                if (f5dVar.d == null) {
                                    f5dVar.a();
                                    break;
                                } else {
                                    o8f.n(f5dVar, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                h08 h08Var = (h08) this.c;
                if (!this.b) {
                    h08Var.N0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
