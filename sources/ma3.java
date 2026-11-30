// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ma3 implements e96, cr2, ed, krb, lrb, yr3, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 10:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(n84.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(n84.class).getConstructor(null);
        }
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        Set G = jm2Var.G(aa0.class);
        t05 t05Var = t05.b;
        if (t05Var == null) {
            synchronized (t05.class) {
                t05Var = t05.b;
                if (t05Var == null) {
                    t05Var = new t05((byte) 0);
                    t05.b = t05Var;
                }
            }
        }
        return new vd3(G, t05Var);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$canInsertDtmf$0;
        String lambda$tones$2;
        Integer lambda$duration$3;
        Integer lambda$interToneGap$4;
        switch (this.a) {
            case 25:
                lambda$canInsertDtmf$0 = DtmfSender.lambda$canInsertDtmf$0(j);
                return lambda$canInsertDtmf$0;
            case 26:
                lambda$tones$2 = DtmfSender.lambda$tones$2(j);
                return lambda$tones$2;
            case 27:
                lambda$duration$3 = DtmfSender.lambda$duration$3(j);
                return lambda$duration$3;
            default:
                lambda$interToneGap$4 = DtmfSender.lambda$interToneGap$4(j);
                return lambda$interToneGap$4;
        }
    }

    @Override // lrb
    public final void d(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof in2) {
            Drawable drawable = ((in2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // krb
    public final int f(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof in2)) {
            return 0;
        }
        Drawable drawable = ((in2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // e96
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
            default:
                ujVar.getClass();
                break;
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 15:
                ce7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                ce7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ ma3(byte b) {
        this.a = b;
    }

    @Override // yr3
    public final void release() {
    }
}
