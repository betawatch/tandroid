// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ta3 implements mb6, ar2, te, zve, yve {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(w94.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(w94.class).getConstructor(null);
        }
    }

    @Override // zve
    public final void b(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof in2) {
            Drawable drawable = ((in2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // yve
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof in2)) {
            return 0;
        }
        Drawable drawable = ((in2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        switch (this.a) {
            case 0:
                dlVar.getClass();
                break;
            case 1:
                dlVar.getClass();
                break;
            case 2:
                dlVar.getClass();
                break;
            case 3:
                dlVar.getClass();
                break;
            case 4:
                dlVar.getClass();
                break;
            case 5:
                dlVar.getClass();
                break;
            case 6:
                dlVar.getClass();
                break;
            case 7:
                dlVar.getClass();
                break;
            case 8:
                dlVar.getClass();
                break;
            case 9:
                dlVar.getClass();
                break;
            case 10:
                dlVar.getClass();
                break;
            case 11:
                dlVar.getClass();
                break;
            case 12:
                dlVar.getClass();
                break;
            case 13:
                dlVar.getClass();
                break;
            case 14:
                dlVar.getClass();
                break;
            default:
                dlVar.getClass();
                break;
        }
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        Set M = hm2Var.M(xb0.class);
        p45 p45Var = p45.b;
        if (p45Var == null) {
            synchronized (p45.class) {
                p45Var = p45.b;
                if (p45Var == null) {
                    p45Var = new p45((byte) 0);
                    p45.b = p45Var;
                }
            }
        }
        return new re3(M, p45Var);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 22:
                gg7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                gg7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ ta3(byte b) {
        this.a = b;
    }
}
