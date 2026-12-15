// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ad3 {
    public final Context a;
    public Boolean b;

    public ad3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final s10 a(y00 y00Var, is4 is4Var) {
        Boolean bool;
        boolean booleanValue;
        is4Var.getClass();
        int i = is4Var.P;
        y00Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return s10.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = q10.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = is4Var.t;
        str.getClass();
        int c = wm7.c(str, is4Var.l);
        if (c == 0 || i2 < smc.s(c)) {
            return s10.d;
        }
        int i3 = is4Var.O;
        if (i3 == -1) {
            i3 = smc.t(is4Var.N);
        }
        if (i3 == 0) {
            return s10.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, y00Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return s10.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                r10 r10Var = new r10();
                r10Var.a = true;
                r10Var.b = r4;
                r10Var.c = booleanValue;
                return r10Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, y00Var.b())) {
                    return s10.d;
                }
                r10 r10Var2 = new r10();
                r10Var2.a = true;
                r10Var2.c = booleanValue;
                return r10Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, y00Var.b());
            if (playbackOffloadSupport == 0) {
                return s10.d;
            }
            r10 r10Var3 = new r10();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            r10Var3.a = true;
            r10Var3.b = r4;
            r10Var3.c = booleanValue;
            return r10Var3.a();
        } catch (IllegalArgumentException unused) {
            return s10.d;
        }
    }
}
