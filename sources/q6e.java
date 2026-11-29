// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class q6e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ q6e(byte b) {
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
        f0f[] f0fVarArr = null;
        kxd kxdVar = null;
        String str5 = null;
        String str6 = null;
        omd omdVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = k1f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z3);
                return new kr5();
            case 1:
                int z4 = k1f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                of0 of0Var = null;
                of0 of0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = k1f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = k1f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = k1f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = k1f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = k1f.h(parcel, readInt);
                            break;
                        case 7:
                            of0Var = (of0) k1f.g(parcel, readInt, of0.CREATOR);
                            break;
                        case '\b':
                            of0Var2 = (of0) k1f.g(parcel, readInt, of0.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt);
                            break;
                    }
                }
                k1f.m(parcel, z4);
                pf0 pf0Var = new pf0();
                pf0Var.a = str;
                pf0Var.b = str13;
                pf0Var.c = str14;
                pf0Var.d = str15;
                pf0Var.e = str16;
                pf0Var.f = of0Var;
                pf0Var.h = of0Var2;
                return pf0Var;
            case 2:
                int z5 = k1f.z(parcel);
                boolean z6 = true;
                ejf ejfVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                j84[] j84VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            ejfVar = (ejf) k1f.g(parcel, readInt2, ejf.CREATOR);
                            break;
                        case 3:
                            bArr2 = k1f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = k1f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = k1f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = k1f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = k1f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = k1f.n(parcel, readInt2);
                            break;
                        case '\t':
                            j84VarArr = (j84[]) k1f.k(parcel, readInt2, j84.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt2);
                            break;
                    }
                }
                k1f.m(parcel, z5);
                return new m1e(ejfVar, bArr2, iArr, strArr, iArr2, bArr3, z6, j84VarArr);
            case 3:
                int z7 = k1f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = k1f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = k1f.h(parcel, readInt3);
                    } else if (c != 4) {
                        k1f.y(parcel, readInt3);
                    } else {
                        arrayList3 = k1f.l(parcel, readInt3, v06.CREATOR);
                    }
                }
                k1f.m(parcel, z7);
                w06 w06Var = new w06();
                w06Var.a = str12;
                w06Var.b = str17;
                w06Var.c = arrayList3;
                return w06Var;
            case 4:
                int z8 = k1f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = k1f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = k1f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        k1f.y(parcel, readInt4);
                    } else {
                        i15 = k1f.u(parcel, readInt4);
                    }
                }
                k1f.m(parcel, z8);
                return new zte(str11, i, i15);
            case 5:
                int z9 = k1f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = k1f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = k1f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = k1f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        k1f.y(parcel, readInt5);
                    } else {
                        str18 = k1f.h(parcel, readInt5);
                    }
                }
                k1f.m(parcel, z9);
                return new ide(i14, str10, str18, bArr4);
            case 6:
                int z10 = k1f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = k1f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        k1f.y(parcel, readInt6);
                    } else {
                        d2 = k1f.q(parcel, readInt6);
                    }
                }
                k1f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = k1f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z11);
                return new lr5();
            case 8:
                int z12 = k1f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        k1f.y(parcel, readInt7);
                    } else {
                        str9 = k1f.h(parcel, readInt7);
                    }
                }
                k1f.m(parcel, z12);
                return new r6e(str9);
            case 9:
                int z13 = k1f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = k1f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = k1f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = k1f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        k1f.y(parcel, readInt8);
                    } else {
                        str20 = k1f.h(parcel, readInt8);
                    }
                }
                k1f.m(parcel, z13);
                sf0 sf0Var = new sf0();
                sf0Var.a = i13;
                sf0Var.b = str8;
                sf0Var.c = str19;
                sf0Var.d = str20;
                return sf0Var;
            case 10:
                int z14 = k1f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = k1f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = k1f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = k1f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        k1f.y(parcel, readInt9);
                    } else {
                        i16 = k1f.u(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z14);
                de1 de1Var = new de1();
                de1Var.a = arrayList2;
                de1Var.b = z15;
                de1Var.c = z2;
                de1Var.d = i16;
                return de1Var;
            case 11:
                int z16 = k1f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        k1f.y(parcel, readInt10);
                    } else {
                        i12 = k1f.u(parcel, readInt10);
                    }
                }
                k1f.m(parcel, z16);
                return new t6e(i12);
            case 12:
                int z17 = k1f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = k1f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        k1f.y(parcel, readInt11);
                    } else {
                        bArr6 = k1f.b(parcel, readInt11);
                    }
                }
                k1f.m(parcel, z17);
                return new x6e(bArr5 == null ? null : qie.o(bArr5.length, bArr5), bArr6 != null ? qie.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = k1f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = k1f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = k1f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = k1f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        k1f.y(parcel, readInt12);
                    } else {
                        z19 = k1f.n(parcel, readInt12);
                    }
                }
                k1f.m(parcel, z18);
                return new ahe(i11, str7, str21, z19);
            case 14:
                int z20 = k1f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = k1f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        k1f.y(parcel, readInt13);
                    } else {
                        omdVar = (omd) k1f.g(parcel, readInt13, omd.CREATOR);
                    }
                }
                k1f.m(parcel, z20);
                return new mhe(i10, omdVar);
            case 15:
                int z21 = k1f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = k1f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = k1f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        k1f.y(parcel, readInt14);
                    } else {
                        j = k1f.w(parcel, readInt14);
                    }
                }
                k1f.m(parcel, z21);
                return new whe(j, str6, str22);
            case 16:
                int z22 = k1f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = k1f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        k1f.y(parcel, readInt15);
                    } else {
                        str5 = k1f.h(parcel, readInt15);
                    }
                }
                k1f.m(parcel, z22);
                return new kie(i9, str5);
            case 17:
                int z23 = k1f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = k1f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        k1f.y(parcel, readInt16);
                    } else {
                        kxdVar = (kxd) k1f.g(parcel, readInt16, kxd.CREATOR);
                    }
                }
                k1f.m(parcel, z23);
                return new wie(i8, kxdVar);
            case 18:
                int z24 = k1f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        k1f.y(parcel, readInt17);
                    } else {
                        i7 = k1f.u(parcel, readInt17);
                    }
                }
                k1f.m(parcel, z24);
                return new uje(i7);
            case 19:
                int z25 = k1f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        f0fVarArr = (f0f[]) k1f.k(parcel, readInt18, f0f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = k1f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = k1f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        k1f.y(parcel, readInt18);
                    } else {
                        account = (Account) k1f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                k1f.m(parcel, z25);
                return new wde(f0fVarArr, str23, z, account);
            case 20:
                int z26 = k1f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        k1f.y(parcel, readInt19);
                    } else {
                        status = (Status) k1f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                k1f.m(parcel, z26);
                return new xde(status);
            case 21:
                int z27 = k1f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = k1f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = k1f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        k1f.y(parcel, readInt20);
                    } else {
                        i18 = k1f.u(parcel, readInt20);
                    }
                }
                k1f.m(parcel, z27);
                return new bo5(i6, i17, i18);
            case 22:
                int z28 = k1f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        k1f.y(parcel, readInt21);
                    } else {
                        str4 = k1f.h(parcel, readInt21);
                    }
                }
                k1f.m(parcel, z28);
                return new km6(str4);
            case 23:
                int z29 = k1f.z(parcel);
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
                            str24 = k1f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = k1f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = k1f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = k1f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = k1f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = k1f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = k1f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = k1f.c(parcel, readInt22);
                            break;
                        default:
                            k1f.y(parcel, readInt22);
                            break;
                    }
                }
                k1f.m(parcel, z29);
                return new j84(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = k1f.z(parcel);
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
                            str3 = k1f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = k1f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = k1f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = k1f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = k1f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = k1f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = k1f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = k1f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = k1f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = k1f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = k1f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = k1f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = k1f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = k1f.h(parcel, readInt23);
                            break;
                        default:
                            k1f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                k1f.m(parcel, z30);
                rf0 rf0Var = new rf0();
                rf0Var.a = str3;
                rf0Var.b = str26;
                rf0Var.c = str27;
                rf0Var.d = str28;
                rf0Var.e = str29;
                rf0Var.f = str30;
                rf0Var.h = str31;
                rf0Var.n = str32;
                rf0Var.r = str33;
                rf0Var.s = str34;
                rf0Var.w = str35;
                rf0Var.x = str36;
                rf0Var.y = str37;
                rf0Var.E = str25;
                return rf0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = k1f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = k1f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = k1f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        k1f.y(parcel, readInt24);
                    } else {
                        bArr = k1f.b(parcel, readInt24);
                    }
                }
                k1f.m(parcel, z31);
                return new ske(i5, i19, bArr);
            case 27:
                int z32 = k1f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = k1f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        k1f.y(parcel, readInt25);
                    } else {
                        i20 = k1f.u(parcel, readInt25);
                    }
                }
                k1f.m(parcel, z32);
                return new ele(i4, i20);
            case 28:
                int z33 = k1f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = k1f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = k1f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        k1f.y(parcel, readInt26);
                    } else {
                        arrayList = k1f.l(parcel, readInt26, whe.CREATOR);
                    }
                }
                k1f.m(parcel, z33);
                return new wle(i3, j, arrayList);
            default:
                int z34 = k1f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = k1f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = k1f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = k1f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        k1f.y(parcel, readInt27);
                    } else {
                        i2 = k1f.u(parcel, readInt27);
                    }
                }
                k1f.m(parcel, z34);
                return new dke(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kr5[i];
            case 1:
                return new pf0[i];
            case 2:
                return new m1e[i];
            case 3:
                return new w06[i];
            case 4:
                return new zte[i];
            case 5:
                return new ide[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new lr5[i];
            case 8:
                return new r6e[i];
            case 9:
                return new sf0[i];
            case 10:
                return new de1[i];
            case 11:
                return new t6e[i];
            case 12:
                return new x6e[i];
            case 13:
                return new ahe[i];
            case 14:
                return new mhe[i];
            case 15:
                return new whe[i];
            case 16:
                return new kie[i];
            case 17:
                return new wie[i];
            case 18:
                return new uje[i];
            case 19:
                return new wde[i];
            case 20:
                return new xde[i];
            case 21:
                return new bo5[i];
            case 22:
                return new km6[i];
            case 23:
                return new j84[i];
            case 24:
                return new rf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new ske[i];
            case 27:
                return new ele[i];
            case 28:
                return new wle[i];
            default:
                return new dke[i];
        }
    }
}
