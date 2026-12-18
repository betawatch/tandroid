// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class roe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ roe(byte b) {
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
        gif[] gifVarArr = null;
        kfe kfeVar = null;
        String str5 = null;
        String str6 = null;
        q4e q4eVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = gkf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z3);
                return new w06();
            case 1:
                int z4 = gkf.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                ig0 ig0Var = null;
                ig0 ig0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = gkf.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = gkf.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = gkf.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = gkf.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = gkf.h(parcel, readInt);
                            break;
                        case 7:
                            ig0Var = (ig0) gkf.g(parcel, readInt, ig0.CREATOR);
                            break;
                        case '\b':
                            ig0Var2 = (ig0) gkf.g(parcel, readInt, ig0.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt);
                            break;
                    }
                }
                gkf.m(parcel, z4);
                jg0 jg0Var = new jg0();
                jg0Var.a = str;
                jg0Var.b = str13;
                jg0Var.c = str14;
                jg0Var.d = str15;
                jg0Var.e = str16;
                jg0Var.f = ig0Var;
                jg0Var.h = ig0Var2;
                return jg0Var;
            case 2:
                int z5 = gkf.z(parcel);
                boolean z6 = true;
                f1g f1gVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                kd4[] kd4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            f1gVar = (f1g) gkf.g(parcel, readInt2, f1g.CREATOR);
                            break;
                        case 3:
                            bArr2 = gkf.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = gkf.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = gkf.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = gkf.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = gkf.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = gkf.n(parcel, readInt2);
                            break;
                        case '\t':
                            kd4VarArr = (kd4[]) gkf.k(parcel, readInt2, kd4.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt2);
                            break;
                    }
                }
                gkf.m(parcel, z5);
                return new nje(f1gVar, bArr2, iArr, strArr, iArr2, bArr3, z6, kd4VarArr);
            case 3:
                int z7 = gkf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = gkf.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = gkf.h(parcel, readInt3);
                    } else if (c != 4) {
                        gkf.y(parcel, readInt3);
                    } else {
                        arrayList3 = gkf.l(parcel, readInt3, ta6.CREATOR);
                    }
                }
                gkf.m(parcel, z7);
                ua6 ua6Var = new ua6();
                ua6Var.a = str12;
                ua6Var.b = str17;
                ua6Var.c = arrayList3;
                return ua6Var;
            case 4:
                int z8 = gkf.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = gkf.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = gkf.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        gkf.y(parcel, readInt4);
                    } else {
                        i15 = gkf.u(parcel, readInt4);
                    }
                }
                gkf.m(parcel, z8);
                return new acf(str11, i, i15);
            case 5:
                int z9 = gkf.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = gkf.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = gkf.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = gkf.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        gkf.y(parcel, readInt5);
                    } else {
                        str18 = gkf.h(parcel, readInt5);
                    }
                }
                gkf.m(parcel, z9);
                return new jve(i14, str10, str18, bArr4);
            case 6:
                int z10 = gkf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = gkf.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        gkf.y(parcel, readInt6);
                    } else {
                        d2 = gkf.q(parcel, readInt6);
                    }
                }
                gkf.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = gkf.z(parcel);
                while (parcel.dataPosition() < z11) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z11);
                return new x06();
            case 8:
                int z12 = gkf.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        gkf.y(parcel, readInt7);
                    } else {
                        str9 = gkf.h(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z12);
                return new soe(str9);
            case 9:
                int z13 = gkf.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = gkf.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = gkf.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = gkf.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        gkf.y(parcel, readInt8);
                    } else {
                        str20 = gkf.h(parcel, readInt8);
                    }
                }
                gkf.m(parcel, z13);
                mg0 mg0Var = new mg0();
                mg0Var.a = i13;
                mg0Var.b = str8;
                mg0Var.c = str19;
                mg0Var.d = str20;
                return mg0Var;
            case 10:
                int z14 = gkf.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = gkf.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = gkf.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = gkf.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        gkf.y(parcel, readInt9);
                    } else {
                        i16 = gkf.u(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z14);
                hf1 hf1Var = new hf1();
                hf1Var.a = arrayList2;
                hf1Var.b = z15;
                hf1Var.c = z2;
                hf1Var.d = i16;
                return hf1Var;
            case 11:
                int z16 = gkf.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        gkf.y(parcel, readInt10);
                    } else {
                        i12 = gkf.u(parcel, readInt10);
                    }
                }
                gkf.m(parcel, z16);
                return new uoe(i12);
            case 12:
                int z17 = gkf.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = gkf.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        gkf.y(parcel, readInt11);
                    } else {
                        bArr6 = gkf.b(parcel, readInt11);
                    }
                }
                gkf.m(parcel, z17);
                return new xoe(bArr5 == null ? null : q0f.o(bArr5.length, bArr5), bArr6 != null ? q0f.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = gkf.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = gkf.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = gkf.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = gkf.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        gkf.y(parcel, readInt12);
                    } else {
                        z19 = gkf.n(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z18);
                return new aze(i11, str7, str21, z19);
            case 14:
                int z20 = gkf.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = gkf.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        gkf.y(parcel, readInt13);
                    } else {
                        q4eVar = (q4e) gkf.g(parcel, readInt13, q4e.CREATOR);
                    }
                }
                gkf.m(parcel, z20);
                return new mze(i10, q4eVar);
            case 15:
                int z21 = gkf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = gkf.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = gkf.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        gkf.y(parcel, readInt14);
                    } else {
                        j = gkf.w(parcel, readInt14);
                    }
                }
                gkf.m(parcel, z21);
                return new wze(j, str6, str22);
            case 16:
                int z22 = gkf.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = gkf.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        gkf.y(parcel, readInt15);
                    } else {
                        str5 = gkf.h(parcel, readInt15);
                    }
                }
                gkf.m(parcel, z22);
                return new k0f(i9, str5);
            case 17:
                int z23 = gkf.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = gkf.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        gkf.y(parcel, readInt16);
                    } else {
                        kfeVar = (kfe) gkf.g(parcel, readInt16, kfe.CREATOR);
                    }
                }
                gkf.m(parcel, z23);
                return new w0f(i8, kfeVar);
            case 18:
                int z24 = gkf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        gkf.y(parcel, readInt17);
                    } else {
                        i7 = gkf.u(parcel, readInt17);
                    }
                }
                gkf.m(parcel, z24);
                return new u1f(i7);
            case 19:
                int z25 = gkf.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        gifVarArr = (gif[]) gkf.k(parcel, readInt18, gif.CREATOR);
                    } else if (c13 == 2) {
                        str23 = gkf.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = gkf.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        gkf.y(parcel, readInt18);
                    } else {
                        account = (Account) gkf.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                gkf.m(parcel, z25);
                return new xve(gifVarArr, str23, z, account);
            case 20:
                int z26 = gkf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        gkf.y(parcel, readInt19);
                    } else {
                        status = (Status) gkf.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                gkf.m(parcel, z26);
                return new yve(status);
            case 21:
                int z27 = gkf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = gkf.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = gkf.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        gkf.y(parcel, readInt20);
                    } else {
                        i18 = gkf.u(parcel, readInt20);
                    }
                }
                gkf.m(parcel, z27);
                return new ox5(i6, i17, i18);
            case 22:
                int z28 = gkf.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        gkf.y(parcel, readInt21);
                    } else {
                        str4 = gkf.h(parcel, readInt21);
                    }
                }
                gkf.m(parcel, z28);
                return new ax6(str4);
            case 23:
                int z29 = gkf.z(parcel);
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
                            str24 = gkf.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = gkf.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = gkf.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = gkf.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = gkf.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = gkf.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = gkf.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = gkf.c(parcel, readInt22);
                            break;
                        default:
                            gkf.y(parcel, readInt22);
                            break;
                    }
                }
                gkf.m(parcel, z29);
                return new kd4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = gkf.z(parcel);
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
                            str3 = gkf.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = gkf.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = gkf.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = gkf.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = gkf.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = gkf.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = gkf.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = gkf.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = gkf.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = gkf.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = gkf.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = gkf.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = gkf.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = gkf.h(parcel, readInt23);
                            break;
                        default:
                            gkf.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                gkf.m(parcel, z30);
                lg0 lg0Var = new lg0();
                lg0Var.a = str3;
                lg0Var.b = str26;
                lg0Var.c = str27;
                lg0Var.d = str28;
                lg0Var.e = str29;
                lg0Var.f = str30;
                lg0Var.h = str31;
                lg0Var.n = str32;
                lg0Var.r = str33;
                lg0Var.s = str34;
                lg0Var.w = str35;
                lg0Var.x = str36;
                lg0Var.y = str37;
                lg0Var.H = str25;
                return lg0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = gkf.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = gkf.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = gkf.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        gkf.y(parcel, readInt24);
                    } else {
                        bArr = gkf.b(parcel, readInt24);
                    }
                }
                gkf.m(parcel, z31);
                return new t2f(i5, i19, bArr);
            case 27:
                int z32 = gkf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = gkf.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        gkf.y(parcel, readInt25);
                    } else {
                        i20 = gkf.u(parcel, readInt25);
                    }
                }
                gkf.m(parcel, z32);
                return new f3f(i4, i20);
            case 28:
                int z33 = gkf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = gkf.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = gkf.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        gkf.y(parcel, readInt26);
                    } else {
                        arrayList = gkf.l(parcel, readInt26, wze.CREATOR);
                    }
                }
                gkf.m(parcel, z33);
                return new x3f(i3, j, arrayList);
            default:
                int z34 = gkf.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = gkf.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = gkf.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = gkf.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        gkf.y(parcel, readInt27);
                    } else {
                        i2 = gkf.u(parcel, readInt27);
                    }
                }
                gkf.m(parcel, z34);
                return new d2f(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w06[i];
            case 1:
                return new jg0[i];
            case 2:
                return new nje[i];
            case 3:
                return new ua6[i];
            case 4:
                return new acf[i];
            case 5:
                return new jve[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new x06[i];
            case 8:
                return new soe[i];
            case 9:
                return new mg0[i];
            case 10:
                return new hf1[i];
            case 11:
                return new uoe[i];
            case 12:
                return new xoe[i];
            case 13:
                return new aze[i];
            case 14:
                return new mze[i];
            case 15:
                return new wze[i];
            case 16:
                return new k0f[i];
            case 17:
                return new w0f[i];
            case 18:
                return new u1f[i];
            case 19:
                return new xve[i];
            case 20:
                return new yve[i];
            case 21:
                return new ox5[i];
            case 22:
                return new ax6[i];
            case 23:
                return new kd4[i];
            case 24:
                return new lg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new t2f[i];
            case 27:
                return new f3f[i];
            case 28:
                return new x3f[i];
            default:
                return new d2f[i];
        }
    }
}
