// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class np implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ np(Object obj, byte b) {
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
                op opVar = (op) ((jb5) ((fa7) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = opVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    a8b a8bVar = (a8b) arrayList.get(i);
                    if (a8bVar != null) {
                        y3b y3bVar = opVar.a;
                        Long l = (Long) y3bVar.get(a8bVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                y3bVar.remove(a8bVar);
                            }
                        }
                        long j2 = a8bVar.i;
                        if (j2 == 0) {
                            a8bVar.i = uptimeMillis;
                            a8bVar.g(a8bVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            a8bVar.i = uptimeMillis;
                            float f2 = a8bVar.n;
                            b8b b8bVar = a8bVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = b8bVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = b8bVar.c(a8bVar.b, a8bVar.a, j4);
                                b8b b8bVar2 = a8bVar.m;
                                b8bVar2.i = a8bVar.n;
                                a8bVar.n = Float.MAX_VALUE;
                                r1 c2 = b8bVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                a8bVar.b = f;
                                a8bVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = b8bVar.c(a8bVar.b, a8bVar.a, j3);
                                f = c3.a;
                                a8bVar.b = f;
                                a8bVar.a = c3.b;
                            }
                            float max = Math.max(f, a8bVar.h);
                            a8bVar.b = max;
                            a8bVar.b = Math.min(max, a8bVar.g);
                            float f3 = a8bVar.a;
                            b8b b8bVar3 = a8bVar.m;
                            if (Math.abs(f3) >= b8bVar3.e || Math.abs(r9 - ((float) b8bVar3.i)) >= b8bVar3.d) {
                                z2 = false;
                            } else {
                                a8bVar.b = (float) a8bVar.m.i;
                                a8bVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(a8bVar.b, a8bVar.g);
                            a8bVar.b = min;
                            float max2 = Math.max(min, a8bVar.h);
                            a8bVar.b = max2;
                            a8bVar.g(max2);
                            if (z2) {
                                a8bVar.e(false);
                            }
                        }
                    }
                }
                if (opVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    opVar.e = false;
                }
                if (arrayList.size() > 0) {
                    fa7 fa7Var = opVar.d;
                    if (fa7Var == null) {
                        fa7Var = new fa7(opVar.c);
                        opVar.d = fa7Var;
                    }
                    ((Choreographer) fa7Var.c).postFrameCallback((np) fa7Var.d);
                    break;
                }
                break;
            default:
                mpd mpdVar = ((opd) this.b).a;
                if (mpdVar != null) {
                    Handler handler = mpdVar.getHandler();
                    if (handler != null && mpdVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((opd) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
