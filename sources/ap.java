// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ap implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ap(Object obj, byte b) {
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
                bp bpVar = (bp) ((i75) ((w37) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = bpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    xxa xxaVar = (xxa) arrayList.get(i);
                    if (xxaVar != null) {
                        wta wtaVar = bpVar.a;
                        Long l = (Long) wtaVar.get(xxaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                wtaVar.remove(xxaVar);
                            }
                        }
                        long j2 = xxaVar.i;
                        if (j2 == 0) {
                            xxaVar.i = uptimeMillis;
                            xxaVar.g(xxaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            xxaVar.i = uptimeMillis;
                            float f2 = xxaVar.n;
                            yxa yxaVar = xxaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = yxaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = yxaVar.c(xxaVar.b, xxaVar.a, j4);
                                yxa yxaVar2 = xxaVar.m;
                                yxaVar2.i = xxaVar.n;
                                xxaVar.n = Float.MAX_VALUE;
                                r1 c2 = yxaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                xxaVar.b = f;
                                xxaVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = yxaVar.c(xxaVar.b, xxaVar.a, j3);
                                f = c3.a;
                                xxaVar.b = f;
                                xxaVar.a = c3.b;
                            }
                            float max = Math.max(f, xxaVar.h);
                            xxaVar.b = max;
                            xxaVar.b = Math.min(max, xxaVar.g);
                            float f3 = xxaVar.a;
                            yxa yxaVar3 = xxaVar.m;
                            if (Math.abs(f3) >= yxaVar3.e || Math.abs(r9 - ((float) yxaVar3.i)) >= yxaVar3.d) {
                                z2 = false;
                            } else {
                                xxaVar.b = (float) xxaVar.m.i;
                                xxaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(xxaVar.b, xxaVar.g);
                            xxaVar.b = min;
                            float max2 = Math.max(min, xxaVar.h);
                            xxaVar.b = max2;
                            xxaVar.g(max2);
                            if (z2) {
                                xxaVar.e(false);
                            }
                        }
                    }
                }
                if (bpVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    bpVar.e = false;
                }
                if (arrayList.size() > 0) {
                    w37 w37Var = bpVar.d;
                    if (w37Var == null) {
                        w37Var = new w37(bpVar.c);
                        bpVar.d = w37Var;
                    }
                    ((Choreographer) w37Var.c).postFrameCallback((ap) w37Var.d);
                    break;
                }
                break;
            default:
                hie hieVar = ((jie) this.b).a;
                if (hieVar != null) {
                    Handler handler = hieVar.getHandler();
                    if (handler != null && hieVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((jie) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
