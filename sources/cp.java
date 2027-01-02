// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cp implements Choreographer.FrameCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp(Object obj, byte b) {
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
                dp dpVar = (dp) ((t25) ((yy6) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = dpVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    eoa eoaVar = (eoa) arrayList.get(i);
                    if (eoaVar != null) {
                        cka ckaVar = dpVar.a;
                        Long l = (Long) ckaVar.get(eoaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                ckaVar.remove(eoaVar);
                            }
                        }
                        long j2 = eoaVar.i;
                        if (j2 == 0) {
                            eoaVar.i = uptimeMillis;
                            eoaVar.g(eoaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            eoaVar.i = uptimeMillis;
                            float f2 = eoaVar.n;
                            foa foaVar = eoaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = foaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                r1 c = foaVar.c(eoaVar.b, eoaVar.a, j4);
                                foa foaVar2 = eoaVar.m;
                                foaVar2.i = eoaVar.n;
                                eoaVar.n = Float.MAX_VALUE;
                                r1 c2 = foaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                eoaVar.b = f;
                                eoaVar.a = c2.b;
                            } else {
                                z = true;
                                r1 c3 = foaVar.c(eoaVar.b, eoaVar.a, j3);
                                f = c3.a;
                                eoaVar.b = f;
                                eoaVar.a = c3.b;
                            }
                            float max = Math.max(f, eoaVar.h);
                            eoaVar.b = max;
                            eoaVar.b = Math.min(max, eoaVar.g);
                            float f3 = eoaVar.a;
                            foa foaVar3 = eoaVar.m;
                            if (Math.abs(f3) >= foaVar3.e || Math.abs(r9 - ((float) foaVar3.i)) >= foaVar3.d) {
                                z2 = false;
                            } else {
                                eoaVar.b = (float) eoaVar.m.i;
                                eoaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(eoaVar.b, eoaVar.g);
                            eoaVar.b = min;
                            float max2 = Math.max(min, eoaVar.h);
                            eoaVar.b = max2;
                            eoaVar.g(max2);
                            if (z2) {
                                eoaVar.e(false);
                            }
                        }
                    }
                }
                if (dpVar.e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    dpVar.e = false;
                }
                if (arrayList.size() > 0) {
                    yy6 yy6Var = dpVar.d;
                    if (yy6Var == null) {
                        yy6Var = new yy6(dpVar.c);
                        dpVar.d = yy6Var;
                    }
                    ((Choreographer) yy6Var.c).postFrameCallback((cp) yy6Var.d);
                    break;
                }
                break;
            default:
                lue lueVar = ((nue) this.b).a;
                if (lueVar != null) {
                    Handler handler = lueVar.getHandler();
                    if (handler != null && lueVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((nue) this.b).a.W) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
