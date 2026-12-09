// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class oc3 {
    public final Context a;
    public Boolean b;

    public oc3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final t10 a(y00 y00Var, ur4 ur4Var) {
        Boolean bool;
        boolean booleanValue;
        ur4Var.getClass();
        int i = ur4Var.P;
        y00Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return t10.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = r10.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = ur4Var.t;
        str.getClass();
        int c = gm7.c(str, ur4Var.l);
        if (c == 0 || i2 < wkc.s(c)) {
            return t10.d;
        }
        int i3 = ur4Var.O;
        if (i3 == -1) {
            i3 = wkc.t(ur4Var.N);
        }
        if (i3 == 0) {
            return t10.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, y00Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return t10.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                s10 s10Var = new s10();
                s10Var.a = true;
                s10Var.b = r4;
                s10Var.c = booleanValue;
                return s10Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, y00Var.b())) {
                    return t10.d;
                }
                s10 s10Var2 = new s10();
                s10Var2.a = true;
                s10Var2.c = booleanValue;
                return s10Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, y00Var.b());
            if (playbackOffloadSupport == 0) {
                return t10.d;
            }
            s10 s10Var3 = new s10();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            s10Var3.a = true;
            s10Var3.b = r4;
            s10Var3.c = booleanValue;
            return s10Var3.a();
        } catch (IllegalArgumentException unused) {
            return t10.d;
        }
    }
}
