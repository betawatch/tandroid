// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                po poVar = (po) ((pv2) ((v37) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = poVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    mza mzaVar = (mza) arrayList.get(i);
                    if (mzaVar != null) {
                        lva lvaVar = poVar.a;
                        Long l = (Long) lvaVar.get(mzaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                lvaVar.remove(mzaVar);
                            }
                        }
                        long j2 = mzaVar.i;
                        if (j2 == 0) {
                            mzaVar.i = uptimeMillis;
                            mzaVar.g(mzaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            mzaVar.i = uptimeMillis;
                            float f2 = mzaVar.n;
                            nza nzaVar = mzaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = nzaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = nzaVar.c(mzaVar.b, mzaVar.a, j4);
                                nza nzaVar2 = mzaVar.m;
                                nzaVar2.i = mzaVar.n;
                                mzaVar.n = Float.MAX_VALUE;
                                s1 c2 = nzaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                mzaVar.b = f;
                                mzaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = nzaVar.c(mzaVar.b, mzaVar.a, j3);
                                f = c3.a;
                                mzaVar.b = f;
                                mzaVar.a = c3.b;
                            }
                            float max = Math.max(f, mzaVar.h);
                            mzaVar.b = max;
                            mzaVar.b = Math.min(max, mzaVar.g);
                            float f3 = mzaVar.a;
                            nza nzaVar3 = mzaVar.m;
                            if (Math.abs(f3) >= nzaVar3.e || Math.abs(r9 - ((float) nzaVar3.i)) >= nzaVar3.d) {
                                z2 = false;
                            } else {
                                mzaVar.b = (float) mzaVar.m.i;
                                mzaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(mzaVar.b, mzaVar.g);
                            mzaVar.b = min;
                            float max2 = Math.max(min, mzaVar.h);
                            mzaVar.b = max2;
                            mzaVar.g(max2);
                            if (z2) {
                                mzaVar.e(false);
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
                    v37 v37Var = poVar.d;
                    if (v37Var == null) {
                        v37Var = new v37(poVar.c);
                        poVar.d = v37Var;
                    }
                    ((Choreographer) v37Var.c).postFrameCallback((oo) v37Var.d);
                    break;
                }
                break;
            default:
                jxb jxbVar = ((lxb) this.b).a;
                if (jxbVar != null) {
                    Handler handler = jxbVar.getHandler();
                    if (handler != null && jxbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((lxb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
