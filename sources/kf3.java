// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kf3 {
    public final Context a;
    public Boolean b;

    public kf3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final b30 a(c20 c20Var, cx4 cx4Var) {
        Boolean bool;
        boolean booleanValue;
        cx4Var.getClass();
        int i = cx4Var.P;
        c20Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return b30.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = z20.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = cx4Var.t;
        str.getClass();
        int c = vt7.c(str, cx4Var.l);
        if (c == 0 || i2 < ghe.u(c)) {
            return b30.d;
        }
        int i3 = cx4Var.O;
        if (i3 == -1) {
            i3 = ghe.v(cx4Var.N);
        }
        if (i3 == 0) {
            return b30.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, c20Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return b30.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                a30 a30Var = new a30();
                a30Var.a = true;
                a30Var.b = r4;
                a30Var.c = booleanValue;
                return a30Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, c20Var.b())) {
                    return b30.d;
                }
                a30 a30Var2 = new a30();
                a30Var2.a = true;
                a30Var2.c = booleanValue;
                return a30Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, c20Var.b());
            if (playbackOffloadSupport == 0) {
                return b30.d;
            }
            a30 a30Var3 = new a30();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            a30Var3.a = true;
            a30Var3.b = r4;
            a30Var3.c = booleanValue;
            return a30Var3.a();
        } catch (IllegalArgumentException unused) {
            return b30.d;
        }
    }
}
