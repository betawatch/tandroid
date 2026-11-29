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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rpe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rpe(byte b) {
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
                int z3 = k1f.z(parcel);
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
                            latLng = (LatLng) k1f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = k1f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = k1f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = k1f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = k1f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = k1f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = k1f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = k1f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = k1f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = k1f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = k1f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = k1f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = k1f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = k1f.r(parcel, readInt);
                            break;
                        default:
                            k1f.y(parcel, readInt);
                            break;
                    }
                }
                k1f.m(parcel, z3);
                dn6 dn6Var = new dn6();
                dn6Var.e = 0.5f;
                dn6Var.f = 1.0f;
                dn6Var.n = true;
                dn6Var.r = false;
                dn6Var.s = 0.0f;
                dn6Var.w = 0.5f;
                dn6Var.x = 0.0f;
                dn6Var.y = 1.0f;
                dn6Var.a = latLng;
                dn6Var.b = str;
                dn6Var.c = str2;
                if (iBinder == null) {
                    dn6Var.d = null;
                } else {
                    dn6Var.d = new tp9(gt7.T(iBinder));
                }
                dn6Var.e = f3;
                dn6Var.f = f4;
                dn6Var.h = z4;
                dn6Var.n = z5;
                dn6Var.r = z6;
                dn6Var.s = f5;
                dn6Var.w = f;
                dn6Var.x = f6;
                dn6Var.y = f2;
                dn6Var.E = f7;
                return dn6Var;
            case 1:
                int z7 = k1f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = k1f.u(parcel, readInt2);
                    } else if (c != 3) {
                        k1f.y(parcel, readInt2);
                    } else {
                        z8 = k1f.n(parcel, readInt2);
                    }
                }
                k1f.m(parcel, z7);
                return new ike(i2, z8);
            case 2:
                int z9 = k1f.z(parcel);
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
                            str9 = k1f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = k1f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = k1f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = k1f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = k1f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = k1f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = k1f.h(parcel, readInt3);
                            break;
                        default:
                            k1f.y(parcel, readInt3);
                            break;
                    }
                }
                k1f.m(parcel, z9);
                uf0 uf0Var = new uf0();
                uf0Var.a = str9;
                uf0Var.b = str3;
                uf0Var.c = str4;
                uf0Var.d = str5;
                uf0Var.e = str6;
                uf0Var.f = str7;
                uf0Var.h = str8;
                return uf0Var;
            case 3:
                int z10 = k1f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = k1f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = k1f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = k1f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = k1f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = k1f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = k1f.u(parcel, readInt4);
                            break;
                        default:
                            k1f.y(parcel, readInt4);
                            break;
                    }
                }
                k1f.m(parcel, z10);
                hk6 hk6Var = new hk6();
                hk6Var.a = i11;
                hk6Var.b = str11;
                hk6Var.c = d;
                hk6Var.d = str10;
                hk6Var.e = j;
                hk6Var.f = i;
                return hk6Var;
            case 4:
                int z11 = k1f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = k1f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        k1f.y(parcel, readInt5);
                    } else {
                        bArr = k1f.b(parcel, readInt5);
                    }
                }
                k1f.m(parcel, z11);
                return new lke(z2, bArr == null ? null : qie.o(bArr.length, bArr));
            case 5:
                int z12 = k1f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = k1f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        k1f.y(parcel, readInt6);
                    } else {
                        z13 = k1f.n(parcel, readInt6);
                    }
                }
                k1f.m(parcel, z12);
                zze zzeVar = new zze();
                zzeVar.a = i10;
                zzeVar.b = z13;
                return zzeVar;
            case 6:
                int z14 = k1f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        k1f.y(parcel, readInt7);
                    } else {
                        bArr2 = k1f.b(parcel, readInt7);
                    }
                }
                k1f.m(parcel, z14);
                return new qpe(bArr2);
            case 7:
                int z15 = k1f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = k1f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        k1f.y(parcel, readInt8);
                    } else {
                        f8 = k1f.s(parcel, readInt8);
                    }
                }
                k1f.m(parcel, z15);
                return new a48(i9, f8);
            case 8:
                int z16 = k1f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = k1f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) k1f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) k1f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = k1f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        k1f.y(parcel, readInt9);
                    } else {
                        bArr3 = k1f.b(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z16);
                yu9 yu9Var = new yu9();
                yu9Var.a = str12;
                yu9Var.b = dataHolder;
                yu9Var.c = parcelFileDescriptor;
                yu9Var.d = j;
                yu9Var.e = bArr3;
                return yu9Var;
            case 9:
                int z17 = k1f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = k1f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        k1f.y(parcel, readInt10);
                    } else {
                        d2 = k1f.q(parcel, readInt10);
                    }
                }
                k1f.m(parcel, z17);
                tf0 tf0Var = new tf0();
                tf0Var.a = d;
                tf0Var.b = d2;
                return tf0Var;
            case 10:
                int z18 = k1f.z(parcel);
                hk6 hk6Var2 = null;
                rub rubVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = k1f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        hk6Var2 = (hk6) k1f.g(parcel, readInt11, hk6.CREATOR);
                    } else if (c7 != 5) {
                        k1f.y(parcel, readInt11);
                    } else {
                        rubVar = (rub) k1f.g(parcel, readInt11, rub.CREATOR);
                    }
                }
                k1f.m(parcel, z18);
                gk6 gk6Var = new gk6();
                gk6Var.a = str13;
                gk6Var.b = hk6Var2;
                gk6Var.c = rubVar;
                return gk6Var;
            case 11:
                int z19 = k1f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = k1f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = k1f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        k1f.y(parcel, readInt12);
                    } else {
                        str14 = k1f.h(parcel, readInt12);
                    }
                }
                k1f.m(parcel, z19);
                return new tpe(b, b2, str14);
            case 12:
                int z20 = k1f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = k1f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = k1f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = k1f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = k1f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        k1f.y(parcel, readInt13);
                    } else {
                        bArr8 = k1f.b(parcel, readInt13);
                    }
                }
                k1f.m(parcel, z20);
                return new a60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = k1f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = k1f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = k1f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        k1f.y(parcel, readInt14);
                    } else {
                        str16 = k1f.h(parcel, readInt14);
                    }
                }
                k1f.m(parcel, z21);
                return new vpe(str17, str15, str16);
            case 14:
                int z22 = k1f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = k1f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = k1f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = k1f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        k1f.y(parcel, readInt15);
                    } else {
                        i13 = k1f.u(parcel, readInt15);
                    }
                }
                k1f.m(parcel, z22);
                return new que(i8, i12, f9, i13);
            case 15:
                int z23 = k1f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = k1f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        k1f.y(parcel, readInt16);
                    } else {
                        str18 = k1f.h(parcel, readInt16);
                    }
                }
                k1f.m(parcel, z23);
                wf0 wf0Var = new wf0();
                wf0Var.a = str19;
                wf0Var.b = str18;
                return wf0Var;
            case 16:
                int z24 = k1f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = k1f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        k1f.y(parcel, readInt17);
                    } else {
                        str20 = k1f.h(parcel, readInt17);
                    }
                }
                k1f.m(parcel, z24);
                mob mobVar = new mob();
                mobVar.a = str21;
                mobVar.b = str20;
                return mobVar;
            case 17:
                int z25 = k1f.z(parcel);
                da4[] da4VarArr = null;
                eu2 eu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = k1f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        da4VarArr = (da4[]) k1f.k(parcel, readInt18, da4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = k1f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        k1f.y(parcel, readInt18);
                    } else {
                        eu2Var = (eu2) k1f.g(parcel, readInt18, eu2.CREATOR);
                    }
                }
                k1f.m(parcel, z25);
                xue xueVar = new xue();
                xueVar.a = bundle;
                xueVar.b = da4VarArr;
                xueVar.c = i7;
                xueVar.d = eu2Var;
                return xueVar;
            case 18:
                int z26 = k1f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = k1f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = k1f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = k1f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        k1f.y(parcel, readInt19);
                    } else {
                        strArr = k1f.i(parcel, readInt19);
                    }
                }
                k1f.m(parcel, z26);
                return new b60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = k1f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        k1f.y(parcel, readInt20);
                    } else {
                        z = k1f.n(parcel, readInt20);
                    }
                }
                k1f.m(parcel, z27);
                return new bve(z);
            case 20:
                int z28 = k1f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        k1f.y(parcel, readInt21);
                    } else {
                        bArr12 = k1f.b(parcel, readInt21);
                    }
                }
                k1f.m(parcel, z28);
                return new a0f(bArr12);
            case 21:
                int z29 = k1f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = k1f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        k1f.y(parcel, readInt22);
                    } else {
                        str22 = k1f.h(parcel, readInt22);
                    }
                }
                k1f.m(parcel, z29);
                vf0 vf0Var = new vf0();
                vf0Var.a = i6;
                vf0Var.b = str22;
                return vf0Var;
            case 22:
                int z30 = k1f.z(parcel);
                String str23 = null;
                nfd nfdVar = null;
                String str24 = null;
                xcd xcdVar = null;
                xcd xcdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ys5[] ys5VarArr = null;
                k58 k58Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = k1f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = k1f.h(parcel, readInt23);
                            break;
                        case 4:
                            nfdVar = (nfd) k1f.g(parcel, readInt23, nfd.CREATOR);
                            break;
                        case 5:
                            str24 = k1f.h(parcel, readInt23);
                            break;
                        case 6:
                            xcdVar = (xcd) k1f.g(parcel, readInt23, xcd.CREATOR);
                            break;
                        case 7:
                            xcdVar2 = (xcd) k1f.g(parcel, readInt23, xcd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = k1f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) k1f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) k1f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            ys5VarArr = (ys5[]) k1f.k(parcel, readInt23, ys5.CREATOR);
                            break;
                        case '\f':
                            k58Var = (k58) k1f.g(parcel, readInt23, k58.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt23);
                            break;
                    }
                }
                k1f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = nfdVar;
                fullWallet.d = str24;
                fullWallet.e = xcdVar;
                fullWallet.f = xcdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = ys5VarArr;
                fullWallet.w = k58Var;
                return fullWallet;
            case 23:
                int z31 = k1f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = k1f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        k1f.y(parcel, readInt24);
                    } else {
                        j2 = k1f.w(parcel, readInt24);
                    }
                }
                k1f.m(parcel, z31);
                rub rubVar2 = new rub();
                rubVar2.a = j;
                rubVar2.b = j2;
                return rubVar2;
            case 24:
                int z32 = k1f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                up9 up9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            up9Var = (up9) k1f.g(parcel, readInt25, up9.CREATOR);
                            break;
                        case 2:
                            z33 = k1f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = k1f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = k1f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = k1f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = k1f.d(parcel, readInt25);
                            break;
                        default:
                            k1f.y(parcel, readInt25);
                            break;
                    }
                }
                k1f.m(parcel, z32);
                return new eu2(up9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = k1f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = k1f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = k1f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        k1f.y(parcel, readInt26);
                    } else {
                        i15 = k1f.u(parcel, readInt26);
                    }
                }
                k1f.m(parcel, z35);
                return new c60(i5, i15, str26);
            case 26:
                int z36 = k1f.z(parcel);
                qkf qkfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = k1f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        qkfVar = (qkf) k1f.g(parcel, readInt27, qkf.CREATOR);
                    } else if (c19 == 4) {
                        i = k1f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        k1f.y(parcel, readInt27);
                    } else {
                        bArr13 = k1f.b(parcel, readInt27);
                    }
                }
                k1f.m(parcel, z36);
                return new f0f(str27, qkfVar, i, bArr13);
            case 27:
                int z37 = k1f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = k1f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = k1f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        k1f.y(parcel, readInt28);
                    } else {
                        i4 = k1f.u(parcel, readInt28);
                    }
                }
                k1f.m(parcel, z37);
                yf0 yf0Var = new yf0();
                yf0Var.a = str29;
                yf0Var.b = str28;
                yf0Var.c = i4;
                return yf0Var;
            case 28:
                int z38 = k1f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = k1f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = k1f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = k1f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        k1f.y(parcel, readInt29);
                    } else {
                        i16 = k1f.u(parcel, readInt29);
                    }
                }
                k1f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = k1f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = k1f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        k1f.y(parcel, readInt30);
                    } else {
                        str30 = k1f.h(parcel, readInt30);
                    }
                }
                k1f.m(parcel, z39);
                tdc tdcVar = new tdc();
                tdcVar.a = str31;
                tdcVar.b = str30;
                return tdcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new dn6[i];
            case 1:
                return new ike[i];
            case 2:
                return new uf0[i];
            case 3:
                return new hk6[i];
            case 4:
                return new lke[i];
            case 5:
                return new zze[i];
            case 6:
                return new qpe[i];
            case 7:
                return new a48[i];
            case 8:
                return new yu9[i];
            case 9:
                return new tf0[i];
            case 10:
                return new gk6[i];
            case 11:
                return new tpe[i];
            case 12:
                return new a60[i];
            case 13:
                return new vpe[i];
            case 14:
                return new que[i];
            case 15:
                return new wf0[i];
            case 16:
                return new mob[i];
            case 17:
                return new xue[i];
            case 18:
                return new b60[i];
            case 19:
                return new bve[i];
            case 20:
                return new a0f[i];
            case 21:
                return new vf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rub[i];
            case 24:
                return new eu2[i];
            case 25:
                return new c60[i];
            case 26:
                return new f0f[i];
            case 27:
                return new yf0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new tdc[i];
        }
    }
}
