// default package

import android.os.SystemClock;
import android.view.animation.AnimationUtils;
import java.util.Arrays;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class px5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ px5(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        float f2;
        float f3;
        boolean z;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                s sVar = this.b;
                sVar.X1 = false;
                if (sVar.W != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    float min = sVar.b2 != 0 ? Math.min(0.033f, (uptimeMillis - r14) / 1000.0f) : 0.016666668f;
                    sVar.b2 = uptimeMillis;
                    float[] fArr = lz9.c[sVar.U1];
                    float[] fArr2 = new float[sVar.V1.length];
                    int i = 0;
                    boolean z3 = false;
                    while (true) {
                        float[] fArr3 = sVar.V1;
                        if (i >= fArr3.length) {
                            if (!z3) {
                                System.arraycopy(fArr, 0, fArr3, 0, fArr3.length);
                                Arrays.fill(sVar.W1, 0.0f);
                                float[] fArr4 = sVar.U1 == 0 ? null : (float[]) fArr.clone();
                                ix9 ix9Var = sVar.W.l;
                                ix9Var.t1 = fArr4;
                                yx9 yx9Var = ix9Var.v;
                                if (yx9Var != null) {
                                    yx9Var.j0 = fArr4;
                                }
                                sVar.setShownShape(fArr4);
                                if (fArr4 != null && sVar.N()) {
                                    z2 = true;
                                }
                                sVar.setShapeMorphByView(z2);
                                break;
                            } else {
                                sVar.setShapeMorphByView(sVar.N());
                                ix9 ix9Var2 = sVar.W.l;
                                ix9Var2.t1 = fArr2;
                                yx9 yx9Var2 = ix9Var2.v;
                                if (yx9Var2 != null) {
                                    yx9Var2.j0 = fArr2;
                                }
                                sVar.setShownShape(fArr2);
                                sVar.X1 = true;
                                sVar.postOnAnimation(this);
                                break;
                            }
                        } else {
                            float[] fArr5 = sVar.W1;
                            float f4 = fArr5[i];
                            float f5 = ((((fArr[i] - fArr3[i]) * 186.57097f) - (27.318197f * f4)) * min) + f4;
                            fArr5[i] = f5;
                            float f6 = (f5 * min) + fArr3[i];
                            fArr3[i] = f6;
                            if (Math.abs(fArr[i] - f6) > 0.0015f || Math.abs(sVar.W1[i]) > 0.01f) {
                                z3 = true;
                            }
                            fArr2[i] = Math.min(1.0f, sVar.V1[i]);
                            i++;
                        }
                    }
                }
                break;
            default:
                s sVar2 = this.b;
                sVar2.s1 = false;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                float min2 = sVar2.q1 != 0 ? Math.min(0.033f, (uptimeMillis2 - r14) / 1000.0f) : 0.016666668f;
                sVar2.q1 = uptimeMillis2;
                float f7 = sVar2.d1;
                float f8 = sVar2.e1;
                if (sVar2.a1) {
                    f = 0.24f;
                    f2 = 0.8f;
                    f3 = 1.0f;
                } else {
                    f = 0.18f;
                    f2 = 1.0f;
                    f3 = 0.0f;
                }
                float[] P = s.P(f7, f8, f3, f, f2, min2);
                float f9 = P[0];
                sVar2.d1 = f9;
                sVar2.e1 = P[1];
                if (Math.abs(f9 - (sVar2.a1 ? 1.0f : 0.0f)) > 0.002f || Math.abs(sVar2.e1) > 0.01f) {
                    z = true;
                } else {
                    sVar2.d1 = sVar2.a1 ? 1.0f : 0.0f;
                    z = false;
                }
                if (!sVar2.k1) {
                    float b = d0i.b(0.44f, sVar2.c1);
                    float c = d0i.c(0.44f, sVar2.c1);
                    float[] P2 = s.P(sVar2.f1, sVar2.h1, b, 0.42f, 0.86f, min2);
                    sVar2.f1 = P2[0];
                    sVar2.h1 = P2[1];
                    float[] P3 = s.P(sVar2.g1, sVar2.i1, c, 0.42f, 0.86f, min2);
                    sVar2.g1 = P3[0];
                    sVar2.i1 = P3[1];
                    sVar2.f1 = Math.max(0.19800001f, Math.min(0.802f, sVar2.f1));
                    sVar2.g1 = Math.max(0.1872f, Math.min(0.7912f, sVar2.g1));
                    if (Math.abs(sVar2.g1 - c) + Math.abs(sVar2.f1 - b) <= 0.001f) {
                        if (Math.abs(sVar2.i1) + Math.abs(sVar2.h1) <= 0.01f) {
                            sVar2.f1 = b;
                            sVar2.g1 = c;
                        }
                    }
                    z = true;
                }
                float f10 = sVar2.b1 ? 1.0f : 0.0f;
                if (sVar2.u1 != 0) {
                    float min3 = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar2.u1) / 460.0f);
                    float f11 = sVar2.v1;
                    sVar2.j1 = (qz9.d(min3, 0.3f, 0.0f, 0.2f) * (f10 - f11)) + f11;
                    if (min3 >= 1.0f) {
                        sVar2.j1 = f10;
                        sVar2.u1 = 0L;
                    } else {
                        z = true;
                    }
                } else if (sVar2.j1 != f10) {
                    sVar2.j1 = f10;
                }
                sVar2.I();
                sVar2.W();
                sVar2.V();
                if (z || sVar2.k1) {
                    sVar2.s1 = true;
                    sVar2.postOnAnimation(this);
                    break;
                }
                break;
        }
    }
}
