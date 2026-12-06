// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jc3 {
    public final Context a;
    public Boolean b;

    public jc3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final o10 a(t00 t00Var, or4 or4Var) {
        Boolean bool;
        boolean booleanValue;
        or4Var.getClass();
        int i = or4Var.P;
        t00Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return o10.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = m10.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = or4Var.t;
        str.getClass();
        int c = al7.c(str, or4Var.l);
        if (c == 0 || i2 < dkc.s(c)) {
            return o10.d;
        }
        int i3 = or4Var.O;
        if (i3 == -1) {
            i3 = dkc.t(or4Var.N);
        }
        if (i3 == 0) {
            return o10.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, t00Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return o10.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                n10 n10Var = new n10();
                n10Var.a = true;
                n10Var.b = r4;
                n10Var.c = booleanValue;
                return n10Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, t00Var.b())) {
                    return o10.d;
                }
                n10 n10Var2 = new n10();
                n10Var2.a = true;
                n10Var2.c = booleanValue;
                return n10Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, t00Var.b());
            if (playbackOffloadSupport == 0) {
                return o10.d;
            }
            n10 n10Var3 = new n10();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            n10Var3.a = true;
            n10Var3.b = r4;
            n10Var3.c = booleanValue;
            return n10Var3.a();
        } catch (IllegalArgumentException unused) {
            return o10.d;
        }
    }
}
