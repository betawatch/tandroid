// default package

import android.graphics.Bitmap;
import java.lang.ref.WeakReference;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cza extends bd9 {
    public int a1;
    public int b1;
    public int c1;
    public Bitmap d1;
    public final RLottieNative[] e1;
    public final int[] f1;
    public final int[] g1;
    public final RLottieNative[] h1;
    public final int[] i1;
    public final int[] j1;
    public boolean k1;

    public cza(String str, int i, int i2) {
        super(str, i, i2);
        this.e1 = new RLottieNative[5];
        this.f1 = new int[5];
        this.g1 = new int[5];
        this.h1 = new RLottieNative[3];
        this.i1 = new int[3];
        this.j1 = new int[3];
    }

    public static int T(int i) {
        if (i == 0) {
            return 1;
        }
        if (i != 1) {
            return i != 2 ? 4 : 3;
        }
        return 2;
    }

    public final void S(boolean z) {
        int i = 0;
        int i2 = 0;
        while (true) {
            RLottieNative[] rLottieNativeArr = this.e1;
            if (i2 >= rLottieNativeArr.length) {
                break;
            }
            RLottieNative rLottieNative = rLottieNativeArr[i2];
            if (rLottieNative != null) {
                if (z && rLottieNative == this.l0) {
                    this.l0 = null;
                }
                this.e1[i2].d();
                this.e1[i2] = null;
            }
            i2++;
        }
        while (true) {
            RLottieNative[] rLottieNativeArr2 = this.h1;
            if (i >= rLottieNativeArr2.length) {
                return;
            }
            RLottieNative rLottieNative2 = rLottieNativeArr2[i];
            if (rLottieNative2 != null) {
                if (z && rLottieNative2 == this.T0) {
                    this.T0 = null;
                }
                this.h1[i].d();
                this.h1[i] = null;
            }
            i++;
        }
    }

    @Override // bd9, cd9
    public final int e() {
        if (this.k0) {
            return 3;
        }
        return (this.l0 == null || (this.K == 2 && this.T0 == null)) ? 2 : 1;
    }

    @Override // bd9, cd9
    public final void l() {
        if (this.W) {
            i();
            if (this.Q == null) {
                S(false);
            }
        }
        if (this.l0 == null && this.T0 == null) {
            A();
            return;
        }
        this.U = true;
        if (!r()) {
            stop();
        }
        E();
    }

    @Override // bd9, cd9
    public final int x(Bitmap bitmap, boolean z) {
        if (this.d1 == null) {
            try {
                this.d1 = Bitmap.createBitmap(this.b, this.c, Bitmap.Config.ARGB_8888);
            } catch (Throwable th) {
                zf4.g(th, true);
                return 2;
            }
        }
        int i = -1;
        if (this.K == 1) {
            int i2 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr = this.e1;
                if (i2 >= rLottieNativeArr.length) {
                    break;
                }
                i = rLottieNativeArr[i2].c(this.g1[i2], this.d1, i2 == 0);
                if (i2 != 0) {
                    int[] iArr = this.g1;
                    int i3 = iArr[i2] + 1;
                    if (i3 < this.f1[i2]) {
                        iArr[i2] = i3;
                    } else if (i2 != 4) {
                        iArr[i2] = 0;
                        this.O = false;
                        if (this.T0 != null) {
                            this.K = (byte) 2;
                        }
                    }
                }
                i2++;
            }
        } else {
            if (this.W0) {
                int i4 = 0;
                while (true) {
                    int[] iArr2 = this.j1;
                    if (i4 >= iArr2.length) {
                        break;
                    }
                    iArr2[i4] = this.i1[i4] - 1;
                    i4++;
                }
            }
            if (this.k1) {
                int[] iArr3 = this.g1;
                int i5 = iArr3[0] + 1;
                if (i5 < this.f1[0]) {
                    iArr3[0] = i5;
                } else {
                    iArr3[0] = -1;
                }
            }
            this.e1[0].c(Math.max(this.g1[0], 0), this.d1, true);
            int i6 = 0;
            while (true) {
                RLottieNative[] rLottieNativeArr2 = this.h1;
                if (i6 >= rLottieNativeArr2.length) {
                    break;
                }
                RLottieNative rLottieNative = rLottieNativeArr2[i6];
                int i7 = this.j1[i6];
                if (i7 < 0) {
                    i7 = this.i1[i6] - 1;
                }
                rLottieNative.c(i7, this.d1, false);
                if (!this.O) {
                    int[] iArr4 = this.j1;
                    int i8 = iArr4[i6] + 1;
                    if (i8 < this.i1[i6]) {
                        iArr4[i6] = i8;
                    } else {
                        iArr4[i6] = -1;
                    }
                }
                i6++;
            }
            int c = this.e1[4].c(this.g1[4], this.d1, false);
            int[] iArr5 = this.g1;
            int i9 = iArr5[4] + 1;
            if (i9 < this.f1[4]) {
                iArr5[4] = i9;
            }
            int[] iArr6 = this.j1;
            if (iArr6[0] == -1 && iArr6[1] == -1 && iArr6[2] == -1) {
                this.O = true;
                this.N++;
            }
            int i10 = this.a1;
            int i11 = this.c1;
            if (i10 != i11 || i11 != this.b1) {
                this.g1[0] = -1;
            } else if (this.j1[0] == this.i1[0] - 100) {
                this.k1 = true;
                if (i10 == 5) {
                    WeakReference weakReference = this.I;
                    Runnable runnable = weakReference == null ? null : (Runnable) weakReference.get();
                    if (runnable != null) {
                        bm.g3(runnable);
                    }
                }
            }
            i = c;
        }
        if (i < 0) {
            return 2;
        }
        Utilities.copyBitmaps(this.d1, bitmap);
        return 1;
    }

    @Override // bd9, cd9
    public final void y(boolean z) {
        this.j0 = false;
        this.k0 = true;
        i();
        g();
        if (this.X0 || this.U0) {
            this.V0 = true;
        } else if (this.Q != null) {
            this.W = true;
        } else {
            S(true);
            A();
        }
    }

    @Override // bd9, cd9
    public final void d() {
    }
}
