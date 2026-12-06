// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tbe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ tbe(byte b) {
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
        h5f[] h5fVarArr = null;
        n2e n2eVar = null;
        String str5 = null;
        String str6 = null;
        trd trdVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = t6f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    t6f.y(parcel, parcel.readInt());
                }
                t6f.m(parcel, z3);
                return new yt5();
            case 1:
                int z4 = t6f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                rf0 rf0Var = null;
                rf0 rf0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = t6f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = t6f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = t6f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = t6f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = t6f.h(parcel, readInt);
                            break;
                        case 7:
                            rf0Var = (rf0) t6f.g(parcel, readInt, rf0.CREATOR);
                            break;
                        case '\b':
                            rf0Var2 = (rf0) t6f.g(parcel, readInt, rf0.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt);
                            break;
                    }
                }
                t6f.m(parcel, z4);
                sf0 sf0Var = new sf0();
                sf0Var.a = str;
                sf0Var.b = str13;
                sf0Var.c = str14;
                sf0Var.d = str15;
                sf0Var.e = str16;
                sf0Var.f = rf0Var;
                sf0Var.h = rf0Var2;
                return sf0Var;
            case 2:
                int z5 = t6f.z(parcel);
                boolean z6 = true;
                hof hofVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                l94[] l94VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            hofVar = (hof) t6f.g(parcel, readInt2, hof.CREATOR);
                            break;
                        case 3:
                            bArr2 = t6f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = t6f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = t6f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = t6f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = t6f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = t6f.n(parcel, readInt2);
                            break;
                        case '\t':
                            l94VarArr = (l94[]) t6f.k(parcel, readInt2, l94.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt2);
                            break;
                    }
                }
                t6f.m(parcel, z5);
                return new p6e(hofVar, bArr2, iArr, strArr, iArr2, bArr3, z6, l94VarArr);
            case 3:
                int z7 = t6f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = t6f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = t6f.h(parcel, readInt3);
                    } else if (c != 4) {
                        t6f.y(parcel, readInt3);
                    } else {
                        arrayList3 = t6f.l(parcel, readInt3, k36.CREATOR);
                    }
                }
                t6f.m(parcel, z7);
                l36 l36Var = new l36();
                l36Var.a = str12;
                l36Var.b = str17;
                l36Var.c = arrayList3;
                return l36Var;
            case 4:
                int z8 = t6f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = t6f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = t6f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        t6f.y(parcel, readInt4);
                    } else {
                        i15 = t6f.u(parcel, readInt4);
                    }
                }
                t6f.m(parcel, z8);
                return new bze(str11, i, i15);
            case 5:
                int z9 = t6f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = t6f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = t6f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = t6f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        t6f.y(parcel, readInt5);
                    } else {
                        str18 = t6f.h(parcel, readInt5);
                    }
                }
                t6f.m(parcel, z9);
                return new kie(i14, str10, str18, bArr4);
            case 6:
                int z10 = t6f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = t6f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        t6f.y(parcel, readInt6);
                    } else {
                        d2 = t6f.q(parcel, readInt6);
                    }
                }
                t6f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = t6f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    t6f.y(parcel, parcel.readInt());
                }
                t6f.m(parcel, z11);
                return new zt5();
            case 8:
                int z12 = t6f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        t6f.y(parcel, readInt7);
                    } else {
                        str9 = t6f.h(parcel, readInt7);
                    }
                }
                t6f.m(parcel, z12);
                return new ube(str9);
            case 9:
                int z13 = t6f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = t6f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = t6f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = t6f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        t6f.y(parcel, readInt8);
                    } else {
                        str20 = t6f.h(parcel, readInt8);
                    }
                }
                t6f.m(parcel, z13);
                vf0 vf0Var = new vf0();
                vf0Var.a = i13;
                vf0Var.b = str8;
                vf0Var.c = str19;
                vf0Var.d = str20;
                return vf0Var;
            case 10:
                int z14 = t6f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = t6f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = t6f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = t6f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        t6f.y(parcel, readInt9);
                    } else {
                        i16 = t6f.u(parcel, readInt9);
                    }
                }
                t6f.m(parcel, z14);
                ie1 ie1Var = new ie1();
                ie1Var.a = arrayList2;
                ie1Var.b = z15;
                ie1Var.c = z2;
                ie1Var.d = i16;
                return ie1Var;
            case 11:
                int z16 = t6f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        t6f.y(parcel, readInt10);
                    } else {
                        i12 = t6f.u(parcel, readInt10);
                    }
                }
                t6f.m(parcel, z16);
                return new wbe(i12);
            case 12:
                int z17 = t6f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = t6f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        t6f.y(parcel, readInt11);
                    } else {
                        bArr6 = t6f.b(parcel, readInt11);
                    }
                }
                t6f.m(parcel, z17);
                return new zbe(bArr5 == null ? null : sne.o(bArr5.length, bArr5), bArr6 != null ? sne.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = t6f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = t6f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = t6f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = t6f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        t6f.y(parcel, readInt12);
                    } else {
                        z19 = t6f.n(parcel, readInt12);
                    }
                }
                t6f.m(parcel, z18);
                return new cme(i11, str7, str21, z19);
            case 14:
                int z20 = t6f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = t6f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        t6f.y(parcel, readInt13);
                    } else {
                        trdVar = (trd) t6f.g(parcel, readInt13, trd.CREATOR);
                    }
                }
                t6f.m(parcel, z20);
                return new ome(i10, trdVar);
            case 15:
                int z21 = t6f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = t6f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = t6f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        t6f.y(parcel, readInt14);
                    } else {
                        j = t6f.w(parcel, readInt14);
                    }
                }
                t6f.m(parcel, z21);
                return new yme(j, str6, str22);
            case 16:
                int z22 = t6f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = t6f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        t6f.y(parcel, readInt15);
                    } else {
                        str5 = t6f.h(parcel, readInt15);
                    }
                }
                t6f.m(parcel, z22);
                return new mne(i9, str5);
            case 17:
                int z23 = t6f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = t6f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        t6f.y(parcel, readInt16);
                    } else {
                        n2eVar = (n2e) t6f.g(parcel, readInt16, n2e.CREATOR);
                    }
                }
                t6f.m(parcel, z23);
                return new yne(i8, n2eVar);
            case 18:
                int z24 = t6f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        t6f.y(parcel, readInt17);
                    } else {
                        i7 = t6f.u(parcel, readInt17);
                    }
                }
                t6f.m(parcel, z24);
                return new woe(i7);
            case 19:
                int z25 = t6f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        h5fVarArr = (h5f[]) t6f.k(parcel, readInt18, h5f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = t6f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = t6f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        t6f.y(parcel, readInt18);
                    } else {
                        account = (Account) t6f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                t6f.m(parcel, z25);
                return new yie(h5fVarArr, str23, z, account);
            case 20:
                int z26 = t6f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        t6f.y(parcel, readInt19);
                    } else {
                        status = (Status) t6f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                t6f.m(parcel, z26);
                return new zie(status);
            case 21:
                int z27 = t6f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = t6f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = t6f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        t6f.y(parcel, readInt20);
                    } else {
                        i18 = t6f.u(parcel, readInt20);
                    }
                }
                t6f.m(parcel, z27);
                return new qq5(i6, i17, i18);
            case 22:
                int z28 = t6f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        t6f.y(parcel, readInt21);
                    } else {
                        str4 = t6f.h(parcel, readInt21);
                    }
                }
                t6f.m(parcel, z28);
                return new bp6(str4);
            case 23:
                int z29 = t6f.z(parcel);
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
                            str24 = t6f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = t6f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = t6f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = t6f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = t6f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = t6f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = t6f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = t6f.c(parcel, readInt22);
                            break;
                        default:
                            t6f.y(parcel, readInt22);
                            break;
                    }
                }
                t6f.m(parcel, z29);
                return new l94(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = t6f.z(parcel);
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
                            str3 = t6f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = t6f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = t6f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = t6f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = t6f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = t6f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = t6f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = t6f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = t6f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = t6f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = t6f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = t6f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = t6f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = t6f.h(parcel, readInt23);
                            break;
                        default:
                            t6f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                t6f.m(parcel, z30);
                uf0 uf0Var = new uf0();
                uf0Var.a = str3;
                uf0Var.b = str26;
                uf0Var.c = str27;
                uf0Var.d = str28;
                uf0Var.e = str29;
                uf0Var.f = str30;
                uf0Var.h = str31;
                uf0Var.n = str32;
                uf0Var.r = str33;
                uf0Var.s = str34;
                uf0Var.w = str35;
                uf0Var.x = str36;
                uf0Var.y = str37;
                uf0Var.E = str25;
                return uf0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = t6f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = t6f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = t6f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        t6f.y(parcel, readInt24);
                    } else {
                        bArr = t6f.b(parcel, readInt24);
                    }
                }
                t6f.m(parcel, z31);
                return new upe(i5, i19, bArr);
            case 27:
                int z32 = t6f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = t6f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        t6f.y(parcel, readInt25);
                    } else {
                        i20 = t6f.u(parcel, readInt25);
                    }
                }
                t6f.m(parcel, z32);
                return new gqe(i4, i20);
            case 28:
                int z33 = t6f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = t6f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = t6f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        t6f.y(parcel, readInt26);
                    } else {
                        arrayList = t6f.l(parcel, readInt26, yme.CREATOR);
                    }
                }
                t6f.m(parcel, z33);
                return new yqe(i3, j, arrayList);
            default:
                int z34 = t6f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = t6f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = t6f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = t6f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        t6f.y(parcel, readInt27);
                    } else {
                        i2 = t6f.u(parcel, readInt27);
                    }
                }
                t6f.m(parcel, z34);
                return new fpe(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new yt5[i];
            case 1:
                return new sf0[i];
            case 2:
                return new p6e[i];
            case 3:
                return new l36[i];
            case 4:
                return new bze[i];
            case 5:
                return new kie[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new zt5[i];
            case 8:
                return new ube[i];
            case 9:
                return new vf0[i];
            case 10:
                return new ie1[i];
            case 11:
                return new wbe[i];
            case 12:
                return new zbe[i];
            case 13:
                return new cme[i];
            case 14:
                return new ome[i];
            case 15:
                return new yme[i];
            case 16:
                return new mne[i];
            case 17:
                return new yne[i];
            case 18:
                return new woe[i];
            case 19:
                return new yie[i];
            case 20:
                return new zie[i];
            case 21:
                return new qq5[i];
            case 22:
                return new bp6[i];
            case 23:
                return new l94[i];
            case 24:
                return new uf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new upe[i];
            case 27:
                return new gqe[i];
            case 28:
                return new yqe[i];
            default:
                return new fpe[i];
        }
    }
}
