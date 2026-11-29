// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mo6 implements uo6, fw4, uz6, m17, tu2, k17 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint d(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info e(Object obj) {
        return (MediaRoute2Info) obj;
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    @Override // uo6
    public final int a(Object obj) {
        String str = ((lo6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // tu2
    public final void accept(Object obj) {
        zi8 zi8Var = (zi8) obj;
        switch (this.a) {
            case 14:
                zi8Var.C0();
                break;
            case 15:
                zi8Var.d0();
                break;
            case 17:
                zi8Var.E0();
                break;
            case 18:
                zi8Var.C();
                break;
            case 21:
                zi8Var.I();
                break;
            case 25:
                zi8Var.a0();
                break;
            case 27:
                zi8Var.E();
                break;
            default:
                zi8Var.a();
                break;
        }
    }

    @Override // k17
    public final void b(zi8 zi8Var, uy6 uy6Var, List list) {
        switch (this.a) {
            case 22:
                zi8Var.w0(list);
                break;
            default:
                zi8Var.w0(list);
                break;
        }
    }

    @Override // uz6
    public final void c(ty6 ty6Var, int i) {
        switch (this.a) {
            case 9:
                ty6Var.getClass();
                break;
            case 10:
                ty6Var.b(i);
                break;
            default:
                ty6Var.getClass();
                break;
        }
    }

    @Override // fw4
    public final Object j(Object obj) {
        switch (this.a) {
            case 3:
                return new TLRPC.TL_messageEntityBold();
            case 4:
                return new TLRPC.TL_messageEntityItalic();
            case 5:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override // m17
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        switch (this.a) {
            case 12:
                vz6Var.getClass();
                throw new ClassCastException();
            case 13:
                vz6Var.getClass();
                throw new ClassCastException();
            case 16:
                return vz6Var.m(uy6Var);
            case 19:
                vz6Var.getClass();
                throw new ClassCastException();
            case 20:
                bnf bnfVar = vz6Var.e;
                vz6Var.q(uy6Var);
                bnfVar.getClass();
                return pqe.c(new zca(-6));
            case 24:
                vz6Var.getClass();
                throw new ClassCastException();
            case 26:
                vz6Var.getClass();
                throw new ClassCastException();
            default:
                vz6Var.getClass();
                throw new ClassCastException();
        }
    }

    public /* synthetic */ mo6(byte b) {
        this.a = b;
    }
}
