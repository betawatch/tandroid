// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oa3 {
    public final Context a;
    public Boolean b;

    public oa3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final k00 a(nz nzVar, ip4 ip4Var) {
        Boolean bool;
        boolean booleanValue;
        ip4Var.getClass();
        int i = ip4Var.P;
        nzVar.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return k00.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = i00.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = ip4Var.t;
        str.getClass();
        int c = lh7.c(str, ip4Var.l);
        if (c == 0 || i2 < xec.s(c)) {
            return k00.d;
        }
        int i3 = ip4Var.O;
        if (i3 == -1) {
            i3 = xec.t(ip4Var.N);
        }
        if (i3 == 0) {
            return k00.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, nzVar.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return k00.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                j00 j00Var = new j00();
                j00Var.a = true;
                j00Var.b = r4;
                j00Var.c = booleanValue;
                return j00Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, nzVar.b())) {
                    return k00.d;
                }
                j00 j00Var2 = new j00();
                j00Var2.a = true;
                j00Var2.c = booleanValue;
                return j00Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, nzVar.b());
            if (playbackOffloadSupport == 0) {
                return k00.d;
            }
            j00 j00Var3 = new j00();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            j00Var3.a = true;
            j00Var3.b = r4;
            j00Var3.c = booleanValue;
            return j00Var3.a();
        } catch (IllegalArgumentException unused) {
            return k00.d;
        }
    }
}
