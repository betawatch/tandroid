// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hee implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ hee(byte b) {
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
        v7f[] v7fVarArr = null;
        b5e b5eVar = null;
        String str5 = null;
        String str6 = null;
        gud gudVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = l9f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    l9f.y(parcel, parcel.readInt());
                }
                l9f.m(parcel, z3);
                return new yv5();
            case 1:
                int z4 = l9f.z(parcel);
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
                            str = l9f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = l9f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = l9f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = l9f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = l9f.h(parcel, readInt);
                            break;
                        case 7:
                            xf0Var = (xf0) l9f.g(parcel, readInt, xf0.CREATOR);
                            break;
                        case '\b':
                            xf0Var2 = (xf0) l9f.g(parcel, readInt, xf0.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt);
                            break;
                    }
                }
                l9f.m(parcel, z4);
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
                int z5 = l9f.z(parcel);
                boolean z6 = true;
                vqf vqfVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                ea4[] ea4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            vqfVar = (vqf) l9f.g(parcel, readInt2, vqf.CREATOR);
                            break;
                        case 3:
                            bArr2 = l9f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = l9f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = l9f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = l9f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = l9f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = l9f.n(parcel, readInt2);
                            break;
                        case '\t':
                            ea4VarArr = (ea4[]) l9f.k(parcel, readInt2, ea4.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt2);
                            break;
                    }
                }
                l9f.m(parcel, z5);
                return new d9e(vqfVar, bArr2, iArr, strArr, iArr2, bArr3, z6, ea4VarArr);
            case 3:
                int z7 = l9f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = l9f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = l9f.h(parcel, readInt3);
                    } else if (c != 4) {
                        l9f.y(parcel, readInt3);
                    } else {
                        arrayList3 = l9f.l(parcel, readInt3, l56.CREATOR);
                    }
                }
                l9f.m(parcel, z7);
                m56 m56Var = new m56();
                m56Var.a = str12;
                m56Var.b = str17;
                m56Var.c = arrayList3;
                return m56Var;
            case 4:
                int z8 = l9f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = l9f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = l9f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        l9f.y(parcel, readInt4);
                    } else {
                        i15 = l9f.u(parcel, readInt4);
                    }
                }
                l9f.m(parcel, z8);
                return new p1f(str11, i, i15);
            case 5:
                int z9 = l9f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = l9f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = l9f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = l9f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        l9f.y(parcel, readInt5);
                    } else {
                        str18 = l9f.h(parcel, readInt5);
                    }
                }
                l9f.m(parcel, z9);
                return new yke(i14, str10, str18, bArr4);
            case 6:
                int z10 = l9f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = l9f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        l9f.y(parcel, readInt6);
                    } else {
                        d2 = l9f.q(parcel, readInt6);
                    }
                }
                l9f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = l9f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    l9f.y(parcel, parcel.readInt());
                }
                l9f.m(parcel, z11);
                return new zv5();
            case 8:
                int z12 = l9f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        l9f.y(parcel, readInt7);
                    } else {
                        str9 = l9f.h(parcel, readInt7);
                    }
                }
                l9f.m(parcel, z12);
                return new iee(str9);
            case 9:
                int z13 = l9f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = l9f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = l9f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = l9f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        l9f.y(parcel, readInt8);
                    } else {
                        str20 = l9f.h(parcel, readInt8);
                    }
                }
                l9f.m(parcel, z13);
                bg0 bg0Var = new bg0();
                bg0Var.a = i13;
                bg0Var.b = str8;
                bg0Var.c = str19;
                bg0Var.d = str20;
                return bg0Var;
            case 10:
                int z14 = l9f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = l9f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = l9f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = l9f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        l9f.y(parcel, readInt9);
                    } else {
                        i16 = l9f.u(parcel, readInt9);
                    }
                }
                l9f.m(parcel, z14);
                qe1 qe1Var = new qe1();
                qe1Var.a = arrayList2;
                qe1Var.b = z15;
                qe1Var.c = z2;
                qe1Var.d = i16;
                return qe1Var;
            case 11:
                int z16 = l9f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        l9f.y(parcel, readInt10);
                    } else {
                        i12 = l9f.u(parcel, readInt10);
                    }
                }
                l9f.m(parcel, z16);
                return new kee(i12);
            case 12:
                int z17 = l9f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = l9f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        l9f.y(parcel, readInt11);
                    } else {
                        bArr6 = l9f.b(parcel, readInt11);
                    }
                }
                l9f.m(parcel, z17);
                return new nee(bArr5 == null ? null : gqe.o(bArr5.length, bArr5), bArr6 != null ? gqe.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = l9f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = l9f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = l9f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = l9f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        l9f.y(parcel, readInt12);
                    } else {
                        z19 = l9f.n(parcel, readInt12);
                    }
                }
                l9f.m(parcel, z18);
                return new qoe(i11, str7, str21, z19);
            case 14:
                int z20 = l9f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = l9f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        l9f.y(parcel, readInt13);
                    } else {
                        gudVar = (gud) l9f.g(parcel, readInt13, gud.CREATOR);
                    }
                }
                l9f.m(parcel, z20);
                return new cpe(i10, gudVar);
            case 15:
                int z21 = l9f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = l9f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = l9f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        l9f.y(parcel, readInt14);
                    } else {
                        j = l9f.w(parcel, readInt14);
                    }
                }
                l9f.m(parcel, z21);
                return new mpe(j, str6, str22);
            case 16:
                int z22 = l9f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = l9f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        l9f.y(parcel, readInt15);
                    } else {
                        str5 = l9f.h(parcel, readInt15);
                    }
                }
                l9f.m(parcel, z22);
                return new aqe(i9, str5);
            case 17:
                int z23 = l9f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = l9f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        l9f.y(parcel, readInt16);
                    } else {
                        b5eVar = (b5e) l9f.g(parcel, readInt16, b5e.CREATOR);
                    }
                }
                l9f.m(parcel, z23);
                return new mqe(i8, b5eVar);
            case 18:
                int z24 = l9f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        l9f.y(parcel, readInt17);
                    } else {
                        i7 = l9f.u(parcel, readInt17);
                    }
                }
                l9f.m(parcel, z24);
                return new kre(i7);
            case 19:
                int z25 = l9f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        v7fVarArr = (v7f[]) l9f.k(parcel, readInt18, v7f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = l9f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = l9f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        l9f.y(parcel, readInt18);
                    } else {
                        account = (Account) l9f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                l9f.m(parcel, z25);
                return new mle(v7fVarArr, str23, z, account);
            case 20:
                int z26 = l9f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        l9f.y(parcel, readInt19);
                    } else {
                        status = (Status) l9f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                l9f.m(parcel, z26);
                return new nle(status);
            case 21:
                int z27 = l9f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = l9f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = l9f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        l9f.y(parcel, readInt20);
                    } else {
                        i18 = l9f.u(parcel, readInt20);
                    }
                }
                l9f.m(parcel, z27);
                return new qs5(i6, i17, i18);
            case 22:
                int z28 = l9f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        l9f.y(parcel, readInt21);
                    } else {
                        str4 = l9f.h(parcel, readInt21);
                    }
                }
                l9f.m(parcel, z28);
                return new dr6(str4);
            case 23:
                int z29 = l9f.z(parcel);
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
                            str24 = l9f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = l9f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = l9f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = l9f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = l9f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = l9f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = l9f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = l9f.c(parcel, readInt22);
                            break;
                        default:
                            l9f.y(parcel, readInt22);
                            break;
                    }
                }
                l9f.m(parcel, z29);
                return new ea4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = l9f.z(parcel);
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
                            str3 = l9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = l9f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = l9f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = l9f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = l9f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = l9f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = l9f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = l9f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = l9f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = l9f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = l9f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = l9f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = l9f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = l9f.h(parcel, readInt23);
                            break;
                        default:
                            l9f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                l9f.m(parcel, z30);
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
                int z31 = l9f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = l9f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = l9f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        l9f.y(parcel, readInt24);
                    } else {
                        bArr = l9f.b(parcel, readInt24);
                    }
                }
                l9f.m(parcel, z31);
                return new ise(i5, i19, bArr);
            case 27:
                int z32 = l9f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = l9f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        l9f.y(parcel, readInt25);
                    } else {
                        i20 = l9f.u(parcel, readInt25);
                    }
                }
                l9f.m(parcel, z32);
                return new use(i4, i20);
            case 28:
                int z33 = l9f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = l9f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = l9f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        l9f.y(parcel, readInt26);
                    } else {
                        arrayList = l9f.l(parcel, readInt26, mpe.CREATOR);
                    }
                }
                l9f.m(parcel, z33);
                return new mte(i3, j, arrayList);
            default:
                int z34 = l9f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = l9f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = l9f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = l9f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        l9f.y(parcel, readInt27);
                    } else {
                        i2 = l9f.u(parcel, readInt27);
                    }
                }
                l9f.m(parcel, z34);
                return new tre(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new yv5[i];
            case 1:
                return new yf0[i];
            case 2:
                return new d9e[i];
            case 3:
                return new m56[i];
            case 4:
                return new p1f[i];
            case 5:
                return new yke[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new zv5[i];
            case 8:
                return new iee[i];
            case 9:
                return new bg0[i];
            case 10:
                return new qe1[i];
            case 11:
                return new kee[i];
            case 12:
                return new nee[i];
            case 13:
                return new qoe[i];
            case 14:
                return new cpe[i];
            case 15:
                return new mpe[i];
            case 16:
                return new aqe[i];
            case 17:
                return new mqe[i];
            case 18:
                return new kre[i];
            case 19:
                return new mle[i];
            case 20:
                return new nle[i];
            case 21:
                return new qs5[i];
            case 22:
                return new dr6[i];
            case 23:
                return new ea4[i];
            case 24:
                return new ag0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new ise[i];
            case 27:
                return new use[i];
            case 28:
                return new mte[i];
            default:
                return new tre[i];
        }
    }
}
