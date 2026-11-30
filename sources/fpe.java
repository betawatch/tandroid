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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class fpe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fpe(byte b) {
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
                int z3 = y0f.z(parcel);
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
                            latLng = (LatLng) y0f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = y0f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = y0f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = y0f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = y0f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = y0f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = y0f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = y0f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = y0f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = y0f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = y0f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = y0f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = y0f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = y0f.r(parcel, readInt);
                            break;
                        default:
                            y0f.y(parcel, readInt);
                            break;
                    }
                }
                y0f.m(parcel, z3);
                jm6 jm6Var = new jm6();
                jm6Var.e = 0.5f;
                jm6Var.f = 1.0f;
                jm6Var.n = true;
                jm6Var.r = false;
                jm6Var.s = 0.0f;
                jm6Var.w = 0.5f;
                jm6Var.x = 0.0f;
                jm6Var.y = 1.0f;
                jm6Var.a = latLng;
                jm6Var.b = str;
                jm6Var.c = str2;
                if (iBinder == null) {
                    jm6Var.d = null;
                } else {
                    jm6Var.d = new kp9(ws7.T(iBinder));
                }
                jm6Var.e = f3;
                jm6Var.f = f4;
                jm6Var.h = z4;
                jm6Var.n = z5;
                jm6Var.r = z6;
                jm6Var.s = f5;
                jm6Var.w = f;
                jm6Var.x = f6;
                jm6Var.y = f2;
                jm6Var.E = f7;
                return jm6Var;
            case 1:
                int z7 = y0f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = y0f.u(parcel, readInt2);
                    } else if (c != 3) {
                        y0f.y(parcel, readInt2);
                    } else {
                        z8 = y0f.n(parcel, readInt2);
                    }
                }
                y0f.m(parcel, z7);
                return new vje(i2, z8);
            case 2:
                int z9 = y0f.z(parcel);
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
                            str9 = y0f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = y0f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = y0f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = y0f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = y0f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = y0f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = y0f.h(parcel, readInt3);
                            break;
                        default:
                            y0f.y(parcel, readInt3);
                            break;
                    }
                }
                y0f.m(parcel, z9);
                ue0 ue0Var = new ue0();
                ue0Var.a = str9;
                ue0Var.b = str3;
                ue0Var.c = str4;
                ue0Var.d = str5;
                ue0Var.e = str6;
                ue0Var.f = str7;
                ue0Var.h = str8;
                return ue0Var;
            case 3:
                int z10 = y0f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = y0f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = y0f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = y0f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = y0f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = y0f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = y0f.u(parcel, readInt4);
                            break;
                        default:
                            y0f.y(parcel, readInt4);
                            break;
                    }
                }
                y0f.m(parcel, z10);
                mj6 mj6Var = new mj6();
                mj6Var.a = i11;
                mj6Var.b = str11;
                mj6Var.c = d;
                mj6Var.d = str10;
                mj6Var.e = j;
                mj6Var.f = i;
                return mj6Var;
            case 4:
                int z11 = y0f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = y0f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        y0f.y(parcel, readInt5);
                    } else {
                        bArr = y0f.b(parcel, readInt5);
                    }
                }
                y0f.m(parcel, z11);
                return new yje(z2, bArr == null ? null : die.o(bArr.length, bArr));
            case 5:
                int z12 = y0f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = y0f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        y0f.y(parcel, readInt6);
                    } else {
                        z13 = y0f.n(parcel, readInt6);
                    }
                }
                y0f.m(parcel, z12);
                nze nzeVar = new nze();
                nzeVar.a = i10;
                nzeVar.b = z13;
                return nzeVar;
            case 6:
                int z14 = y0f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        y0f.y(parcel, readInt7);
                    } else {
                        bArr2 = y0f.b(parcel, readInt7);
                    }
                }
                y0f.m(parcel, z14);
                return new epe(bArr2);
            case 7:
                int z15 = y0f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = y0f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        y0f.y(parcel, readInt8);
                    } else {
                        f8 = y0f.s(parcel, readInt8);
                    }
                }
                y0f.m(parcel, z15);
                return new q38(i9, f8);
            case 8:
                int z16 = y0f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = y0f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) y0f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) y0f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = y0f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        y0f.y(parcel, readInt9);
                    } else {
                        bArr3 = y0f.b(parcel, readInt9);
                    }
                }
                y0f.m(parcel, z16);
                ou9 ou9Var = new ou9();
                ou9Var.a = str12;
                ou9Var.b = dataHolder;
                ou9Var.c = parcelFileDescriptor;
                ou9Var.d = j;
                ou9Var.e = bArr3;
                return ou9Var;
            case 9:
                int z17 = y0f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = y0f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        y0f.y(parcel, readInt10);
                    } else {
                        d2 = y0f.q(parcel, readInt10);
                    }
                }
                y0f.m(parcel, z17);
                te0 te0Var = new te0();
                te0Var.a = d;
                te0Var.b = d2;
                return te0Var;
            case 10:
                int z18 = y0f.z(parcel);
                mj6 mj6Var2 = null;
                fub fubVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = y0f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        mj6Var2 = (mj6) y0f.g(parcel, readInt11, mj6.CREATOR);
                    } else if (c7 != 5) {
                        y0f.y(parcel, readInt11);
                    } else {
                        fubVar = (fub) y0f.g(parcel, readInt11, fub.CREATOR);
                    }
                }
                y0f.m(parcel, z18);
                lj6 lj6Var = new lj6();
                lj6Var.a = str13;
                lj6Var.b = mj6Var2;
                lj6Var.c = fubVar;
                return lj6Var;
            case 11:
                int z19 = y0f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = y0f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = y0f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        y0f.y(parcel, readInt12);
                    } else {
                        str14 = y0f.h(parcel, readInt12);
                    }
                }
                y0f.m(parcel, z19);
                return new hpe(b, b2, str14);
            case 12:
                int z20 = y0f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = y0f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = y0f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = y0f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = y0f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        y0f.y(parcel, readInt13);
                    } else {
                        bArr8 = y0f.b(parcel, readInt13);
                    }
                }
                y0f.m(parcel, z20);
                return new a50(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = y0f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = y0f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = y0f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        y0f.y(parcel, readInt14);
                    } else {
                        str16 = y0f.h(parcel, readInt14);
                    }
                }
                y0f.m(parcel, z21);
                return new jpe(str17, str15, str16);
            case 14:
                int z22 = y0f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = y0f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = y0f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = y0f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        y0f.y(parcel, readInt15);
                    } else {
                        i13 = y0f.u(parcel, readInt15);
                    }
                }
                y0f.m(parcel, z22);
                return new eue(i8, i12, f9, i13);
            case 15:
                int z23 = y0f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = y0f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        y0f.y(parcel, readInt16);
                    } else {
                        str18 = y0f.h(parcel, readInt16);
                    }
                }
                y0f.m(parcel, z23);
                we0 we0Var = new we0();
                we0Var.a = str19;
                we0Var.b = str18;
                return we0Var;
            case 16:
                int z24 = y0f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = y0f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        y0f.y(parcel, readInt17);
                    } else {
                        str20 = y0f.h(parcel, readInt17);
                    }
                }
                y0f.m(parcel, z24);
                aob aobVar = new aob();
                aobVar.a = str21;
                aobVar.b = str20;
                return aobVar;
            case 17:
                int z25 = y0f.z(parcel);
                j94[] j94VarArr = null;
                ht2 ht2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = y0f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        j94VarArr = (j94[]) y0f.k(parcel, readInt18, j94.CREATOR);
                    } else if (c14 == 3) {
                        i7 = y0f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        y0f.y(parcel, readInt18);
                    } else {
                        ht2Var = (ht2) y0f.g(parcel, readInt18, ht2.CREATOR);
                    }
                }
                y0f.m(parcel, z25);
                lue lueVar = new lue();
                lueVar.a = bundle;
                lueVar.b = j94VarArr;
                lueVar.c = i7;
                lueVar.d = ht2Var;
                return lueVar;
            case 18:
                int z26 = y0f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = y0f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = y0f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = y0f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        y0f.y(parcel, readInt19);
                    } else {
                        strArr = y0f.i(parcel, readInt19);
                    }
                }
                y0f.m(parcel, z26);
                return new b50(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = y0f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        y0f.y(parcel, readInt20);
                    } else {
                        z = y0f.n(parcel, readInt20);
                    }
                }
                y0f.m(parcel, z27);
                return new pue(z);
            case 20:
                int z28 = y0f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        y0f.y(parcel, readInt21);
                    } else {
                        bArr12 = y0f.b(parcel, readInt21);
                    }
                }
                y0f.m(parcel, z28);
                return new oze(bArr12);
            case 21:
                int z29 = y0f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = y0f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        y0f.y(parcel, readInt22);
                    } else {
                        str22 = y0f.h(parcel, readInt22);
                    }
                }
                y0f.m(parcel, z29);
                ve0 ve0Var = new ve0();
                ve0Var.a = i6;
                ve0Var.b = str22;
                return ve0Var;
            case 22:
                int z30 = y0f.z(parcel);
                String str23 = null;
                bfd bfdVar = null;
                String str24 = null;
                lcd lcdVar = null;
                lcd lcdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ds5[] ds5VarArr = null;
                a58 a58Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = y0f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = y0f.h(parcel, readInt23);
                            break;
                        case 4:
                            bfdVar = (bfd) y0f.g(parcel, readInt23, bfd.CREATOR);
                            break;
                        case 5:
                            str24 = y0f.h(parcel, readInt23);
                            break;
                        case 6:
                            lcdVar = (lcd) y0f.g(parcel, readInt23, lcd.CREATOR);
                            break;
                        case 7:
                            lcdVar2 = (lcd) y0f.g(parcel, readInt23, lcd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = y0f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) y0f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) y0f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            ds5VarArr = (ds5[]) y0f.k(parcel, readInt23, ds5.CREATOR);
                            break;
                        case '\f':
                            a58Var = (a58) y0f.g(parcel, readInt23, a58.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt23);
                            break;
                    }
                }
                y0f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = bfdVar;
                fullWallet.d = str24;
                fullWallet.e = lcdVar;
                fullWallet.f = lcdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = ds5VarArr;
                fullWallet.w = a58Var;
                return fullWallet;
            case 23:
                int z31 = y0f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = y0f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        y0f.y(parcel, readInt24);
                    } else {
                        j2 = y0f.w(parcel, readInt24);
                    }
                }
                y0f.m(parcel, z31);
                fub fubVar2 = new fub();
                fubVar2.a = j;
                fubVar2.b = j2;
                return fubVar2;
            case 24:
                int z32 = y0f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                lp9 lp9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            lp9Var = (lp9) y0f.g(parcel, readInt25, lp9.CREATOR);
                            break;
                        case 2:
                            z33 = y0f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = y0f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = y0f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = y0f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = y0f.d(parcel, readInt25);
                            break;
                        default:
                            y0f.y(parcel, readInt25);
                            break;
                    }
                }
                y0f.m(parcel, z32);
                return new ht2(lp9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = y0f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = y0f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = y0f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        y0f.y(parcel, readInt26);
                    } else {
                        i15 = y0f.u(parcel, readInt26);
                    }
                }
                y0f.m(parcel, z35);
                return new c50(i5, i15, str26);
            case 26:
                int z36 = y0f.z(parcel);
                ekf ekfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = y0f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        ekfVar = (ekf) y0f.g(parcel, readInt27, ekf.CREATOR);
                    } else if (c19 == 4) {
                        i = y0f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        y0f.y(parcel, readInt27);
                    } else {
                        bArr13 = y0f.b(parcel, readInt27);
                    }
                }
                y0f.m(parcel, z36);
                return new tze(str27, ekfVar, i, bArr13);
            case 27:
                int z37 = y0f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = y0f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = y0f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        y0f.y(parcel, readInt28);
                    } else {
                        i4 = y0f.u(parcel, readInt28);
                    }
                }
                y0f.m(parcel, z37);
                ye0 ye0Var = new ye0();
                ye0Var.a = str29;
                ye0Var.b = str28;
                ye0Var.c = i4;
                return ye0Var;
            case 28:
                int z38 = y0f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = y0f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = y0f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = y0f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        y0f.y(parcel, readInt29);
                    } else {
                        i16 = y0f.u(parcel, readInt29);
                    }
                }
                y0f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = y0f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = y0f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        y0f.y(parcel, readInt30);
                    } else {
                        str30 = y0f.h(parcel, readInt30);
                    }
                }
                y0f.m(parcel, z39);
                idc idcVar = new idc();
                idcVar.a = str31;
                idcVar.b = str30;
                return idcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jm6[i];
            case 1:
                return new vje[i];
            case 2:
                return new ue0[i];
            case 3:
                return new mj6[i];
            case 4:
                return new yje[i];
            case 5:
                return new nze[i];
            case 6:
                return new epe[i];
            case 7:
                return new q38[i];
            case 8:
                return new ou9[i];
            case 9:
                return new te0[i];
            case 10:
                return new lj6[i];
            case 11:
                return new hpe[i];
            case 12:
                return new a50[i];
            case 13:
                return new jpe[i];
            case 14:
                return new eue[i];
            case 15:
                return new we0[i];
            case 16:
                return new aob[i];
            case 17:
                return new lue[i];
            case 18:
                return new b50[i];
            case 19:
                return new pue[i];
            case 20:
                return new oze[i];
            case 21:
                return new ve0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new fub[i];
            case 24:
                return new ht2[i];
            case 25:
                return new c50[i];
            case 26:
                return new tze[i];
            case 27:
                return new ye0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new idc[i];
        }
    }
}
