// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class df3 implements zk6, dv2, ve, erd, frd {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(lf4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(lf4.class).getConstructor(null);
        }
    }

    @Override // frd
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof jr2) {
            Drawable drawable = ((jr2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // erd
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof jr2)) {
            return 0;
        }
        Drawable drawable = ((jr2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // zk6
    public final void invoke(Object obj) {
        ol olVar = (ol) obj;
        switch (this.a) {
            case 0:
                olVar.getClass();
                break;
            case 1:
                olVar.getClass();
                break;
            case 2:
                olVar.getClass();
                break;
            case 3:
                olVar.getClass();
                break;
            case 4:
                olVar.getClass();
                break;
            case 5:
                olVar.getClass();
                break;
            case 6:
                olVar.getClass();
                break;
            case 7:
                olVar.getClass();
                break;
            case 8:
                olVar.getClass();
                break;
            case 9:
                olVar.getClass();
                break;
            case 10:
                olVar.getClass();
                break;
            case 11:
                olVar.getClass();
                break;
            case 12:
                olVar.getClass();
                break;
            case 13:
                olVar.getClass();
                break;
            case 14:
                olVar.getClass();
                break;
            default:
                olVar.getClass();
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 22:
                wp7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                wp7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        Set G = iq2Var.G(sc0.class);
        jb5 jb5Var = jb5.b;
        if (jb5Var == null) {
            synchronized (jb5.class) {
                jb5Var = jb5.b;
                if (jb5Var == null) {
                    jb5Var = new jb5((byte) 0);
                    jb5.b = jb5Var;
                }
            }
        }
        return new bj3(G, jb5Var);
    }

    public /* synthetic */ df3(byte b) {
        this.a = b;
    }
}
