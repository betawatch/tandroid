// default package

import android.media.MediaCodecInfo;
import android.media.MediaRoute2Info;
import android.os.Build;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class eg6 implements mr6, ly4, l27, d47, ov2, b47 {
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

    @Override // mr6
    public final int a(Object obj) {
        String str = ((er6) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // ov2
    public final void accept(Object obj) {
        in8 in8Var = (in8) obj;
        switch (this.a) {
            case 19:
                in8Var.C0();
                break;
            case 20:
                in8Var.d0();
                break;
            case 21:
            default:
                in8Var.I();
                break;
            case 22:
                in8Var.E0();
                break;
            case 23:
                in8Var.C();
                break;
        }
    }

    @Override // l27
    public final void b(k17 k17Var, int i) {
        switch (this.a) {
            case 14:
                k17Var.getClass();
                break;
            case 15:
                k17Var.b(i);
                break;
            default:
                k17Var.getClass();
                break;
        }
    }

    @Override // b47
    public final void d(in8 in8Var, l17 l17Var, List list) {
        switch (this.a) {
            case 27:
                in8Var.w0(list);
                break;
            default:
                in8Var.w0(list);
                break;
        }
    }

    @Override // ly4
    public final Object l(Object obj) {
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

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        switch (this.a) {
            case 17:
                m27Var.getClass();
                throw new ClassCastException();
            case 18:
                m27Var.getClass();
                throw new ClassCastException();
            case 19:
            case 20:
            case 22:
            case 23:
            default:
                m27Var.getClass();
                throw new ClassCastException();
            case 21:
                return m27Var.m(l17Var);
            case 24:
                m27Var.getClass();
                throw new ClassCastException();
            case 25:
                esf esfVar = m27Var.e;
                m27Var.q(l17Var);
                esfVar.getClass();
                return yve.c(new lha(-6));
        }
    }

    public /* synthetic */ eg6(byte b) {
        this.a = b;
    }
}
