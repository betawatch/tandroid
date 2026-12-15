// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ei6 implements lt6, bz4, z37, q57, ew2, o57 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint f(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info g(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* synthetic */ void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // lt6
    public final int a(Object obj) {
        String str = ((dt6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ew2
    public final void accept(Object obj) {
        fp8 fp8Var = (fp8) obj;
        switch (this.a) {
            case 20:
                fp8Var.C0();
                break;
            case 21:
                fp8Var.d0();
                break;
            case 22:
            default:
                fp8Var.I();
                break;
            case 23:
                fp8Var.E0();
                break;
            case 24:
                fp8Var.C();
                break;
        }
    }

    @Override // o57
    public final void b(fp8 fp8Var, x27 x27Var, List list) {
        switch (this.a) {
            case 28:
                fp8Var.w0(list);
                break;
            default:
                fp8Var.w0(list);
                break;
        }
    }

    @Override // z37
    public final void d(w27 w27Var, int i) {
        switch (this.a) {
            case 15:
                w27Var.getClass();
                break;
            case 16:
                w27Var.b(i);
                break;
            default:
                w27Var.getClass();
                break;
        }
    }

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        switch (this.a) {
            case 18:
                a47Var.getClass();
                throw new ClassCastException();
            case 19:
                a47Var.getClass();
                throw new ClassCastException();
            case 22:
                return a47Var.m(x27Var);
            case 25:
                a47Var.getClass();
                throw new ClassCastException();
            default:
                iuf iufVar = a47Var.e;
                a47Var.q(x27Var);
                iufVar.getClass();
                return dye.c(new jja(-6));
        }
    }

    @Override // bz4
    public final Object n(Object obj) {
        switch (this.a) {
            case 9:
                return new TLRPC.TL_messageEntityBold();
            case 10:
                return new TLRPC.TL_messageEntityItalic();
            case 11:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    public /* synthetic */ ei6(byte b) {
        this.a = b;
    }
}
