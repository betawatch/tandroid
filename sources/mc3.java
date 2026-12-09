// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc3 implements ud6, ts2, vd, ixb, jxb, zt3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(ma4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(ma4.class).getConstructor(null);
        }
    }

    @Override // jxb
    public final void c(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof zo2) {
            Drawable drawable = ((zo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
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

    @Override // ixb
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof zo2)) {
            return 0;
        }
        Drawable drawable = ((zo2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        Set H = ao2Var.H(ib0.class);
        a55 a55Var = a55.c;
        if (a55Var == null) {
            synchronized (a55.class) {
                a55Var = a55.c;
                if (a55Var == null) {
                    a55Var = new a55((byte) 0);
                    a55.c = a55Var;
                }
            }
        }
        return new wf3(H, a55Var);
    }

    @Override // ud6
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
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 17:
                xi7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                xi7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ mc3(byte b) {
        this.a = b;
    }

    @Override // zt3
    public final void release() {
    }
}
