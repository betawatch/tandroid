// default package

import android.os.SystemClock;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r7d(byte b, Object obj, boolean z) {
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
                    j7d j7dVar = zVar.R;
                    if (j7dVar != null) {
                        if (!z) {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (elapsedRealtime - j7dVar.C > 60000) {
                                j7dVar.C = elapsedRealtime;
                                j7dVar.B = 0;
                            }
                            if (j7dVar.n) {
                                int i = j7dVar.B;
                                j7dVar.B = i + 1;
                                if (i < 2) {
                                    z2 = true;
                                }
                            }
                            j7dVar.n();
                            if (j7dVar.d != null) {
                                raf.k(j7dVar, z2);
                            } else if (z2) {
                                j7dVar.a();
                            }
                            if (!z2) {
                                j7dVar.g("Widget engine stopped");
                                break;
                            }
                        } else {
                            if (j7dVar.n && j7dVar.m && !j7dVar.o) {
                                z2 = true;
                            }
                            j7dVar.n();
                            if (z2) {
                                if (j7dVar.d == null) {
                                    j7dVar.a();
                                    break;
                                } else {
                                    raf.k(j7dVar, true);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                c28 c28Var = (c28) this.c;
                if (!this.b) {
                    c28Var.R0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
