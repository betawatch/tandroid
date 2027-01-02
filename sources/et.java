// default package

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class et extends abi {
    public final /* synthetic */ byte a;

    public /* synthetic */ et(byte b) {
        this.a = b;
    }

    public static t44 c(r18 r18Var) {
        String v = r18Var.v();
        v.getClass();
        String v2 = r18Var.v();
        v2.getClass();
        return new t44(v, v2, r18Var.u(), r18Var.u(), Arrays.copyOfRange(r18Var.a, r18Var.b, r18Var.c));
    }

    @Override // abi
    public final tg7 b(vg7 vg7Var, ByteBuffer byteBuffer) {
        switch (this.a) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                ue1 ue1Var = new ue1(byteBuffer.limit(), byteBuffer.array());
                ue1Var.n(12);
                int d = (ue1Var.d() + ue1Var.f(12)) - 4;
                ue1Var.n(44);
                ue1Var.o(ue1Var.f(12));
                ue1Var.n(16);
                ArrayList arrayList = new ArrayList();
                while (ue1Var.d() < d) {
                    ue1Var.n(48);
                    int f = ue1Var.f(8);
                    ue1Var.n(4);
                    int d2 = ue1Var.d() + ue1Var.f(12);
                    String str = null;
                    String str2 = null;
                    while (ue1Var.d() < d2) {
                        int f2 = ue1Var.f(8);
                        int f3 = ue1Var.f(8);
                        int d3 = ue1Var.d() + f3;
                        if (f2 == 2) {
                            int f4 = ue1Var.f(16);
                            ue1Var.n(8);
                            if (f4 == 3) {
                                while (ue1Var.d() < d3) {
                                    int f5 = ue1Var.f(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[f5];
                                    ue1Var.i(f5, bArr);
                                    String str3 = new String(bArr, charset);
                                    int f6 = ue1Var.f(8);
                                    for (int i = 0; i < f6; i++) {
                                        ue1Var.o(ue1Var.f(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (f2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[f3];
                            ue1Var.i(f3, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        ue1Var.l(d3 << 3);
                    }
                    ue1Var.l(d2 << 3);
                    if (str != null && str2 != null) {
                        arrayList.add(new dt(f, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new tg7(arrayList);
            default:
                return new tg7(c(new r18(byteBuffer.limit(), byteBuffer.array())));
        }
    }
}
