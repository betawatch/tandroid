// default package

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.webrtc.DtmfSender;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class hc3 implements pc6, os2, td, nwb, owb, vt3, NativeLifecycleLock.NativePointerCallable {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        switch (this.a) {
            case 12:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(ia4.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(ia4.class).getConstructor(null);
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

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        Set G = vn2Var.G(db0.class);
        v35 v35Var = v35.c;
        if (v35Var == null) {
            synchronized (v35.class) {
                v35Var = v35.c;
                if (v35Var == null) {
                    v35Var = new v35((byte) 0);
                    v35.c = v35Var;
                }
            }
        }
        return new sf3(G, v35Var);
    }

    @Override // owb
    public final void e(int i, View view) {
        Drawable background = view.getBackground();
        if (background instanceof uo2) {
            Drawable drawable = ((uo2) background).a;
            if (drawable instanceof ColorDrawable) {
                ((ColorDrawable) drawable).setColor(i);
                view.invalidate();
            }
        }
    }

    @Override // nwb
    public final int h(View view) {
        Drawable background = view.getBackground();
        if (!(background instanceof uo2)) {
            return 0;
        }
        Drawable drawable = ((uo2) background).a;
        if (drawable instanceof ColorDrawable) {
            return ((ColorDrawable) drawable).getColor();
        }
        return 0;
    }

    @Override // pc6
    public final void invoke(Object obj) {
        jk jkVar = (jk) obj;
        switch (this.a) {
            case 0:
                jkVar.getClass();
                break;
            case 1:
                jkVar.getClass();
                break;
            case 2:
                jkVar.getClass();
                break;
            case 3:
                jkVar.getClass();
                break;
            case 4:
                jkVar.getClass();
                break;
            case 5:
                jkVar.getClass();
                break;
            case 6:
                jkVar.getClass();
                break;
            case 7:
                jkVar.getClass();
                break;
            case 8:
                jkVar.getClass();
                break;
            case 9:
                jkVar.getClass();
                break;
            case 10:
                jkVar.getClass();
                break;
            default:
                jkVar.getClass();
                break;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 17:
                qh7.f1().edit().putBoolean("askedAboutMiuiLockscreen", true).commit();
                break;
            default:
                qh7.f1().edit().putBoolean("askedAboutFSILockscreen", true).commit();
                break;
        }
    }

    public /* synthetic */ hc3(byte b) {
        this.a = b;
    }

    @Override // vt3
    public final void release() {
    }
}
