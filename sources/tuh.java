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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tuh implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ tuh(byte b) {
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
                int z3 = z8i.z(parcel);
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
                            latLng = (LatLng) z8i.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = z8i.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = z8i.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = z8i.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = z8i.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = z8i.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = z8i.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = z8i.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = z8i.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = z8i.r(parcel, readInt);
                            break;
                        case '\f':
                            f = z8i.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = z8i.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = z8i.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = z8i.r(parcel, readInt);
                            break;
                        default:
                            z8i.y(parcel, readInt);
                            break;
                    }
                }
                z8i.m(parcel, z3);
                en6 en6Var = new en6();
                en6Var.e = 0.5f;
                en6Var.f = 1.0f;
                en6Var.n = true;
                en6Var.r = false;
                en6Var.s = 0.0f;
                en6Var.w = 0.5f;
                en6Var.x = 0.0f;
                en6Var.y = 1.0f;
                en6Var.a = latLng;
                en6Var.b = str;
                en6Var.c = str2;
                if (iBinder == null) {
                    en6Var.d = null;
                } else {
                    en6Var.d = new pk6(xt7.T(iBinder));
                }
                en6Var.e = f3;
                en6Var.f = f4;
                en6Var.h = z4;
                en6Var.n = z5;
                en6Var.r = z6;
                en6Var.s = f5;
                en6Var.w = f;
                en6Var.x = f6;
                en6Var.y = f2;
                en6Var.H = f7;
                return en6Var;
            case 1:
                int z7 = z8i.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = z8i.u(parcel, readInt2);
                    } else if (c != 3) {
                        z8i.y(parcel, readInt2);
                    } else {
                        z8 = z8i.n(parcel, readInt2);
                    }
                }
                z8i.m(parcel, z7);
                return new kph(i2, z8);
            case 2:
                int z9 = z8i.z(parcel);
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
                            str9 = z8i.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = z8i.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = z8i.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = z8i.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = z8i.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = z8i.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = z8i.h(parcel, readInt3);
                            break;
                        default:
                            z8i.y(parcel, readInt3);
                            break;
                    }
                }
                z8i.m(parcel, z9);
                mg0 mg0Var = new mg0();
                mg0Var.a = str9;
                mg0Var.b = str3;
                mg0Var.c = str4;
                mg0Var.d = str5;
                mg0Var.e = str6;
                mg0Var.f = str7;
                mg0Var.h = str8;
                return mg0Var;
            case 3:
                int z10 = z8i.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = z8i.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = z8i.h(parcel, readInt4);
                            break;
                        case 4:
                            d = z8i.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = z8i.h(parcel, readInt4);
                            break;
                        case 6:
                            j = z8i.w(parcel, readInt4);
                            break;
                        case 7:
                            i = z8i.u(parcel, readInt4);
                            break;
                        default:
                            z8i.y(parcel, readInt4);
                            break;
                    }
                }
                z8i.m(parcel, z10);
                fk6 fk6Var = new fk6();
                fk6Var.a = i11;
                fk6Var.b = str11;
                fk6Var.c = d;
                fk6Var.d = str10;
                fk6Var.e = j;
                fk6Var.f = i;
                return fk6Var;
            case 4:
                int z11 = z8i.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = z8i.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        z8i.y(parcel, readInt5);
                    } else {
                        bArr = z8i.b(parcel, readInt5);
                    }
                }
                z8i.m(parcel, z11);
                return new nph(z2, bArr == null ? null : tnh.o(bArr.length, bArr));
            case 5:
                int z12 = z8i.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = z8i.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        z8i.y(parcel, readInt6);
                    } else {
                        z13 = z8i.n(parcel, readInt6);
                    }
                }
                z8i.m(parcel, z12);
                b5i b5iVar = new b5i();
                b5iVar.a = i10;
                b5iVar.b = z13;
                return b5iVar;
            case 6:
                int z14 = z8i.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        z8i.y(parcel, readInt7);
                    } else {
                        bArr2 = z8i.b(parcel, readInt7);
                    }
                }
                z8i.m(parcel, z14);
                return new suh(bArr2);
            case 7:
                int z15 = z8i.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = z8i.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        z8i.y(parcel, readInt8);
                    } else {
                        f8 = z8i.s(parcel, readInt8);
                    }
                }
                z8i.m(parcel, z15);
                return new y48(i9, f8);
            case 8:
                int z16 = z8i.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = z8i.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) z8i.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) z8i.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = z8i.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        z8i.y(parcel, readInt9);
                    } else {
                        bArr3 = z8i.b(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z16);
                vr9 vr9Var = new vr9();
                vr9Var.a = str12;
                vr9Var.b = dataHolder;
                vr9Var.c = parcelFileDescriptor;
                vr9Var.d = j;
                vr9Var.e = bArr3;
                return vr9Var;
            case 9:
                int z17 = z8i.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = z8i.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        z8i.y(parcel, readInt10);
                    } else {
                        d2 = z8i.q(parcel, readInt10);
                    }
                }
                z8i.m(parcel, z17);
                lg0 lg0Var = new lg0();
                lg0Var.a = d;
                lg0Var.b = d2;
                return lg0Var;
            case 10:
                int z18 = z8i.z(parcel);
                fk6 fk6Var2 = null;
                rye ryeVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = z8i.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        fk6Var2 = (fk6) z8i.g(parcel, readInt11, fk6.CREATOR);
                    } else if (c7 != 5) {
                        z8i.y(parcel, readInt11);
                    } else {
                        ryeVar = (rye) z8i.g(parcel, readInt11, rye.CREATOR);
                    }
                }
                z8i.m(parcel, z18);
                ek6 ek6Var = new ek6();
                ek6Var.a = str13;
                ek6Var.b = fk6Var2;
                ek6Var.c = ryeVar;
                return ek6Var;
            case 11:
                int z19 = z8i.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = z8i.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = z8i.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        z8i.y(parcel, readInt12);
                    } else {
                        str14 = z8i.h(parcel, readInt12);
                    }
                }
                z8i.m(parcel, z19);
                return new vuh(b, b2, str14);
            case 12:
                int z20 = z8i.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = z8i.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = z8i.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = z8i.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = z8i.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        z8i.y(parcel, readInt13);
                    } else {
                        bArr8 = z8i.b(parcel, readInt13);
                    }
                }
                z8i.m(parcel, z20);
                return new w60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = z8i.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = z8i.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = z8i.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        z8i.y(parcel, readInt14);
                    } else {
                        str16 = z8i.h(parcel, readInt14);
                    }
                }
                z8i.m(parcel, z21);
                return new xuh(str17, str15, str16);
            case 14:
                int z22 = z8i.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = z8i.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = z8i.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = z8i.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        z8i.y(parcel, readInt15);
                    } else {
                        i13 = z8i.u(parcel, readInt15);
                    }
                }
                z8i.m(parcel, z22);
                return new szh(i8, i12, f9, i13);
            case 15:
                int z23 = z8i.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = z8i.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        z8i.y(parcel, readInt16);
                    } else {
                        str18 = z8i.h(parcel, readInt16);
                    }
                }
                z8i.m(parcel, z23);
                og0 og0Var = new og0();
                og0Var.a = str19;
                og0Var.b = str18;
                return og0Var;
            case 16:
                int z24 = z8i.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = z8i.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        z8i.y(parcel, readInt17);
                    } else {
                        str20 = z8i.h(parcel, readInt17);
                    }
                }
                z8i.m(parcel, z24);
                pse pseVar = new pse();
                pseVar.a = str21;
                pseVar.b = str20;
                return pseVar;
            case 17:
                int z25 = z8i.z(parcel);
                a94[] a94VarArr = null;
                ms2 ms2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = z8i.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        a94VarArr = (a94[]) z8i.k(parcel, readInt18, a94.CREATOR);
                    } else if (c14 == 3) {
                        i7 = z8i.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        z8i.y(parcel, readInt18);
                    } else {
                        ms2Var = (ms2) z8i.g(parcel, readInt18, ms2.CREATOR);
                    }
                }
                z8i.m(parcel, z25);
                zzh zzhVar = new zzh();
                zzhVar.a = bundle;
                zzhVar.b = a94VarArr;
                zzhVar.c = i7;
                zzhVar.d = ms2Var;
                return zzhVar;
            case 18:
                int z26 = z8i.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = z8i.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = z8i.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = z8i.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        z8i.y(parcel, readInt19);
                    } else {
                        strArr = z8i.i(parcel, readInt19);
                    }
                }
                z8i.m(parcel, z26);
                return new x60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = z8i.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        z8i.y(parcel, readInt20);
                    } else {
                        z = z8i.n(parcel, readInt20);
                    }
                }
                z8i.m(parcel, z27);
                return new d0i(z);
            case 20:
                int z28 = z8i.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        z8i.y(parcel, readInt21);
                    } else {
                        bArr12 = z8i.b(parcel, readInt21);
                    }
                }
                z8i.m(parcel, z28);
                return new c5i(bArr12);
            case 21:
                int z29 = z8i.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = z8i.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        z8i.y(parcel, readInt22);
                    } else {
                        str22 = z8i.h(parcel, readInt22);
                    }
                }
                z8i.m(parcel, z29);
                ng0 ng0Var = new ng0();
                ng0Var.a = i6;
                ng0Var.b = str22;
                return ng0Var;
            case 22:
                int z30 = z8i.z(parcel);
                String str23 = null;
                xkg xkgVar = null;
                String str24 = null;
                lig ligVar = null;
                lig ligVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                vs5[] vs5VarArr = null;
                c68 c68Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = z8i.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = z8i.h(parcel, readInt23);
                            break;
                        case 4:
                            xkgVar = (xkg) z8i.g(parcel, readInt23, xkg.CREATOR);
                            break;
                        case 5:
                            str24 = z8i.h(parcel, readInt23);
                            break;
                        case 6:
                            ligVar = (lig) z8i.g(parcel, readInt23, lig.CREATOR);
                            break;
                        case 7:
                            ligVar2 = (lig) z8i.g(parcel, readInt23, lig.CREATOR);
                            break;
                        case '\b':
                            strArr2 = z8i.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) z8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) z8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            vs5VarArr = (vs5[]) z8i.k(parcel, readInt23, vs5.CREATOR);
                            break;
                        case '\f':
                            c68Var = (c68) z8i.g(parcel, readInt23, c68.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt23);
                            break;
                    }
                }
                z8i.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = xkgVar;
                fullWallet.d = str24;
                fullWallet.e = ligVar;
                fullWallet.f = ligVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = vs5VarArr;
                fullWallet.w = c68Var;
                return fullWallet;
            case 23:
                int z31 = z8i.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = z8i.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        z8i.y(parcel, readInt24);
                    } else {
                        j2 = z8i.w(parcel, readInt24);
                    }
                }
                z8i.m(parcel, z31);
                rye ryeVar2 = new rye();
                ryeVar2.a = j;
                ryeVar2.b = j2;
                return ryeVar2;
            case 24:
                int z32 = z8i.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                nm9 nm9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            nm9Var = (nm9) z8i.g(parcel, readInt25, nm9.CREATOR);
                            break;
                        case 2:
                            z33 = z8i.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = z8i.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = z8i.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = z8i.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = z8i.d(parcel, readInt25);
                            break;
                        default:
                            z8i.y(parcel, readInt25);
                            break;
                    }
                }
                z8i.m(parcel, z32);
                return new ms2(nm9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = z8i.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = z8i.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = z8i.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        z8i.y(parcel, readInt26);
                    } else {
                        i15 = z8i.u(parcel, readInt26);
                    }
                }
                z8i.m(parcel, z35);
                return new y60(i5, i15, str26);
            case 26:
                int z36 = z8i.z(parcel);
                ppi ppiVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = z8i.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        ppiVar = (ppi) z8i.g(parcel, readInt27, ppi.CREATOR);
                    } else if (c19 == 4) {
                        i = z8i.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        z8i.y(parcel, readInt27);
                    } else {
                        bArr13 = z8i.b(parcel, readInt27);
                    }
                }
                z8i.m(parcel, z36);
                return new h5i(str27, ppiVar, i, bArr13);
            case 27:
                int z37 = z8i.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = z8i.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = z8i.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        z8i.y(parcel, readInt28);
                    } else {
                        i4 = z8i.u(parcel, readInt28);
                    }
                }
                z8i.m(parcel, z37);
                qg0 qg0Var = new qg0();
                qg0Var.a = str29;
                qg0Var.b = str28;
                qg0Var.c = i4;
                return qg0Var;
            case 28:
                int z38 = z8i.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = z8i.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = z8i.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = z8i.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        z8i.y(parcel, readInt29);
                    } else {
                        i16 = z8i.u(parcel, readInt29);
                    }
                }
                z8i.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = z8i.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = z8i.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        z8i.y(parcel, readInt30);
                    } else {
                        str30 = z8i.h(parcel, readInt30);
                    }
                }
                z8i.m(parcel, z39);
                shf shfVar = new shf();
                shfVar.a = str31;
                shfVar.b = str30;
                return shfVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new en6[i];
            case 1:
                return new kph[i];
            case 2:
                return new mg0[i];
            case 3:
                return new fk6[i];
            case 4:
                return new nph[i];
            case 5:
                return new b5i[i];
            case 6:
                return new suh[i];
            case 7:
                return new y48[i];
            case 8:
                return new vr9[i];
            case 9:
                return new lg0[i];
            case 10:
                return new ek6[i];
            case 11:
                return new vuh[i];
            case 12:
                return new w60[i];
            case 13:
                return new xuh[i];
            case 14:
                return new szh[i];
            case 15:
                return new og0[i];
            case 16:
                return new pse[i];
            case 17:
                return new zzh[i];
            case 18:
                return new x60[i];
            case 19:
                return new d0i[i];
            case 20:
                return new c5i[i];
            case 21:
                return new ng0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rye[i];
            case 24:
                return new ms2[i];
            case 25:
                return new y60[i];
            case 26:
                return new h5i[i];
            case 27:
                return new qg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new shf[i];
        }
    }
}
