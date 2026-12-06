// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class go implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ go(Object obj, byte b) {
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
                ho hoVar = (ho) ((v35) ((f27) this.b).b).b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = hoVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    jxa jxaVar = (jxa) arrayList.get(i);
                    if (jxaVar != null) {
                        kta ktaVar = hoVar.a;
                        Long l = (Long) ktaVar.get(jxaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                ktaVar.remove(jxaVar);
                            }
                        }
                        long j2 = jxaVar.i;
                        if (j2 == 0) {
                            jxaVar.i = uptimeMillis;
                            jxaVar.g(jxaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            jxaVar.i = uptimeMillis;
                            float f2 = jxaVar.n;
                            kxa kxaVar = jxaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = kxaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = kxaVar.c(jxaVar.b, jxaVar.a, j4);
                                kxa kxaVar2 = jxaVar.m;
                                kxaVar2.i = jxaVar.n;
                                jxaVar.n = Float.MAX_VALUE;
                                s1 c2 = kxaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                jxaVar.b = f;
                                jxaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = kxaVar.c(jxaVar.b, jxaVar.a, j3);
                                f = c3.a;
                                jxaVar.b = f;
                                jxaVar.a = c3.b;
                            }
                            float max = Math.max(f, jxaVar.h);
                            jxaVar.b = max;
                            jxaVar.b = Math.min(max, jxaVar.g);
                            float f3 = jxaVar.a;
                            kxa kxaVar3 = jxaVar.m;
                            if (Math.abs(f3) >= kxaVar3.e || Math.abs(r9 - ((float) kxaVar3.i)) >= kxaVar3.d) {
                                z2 = false;
                            } else {
                                jxaVar.b = (float) jxaVar.m.i;
                                jxaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(jxaVar.b, jxaVar.g);
                            jxaVar.b = min;
                            float max2 = Math.max(min, jxaVar.h);
                            jxaVar.b = max2;
                            jxaVar.g(max2);
                            if (z2) {
                                jxaVar.e(false);
                            }
                        }
                    }
                }
                if (hoVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    hoVar.e = false;
                }
                if (arrayList.size() > 0) {
                    f27 f27Var = hoVar.d;
                    if (f27Var == null) {
                        f27Var = new f27(hoVar.c);
                        hoVar.d = f27Var;
                    }
                    ((Choreographer) f27Var.c).postFrameCallback((go) f27Var.d);
                    break;
                }
                break;
            default:
                yub yubVar = ((avb) this.b).a;
                if (yubVar != null) {
                    Handler handler = yubVar.getHandler();
                    if (handler != null && yubVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((avb) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
