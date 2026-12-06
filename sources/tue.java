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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tue implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ tue(byte b) {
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
                int z3 = t6f.z(parcel);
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
                            latLng = (LatLng) t6f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = t6f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = t6f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = t6f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = t6f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = t6f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = t6f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = t6f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = t6f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = t6f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = t6f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = t6f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = t6f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = t6f.r(parcel, readInt);
                            break;
                        default:
                            t6f.y(parcel, readInt);
                            break;
                    }
                }
                t6f.m(parcel, z3);
                up6 up6Var = new up6();
                up6Var.e = 0.5f;
                up6Var.f = 1.0f;
                up6Var.n = true;
                up6Var.r = false;
                up6Var.s = 0.0f;
                up6Var.w = 0.5f;
                up6Var.x = 0.0f;
                up6Var.y = 1.0f;
                up6Var.a = latLng;
                up6Var.b = str;
                up6Var.c = str2;
                if (iBinder == null) {
                    up6Var.d = null;
                } else {
                    up6Var.d = new yk0(px7.T(iBinder), (byte) 0);
                }
                up6Var.e = f3;
                up6Var.f = f4;
                up6Var.h = z4;
                up6Var.n = z5;
                up6Var.r = z6;
                up6Var.s = f5;
                up6Var.w = f;
                up6Var.x = f6;
                up6Var.y = f2;
                up6Var.E = f7;
                return up6Var;
            case 1:
                int z7 = t6f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = t6f.u(parcel, readInt2);
                    } else if (c != 3) {
                        t6f.y(parcel, readInt2);
                    } else {
                        z8 = t6f.n(parcel, readInt2);
                    }
                }
                t6f.m(parcel, z7);
                return new kpe(i2, z8);
            case 2:
                int z9 = t6f.z(parcel);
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
                            str9 = t6f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = t6f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = t6f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = t6f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = t6f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = t6f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = t6f.h(parcel, readInt3);
                            break;
                        default:
                            t6f.y(parcel, readInt3);
                            break;
                    }
                }
                t6f.m(parcel, z9);
                xf0 xf0Var = new xf0();
                xf0Var.a = str9;
                xf0Var.b = str3;
                xf0Var.c = str4;
                xf0Var.d = str5;
                xf0Var.e = str6;
                xf0Var.f = str7;
                xf0Var.h = str8;
                return xf0Var;
            case 3:
                int z10 = t6f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = t6f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = t6f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = t6f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = t6f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = t6f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = t6f.u(parcel, readInt4);
                            break;
                        default:
                            t6f.y(parcel, readInt4);
                            break;
                    }
                }
                t6f.m(parcel, z10);
                ym6 ym6Var = new ym6();
                ym6Var.a = i11;
                ym6Var.b = str11;
                ym6Var.c = d;
                ym6Var.d = str10;
                ym6Var.e = j;
                ym6Var.f = i;
                return ym6Var;
            case 4:
                int z11 = t6f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = t6f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        t6f.y(parcel, readInt5);
                    } else {
                        bArr = t6f.b(parcel, readInt5);
                    }
                }
                t6f.m(parcel, z11);
                return new npe(z2, bArr == null ? null : sne.o(bArr.length, bArr));
            case 5:
                int z12 = t6f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = t6f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        t6f.y(parcel, readInt6);
                    } else {
                        z13 = t6f.n(parcel, readInt6);
                    }
                }
                t6f.m(parcel, z12);
                b5f b5fVar = new b5f();
                b5fVar.a = i10;
                b5fVar.b = z13;
                return b5fVar;
            case 6:
                int z14 = t6f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        t6f.y(parcel, readInt7);
                    } else {
                        bArr2 = t6f.b(parcel, readInt7);
                    }
                }
                t6f.m(parcel, z14);
                return new sue(bArr2);
            case 7:
                int z15 = t6f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = t6f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        t6f.y(parcel, readInt8);
                    } else {
                        f8 = t6f.s(parcel, readInt8);
                    }
                }
                t6f.m(parcel, z15);
                return new i88(i9, f8);
            case 8:
                int z16 = t6f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = t6f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) t6f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) t6f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = t6f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        t6f.y(parcel, readInt9);
                    } else {
                        bArr3 = t6f.b(parcel, readInt9);
                    }
                }
                t6f.m(parcel, z16);
                hz9 hz9Var = new hz9();
                hz9Var.a = str12;
                hz9Var.b = dataHolder;
                hz9Var.c = parcelFileDescriptor;
                hz9Var.d = j;
                hz9Var.e = bArr3;
                return hz9Var;
            case 9:
                int z17 = t6f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = t6f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        t6f.y(parcel, readInt10);
                    } else {
                        d2 = t6f.q(parcel, readInt10);
                    }
                }
                t6f.m(parcel, z17);
                wf0 wf0Var = new wf0();
                wf0Var.a = d;
                wf0Var.b = d2;
                return wf0Var;
            case 10:
                int z18 = t6f.z(parcel);
                ym6 ym6Var2 = null;
                jzb jzbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = t6f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        ym6Var2 = (ym6) t6f.g(parcel, readInt11, ym6.CREATOR);
                    } else if (c7 != 5) {
                        t6f.y(parcel, readInt11);
                    } else {
                        jzbVar = (jzb) t6f.g(parcel, readInt11, jzb.CREATOR);
                    }
                }
                t6f.m(parcel, z18);
                xm6 xm6Var = new xm6();
                xm6Var.a = str13;
                xm6Var.b = ym6Var2;
                xm6Var.c = jzbVar;
                return xm6Var;
            case 11:
                int z19 = t6f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = t6f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = t6f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        t6f.y(parcel, readInt12);
                    } else {
                        str14 = t6f.h(parcel, readInt12);
                    }
                }
                t6f.m(parcel, z19);
                return new vue(b, b2, str14);
            case 12:
                int z20 = t6f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = t6f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = t6f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = t6f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = t6f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        t6f.y(parcel, readInt13);
                    } else {
                        bArr8 = t6f.b(parcel, readInt13);
                    }
                }
                t6f.m(parcel, z20);
                return new d60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = t6f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = t6f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = t6f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        t6f.y(parcel, readInt14);
                    } else {
                        str16 = t6f.h(parcel, readInt14);
                    }
                }
                t6f.m(parcel, z21);
                return new xue(str17, str15, str16);
            case 14:
                int z22 = t6f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = t6f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = t6f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = t6f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        t6f.y(parcel, readInt15);
                    } else {
                        i13 = t6f.u(parcel, readInt15);
                    }
                }
                t6f.m(parcel, z22);
                return new sze(i8, i12, f9, i13);
            case 15:
                int z23 = t6f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = t6f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        t6f.y(parcel, readInt16);
                    } else {
                        str18 = t6f.h(parcel, readInt16);
                    }
                }
                t6f.m(parcel, z23);
                zf0 zf0Var = new zf0();
                zf0Var.a = str19;
                zf0Var.b = str18;
                return zf0Var;
            case 16:
                int z24 = t6f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = t6f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        t6f.y(parcel, readInt17);
                    } else {
                        str20 = t6f.h(parcel, readInt17);
                    }
                }
                t6f.m(parcel, z24);
                dtb dtbVar = new dtb();
                dtbVar.a = str21;
                dtbVar.b = str20;
                return dtbVar;
            case 17:
                int z25 = t6f.z(parcel);
                eb4[] eb4VarArr = null;
                yu2 yu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = t6f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        eb4VarArr = (eb4[]) t6f.k(parcel, readInt18, eb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = t6f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        t6f.y(parcel, readInt18);
                    } else {
                        yu2Var = (yu2) t6f.g(parcel, readInt18, yu2.CREATOR);
                    }
                }
                t6f.m(parcel, z25);
                zze zzeVar = new zze();
                zzeVar.a = bundle;
                zzeVar.b = eb4VarArr;
                zzeVar.c = i7;
                zzeVar.d = yu2Var;
                return zzeVar;
            case 18:
                int z26 = t6f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = t6f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = t6f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = t6f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        t6f.y(parcel, readInt19);
                    } else {
                        strArr = t6f.i(parcel, readInt19);
                    }
                }
                t6f.m(parcel, z26);
                return new e60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = t6f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        t6f.y(parcel, readInt20);
                    } else {
                        z = t6f.n(parcel, readInt20);
                    }
                }
                t6f.m(parcel, z27);
                return new d0f(z);
            case 20:
                int z28 = t6f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        t6f.y(parcel, readInt21);
                    } else {
                        bArr12 = t6f.b(parcel, readInt21);
                    }
                }
                t6f.m(parcel, z28);
                return new c5f(bArr12);
            case 21:
                int z29 = t6f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = t6f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        t6f.y(parcel, readInt22);
                    } else {
                        str22 = t6f.h(parcel, readInt22);
                    }
                }
                t6f.m(parcel, z29);
                yf0 yf0Var = new yf0();
                yf0Var.a = i6;
                yf0Var.b = str22;
                return yf0Var;
            case 22:
                int z30 = t6f.z(parcel);
                String str23 = null;
                qkd qkdVar = null;
                String str24 = null;
                aid aidVar = null;
                aid aidVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                mv5[] mv5VarArr = null;
                r98 r98Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = t6f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = t6f.h(parcel, readInt23);
                            break;
                        case 4:
                            qkdVar = (qkd) t6f.g(parcel, readInt23, qkd.CREATOR);
                            break;
                        case 5:
                            str24 = t6f.h(parcel, readInt23);
                            break;
                        case 6:
                            aidVar = (aid) t6f.g(parcel, readInt23, aid.CREATOR);
                            break;
                        case 7:
                            aidVar2 = (aid) t6f.g(parcel, readInt23, aid.CREATOR);
                            break;
                        case '\b':
                            strArr2 = t6f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) t6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) t6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            mv5VarArr = (mv5[]) t6f.k(parcel, readInt23, mv5.CREATOR);
                            break;
                        case '\f':
                            r98Var = (r98) t6f.g(parcel, readInt23, r98.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt23);
                            break;
                    }
                }
                t6f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = qkdVar;
                fullWallet.d = str24;
                fullWallet.e = aidVar;
                fullWallet.f = aidVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = mv5VarArr;
                fullWallet.w = r98Var;
                return fullWallet;
            case 23:
                int z31 = t6f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = t6f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        t6f.y(parcel, readInt24);
                    } else {
                        j2 = t6f.w(parcel, readInt24);
                    }
                }
                t6f.m(parcel, z31);
                jzb jzbVar2 = new jzb();
                jzbVar2.a = j;
                jzbVar2.b = j2;
                return jzbVar2;
            case 24:
                int z32 = t6f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                cu9 cu9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            cu9Var = (cu9) t6f.g(parcel, readInt25, cu9.CREATOR);
                            break;
                        case 2:
                            z33 = t6f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = t6f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = t6f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = t6f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = t6f.d(parcel, readInt25);
                            break;
                        default:
                            t6f.y(parcel, readInt25);
                            break;
                    }
                }
                t6f.m(parcel, z32);
                return new yu2(cu9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = t6f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = t6f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = t6f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        t6f.y(parcel, readInt26);
                    } else {
                        i15 = t6f.u(parcel, readInt26);
                    }
                }
                t6f.m(parcel, z35);
                return new f60(i5, i15, str26);
            case 26:
                int z36 = t6f.z(parcel);
                tpf tpfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = t6f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        tpfVar = (tpf) t6f.g(parcel, readInt27, tpf.CREATOR);
                    } else if (c19 == 4) {
                        i = t6f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        t6f.y(parcel, readInt27);
                    } else {
                        bArr13 = t6f.b(parcel, readInt27);
                    }
                }
                t6f.m(parcel, z36);
                return new h5f(str27, tpfVar, i, bArr13);
            case 27:
                int z37 = t6f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = t6f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = t6f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        t6f.y(parcel, readInt28);
                    } else {
                        i4 = t6f.u(parcel, readInt28);
                    }
                }
                t6f.m(parcel, z37);
                bg0 bg0Var = new bg0();
                bg0Var.a = str29;
                bg0Var.b = str28;
                bg0Var.c = i4;
                return bg0Var;
            case 28:
                int z38 = t6f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = t6f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = t6f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = t6f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        t6f.y(parcel, readInt29);
                    } else {
                        i16 = t6f.u(parcel, readInt29);
                    }
                }
                t6f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = t6f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = t6f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        t6f.y(parcel, readInt30);
                    } else {
                        str30 = t6f.h(parcel, readInt30);
                    }
                }
                t6f.m(parcel, z39);
                nic nicVar = new nic();
                nicVar.a = str31;
                nicVar.b = str30;
                return nicVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new up6[i];
            case 1:
                return new kpe[i];
            case 2:
                return new xf0[i];
            case 3:
                return new ym6[i];
            case 4:
                return new npe[i];
            case 5:
                return new b5f[i];
            case 6:
                return new sue[i];
            case 7:
                return new i88[i];
            case 8:
                return new hz9[i];
            case 9:
                return new wf0[i];
            case 10:
                return new xm6[i];
            case 11:
                return new vue[i];
            case 12:
                return new d60[i];
            case 13:
                return new xue[i];
            case 14:
                return new sze[i];
            case 15:
                return new zf0[i];
            case 16:
                return new dtb[i];
            case 17:
                return new zze[i];
            case 18:
                return new e60[i];
            case 19:
                return new d0f[i];
            case 20:
                return new c5f[i];
            case 21:
                return new yf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new jzb[i];
            case 24:
                return new yu2[i];
            case 25:
                return new f60[i];
            case 26:
                return new h5f[i];
            case 27:
                return new bg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new nic[i];
        }
    }
}
