// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cch implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ cch(byte b) {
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
        o5i[] o5iVarArr = null;
        w2h w2hVar = null;
        String str5 = null;
        String str6 = null;
        dsg dsgVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = n8i.z(parcel);
                while (parcel.dataPosition() < z3) {
                    n8i.y(parcel, parcel.readInt());
                }
                n8i.m(parcel, z3);
                return new xs5();
            case 1:
                int z4 = n8i.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                hg0 hg0Var = null;
                hg0 hg0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = n8i.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = n8i.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = n8i.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = n8i.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = n8i.h(parcel, readInt);
                            break;
                        case 7:
                            hg0Var = (hg0) n8i.g(parcel, readInt, hg0.CREATOR);
                            break;
                        case '\b':
                            hg0Var2 = (hg0) n8i.g(parcel, readInt, hg0.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt);
                            break;
                    }
                }
                n8i.m(parcel, z4);
                ig0 ig0Var = new ig0();
                ig0Var.a = str;
                ig0Var.b = str13;
                ig0Var.c = str14;
                ig0Var.d = str15;
                ig0Var.e = str16;
                ig0Var.f = hg0Var;
                ig0Var.h = hg0Var2;
                return ig0Var;
            case 2:
                int z5 = n8i.z(parcel);
                boolean z6 = true;
                koi koiVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                t84[] t84VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            koiVar = (koi) n8i.g(parcel, readInt2, koi.CREATOR);
                            break;
                        case 3:
                            bArr2 = n8i.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = n8i.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = n8i.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = n8i.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = n8i.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = n8i.n(parcel, readInt2);
                            break;
                        case '\t':
                            t84VarArr = (t84[]) n8i.k(parcel, readInt2, t84.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt2);
                            break;
                    }
                }
                n8i.m(parcel, z5);
                return new y6h(koiVar, bArr2, iArr, strArr, iArr2, bArr3, z6, t84VarArr);
            case 3:
                int z7 = n8i.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = n8i.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = n8i.h(parcel, readInt3);
                    } else if (c != 4) {
                        n8i.y(parcel, readInt3);
                    } else {
                        arrayList3 = n8i.l(parcel, readInt3, l26.CREATOR);
                    }
                }
                n8i.m(parcel, z7);
                m26 m26Var = new m26();
                m26Var.a = str12;
                m26Var.b = str17;
                m26Var.c = arrayList3;
                return m26Var;
            case 4:
                int z8 = n8i.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = n8i.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = n8i.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        n8i.y(parcel, readInt4);
                    } else {
                        i15 = n8i.u(parcel, readInt4);
                    }
                }
                n8i.m(parcel, z8);
                return new izh(str11, i, i15);
            case 5:
                int z9 = n8i.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = n8i.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = n8i.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = n8i.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        n8i.y(parcel, readInt5);
                    } else {
                        str18 = n8i.h(parcel, readInt5);
                    }
                }
                n8i.m(parcel, z9);
                return new tih(i14, str10, str18, bArr4);
            case 6:
                int z10 = n8i.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = n8i.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        n8i.y(parcel, readInt6);
                    } else {
                        d2 = n8i.q(parcel, readInt6);
                    }
                }
                n8i.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = n8i.z(parcel);
                while (parcel.dataPosition() < z11) {
                    n8i.y(parcel, parcel.readInt());
                }
                n8i.m(parcel, z11);
                return new ys5();
            case 8:
                int z12 = n8i.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        n8i.y(parcel, readInt7);
                    } else {
                        str9 = n8i.h(parcel, readInt7);
                    }
                }
                n8i.m(parcel, z12);
                return new dch(str9);
            case 9:
                int z13 = n8i.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = n8i.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = n8i.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = n8i.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        n8i.y(parcel, readInt8);
                    } else {
                        str20 = n8i.h(parcel, readInt8);
                    }
                }
                n8i.m(parcel, z13);
                lg0 lg0Var = new lg0();
                lg0Var.a = i13;
                lg0Var.b = str8;
                lg0Var.c = str19;
                lg0Var.d = str20;
                return lg0Var;
            case 10:
                int z14 = n8i.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = n8i.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = n8i.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = n8i.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        n8i.y(parcel, readInt9);
                    } else {
                        i16 = n8i.u(parcel, readInt9);
                    }
                }
                n8i.m(parcel, z14);
                ee1 ee1Var = new ee1();
                ee1Var.a = arrayList2;
                ee1Var.b = z15;
                ee1Var.c = z2;
                ee1Var.d = i16;
                return ee1Var;
            case 11:
                int z16 = n8i.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        n8i.y(parcel, readInt10);
                    } else {
                        i12 = n8i.u(parcel, readInt10);
                    }
                }
                n8i.m(parcel, z16);
                return new fch(i12);
            case 12:
                int z17 = n8i.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = n8i.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        n8i.y(parcel, readInt11);
                    } else {
                        bArr6 = n8i.b(parcel, readInt11);
                    }
                }
                n8i.m(parcel, z17);
                return new ich(bArr5 == null ? null : znh.o(bArr5.length, bArr5), bArr6 != null ? znh.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = n8i.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = n8i.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = n8i.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = n8i.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        n8i.y(parcel, readInt12);
                    } else {
                        z19 = n8i.n(parcel, readInt12);
                    }
                }
                n8i.m(parcel, z18);
                return new kmh(i11, str7, str21, z19);
            case 14:
                int z20 = n8i.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = n8i.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        n8i.y(parcel, readInt13);
                    } else {
                        dsgVar = (dsg) n8i.g(parcel, readInt13, dsg.CREATOR);
                    }
                }
                n8i.m(parcel, z20);
                return new wmh(i10, dsgVar);
            case 15:
                int z21 = n8i.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = n8i.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = n8i.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        n8i.y(parcel, readInt14);
                    } else {
                        j = n8i.w(parcel, readInt14);
                    }
                }
                n8i.m(parcel, z21);
                return new gnh(j, str6, str22);
            case 16:
                int z22 = n8i.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = n8i.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        n8i.y(parcel, readInt15);
                    } else {
                        str5 = n8i.h(parcel, readInt15);
                    }
                }
                n8i.m(parcel, z22);
                return new unh(i9, str5);
            case 17:
                int z23 = n8i.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = n8i.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        n8i.y(parcel, readInt16);
                    } else {
                        w2hVar = (w2h) n8i.g(parcel, readInt16, w2h.CREATOR);
                    }
                }
                n8i.m(parcel, z23);
                return new foh(i8, w2hVar);
            case 18:
                int z24 = n8i.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        n8i.y(parcel, readInt17);
                    } else {
                        i7 = n8i.u(parcel, readInt17);
                    }
                }
                n8i.m(parcel, z24);
                return new dph(i7);
            case 19:
                int z25 = n8i.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        o5iVarArr = (o5i[]) n8i.k(parcel, readInt18, o5i.CREATOR);
                    } else if (c13 == 2) {
                        str23 = n8i.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = n8i.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        n8i.y(parcel, readInt18);
                    } else {
                        account = (Account) n8i.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                n8i.m(parcel, z25);
                return new hjh(o5iVarArr, str23, z, account);
            case 20:
                int z26 = n8i.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        n8i.y(parcel, readInt19);
                    } else {
                        status = (Status) n8i.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                n8i.m(parcel, z26);
                return new ijh(status);
            case 21:
                int z27 = n8i.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = n8i.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = n8i.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        n8i.y(parcel, readInt20);
                    } else {
                        i18 = n8i.u(parcel, readInt20);
                    }
                }
                n8i.m(parcel, z27);
                return new sp5(i6, i17, i18);
            case 22:
                int z28 = n8i.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        n8i.y(parcel, readInt21);
                    } else {
                        str4 = n8i.h(parcel, readInt21);
                    }
                }
                n8i.m(parcel, z28);
                return new to6(str4);
            case 23:
                int z29 = n8i.z(parcel);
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
                            str24 = n8i.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = n8i.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = n8i.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = n8i.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = n8i.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = n8i.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = n8i.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = n8i.c(parcel, readInt22);
                            break;
                        default:
                            n8i.y(parcel, readInt22);
                            break;
                    }
                }
                n8i.m(parcel, z29);
                return new t84(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = n8i.z(parcel);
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
                            str3 = n8i.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = n8i.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = n8i.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = n8i.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = n8i.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = n8i.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = n8i.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = n8i.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = n8i.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = n8i.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = n8i.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = n8i.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = n8i.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = n8i.h(parcel, readInt23);
                            break;
                        default:
                            n8i.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                n8i.m(parcel, z30);
                kg0 kg0Var = new kg0();
                kg0Var.a = str3;
                kg0Var.b = str26;
                kg0Var.c = str27;
                kg0Var.d = str28;
                kg0Var.e = str29;
                kg0Var.f = str30;
                kg0Var.h = str31;
                kg0Var.n = str32;
                kg0Var.r = str33;
                kg0Var.s = str34;
                kg0Var.w = str35;
                kg0Var.x = str36;
                kg0Var.y = str37;
                kg0Var.H = str25;
                return kg0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = n8i.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = n8i.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = n8i.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        n8i.y(parcel, readInt24);
                    } else {
                        bArr = n8i.b(parcel, readInt24);
                    }
                }
                n8i.m(parcel, z31);
                return new bqh(i5, i19, bArr);
            case 27:
                int z32 = n8i.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = n8i.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        n8i.y(parcel, readInt25);
                    } else {
                        i20 = n8i.u(parcel, readInt25);
                    }
                }
                n8i.m(parcel, z32);
                return new nqh(i4, i20);
            case 28:
                int z33 = n8i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = n8i.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = n8i.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        n8i.y(parcel, readInt26);
                    } else {
                        arrayList = n8i.l(parcel, readInt26, gnh.CREATOR);
                    }
                }
                n8i.m(parcel, z33);
                return new frh(i3, j, arrayList);
            default:
                int z34 = n8i.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = n8i.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = n8i.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = n8i.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        n8i.y(parcel, readInt27);
                    } else {
                        i2 = n8i.u(parcel, readInt27);
                    }
                }
                n8i.m(parcel, z34);
                return new mph(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xs5[i];
            case 1:
                return new ig0[i];
            case 2:
                return new y6h[i];
            case 3:
                return new m26[i];
            case 4:
                return new izh[i];
            case 5:
                return new tih[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new ys5[i];
            case 8:
                return new dch[i];
            case 9:
                return new lg0[i];
            case 10:
                return new ee1[i];
            case 11:
                return new fch[i];
            case 12:
                return new ich[i];
            case 13:
                return new kmh[i];
            case 14:
                return new wmh[i];
            case 15:
                return new gnh[i];
            case 16:
                return new unh[i];
            case 17:
                return new foh[i];
            case 18:
                return new dph[i];
            case 19:
                return new hjh[i];
            case 20:
                return new ijh[i];
            case 21:
                return new sp5[i];
            case 22:
                return new to6[i];
            case 23:
                return new t84[i];
            case 24:
                return new kg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new bqh[i];
            case 27:
                return new nqh[i];
            case 28:
                return new frh[i];
            default:
                return new mph[i];
        }
    }
}
