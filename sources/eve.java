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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class eve implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ eve(byte b) {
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
                int z3 = f7f.z(parcel);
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
                            latLng = (LatLng) f7f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = f7f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = f7f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = f7f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = f7f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = f7f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = f7f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = f7f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = f7f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = f7f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = f7f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = f7f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = f7f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = f7f.r(parcel, readInt);
                            break;
                        default:
                            f7f.y(parcel, readInt);
                            break;
                    }
                }
                f7f.m(parcel, z3);
                ar6 ar6Var = new ar6();
                ar6Var.e = 0.5f;
                ar6Var.f = 1.0f;
                ar6Var.n = true;
                ar6Var.r = false;
                ar6Var.s = 0.0f;
                ar6Var.w = 0.5f;
                ar6Var.x = 0.0f;
                ar6Var.y = 1.0f;
                ar6Var.a = latLng;
                ar6Var.b = str;
                ar6Var.c = str2;
                if (iBinder == null) {
                    ar6Var.d = null;
                } else {
                    ar6Var.d = new el0(hy7.T(iBinder), (byte) 0);
                }
                ar6Var.e = f3;
                ar6Var.f = f4;
                ar6Var.h = z4;
                ar6Var.n = z5;
                ar6Var.r = z6;
                ar6Var.s = f5;
                ar6Var.w = f;
                ar6Var.x = f6;
                ar6Var.y = f2;
                ar6Var.E = f7;
                return ar6Var;
            case 1:
                int z7 = f7f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = f7f.u(parcel, readInt2);
                    } else if (c != 3) {
                        f7f.y(parcel, readInt2);
                    } else {
                        z8 = f7f.n(parcel, readInt2);
                    }
                }
                f7f.m(parcel, z7);
                return new vpe(i2, z8);
            case 2:
                int z9 = f7f.z(parcel);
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
                            str9 = f7f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = f7f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = f7f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = f7f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = f7f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = f7f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = f7f.h(parcel, readInt3);
                            break;
                        default:
                            f7f.y(parcel, readInt3);
                            break;
                    }
                }
                f7f.m(parcel, z9);
                cg0 cg0Var = new cg0();
                cg0Var.a = str9;
                cg0Var.b = str3;
                cg0Var.c = str4;
                cg0Var.d = str5;
                cg0Var.e = str6;
                cg0Var.f = str7;
                cg0Var.h = str8;
                return cg0Var;
            case 3:
                int z10 = f7f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = f7f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = f7f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = f7f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = f7f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = f7f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = f7f.u(parcel, readInt4);
                            break;
                        default:
                            f7f.y(parcel, readInt4);
                            break;
                    }
                }
                f7f.m(parcel, z10);
                do6 do6Var = new do6();
                do6Var.a = i11;
                do6Var.b = str11;
                do6Var.c = d;
                do6Var.d = str10;
                do6Var.e = j;
                do6Var.f = i;
                return do6Var;
            case 4:
                int z11 = f7f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = f7f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        f7f.y(parcel, readInt5);
                    } else {
                        bArr = f7f.b(parcel, readInt5);
                    }
                }
                f7f.m(parcel, z11);
                return new ype(z2, bArr == null ? null : doe.o(bArr.length, bArr));
            case 5:
                int z12 = f7f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = f7f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        f7f.y(parcel, readInt6);
                    } else {
                        z13 = f7f.n(parcel, readInt6);
                    }
                }
                f7f.m(parcel, z12);
                m5f m5fVar = new m5f();
                m5fVar.a = i10;
                m5fVar.b = z13;
                return m5fVar;
            case 6:
                int z14 = f7f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        f7f.y(parcel, readInt7);
                    } else {
                        bArr2 = f7f.b(parcel, readInt7);
                    }
                }
                f7f.m(parcel, z14);
                return new dve(bArr2);
            case 7:
                int z15 = f7f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = f7f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        f7f.y(parcel, readInt8);
                    } else {
                        f8 = f7f.s(parcel, readInt8);
                    }
                }
                f7f.m(parcel, z15);
                return new d98(i9, f8);
            case 8:
                int z16 = f7f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = f7f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) f7f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) f7f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = f7f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        f7f.y(parcel, readInt9);
                    } else {
                        bArr3 = f7f.b(parcel, readInt9);
                    }
                }
                f7f.m(parcel, z16);
                tz9 tz9Var = new tz9();
                tz9Var.a = str12;
                tz9Var.b = dataHolder;
                tz9Var.c = parcelFileDescriptor;
                tz9Var.d = j;
                tz9Var.e = bArr3;
                return tz9Var;
            case 9:
                int z17 = f7f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = f7f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        f7f.y(parcel, readInt10);
                    } else {
                        d2 = f7f.q(parcel, readInt10);
                    }
                }
                f7f.m(parcel, z17);
                bg0 bg0Var = new bg0();
                bg0Var.a = d;
                bg0Var.b = d2;
                return bg0Var;
            case 10:
                int z18 = f7f.z(parcel);
                do6 do6Var2 = null;
                yzb yzbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = f7f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        do6Var2 = (do6) f7f.g(parcel, readInt11, do6.CREATOR);
                    } else if (c7 != 5) {
                        f7f.y(parcel, readInt11);
                    } else {
                        yzbVar = (yzb) f7f.g(parcel, readInt11, yzb.CREATOR);
                    }
                }
                f7f.m(parcel, z18);
                co6 co6Var = new co6();
                co6Var.a = str13;
                co6Var.b = do6Var2;
                co6Var.c = yzbVar;
                return co6Var;
            case 11:
                int z19 = f7f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = f7f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = f7f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        f7f.y(parcel, readInt12);
                    } else {
                        str14 = f7f.h(parcel, readInt12);
                    }
                }
                f7f.m(parcel, z19);
                return new gve(b, b2, str14);
            case 12:
                int z20 = f7f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = f7f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = f7f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = f7f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = f7f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        f7f.y(parcel, readInt13);
                    } else {
                        bArr8 = f7f.b(parcel, readInt13);
                    }
                }
                f7f.m(parcel, z20);
                return new i60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = f7f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = f7f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = f7f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        f7f.y(parcel, readInt14);
                    } else {
                        str16 = f7f.h(parcel, readInt14);
                    }
                }
                f7f.m(parcel, z21);
                return new ive(str17, str15, str16);
            case 14:
                int z22 = f7f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = f7f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = f7f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = f7f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        f7f.y(parcel, readInt15);
                    } else {
                        i13 = f7f.u(parcel, readInt15);
                    }
                }
                f7f.m(parcel, z22);
                return new d0f(i8, i12, f9, i13);
            case 15:
                int z23 = f7f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = f7f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        f7f.y(parcel, readInt16);
                    } else {
                        str18 = f7f.h(parcel, readInt16);
                    }
                }
                f7f.m(parcel, z23);
                eg0 eg0Var = new eg0();
                eg0Var.a = str19;
                eg0Var.b = str18;
                return eg0Var;
            case 16:
                int z24 = f7f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = f7f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        f7f.y(parcel, readInt17);
                    } else {
                        str20 = f7f.h(parcel, readInt17);
                    }
                }
                f7f.m(parcel, z24);
                utb utbVar = new utb();
                utbVar.a = str21;
                utbVar.b = str20;
                return utbVar;
            case 17:
                int z25 = f7f.z(parcel);
                hb4[] hb4VarArr = null;
                cv2 cv2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = f7f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        hb4VarArr = (hb4[]) f7f.k(parcel, readInt18, hb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = f7f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        f7f.y(parcel, readInt18);
                    } else {
                        cv2Var = (cv2) f7f.g(parcel, readInt18, cv2.CREATOR);
                    }
                }
                f7f.m(parcel, z25);
                k0f k0fVar = new k0f();
                k0fVar.a = bundle;
                k0fVar.b = hb4VarArr;
                k0fVar.c = i7;
                k0fVar.d = cv2Var;
                return k0fVar;
            case 18:
                int z26 = f7f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = f7f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = f7f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = f7f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        f7f.y(parcel, readInt19);
                    } else {
                        strArr = f7f.i(parcel, readInt19);
                    }
                }
                f7f.m(parcel, z26);
                return new j60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = f7f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        f7f.y(parcel, readInt20);
                    } else {
                        z = f7f.n(parcel, readInt20);
                    }
                }
                f7f.m(parcel, z27);
                return new o0f(z);
            case 20:
                int z28 = f7f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        f7f.y(parcel, readInt21);
                    } else {
                        bArr12 = f7f.b(parcel, readInt21);
                    }
                }
                f7f.m(parcel, z28);
                return new n5f(bArr12);
            case 21:
                int z29 = f7f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = f7f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        f7f.y(parcel, readInt22);
                    } else {
                        str22 = f7f.h(parcel, readInt22);
                    }
                }
                f7f.m(parcel, z29);
                dg0 dg0Var = new dg0();
                dg0Var.a = i6;
                dg0Var.b = str22;
                return dg0Var;
            case 22:
                int z30 = f7f.z(parcel);
                String str23 = null;
                cld cldVar = null;
                String str24 = null;
                lid lidVar = null;
                lid lidVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ow5[] ow5VarArr = null;
                na8 na8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = f7f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = f7f.h(parcel, readInt23);
                            break;
                        case 4:
                            cldVar = (cld) f7f.g(parcel, readInt23, cld.CREATOR);
                            break;
                        case 5:
                            str24 = f7f.h(parcel, readInt23);
                            break;
                        case 6:
                            lidVar = (lid) f7f.g(parcel, readInt23, lid.CREATOR);
                            break;
                        case 7:
                            lidVar2 = (lid) f7f.g(parcel, readInt23, lid.CREATOR);
                            break;
                        case '\b':
                            strArr2 = f7f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) f7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) f7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            ow5VarArr = (ow5[]) f7f.k(parcel, readInt23, ow5.CREATOR);
                            break;
                        case '\f':
                            na8Var = (na8) f7f.g(parcel, readInt23, na8.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt23);
                            break;
                    }
                }
                f7f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = cldVar;
                fullWallet.d = str24;
                fullWallet.e = lidVar;
                fullWallet.f = lidVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = ow5VarArr;
                fullWallet.w = na8Var;
                return fullWallet;
            case 23:
                int z31 = f7f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = f7f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        f7f.y(parcel, readInt24);
                    } else {
                        j2 = f7f.w(parcel, readInt24);
                    }
                }
                f7f.m(parcel, z31);
                yzb yzbVar2 = new yzb();
                yzbVar2.a = j;
                yzbVar2.b = j2;
                return yzbVar2;
            case 24:
                int z32 = f7f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                pu9 pu9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            pu9Var = (pu9) f7f.g(parcel, readInt25, pu9.CREATOR);
                            break;
                        case 2:
                            z33 = f7f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = f7f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = f7f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = f7f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = f7f.d(parcel, readInt25);
                            break;
                        default:
                            f7f.y(parcel, readInt25);
                            break;
                    }
                }
                f7f.m(parcel, z32);
                return new cv2(pu9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = f7f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = f7f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = f7f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        f7f.y(parcel, readInt26);
                    } else {
                        i15 = f7f.u(parcel, readInt26);
                    }
                }
                f7f.m(parcel, z35);
                return new k60(i5, i15, str26);
            case 26:
                int z36 = f7f.z(parcel);
                eqf eqfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = f7f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        eqfVar = (eqf) f7f.g(parcel, readInt27, eqf.CREATOR);
                    } else if (c19 == 4) {
                        i = f7f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        f7f.y(parcel, readInt27);
                    } else {
                        bArr13 = f7f.b(parcel, readInt27);
                    }
                }
                f7f.m(parcel, z36);
                return new s5f(str27, eqfVar, i, bArr13);
            case 27:
                int z37 = f7f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = f7f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = f7f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        f7f.y(parcel, readInt28);
                    } else {
                        i4 = f7f.u(parcel, readInt28);
                    }
                }
                f7f.m(parcel, z37);
                gg0 gg0Var = new gg0();
                gg0Var.a = str29;
                gg0Var.b = str28;
                gg0Var.c = i4;
                return gg0Var;
            case 28:
                int z38 = f7f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = f7f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = f7f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = f7f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        f7f.y(parcel, readInt29);
                    } else {
                        i16 = f7f.u(parcel, readInt29);
                    }
                }
                f7f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = f7f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = f7f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        f7f.y(parcel, readInt30);
                    } else {
                        str30 = f7f.h(parcel, readInt30);
                    }
                }
                f7f.m(parcel, z39);
                wic wicVar = new wic();
                wicVar.a = str31;
                wicVar.b = str30;
                return wicVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ar6[i];
            case 1:
                return new vpe[i];
            case 2:
                return new cg0[i];
            case 3:
                return new do6[i];
            case 4:
                return new ype[i];
            case 5:
                return new m5f[i];
            case 6:
                return new dve[i];
            case 7:
                return new d98[i];
            case 8:
                return new tz9[i];
            case 9:
                return new bg0[i];
            case 10:
                return new co6[i];
            case 11:
                return new gve[i];
            case 12:
                return new i60[i];
            case 13:
                return new ive[i];
            case 14:
                return new d0f[i];
            case 15:
                return new eg0[i];
            case 16:
                return new utb[i];
            case 17:
                return new k0f[i];
            case 18:
                return new j60[i];
            case 19:
                return new o0f[i];
            case 20:
                return new n5f[i];
            case 21:
                return new dg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new yzb[i];
            case 24:
                return new cv2[i];
            case 25:
                return new k60[i];
            case 26:
                return new s5f[i];
            case 27:
                return new gg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new wic[i];
        }
    }
}
