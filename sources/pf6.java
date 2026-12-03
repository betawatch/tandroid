// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class pf6 implements vq6, xx4, v17, n37, lv2, l37 {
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

    @Override // vq6
    public final int a(Object obj) {
        String str = ((nq6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // lv2
    public final void accept(Object obj) {
        ul8 ul8Var = (ul8) obj;
        switch (this.a) {
            case 19:
                ul8Var.C0();
                break;
            case 20:
                ul8Var.d0();
                break;
            case 21:
            default:
                ul8Var.I();
                break;
            case 22:
                ul8Var.E0();
                break;
            case 23:
                ul8Var.C();
                break;
        }
    }

    @Override // v17
    public final void b(t07 t07Var, int i) {
        switch (this.a) {
            case 14:
                t07Var.getClass();
                break;
            case 15:
                t07Var.b(i);
                break;
            default:
                t07Var.getClass();
                break;
        }
    }

    @Override // l37
    public final void c(ul8 ul8Var, u07 u07Var, List list) {
        switch (this.a) {
            case 27:
                ul8Var.w0(list);
                break;
            default:
                ul8Var.w0(list);
                break;
        }
    }

    @Override // xx4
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

    @Override // n37
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        switch (this.a) {
            case 17:
                w17Var.getClass();
                throw new ClassCastException();
            case 18:
                w17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                w17Var.getClass();
                throw new ClassCastException();
            case 21:
                return w17Var.m(u07Var);
            case 24:
                w17Var.getClass();
                throw new ClassCastException();
            case 25:
                jqf jqfVar = w17Var.e;
                w17Var.q(u07Var);
                jqfVar.getClass();
                return due.c(new tfa(-6));
        }
    }

    public /* synthetic */ pf6(byte b) {
        this.a = b;
    }
}
