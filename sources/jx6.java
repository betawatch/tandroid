// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class jx6 {
    public static boolean a = false;
    public static int b = 1;
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', ' ', '$', '%', '*', '+', '-', '.', '/', ':'};

    public static void a(nl0 nl0Var, StringBuilder sb, int i, boolean z) {
        while (i > 1) {
            if (nl0Var.a() < 11) {
                throw fw4.a();
            }
            int d = nl0Var.d(11);
            sb.append(g(d / 45));
            sb.append(g(d % 45));
            i -= 2;
        }
        if (i == 1) {
            if (nl0Var.a() < 6) {
                throw fw4.a();
            }
            sb.append(g(nl0Var.d(6)));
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

    /* JADX WARN: Removed duplicated region for block: B:131:0x011b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(nl0 nl0Var, StringBuilder sb, int i, rm1 rm1Var, ArrayList arrayList) {
        Charset forName;
        boolean z;
        byte b2;
        if ((i << 3) > nl0Var.a()) {
            throw fw4.a();
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) nl0Var.d(8);
        }
        if (rm1Var == null) {
            Charset charset = avb.b;
            boolean z2 = true;
            if (i <= 2 || !(((b2 = bArr[0]) == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2))) {
                boolean z3 = charset != null;
                boolean z4 = i > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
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
                boolean z5 = z3;
                boolean z6 = true;
                while (i6 < i && (z2 || z5 || z6)) {
                    Charset charset2 = charset;
                    byte b3 = bArr[i6];
                    boolean z7 = z2;
                    int i15 = b3 & 255;
                    if (z6) {
                        if (i7 <= 0) {
                            z = z6;
                            if ((b3 & 128) != 0) {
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
                            }
                        } else if ((b3 & 128) != 0) {
                            i7--;
                            if (z7) {
                                if (i15 > 127 && i15 < 160) {
                                    z7 = false;
                                } else if (i15 > 159 && (i15 < 192 || i15 == 215 || i15 == 247)) {
                                    i12++;
                                }
                            }
                            if (z5) {
                                if (i8 > 0) {
                                    if (i15 >= 64 && i15 != 127 && i15 <= 252) {
                                        i8--;
                                    }
                                    z5 = false;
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
                                    z5 = false;
                                }
                            }
                            i6++;
                            charset = charset2;
                            z2 = z7;
                        }
                        z6 = false;
                        if (z7) {
                        }
                        if (z5) {
                        }
                        i6++;
                        charset = charset2;
                        z2 = z7;
                    } else {
                        z = z6;
                    }
                    z6 = z;
                    if (z7) {
                    }
                    if (z5) {
                    }
                    i6++;
                    charset = charset2;
                    z2 = z7;
                }
                Charset charset3 = charset;
                boolean z8 = z2;
                boolean z9 = z6;
                boolean z10 = (!z9 || i7 <= 0) ? z9 : false;
                boolean z11 = (!z5 || i8 <= 0) ? z5 : false;
                if (!z10 || (!z4 && i9 + i10 + i11 <= 0)) {
                    if (!z11 || (!avb.d && i2 < 3 && i4 < 3)) {
                        if (z8) {
                            if (!z11) {
                                forName = StandardCharsets.ISO_8859_1;
                            } else if ((i2 != 2 || i5 != 2) && i12 * 10 < i) {
                                forName = StandardCharsets.ISO_8859_1;
                            }
                        } else if (!z11) {
                            forName = z10 ? StandardCharsets.UTF_8 : avb.a;
                        }
                    }
                    forName = charset3;
                } else {
                    forName = StandardCharsets.UTF_8;
                }
            } else {
                forName = StandardCharsets.UTF_16;
            }
        } else {
            forName = Charset.forName(rm1Var.name());
        }
        sb.append(new String(bArr, forName));
        arrayList.add(bArr);
    }

    public static void c(nl0 nl0Var, StringBuilder sb, int i) {
        if (avb.c == null) {
            throw fw4.a();
        }
        if (i * 13 > nl0Var.a()) {
            throw fw4.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int d = nl0Var.d(13);
            int i3 = ((d / 96) << 8) | (d % 96);
            int i4 = i3 + (i3 < 2560 ? 41377 : 42657);
            bArr[i2] = (byte) ((i4 >> 8) & v18.d4);
            bArr[i2 + 1] = (byte) (i4 & v18.d4);
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, avb.c));
    }

    public static void d(nl0 nl0Var, StringBuilder sb, int i) {
        if (avb.b == null) {
            throw fw4.a();
        }
        if (i * 13 > nl0Var.a()) {
            throw fw4.a();
        }
        byte[] bArr = new byte[i << 1];
        int i2 = 0;
        while (i > 0) {
            int d = nl0Var.d(13);
            int i3 = ((d / v18.V2) << 8) | (d % v18.V2);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            bArr[i2] = (byte) (i4 >> 8);
            bArr[i2 + 1] = (byte) i4;
            i2 += 2;
            i--;
        }
        sb.append(new String(bArr, avb.b));
    }

    public static void e(nl0 nl0Var, StringBuilder sb, int i) {
        while (i >= 3) {
            if (nl0Var.a() < 10) {
                throw fw4.a();
            }
            int d = nl0Var.d(10);
            if (d >= 1000) {
                throw fw4.a();
            }
            sb.append(g(d / 100));
            sb.append(g((d / 10) % 10));
            sb.append(g(d % 10));
            i -= 3;
        }
        if (i == 2) {
            if (nl0Var.a() < 7) {
                throw fw4.a();
            }
            int d2 = nl0Var.d(7);
            if (d2 >= 100) {
                throw fw4.a();
            }
            sb.append(g(d2 / 10));
            sb.append(g(d2 % 10));
            return;
        }
        if (i == 1) {
            if (nl0Var.a() < 4) {
                throw fw4.a();
            }
            int d3 = nl0Var.d(4);
            if (d3 >= 10) {
                throw fw4.a();
            }
            sb.append(g(d3));
        }
    }

    public static synchronized int f(Context context) {
        synchronized (jx6.class) {
            mif.i(context, "Context is null");
            Log.d("jx6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                jje a2 = rrf.a(context);
                try {
                    n1e Z = a2.Z();
                    mif.h(Z);
                    xge.a = Z;
                    q7f b0 = a2.b0();
                    if (zee.a == null) {
                        mif.i(b0, "delegate must not be null");
                        zee.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        l58 l58Var = new l58(context);
                        Parcel R = a2.R();
                        u6e.c(R, l58Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("jx6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    Log.d("jx6", "loadedRenderer: ".concat(i != 1 ? i != 2 ? "null" : "LATEST" : "LEGACY"));
                    return 0;
                } catch (RemoteException e2) {
                    throw new pt2(e2);
                }
            } catch (nb5 e3) {
                return e3.a;
            }
        }
    }

    public static char g(int i) {
        if (i < 45) {
            return c[i];
        }
        throw fw4.a();
    }
}
