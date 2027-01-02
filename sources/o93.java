// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o93 implements j96, eq2, te, dwe, cwe {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void d(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        Set K = ll2Var.K(wb0.class);
        t25 t25Var = t25.b;
        if (t25Var == null) {
            synchronized (t25.class) {
                t25Var = t25.b;
                if (t25Var == null) {
                    t25Var = new t25((byte) 0);
                    t25.b = t25Var;
                }
            }
        }
        return new nd3(K, t25Var);
    }

    @Override // dwe
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof mm2) {
            Drawable drawable = ((mm2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    public final Constructor b() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(e84.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(e84.class).getConstructor(null);
        }
    }

    @Override // cwe
    public final int c(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof mm2)) {
            return 0;
        }
        Drawable drawable = ((mm2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // j96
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

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 22:
                rd7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                rd7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ o93(byte b) {
        this.a = b;
    }
}
