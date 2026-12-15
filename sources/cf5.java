// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.SystemClock;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cf5 extends vva {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final /* synthetic */ uf5 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = uf5Var;
        this.Q0 = new Matrix();
        this.R0 = -1.0f;
    }

    @Override // vva
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.P0) {
            float f = textWidth;
            this.V0 = 1.3f * f;
            float textHeight = getTextHeight();
            float f2 = f * 2.0f;
            int v0 = cyb.v0(null, cyb.Rh, false);
            int v02 = cyb.v0(null, cyb.Th, false);
            int i2 = cyb.Sh;
            this.O0 = new LinearGradient(0.0f, textHeight, f2, 0.0f, new int[]{v0, v02, cyb.v0(null, i2, false), cyb.v0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    @Override // vva, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        long j;
        float f2;
        float f3;
        float f4;
        float f5;
        if (this.O0 != null) {
            uf5 uf5Var = this.X0;
            ze2 ze2Var = uf5Var.P2;
            if (ze2Var != null && ze2Var.k()) {
                long currentTimeMillis = (uf5Var.P2.b.schedule_date * 1000) - ConnectionsManager.getInstance(uf5Var.j1.a).getCurrentTimeMillis();
                if (currentTimeMillis < 0) {
                    f = 1.0f;
                } else if (currentTimeMillis < 5000) {
                    f = 1.0f - (currentTimeMillis / 5000.0f);
                }
                Matrix matrix = this.Q0;
                matrix.reset();
                matrix.postTranslate((-this.P0) * 0.7f * f, 0.0f);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                j = elapsedRealtime - this.W0;
                if (j > 20) {
                    j = 17;
                }
                this.W0 = elapsedRealtime;
                f2 = this.T0;
                if (f2 != 0.0f || this.U0 >= f2) {
                    SecureRandom secureRandom = Utilities.b;
                    this.T0 = secureRandom.nextInt(rv7.d3) + 1500;
                    this.U0 = 0.0f;
                    f3 = this.R0;
                    if (f3 == -1.0f) {
                        f3 = ((secureRandom.nextInt(100) - 50) * 0.2f) / 50.0f;
                        this.R0 = f3;
                    }
                    this.S0 = f3;
                    this.R0 = ((secureRandom.nextInt(100) - 50) * 0.2f) / 50.0f;
                }
                float f6 = j;
                f4 = zu2.f(f6 * 0.02f, uf5Var.E2, 1.0f * f6, this.U0);
                this.U0 = f4;
                f5 = this.T0;
                if (f4 > f5) {
                    this.U0 = f5;
                    f4 = f5;
                }
                float interpolation = f73.g.getInterpolation(f4 / f5);
                float f7 = this.V0;
                float f8 = this.S0;
                matrix.postTranslate(((((this.R0 - f8) * interpolation) + f8) * f7) - (f7 / 2.0f), 0.0f);
                this.O0.setLocalMatrix(matrix);
                invalidate();
            }
            f = 0.0f;
            Matrix matrix2 = this.Q0;
            matrix2.reset();
            matrix2.postTranslate((-this.P0) * 0.7f * f, 0.0f);
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            j = elapsedRealtime2 - this.W0;
            if (j > 20) {
            }
            this.W0 = elapsedRealtime2;
            f2 = this.T0;
            if (f2 != 0.0f) {
            }
            SecureRandom secureRandom2 = Utilities.b;
            this.T0 = secureRandom2.nextInt(rv7.d3) + 1500;
            this.U0 = 0.0f;
            f3 = this.R0;
            if (f3 == -1.0f) {
            }
            this.S0 = f3;
            this.R0 = ((secureRandom2.nextInt(100) - 50) * 0.2f) / 50.0f;
            float f62 = j;
            f4 = zu2.f(f62 * 0.02f, uf5Var.E2, 1.0f * f62, this.U0);
            this.U0 = f4;
            f5 = this.T0;
            if (f4 > f5) {
            }
            float interpolation2 = f73.g.getInterpolation(f4 / f5);
            float f72 = this.V0;
            float f82 = this.S0;
            matrix2.postTranslate(((((this.R0 - f82) * interpolation2) + f82) * f72) - (f72 / 2.0f), 0.0f);
            this.O0.setLocalMatrix(matrix2);
            invalidate();
        }
        super.onDraw(canvas);
    }
}
