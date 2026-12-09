// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jh6 implements rs6, py4, p37, h57, uv2, f57 {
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

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // rs6
    public final int a(Object obj) {
        String str = ((js6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // uv2
    public final void accept(Object obj) {
        po8 po8Var = (po8) obj;
        switch (this.a) {
            case 19:
                po8Var.C0();
                break;
            case 20:
                po8Var.d0();
                break;
            case 21:
            default:
                po8Var.I();
                break;
            case 22:
                po8Var.E0();
                break;
            case 23:
                po8Var.C();
                break;
        }
    }

    @Override // f57
    public final void b(po8 po8Var, p27 p27Var, List list) {
        switch (this.a) {
            case 27:
                po8Var.w0(list);
                break;
            default:
                po8Var.w0(list);
                break;
        }
    }

    @Override // p37
    public final void e(o27 o27Var, int i) {
        switch (this.a) {
            case 14:
                o27Var.getClass();
                break;
            case 15:
                o27Var.b(i);
                break;
            default:
                o27Var.getClass();
                break;
        }
    }

    @Override // py4
    public final Object h(Object obj) {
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

    @Override // h57
    public final Object n(q37 q37Var, p27 p27Var, int i) {
        switch (this.a) {
            case 17:
                q37Var.getClass();
                throw new ClassCastException();
            case 18:
                q37Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                q37Var.getClass();
                throw new ClassCastException();
            case 21:
                return q37Var.m(p27Var);
            case 24:
                q37Var.getClass();
                throw new ClassCastException();
            case 25:
                xsf xsfVar = q37Var.e;
                q37Var.q(p27Var);
                xsfVar.getClass();
                return rwe.c(new gia(-6));
        }
    }

    public /* synthetic */ jh6(byte b) {
        this.a = b;
    }
}
