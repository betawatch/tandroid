// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jb3 implements fb6, wr2, ed, xtb, ytb, ws3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        Set H = dn2Var.H(ka0.class);
        m25 m25Var = m25.b;
        if (m25Var == null) {
            synchronized (m25.class) {
                m25Var = m25.b;
                if (m25Var == null) {
                    m25Var = new m25((byte) 0);
                    m25.b = m25Var;
                }
            }
        }
        return new te3(H, m25Var);
    }

    @Override // ytb
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof co2) {
            Drawable drawable = ((co2) background).a;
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
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(l94.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(l94.class).getConstructor(null);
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

    @Override // xtb
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof co2)) {
            return 0;
        }
        Drawable drawable = ((co2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // fb6
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        switch (this.a) {
            case 0:
                ujVar.getClass();
                break;
            case 1:
                ujVar.getClass();
                break;
            case 2:
                ujVar.getClass();
                break;
            case 3:
                ujVar.getClass();
                break;
            case 4:
                ujVar.getClass();
                break;
            case 5:
                ujVar.getClass();
                break;
            case 6:
                ujVar.getClass();
                break;
            case 7:
                ujVar.getClass();
                break;
            case 8:
                ujVar.getClass();
                break;
            case 9:
                ujVar.getClass();
                break;
            case 10:
                ujVar.getClass();
                break;
            default:
                ujVar.getClass();
                break;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 17:
                fg7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                fg7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ jb3(byte b) {
        this.a = b;
    }

    @Override // ws3
    public final void release() {
    }
}
