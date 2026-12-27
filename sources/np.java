// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                op opVar = (op) ((kb5) ((ta7) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = opVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    z8b z8bVar = (z8b) arrayList.get(i);
                    if (z8bVar != null) {
                        x4b x4bVar = opVar.a;
                        Long l = (Long) x4bVar.get(z8bVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                x4bVar.remove(z8bVar);
                            }
                        }
                        long j2 = z8bVar.i;
                        if (j2 == 0) {
                            z8bVar.i = uptimeMillis;
                            z8bVar.g(z8bVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            z8bVar.i = uptimeMillis;
                            float f2 = z8bVar.n;
                            a9b a9bVar = z8bVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = a9bVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = a9bVar.c(z8bVar.b, z8bVar.a, j4);
                                a9b a9bVar2 = z8bVar.m;
                                a9bVar2.i = z8bVar.n;
                                z8bVar.n = Float.MAX_VALUE;
                                r1 c2 = a9bVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                z8bVar.b = f;
                                z8bVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = a9bVar.c(z8bVar.b, z8bVar.a, j3);
                                f = c3.a;
                                z8bVar.b = f;
                                z8bVar.a = c3.b;
                            }
                            float max = Math.max(f, z8bVar.h);
                            z8bVar.b = max;
                            z8bVar.b = Math.min(max, z8bVar.g);
                            float f3 = z8bVar.a;
                            a9b a9bVar3 = z8bVar.m;
                            if (Math.abs(f3) >= a9bVar3.e || Math.abs(r9 - ((float) a9bVar3.i)) >= a9bVar3.d) {
                                z2 = false;
                            } else {
                                z8bVar.b = (float) z8bVar.m.i;
                                z8bVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(z8bVar.b, z8bVar.g);
                            z8bVar.b = min;
                            float max2 = Math.max(min, z8bVar.h);
                            z8bVar.b = max2;
                            z8bVar.g(max2);
                            if (z2) {
                                z8bVar.e(false);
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
                    ta7 ta7Var = opVar.d;
                    if (ta7Var == null) {
                        ta7Var = new ta7(opVar.c);
                        opVar.d = ta7Var;
                    }
                    ((Choreographer) ta7Var.c).postFrameCallback((np) ta7Var.d);
                    break;
                }
                break;
            default:
                vqd vqdVar = ((xqd) this.b).a;
                if (vqdVar != null) {
                    Handler handler = vqdVar.getHandler();
                    if (handler != null && vqdVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((xqd) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
