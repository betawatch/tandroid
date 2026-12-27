// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ef3 implements bl6, ev2, ve, nsd, osd {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(mf4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(mf4.class).getConstructor(null);
        }
    }

    @Override // osd
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof kr2) {
            Drawable drawable = ((kr2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // nsd
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof kr2)) {
            return 0;
        }
        Drawable drawable = ((kr2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // bl6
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
                kq7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                kq7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        Set G = jq2Var.G(sc0.class);
        kb5 kb5Var = kb5.b;
        if (kb5Var == null) {
            synchronized (kb5.class) {
                kb5Var = kb5.b;
                if (kb5Var == null) {
                    kb5Var = new kb5((byte) 0);
                    kb5.b = kb5Var;
                }
            }
        }
        return new cj3(G, kb5Var);
    }

    public /* synthetic */ ef3(byte b) {
        this.a = b;
    }
}
