// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class qf3 {
    public final Context a;
    public Boolean b;

    public qf3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final d30 a(e20 e20Var, gx4 gx4Var) {
        Boolean bool;
        boolean booleanValue;
        gx4Var.getClass();
        int i = gx4Var.P;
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
        String str = gx4Var.t;
        str.getClass();
        int c = lt7.c(str, gx4Var.l);
        if (c == 0 || i2 < swc.u(c)) {
            return d30.d;
        }
        int i3 = gx4Var.O;
        if (i3 == -1) {
            i3 = swc.v(gx4Var.N);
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
