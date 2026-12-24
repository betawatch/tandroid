// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc3 implements gf6, ct2, vd, o1c, p1c, pu3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        Set F = ko2Var.F(jb0.class);
        d65 d65Var = d65.b;
        if (d65Var == null) {
            synchronized (d65.class) {
                d65Var = d65.b;
                if (d65Var == null) {
                    d65Var = new d65((byte) 0);
                    d65.b = d65Var;
                }
            }
        }
        return new fg3(F, d65Var);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(za4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(za4.class).getConstructor(null);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        switch (this.a) {
            case 27:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 28:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            default:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
        }
    }

    @Override // p1c
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof jp2) {
            Drawable drawable = ((jp2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // o1c
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof jp2)) {
            return 0;
        }
        Drawable drawable = ((jp2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // gf6
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        switch (this.a) {
            case 0:
                pkVar.getClass();
                break;
            case 1:
                pkVar.getClass();
                break;
            case 2:
                pkVar.getClass();
                break;
            case 3:
                pkVar.getClass();
                break;
            case 4:
                pkVar.getClass();
                break;
            case 5:
                pkVar.getClass();
                break;
            case 6:
                pkVar.getClass();
                break;
            case 7:
                pkVar.getClass();
                break;
            case 8:
                pkVar.getClass();
                break;
            case 9:
                pkVar.getClass();
                break;
            case 10:
                pkVar.getClass();
                break;
            default:
                pkVar.getClass();
                break;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 17:
                pk7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                pk7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ tc3(byte b) {
        this.a = b;
    }

    @Override // pu3
    public final void release() {
    }
}
