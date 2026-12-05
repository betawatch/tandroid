// default package

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                bo boVar = (bo) ((p35) ((z17) this.b).b).a;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = boVar.b;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                for (int i = 0; i < arrayList.size(); i++) {
                    axa axaVar = (axa) arrayList.get(i);
                    if (axaVar != null) {
                        xsa xsaVar = boVar.a;
                        Long l = (Long) xsaVar.get(axaVar);
                        if (l != null) {
                            if (l.longValue() < uptimeMillis2) {
                                xsaVar.remove(axaVar);
                            }
                        }
                        long j2 = axaVar.i;
                        if (j2 == 0) {
                            axaVar.i = uptimeMillis;
                            axaVar.g(axaVar.b);
                        } else {
                            long j3 = uptimeMillis - j2;
                            axaVar.i = uptimeMillis;
                            float f2 = axaVar.n;
                            bxa bxaVar = axaVar.m;
                            if (f2 != Float.MAX_VALUE) {
                                double d = bxaVar.i;
                                z = true;
                                long j4 = j3 / 2;
                                s1 c = bxaVar.c(axaVar.b, axaVar.a, j4);
                                bxa bxaVar2 = axaVar.m;
                                bxaVar2.i = axaVar.n;
                                axaVar.n = Float.MAX_VALUE;
                                s1 c2 = bxaVar2.c(c.a, c.b, j4);
                                f = c2.a;
                                axaVar.b = f;
                                axaVar.a = c2.b;
                            } else {
                                z = true;
                                s1 c3 = bxaVar.c(axaVar.b, axaVar.a, j3);
                                f = c3.a;
                                axaVar.b = f;
                                axaVar.a = c3.b;
                            }
                            float max = Math.max(f, axaVar.h);
                            axaVar.b = max;
                            axaVar.b = Math.min(max, axaVar.g);
                            float f3 = axaVar.a;
                            bxa bxaVar3 = axaVar.m;
                            if (Math.abs(f3) >= bxaVar3.e || Math.abs(r9 - ((float) bxaVar3.i)) >= bxaVar3.d) {
                                z2 = false;
                            } else {
                                axaVar.b = (float) axaVar.m.i;
                                axaVar.a = 0.0f;
                                z2 = z;
                            }
                            float min = Math.min(axaVar.b, axaVar.g);
                            axaVar.b = min;
                            float max2 = Math.max(min, axaVar.h);
                            axaVar.b = max2;
                            axaVar.g(max2);
                            if (z2) {
                                axaVar.e(false);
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
                    z17 z17Var = boVar.d;
                    if (z17Var == null) {
                        z17Var = new z17(boVar.c);
                        boVar.d = z17Var;
                    }
                    ((Choreographer) z17Var.c).postFrameCallback((ao) z17Var.d);
                    break;
                }
                break;
            default:
                rub rubVar = ((tub) this.b).a;
                if (rubVar != null) {
                    Handler handler = rubVar.getHandler();
                    if (handler != null && rubVar.b.get()) {
                        handler.sendMessage(handler.obtainMessage(0));
                    }
                    if (((tub) this.b).a.T) {
                        Choreographer.getInstance().postFrameCallback(this);
                        break;
                    }
                }
                break;
        }
    }
}
