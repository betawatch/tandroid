// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc3 implements yb6, js2, md, rub, sub, pt3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        Set H = rn2Var.H(xa0.class);
        f35 f35Var = f35.b;
        if (f35Var == null) {
            synchronized (f35.class) {
                f35Var = f35.b;
                if (f35Var == null) {
                    f35Var = new f35((byte) 0);
                    f35.b = f35Var;
                }
            }
        }
        return new mf3(H, f35Var);
    }

    @Override // sub
    public final void a(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof po2) {
            Drawable drawable = ((po2) background).a;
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

    @Override // rub
    public final int e(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof po2)) {
            return 0;
        }
        Drawable drawable = ((po2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // yb6
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        switch (this.a) {
            case 0:
                ckVar.getClass();
                break;
            case 1:
                ckVar.getClass();
                break;
            case 2:
                ckVar.getClass();
                break;
            case 3:
                ckVar.getClass();
                break;
            case 4:
                ckVar.getClass();
                break;
            case 5:
                ckVar.getClass();
                break;
            case 6:
                ckVar.getClass();
                break;
            case 7:
                ckVar.getClass();
                break;
            case 8:
                ckVar.getClass();
                break;
            case 9:
                ckVar.getClass();
                break;
            case 10:
                ckVar.getClass();
                break;
            default:
                ckVar.getClass();
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 17:
                yg7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                yg7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ cc3(byte b) {
        this.a = b;
    }

    @Override // pt3
    public final void release() {
    }
}
