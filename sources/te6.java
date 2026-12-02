// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class te6 implements aq6, bx4, a17, s27, ru2, q27 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint e(Object obj) {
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

    @Override // aq6
    public final int a(Object obj) {
        String str = ((sp6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ru2
    public final void accept(Object obj) {
        el8 el8Var = (el8) obj;
        switch (this.a) {
            case 19:
                el8Var.C0();
                break;
            case 20:
                el8Var.d0();
                break;
            case 21:
            default:
                el8Var.I();
                break;
            case 22:
                el8Var.E0();
                break;
            case 23:
                el8Var.C();
                break;
        }
    }

    @Override // a17
    public final void b(zz6 zz6Var, int i) {
        switch (this.a) {
            case 14:
                zz6Var.getClass();
                break;
            case 15:
                zz6Var.b(i);
                break;
            default:
                zz6Var.getClass();
                break;
        }
    }

    @Override // q27
    public final void c(el8 el8Var, a07 a07Var, List list) {
        switch (this.a) {
            case 27:
                el8Var.w0(list);
                break;
            default:
                el8Var.w0(list);
                break;
        }
    }

    @Override // bx4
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

    @Override // s27
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        switch (this.a) {
            case 17:
                b17Var.getClass();
                throw new ClassCastException();
            case 18:
                b17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                b17Var.getClass();
                throw new ClassCastException();
            case 21:
                return b17Var.m(a07Var);
            case 24:
                b17Var.getClass();
                throw new ClassCastException();
            case 25:
                kpf kpfVar = b17Var.e;
                b17Var.q(a07Var);
                kpfVar.getClass();
                return fte.c(new efa(-6));
        }
    }

    public /* synthetic */ te6(byte b) {
        this.a = b;
    }
}
