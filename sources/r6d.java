// default package

import android.os.SystemClock;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r6d(byte b, Object obj, boolean z) {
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
                    j6d j6dVar = zVar.R;
                    if (j6dVar != null) {
                        if (!z) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - j6dVar.C > 60000) {
                                j6dVar.C = elapsedRealtime;
                                j6dVar.B = 0;
                            }
                            if (j6dVar.n) {
                                int i = j6dVar.B;
                                j6dVar.B = i + 1;
                                if (i < 2) {
                                    z2 = true;
                                }
                            }
                            j6dVar.n();
                            if (j6dVar.d != null) {
                                q9f.n(j6dVar, z2);
                            } else if (z2) {
                                j6dVar.a();
                            }
                            if (!z2) {
                                j6dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (j6dVar.n && j6dVar.m && !j6dVar.o) {
                                z2 = true;
                            }
                            j6dVar.n();
                            if (z2) {
                                if (j6dVar.d == null) {
                                    j6dVar.a();
                                    break;
                                } else {
                                    q9f.n(j6dVar, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                l18 l18Var = (l18) this.c;
                if (!this.b) {
                    l18Var.N0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
