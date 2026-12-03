// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class fc3 {
    public final Context a;
    public Boolean b;

    public fc3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final j10 a(o00 o00Var, er4 er4Var) {
        Boolean bool;
        boolean booleanValue;
        er4Var.getClass();
        int i = er4Var.P;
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
        String str = er4Var.t;
        str.getClass();
        int c = jk7.c(str, er4Var.l);
        if (c == 0 || i2 < hic.s(c)) {
            return j10.d;
        }
        int i3 = er4Var.O;
        if (i3 == -1) {
            i3 = hic.t(er4Var.N);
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
