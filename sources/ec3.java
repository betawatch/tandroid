// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ec3 {
    public final Context a;
    public Boolean b;

    public ec3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final i10 a(n00 n00Var, dr4 dr4Var) {
        Boolean bool;
        boolean booleanValue;
        dr4Var.getClass();
        int i = dr4Var.P;
        n00Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return i10.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = g10.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = dr4Var.t;
        str.getClass();
        int c = jk7.c(str, dr4Var.l);
        if (c == 0 || i2 < hic.s(c)) {
            return i10.d;
        }
        int i3 = dr4Var.O;
        if (i3 == -1) {
            i3 = hic.t(dr4Var.N);
        }
        if (i3 == 0) {
            return i10.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, n00Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return i10.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                h10 h10Var = new h10();
                h10Var.a = true;
                h10Var.b = r4;
                h10Var.c = booleanValue;
                return h10Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, n00Var.b())) {
                    return i10.d;
                }
                h10 h10Var2 = new h10();
                h10Var2.a = true;
                h10Var2.c = booleanValue;
                return h10Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, n00Var.b());
            if (playbackOffloadSupport == 0) {
                return i10.d;
            }
            h10 h10Var3 = new h10();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            h10Var3.a = true;
            h10Var3.b = r4;
            h10Var3.c = booleanValue;
            return h10Var3.a();
        } catch (IllegalArgumentException unused) {
            return i10.d;
        }
    }
}
