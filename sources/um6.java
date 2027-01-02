// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class um6 {
    public static boolean a = false;
    public static int b = 1;
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(hl0 hl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (hl0Var.a() < 11) {
                throw xo4.a();
            }
            int d = hl0Var.d(11);
            sb.append(g(d / 45));
            sb.append(g(d % 45));
            i -= 2;
        }
        if (i == 1) {
            if (hl0Var.a() < 6) {
                throw xo4.a();
            }
            sb.append(g(hl0Var.d(6)));
        }
        if (z) {
            for (int length = sb.length(); length < sb.length(); length++) {
                if (sb.charAt(length) == '%') {
                    if (length < sb.length() - 1) {
                        int i2 = length + 1;
                        if (sb.charAt(i2) == '%') {
                            sb.deleteCharAt(i2);
                        }
                    }
                    sb.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(hl0 hl0Var, StringBuilder sb, int i, zk1 zk1Var, ArrayList arrayList) {
        Charset charset;
        byte b2;
        if ((i << 3) > hl0Var.a()) {
            throw xo4.a();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) hl0Var.d(8);
        }
        if (zk1Var == null) {
            Charset charset2 = oab.b;
            boolean z = true;
            if (i <= 2 || !(((b2 = bArr[0]) == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2))) {
                boolean z2 = charset2 != null;
                boolean z3 = i > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z4 = z2;
                boolean z5 = true;
                while (i6 < i && (z || z4 || z5)) {
                    Charset charset3 = charset2;
                    byte b3 = bArr[i6];
                    boolean z6 = z;
                    int i15 = b3 & 255;
                    boolean z7 = z5;
                    if (z7) {
                        if (i7 > 0) {
                            if ((b3 & 192) == 128) {
                                i7--;
                            }
                            z5 = false;
                        } else if ((b3 & 128) != 0) {
                            if ((b3 & 64) != 0) {
                                int i16 = i7 + 1;
                                if ((b3 & 32) == 0) {
                                    i9++;
                                } else {
                                    i16 = i7 + 2;
                                    if ((b3 & 16) == 0) {
                                        i10++;
                                    } else {
                                        i7 += 3;
                                        if ((b3 & 8) == 0) {
                                            i11++;
                                        }
                                    }
                                }
                                i7 = i16;
                            }
                            z5 = false;
                        }
                        if (z6) {
                            if (i15 > 127 && i15 < 160) {
                                z6 = false;
                            } else if (i15 > 159 && (i15 < 192 || i15 == 215 || i15 == 247)) {
                                i12++;
                            }
                        }
                        if (z4) {
                            if (i8 > 0) {
                                if (i15 >= 64 && i15 != 127 && i15 <= 252) {
                                    i8--;
                                }
                                z4 = false;
                            } else {
                                if (i15 != 128 && i15 != 160 && i15 <= 239) {
                                    if (i15 <= 160 || i15 >= 224) {
                                        if (i15 > 127) {
                                            i8++;
                                            int i17 = i13 + 1;
                                            if (i17 > i4) {
                                                i4 = i17;
                                                i13 = i4;
                                            } else {
                                                i13 = i17;
                                            }
                                        } else {
                                            i13 = 0;
                                        }
                                        i14 = 0;
                                    } else {
                                        i5++;
                                        int i18 = i14 + 1;
                                        if (i18 > i2) {
                                            i2 = i18;
                                            i14 = i2;
                                        } else {
                                            i14 = i18;
                                        }
                                        i13 = 0;
                                    }
                                }
                                z4 = false;
                            }
                        }
                        i6++;
                        charset2 = charset3;
                        z = z6;
                    }
                    z5 = z7;
                    if (z6) {
                    }
                    if (z4) {
                    }
                    i6++;
                    charset2 = charset3;
                    z = z6;
                }
                Charset charset4 = charset2;
                boolean z8 = z;
                boolean z9 = z5;
                boolean z10 = (!z9 || i7 <= 0) ? z9 : false;
                boolean z11 = (!z4 || i8 <= 0) ? z4 : false;
                if (!z10 || (!z3 && i9 + i10 + i11 <= 0)) {
                    if (!z11 || (!oab.d && i2 < 3 && i4 < 3)) {
                        if (z8) {
                            if (!z11) {
                                charset = StandardCharsets.ISO_8859_1;
                            } else if ((i2 != 2 || i5 != 2) && i12 * 10 < i) {
                                charset = StandardCharsets.ISO_8859_1;
                            }
                        } else if (!z11) {
                            charset = z10 ? StandardCharsets.UTF_8 : oab.a;
                        }
                    }
                    charset = charset4;
                } else {
                    charset = StandardCharsets.UTF_8;
                }
            } else {
                charset = StandardCharsets.UTF_16;
            }
        } else {
            Charset charset5 = zk1Var.b;
            if (charset5 == null) {
                charset5 = Charset.forName(zk1Var.name());
            }
            charset = charset5;
        }
        sb.append(new String(bArr, charset));
        arrayList.add(bArr);
    }

    public static void c(hl0 hl0Var, StringBuilder sb, int i) {
        if (oab.c == null) {
            throw xo4.a();
        }
        if (i * 13 > hl0Var.a()) {
            throw xo4.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int d = hl0Var.d(13);
            int i3 = d / 96;
            int i4 = d % 96;
            if (i3 > 84 || i4 > 93) {
                throw xo4.a();
            }
            bArr[i2] = (byte) (i3 + (i3 < 10 ? jq7.q2 : jq7.v2));
            bArr[i2 + 1] = (byte) (i4 + jq7.q2);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, oab.c));
    }

    public static void d(hl0 hl0Var, StringBuilder sb, int i) {
        if (oab.b == null) {
            throw xo4.a();
        }
        if (i * 13 > hl0Var.a()) {
            throw xo4.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int d = hl0Var.d(13);
            int i3 = d / jq7.V2;
            int i4 = (d % jq7.V2) + 64;
            if (i4 == 127 || i4 > 252) {
                throw xo4.a();
            }
            bArr[i2] = (byte) (i3 + (i3 < 31 ? jq7.M1 : jq7.W2));
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, oab.b));
    }

    public static void e(hl0 hl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (hl0Var.a() < 10) {
                throw xo4.a();
            }
            int d = hl0Var.d(10);
            if (d >= 1000) {
                throw xo4.a();
            }
            sb.append(g(d / 100));
            sb.append(g((d / 10) % 10));
            sb.append(g(d % 10));
            i -= 3;
        }
        if (i == 2) {
            if (hl0Var.a() < 7) {
                throw xo4.a();
            }
            int d2 = hl0Var.d(7);
            if (d2 >= 100) {
                throw xo4.a();
            }
            sb.append(g(d2 / 10));
            sb.append(g(d2 % 10));
            return;
        }
        if (i == 1) {
            if (hl0Var.a() < 4) {
                throw xo4.a();
            }
            int d3 = hl0Var.d(4);
            if (d3 >= 10) {
                throw xo4.a();
            }
            sb.append(g(d3));
        }
    }

    public static synchronized int f(Context context) {
        synchronized (um6.class) {
            c7i.i(context, "Context is null");
            Log.d("um6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                o6h a2 = vji.a(context);
                try {
                    uog Z = a2.Z();
                    c7i.h(Z);
                    f6h.a = Z;
                    ruh b0 = a2.b0();
                    if (g3h.a == null) {
                        c7i.i(b0, "delegate must not be null");
                        g3h.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        xt7 xt7Var = new xt7(context);
                        Parcel R = a2.R();
                        aug.c(R, xt7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("um6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("um6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new kp2(e2);
                }
            } catch (x35 e3) {
                return e3.a;
            }
        }
    }

    public static char g(int i) {
        if (i < 45) {
            return c[i];
        }
        throw xo4.a();
    }
}
