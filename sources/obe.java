// default package

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class obe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ obe(byte b) {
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
        d5f[] d5fVarArr = null;
        i2e i2eVar = null;
        String str5 = null;
        String str6 = null;
        ord ordVar = null;
        String str7 = null;
        ArrayList arrayList2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        switch (this.a) {
            case 0:
                int z3 = p6f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    p6f.y(parcel, parcel.readInt());
                }
                p6f.m(parcel, z3);
                return new rt5();
            case 1:
                int z4 = p6f.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                mf0 mf0Var = null;
                mf0 mf0Var2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            str = p6f.h(parcel, readInt);
                            break;
                        case 3:
                            str13 = p6f.h(parcel, readInt);
                            break;
                        case 4:
                            str14 = p6f.h(parcel, readInt);
                            break;
                        case 5:
                            str15 = p6f.h(parcel, readInt);
                            break;
                        case 6:
                            str16 = p6f.h(parcel, readInt);
                            break;
                        case 7:
                            mf0Var = (mf0) p6f.g(parcel, readInt, mf0.CREATOR);
                            break;
                        case '\b':
                            mf0Var2 = (mf0) p6f.g(parcel, readInt, mf0.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt);
                            break;
                    }
                }
                p6f.m(parcel, z4);
                nf0 nf0Var = new nf0();
                nf0Var.a = str;
                nf0Var.b = str13;
                nf0Var.c = str14;
                nf0Var.d = str15;
                nf0Var.e = str16;
                nf0Var.f = mf0Var;
                nf0Var.h = mf0Var2;
                return nf0Var;
            case 2:
                int z5 = p6f.z(parcel);
                boolean z6 = true;
                bof bofVar = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                h94[] h94VarArr = null;
                while (parcel.dataPosition() < z5) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            bofVar = (bof) p6f.g(parcel, readInt2, bof.CREATOR);
                            break;
                        case 3:
                            bArr2 = p6f.b(parcel, readInt2);
                            break;
                        case 4:
                            iArr = p6f.d(parcel, readInt2);
                            break;
                        case 5:
                            strArr = p6f.i(parcel, readInt2);
                            break;
                        case 6:
                            iArr2 = p6f.d(parcel, readInt2);
                            break;
                        case 7:
                            bArr3 = p6f.c(parcel, readInt2);
                            break;
                        case '\b':
                            z6 = p6f.n(parcel, readInt2);
                            break;
                        case '\t':
                            h94VarArr = (h94[]) p6f.k(parcel, readInt2, h94.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt2);
                            break;
                    }
                }
                p6f.m(parcel, z5);
                return new k6e(bofVar, bArr2, iArr, strArr, iArr2, bArr3, z6, h94VarArr);
            case 3:
                int z7 = p6f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str12 = p6f.h(parcel, readInt3);
                    } else if (c == 3) {
                        str17 = p6f.h(parcel, readInt3);
                    } else if (c != 4) {
                        p6f.y(parcel, readInt3);
                    } else {
                        arrayList3 = p6f.l(parcel, readInt3, f36.CREATOR);
                    }
                }
                p6f.m(parcel, z7);
                g36 g36Var = new g36();
                g36Var.a = str12;
                g36Var.b = str17;
                g36Var.c = arrayList3;
                return g36Var;
            case 4:
                int z8 = p6f.z(parcel);
                int i15 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 1) {
                        str11 = p6f.h(parcel, readInt4);
                    } else if (c2 == 2) {
                        i = p6f.u(parcel, readInt4);
                    } else if (c2 != 3) {
                        p6f.y(parcel, readInt4);
                    } else {
                        i15 = p6f.u(parcel, readInt4);
                    }
                }
                p6f.m(parcel, z8);
                return new xye(str11, i, i15);
            case 5:
                int z9 = p6f.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        i14 = p6f.u(parcel, readInt5);
                    } else if (c3 == 3) {
                        str10 = p6f.h(parcel, readInt5);
                    } else if (c3 == 4) {
                        bArr4 = p6f.b(parcel, readInt5);
                    } else if (c3 != 5) {
                        p6f.y(parcel, readInt5);
                    } else {
                        str18 = p6f.h(parcel, readInt5);
                    }
                }
                p6f.m(parcel, z9);
                return new fie(i14, str10, str18, bArr4);
            case 6:
                int z10 = p6f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 2) {
                        d = p6f.q(parcel, readInt6);
                    } else if (c4 != 3) {
                        p6f.y(parcel, readInt6);
                    } else {
                        d2 = p6f.q(parcel, readInt6);
                    }
                }
                p6f.m(parcel, z10);
                return new LatLng(d, d2);
            case 7:
                int z11 = p6f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    p6f.y(parcel, parcel.readInt());
                }
                p6f.m(parcel, z11);
                return new st5();
            case 8:
                int z12 = p6f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        p6f.y(parcel, readInt7);
                    } else {
                        str9 = p6f.h(parcel, readInt7);
                    }
                }
                p6f.m(parcel, z12);
                return new pbe(str9);
            case 9:
                int z13 = p6f.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i13 = p6f.u(parcel, readInt8);
                    } else if (c5 == 3) {
                        str8 = p6f.h(parcel, readInt8);
                    } else if (c5 == 4) {
                        str19 = p6f.h(parcel, readInt8);
                    } else if (c5 != 5) {
                        p6f.y(parcel, readInt8);
                    } else {
                        str20 = p6f.h(parcel, readInt8);
                    }
                }
                p6f.m(parcel, z13);
                qf0 qf0Var = new qf0();
                qf0Var.a = i13;
                qf0Var.b = str8;
                qf0Var.c = str19;
                qf0Var.d = str20;
                return qf0Var;
            case 10:
                int z14 = p6f.z(parcel);
                boolean z15 = true;
                int i16 = 0;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 1) {
                        arrayList2 = p6f.e(parcel, readInt9);
                    } else if (c6 == 2) {
                        z15 = p6f.n(parcel, readInt9);
                    } else if (c6 == 3) {
                        z2 = p6f.n(parcel, readInt9);
                    } else if (c6 != 4) {
                        p6f.y(parcel, readInt9);
                    } else {
                        i16 = p6f.u(parcel, readInt9);
                    }
                }
                p6f.m(parcel, z14);
                de1 de1Var = new de1();
                de1Var.a = arrayList2;
                de1Var.b = z15;
                de1Var.c = z2;
                de1Var.d = i16;
                return de1Var;
            case 11:
                int z16 = p6f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        p6f.y(parcel, readInt10);
                    } else {
                        i12 = p6f.u(parcel, readInt10);
                    }
                }
                p6f.m(parcel, z16);
                return new rbe(i12);
            case 12:
                int z17 = p6f.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 1) {
                        bArr5 = p6f.b(parcel, readInt11);
                    } else if (c7 != 2) {
                        p6f.y(parcel, readInt11);
                    } else {
                        bArr6 = p6f.b(parcel, readInt11);
                    }
                }
                p6f.m(parcel, z17);
                return new ube(bArr5 == null ? null : mne.o(bArr5.length, bArr5), bArr6 != null ? mne.o(bArr6.length, bArr6) : null);
            case 13:
                int z18 = p6f.z(parcel);
                boolean z19 = false;
                String str21 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        str7 = p6f.h(parcel, readInt12);
                    } else if (c8 == 3) {
                        str21 = p6f.h(parcel, readInt12);
                    } else if (c8 == 4) {
                        i11 = p6f.u(parcel, readInt12);
                    } else if (c8 != 5) {
                        p6f.y(parcel, readInt12);
                    } else {
                        z19 = p6f.n(parcel, readInt12);
                    }
                }
                p6f.m(parcel, z18);
                return new wle(i11, str7, str21, z19);
            case 14:
                int z20 = p6f.z(parcel);
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        i10 = p6f.u(parcel, readInt13);
                    } else if (c9 != 3) {
                        p6f.y(parcel, readInt13);
                    } else {
                        ordVar = (ord) p6f.g(parcel, readInt13, ord.CREATOR);
                    }
                }
                p6f.m(parcel, z20);
                return new ime(i10, ordVar);
            case 15:
                int z21 = p6f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = p6f.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str22 = p6f.h(parcel, readInt14);
                    } else if (c10 != 4) {
                        p6f.y(parcel, readInt14);
                    } else {
                        j = p6f.w(parcel, readInt14);
                    }
                }
                p6f.m(parcel, z21);
                return new sme(j, str6, str22);
            case 16:
                int z22 = p6f.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i9 = p6f.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        p6f.y(parcel, readInt15);
                    } else {
                        str5 = p6f.h(parcel, readInt15);
                    }
                }
                p6f.m(parcel, z22);
                return new gne(i9, str5);
            case 17:
                int z23 = p6f.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        i8 = p6f.u(parcel, readInt16);
                    } else if (c12 != 3) {
                        p6f.y(parcel, readInt16);
                    } else {
                        i2eVar = (i2e) p6f.g(parcel, readInt16, i2e.CREATOR);
                    }
                }
                p6f.m(parcel, z23);
                return new sne(i8, i2eVar);
            case 18:
                int z24 = p6f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 2) {
                        p6f.y(parcel, readInt17);
                    } else {
                        i7 = p6f.u(parcel, readInt17);
                    }
                }
                p6f.m(parcel, z24);
                return new qoe(i7);
            case 19:
                int z25 = p6f.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c13 = (char) readInt18;
                    if (c13 == 1) {
                        d5fVarArr = (d5f[]) p6f.k(parcel, readInt18, d5f.CREATOR);
                    } else if (c13 == 2) {
                        str23 = p6f.h(parcel, readInt18);
                    } else if (c13 == 3) {
                        z = p6f.n(parcel, readInt18);
                    } else if (c13 != 4) {
                        p6f.y(parcel, readInt18);
                    } else {
                        account = (Account) p6f.g(parcel, readInt18, Account.CREATOR);
                    }
                }
                p6f.m(parcel, z25);
                return new tie(d5fVarArr, str23, z, account);
            case 20:
                int z26 = p6f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        p6f.y(parcel, readInt19);
                    } else {
                        status = (Status) p6f.g(parcel, readInt19, Status.CREATOR);
                    }
                }
                p6f.m(parcel, z26);
                return new uie(status);
            case 21:
                int z27 = p6f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c14 = (char) readInt20;
                    if (c14 == 2) {
                        i6 = p6f.u(parcel, readInt20);
                    } else if (c14 == 3) {
                        i17 = p6f.u(parcel, readInt20);
                    } else if (c14 != 4) {
                        p6f.y(parcel, readInt20);
                    } else {
                        i18 = p6f.u(parcel, readInt20);
                    }
                }
                p6f.m(parcel, z27);
                return new jq5(i6, i17, i18);
            case 22:
                int z28 = p6f.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        p6f.y(parcel, readInt21);
                    } else {
                        str4 = p6f.h(parcel, readInt21);
                    }
                }
                p6f.m(parcel, z28);
                return new vo6(str4);
            case 23:
                int z29 = p6f.z(parcel);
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
                            str24 = p6f.h(parcel, readInt22);
                            break;
                        case 3:
                            bArr7 = p6f.b(parcel, readInt22);
                            break;
                        case 4:
                            bArr8 = p6f.c(parcel, readInt22);
                            break;
                        case 5:
                            bArr9 = p6f.c(parcel, readInt22);
                            break;
                        case 6:
                            bArr10 = p6f.c(parcel, readInt22);
                            break;
                        case 7:
                            bArr11 = p6f.c(parcel, readInt22);
                            break;
                        case '\b':
                            iArr3 = p6f.d(parcel, readInt22);
                            break;
                        case '\t':
                            bArr12 = p6f.c(parcel, readInt22);
                            break;
                        default:
                            p6f.y(parcel, readInt22);
                            break;
                    }
                }
                p6f.m(parcel, z29);
                return new h94(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case 24:
                int z30 = p6f.z(parcel);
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
                            str3 = p6f.h(parcel, readInt23);
                            break;
                        case 3:
                            str26 = p6f.h(parcel, readInt23);
                            break;
                        case 4:
                            str27 = p6f.h(parcel, readInt23);
                            break;
                        case 5:
                            str28 = p6f.h(parcel, readInt23);
                            break;
                        case 6:
                            str29 = p6f.h(parcel, readInt23);
                            break;
                        case 7:
                            str30 = p6f.h(parcel, readInt23);
                            break;
                        case '\b':
                            str31 = p6f.h(parcel, readInt23);
                            break;
                        case '\t':
                            str32 = p6f.h(parcel, readInt23);
                            break;
                        case '\n':
                            str33 = p6f.h(parcel, readInt23);
                            break;
                        case 11:
                            str34 = p6f.h(parcel, readInt23);
                            break;
                        case '\f':
                            str35 = p6f.h(parcel, readInt23);
                            break;
                        case '\r':
                            str36 = p6f.h(parcel, readInt23);
                            break;
                        case 14:
                            str37 = p6f.h(parcel, readInt23);
                            continue;
                        case 15:
                            str25 = p6f.h(parcel, readInt23);
                            break;
                        default:
                            p6f.y(parcel, readInt23);
                            break;
                    }
                    str37 = str38;
                }
                p6f.m(parcel, z30);
                pf0 pf0Var = new pf0();
                pf0Var.a = str3;
                pf0Var.b = str26;
                pf0Var.c = str27;
                pf0Var.d = str28;
                pf0Var.e = str29;
                pf0Var.f = str30;
                pf0Var.h = str31;
                pf0Var.n = str32;
                pf0Var.r = str33;
                pf0Var.s = str34;
                pf0Var.w = str35;
                pf0Var.x = str36;
                pf0Var.y = str37;
                pf0Var.E = str25;
                return pf0Var;
            case 25:
                return new BinderWrapper(parcel);
            case 26:
                int z31 = p6f.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c15 = (char) readInt24;
                    if (c15 == 1) {
                        i5 = p6f.u(parcel, readInt24);
                    } else if (c15 == 2) {
                        i19 = p6f.u(parcel, readInt24);
                    } else if (c15 != 3) {
                        p6f.y(parcel, readInt24);
                    } else {
                        bArr = p6f.b(parcel, readInt24);
                    }
                }
                p6f.m(parcel, z31);
                return new ppe(i5, i19, bArr);
            case 27:
                int z32 = p6f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    char c16 = (char) readInt25;
                    if (c16 == 2) {
                        i4 = p6f.u(parcel, readInt25);
                    } else if (c16 != 3) {
                        p6f.y(parcel, readInt25);
                    } else {
                        i20 = p6f.u(parcel, readInt25);
                    }
                }
                p6f.m(parcel, z32);
                return new bqe(i4, i20);
            case 28:
                int z33 = p6f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 2) {
                        i3 = p6f.u(parcel, readInt26);
                    } else if (c17 == 3) {
                        j = p6f.w(parcel, readInt26);
                    } else if (c17 != 4) {
                        p6f.y(parcel, readInt26);
                    } else {
                        arrayList = p6f.l(parcel, readInt26, sme.CREATOR);
                    }
                }
                p6f.m(parcel, z33);
                return new tqe(i3, j, arrayList);
            default:
                int z34 = p6f.z(parcel);
                float f = 0.0f;
                String str39 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        str39 = p6f.h(parcel, readInt27);
                    } else if (c18 == 3) {
                        f = p6f.r(parcel, readInt27);
                    } else if (c18 == 4) {
                        str2 = p6f.h(parcel, readInt27);
                    } else if (c18 != 5) {
                        p6f.y(parcel, readInt27);
                    } else {
                        i2 = p6f.u(parcel, readInt27);
                    }
                }
                p6f.m(parcel, z34);
                return new zoe(f, i2, str2, str39);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new rt5[i];
            case 1:
                return new nf0[i];
            case 2:
                return new k6e[i];
            case 3:
                return new g36[i];
            case 4:
                return new xye[i];
            case 5:
                return new fie[i];
            case 6:
                return new LatLng[i];
            case 7:
                return new st5[i];
            case 8:
                return new pbe[i];
            case 9:
                return new qf0[i];
            case 10:
                return new de1[i];
            case 11:
                return new rbe[i];
            case 12:
                return new ube[i];
            case 13:
                return new wle[i];
            case 14:
                return new ime[i];
            case 15:
                return new sme[i];
            case 16:
                return new gne[i];
            case 17:
                return new sne[i];
            case 18:
                return new qoe[i];
            case 19:
                return new tie[i];
            case 20:
                return new uie[i];
            case 21:
                return new jq5[i];
            case 22:
                return new vo6[i];
            case 23:
                return new h94[i];
            case 24:
                return new pf0[i];
            case 25:
                return new BinderWrapper[i];
            case 26:
                return new ppe[i];
            case 27:
                return new bqe[i];
            case 28:
                return new tqe[i];
            default:
                return new zoe[i];
        }
    }
}
