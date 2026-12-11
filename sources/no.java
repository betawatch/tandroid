// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class no implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ no(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        float f;
        boolean z2;
        switch (this.a) {
            case 0:
                oo ooVar = (oo) ((a55) ((x27) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = ooVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    zxa zxaVar = (zxa) arrayList.get(i);
                    if (zxaVar != null) {
                        aua auaVar = ooVar.a;
                        Long l = (Long) auaVar.get(zxaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                auaVar.remove(zxaVar);
                            }
                        }
                        long j2 = zxaVar.i;
                        if (j2 == 0) {
                            zxaVar.i = uptimeMillis;
                            zxaVar.g(zxaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            zxaVar.i = uptimeMillis;
                            float f2 = zxaVar.n;
                            aya ayaVar = zxaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = ayaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = ayaVar.c(zxaVar.b, zxaVar.a, j4);
                                aya ayaVar2 = zxaVar.m;
                                ayaVar2.i = zxaVar.n;
                                zxaVar.n = Float.MAX_VALUE;
                                s1 c2 = ayaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                zxaVar.b = f;
                                zxaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = ayaVar.c(zxaVar.b, zxaVar.a, j3);
                                f = c3.a;
                                zxaVar.b = f;
                                zxaVar.a = c3.b;
                            }
                            float max = Math.max(f, zxaVar.h);
                            zxaVar.b = max;
                            zxaVar.b = Math.min(max, zxaVar.g);
                            float f3 = zxaVar.a;
                            aya ayaVar3 = zxaVar.m;
                            if (Math.abs(f3) >= ayaVar3.e || Math.abs(r9 - ((float) ayaVar3.i)) >= ayaVar3.d) {
                                z2 = false;
                            } else {
                                zxaVar.b = (float) zxaVar.m.i;
                                zxaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(zxaVar.b, zxaVar.g);
                            zxaVar.b = min;
                            float max2 = Math.max(min, zxaVar.h);
                            zxaVar.b = max2;
                            zxaVar.g(max2);
                            if (z2) {
                                zxaVar.e(false);
                            }
                        }
                    }
                }
                if (ooVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    ooVar.e = false;
                }
                if (arrayList.size() > 0) {
                    x27 x27Var = ooVar.d;
                    if (x27Var == null) {
                        x27Var = new x27(ooVar.c);
                        ooVar.d = x27Var;
                    }
                    ((Choreographer) x27Var.c).postFrameCallback((no) x27Var.d);
                    break;
                }
                break;
            default:
                pvb pvbVar = ((rvb) this.b).a;
                if (pvbVar != null) {
                    Handler handler = pvbVar.getHandler();
                    if (handler != null && pvbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((rvb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
