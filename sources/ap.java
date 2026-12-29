// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                bp bpVar = (bp) ((j75) ((d57) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = bpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    sza szaVar = (sza) arrayList.get(i);
                    if (szaVar != null) {
                        qva qvaVar = bpVar.a;
                        Long l = (Long) qvaVar.get(szaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                qvaVar.remove(szaVar);
                            }
                        }
                        long j2 = szaVar.i;
                        if (j2 == 0) {
                            szaVar.i = uptimeMillis;
                            szaVar.g(szaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            szaVar.i = uptimeMillis;
                            float f2 = szaVar.n;
                            tza tzaVar = szaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = tzaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = tzaVar.c(szaVar.b, szaVar.a, j4);
                                tza tzaVar2 = szaVar.m;
                                tzaVar2.i = szaVar.n;
                                szaVar.n = Float.MAX_VALUE;
                                r1 c2 = tzaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                szaVar.b = f;
                                szaVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = tzaVar.c(szaVar.b, szaVar.a, j3);
                                f = c3.a;
                                szaVar.b = f;
                                szaVar.a = c3.b;
                            }
                            float max = Math.max(f, szaVar.h);
                            szaVar.b = max;
                            szaVar.b = Math.min(max, szaVar.g);
                            float f3 = szaVar.a;
                            tza tzaVar3 = szaVar.m;
                            if (Math.abs(f3) >= tzaVar3.e || Math.abs(r9 - ((float) tzaVar3.i)) >= tzaVar3.d) {
                                z2 = false;
                            } else {
                                szaVar.b = (float) szaVar.m.i;
                                szaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(szaVar.b, szaVar.g);
                            szaVar.b = min;
                            float max2 = Math.max(min, szaVar.h);
                            szaVar.b = max2;
                            szaVar.g(max2);
                            if (z2) {
                                szaVar.e(false);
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
                    d57 d57Var = bpVar.d;
                    if (d57Var == null) {
                        d57Var = new d57(bpVar.c);
                        bpVar.d = d57Var;
                    }
                    ((Choreographer) d57Var.c).postFrameCallback((ap) d57Var.d);
                    break;
                }
                break;
            default:
                fle fleVar = ((hle) this.b).a;
                if (fleVar != null) {
                    Handler handler = fleVar.getHandler();
                    if (handler != null && fleVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((hle) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
