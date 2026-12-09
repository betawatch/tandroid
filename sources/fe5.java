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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fe5 extends qua {
    public LinearGradient O0;
    public int P0;
    public final Matrix Q0;
    public float R0;
    public float S0;
    public float T0;
    public float U0;
    public float V0;
    public long W0;
    public final /* synthetic */ xe5 X0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.X0 = xe5Var;
        this.Q0 = new Matrix();
        this.R0 = -1.0f;
    }

    @Override // qua
    public final void d(int i) {
        super.d(i);
        int textWidth = getTextWidth();
        if (textWidth != this.P0) {
            float f = textWidth;
            this.V0 = 1.3f * f;
            float textHeight = getTextHeight();
            float f2 = f * 2.0f;
            int x0 = nwb.x0(null, nwb.Xh, false);
            int x02 = nwb.x0(null, nwb.Zh, false);
            int i2 = nwb.Yh;
            this.O0 = new LinearGradient(0.0f, textHeight, f2, 0.0f, new int[]{x0, x02, nwb.x0(null, i2, false), nwb.x0(null, i2, false)}, new float[]{0.0f, 0.38f, 0.76f, 1.0f}, Shader.TileMode.CLAMP);
            getPaint().setShader(this.O0);
            this.P0 = textWidth;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    @Override // qua, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        long j;
        float f2;
        float f3;
        float g;
        float f4;
        if (this.O0 != null) {
            xe5 xe5Var = this.X0;
            ue2 ue2Var = xe5Var.P2;
            if (ue2Var != null && ue2Var.k()) {
                long currentTimeMillis = (xe5Var.P2.b.schedule_date * 1000) - ConnectionsManager.getInstance(xe5Var.j1.a).getCurrentTimeMillis();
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
                    this.T0 = secureRandom.nextInt(dv7.d3) + 1500;
                    this.U0 = 0.0f;
                    f3 = this.R0;
                    if (f3 == -1.0f) {
                        f3 = ((secureRandom.nextInt(100) - 50) * 0.2f) / 50.0f;
                        this.R0 = f3;
                    }
                    this.S0 = f3;
                    this.R0 = ((secureRandom.nextInt(100) - 50) * 0.2f) / 50.0f;
                }
                float f5 = j;
                g = lu2.g(f5 * 0.02f, xe5Var.E2, 1.0f * f5, this.U0);
                this.U0 = g;
                f4 = this.T0;
                if (g > f4) {
                    this.U0 = f4;
                    g = f4;
                }
                float interpolation = t63.g.getInterpolation(g / f4);
                float f6 = this.V0;
                float f7 = this.S0;
                matrix.postTranslate(((((this.R0 - f7) * interpolation) + f7) * f6) - (f6 / 2.0f), 0.0f);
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
            this.T0 = secureRandom2.nextInt(dv7.d3) + 1500;
            this.U0 = 0.0f;
            f3 = this.R0;
            if (f3 == -1.0f) {
            }
            this.S0 = f3;
            this.R0 = ((secureRandom2.nextInt(100) - 50) * 0.2f) / 50.0f;
            float f52 = j;
            g = lu2.g(f52 * 0.02f, xe5Var.E2, 1.0f * f52, this.U0);
            this.U0 = g;
            f4 = this.T0;
            if (g > f4) {
            }
            float interpolation2 = t63.g.getInterpolation(g / f4);
            float f62 = this.V0;
            float f72 = this.S0;
            matrix2.postTranslate(((((this.R0 - f72) * interpolation2) + f72) * f62) - (f62 / 2.0f), 0.0f);
            this.O0.setLocalMatrix(matrix2);
            invalidate();
        }
        super.onDraw(canvas);
    }
}
