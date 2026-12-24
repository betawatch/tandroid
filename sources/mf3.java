// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mf3 implements hl6, mv2, we, k9c, l9c {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 17:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(tf4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(tf4.class).getConstructor(null);
        }
    }

    @Override // l9c
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof sr2) {
            Drawable drawable = ((sr2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // k9c
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof sr2)) {
            return 0;
        }
        Drawable drawable = ((sr2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // hl6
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

    @Override // mv2
    public final Object w(rq2 rq2Var) {
        Set H = rq2Var.H(uc0.class);
        qb5 qb5Var = qb5.b;
        if (qb5Var == null) {
            synchronized (qb5.class) {
                qb5Var = qb5.b;
                if (qb5Var == null) {
                    qb5Var = new qb5((byte) 0);
                    qb5.b = qb5Var;
                }
            }
        }
        return new lj3(H, qb5Var);
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 22:
                pq7.g1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                pq7.g1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ mf3(byte b) {
        this.a = b;
    }
}
