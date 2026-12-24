// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class bd9 extends cd9 {
    public volatile RLottieNative T0;
    public boolean U0;
    public boolean V0;
    public volatile boolean W0;
    public boolean X0;
    public final int Y0;
    public int Z0;

    public bd9(String str, int i, int i2) {
        super(i, i2);
        String z2;
        this.Y0 = -1;
        this.K = (byte) 1;
        if ("🎲".equals(str)) {
            z2 = bm.z2(null, R.raw.diceloop);
            this.Y0 = 60;
        } else {
            z2 = "🎯".equals(str) ? bm.z2(null, R.raw.dartloop) : null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(z2)) {
            return;
        }
        this.l0 = RLottieNative.b(z2, this.e, null, null);
    }

    @Override // cd9
    public void d() {
        byte b = this.K;
        if (b != 1) {
            if (b == 2) {
                int i = this.b0 + 1;
                if (i < this.Z0) {
                    this.b0 = i;
                    return;
                } else {
                    this.O = true;
                    this.N++;
                    return;
                }
            }
            return;
        }
        int i2 = this.b0 + 1;
        int i3 = this.Y0;
        if (i3 == -1) {
            i3 = this.e[0];
        }
        if (i2 < i3) {
            this.b0 = i2;
            return;
        }
        this.b0 = 0;
        this.O = false;
        if (this.T0 != null) {
            this.K = (byte) 2;
        }
        if (this.E) {
            this.y = null;
            this.E = false;
        }
    }

    @Override // cd9
    public int e() {
        if (this.k0) {
            return 3;
        }
        return (this.l0 == null || (this.K == 2 && this.T0 == null)) ? 2 : 1;
    }

    @Override // cd9
    public void l() {
        if (this.W) {
            i();
            if (this.Q == null && this.l0 != null) {
                z(true);
            }
        }
        if (this.l0 == null && this.T0 == null && this.A0 == null) {
            A();
            return;
        }
        this.U = true;
        if (!r()) {
            stop();
        }
        if (this.j0) {
            E();
        }
    }

    @Override // cd9
    public final boolean s() {
        return this.X0;
    }

    @Override // cd9
    public final boolean v() {
        return false;
    }

    @Override // cd9
    public int x(Bitmap bitmap, boolean z) {
        RLottieNative rLottieNative;
        byte b = this.K;
        if (b == 1) {
            rLottieNative = this.l0;
        } else if (b == 2) {
            rLottieNative = this.T0;
            if (this.W0) {
                this.b0 = this.Z0 - 1;
            }
        } else {
            rLottieNative = this.l0;
        }
        return rLottieNative.c(this.b0, bitmap, z) < 0 ? 2 : 1;
    }

    @Override // cd9
    public void y(boolean z) {
        this.j0 = false;
        this.k0 = true;
        i();
        g();
        if (this.X0 || this.U0) {
            this.V0 = true;
            return;
        }
        if (this.Q != null || this.w0) {
            this.W = true;
            return;
        }
        z(z);
        nl0 nl0Var = this.A0;
        if (nl0Var != null) {
            RandomAccessFile randomAccessFile = nl0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                nl0Var.s = null;
            }
            nl0Var.r = true;
            this.A0 = null;
        }
        A();
    }

    @Override // cd9
    public final void z(boolean z) {
        RLottieNative rLottieNative = this.l0;
        RLottieNative rLottieNative2 = this.T0;
        this.l0 = null;
        this.T0 = null;
        if (rLottieNative == null && rLottieNative2 == null) {
            return;
        }
        yc9 yc9Var = new yc9(rLottieNative, rLottieNative2, (byte) 0);
        if (z) {
            yr3.a(yc9Var);
        } else {
            Utilities.e.b(yc9Var);
        }
    }
}
