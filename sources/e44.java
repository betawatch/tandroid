// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class e44 implements c99, hhc, sk5, nga, t98, cz7, e1a, kj2, uic, sy2, ex8, i44, cg8, j43, ib8, z11, uub, o7, no5 {
    public final /* synthetic */ byte a;
    public Object b;

    public e44(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                break;
            case 16:
                this.b = new Bundle();
                break;
            default:
                this.b = new os4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    @Override // sy2
    public final void B(py2 py2Var) {
        cn7 cn7Var = (cn7) this.b;
        cn7Var.x1 = true;
        String str = py2Var.c;
        cn7Var.H1.setText(str);
        cn7Var.H0(str, py2Var);
        cn7Var.x1 = false;
        gl.e3(new vi7(this, (byte) 5), 300L);
        cn7Var.J1.requestFocus();
        bn7 bn7Var = cn7Var.J1;
        bn7Var.setSelection(bn7Var.length());
    }

    @Override // uub
    public final void B0(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null || (arrayList = rabVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((rab) ro8Var.d.T.get(i)).P = f;
    }

    @Override // uub
    public final void C(long j, boolean z) {
        ro8 ro8Var = (ro8) this.b;
        if (!z) {
            ro8Var.m(j);
            return;
        }
        bic bicVar = ro8Var.e;
        if (bicVar != null) {
            bicVar.p0(j, true);
            return;
        }
        if (ro8Var.i()) {
            ro8Var.F.m(j, true);
            return;
        }
        bic bicVar2 = ro8Var.E;
        if (bicVar2 != null) {
            bicVar2.p0(j, false);
        }
    }

    @Override // cg8
    public final TextureView D() {
        return null;
    }

    @Override // kj2
    public final void D1(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        mk6Var.m(false, false, f);
        mk6Var.invalidate();
    }

    @Override // nga
    public final boolean E() {
        if (!gl.D3()) {
            return true;
        }
        ((ha5) this.b).d1().k(0L, 33, null, null, null, null);
        return true;
    }

    @Override // uub
    public final void E1(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.E = f;
        rabVar.j = true;
        ro8Var.w(true);
    }

    @Override // ib8
    public final void F(String str) {
        ((rb8) this.b).k0(str);
    }

    @Override // j43
    public final void F0(boolean z) {
        ha8 ha8Var = ((ia8) this.b).a;
        if (ha8Var != null) {
            ((tc8) ha8Var).b(z);
        }
    }

    @Override // cz7
    public final void G(float f) {
        he8 he8Var = (he8) this.b;
        y88.e(he8Var.z1).k(String.valueOf(w01.a.indexOf(he8Var.G0.getCurrentBrush())), f);
        yib yibVar = he8Var.u1;
        yibVar.c = f;
        he8Var.u0(yibVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x026c, code lost:
    
        throw e08.a("EBML lacing sample size out of range.", null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, int i2, lb3 lb3Var) {
        int i3;
        byte b;
        int i4;
        int i5;
        byte b2;
        int i6;
        long j;
        int i7;
        int i8;
        int[] iArr;
        int i9;
        int i10;
        an6 an6Var = (an6) this.b;
        tfc tfcVar = an6Var.b;
        SparseArray sparseArray = an6Var.c;
        b08 b08Var = an6Var.m;
        b08 b08Var2 = an6Var.k;
        byte b3 = 2;
        int i11 = 0;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (an6Var.V == 2) {
                    zm6 zm6Var = (zm6) sparseArray.get(an6Var.b0);
                    int i12 = an6Var.e0;
                    b08 b08Var3 = an6Var.r;
                    if (i12 != 4 || !"V_VP9".equals(zm6Var.c)) {
                        lb3Var.m(i2, false);
                        return;
                    }
                    b08Var3.K(i2);
                    lb3Var.c(b08Var3.a, 0, i2, false);
                    if (an6Var.f) {
                        return;
                    }
                    byte[] bArr = b08Var3.a;
                    byte[] bArr2 = al2.d;
                    if (i2 >= bArr2.length) {
                        for (int i13 = 0; i13 < bArr2.length; i13++) {
                            if (bArr[i13] != bArr2[i13]) {
                                return;
                            }
                        }
                        b08Var3.K(0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16877) {
                an6Var.h(i);
                zm6 zm6Var2 = an6Var.B;
                int i14 = zm6Var2.i;
                if (i14 != 1685485123 && i14 != 1685480259) {
                    lb3Var.m(i2, false);
                    return;
                }
                byte[] bArr3 = new byte[i2];
                zm6Var2.P = bArr3;
                lb3Var.c(bArr3, 0, i2, false);
                return;
            }
            if (i == 16981) {
                an6Var.h(i);
                byte[] bArr4 = new byte[i2];
                an6Var.B.k = bArr4;
                lb3Var.c(bArr4, 0, i2, false);
                return;
            }
            if (i == 18402) {
                byte[] bArr5 = new byte[i2];
                lb3Var.c(bArr5, 0, i2, false);
                an6Var.h(i);
                an6Var.B.l = new n4c(1, 0, 0, bArr5);
                return;
            }
            if (i == 21419) {
                Arrays.fill(b08Var.a, (byte) 0);
                lb3Var.c(b08Var.a, 4 - i2, i2, false);
                b08Var.N(0);
                an6Var.D = (int) b08Var.C();
                return;
            }
            if (i == 25506) {
                an6Var.h(i);
                byte[] bArr6 = new byte[i2];
                an6Var.B.m = bArr6;
                lb3Var.c(bArr6, 0, i2, false);
                return;
            }
            if (i != 30322) {
                throw e08.a("Unexpected id: " + i, null);
            }
            an6Var.h(i);
            byte[] bArr7 = new byte[i2];
            an6Var.B.y = bArr7;
            lb3Var.c(bArr7, 0, i2, false);
            return;
        }
        int i15 = 8;
        if (an6Var.V == 0) {
            an6Var.b0 = (int) tfcVar.d(lb3Var, false, true, 8);
            an6Var.c0 = tfcVar.b;
            an6Var.X = -9223372036854775807L;
            an6Var.V = (byte) 1;
            b08Var2.K(0);
        }
        zm6 zm6Var3 = (zm6) sparseArray.get(an6Var.b0);
        if (zm6Var3 == null) {
            lb3Var.m(i2 - an6Var.c0, false);
            an6Var.V = (byte) 0;
            return;
        }
        zm6Var3.d0.getClass();
        if (an6Var.V == 1) {
            an6Var.n(lb3Var, 3);
            int i16 = (b08Var2.a[2] & 6) >> 1;
            if (i16 == 0) {
                an6Var.Z = 1;
                int[] iArr2 = an6Var.a0;
                if (iArr2 == null) {
                    iArr2 = new int[1];
                } else if (iArr2.length < 1) {
                    iArr2 = new int[Math.max(iArr2.length << 1, 1)];
                }
                an6Var.a0 = iArr2;
                iArr2[0] = (i2 - an6Var.c0) - 3;
            } else {
                an6Var.n(lb3Var, 4);
                int i17 = (b08Var2.a[3] & ep7.d4) + 1;
                an6Var.Z = i17;
                int[] iArr3 = an6Var.a0;
                if (iArr3 == null) {
                    iArr3 = new int[i17];
                    i3 = 4;
                } else {
                    i3 = 4;
                    if (iArr3.length < i17) {
                        iArr3 = new int[Math.max(iArr3.length << 1, i17)];
                    }
                }
                an6Var.a0 = iArr3;
                if (i16 == 2) {
                    int i18 = (i2 - an6Var.c0) - 4;
                    int i19 = an6Var.Z;
                    Arrays.fill(iArr3, 0, i19, i18 / i19);
                } else if (i16 == 1) {
                    int i20 = 0;
                    int i21 = 0;
                    int i22 = i3;
                    while (true) {
                        i8 = an6Var.Z - 1;
                        iArr = an6Var.a0;
                        if (i20 >= i8) {
                            break;
                        }
                        iArr[i20] = 0;
                        while (true) {
                            i9 = i22 + 1;
                            an6Var.n(lb3Var, i9);
                            int i23 = b08Var2.a[i22] & 255;
                            int[] iArr4 = an6Var.a0;
                            i10 = iArr4[i20] + i23;
                            iArr4[i20] = i10;
                            if (i23 != 255) {
                                break;
                            } else {
                                i22 = i9;
                            }
                        }
                        i21 += i10;
                        i20++;
                        i22 = i9;
                    }
                    iArr[i8] = me4.f(i2, an6Var.c0, i22, i21);
                } else {
                    if (i16 != 3) {
                        throw e08.a("Unexpected lacing value: " + i16, null);
                    }
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = i3;
                    while (true) {
                        int i27 = an6Var.Z - 1;
                        int[] iArr5 = an6Var.a0;
                        if (i24 >= i27) {
                            b = b3;
                            i4 = i11;
                            iArr5[i27] = me4.f(i2, an6Var.c0, i26, i25);
                            break;
                        }
                        iArr5[i24] = i11;
                        int i28 = i26 + 1;
                        an6Var.n(lb3Var, i28);
                        if (b08Var2.a[i26] == 0) {
                            throw e08.a("No valid varint length mask found", null);
                        }
                        int i29 = i11;
                        while (true) {
                            if (i29 >= i15) {
                                i5 = i15;
                                b2 = b3;
                                i6 = i11;
                                j = 0;
                                i7 = i28;
                                break;
                            }
                            i5 = i15;
                            int i30 = 1 << (7 - i29);
                            i6 = i11;
                            if ((b08Var2.a[i26] & i30) != 0) {
                                i7 = i28 + i29;
                                an6Var.n(lb3Var, i7);
                                b2 = b3;
                                j = b08Var2.a[i26] & 255 & (~i30);
                                while (i28 < i7) {
                                    j = (j << i5) | (b08Var2.a[i28] & 255);
                                    i28++;
                                }
                                if (i24 > 0) {
                                    j -= (1 << ((i29 * 7) + 6)) - 1;
                                }
                            } else {
                                i29++;
                                i11 = i6;
                                i15 = i5;
                            }
                        }
                        if (j < -2147483648L || j > 2147483647L) {
                            break;
                        }
                        int i31 = (int) j;
                        int[] iArr6 = an6Var.a0;
                        if (i24 != 0) {
                            i31 += iArr6[i24 - 1];
                        }
                        iArr6[i24] = i31;
                        i25 += i31;
                        i24++;
                        i26 = i7;
                        i11 = i6;
                        i15 = i5;
                        b3 = b2;
                    }
                }
            }
            b = 2;
            i4 = 0;
            byte[] bArr8 = b08Var2.a;
            an6Var.W = an6Var.p((bArr8[i4] << 8) | (bArr8[1] & 255)) + an6Var.T;
            an6Var.d0 = (zm6Var3.f == 1 || (i == 163 && (b08Var2.a[b] & 128) == 128)) ? 1 : i4;
            an6Var.V = b;
            an6Var.Y = i4;
        }
        if (i == 163) {
            while (true) {
                int i32 = an6Var.Y;
                if (i32 >= an6Var.Z) {
                    an6Var.V = (byte) 0;
                    return;
                } else {
                    an6Var.i(zm6Var3, ((an6Var.Y * zm6Var3.g) / 1000) + an6Var.W, an6Var.d0, an6Var.r(lb3Var, zm6Var3, an6Var.a0[i32], false), 0);
                    an6Var.Y++;
                }
            }
        } else {
            while (true) {
                int i33 = an6Var.Y;
                if (i33 >= an6Var.Z) {
                    return;
                }
                int[] iArr7 = an6Var.a0;
                iArr7[i33] = an6Var.r(lb3Var, zm6Var3, iArr7[i33], true);
                an6Var.Y++;
            }
        }
    }

    @Override // uub
    public final void H0(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.P = f;
        ro8Var.b();
    }

    @Override // cg8
    public final void J(y57 y57Var) {
        ((teb) ((m88) this.b).A1).f(false);
    }

    public final void K(int i, long j) {
        an6 an6Var = (an6) this.b;
        if (i == 136) {
            an6Var.h(i);
            an6Var.B.b0 = j == 1;
            return;
        }
        if (i == 137) {
            an6Var.k(i).e = j;
            return;
        }
        if (i == 145) {
            an6Var.k(i).b = j;
            return;
        }
        if (i == 146) {
            an6Var.k(i).c = j;
            return;
        }
        if (i == 240) {
            if (an6Var.C) {
                return;
            }
            an6Var.g(i);
            if (an6Var.K == -1) {
                an6Var.K = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (an6Var.C) {
                return;
            }
            an6Var.g(i);
            if (an6Var.J == -1) {
                an6Var.J = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j != 0) {
                throw e08.a("ContentEncodingOrder " + j + " not supported", null);
            }
            return;
        }
        if (i == 20530) {
            if (j != 1) {
                throw e08.a("ContentEncodingScope " + j + " not supported", null);
            }
            return;
        }
        if (i == 29636) {
            an6Var.k(i).a = j;
            return;
        }
        if (i == 29637) {
            an6Var.h(i);
            an6Var.B.e = j;
            return;
        }
        switch (i) {
            case ep7.O1 /* 131 */:
                int i2 = (int) j;
                if (i2 == 1) {
                    an6Var.h(i);
                    an6Var.B.f = 2;
                    return;
                }
                if (i2 == 2) {
                    an6Var.h(i);
                    an6Var.B.f = 1;
                    return;
                } else if (i2 == 17) {
                    an6Var.h(i);
                    an6Var.B.f = 3;
                    return;
                } else if (i2 != 33) {
                    an6Var.h(i);
                    an6Var.B.f = -1;
                    return;
                } else {
                    an6Var.h(i);
                    an6Var.B.f = 5;
                    return;
                }
            case ep7.h2 /* 152 */:
                an6Var.k(i).d = j == 1;
                return;
            case ep7.k2 /* 155 */:
                an6Var.X = an6Var.p(j);
                return;
            case ep7.o2 /* 159 */:
                an6Var.h(i);
                an6Var.B.Q = (int) j;
                return;
            case ep7.F2 /* 176 */:
                an6Var.h(i);
                an6Var.B.o = (int) j;
                return;
            case ep7.I2 /* 179 */:
                if (an6Var.C) {
                    return;
                }
                an6Var.g(i);
                an6Var.H = an6Var.p(j);
                return;
            case ep7.P2 /* 186 */:
                an6Var.h(i);
                an6Var.B.p = (int) j;
                return;
            case ep7.r3 /* 215 */:
                an6Var.h(i);
                an6Var.B.d = (int) j;
                return;
            case ep7.G3 /* 231 */:
                an6Var.T = an6Var.p(j);
                return;
            case ep7.M3 /* 238 */:
                an6Var.e0 = (int) j;
                return;
            case ep7.V3 /* 247 */:
                if (an6Var.C) {
                    return;
                }
                an6Var.g(i);
                an6Var.I = (int) j;
                return;
            case ep7.Z3 /* 251 */:
                an6Var.f0 = true;
                return;
            case 16871:
                an6Var.h(i);
                an6Var.B.i = (int) j;
                return;
            case 16980:
                if (j != 3) {
                    throw e08.a("ContentCompAlgo " + j + " not supported", null);
                }
                return;
            case 17029:
                if (j < 1 || j > 2) {
                    throw e08.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j != 1) {
                    throw e08.a("EBMLReadVersion " + j + " not supported", null);
                }
                return;
            case 18401:
                if (j != 5) {
                    throw e08.a("ContentEncAlgo " + j + " not supported", null);
                }
                return;
            case 18408:
                if (j != 1) {
                    throw e08.a("AESSettingsCipherMode " + j + " not supported", null);
                }
                return;
            case 21420:
                an6Var.E = j + an6Var.u;
                return;
            case 21432:
                int i3 = (int) j;
                an6Var.h(i);
                if (i3 == 0) {
                    an6Var.B.z = 0;
                    return;
                }
                if (i3 == 1) {
                    an6Var.B.z = 2;
                    return;
                } else if (i3 == 3) {
                    an6Var.B.z = 1;
                    return;
                } else {
                    if (i3 == 15) {
                        an6Var.B.z = 3;
                        return;
                    }
                    return;
                }
            case 21680:
                an6Var.h(i);
                an6Var.B.r = (int) j;
                return;
            case 21682:
                an6Var.h(i);
                an6Var.B.t = (int) j;
                return;
            case 21690:
                an6Var.h(i);
                an6Var.B.s = (int) j;
                return;
            case 21930:
                an6Var.h(i);
                an6Var.B.a0 = j == 1;
                return;
            case 21938:
                an6Var.h(i);
                an6Var.B.q = (int) j;
                return;
            case 21998:
                an6Var.h(i);
                an6Var.B.h = (int) j;
                return;
            case 22186:
                an6Var.h(i);
                an6Var.B.U = j;
                return;
            case 22203:
                an6Var.h(i);
                an6Var.B.V = j;
                return;
            case 25188:
                an6Var.h(i);
                an6Var.B.R = (int) j;
                return;
            case 30114:
                an6Var.g0 = j;
                return;
            case 30321:
                an6Var.h(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    an6Var.B.u = 0;
                    return;
                }
                if (i4 == 1) {
                    an6Var.B.u = 1;
                    return;
                } else if (i4 == 2) {
                    an6Var.B.u = 2;
                    return;
                } else {
                    if (i4 == 3) {
                        an6Var.B.u = 3;
                        return;
                    }
                    return;
                }
            case 2352003:
                an6Var.h(i);
                an6Var.B.g = (int) j;
                return;
            case 2807729:
                an6Var.v = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        an6Var.h(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            an6Var.B.C = 2;
                            return;
                        } else {
                            if (i5 == 2) {
                                an6Var.B.C = 1;
                                return;
                            }
                            return;
                        }
                    case 21946:
                        an6Var.h(i);
                        int g = km2.g((int) j);
                        if (g != -1) {
                            an6Var.B.B = g;
                            return;
                        }
                        return;
                    case 21947:
                        an6Var.h(i);
                        int f = km2.f((int) j);
                        if (f != -1) {
                            an6Var.B.A = f;
                            return;
                        }
                        return;
                    case 21948:
                        an6Var.h(i);
                        an6Var.B.D = (int) j;
                        return;
                    case 21949:
                        an6Var.h(i);
                        an6Var.B.E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // i44
    public final q44 L() {
        return ((ndb) this.b).t0;
    }

    @Override // j43
    public final void L0() {
        ha8 ha8Var = ((ia8) this.b).a;
        if (ha8Var != null) {
            PhotoViewer photoViewer = ((tc8) ha8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    public final void M() {
        ((gq4) this.b).d.R();
    }

    public final void N(ji6 ji6Var) {
        ui6 ui6Var = (ui6) this.b;
        boolean z = true;
        ui6Var.O = true;
        vi6 vi6Var = ui6Var.h0;
        vi6Var.K = false;
        vi6Var.A1(0, false);
        if (gl.M1()) {
            boolean z2 = vi6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            boolean z3 = vi6Var.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i = Build.VERSION.SDK_INT;
            boolean z4 = i < 28 || vi6Var.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z5 = i < 26 || vi6Var.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            ri6 ri6Var = ui6Var.a;
            if (ri6Var != null && "888".equals(ri6Var.getText())) {
                z2 = true;
                z3 = true;
                z4 = true;
                z5 = true;
            }
            if (vi6Var.w) {
                vi6Var.r.clear();
                if (!z2) {
                    vi6Var.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z3) {
                    vi6Var.r.add("android.permission.CALL_PHONE");
                }
                if (!z4) {
                    vi6Var.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z5 && i >= 26) {
                    vi6Var.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!vi6Var.r.isEmpty()) {
                    SharedPreferences e1 = ce7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !vi6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !vi6Var.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            vi6Var.getParentActivity().requestPermissions((String[]) vi6Var.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                    alertDialog$Builder.j(sc6.M0(2131751728, "Continue"), null);
                    int i2 = R.raw.calls_log;
                    hd hdVar = alertDialog$Builder.a;
                    if (!z2 && (!z3 || !z4)) {
                        hdVar.U = sc6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z3 && z4) {
                        hdVar.U = sc6.M0(2131754260, "AllowReadCall");
                        i2 = R.raw.incoming_calls;
                    } else {
                        hdVar.U = sc6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i3 = pqb.L5;
                    alertDialog$Builder.l(i2, 46, pqb.w0(null, i3, false), null);
                    alertDialog$Builder.m(i3, null);
                    vi6Var.h = vi6Var.showDialog(hdVar);
                    ui6Var.O = true;
                    return;
                }
            }
            z = true;
        }
        ti6 ti6Var = new ti6((byte) 0, this, ji6Var);
        int i4 = ji6.G;
        ji6Var.h.f(z, z);
        gl.e3(ti6Var, 400L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O(int i) {
        TLRPC.TL_exportedNoPaidMessagesToken c;
        d29 d29Var = ((z19) this.b).e;
        if (d29Var == null || d29Var.d == i) {
            return;
        }
        byte b = i;
        b = i;
        if (d29Var.c.d && i == 2) {
            b = 1;
        }
        d29Var.d = b;
        d29Var.f().edit().putBoolean("qrNoPaidPermanent", d29Var.d == 2).apply();
        byte b2 = d29Var.d;
        if (b2 == 0) {
            if (d29Var.n != 0) {
                ConnectionsManager.getInstance(d29Var.a).cancelRequest(d29Var.n, true);
                d29Var.n = 0;
                return;
            }
            return;
        }
        if (b2 == 2 && (c = d29Var.c()) != null) {
            d29Var.f = c;
            d29Var.b.setFreeLink(d29Var.d(c));
        }
        d29Var.n(false, d29Var.d == 1);
    }

    @Override // uub
    public final void O1(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null || (arrayList = rabVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((rab) ro8Var.d.T.get(i)).W = f;
    }

    public final void P(dx6 dx6Var, iw6 iw6Var, ArrayList arrayList) {
        x05 x05Var = (x05) this.b;
        if (dx6Var != x05Var.y || iw6Var == null) {
            if (dx6Var == x05Var.e) {
                if (iw6Var != null) {
                    x05Var.n(x05Var.d, iw6Var);
                }
                x05Var.d.n(arrayList);
                return;
            }
            return;
        }
        mx6 mx6Var = x05Var.x.a;
        String d = iw6Var.d();
        nx6 nx6Var = new nx6(mx6Var, d, x05Var.b(mx6Var, d), false);
        nx6Var.i(iw6Var);
        if (x05Var.d != nx6Var) {
            x05Var.h(x05Var, nx6Var, x05Var.y, 3, x05Var.x, arrayList);
            x05Var.x = null;
            x05Var.y = null;
        }
    }

    @Override // uub
    public final void P1(float f) {
        rab rabVar = ((ro8) this.b).d;
        if (rabVar == null) {
            return;
        }
        rabVar.a0 = f;
        rabVar.j = true;
    }

    public final void Q(String str, Bitmap bitmap) {
        ps psVar = MediaMetadataCompat.d;
        if (!psVar.containsKey(str) || ((Integer) psVar.get(str)).intValue() == 2) {
            ((Bundle) this.b).putParcelable(str, bitmap);
        } else {
            kr5.i(me4.y("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    public final void R(long j) {
        ps psVar = MediaMetadataCompat.d;
        if (!psVar.containsKey("android.media.metadata.DURATION") || ((Integer) psVar.get("android.media.metadata.DURATION")).intValue() == 0) {
            ((Bundle) this.b).putLong("android.media.metadata.DURATION", j);
        } else {
            kr5.i("The android.media.metadata.DURATION key cannot be used to put a long");
        }
    }

    public final void S(String str, String str2) {
        ps psVar = MediaMetadataCompat.d;
        if (!psVar.containsKey(str) || ((Integer) psVar.get(str)).intValue() == 1) {
            ((Bundle) this.b).putCharSequence(str, str2);
        } else {
            kr5.i(me4.y("The ", str, " key cannot be used to put a String"));
        }
    }

    @Override // uub
    public final void S1() {
        ((ro8) this.b).p(null);
    }

    public final void T(long j, int i, long j2) {
        an6 an6Var = (an6) this.b;
        an6Var.q0.getClass();
        if (i == 128) {
            an6Var.k(i).h = null;
            an6Var.k(i).i = null;
            return;
        }
        if (i == 160) {
            an6Var.f0 = false;
            an6Var.g0 = 0L;
            return;
        }
        if (i == 174) {
            zm6 zm6Var = new zm6();
            zm6Var.o = -1;
            zm6Var.p = -1;
            zm6Var.q = -1;
            zm6Var.r = -1;
            zm6Var.s = -1;
            zm6Var.t = 0;
            zm6Var.u = -1;
            zm6Var.v = 0.0f;
            zm6Var.w = 0.0f;
            zm6Var.x = 0.0f;
            zm6Var.y = null;
            zm6Var.z = -1;
            zm6Var.A = -1;
            zm6Var.B = -1;
            zm6Var.C = -1;
            zm6Var.D = 1000;
            zm6Var.E = ep7.d3;
            zm6Var.F = -1.0f;
            zm6Var.G = -1.0f;
            zm6Var.H = -1.0f;
            zm6Var.I = -1.0f;
            zm6Var.J = -1.0f;
            zm6Var.K = -1.0f;
            zm6Var.L = -1.0f;
            zm6Var.M = -1.0f;
            zm6Var.N = -1.0f;
            zm6Var.O = -1.0f;
            zm6Var.Q = 1;
            zm6Var.R = -1;
            zm6Var.S = -1;
            zm6Var.T = 8000;
            zm6Var.U = 0L;
            zm6Var.V = 0L;
            zm6Var.X = false;
            zm6Var.b0 = true;
            zm6Var.c0 = "eng";
            an6Var.B = zm6Var;
            zm6Var.a = an6Var.y;
            return;
        }
        if (i == 187) {
            if (an6Var.C) {
                return;
            }
            an6Var.g(i);
            an6Var.H = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            an6Var.D = -1;
            an6Var.E = -1L;
            return;
        }
        if (i == 20533) {
            an6Var.h(i);
            an6Var.B.j = true;
            return;
        }
        if (i == 408125543) {
            long j3 = an6Var.u;
            if (j3 != -1 && j3 != j) {
                throw e08.a("Multiple Segment elements not supported", null);
            }
            an6Var.u = j;
            an6Var.t = j2;
            return;
        }
        if (i == 475249515) {
            if (an6Var.C) {
                return;
            }
            an6Var.G = true;
            return;
        }
        if (i == 524531317) {
            if (an6Var.P == -1 || an6Var.S) {
                an6Var.m();
                return;
            } else {
                an6Var.Q = true;
                return;
            }
        }
        if (i == 182) {
            wm6 wm6Var = new wm6();
            wm6Var.b = -9223372036854775807L;
            wm6Var.c = -9223372036854775807L;
            an6Var.A = wm6Var;
            return;
        }
        if (i != 183 || an6Var.C) {
            return;
        }
        an6Var.g(i);
        an6Var.I = -1;
        an6Var.J = -1L;
        an6Var.K = -1L;
    }

    @Override // kj2
    public final boolean T0(float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        View view = null;
        mk6Var.P = null;
        int childCount = mk6Var.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                break;
            }
            View childAt = mk6Var.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && f >= childAt.getLeft() && f <= childAt.getRight() && f2 >= childAt.getTop() && f2 <= childAt.getBottom()) {
                view = childAt;
                break;
            }
            childCount--;
        }
        return (view == null || mk6Var.Q.contains(view)) ? false : true;
    }

    public final void U(int i, String str) {
        an6 an6Var = (an6) this.b;
        if (i == 133) {
            an6Var.k(i).h = str;
            return;
        }
        if (i == 134) {
            an6Var.h(i);
            an6Var.B.c = str;
            return;
        }
        if (i == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                an6Var.y = str.equals("webm");
                return;
            }
            throw e08.a("DocType " + str + " not supported", null);
        }
        if (i == 17276) {
            an6Var.k(i).i = str;
            return;
        }
        if (i == 21358) {
            an6Var.h(i);
            an6Var.B.b = str;
        } else {
            if (i != 2274716) {
                return;
            }
            an6Var.h(i);
            an6Var.B.c0 = str;
        }
    }

    @Override // uub
    public final void V() {
        ro8 ro8Var = (ro8) this.b;
        ro8Var.s(null, null, true);
        jeb jebVar = ((ydb) ro8Var).D0;
        ydb ydbVar = jebVar.Y0;
        if (ydbVar != null) {
            ydbVar.s(null, null, true);
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            ndbVar.n0();
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null) {
            zdbVar.setHasRoundVideo(false);
        }
        rab rabVar = jebVar.L1;
        if (rabVar != null) {
            File file = rabVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                rabVar = jebVar.L1;
                rabVar.o0 = null;
            }
            if (rabVar.p0 != null) {
                try {
                    new File(jebVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                jebVar.L1.p0 = null;
            }
        }
    }

    @Override // o7
    public final void W() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        ww9.d(new jl8(profileActivity, (byte) 3));
    }

    @Override // kj2
    public final boolean W0(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        gl.r(mk6Var.I);
        mk6Var.setSkipDrawSelector(true);
        mk6Var.m(true, false, f);
        mk6Var.invalidate();
        mk6Var.R.a(true, true);
        return true;
    }

    @Override // uub
    public final void X(boolean z, float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar != null) {
            rabVar.Z = f;
            rabVar.j = true;
            bic bicVar = ro8Var.e;
            if (bicVar == null || bicVar.U() == -9223372036854775807L) {
                return;
            }
            ro8Var.m((long) (f * ro8Var.e.U()));
        }
    }

    @Override // kj2
    public final boolean Y1() {
        return true;
    }

    @Override // uub
    public final void Z1(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.t0 = f;
        rabVar.j = true;
        ro8Var.y(true);
    }

    @Override // ib8
    public final void b() {
        rb8 rb8Var = (rb8) this.b;
        rb8Var.a.a0();
        rb8Var.b.a0();
    }

    @Override // j43
    public final void b0() {
        ha8 ha8Var = ((ia8) this.b).a;
        if (ha8Var != null) {
            ((tc8) ha8Var).a.f0.invalidate();
        }
    }

    @Override // uub
    public final void b1(long j) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.r0 = j;
        rabVar.j = true;
        ro8Var.y(true);
    }

    @Override // uub
    public final void b2(int i, long j) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null || (arrayList = rabVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((rab) ro8Var.d.T.get(i)).X = j;
    }

    @Override // z11
    public final void c(a21 a21Var, k11 k11Var, fv0 fv0Var, d52 d52Var) {
        ((yf8) this.b).g(true, k11Var, fv0Var, d52Var);
    }

    @Override // c99
    public final boolean d(float f, float f2, int i, View view) {
        vh4 vh4Var = (vh4) this.b;
        if (view instanceof mha) {
            vh4Var.f(((mha) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof pha) {
            vh4Var.f(((pha) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof iha) {
            vh4Var.f(((iha) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof ex2) {
            vh4Var.f(((ex2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof xf3) {
            if (!vh4Var.p0.u()) {
                xf3 xf3Var = (xf3) view;
                if (xf3Var.a0(f)) {
                    vh4Var.j0.B(xf3Var);
                    return true;
                }
            }
            vh4Var.f(((xf3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // i44
    public final void e() {
        ndb ndbVar = (ndb) this.b;
        ndbVar.C0(null, true);
        if (ndbVar.w0) {
            jeb jebVar = ndbVar.o2;
            jebVar.d1.f.d();
            jebVar.l0(-1, false, true);
            ndbVar.w0 = false;
        }
        ndbVar.N0(false);
    }

    @Override // kj2
    public final boolean e0() {
        return false;
    }

    @Override // uub
    public final void e1(boolean z) {
        zr9 zr9Var;
        jeb jebVar = ((ydb) ((ro8) this.b)).D0;
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            zr9 zr9Var2 = null;
            if (!z) {
                if (ndbVar.getSelectedEntity() instanceof zr9) {
                    jebVar.w1.C0(null, true);
                    return;
                }
                return;
            }
            if (ndbVar.getSelectedEntity() instanceof zr9) {
                return;
            }
            vy7 vy7Var = jebVar.w1.B0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= vy7Var.getChildCount()) {
                    zr9Var = null;
                    break;
                }
                View childAt = vy7Var.getChildAt(i2);
                if (childAt instanceof zr9) {
                    zr9Var = (zr9) childAt;
                    break;
                }
                i2++;
            }
            if (zr9Var != null) {
                ndb ndbVar2 = jebVar.w1;
                vy7 vy7Var2 = ndbVar2.B0;
                while (true) {
                    if (i >= vy7Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = vy7Var2.getChildAt(i);
                    if (childAt2 instanceof zr9) {
                        zr9Var2 = (zr9) childAt2;
                        break;
                    }
                    i++;
                }
                ndbVar2.C0(zr9Var2, true);
            }
        }
    }

    @Override // c99
    public final void f() {
        ((vh4) this.b).j0.finish();
    }

    @Override // uub
    public final void g(int i) {
        tl2 tl2Var = ((ro8) this.b).F;
        if (tl2Var != null) {
            ArrayList arrayList = tl2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sl2 sl2Var = (sl2) obj;
                if (sl2Var.a == i) {
                    sl2Var.b.e(true, 1.0f);
                    tl2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // uub
    public final void g2(long j) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.D = j;
        rabVar.j = true;
        ro8Var.w(true);
    }

    @Override // cz7
    public final float get() {
        he8 he8Var = (he8) this.b;
        w01 currentBrush = he8Var.G0.getCurrentBrush();
        int i = he8Var.z1;
        return currentBrush == null ? y88.e(i).i : y88.e(i).f(String.valueOf(w01.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // e1a
    public final CharSequence getContentDescription() {
        return " ";
    }

    @Override // kj2
    public final long getLongPressDuration() {
        return (ViewConfiguration.getLongPressTimeout() * 750) / 1000;
    }

    @Override // c99
    public final void h(float f) {
        ((vh4) this.b).j0.p(f);
    }

    @Override // e1a
    public final int i0() {
        return 0;
    }

    @Override // hhc
    public final void invalidate() {
        switch (this.a) {
            case 2:
                ((um4) this.b).o.invalidate();
                break;
            default:
                ((PhotoViewer) this.b).f0.invalidate();
                break;
        }
    }

    @Override // kj2
    public final void j(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        mk6Var.m(false, true, f);
        gl.e3(mk6Var.I, 450L);
        View view2 = mk6Var.P;
        if (view2 != null) {
            view2.performClick();
        }
        mk6Var.P = null;
        mk6Var.invalidate();
        mk6Var.R.a(false, true);
    }

    @Override // cg8
    public final void k(y57 y57Var) {
        ((teb) ((m88) this.b).A1).f(true);
    }

    @Override // ex8
    public final void l() {
        ((ir7) this.b).a();
    }

    @Override // t98
    public final void m(ArrayList arrayList) {
        ((yo5) this.b).e(arrayList, false);
    }

    @Override // uub
    public final void m0(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.s0 = f;
        rabVar.j = true;
        ro8Var.y(true);
    }

    @Override // e1a
    public final void o(boolean z, float f) {
        r96 r96Var = (r96) this.b;
        t96 t96Var = r96Var.E;
        int round = Math.round(f * 100.0f);
        if (round != l96.c()) {
            l96.g = bwe.b(round, 0, 100);
            l96.k();
            l96.d(false);
            t96Var.b0();
            ArrayList arrayList = t96Var.s;
            if (arrayList.isEmpty()) {
                t96Var.a0();
            } else if (arrayList.size() >= 2) {
                arrayList.set(1, new n96(2, 0, 0, 0, l96.c() <= 0 ? sc6.M0(2131748617, null) : l96.c() >= 100 ? sc6.M0(2131748616, null) : sc6.a0(null, null, 2131748618, String.format("%d%%", Integer.valueOf(l96.c())))));
                t96Var.d.g(1);
            }
            if (round <= 0 || round >= 100) {
                try {
                    r96Var.performHapticFeedback(3, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // uic
    public final void onFirstFrameRendered() {
        go6 go6Var = (go6) this.b;
        Surface surface = go6Var.v1;
        if (surface != null) {
            go6Var.c1.s(surface);
            go6Var.y1 = true;
        }
    }

    @Override // uic
    public final void p() {
        go6 go6Var = (go6) this.b;
        if (go6Var.v1 != null) {
            go6Var.Y0(0, 1);
        }
    }

    @Override // uub
    public final void p1(float f, int i) {
        ArrayList arrayList;
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null || (arrayList = rabVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((rab) ro8Var.d.T.get(i)).V = f;
    }

    @Override // z11
    public final void q(a21 a21Var, k11 k11Var, l11 l11Var, gw gwVar) {
        ((yf8) this.b).g(false, k11Var, l11Var, gwVar);
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
        gv8 gv8Var = ((jv8) this.b).h.H0;
        if (gv8Var != null) {
            gv8Var.d();
        }
    }

    @Override // kj2
    public final void s(View view, float f, float f2) {
        mk6 mk6Var = (mk6) this.b;
        mk6.n(view, f, f2);
        mk6Var.m(false, true, f);
        gl.e3(mk6Var.I, 450L);
        mk6Var.P = null;
        mk6Var.invalidate();
        mk6Var.R.a(false, true);
    }

    @Override // uub
    public final void s1(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.F = f;
        rabVar.j = true;
        ro8Var.w(true);
    }

    @Override // uub
    public final void t(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.u0 = f;
        rabVar.j = true;
        ro8Var.b();
    }

    @Override // j43
    public final void t0(boolean z) {
        ((ia8) this.b).c.setAspectLock(z);
    }

    @Override // uub
    public final void v0(boolean z) {
        ro8 ro8Var = (ro8) this.b;
        if (ro8Var.i()) {
            ro8Var.F.getClass();
        }
        ro8Var.x(-4, z);
    }

    @Override // uic
    public final void w() {
        f74 f74Var = ((go6) this.b).Y;
        if (f74Var != null) {
            f74Var.a();
        }
    }

    @Override // uub
    public final void y(float f) {
        ro8 ro8Var = (ro8) this.b;
        rab rabVar = ro8Var.d;
        if (rabVar == null) {
            return;
        }
        rabVar.G = f;
        rabVar.j = true;
        ro8Var.b();
    }

    @Override // t98
    public final void y0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((yo5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // o7
    public final void A() {
    }

    @Override // kj2
    public final void p0() {
    }

    @Override // nga
    public final void u() {
    }

    @Override // e1a
    public final void x() {
    }

    @Override // kj2
    public final void x0() {
    }

    @Override // uic
    public final void a(xic xicVar) {
    }

    @Override // ex8
    public final void i(qr7 qr7Var) {
    }

    public /* synthetic */ e44(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public e44(MediaMetadataCompat mediaMetadataCompat) {
        this.a = (byte) 16;
        Bundle bundle = new Bundle(mediaMetadataCompat.a);
        this.b = bundle;
        vy6.D(bundle);
    }

    @Override // kj2
    public final void I(float f, float f2) {
    }

    @Override // kj2
    public final void n(float f, float f2) {
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
