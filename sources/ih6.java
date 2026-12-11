// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ih6 implements qs6, ny4, d37, v47, sv2, t47 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info f(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* synthetic */ void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // qs6
    public final int a(Object obj) {
        String str = ((is6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // sv2
    public final void accept(Object obj) {
        fo8 fo8Var = (fo8) obj;
        switch (this.a) {
            case 19:
                fo8Var.C0();
                break;
            case 20:
                fo8Var.d0();
                break;
            case 21:
            default:
                fo8Var.I();
                break;
            case 22:
                fo8Var.E0();
                break;
            case 23:
                fo8Var.C();
                break;
        }
    }

    @Override // t47
    public final void b(fo8 fo8Var, d27 d27Var, List list) {
        switch (this.a) {
            case 27:
                fo8Var.w0(list);
                break;
            default:
                fo8Var.w0(list);
                break;
        }
    }

    @Override // d37
    public final void e(c27 c27Var, int i) {
        switch (this.a) {
            case 14:
                c27Var.getClass();
                break;
            case 15:
                c27Var.b(i);
                break;
            default:
                c27Var.getClass();
                break;
        }
    }

    @Override // ny4
    public final Object j(Object obj) {
        switch (this.a) {
            case 8:
                return new TLRPC.TL_messageEntityBold();
            case 9:
                return new TLRPC.TL_messageEntityItalic();
            case 10:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override // v47
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        switch (this.a) {
            case 17:
                e37Var.getClass();
                throw new ClassCastException();
            case 18:
                e37Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                e37Var.getClass();
                throw new ClassCastException();
            case 21:
                return e37Var.m(d27Var);
            case 24:
                e37Var.getClass();
                throw new ClassCastException();
            case 25:
                psf psfVar = e37Var.e;
                e37Var.q(d27Var);
                psfVar.getClass();
                return jwe.c(new yha(-6));
        }
    }

    public /* synthetic */ ih6(byte b) {
        this.a = b;
    }
}
