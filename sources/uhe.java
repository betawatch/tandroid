// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class uhe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ uhe(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        boolean z2 = false;
        int i13 = 0;
        int i14 = 0;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        byte[] bArr = null;
        String str3 = null;
        String str4 = null;
        Status status = null;
        ibf[] ibfVarArr = null;
        n8e n8eVar = null;
        String str5 = null;
        String str6 = null;
        txd txdVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = ucf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z3);
                return new lw5();
            case 1:
                int z4 = ucf.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                xf0 xf0Var = null;
                xf0 xf0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = ucf.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = ucf.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = ucf.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = ucf.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = ucf.h(parcel, readInt);
                            break;
                        case 7:
                            xf0Var = (xf0) ucf.g(parcel, readInt, xf0.CREATOR);
                            break;
                        case '\b':
                            xf0Var2 = (xf0) ucf.g(parcel, readInt, xf0.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt);
                            break;
                    }
                }
                ucf.m(parcel, z4);
                yf0 yf0Var = new yf0();
                yf0Var.a = str;
                yf0Var.b = str13;
                yf0Var.c = str14;
                yf0Var.d = str15;
                yf0Var.e = str16;
                yf0Var.f = xf0Var;
                yf0Var.h = xf0Var2;
                return yf0Var;
            case 2:
                int z5 = ucf.z(parcel);
                boolean z6 = true;
                huf hufVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                ca4[] ca4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            hufVar = (huf) ucf.g(parcel, readInt2, huf.CREATOR);
                            break;
                        case 3:
                            bArr2 = ucf.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = ucf.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = ucf.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = ucf.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = ucf.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = ucf.n(parcel, readInt2);
                            break;
                        case '\t':
                            ca4VarArr = (ca4[]) ucf.k(parcel, readInt2, ca4.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt2);
                            break;
                    }
                }
                ucf.m(parcel, z5);
                return new pce(hufVar, bArr2, iArr, strArr, iArr2, bArr3, z6, ca4VarArr);
            case 3:
                int z7 = ucf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = ucf.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = ucf.h(parcel, readInt3);
                    } else if (c != 4) {
                        ucf.y(parcel, readInt3);
                    } else {
                        arrayList3 = ucf.l(parcel, readInt3, a66.CREATOR);
                    }
                }
                ucf.m(parcel, z7);
                b66 b66Var = new b66();
                b66Var.a = str12;
                b66Var.b = str17;
                b66Var.c = arrayList3;
                return b66Var;
            case 4:
                int z8 = ucf.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = ucf.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = ucf.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        ucf.y(parcel, readInt4);
                    } else {
                        i15 = ucf.u(parcel, readInt4);
                    }
                }
                ucf.m(parcel, z8);
                return new c5f(str11, i, i15);
            case 5:
                int z9 = ucf.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = ucf.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = ucf.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = ucf.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        ucf.y(parcel, readInt5);
                    } else {
                        str18 = ucf.h(parcel, readInt5);
                    }
                }
                ucf.m(parcel, z9);
                return new loe(i14, str10, str18, bArr4);
            case 6:
                int z10 = ucf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = ucf.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        ucf.y(parcel, readInt6);
                    } else {
                        d2 = ucf.q(parcel, readInt6);
                    }
                }
                ucf.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = ucf.z(parcel);
                while (parcel.dataPosition() < z11) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z11);
                return new mw5();
            case 8:
                int z12 = ucf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        ucf.y(parcel, readInt7);
                    } else {
                        str9 = ucf.h(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z12);
                return new vhe(str9);
            case 9:
                int z13 = ucf.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = ucf.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = ucf.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = ucf.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        ucf.y(parcel, readInt8);
                    } else {
                        str20 = ucf.h(parcel, readInt8);
                    }
                }
                ucf.m(parcel, z13);
                bg0 bg0Var = new bg0();
                bg0Var.a = i13;
                bg0Var.b = str8;
                bg0Var.c = str19;
                bg0Var.d = str20;
                return bg0Var;
            case 10:
                int z14 = ucf.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = ucf.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = ucf.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = ucf.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        ucf.y(parcel, readInt9);
                    } else {
                        i16 = ucf.u(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z14);
                me1 me1Var = new me1();
                me1Var.a = arrayList2;
                me1Var.b = z15;
                me1Var.c = z2;
                me1Var.d = i16;
                return me1Var;
            case 11:
                int z16 = ucf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        ucf.y(parcel, readInt10);
                    } else {
                        i12 = ucf.u(parcel, readInt10);
                    }
                }
                ucf.m(parcel, z16);
                return new xhe(i12);
            case 12:
                int z17 = ucf.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = ucf.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        ucf.y(parcel, readInt11);
                    } else {
                        bArr6 = ucf.b(parcel, readInt11);
                    }
                }
                ucf.m(parcel, z17);
                return new aie(bArr5 == null ? null : ste.o(bArr5.length, bArr5), bArr6 != null ? ste.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = ucf.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = ucf.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = ucf.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = ucf.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        ucf.y(parcel, readInt12);
                    } else {
                        z19 = ucf.n(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z18);
                return new cse(i11, str7, str21, z19);
            case 14:
                int z20 = ucf.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = ucf.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        ucf.y(parcel, readInt13);
                    } else {
                        txdVar = (txd) ucf.g(parcel, readInt13, txd.CREATOR);
                    }
                }
                ucf.m(parcel, z20);
                return new ose(i10, txdVar);
            case 15:
                int z21 = ucf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = ucf.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = ucf.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        ucf.y(parcel, readInt14);
                    } else {
                        j = ucf.w(parcel, readInt14);
                    }
                }
                ucf.m(parcel, z21);
                return new yse(j, str6, str22);
            case 16:
                int z22 = ucf.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = ucf.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        ucf.y(parcel, readInt15);
                    } else {
                        str5 = ucf.h(parcel, readInt15);
                    }
                }
                ucf.m(parcel, z22);
                return new mte(i9, str5);
            case 17:
                int z23 = ucf.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = ucf.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        ucf.y(parcel, readInt16);
                    } else {
                        n8eVar = (n8e) ucf.g(parcel, readInt16, n8e.CREATOR);
                    }
                }
                ucf.m(parcel, z23);
                return new yte(i8, n8eVar);
            case 18:
                int z24 = ucf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        ucf.y(parcel, readInt17);
                    } else {
                        i7 = ucf.u(parcel, readInt17);
                    }
                }
                ucf.m(parcel, z24);
                return new wue(i7);
            case 19:
                int z25 = ucf.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        ibfVarArr = (ibf[]) ucf.k(parcel, readInt18, ibf.CREATOR);
                    } else if (c13 == 2) {
                        str23 = ucf.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = ucf.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        ucf.y(parcel, readInt18);
                    } else {
                        account = (Account) ucf.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                ucf.m(parcel, z25);
                return new zoe(ibfVarArr, str23, z, account);
            case 20:
                int z26 = ucf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        ucf.y(parcel, readInt19);
                    } else {
                        status = (Status) ucf.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                ucf.m(parcel, z26);
                return new ape(status);
            case 21:
                int z27 = ucf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = ucf.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = ucf.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        ucf.y(parcel, readInt20);
                    } else {
                        i18 = ucf.u(parcel, readInt20);
                    }
                }
                ucf.m(parcel, z27);
                return new et5(i6, i17, i18);
            case 22:
                int z28 = ucf.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        ucf.y(parcel, readInt21);
                    } else {
                        str4 = ucf.h(parcel, readInt21);
                    }
                }
                ucf.m(parcel, z28);
                return new is6(str4);
            case 23:
                int z29 = ucf.z(parcel);
                String str24 = null;
                byte[] bArr7 = null;
                byte[][] bArr8 = null;
                byte[][] bArr9 = null;
                byte[][] bArr10 = null;
                byte[][] bArr11 = null;
                int[] iArr3 = null;
                byte[][] bArr12 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            str24 = ucf.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = ucf.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = ucf.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = ucf.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = ucf.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = ucf.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = ucf.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = ucf.c(parcel, readInt22);
                            break;
                        default:
                            ucf.y(parcel, readInt22);
                            break;
                    }
                }
                ucf.m(parcel, z29);
                return new ca4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = ucf.z(parcel);
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    String str38 = str37;
                    switch ((char) readInt23) {
                        case 2:
                            str3 = ucf.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = ucf.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = ucf.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = ucf.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = ucf.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = ucf.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = ucf.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = ucf.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = ucf.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = ucf.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = ucf.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = ucf.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = ucf.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = ucf.h(parcel, readInt23);
                            break;
                        default:
                            ucf.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                ucf.m(parcel, z30);
                ag0 ag0Var = new ag0();
                ag0Var.a = str3;
                ag0Var.b = str26;
                ag0Var.c = str27;
                ag0Var.d = str28;
                ag0Var.e = str29;
                ag0Var.f = str30;
                ag0Var.h = str31;
                ag0Var.n = str32;
                ag0Var.r = str33;
                ag0Var.s = str34;
                ag0Var.w = str35;
                ag0Var.x = str36;
                ag0Var.y = str37;
                ag0Var.E = str25;
                return ag0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = ucf.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = ucf.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = ucf.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        ucf.y(parcel, readInt24);
                    } else {
                        bArr = ucf.b(parcel, readInt24);
                    }
                }
                ucf.m(parcel, z31);
                return new uve(i5, i19, bArr);
            case 27:
                int z32 = ucf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = ucf.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        ucf.y(parcel, readInt25);
                    } else {
                        i20 = ucf.u(parcel, readInt25);
                    }
                }
                ucf.m(parcel, z32);
                return new gwe(i4, i20);
            case 28:
                int z33 = ucf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = ucf.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = ucf.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        ucf.y(parcel, readInt26);
                    } else {
                        arrayList = ucf.l(parcel, readInt26, yse.CREATOR);
                    }
                }
                ucf.m(parcel, z33);
                return new ywe(i3, j, arrayList);
            default:
                int z34 = ucf.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = ucf.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = ucf.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = ucf.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        ucf.y(parcel, readInt27);
                    } else {
                        i2 = ucf.u(parcel, readInt27);
                    }
                }
                ucf.m(parcel, z34);
                return new fve(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lw5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new pce[i];
            case 3:
                return new b66[i];
            case 4:
                return new c5f[i];
            case 5:
                return new loe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new mw5[i];
            case 8:
                return new vhe[i];
            case 9:
                return new bg0[i];
            case 10:
                return new me1[i];
            case 11:
                return new xhe[i];
            case 12:
                return new aie[i];
            case 13:
                return new cse[i];
            case 14:
                return new ose[i];
            case 15:
                return new yse[i];
            case 16:
                return new mte[i];
            case 17:
                return new yte[i];
            case 18:
                return new wue[i];
            case 19:
                return new zoe[i];
            case 20:
                return new ape[i];
            case 21:
                return new et5[i];
            case 22:
                return new is6[i];
            case 23:
                return new ca4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new uve[i];
            case 27:
                return new gwe[i];
            case 28:
                return new ywe[i];
            default:
                return new fve[i];
        }
    }
}
