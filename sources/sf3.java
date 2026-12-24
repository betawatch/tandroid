// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sf3 {
    public final Context a;
    public Boolean b;

    public sf3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final d30 a(e20 e20Var, ix4 ix4Var) {
        Boolean bool;
        boolean booleanValue;
        ix4Var.getClass();
        int i = ix4Var.P;
        e20Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return d30.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = b30.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = ix4Var.t;
        str.getClass();
        int c = zt7.c(str, ix4Var.l);
        if (c == 0 || i2 < ayc.u(c)) {
            return d30.d;
        }
        int i3 = ix4Var.O;
        if (i3 == -1) {
            i3 = ayc.v(ix4Var.N);
        }
        if (i3 == 0) {
            return d30.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, e20Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return d30.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                c30 c30Var = new c30();
                c30Var.a = true;
                c30Var.b = r4;
                c30Var.c = booleanValue;
                return c30Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, e20Var.b())) {
                    return d30.d;
                }
                c30 c30Var2 = new c30();
                c30Var2.a = true;
                c30Var2.c = booleanValue;
                return c30Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, e20Var.b());
            if (playbackOffloadSupport == 0) {
                return d30.d;
            }
            c30 c30Var3 = new c30();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            c30Var3.a = true;
            c30Var3.b = r4;
            c30Var3.c = booleanValue;
            return c30Var3.a();
        } catch (IllegalArgumentException unused) {
            return d30.d;
        }
    }
}
