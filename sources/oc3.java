// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class oc3 {
    public final Context a;
    public Boolean b;

    public oc3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final m20 a(n10 n10Var, et4 et4Var) {
        Boolean bool;
        boolean booleanValue;
        et4Var.getClass();
        int i = et4Var.P;
        n10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return m20.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = k20.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = et4Var.t;
        str.getClass();
        int c = xn7.c(str, et4Var.l);
        if (c == 0 || i2 < lbf.u(c)) {
            return m20.d;
        }
        int i3 = et4Var.O;
        if (i3 == -1) {
            i3 = lbf.v(et4Var.N);
        }
        if (i3 == 0) {
            return m20.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, n10Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return m20.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                l20 l20Var = new l20();
                l20Var.a = true;
                l20Var.b = r4;
                l20Var.c = booleanValue;
                return l20Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, n10Var.b())) {
                    return m20.d;
                }
                l20 l20Var2 = new l20();
                l20Var2.a = true;
                l20Var2.c = booleanValue;
                return l20Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, n10Var.b());
            if (playbackOffloadSupport == 0) {
                return m20.d;
            }
            l20 l20Var3 = new l20();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            l20Var3.a = true;
            l20Var3.b = r4;
            l20Var3.c = booleanValue;
            return l20Var3.a();
        } catch (IllegalArgumentException unused) {
            return m20.d;
        }
    }
}
