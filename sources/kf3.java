// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kf3 implements fl6, kv2, we, c8c, d8c {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // d8c
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof qr2) {
            Drawable drawable = ((qr2) background).a;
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
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(rf4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(rf4.class).getConstructor(null);
        }
    }

    @Override // c8c
    public final int d(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof qr2)) {
            return 0;
        }
        Drawable drawable = ((qr2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // fl6
    public final void invoke(Object obj) {
        ql qlVar = (ql) obj;
        switch (this.a) {
            case 0:
                qlVar.getClass();
                break;
            case 1:
                qlVar.getClass();
                break;
            case 2:
                qlVar.getClass();
                break;
            case 3:
                qlVar.getClass();
                break;
            case 4:
                qlVar.getClass();
                break;
            case 5:
                qlVar.getClass();
                break;
            case 6:
                qlVar.getClass();
                break;
            case 7:
                qlVar.getClass();
                break;
            case 8:
                qlVar.getClass();
                break;
            case 9:
                qlVar.getClass();
                break;
            case 10:
                qlVar.getClass();
                break;
            case 11:
                qlVar.getClass();
                break;
            case 12:
                qlVar.getClass();
                break;
            case 13:
                qlVar.getClass();
                break;
            case 14:
                qlVar.getClass();
                break;
            default:
                qlVar.getClass();
                break;
        }
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        Set H = pq2Var.H(uc0.class);
        ob5 ob5Var = ob5.b;
        if (ob5Var == null) {
            synchronized (ob5.class) {
                ob5Var = ob5.b;
                if (ob5Var == null) {
                    ob5Var = new ob5((byte) 0);
                    ob5.b = ob5Var;
                }
            }
        }
        return new jj3(H, ob5Var);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 22:
                cq7.h1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                cq7.h1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ kf3(byte b) {
        this.a = b;
    }
}
