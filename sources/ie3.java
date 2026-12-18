// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie3 implements yj6, ju2, wd, j7c, k7c {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(pe4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(pe4.class).getConstructor(null);
        }
    }

    @Override // k7c
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof pq2) {
            Drawable drawable = ((pq2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // j7c
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof pq2)) {
            return 0;
        }
        Drawable drawable = ((pq2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // yj6
    public final void invoke(Object obj) {
        qk qkVar = (qk) obj;
        switch (this.a) {
            case 0:
                qkVar.getClass();
                break;
            case 1:
                qkVar.getClass();
                break;
            case 2:
                qkVar.getClass();
                break;
            case 3:
                qkVar.getClass();
                break;
            case 4:
                qkVar.getClass();
                break;
            case 5:
                qkVar.getClass();
                break;
            case 6:
                qkVar.getClass();
                break;
            case 7:
                qkVar.getClass();
                break;
            case 8:
                qkVar.getClass();
                break;
            case 9:
                qkVar.getClass();
                break;
            case 10:
                qkVar.getClass();
                break;
            case 11:
                qkVar.getClass();
                break;
            case 12:
                qkVar.getClass();
                break;
            case 13:
                qkVar.getClass();
                break;
            case 14:
                qkVar.getClass();
                break;
            default:
                qkVar.getClass();
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 22:
                ep7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                ep7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        Set H = pp2Var.H(ub0.class);
        ha5 ha5Var = ha5.b;
        if (ha5Var == null) {
            synchronized (ha5.class) {
                ha5Var = ha5.b;
                if (ha5Var == null) {
                    ha5Var = new ha5((byte) 0);
                    ha5.b = ha5Var;
                }
            }
        }
        return new gi3(H, ha5Var);
    }

    public /* synthetic */ ie3(byte b) {
        this.a = b;
    }
}
