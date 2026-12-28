// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nc3 {
    public final Context a;
    public Boolean b;

    public nc3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final m20 a(n10 n10Var, dt4 dt4Var) {
        Boolean bool;
        boolean booleanValue;
        dt4Var.getClass();
        int i = dt4Var.P;
        n10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return m20.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = k20.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = dt4Var.t;
        str.getClass();
        int c = sm7.c(str, dt4Var.l);
        if (c == 0 || i2 < t7f.u(c)) {
            return m20.d;
        }
        int i3 = dt4Var.O;
        if (i3 == -1) {
            i3 = t7f.v(dt4Var.N);
        }
        if (i3 == 0) {
            return m20.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, n10Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return m20.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                l20 l20Var = new l20();
                l20Var.a = true;
                l20Var.b = r4;
                l20Var.c = booleanValue;
                return l20Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, n10Var.b())) {
                    return m20.d;
                }
                l20 l20Var2 = new l20();
                l20Var2.a = true;
                l20Var2.c = booleanValue;
                return l20Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, n10Var.b());
            if (playbackOffloadSupport == 0) {
                return m20.d;
            }
            l20 l20Var3 = new l20();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            l20Var3.a = true;
            l20Var3.b = r4;
            l20Var3.c = booleanValue;
            return l20Var3.a();
        } catch (IllegalArgumentException unused) {
            return m20.d;
        }
    }
}
