// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oe3 {
    public final Context a;
    public Boolean b;

    public oe3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final c20 a(e10 e10Var, ew4 ew4Var) {
        Boolean bool;
        boolean booleanValue;
        ew4Var.getClass();
        int i = ew4Var.P;
        e10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return c20.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = a20.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = ew4Var.t;
        str.getClass();
        int c = ns7.c(str, ew4Var.l);
        if (c == 0 || i2 < ovc.u(c)) {
            return c20.d;
        }
        int i3 = ew4Var.O;
        if (i3 == -1) {
            i3 = ovc.v(ew4Var.N);
        }
        if (i3 == 0) {
            return c20.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, e10Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return c20.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                b20 b20Var = new b20();
                b20Var.a = true;
                b20Var.b = r4;
                b20Var.c = booleanValue;
                return b20Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, e10Var.b())) {
                    return c20.d;
                }
                b20 b20Var2 = new b20();
                b20Var2.a = true;
                b20Var2.c = booleanValue;
                return b20Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, e10Var.b());
            if (playbackOffloadSupport == 0) {
                return c20.d;
            }
            b20 b20Var3 = new b20();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            b20Var3.a = true;
            b20Var3.b = r4;
            b20Var3.c = booleanValue;
            return b20Var3.a();
        } catch (IllegalArgumentException unused) {
            return c20.d;
        }
    }
}
