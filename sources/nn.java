// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class nn implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nn(Object obj, byte b) {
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
                on onVar = (on) ((o15) ((wz6) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = onVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    pta ptaVar = (pta) arrayList.get(i);
                    if (ptaVar != null) {
                        npa npaVar = onVar.a;
                        Long l = (Long) npaVar.get(ptaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                npaVar.remove(ptaVar);
                            }
                        }
                        long j2 = ptaVar.i;
                        if (j2 == 0) {
                            ptaVar.i = uptimeMillis;
                            ptaVar.g(ptaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            ptaVar.i = uptimeMillis;
                            float f2 = ptaVar.n;
                            qta qtaVar = ptaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = qtaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = qtaVar.c(ptaVar.b, ptaVar.a, j4);
                                qta qtaVar2 = ptaVar.m;
                                qtaVar2.i = ptaVar.n;
                                ptaVar.n = Float.MAX_VALUE;
                                s1 c2 = qtaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                ptaVar.b = f;
                                ptaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = qtaVar.c(ptaVar.b, ptaVar.a, j3);
                                f = c3.a;
                                ptaVar.b = f;
                                ptaVar.a = c3.b;
                            }
                            float max = Math.max(f, ptaVar.h);
                            ptaVar.b = max;
                            ptaVar.b = Math.min(max, ptaVar.g);
                            float f3 = ptaVar.a;
                            qta qtaVar3 = ptaVar.m;
                            if (Math.abs(f3) >= qtaVar3.e || Math.abs(r9 - ((float) qtaVar3.i)) >= qtaVar3.d) {
                                z2 = false;
                            } else {
                                ptaVar.b = (float) ptaVar.m.i;
                                ptaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(ptaVar.b, ptaVar.g);
                            ptaVar.b = min;
                            float max2 = Math.max(min, ptaVar.h);
                            ptaVar.b = max2;
                            ptaVar.g(max2);
                            if (z2) {
                                ptaVar.e(false);
                            }
                        }
                    }
                }
                if (onVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    onVar.e = false;
                }
                if (arrayList.size() > 0) {
                    wz6 wz6Var = onVar.d;
                    if (wz6Var == null) {
                        wz6Var = new wz6(onVar.c);
                        onVar.d = wz6Var;
                    }
                    ((Choreographer) wz6Var.c).postFrameCallback((nn) wz6Var.d);
                    break;
                }
                break;
            default:
                drb drbVar = ((frb) this.b).a;
                if (drbVar != null) {
                    Handler handler = drbVar.getHandler();
                    if (handler != null && drbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((frb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
