// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class nf6 implements tq6, vx4, t17, l37, kv2, j37 {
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

    @Override // tq6
    public final int a(Object obj) {
        String str = ((lq6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // kv2
    public final void accept(Object obj) {
        tl8 tl8Var = (tl8) obj;
        switch (this.a) {
            case 19:
                tl8Var.C0();
                break;
            case 20:
                tl8Var.d0();
                break;
            case 21:
            default:
                tl8Var.I();
                break;
            case 22:
                tl8Var.E0();
                break;
            case 23:
                tl8Var.C();
                break;
        }
    }

    @Override // t17
    public final void b(s07 s07Var, int i) {
        switch (this.a) {
            case 14:
                s07Var.getClass();
                break;
            case 15:
                s07Var.b(i);
                break;
            default:
                s07Var.getClass();
                break;
        }
    }

    @Override // j37
    public final void c(tl8 tl8Var, t07 t07Var, List list) {
        switch (this.a) {
            case 27:
                tl8Var.w0(list);
                break;
            default:
                tl8Var.w0(list);
                break;
        }
    }

    @Override // vx4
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

    @Override // l37
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        switch (this.a) {
            case 17:
                u17Var.getClass();
                throw new ClassCastException();
            case 18:
                u17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                u17Var.getClass();
                throw new ClassCastException();
            case 21:
                return u17Var.m(t07Var);
            case 24:
                u17Var.getClass();
                throw new ClassCastException();
            case 25:
                jqf jqfVar = u17Var.e;
                u17Var.q(t07Var);
                jqfVar.getClass();
                return due.c(new sfa(-6));
        }
    }

    public /* synthetic */ nf6(byte b) {
        this.a = b;
    }
}
