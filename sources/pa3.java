// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pa3 implements ha6, dr2, fd, ssb, tsb, bs3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // tsb
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof jn2) {
            Drawable drawable = ((jn2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    public final Constructor b() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(p84.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(p84.class).getConstructor(null);
        }
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        Set G = km2Var.G(aa0.class);
        o15 o15Var = o15.b;
        if (o15Var == null) {
            synchronized (o15.class) {
                o15Var = o15.b;
                if (o15Var == null) {
                    o15Var = new o15((byte) 0);
                    o15.b = o15Var;
                }
            }
        }
        return new yd3(G, o15Var);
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

    @Override // ssb
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof jn2)) {
            return 0;
        }
        Drawable drawable = ((jn2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // ha6
    public final void invoke(Object obj) {
        vj vjVar = (vj) obj;
        switch (this.a) {
            case 0:
                vjVar.getClass();
                break;
            case 1:
                vjVar.getClass();
                break;
            case 2:
                vjVar.getClass();
                break;
            case 3:
                vjVar.getClass();
                break;
            case 4:
                vjVar.getClass();
                break;
            case 5:
                vjVar.getClass();
                break;
            case 6:
                vjVar.getClass();
                break;
            case 7:
                vjVar.getClass();
                break;
            case 8:
                vjVar.getClass();
                break;
            case 9:
                vjVar.getClass();
                break;
            case 10:
                vjVar.getClass();
                break;
            default:
                vjVar.getClass();
                break;
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        switch (this.a) {
            case 17:
                ef7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                ef7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ pa3(byte b) {
        this.a = b;
    }

    @Override // bs3
    public final void release() {
    }
}
