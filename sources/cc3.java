// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc3 implements kc6, ks2, nd, gwb, hwb, rt3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // ks2
    public final Object X(rn2 rn2Var) {
        Set G = rn2Var.G(ya0.class);
        p35 p35Var = p35.b;
        if (p35Var == null) {
            synchronized (p35.class) {
                p35Var = p35.b;
                if (p35Var == null) {
                    p35Var = new p35((byte) 0);
                    p35.b = p35Var;
                }
            }
        }
        return new mf3(G, p35Var);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(ea4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(ea4.class).getConstructor(null);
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

    @Override // hwb
    public final void e(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof qo2) {
            Drawable drawable = ((qo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // gwb
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof qo2)) {
            return 0;
        }
        Drawable drawable = ((qo2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // kc6
    public final void invoke(Object obj) {
        dk dkVar = (dk) obj;
        switch (this.a) {
            case 0:
                dkVar.getClass();
                break;
            case 1:
                dkVar.getClass();
                break;
            case 2:
                dkVar.getClass();
                break;
            case 3:
                dkVar.getClass();
                break;
            case 4:
                dkVar.getClass();
                break;
            case 5:
                dkVar.getClass();
                break;
            case 6:
                dkVar.getClass();
                break;
            case 7:
                dkVar.getClass();
                break;
            case 8:
                dkVar.getClass();
                break;
            case 9:
                dkVar.getClass();
                break;
            case 10:
                dkVar.getClass();
                break;
            default:
                dkVar.getClass();
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 17:
                kh7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                kh7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ cc3(byte b) {
        this.a = b;
    }

    @Override // rt3
    public final void release() {
    }
}
