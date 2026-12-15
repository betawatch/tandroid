// default package

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class fb9 extends gb9 {
    public volatile RLottieNative V0;
    public boolean W0;
    public boolean X0;
    public volatile boolean Y0;
    public boolean Z0;
    public final int a1;
    public int b1;

    public fb9(String str, int i, int i2) {
        super(i, i2);
        String y2;
        this.a1 = -1;
        this.K = (byte) 1;
        if ("🎲".equals(str)) {
            y2 = bm.y2(null, R.raw.diceloop);
            this.a1 = 60;
        } else {
            y2 = "🎯".equals(str) ? bm.y2(null, R.raw.dartloop) : null;
        }
        getPaint().setFlags(2);
        if (TextUtils.isEmpty(y2)) {
            return;
        }
        this.n0 = RLottieNative.b(y2, this.e, null, null);
    }

    @Override // gb9
    public void d() {
        byte b = this.K;
        if (b != 1) {
            if (b == 2) {
                int i = this.b0 + 1;
                if (i < this.b1) {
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
        int i3 = this.a1;
        if (i3 == -1) {
            i3 = this.e[0];
        }
        if (i2 < i3) {
            this.b0 = i2;
            return;
        }
        this.b0 = 0;
        this.O = false;
        if (this.V0 != null) {
            this.K = (byte) 2;
        }
        if (this.E) {
            this.y = null;
            this.E = false;
        }
    }

    @Override // gb9
    public int e() {
        if (this.m0) {
            return 3;
        }
        return (this.n0 == null || (this.K == 2 && this.V0 == null)) ? 2 : 1;
    }

    @Override // gb9
    public void l() {
        if (this.W) {
            i();
            if (this.Q == null && this.n0 != null) {
                z(true);
            }
        }
        if (this.n0 == null && this.V0 == null && this.C0 == null) {
            A();
            return;
        }
        this.U = true;
        if (!r()) {
            stop();
        }
        if (this.l0) {
            E();
        }
    }

    @Override // gb9
    public final boolean s() {
        return this.Z0;
    }

    @Override // gb9
    public final boolean v() {
        return false;
    }

    @Override // gb9
    public int x(Bitmap bitmap, boolean z) {
        RLottieNative rLottieNative;
        byte b = this.K;
        if (b == 1) {
            rLottieNative = this.n0;
        } else if (b == 2) {
            rLottieNative = this.V0;
            if (this.Y0) {
                this.b0 = this.b1 - 1;
            }
        } else {
            rLottieNative = this.n0;
        }
        return rLottieNative.c(this.b0, bitmap, z) < 0 ? 2 : 1;
    }

    @Override // gb9
    public void y(boolean z) {
        this.l0 = false;
        this.m0 = true;
        i();
        g();
        if (this.Z0 || this.W0) {
            this.X0 = true;
            return;
        }
        if (this.Q != null || this.y0) {
            this.W = true;
            return;
        }
        z(z);
        ol0 ol0Var = this.C0;
        if (ol0Var != null) {
            RandomAccessFile randomAccessFile = ol0Var.s;
            if (randomAccessFile != null) {
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                ol0Var.s = null;
            }
            ol0Var.r = true;
            this.C0 = null;
        }
        A();
    }

    @Override // gb9
    public final void z(boolean z) {
        RLottieNative rLottieNative = this.n0;
        RLottieNative rLottieNative2 = this.V0;
        this.n0 = null;
        this.V0 = null;
        if (rLottieNative == null && rLottieNative2 == null) {
            return;
        }
        zz8 zz8Var = new zz8((Object) rLottieNative, (Object) rLottieNative2, (byte) 25);
        if (z) {
            vr3.a(zz8Var);
        } else {
            Utilities.e.b(zz8Var);
        }
    }
}
