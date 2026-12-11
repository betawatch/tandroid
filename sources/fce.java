// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fce implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fce(byte b) {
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
        s5f[] s5fVarArr = null;
        z2e z2eVar = null;
        String str5 = null;
        String str6 = null;
        fsd fsdVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = f7f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    f7f.y(parcel, parcel.readInt());
                }
                f7f.m(parcel, z3);
                return new bv5();
            case 1:
                int z4 = f7f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                wf0 wf0Var = null;
                wf0 wf0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = f7f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = f7f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = f7f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = f7f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = f7f.h(parcel, readInt);
                            break;
                        case 7:
                            wf0Var = (wf0) f7f.g(parcel, readInt, wf0.CREATOR);
                            break;
                        case '\b':
                            wf0Var2 = (wf0) f7f.g(parcel, readInt, wf0.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt);
                            break;
                    }
                }
                f7f.m(parcel, z4);
                xf0 xf0Var = new xf0();
                xf0Var.a = str;
                xf0Var.b = str13;
                xf0Var.c = str14;
                xf0Var.d = str15;
                xf0Var.e = str16;
                xf0Var.f = wf0Var;
                xf0Var.h = wf0Var2;
                return xf0Var;
            case 2:
                int z5 = f7f.z(parcel);
                boolean z6 = true;
                sof sofVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                o94[] o94VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            sofVar = (sof) f7f.g(parcel, readInt2, sof.CREATOR);
                            break;
                        case 3:
                            bArr2 = f7f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = f7f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = f7f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = f7f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = f7f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = f7f.n(parcel, readInt2);
                            break;
                        case '\t':
                            o94VarArr = (o94[]) f7f.k(parcel, readInt2, o94.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt2);
                            break;
                    }
                }
                f7f.m(parcel, z5);
                return new b7e(sofVar, bArr2, iArr, strArr, iArr2, bArr3, z6, o94VarArr);
            case 3:
                int z7 = f7f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = f7f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = f7f.h(parcel, readInt3);
                    } else if (c != 4) {
                        f7f.y(parcel, readInt3);
                    } else {
                        arrayList3 = f7f.l(parcel, readInt3, n46.CREATOR);
                    }
                }
                f7f.m(parcel, z7);
                o46 o46Var = new o46();
                o46Var.a = str12;
                o46Var.b = str17;
                o46Var.c = arrayList3;
                return o46Var;
            case 4:
                int z8 = f7f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = f7f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = f7f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        f7f.y(parcel, readInt4);
                    } else {
                        i15 = f7f.u(parcel, readInt4);
                    }
                }
                f7f.m(parcel, z8);
                return new mze(str11, i, i15);
            case 5:
                int z9 = f7f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = f7f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = f7f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = f7f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        f7f.y(parcel, readInt5);
                    } else {
                        str18 = f7f.h(parcel, readInt5);
                    }
                }
                f7f.m(parcel, z9);
                return new wie(i14, str10, str18, bArr4);
            case 6:
                int z10 = f7f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = f7f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        f7f.y(parcel, readInt6);
                    } else {
                        d2 = f7f.q(parcel, readInt6);
                    }
                }
                f7f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = f7f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    f7f.y(parcel, parcel.readInt());
                }
                f7f.m(parcel, z11);
                return new cv5();
            case 8:
                int z12 = f7f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        f7f.y(parcel, readInt7);
                    } else {
                        str9 = f7f.h(parcel, readInt7);
                    }
                }
                f7f.m(parcel, z12);
                return new gce(str9);
            case 9:
                int z13 = f7f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = f7f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = f7f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = f7f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        f7f.y(parcel, readInt8);
                    } else {
                        str20 = f7f.h(parcel, readInt8);
                    }
                }
                f7f.m(parcel, z13);
                ag0 ag0Var = new ag0();
                ag0Var.a = i13;
                ag0Var.b = str8;
                ag0Var.c = str19;
                ag0Var.d = str20;
                return ag0Var;
            case 10:
                int z14 = f7f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = f7f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = f7f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = f7f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        f7f.y(parcel, readInt9);
                    } else {
                        i16 = f7f.u(parcel, readInt9);
                    }
                }
                f7f.m(parcel, z14);
                me1 me1Var = new me1();
                me1Var.a = arrayList2;
                me1Var.b = z15;
                me1Var.c = z2;
                me1Var.d = i16;
                return me1Var;
            case 11:
                int z16 = f7f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        f7f.y(parcel, readInt10);
                    } else {
                        i12 = f7f.u(parcel, readInt10);
                    }
                }
                f7f.m(parcel, z16);
                return new ice(i12);
            case 12:
                int z17 = f7f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = f7f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        f7f.y(parcel, readInt11);
                    } else {
                        bArr6 = f7f.b(parcel, readInt11);
                    }
                }
                f7f.m(parcel, z17);
                return new lce(bArr5 == null ? null : doe.o(bArr5.length, bArr5), bArr6 != null ? doe.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = f7f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = f7f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = f7f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = f7f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        f7f.y(parcel, readInt12);
                    } else {
                        z19 = f7f.n(parcel, readInt12);
                    }
                }
                f7f.m(parcel, z18);
                return new nme(i11, str7, str21, z19);
            case 14:
                int z20 = f7f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = f7f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        f7f.y(parcel, readInt13);
                    } else {
                        fsdVar = (fsd) f7f.g(parcel, readInt13, fsd.CREATOR);
                    }
                }
                f7f.m(parcel, z20);
                return new zme(i10, fsdVar);
            case 15:
                int z21 = f7f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = f7f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = f7f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        f7f.y(parcel, readInt14);
                    } else {
                        j = f7f.w(parcel, readInt14);
                    }
                }
                f7f.m(parcel, z21);
                return new jne(j, str6, str22);
            case 16:
                int z22 = f7f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = f7f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        f7f.y(parcel, readInt15);
                    } else {
                        str5 = f7f.h(parcel, readInt15);
                    }
                }
                f7f.m(parcel, z22);
                return new xne(i9, str5);
            case 17:
                int z23 = f7f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = f7f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        f7f.y(parcel, readInt16);
                    } else {
                        z2eVar = (z2e) f7f.g(parcel, readInt16, z2e.CREATOR);
                    }
                }
                f7f.m(parcel, z23);
                return new joe(i8, z2eVar);
            case 18:
                int z24 = f7f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        f7f.y(parcel, readInt17);
                    } else {
                        i7 = f7f.u(parcel, readInt17);
                    }
                }
                f7f.m(parcel, z24);
                return new hpe(i7);
            case 19:
                int z25 = f7f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        s5fVarArr = (s5f[]) f7f.k(parcel, readInt18, s5f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = f7f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = f7f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        f7f.y(parcel, readInt18);
                    } else {
                        account = (Account) f7f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                f7f.m(parcel, z25);
                return new kje(s5fVarArr, str23, z, account);
            case 20:
                int z26 = f7f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        f7f.y(parcel, readInt19);
                    } else {
                        status = (Status) f7f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                f7f.m(parcel, z26);
                return new lje(status);
            case 21:
                int z27 = f7f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = f7f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = f7f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        f7f.y(parcel, readInt20);
                    } else {
                        i18 = f7f.u(parcel, readInt20);
                    }
                }
                f7f.m(parcel, z27);
                return new tr5(i6, i17, i18);
            case 22:
                int z28 = f7f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        f7f.y(parcel, readInt21);
                    } else {
                        str4 = f7f.h(parcel, readInt21);
                    }
                }
                f7f.m(parcel, z28);
                return new hq6(str4);
            case 23:
                int z29 = f7f.z(parcel);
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
                            str24 = f7f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = f7f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = f7f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = f7f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = f7f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = f7f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = f7f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = f7f.c(parcel, readInt22);
                            break;
                        default:
                            f7f.y(parcel, readInt22);
                            break;
                    }
                }
                f7f.m(parcel, z29);
                return new o94(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = f7f.z(parcel);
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
                            str3 = f7f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = f7f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = f7f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = f7f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = f7f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = f7f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = f7f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = f7f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = f7f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = f7f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = f7f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = f7f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = f7f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = f7f.h(parcel, readInt23);
                            break;
                        default:
                            f7f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                f7f.m(parcel, z30);
                zf0 zf0Var = new zf0();
                zf0Var.a = str3;
                zf0Var.b = str26;
                zf0Var.c = str27;
                zf0Var.d = str28;
                zf0Var.e = str29;
                zf0Var.f = str30;
                zf0Var.h = str31;
                zf0Var.n = str32;
                zf0Var.r = str33;
                zf0Var.s = str34;
                zf0Var.w = str35;
                zf0Var.x = str36;
                zf0Var.y = str37;
                zf0Var.E = str25;
                return zf0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = f7f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = f7f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = f7f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        f7f.y(parcel, readInt24);
                    } else {
                        bArr = f7f.b(parcel, readInt24);
                    }
                }
                f7f.m(parcel, z31);
                return new fqe(i5, i19, bArr);
            case 27:
                int z32 = f7f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = f7f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        f7f.y(parcel, readInt25);
                    } else {
                        i20 = f7f.u(parcel, readInt25);
                    }
                }
                f7f.m(parcel, z32);
                return new rqe(i4, i20);
            case 28:
                int z33 = f7f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = f7f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = f7f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        f7f.y(parcel, readInt26);
                    } else {
                        arrayList = f7f.l(parcel, readInt26, jne.CREATOR);
                    }
                }
                f7f.m(parcel, z33);
                return new jre(i3, j, arrayList);
            default:
                int z34 = f7f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = f7f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = f7f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = f7f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        f7f.y(parcel, readInt27);
                    } else {
                        i2 = f7f.u(parcel, readInt27);
                    }
                }
                f7f.m(parcel, z34);
                return new qpe(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new bv5[i];
            case 1:
                return new xf0[i];
            case 2:
                return new b7e[i];
            case 3:
                return new o46[i];
            case 4:
                return new mze[i];
            case 5:
                return new wie[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new cv5[i];
            case 8:
                return new gce[i];
            case 9:
                return new ag0[i];
            case 10:
                return new me1[i];
            case 11:
                return new ice[i];
            case 12:
                return new lce[i];
            case 13:
                return new nme[i];
            case 14:
                return new zme[i];
            case 15:
                return new jne[i];
            case 16:
                return new xne[i];
            case 17:
                return new joe[i];
            case 18:
                return new hpe[i];
            case 19:
                return new kje[i];
            case 20:
                return new lje[i];
            case 21:
                return new tr5[i];
            case 22:
                return new hq6[i];
            case 23:
                return new o94[i];
            case 24:
                return new zf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new fqe[i];
            case 27:
                return new rqe[i];
            case 28:
                return new jre[i];
            default:
                return new qpe[i];
        }
    }
}
