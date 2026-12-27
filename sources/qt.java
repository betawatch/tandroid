// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qt extends n5h {
    public final /* synthetic */ byte a;

    public /* synthetic */ qt(byte b) {
        this.a = b;
    }

    public static zb4 c(td8 td8Var) {
        String v = td8Var.v();
        v.getClass();
        String v2 = td8Var.v();
        v2.getClass();
        return new zb4(v, v2, td8Var.u(), td8Var.u(), Arrays.copyOfRange(td8Var.a, td8Var.b, td8Var.c));
    }

    @Override // n5h
    public final ys7 b(at7 at7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                wg1 wg1Var = new wg1(byteBuffer.limit(), byteBuffer.array());
                wg1Var.n(12);
                int d = (wg1Var.d() + wg1Var.f(12)) - 4;
                wg1Var.n(44);
                wg1Var.o(wg1Var.f(12));
                wg1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (wg1Var.d() < d) {
                    wg1Var.n(48);
                    int f = wg1Var.f(8);
                    wg1Var.n(4);
                    int d2 = wg1Var.d() + wg1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (wg1Var.d() < d2) {
                        int f2 = wg1Var.f(8);
                        int f3 = wg1Var.f(8);
                        int d3 = wg1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = wg1Var.f(16);
                            wg1Var.n(8);
                            if (f4 == 3) {
                                while (wg1Var.d() < d3) {
                                    int f5 = wg1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    wg1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = wg1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        wg1Var.o(wg1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            wg1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        wg1Var.l(d3 << 3);
                    }
                    wg1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new pt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new ys7(arrayList);
            default:
                return new ys7(c(new td8(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
