// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ic3 implements af6, qs2, re, yme, xme {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void d(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // yme
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof wo2) {
            Drawable drawable = ((wo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // xme
    public final int b(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof wo2)) {
            return 0;
        }
        Drawable drawable = ((wo2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    public final Constructor c() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(xb4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(xb4.class).getConstructor(null);
        }
    }

    @Override // af6
    public final void invoke(Object obj) {
        bl blVar = (bl) obj;
        switch (this.a) {
            case 0:
                blVar.getClass();
                break;
            case 1:
                blVar.getClass();
                break;
            case 2:
                blVar.getClass();
                break;
            case 3:
                blVar.getClass();
                break;
            case 4:
                blVar.getClass();
                break;
            case 5:
                blVar.getClass();
                break;
            case 6:
                blVar.getClass();
                break;
            case 7:
                blVar.getClass();
                break;
            case 8:
                blVar.getClass();
                break;
            case 9:
                blVar.getClass();
                break;
            case 10:
                blVar.getClass();
                break;
            case 11:
                blVar.getClass();
                break;
            case 12:
                blVar.getClass();
                break;
            case 13:
                blVar.getClass();
                break;
            case 14:
                blVar.getClass();
                break;
            default:
                blVar.getClass();
                break;
        }
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        Set K = vn2Var.K(cc0.class);
        j75 j75Var = j75.c;
        if (j75Var == null) {
            synchronized (j75.class) {
                j75Var = j75.c;
                if (j75Var == null) {
                    j75Var = new j75((byte) 0);
                    j75.c = j75Var;
                }
            }
        }
        return new ig3(K, j75Var);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 22:
                mk7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                mk7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ ic3(byte b) {
        this.a = b;
    }
}
