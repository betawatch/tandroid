// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o4h implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ o4h(byte b) {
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
        ayh[] ayhVarArr = null;
        ivg ivgVar = null;
        String str5 = null;
        String str6 = null;
        nkg nkgVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = m0i.z(parcel);
                while (parcel.dataPosition() < z3) {
                    m0i.y(parcel, parcel.readInt());
                }
                m0i.m(parcel, z3);
                return new hw5();
            case 1:
                int z4 = m0i.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                ng0 ng0Var = null;
                ng0 ng0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = m0i.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = m0i.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = m0i.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = m0i.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = m0i.h(parcel, readInt);
                            break;
                        case 7:
                            ng0Var = (ng0) m0i.g(parcel, readInt, ng0.CREATOR);
                            break;
                        case '\b':
                            ng0Var2 = (ng0) m0i.g(parcel, readInt, ng0.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt);
                            break;
                    }
                }
                m0i.m(parcel, z4);
                og0 og0Var = new og0();
                og0Var.a = str;
                og0Var.b = str13;
                og0Var.c = str14;
                og0Var.d = str15;
                og0Var.e = str16;
                og0Var.f = ng0Var;
                og0Var.h = ng0Var2;
                return og0Var;
            case 2:
                int z5 = m0i.z(parcel);
                boolean z6 = true;
                zgi zgiVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                ua4[] ua4VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            zgiVar = (zgi) m0i.g(parcel, readInt2, zgi.CREATOR);
                            break;
                        case 3:
                            bArr2 = m0i.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = m0i.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = m0i.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = m0i.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = m0i.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = m0i.n(parcel, readInt2);
                            break;
                        case '\t':
                            ua4VarArr = (ua4[]) m0i.k(parcel, readInt2, ua4.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt2);
                            break;
                    }
                }
                m0i.m(parcel, z5);
                return new kzg(zgiVar, bArr2, iArr, strArr, iArr2, bArr3, z6, ua4VarArr);
            case 3:
                int z7 = m0i.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = m0i.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = m0i.h(parcel, readInt3);
                    } else if (c != 4) {
                        m0i.y(parcel, readInt3);
                    } else {
                        arrayList3 = m0i.l(parcel, readInt3, w56.CREATOR);
                    }
                }
                m0i.m(parcel, z7);
                x56 x56Var = new x56();
                x56Var.a = str12;
                x56Var.b = str17;
                x56Var.c = arrayList3;
                return x56Var;
            case 4:
                int z8 = m0i.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = m0i.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = m0i.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        m0i.y(parcel, readInt4);
                    } else {
                        i15 = m0i.u(parcel, readInt4);
                    }
                }
                m0i.m(parcel, z8);
                return new urh(str11, i, i15);
            case 5:
                int z9 = m0i.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = m0i.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = m0i.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = m0i.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        m0i.y(parcel, readInt5);
                    } else {
                        str18 = m0i.h(parcel, readInt5);
                    }
                }
                m0i.m(parcel, z9);
                return new fbh(i14, str10, str18, bArr4);
            case 6:
                int z10 = m0i.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = m0i.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        m0i.y(parcel, readInt6);
                    } else {
                        d2 = m0i.q(parcel, readInt6);
                    }
                }
                m0i.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = m0i.z(parcel);
                while (parcel.dataPosition() < z11) {
                    m0i.y(parcel, parcel.readInt());
                }
                m0i.m(parcel, z11);
                return new iw5();
            case 8:
                int z12 = m0i.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        m0i.y(parcel, readInt7);
                    } else {
                        str9 = m0i.h(parcel, readInt7);
                    }
                }
                m0i.m(parcel, z12);
                return new p4h(str9);
            case 9:
                int z13 = m0i.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = m0i.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = m0i.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = m0i.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        m0i.y(parcel, readInt8);
                    } else {
                        str20 = m0i.h(parcel, readInt8);
                    }
                }
                m0i.m(parcel, z13);
                rg0 rg0Var = new rg0();
                rg0Var.a = i13;
                rg0Var.b = str8;
                rg0Var.c = str19;
                rg0Var.d = str20;
                return rg0Var;
            case 10:
                int z14 = m0i.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = m0i.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = m0i.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = m0i.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        m0i.y(parcel, readInt9);
                    } else {
                        i16 = m0i.u(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z14);
                te1 te1Var = new te1();
                te1Var.a = arrayList2;
                te1Var.b = z15;
                te1Var.c = z2;
                te1Var.d = i16;
                return te1Var;
            case 11:
                int z16 = m0i.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        m0i.y(parcel, readInt10);
                    } else {
                        i12 = m0i.u(parcel, readInt10);
                    }
                }
                m0i.m(parcel, z16);
                return new r4h(i12);
            case 12:
                int z17 = m0i.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = m0i.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        m0i.y(parcel, readInt11);
                    } else {
                        bArr6 = m0i.b(parcel, readInt11);
                    }
                }
                m0i.m(parcel, z17);
                return new u4h(bArr5 == null ? null : lgh.o(bArr5.length, bArr5), bArr6 != null ? lgh.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = m0i.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = m0i.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = m0i.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = m0i.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        m0i.y(parcel, readInt12);
                    } else {
                        z19 = m0i.n(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z18);
                return new weh(i11, str7, str21, z19);
            case 14:
                int z20 = m0i.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = m0i.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        m0i.y(parcel, readInt13);
                    } else {
                        nkgVar = (nkg) m0i.g(parcel, readInt13, nkg.CREATOR);
                    }
                }
                m0i.m(parcel, z20);
                return new hfh(i10, nkgVar);
            case 15:
                int z21 = m0i.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = m0i.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = m0i.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        m0i.y(parcel, readInt14);
                    } else {
                        j = m0i.w(parcel, readInt14);
                    }
                }
                m0i.m(parcel, z21);
                return new rfh(j, str6, str22);
            case 16:
                int z22 = m0i.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = m0i.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        m0i.y(parcel, readInt15);
                    } else {
                        str5 = m0i.h(parcel, readInt15);
                    }
                }
                m0i.m(parcel, z22);
                return new fgh(i9, str5);
            case 17:
                int z23 = m0i.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = m0i.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        m0i.y(parcel, readInt16);
                    } else {
                        ivgVar = (ivg) m0i.g(parcel, readInt16, ivg.CREATOR);
                    }
                }
                m0i.m(parcel, z23);
                return new rgh(i8, ivgVar);
            case 18:
                int z24 = m0i.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        m0i.y(parcel, readInt17);
                    } else {
                        i7 = m0i.u(parcel, readInt17);
                    }
                }
                m0i.m(parcel, z24);
                return new phh(i7);
            case 19:
                int z25 = m0i.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        ayhVarArr = (ayh[]) m0i.k(parcel, readInt18, ayh.CREATOR);
                    } else if (c13 == 2) {
                        str23 = m0i.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = m0i.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        m0i.y(parcel, readInt18);
                    } else {
                        account = (Account) m0i.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                m0i.m(parcel, z25);
                return new tbh(ayhVarArr, str23, z, account);
            case 20:
                int z26 = m0i.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        m0i.y(parcel, readInt19);
                    } else {
                        status = (Status) m0i.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                m0i.m(parcel, z26);
                return new ubh(status);
            case 21:
                int z27 = m0i.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = m0i.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = m0i.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        m0i.y(parcel, readInt20);
                    } else {
                        i18 = m0i.u(parcel, readInt20);
                    }
                }
                m0i.m(parcel, z27);
                return new zs5(i6, i17, i18);
            case 22:
                int z28 = m0i.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        m0i.y(parcel, readInt21);
                    } else {
                        str4 = m0i.h(parcel, readInt21);
                    }
                }
                m0i.m(parcel, z28);
                return new ms6(str4);
            case 23:
                int z29 = m0i.z(parcel);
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
                            str24 = m0i.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = m0i.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = m0i.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = m0i.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = m0i.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = m0i.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = m0i.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = m0i.c(parcel, readInt22);
                            break;
                        default:
                            m0i.y(parcel, readInt22);
                            break;
                    }
                }
                m0i.m(parcel, z29);
                return new ua4(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = m0i.z(parcel);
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
                            str3 = m0i.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = m0i.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = m0i.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = m0i.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = m0i.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = m0i.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = m0i.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = m0i.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = m0i.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = m0i.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = m0i.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = m0i.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = m0i.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = m0i.h(parcel, readInt23);
                            break;
                        default:
                            m0i.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                m0i.m(parcel, z30);
                qg0 qg0Var = new qg0();
                qg0Var.a = str3;
                qg0Var.b = str26;
                qg0Var.c = str27;
                qg0Var.d = str28;
                qg0Var.e = str29;
                qg0Var.f = str30;
                qg0Var.h = str31;
                qg0Var.n = str32;
                qg0Var.r = str33;
                qg0Var.s = str34;
                qg0Var.w = str35;
                qg0Var.x = str36;
                qg0Var.y = str37;
                qg0Var.H = str25;
                return qg0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = m0i.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = m0i.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = m0i.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        m0i.y(parcel, readInt24);
                    } else {
                        bArr = m0i.b(parcel, readInt24);
                    }
                }
                m0i.m(parcel, z31);
                return new nih(i5, i19, bArr);
            case 27:
                int z32 = m0i.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = m0i.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        m0i.y(parcel, readInt25);
                    } else {
                        i20 = m0i.u(parcel, readInt25);
                    }
                }
                m0i.m(parcel, z32);
                return new zih(i4, i20);
            case 28:
                int z33 = m0i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = m0i.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = m0i.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        m0i.y(parcel, readInt26);
                    } else {
                        arrayList = m0i.l(parcel, readInt26, rfh.CREATOR);
                    }
                }
                m0i.m(parcel, z33);
                return new rjh(i3, j, arrayList);
            default:
                int z34 = m0i.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = m0i.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = m0i.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = m0i.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        m0i.y(parcel, readInt27);
                    } else {
                        i2 = m0i.u(parcel, readInt27);
                    }
                }
                m0i.m(parcel, z34);
                return new yhh(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hw5[i];
            case 1:
                return new og0[i];
            case 2:
                return new kzg[i];
            case 3:
                return new x56[i];
            case 4:
                return new urh[i];
            case 5:
                return new fbh[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new iw5[i];
            case 8:
                return new p4h[i];
            case 9:
                return new rg0[i];
            case 10:
                return new te1[i];
            case 11:
                return new r4h[i];
            case 12:
                return new u4h[i];
            case 13:
                return new weh[i];
            case 14:
                return new hfh[i];
            case 15:
                return new rfh[i];
            case 16:
                return new fgh[i];
            case 17:
                return new rgh[i];
            case 18:
                return new phh[i];
            case 19:
                return new tbh[i];
            case 20:
                return new ubh[i];
            case 21:
                return new zs5[i];
            case 22:
                return new ms6[i];
            case 23:
                return new ua4[i];
            case 24:
                return new qg0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new nih[i];
            case 27:
                return new zih[i];
            case 28:
                return new rjh[i];
            default:
                return new yhh[i];
        }
    }
}
