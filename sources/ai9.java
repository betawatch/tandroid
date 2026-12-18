// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ai9 extends bi9 {
    public volatile RLottieNative W0;
    public boolean X0;
    public boolean Y0;
    public volatile boolean Z0;
    public boolean a1;
    public final int b1;
    public int c1;

    public ai9(String str, int i, int i2) {
        super(i, i2);
        String y2;
        this.b1 = -1;
        this.N = (byte) 1;
        if ("🎲".equals(str)) {
            y2 = cm.y2(null, R.raw.diceloop);
            this.b1 = 60;
        } else {
            y2 = "🎯".equals(str) ? cm.y2(null, R.raw.dartloop) : null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(y2)) {
            return;
        }
        this.o0 = RLottieNative.b(y2, this.e, null, null);
    }

    @Override // bi9
    public void d() {
        byte b = this.N;
        if (b != 1) {
            if (b == 2) {
                int i = this.e0 + 1;
                if (i < this.c1) {
                    this.e0 = i;
                    return;
                } else {
                    this.R = true;
                    this.Q++;
                    return;
                }
            }
            return;
        }
        int i2 = this.e0 + 1;
        int i3 = this.b1;
        if (i3 == -1) {
            i3 = this.e[0];
        }
        if (i2 < i3) {
            this.e0 = i2;
            return;
        }
        this.e0 = 0;
        this.R = false;
        if (this.W0 != null) {
            this.N = (byte) 2;
        }
        if (this.H) {
            this.y = null;
            this.H = false;
        }
    }

    @Override // bi9
    public int e() {
        if (this.n0) {
            return 3;
        }
        return (this.o0 == null || (this.N == 2 && this.W0 == null)) ? 2 : 1;
    }

    @Override // bi9
    public void l() {
        if (this.Z) {
            i();
            if (this.T == null && this.o0 != null) {
                z(true);
            }
        }
        if (this.o0 == null && this.W0 == null && this.D0 == null) {
            A();
            return;
        }
        this.X = true;
        if (!r()) {
            stop();
        }
        if (this.m0) {
            E();
        }
    }

    @Override // bi9
    public final boolean s() {
        return this.a1;
    }

    @Override // bi9
    public final boolean v() {
        return false;
    }

    @Override // bi9
    public int x(Bitmap bitmap, boolean z) {
        RLottieNative rLottieNative;
        byte b = this.N;
        if (b == 1) {
            rLottieNative = this.o0;
        } else if (b == 2) {
            rLottieNative = this.W0;
            if (this.Z0) {
                this.e0 = this.c1 - 1;
            }
        } else {
            rLottieNative = this.o0;
        }
        return rLottieNative.c(this.e0, bitmap, z) < 0 ? 2 : 1;
    }

    @Override // bi9
    public void y(boolean z) {
        this.m0 = false;
        this.n0 = true;
        i();
        g();
        if (this.a1 || this.X0) {
            this.Y0 = true;
            return;
        }
        if (this.T != null || this.z0) {
            this.Z = true;
            return;
        }
        z(z);
        em0 em0Var = this.D0;
        if (em0Var != null) {
            RandomAccessFile randomAccessFile = em0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                em0Var.s = null;
            }
            em0Var.r = true;
            this.D0 = null;
        }
        A();
    }

    @Override // bi9
    public final void z(boolean z) {
        RLottieNative rLottieNative = this.o0;
        RLottieNative rLottieNative2 = this.W0;
        this.o0 = null;
        this.W0 = null;
        if (rLottieNative == null && rLottieNative2 == null) {
            return;
        }
        of9 of9Var = new of9(rLottieNative, rLottieNative2, (byte) 8);
        if (z) {
            ku3.a(of9Var);
        } else {
            Utilities.e.b(of9Var);
        }
    }
}
