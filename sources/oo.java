// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                po poVar = (po) ((pv2) ((y37) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    pza pzaVar = (pza) arrayList.get(i);
                    if (pzaVar != null) {
                        ova ovaVar = poVar.a;
                        Long l = (Long) ovaVar.get(pzaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                ovaVar.remove(pzaVar);
                            }
                        }
                        long j2 = pzaVar.i;
                        if (j2 == 0) {
                            pzaVar.i = uptimeMillis;
                            pzaVar.g(pzaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            pzaVar.i = uptimeMillis;
                            float f2 = pzaVar.n;
                            qza qzaVar = pzaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = qzaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = qzaVar.c(pzaVar.b, pzaVar.a, j4);
                                qza qzaVar2 = pzaVar.m;
                                qzaVar2.i = pzaVar.n;
                                pzaVar.n = Float.MAX_VALUE;
                                s1 c2 = qzaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                pzaVar.b = f;
                                pzaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = qzaVar.c(pzaVar.b, pzaVar.a, j3);
                                f = c3.a;
                                pzaVar.b = f;
                                pzaVar.a = c3.b;
                            }
                            float max = Math.max(f, pzaVar.h);
                            pzaVar.b = max;
                            pzaVar.b = Math.min(max, pzaVar.g);
                            float f3 = pzaVar.a;
                            qza qzaVar3 = pzaVar.m;
                            if (Math.abs(f3) >= qzaVar3.e || Math.abs(r9 - ((float) qzaVar3.i)) >= qzaVar3.d) {
                                z2 = false;
                            } else {
                                pzaVar.b = (float) pzaVar.m.i;
                                pzaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(pzaVar.b, pzaVar.g);
                            pzaVar.b = min;
                            float max2 = Math.max(min, pzaVar.h);
                            pzaVar.b = max2;
                            pzaVar.g(max2);
                            if (z2) {
                                pzaVar.e(false);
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
                    y37 y37Var = poVar.d;
                    if (y37Var == null) {
                        y37Var = new y37(poVar.c);
                        poVar.d = y37Var;
                    }
                    ((Choreographer) y37Var.c).postFrameCallback((oo) y37Var.d);
                    break;
                }
                break;
            default:
                nxb nxbVar = ((pxb) this.b).a;
                if (nxbVar != null) {
                    Handler handler = nxbVar.getHandler();
                    if (handler != null && nxbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((pxb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
