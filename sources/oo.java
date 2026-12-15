// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class oo implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oo(Object obj, byte b) {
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
                po poVar = (po) ((pv2) ((w37) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    nza nzaVar = (nza) arrayList.get(i);
                    if (nzaVar != null) {
                        mva mvaVar = poVar.a;
                        Long l = (Long) mvaVar.get(nzaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                mvaVar.remove(nzaVar);
                            }
                        }
                        long j2 = nzaVar.i;
                        if (j2 == 0) {
                            nzaVar.i = uptimeMillis;
                            nzaVar.g(nzaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            nzaVar.i = uptimeMillis;
                            float f2 = nzaVar.n;
                            oza ozaVar = nzaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = ozaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = ozaVar.c(nzaVar.b, nzaVar.a, j4);
                                oza ozaVar2 = nzaVar.m;
                                ozaVar2.i = nzaVar.n;
                                nzaVar.n = Float.MAX_VALUE;
                                s1 c2 = ozaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                nzaVar.b = f;
                                nzaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = ozaVar.c(nzaVar.b, nzaVar.a, j3);
                                f = c3.a;
                                nzaVar.b = f;
                                nzaVar.a = c3.b;
                            }
                            float max = Math.max(f, nzaVar.h);
                            nzaVar.b = max;
                            nzaVar.b = Math.min(max, nzaVar.g);
                            float f3 = nzaVar.a;
                            oza ozaVar3 = nzaVar.m;
                            if (Math.abs(f3) >= ozaVar3.e || Math.abs(r9 - ((float) ozaVar3.i)) >= ozaVar3.d) {
                                z2 = false;
                            } else {
                                nzaVar.b = (float) nzaVar.m.i;
                                nzaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(nzaVar.b, nzaVar.g);
                            nzaVar.b = min;
                            float max2 = Math.max(min, nzaVar.h);
                            nzaVar.b = max2;
                            nzaVar.g(max2);
                            if (z2) {
                                nzaVar.e(false);
                            }
                        }
                    }
                }
                if (poVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    poVar.e = false;
                }
                if (arrayList.size() > 0) {
                    w37 w37Var = poVar.d;
                    if (w37Var == null) {
                        w37Var = new w37(poVar.c);
                        poVar.d = w37Var;
                    }
                    ((Choreographer) w37Var.c).postFrameCallback((oo) w37Var.d);
                    break;
                }
                break;
            default:
                lxb lxbVar = ((nxb) this.b).a;
                if (lxbVar != null) {
                    Handler handler = lxbVar.getHandler();
                    if (handler != null && lxbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((nxb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
