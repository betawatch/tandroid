// default package

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.FullWallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class s7f implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ s7f(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        double d = 0.0d;
        int i = -1;
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        byte b = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z2 = false;
        int i11 = 0;
        switch (this.a) {
            case 0:
                int z3 = gkf.z(parcel);
                float f = 0.5f;
                float f2 = 1.0f;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                LatLng latLng = null;
                String str = null;
                String str2 = null;
                IBinder iBinder = null;
                float f3 = 0.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                float f6 = 0.0f;
                float f7 = 0.0f;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            latLng = (LatLng) gkf.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = gkf.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = gkf.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = gkf.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = gkf.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = gkf.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = gkf.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = gkf.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = gkf.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = gkf.r(parcel, readInt);
                            break;
                        case '\f':
                            f = gkf.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = gkf.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = gkf.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = gkf.r(parcel, readInt);
                            break;
                        default:
                            gkf.y(parcel, readInt);
                            break;
                    }
                }
                gkf.m(parcel, z3);
                tx6 tx6Var = new tx6();
                tx6Var.e = 0.5f;
                tx6Var.f = 1.0f;
                tx6Var.n = true;
                tx6Var.r = false;
                tx6Var.s = 0.0f;
                tx6Var.w = 0.5f;
                tx6Var.x = 0.0f;
                tx6Var.y = 1.0f;
                tx6Var.a = latLng;
                tx6Var.b = str;
                tx6Var.c = str2;
                if (iBinder == null) {
                    tx6Var.d = null;
                } else {
                    tx6Var.d = new pl0(l58.T(iBinder), (byte) 0);
                }
                tx6Var.e = f3;
                tx6Var.f = f4;
                tx6Var.h = z4;
                tx6Var.n = z5;
                tx6Var.r = z6;
                tx6Var.s = f5;
                tx6Var.w = f;
                tx6Var.x = f6;
                tx6Var.y = f2;
                tx6Var.H = f7;
                return tx6Var;
            case 1:
                int z7 = gkf.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = gkf.u(parcel, readInt2);
                    } else if (c != 3) {
                        gkf.y(parcel, readInt2);
                    } else {
                        z8 = gkf.n(parcel, readInt2);
                    }
                }
                gkf.m(parcel, z7);
                return new i2f(i2, z8);
            case 2:
                int z9 = gkf.z(parcel);
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            str9 = gkf.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = gkf.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = gkf.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = gkf.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = gkf.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = gkf.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = gkf.h(parcel, readInt3);
                            break;
                        default:
                            gkf.y(parcel, readInt3);
                            break;
                    }
                }
                gkf.m(parcel, z9);
                og0 og0Var = new og0();
                og0Var.a = str9;
                og0Var.b = str3;
                og0Var.c = str4;
                og0Var.d = str5;
                og0Var.e = str6;
                og0Var.f = str7;
                og0Var.h = str8;
                return og0Var;
            case 3:
                int z10 = gkf.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = gkf.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = gkf.h(parcel, readInt4);
                            break;
                        case 4:
                            d = gkf.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = gkf.h(parcel, readInt4);
                            break;
                        case 6:
                            j = gkf.w(parcel, readInt4);
                            break;
                        case 7:
                            i = gkf.u(parcel, readInt4);
                            break;
                        default:
                            gkf.y(parcel, readInt4);
                            break;
                    }
                }
                gkf.m(parcel, z10);
                ku6 ku6Var = new ku6();
                ku6Var.a = i11;
                ku6Var.b = str11;
                ku6Var.c = d;
                ku6Var.d = str10;
                ku6Var.e = j;
                ku6Var.f = i;
                return ku6Var;
            case 4:
                int z11 = gkf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = gkf.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        gkf.y(parcel, readInt5);
                    } else {
                        bArr = gkf.b(parcel, readInt5);
                    }
                }
                gkf.m(parcel, z11);
                return new m2f(z2, bArr == null ? null : q0f.o(bArr.length, bArr));
            case 5:
                int z12 = gkf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = gkf.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        gkf.y(parcel, readInt6);
                    } else {
                        z13 = gkf.n(parcel, readInt6);
                    }
                }
                gkf.m(parcel, z12);
                aif aifVar = new aif();
                aifVar.a = i10;
                aifVar.b = z13;
                return aifVar;
            case 6:
                int z14 = gkf.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        gkf.y(parcel, readInt7);
                    } else {
                        bArr2 = gkf.b(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z14);
                return new r7f(bArr2);
            case 7:
                int z15 = gkf.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = gkf.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        gkf.y(parcel, readInt8);
                    } else {
                        f8 = gkf.s(parcel, readInt8);
                    }
                }
                gkf.m(parcel, z15);
                return new ch8(i9, f8);
            case 8:
                int z16 = gkf.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = gkf.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) gkf.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) gkf.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = gkf.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        gkf.y(parcel, readInt9);
                    } else {
                        bArr3 = gkf.b(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z16);
                r8a r8aVar = new r8a();
                r8aVar.a = str12;
                r8aVar.b = dataHolder;
                r8aVar.c = parcelFileDescriptor;
                r8aVar.d = j;
                r8aVar.e = bArr3;
                return r8aVar;
            case 9:
                int z17 = gkf.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = gkf.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        gkf.y(parcel, readInt10);
                    } else {
                        d2 = gkf.q(parcel, readInt10);
                    }
                }
                gkf.m(parcel, z17);
                ng0 ng0Var = new ng0();
                ng0Var.a = d;
                ng0Var.b = d2;
                return ng0Var;
            case 10:
                int z18 = gkf.z(parcel);
                ku6 ku6Var2 = null;
                iac iacVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = gkf.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        ku6Var2 = (ku6) gkf.g(parcel, readInt11, ku6.CREATOR);
                    } else if (c7 != 5) {
                        gkf.y(parcel, readInt11);
                    } else {
                        iacVar = (iac) gkf.g(parcel, readInt11, iac.CREATOR);
                    }
                }
                gkf.m(parcel, z18);
                ju6 ju6Var = new ju6();
                ju6Var.a = str13;
                ju6Var.b = ku6Var2;
                ju6Var.c = iacVar;
                return ju6Var;
            case 11:
                int z19 = gkf.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = gkf.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = gkf.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        gkf.y(parcel, readInt12);
                    } else {
                        str14 = gkf.h(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z19);
                return new u7f(b, b2, str14);
            case 12:
                int z20 = gkf.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = gkf.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = gkf.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = gkf.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = gkf.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        gkf.y(parcel, readInt13);
                    } else {
                        bArr8 = gkf.b(parcel, readInt13);
                    }
                }
                gkf.m(parcel, z20);
                return new u60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = gkf.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = gkf.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = gkf.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        gkf.y(parcel, readInt14);
                    } else {
                        str16 = gkf.h(parcel, readInt14);
                    }
                }
                gkf.m(parcel, z21);
                return new w7f(str17, str15, str16);
            case 14:
                int z22 = gkf.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = gkf.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = gkf.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = gkf.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        gkf.y(parcel, readInt15);
                    } else {
                        i13 = gkf.u(parcel, readInt15);
                    }
                }
                gkf.m(parcel, z22);
                return new rcf(i8, i12, f9, i13);
            case 15:
                int z23 = gkf.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = gkf.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        gkf.y(parcel, readInt16);
                    } else {
                        str18 = gkf.h(parcel, readInt16);
                    }
                }
                gkf.m(parcel, z23);
                qg0 qg0Var = new qg0();
                qg0Var.a = str19;
                qg0Var.b = str18;
                return qg0Var;
            case 16:
                int z24 = gkf.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = gkf.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        gkf.y(parcel, readInt17);
                    } else {
                        str20 = gkf.h(parcel, readInt17);
                    }
                }
                gkf.m(parcel, z24);
                u3c u3cVar = new u3c();
                u3cVar.a = str21;
                u3cVar.b = str20;
                return u3cVar;
            case 17:
                int z25 = gkf.z(parcel);
                lf4[] lf4VarArr = null;
                uw2 uw2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = gkf.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        lf4VarArr = (lf4[]) gkf.k(parcel, readInt18, lf4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = gkf.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        gkf.y(parcel, readInt18);
                    } else {
                        uw2Var = (uw2) gkf.g(parcel, readInt18, uw2.CREATOR);
                    }
                }
                gkf.m(parcel, z25);
                ycf ycfVar = new ycf();
                ycfVar.a = bundle;
                ycfVar.b = lf4VarArr;
                ycfVar.c = i7;
                ycfVar.d = uw2Var;
                return ycfVar;
            case 18:
                int z26 = gkf.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = gkf.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = gkf.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = gkf.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        gkf.y(parcel, readInt19);
                    } else {
                        strArr = gkf.i(parcel, readInt19);
                    }
                }
                gkf.m(parcel, z26);
                return new v60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = gkf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        gkf.y(parcel, readInt20);
                    } else {
                        z = gkf.n(parcel, readInt20);
                    }
                }
                gkf.m(parcel, z27);
                return new cdf(z);
            case 20:
                int z28 = gkf.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        gkf.y(parcel, readInt21);
                    } else {
                        bArr12 = gkf.b(parcel, readInt21);
                    }
                }
                gkf.m(parcel, z28);
                return new bif(bArr12);
            case 21:
                int z29 = gkf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = gkf.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        gkf.y(parcel, readInt22);
                    } else {
                        str22 = gkf.h(parcel, readInt22);
                    }
                }
                gkf.m(parcel, z29);
                pg0 pg0Var = new pg0();
                pg0Var.a = i6;
                pg0Var.b = str22;
                return pg0Var;
            case 22:
                int z30 = gkf.z(parcel);
                String str23 = null;
                sxd sxdVar = null;
                String str24 = null;
                gvd gvdVar = null;
                gvd gvdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                s26[] s26VarArr = null;
                mi8 mi8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = gkf.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = gkf.h(parcel, readInt23);
                            break;
                        case 4:
                            sxdVar = (sxd) gkf.g(parcel, readInt23, sxd.CREATOR);
                            break;
                        case 5:
                            str24 = gkf.h(parcel, readInt23);
                            break;
                        case 6:
                            gvdVar = (gvd) gkf.g(parcel, readInt23, gvd.CREATOR);
                            break;
                        case 7:
                            gvdVar2 = (gvd) gkf.g(parcel, readInt23, gvd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = gkf.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) gkf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) gkf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            s26VarArr = (s26[]) gkf.k(parcel, readInt23, s26.CREATOR);
                            break;
                        case '\f':
                            mi8Var = (mi8) gkf.g(parcel, readInt23, mi8.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt23);
                            break;
                    }
                }
                gkf.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = sxdVar;
                fullWallet.d = str24;
                fullWallet.e = gvdVar;
                fullWallet.f = gvdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = s26VarArr;
                fullWallet.w = mi8Var;
                return fullWallet;
            case 23:
                int z31 = gkf.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = gkf.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        gkf.y(parcel, readInt24);
                    } else {
                        j2 = gkf.w(parcel, readInt24);
                    }
                }
                gkf.m(parcel, z31);
                iac iacVar2 = new iac();
                iacVar2.a = j;
                iacVar2.b = j2;
                return iacVar2;
            case 24:
                int z32 = gkf.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                z2a z2aVar = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            z2aVar = (z2a) gkf.g(parcel, readInt25, z2a.CREATOR);
                            break;
                        case 2:
                            z33 = gkf.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = gkf.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = gkf.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = gkf.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = gkf.d(parcel, readInt25);
                            break;
                        default:
                            gkf.y(parcel, readInt25);
                            break;
                    }
                }
                gkf.m(parcel, z32);
                return new uw2(z2aVar, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = gkf.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = gkf.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = gkf.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        gkf.y(parcel, readInt26);
                    } else {
                        i15 = gkf.u(parcel, readInt26);
                    }
                }
                gkf.m(parcel, z35);
                return new w60(i5, i15, str26);
            case 26:
                int z36 = gkf.z(parcel);
                r2g r2gVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = gkf.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        r2gVar = (r2g) gkf.g(parcel, readInt27, r2g.CREATOR);
                    } else if (c19 == 4) {
                        i = gkf.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        gkf.y(parcel, readInt27);
                    } else {
                        bArr13 = gkf.b(parcel, readInt27);
                    }
                }
                gkf.m(parcel, z36);
                return new gif(str27, r2gVar, i, bArr13);
            case 27:
                int z37 = gkf.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = gkf.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = gkf.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        gkf.y(parcel, readInt28);
                    } else {
                        i4 = gkf.u(parcel, readInt28);
                    }
                }
                gkf.m(parcel, z37);
                sg0 sg0Var = new sg0();
                sg0Var.a = str29;
                sg0Var.b = str28;
                sg0Var.c = i4;
                return sg0Var;
            case 28:
                int z38 = gkf.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = gkf.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = gkf.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = gkf.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        gkf.y(parcel, readInt29);
                    } else {
                        i16 = gkf.u(parcel, readInt29);
                    }
                }
                gkf.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = gkf.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = gkf.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        gkf.y(parcel, readInt30);
                    } else {
                        str30 = gkf.h(parcel, readInt30);
                    }
                }
                gkf.m(parcel, z39);
                stc stcVar = new stc();
                stcVar.a = str31;
                stcVar.b = str30;
                return stcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tx6[i];
            case 1:
                return new i2f[i];
            case 2:
                return new og0[i];
            case 3:
                return new ku6[i];
            case 4:
                return new m2f[i];
            case 5:
                return new aif[i];
            case 6:
                return new r7f[i];
            case 7:
                return new ch8[i];
            case 8:
                return new r8a[i];
            case 9:
                return new ng0[i];
            case 10:
                return new ju6[i];
            case 11:
                return new u7f[i];
            case 12:
                return new u60[i];
            case 13:
                return new w7f[i];
            case 14:
                return new rcf[i];
            case 15:
                return new qg0[i];
            case 16:
                return new u3c[i];
            case 17:
                return new ycf[i];
            case 18:
                return new v60[i];
            case 19:
                return new cdf[i];
            case 20:
                return new bif[i];
            case 21:
                return new pg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new iac[i];
            case 24:
                return new uw2[i];
            case 25:
                return new w60[i];
            case 26:
                return new gif[i];
            case 27:
                return new sg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new stc[i];
        }
    }
}
