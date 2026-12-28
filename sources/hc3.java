// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc3 implements we6, ps2, re, ake, zje {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(wb4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(wb4.class).getConstructor(null);
        }
    }

    @Override // ake
    public final void b(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof vo2) {
            Drawable drawable = ((vo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // zje
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof vo2)) {
            return 0;
        }
        Drawable drawable = ((vo2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // we6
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

    @Override // ps2
    public final Object r0(un2 un2Var) {
        Set K = un2Var.K(cc0.class);
        i75 i75Var = i75.c;
        if (i75Var == null) {
            synchronized (i75.class) {
                i75Var = i75.c;
                if (i75Var == null) {
                    i75Var = new i75((byte) 0);
                    i75.c = i75Var;
                }
            }
        }
        return new hg3(K, i75Var);
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 22:
                gj7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                gj7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ hc3(byte b) {
        this.a = b;
    }
}
