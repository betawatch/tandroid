// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ec3 {
    public final Context a;
    public Boolean b;

    public ec3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final j10 a(o00 o00Var, mr4 mr4Var) {
        Boolean bool;
        boolean booleanValue;
        mr4Var.getClass();
        int i = mr4Var.P;
        o00Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return j10.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = h10.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = mr4Var.t;
        str.getClass();
        int c = uk7.c(str, mr4Var.l);
        if (c == 0 || i2 < wjc.s(c)) {
            return j10.d;
        }
        int i3 = mr4Var.O;
        if (i3 == -1) {
            i3 = wjc.t(mr4Var.N);
        }
        if (i3 == 0) {
            return j10.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, o00Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return j10.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                i10 i10Var = new i10();
                i10Var.a = true;
                i10Var.b = r4;
                i10Var.c = booleanValue;
                return i10Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, o00Var.b())) {
                    return j10.d;
                }
                i10 i10Var2 = new i10();
                i10Var2.a = true;
                i10Var2.c = booleanValue;
                return i10Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, o00Var.b());
            if (playbackOffloadSupport == 0) {
                return j10.d;
            }
            i10 i10Var3 = new i10();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            i10Var3.a = true;
            i10Var3.b = r4;
            i10Var3.c = booleanValue;
            return i10Var3.a();
        } catch (IllegalArgumentException unused) {
            return j10.d;
        }
    }
}
