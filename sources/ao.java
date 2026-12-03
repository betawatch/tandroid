// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ao implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ao(Object obj, byte b) {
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
                bo boVar = (bo) ((vu2) ((p17) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = boVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    nva nvaVar = (nva) arrayList.get(i);
                    if (nvaVar != null) {
                        lra lraVar = boVar.a;
                        Long l = (Long) lraVar.get(nvaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                lraVar.remove(nvaVar);
                            }
                        }
                        long j2 = nvaVar.i;
                        if (j2 == 0) {
                            nvaVar.i = uptimeMillis;
                            nvaVar.g(nvaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            nvaVar.i = uptimeMillis;
                            float f2 = nvaVar.n;
                            ova ovaVar = nvaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = ovaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = ovaVar.c(nvaVar.b, nvaVar.a, j4);
                                ova ovaVar2 = nvaVar.m;
                                ovaVar2.i = nvaVar.n;
                                nvaVar.n = Float.MAX_VALUE;
                                s1 c2 = ovaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                nvaVar.b = f;
                                nvaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = ovaVar.c(nvaVar.b, nvaVar.a, j3);
                                f = c3.a;
                                nvaVar.b = f;
                                nvaVar.a = c3.b;
                            }
                            float max = Math.max(f, nvaVar.h);
                            nvaVar.b = max;
                            nvaVar.b = Math.min(max, nvaVar.g);
                            float f3 = nvaVar.a;
                            ova ovaVar3 = nvaVar.m;
                            if (Math.abs(f3) >= ovaVar3.e || Math.abs(r9 - ((float) ovaVar3.i)) >= ovaVar3.d) {
                                z2 = false;
                            } else {
                                nvaVar.b = (float) nvaVar.m.i;
                                nvaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(nvaVar.b, nvaVar.g);
                            nvaVar.b = min;
                            float max2 = Math.max(min, nvaVar.h);
                            nvaVar.b = max2;
                            nvaVar.g(max2);
                            if (z2) {
                                nvaVar.e(false);
                            }
                        }
                    }
                }
                if (boVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    boVar.e = false;
                }
                if (arrayList.size() > 0) {
                    p17 p17Var = boVar.d;
                    if (p17Var == null) {
                        p17Var = new p17(boVar.c);
                        boVar.d = p17Var;
                    }
                    ((Choreographer) p17Var.c).postFrameCallback((ao) p17Var.d);
                    break;
                }
                break;
            default:
                dtb dtbVar = ((ftb) this.b).a;
                if (dtbVar != null) {
                    Handler handler = dtbVar.getHandler();
                    if (handler != null && dtbVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((ftb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
