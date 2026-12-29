// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class hc9 extends ic9 {
    public volatile RLottieNative W0;
    public boolean X0;
    public boolean Y0;
    public volatile boolean Z0;
    public boolean a1;
    public final int b1;
    public int c1;

    public hc9(String str, int i, int i2) {
        super(i, i2);
        String z2;
        this.b1 = -1;
        this.N = (byte) 1;
        if ("🎲".equals(str)) {
            z2 = nm.z2(null, R.raw.diceloop);
            this.b1 = 60;
        } else {
            z2 = "🎯".equals(str) ? nm.z2(null, R.raw.dartloop) : null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(z2)) {
            return;
        }
        this.o0 = RLottieNative.b(z2, this.e, null, null);
    }

    @Override // ic9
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

    @Override // ic9
    public int e() {
        if (this.n0) {
            return 3;
        }
        return (this.o0 == null || (this.N == 2 && this.W0 == null)) ? 2 : 1;
    }

    @Override // ic9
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

    @Override // ic9
    public final boolean s() {
        return this.a1;
    }

    @Override // ic9
    public final boolean v() {
        return false;
    }

    @Override // ic9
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

    @Override // ic9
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
        fm0 fm0Var = this.D0;
        if (fm0Var != null) {
            RandomAccessFile randomAccessFile = fm0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                fm0Var.s = null;
            }
            fm0Var.r = true;
            this.D0 = null;
        }
        A();
    }

    @Override // ic9
    public final void z(boolean z) {
        RLottieNative rLottieNative = this.o0;
        RLottieNative rLottieNative2 = this.W0;
        this.o0 = null;
        this.W0 = null;
        if (rLottieNative == null && rLottieNative2 == null) {
            return;
        }
        n99 n99Var = new n99(rLottieNative, rLottieNative2, (byte) 14);
        if (z) {
            ls3.a(n99Var);
        } else {
            Utilities.e.b(n99Var);
        }
    }
}
