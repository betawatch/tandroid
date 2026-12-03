// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class of6 implements uq6, wx4, u17, m37, kv2, k37 {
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

    @Override // uq6
    public final int a(Object obj) {
        String str = ((mq6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // kv2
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

    @Override // u17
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

    @Override // k37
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

    @Override // wx4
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

    @Override // m37
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        switch (this.a) {
            case 17:
                v17Var.getClass();
                throw new ClassCastException();
            case 18:
                v17Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                v17Var.getClass();
                throw new ClassCastException();
            case 21:
                return v17Var.m(u07Var);
            case 24:
                v17Var.getClass();
                throw new ClassCastException();
            case 25:
                kqf kqfVar = v17Var.e;
                v17Var.q(u07Var);
                kqfVar.getClass();
                return eue.c(new tfa(-6));
        }
    }

    public /* synthetic */ of6(byte b) {
        this.a = b;
    }
}
