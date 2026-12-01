// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ue6 implements bq6, cx4, b17, t27, ru2, r27 {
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

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    @Override // bq6
    public final int a(Object obj) {
        String str = ((tp6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ru2
    public final void accept(Object obj) {
        cl8 cl8Var = (cl8) obj;
        switch (this.a) {
            case 19:
                cl8Var.C0();
                break;
            case 20:
                cl8Var.d0();
                break;
            case 21:
            default:
                cl8Var.I();
                break;
            case 22:
                cl8Var.E0();
                break;
            case 23:
                cl8Var.C();
                break;
        }
    }

    @Override // r27
    public final void b(cl8 cl8Var, b07 b07Var, List list) {
        switch (this.a) {
            case 27:
                cl8Var.w0(list);
                break;
            default:
                cl8Var.w0(list);
                break;
        }
    }

    @Override // b17
    public final void e(a07 a07Var, int i) {
        switch (this.a) {
            case 14:
                a07Var.getClass();
                break;
            case 15:
                a07Var.b(i);
                break;
            default:
                a07Var.getClass();
                break;
        }
    }

    @Override // cx4
    public final Object i(Object obj) {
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

    @Override // t27
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        switch (this.a) {
            case 17:
                c17Var.getClass();
                throw new ClassCastException();
            case 18:
                c17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                c17Var.getClass();
                throw new ClassCastException();
            case 21:
                return c17Var.m(b07Var);
            case 24:
                c17Var.getClass();
                throw new ClassCastException();
            case 25:
                jpf jpfVar = c17Var.e;
                c17Var.q(b07Var);
                jpfVar.getClass();
                return ete.c(new dfa(-6));
        }
    }

    public /* synthetic */ ue6(byte b) {
        this.a = b;
    }
}
