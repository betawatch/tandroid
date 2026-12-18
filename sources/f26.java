// default package

import android.os.SystemClock;
import android.view.animation.AnimationUtils;
import java.util.Arrays;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class f26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s b;

    public /* synthetic */ f26(s sVar, byte b) {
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
                sVar.T1 = false;
                if (sVar.V != null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    float min = sVar.X1 != 0 ? Math.min(0.033f, (uptimeMillis - r14) / 1000.0f) : 0.016666668f;
                    sVar.X1 = uptimeMillis;
                    float[] fArr = u5a.c[sVar.Q1];
                    float[] fArr2 = new float[sVar.R1.length];
                    int i = 0;
                    boolean z3 = false;
                    while (true) {
                        float[] fArr3 = sVar.R1;
                        if (i >= fArr3.length) {
                            if (!z3) {
                                System.arraycopy(fArr, 0, fArr3, 0, fArr3.length);
                                Arrays.fill(sVar.S1, 0.0f);
                                float[] fArr4 = sVar.Q1 == 0 ? null : (float[]) fArr.clone();
                                o3a o3aVar = sVar.V.l;
                                o3aVar.s1 = fArr4;
                                g4a g4aVar = o3aVar.v;
                                if (g4aVar != null) {
                                    g4aVar.j0 = fArr4;
                                }
                                sVar.setShownShape(fArr4);
                                if (fArr4 != null && sVar.K()) {
                                    z2 = true;
                                }
                                sVar.setShapeMorphByView(z2);
                                break;
                            } else {
                                sVar.setShapeMorphByView(sVar.K());
                                o3a o3aVar2 = sVar.V.l;
                                o3aVar2.s1 = fArr2;
                                g4a g4aVar2 = o3aVar2.v;
                                if (g4aVar2 != null) {
                                    g4aVar2.j0 = fArr2;
                                }
                                sVar.setShownShape(fArr2);
                                sVar.T1 = true;
                                sVar.postOnAnimation(this);
                                break;
                            }
                        } else {
                            float[] fArr5 = sVar.S1;
                            float f4 = fArr5[i];
                            float f5 = ((((fArr[i] - fArr3[i]) * 186.57097f) - (27.318197f * f4)) * min) + f4;
                            fArr5[i] = f5;
                            float f6 = (f5 * min) + fArr3[i];
                            fArr3[i] = f6;
                            if (Math.abs(fArr[i] - f6) > 0.0015f || Math.abs(sVar.S1[i]) > 0.01f) {
                                z3 = true;
                            }
                            fArr2[i] = Math.min(1.0f, sVar.R1[i]);
                            i++;
                        }
                    }
                }
                break;
            default:
                s sVar2 = this.b;
                sVar2.o1 = false;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                float min2 = sVar2.m1 != 0 ? Math.min(0.033f, (uptimeMillis2 - r14) / 1000.0f) : 0.016666668f;
                sVar2.m1 = uptimeMillis2;
                float f7 = sVar2.Z0;
                float f8 = sVar2.a1;
                if (sVar2.W0) {
                    f = 0.24f;
                    f2 = 0.8f;
                    f3 = 1.0f;
                } else {
                    f = 0.18f;
                    f2 = 1.0f;
                    f3 = 0.0f;
                }
                float[] M = s.M(f7, f8, f3, f, f2, min2);
                float f9 = M[0];
                sVar2.Z0 = f9;
                sVar2.a1 = M[1];
                if (Math.abs(f9 - (sVar2.W0 ? 1.0f : 0.0f)) > 0.002f || Math.abs(sVar2.a1) > 0.01f) {
                    z = true;
                } else {
                    sVar2.Z0 = sVar2.W0 ? 1.0f : 0.0f;
                    z = false;
                }
                if (!sVar2.g1) {
                    float b = bkf.b(0.44f, sVar2.Y0);
                    float c = bkf.c(0.44f, sVar2.Y0);
                    float[] M2 = s.M(sVar2.b1, sVar2.d1, b, 0.42f, 0.86f, min2);
                    sVar2.b1 = M2[0];
                    sVar2.d1 = M2[1];
                    float[] M3 = s.M(sVar2.c1, sVar2.e1, c, 0.42f, 0.86f, min2);
                    sVar2.c1 = M3[0];
                    sVar2.e1 = M3[1];
                    sVar2.b1 = Math.max(0.19800001f, Math.min(0.802f, sVar2.b1));
                    sVar2.c1 = Math.max(0.1872f, Math.min(0.7912f, sVar2.c1));
                    if (Math.abs(sVar2.c1 - c) + Math.abs(sVar2.b1 - b) <= 0.001f) {
                        if (Math.abs(sVar2.e1) + Math.abs(sVar2.d1) <= 0.01f) {
                            sVar2.b1 = b;
                            sVar2.c1 = c;
                        }
                    }
                    z = true;
                }
                float f10 = sVar2.X0 ? 1.0f : 0.0f;
                if (sVar2.q1 != 0) {
                    float min3 = Math.min(1.0f, (AnimationUtils.currentAnimationTimeMillis() - sVar2.q1) / 460.0f);
                    float f11 = sVar2.r1;
                    sVar2.f1 = (z5a.d(min3, 0.3f, 0.0f, 0.2f) * (f10 - f11)) + f11;
                    if (min3 >= 1.0f) {
                        sVar2.f1 = f10;
                        sVar2.q1 = 0L;
                    } else {
                        z = true;
                    }
                } else if (sVar2.f1 != f10) {
                    sVar2.f1 = f10;
                }
                sVar2.F();
                sVar2.T();
                sVar2.S();
                if (z || sVar2.g1) {
                    sVar2.o1 = true;
                    sVar2.postOnAnimation(this);
                    break;
                }
                break;
        }
    }
}
