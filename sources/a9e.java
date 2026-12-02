// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class a9e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ a9e(byte b) {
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
        p2f[] p2fVarArr = null;
        tzd tzdVar = null;
        String str5 = null;
        String str6 = null;
        zod zodVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = x3f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    x3f.y(parcel, parcel.readInt());
                }
                x3f.m(parcel, z3);
                return new os5();
            case 1:
                int z4 = x3f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                ye0 ye0Var = null;
                ye0 ye0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = x3f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = x3f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = x3f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = x3f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = x3f.h(parcel, readInt);
                            break;
                        case 7:
                            ye0Var = (ye0) x3f.g(parcel, readInt, ye0.CREATOR);
                            break;
                        case '\b':
                            ye0Var2 = (ye0) x3f.g(parcel, readInt, ye0.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt);
                            break;
                    }
                }
                x3f.m(parcel, z4);
                ze0 ze0Var = new ze0();
                ze0Var.a = str;
                ze0Var.b = str13;
                ze0Var.c = str14;
                ze0Var.d = str15;
                ze0Var.e = str16;
                ze0Var.f = ye0Var;
                ze0Var.h = ye0Var2;
                return ze0Var;
            case 2:
                int z5 = x3f.z(parcel);
                boolean z6 = true;
                nlf nlfVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                m84[] m84VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            nlfVar = (nlf) x3f.g(parcel, readInt2, nlf.CREATOR);
                            break;
                        case 3:
                            bArr2 = x3f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = x3f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = x3f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = x3f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = x3f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = x3f.n(parcel, readInt2);
                            break;
                        case '\t':
                            m84VarArr = (m84[]) x3f.k(parcel, readInt2, m84.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt2);
                            break;
                    }
                }
                x3f.m(parcel, z5);
                return new w3e(nlfVar, bArr2, iArr, strArr, iArr2, bArr3, z6, m84VarArr);
            case 3:
                int z7 = x3f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = x3f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = x3f.h(parcel, readInt3);
                    } else if (c != 4) {
                        x3f.y(parcel, readInt3);
                    } else {
                        arrayList3 = x3f.l(parcel, readInt3, a26.CREATOR);
                    }
                }
                x3f.m(parcel, z7);
                b26 b26Var = new b26();
                b26Var.a = str12;
                b26Var.b = str17;
                b26Var.c = arrayList3;
                return b26Var;
            case 4:
                int z8 = x3f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = x3f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = x3f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        x3f.y(parcel, readInt4);
                    } else {
                        i15 = x3f.u(parcel, readInt4);
                    }
                }
                x3f.m(parcel, z8);
                return new jwe(str11, i, i15);
            case 5:
                int z9 = x3f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = x3f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = x3f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = x3f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        x3f.y(parcel, readInt5);
                    } else {
                        str18 = x3f.h(parcel, readInt5);
                    }
                }
                x3f.m(parcel, z9);
                return new rfe(i14, str10, str18, bArr4);
            case 6:
                int z10 = x3f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = x3f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        x3f.y(parcel, readInt6);
                    } else {
                        d2 = x3f.q(parcel, readInt6);
                    }
                }
                x3f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = x3f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    x3f.y(parcel, parcel.readInt());
                }
                x3f.m(parcel, z11);
                return new ps5();
            case 8:
                int z12 = x3f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        x3f.y(parcel, readInt7);
                    } else {
                        str9 = x3f.h(parcel, readInt7);
                    }
                }
                x3f.m(parcel, z12);
                return new b9e(str9);
            case 9:
                int z13 = x3f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = x3f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = x3f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = x3f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        x3f.y(parcel, readInt8);
                    } else {
                        str20 = x3f.h(parcel, readInt8);
                    }
                }
                x3f.m(parcel, z13);
                cf0 cf0Var = new cf0();
                cf0Var.a = i13;
                cf0Var.b = str8;
                cf0Var.c = str19;
                cf0Var.d = str20;
                return cf0Var;
            case 10:
                int z14 = x3f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = x3f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = x3f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = x3f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        x3f.y(parcel, readInt9);
                    } else {
                        i16 = x3f.u(parcel, readInt9);
                    }
                }
                x3f.m(parcel, z14);
                qd1 qd1Var = new qd1();
                qd1Var.a = arrayList2;
                qd1Var.b = z15;
                qd1Var.c = z2;
                qd1Var.d = i16;
                return qd1Var;
            case 11:
                int z16 = x3f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        x3f.y(parcel, readInt10);
                    } else {
                        i12 = x3f.u(parcel, readInt10);
                    }
                }
                x3f.m(parcel, z16);
                return new d9e(i12);
            case 12:
                int z17 = x3f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = x3f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        x3f.y(parcel, readInt11);
                    } else {
                        bArr6 = x3f.b(parcel, readInt11);
                    }
                }
                x3f.m(parcel, z17);
                return new g9e(bArr5 == null ? null : zke.o(bArr5.length, bArr5), bArr6 != null ? zke.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = x3f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = x3f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = x3f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = x3f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        x3f.y(parcel, readInt12);
                    } else {
                        z19 = x3f.n(parcel, readInt12);
                    }
                }
                x3f.m(parcel, z18);
                return new jje(i11, str7, str21, z19);
            case 14:
                int z20 = x3f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = x3f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        x3f.y(parcel, readInt13);
                    } else {
                        zodVar = (zod) x3f.g(parcel, readInt13, zod.CREATOR);
                    }
                }
                x3f.m(parcel, z20);
                return new vje(i10, zodVar);
            case 15:
                int z21 = x3f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = x3f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = x3f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        x3f.y(parcel, readInt14);
                    } else {
                        j = x3f.w(parcel, readInt14);
                    }
                }
                x3f.m(parcel, z21);
                return new fke(j, str6, str22);
            case 16:
                int z22 = x3f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = x3f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        x3f.y(parcel, readInt15);
                    } else {
                        str5 = x3f.h(parcel, readInt15);
                    }
                }
                x3f.m(parcel, z22);
                return new tke(i9, str5);
            case 17:
                int z23 = x3f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = x3f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        x3f.y(parcel, readInt16);
                    } else {
                        tzdVar = (tzd) x3f.g(parcel, readInt16, tzd.CREATOR);
                    }
                }
                x3f.m(parcel, z23);
                return new fle(i8, tzdVar);
            case 18:
                int z24 = x3f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        x3f.y(parcel, readInt17);
                    } else {
                        i7 = x3f.u(parcel, readInt17);
                    }
                }
                x3f.m(parcel, z24);
                return new dme(i7);
            case 19:
                int z25 = x3f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        p2fVarArr = (p2f[]) x3f.k(parcel, readInt18, p2f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = x3f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = x3f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        x3f.y(parcel, readInt18);
                    } else {
                        account = (Account) x3f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                x3f.m(parcel, z25);
                return new fge(p2fVarArr, str23, z, account);
            case 20:
                int z26 = x3f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        x3f.y(parcel, readInt19);
                    } else {
                        status = (Status) x3f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                x3f.m(parcel, z26);
                return new gge(status);
            case 21:
                int z27 = x3f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = x3f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = x3f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        x3f.y(parcel, readInt20);
                    } else {
                        i18 = x3f.u(parcel, readInt20);
                    }
                }
                x3f.m(parcel, z27);
                return new gp5(i6, i17, i18);
            case 22:
                int z28 = x3f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        x3f.y(parcel, readInt21);
                    } else {
                        str4 = x3f.h(parcel, readInt21);
                    }
                }
                x3f.m(parcel, z28);
                return new qn6(str4);
            case 23:
                int z29 = x3f.z(parcel);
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
                            str24 = x3f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = x3f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = x3f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = x3f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = x3f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = x3f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = x3f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = x3f.c(parcel, readInt22);
                            break;
                        default:
                            x3f.y(parcel, readInt22);
                            break;
                    }
                }
                x3f.m(parcel, z29);
                return new m84(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = x3f.z(parcel);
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
                            str3 = x3f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = x3f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = x3f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = x3f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = x3f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = x3f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = x3f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = x3f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = x3f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = x3f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = x3f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = x3f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = x3f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = x3f.h(parcel, readInt23);
                            break;
                        default:
                            x3f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                x3f.m(parcel, z30);
                bf0 bf0Var = new bf0();
                bf0Var.a = str3;
                bf0Var.b = str26;
                bf0Var.c = str27;
                bf0Var.d = str28;
                bf0Var.e = str29;
                bf0Var.f = str30;
                bf0Var.h = str31;
                bf0Var.n = str32;
                bf0Var.r = str33;
                bf0Var.s = str34;
                bf0Var.w = str35;
                bf0Var.x = str36;
                bf0Var.y = str37;
                bf0Var.E = str25;
                return bf0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = x3f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = x3f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = x3f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        x3f.y(parcel, readInt24);
                    } else {
                        bArr = x3f.b(parcel, readInt24);
                    }
                }
                x3f.m(parcel, z31);
                return new bne(i5, i19, bArr);
            case 27:
                int z32 = x3f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = x3f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        x3f.y(parcel, readInt25);
                    } else {
                        i20 = x3f.u(parcel, readInt25);
                    }
                }
                x3f.m(parcel, z32);
                return new nne(i4, i20);
            case 28:
                int z33 = x3f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = x3f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = x3f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        x3f.y(parcel, readInt26);
                    } else {
                        arrayList = x3f.l(parcel, readInt26, fke.CREATOR);
                    }
                }
                x3f.m(parcel, z33);
                return new foe(i3, j, arrayList);
            default:
                int z34 = x3f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = x3f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = x3f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = x3f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        x3f.y(parcel, readInt27);
                    } else {
                        i2 = x3f.u(parcel, readInt27);
                    }
                }
                x3f.m(parcel, z34);
                return new mme(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new os5[i];
            case 1:
                return new ze0[i];
            case 2:
                return new w3e[i];
            case 3:
                return new b26[i];
            case 4:
                return new jwe[i];
            case 5:
                return new rfe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new ps5[i];
            case 8:
                return new b9e[i];
            case 9:
                return new cf0[i];
            case 10:
                return new qd1[i];
            case 11:
                return new d9e[i];
            case 12:
                return new g9e[i];
            case 13:
                return new jje[i];
            case 14:
                return new vje[i];
            case 15:
                return new fke[i];
            case 16:
                return new tke[i];
            case 17:
                return new fle[i];
            case 18:
                return new dme[i];
            case 19:
                return new fge[i];
            case 20:
                return new gge[i];
            case 21:
                return new gp5[i];
            case 22:
                return new qn6[i];
            case 23:
                return new m84[i];
            case 24:
                return new bf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new bne[i];
            case 27:
                return new nne[i];
            case 28:
                return new foe[i];
            default:
                return new mme[i];
        }
    }
}
