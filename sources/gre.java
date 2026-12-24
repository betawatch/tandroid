// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gre implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ gre(byte b) {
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
        tkf[] tkfVarArr = null;
        aie aieVar = null;
        String str5 = null;
        String str6 = null;
        f7e f7eVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = tmf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    tmf.y(parcel, parcel.readInt());
                }
                tmf.m(parcel, z3);
                return new d26();
            case 1:
                int z4 = tmf.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                jh0 jh0Var = null;
                jh0 jh0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = tmf.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = tmf.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = tmf.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = tmf.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = tmf.h(parcel, readInt);
                            break;
                        case 7:
                            jh0Var = (jh0) tmf.g(parcel, readInt, jh0.CREATOR);
                            break;
                        case '\b':
                            jh0Var2 = (jh0) tmf.g(parcel, readInt, jh0.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt);
                            break;
                    }
                }
                tmf.m(parcel, z4);
                kh0 kh0Var = new kh0();
                kh0Var.a = str;
                kh0Var.b = str13;
                kh0Var.c = str14;
                kh0Var.d = str15;
                kh0Var.e = str16;
                kh0Var.f = jh0Var;
                kh0Var.h = jh0Var2;
                return kh0Var;
            case 2:
                int z5 = tmf.z(parcel);
                boolean z6 = true;
                r3g r3gVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                pe4[] pe4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            r3gVar = (r3g) tmf.g(parcel, readInt2, r3g.CREATOR);
                            break;
                        case 3:
                            bArr2 = tmf.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = tmf.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = tmf.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = tmf.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = tmf.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = tmf.n(parcel, readInt2);
                            break;
                        case '\t':
                            pe4VarArr = (pe4[]) tmf.k(parcel, readInt2, pe4.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt2);
                            break;
                    }
                }
                tmf.m(parcel, z5);
                return new dme(r3gVar, bArr2, iArr, strArr, iArr2, bArr3, z6, pe4VarArr);
            case 3:
                int z7 = tmf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = tmf.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = tmf.h(parcel, readInt3);
                    } else if (c != 4) {
                        tmf.y(parcel, readInt3);
                    } else {
                        arrayList3 = tmf.l(parcel, readInt3, bc6.CREATOR);
                    }
                }
                tmf.m(parcel, z7);
                cc6 cc6Var = new cc6();
                cc6Var.a = str12;
                cc6Var.b = str17;
                cc6Var.c = arrayList3;
                return cc6Var;
            case 4:
                int z8 = tmf.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = tmf.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = tmf.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        tmf.y(parcel, readInt4);
                    } else {
                        i15 = tmf.u(parcel, readInt4);
                    }
                }
                tmf.m(parcel, z8);
                return new nef(str11, i, i15);
            case 5:
                int z9 = tmf.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = tmf.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = tmf.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = tmf.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        tmf.y(parcel, readInt5);
                    } else {
                        str18 = tmf.h(parcel, readInt5);
                    }
                }
                tmf.m(parcel, z9);
                return new xxe(i14, str10, str18, bArr4);
            case 6:
                int z10 = tmf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = tmf.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        tmf.y(parcel, readInt6);
                    } else {
                        d2 = tmf.q(parcel, readInt6);
                    }
                }
                tmf.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = tmf.z(parcel);
                while (parcel.dataPosition() < z11) {
                    tmf.y(parcel, parcel.readInt());
                }
                tmf.m(parcel, z11);
                return new e26();
            case 8:
                int z12 = tmf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        tmf.y(parcel, readInt7);
                    } else {
                        str9 = tmf.h(parcel, readInt7);
                    }
                }
                tmf.m(parcel, z12);
                return new hre(str9);
            case 9:
                int z13 = tmf.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = tmf.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = tmf.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = tmf.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        tmf.y(parcel, readInt8);
                    } else {
                        str20 = tmf.h(parcel, readInt8);
                    }
                }
                tmf.m(parcel, z13);
                nh0 nh0Var = new nh0();
                nh0Var.a = i13;
                nh0Var.b = str8;
                nh0Var.c = str19;
                nh0Var.d = str20;
                return nh0Var;
            case 10:
                int z14 = tmf.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = tmf.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = tmf.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = tmf.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        tmf.y(parcel, readInt9);
                    } else {
                        i16 = tmf.u(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z14);
                hg1 hg1Var = new hg1();
                hg1Var.a = arrayList2;
                hg1Var.b = z15;
                hg1Var.c = z2;
                hg1Var.d = i16;
                return hg1Var;
            case 11:
                int z16 = tmf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        tmf.y(parcel, readInt10);
                    } else {
                        i12 = tmf.u(parcel, readInt10);
                    }
                }
                tmf.m(parcel, z16);
                return new jre(i12);
            case 12:
                int z17 = tmf.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = tmf.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        tmf.y(parcel, readInt11);
                    } else {
                        bArr6 = tmf.b(parcel, readInt11);
                    }
                }
                tmf.m(parcel, z17);
                return new mre(bArr5 == null ? null : e3f.o(bArr5.length, bArr5), bArr6 != null ? e3f.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = tmf.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = tmf.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = tmf.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = tmf.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        tmf.y(parcel, readInt12);
                    } else {
                        z19 = tmf.n(parcel, readInt12);
                    }
                }
                tmf.m(parcel, z18);
                return new o1f(i11, str7, str21, z19);
            case 14:
                int z20 = tmf.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = tmf.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        tmf.y(parcel, readInt13);
                    } else {
                        f7eVar = (f7e) tmf.g(parcel, readInt13, f7e.CREATOR);
                    }
                }
                tmf.m(parcel, z20);
                return new a2f(i10, f7eVar);
            case 15:
                int z21 = tmf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = tmf.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = tmf.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        tmf.y(parcel, readInt14);
                    } else {
                        j = tmf.w(parcel, readInt14);
                    }
                }
                tmf.m(parcel, z21);
                return new k2f(j, str6, str22);
            case 16:
                int z22 = tmf.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = tmf.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        tmf.y(parcel, readInt15);
                    } else {
                        str5 = tmf.h(parcel, readInt15);
                    }
                }
                tmf.m(parcel, z22);
                return new y2f(i9, str5);
            case 17:
                int z23 = tmf.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = tmf.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        tmf.y(parcel, readInt16);
                    } else {
                        aieVar = (aie) tmf.g(parcel, readInt16, aie.CREATOR);
                    }
                }
                tmf.m(parcel, z23);
                return new k3f(i8, aieVar);
            case 18:
                int z24 = tmf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        tmf.y(parcel, readInt17);
                    } else {
                        i7 = tmf.u(parcel, readInt17);
                    }
                }
                tmf.m(parcel, z24);
                return new i4f(i7);
            case 19:
                int z25 = tmf.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        tkfVarArr = (tkf[]) tmf.k(parcel, readInt18, tkf.CREATOR);
                    } else if (c13 == 2) {
                        str23 = tmf.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = tmf.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        tmf.y(parcel, readInt18);
                    } else {
                        account = (Account) tmf.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                tmf.m(parcel, z25);
                return new lye(tkfVarArr, str23, z, account);
            case 20:
                int z26 = tmf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        tmf.y(parcel, readInt19);
                    } else {
                        status = (Status) tmf.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                tmf.m(parcel, z26);
                return new mye(status);
            case 21:
                int z27 = tmf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = tmf.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = tmf.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        tmf.y(parcel, readInt20);
                    } else {
                        i18 = tmf.u(parcel, readInt20);
                    }
                }
                tmf.m(parcel, z27);
                return new vy5(i6, i17, i18);
            case 22:
                int z28 = tmf.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        tmf.y(parcel, readInt21);
                    } else {
                        str4 = tmf.h(parcel, readInt21);
                    }
                }
                tmf.m(parcel, z28);
                return new ky6(str4);
            case 23:
                int z29 = tmf.z(parcel);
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
                            str24 = tmf.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = tmf.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = tmf.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = tmf.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = tmf.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = tmf.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = tmf.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = tmf.c(parcel, readInt22);
                            break;
                        default:
                            tmf.y(parcel, readInt22);
                            break;
                    }
                }
                tmf.m(parcel, z29);
                return new pe4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = tmf.z(parcel);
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
                            str3 = tmf.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = tmf.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = tmf.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = tmf.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = tmf.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = tmf.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = tmf.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = tmf.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = tmf.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = tmf.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = tmf.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = tmf.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = tmf.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = tmf.h(parcel, readInt23);
                            break;
                        default:
                            tmf.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                tmf.m(parcel, z30);
                mh0 mh0Var = new mh0();
                mh0Var.a = str3;
                mh0Var.b = str26;
                mh0Var.c = str27;
                mh0Var.d = str28;
                mh0Var.e = str29;
                mh0Var.f = str30;
                mh0Var.h = str31;
                mh0Var.n = str32;
                mh0Var.r = str33;
                mh0Var.s = str34;
                mh0Var.w = str35;
                mh0Var.x = str36;
                mh0Var.y = str37;
                mh0Var.H = str25;
                return mh0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = tmf.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = tmf.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = tmf.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        tmf.y(parcel, readInt24);
                    } else {
                        bArr = tmf.b(parcel, readInt24);
                    }
                }
                tmf.m(parcel, z31);
                return new g5f(i5, i19, bArr);
            case 27:
                int z32 = tmf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = tmf.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        tmf.y(parcel, readInt25);
                    } else {
                        i20 = tmf.u(parcel, readInt25);
                    }
                }
                tmf.m(parcel, z32);
                return new s5f(i4, i20);
            case 28:
                int z33 = tmf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = tmf.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = tmf.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        tmf.y(parcel, readInt26);
                    } else {
                        arrayList = tmf.l(parcel, readInt26, k2f.CREATOR);
                    }
                }
                tmf.m(parcel, z33);
                return new k6f(i3, j, arrayList);
            default:
                int z34 = tmf.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = tmf.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = tmf.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = tmf.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        tmf.y(parcel, readInt27);
                    } else {
                        i2 = tmf.u(parcel, readInt27);
                    }
                }
                tmf.m(parcel, z34);
                return new r4f(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new d26[i];
            case 1:
                return new kh0[i];
            case 2:
                return new dme[i];
            case 3:
                return new cc6[i];
            case 4:
                return new nef[i];
            case 5:
                return new xxe[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new e26[i];
            case 8:
                return new hre[i];
            case 9:
                return new nh0[i];
            case 10:
                return new hg1[i];
            case 11:
                return new jre[i];
            case 12:
                return new mre[i];
            case 13:
                return new o1f[i];
            case 14:
                return new a2f[i];
            case 15:
                return new k2f[i];
            case 16:
                return new y2f[i];
            case 17:
                return new k3f[i];
            case 18:
                return new i4f[i];
            case 19:
                return new lye[i];
            case 20:
                return new mye[i];
            case 21:
                return new vy5[i];
            case 22:
                return new ky6[i];
            case 23:
                return new pe4[i];
            case 24:
                return new mh0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new g5f[i];
            case 27:
                return new s5f[i];
            case 28:
                return new k6f[i];
            default:
                return new r4f[i];
        }
    }
}
