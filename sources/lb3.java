// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class lb3 {
    public final Context a;
    public Boolean b;

    public lb3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final v00 a(a00 a00Var, jq4 jq4Var) {
        Boolean bool;
        boolean booleanValue;
        jq4Var.getClass();
        int i = jq4Var.P;
        a00Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return v00.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = t00.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = jq4Var.t;
        str.getClass();
        int c = pj7.c(str, jq4Var.l);
        if (c == 0 || i2 < mhc.s(c)) {
            return v00.d;
        }
        int i3 = jq4Var.O;
        if (i3 == -1) {
            i3 = mhc.t(jq4Var.N);
        }
        if (i3 == 0) {
            return v00.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, a00Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return v00.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                u00 u00Var = new u00();
                u00Var.a = true;
                u00Var.b = r4;
                u00Var.c = booleanValue;
                return u00Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, a00Var.b())) {
                    return v00.d;
                }
                u00 u00Var2 = new u00();
                u00Var2.a = true;
                u00Var2.c = booleanValue;
                return u00Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, a00Var.b());
            if (playbackOffloadSupport == 0) {
                return v00.d;
            }
            u00 u00Var3 = new u00();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            u00Var3.a = true;
            u00Var3.b = r4;
            u00Var3.c = booleanValue;
            return u00Var3.a();
        } catch (IllegalArgumentException unused) {
            return v00.d;
        }
    }
}
