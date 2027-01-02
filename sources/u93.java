// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u93 {
    public final Context a;
    public Boolean b;

    public u93(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final g20 a(h10 h10Var, wo4 wo4Var) {
        Boolean bool;
        boolean booleanValue;
        wo4Var.getClass();
        int i = wo4Var.P;
        h10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return g20.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = e20.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = wo4Var.t;
        str.getClass();
        int c = ch7.c(str, wo4Var.l);
        if (c == 0 || i2 < ojf.u(c)) {
            return g20.d;
        }
        int i3 = wo4Var.O;
        if (i3 == -1) {
            i3 = ojf.v(wo4Var.N);
        }
        if (i3 == 0) {
            return g20.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, h10Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return g20.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                f20 f20Var = new f20();
                f20Var.a = true;
                f20Var.b = r4;
                f20Var.c = booleanValue;
                return f20Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, h10Var.b())) {
                    return g20.d;
                }
                f20 f20Var2 = new f20();
                f20Var2.a = true;
                f20Var2.c = booleanValue;
                return f20Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, h10Var.b());
            if (playbackOffloadSupport == 0) {
                return g20.d;
            }
            f20 f20Var3 = new f20();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            f20Var3.a = true;
            f20Var3.b = r4;
            f20Var3.c = booleanValue;
            return f20Var3.a();
        } catch (IllegalArgumentException unused) {
            return g20.d;
        }
    }
}
