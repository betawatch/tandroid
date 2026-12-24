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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t0f implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ t0f(byte b) {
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
                int z3 = ucf.z(parcel);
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
                            latLng = (LatLng) ucf.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = ucf.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = ucf.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = ucf.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = ucf.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = ucf.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = ucf.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = ucf.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = ucf.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = ucf.r(parcel, readInt);
                            break;
                        case '\f':
                            f = ucf.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = ucf.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = ucf.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = ucf.r(parcel, readInt);
                            break;
                        default:
                            ucf.y(parcel, readInt);
                            break;
                    }
                }
                ucf.m(parcel, z3);
                bt6 bt6Var = new bt6();
                bt6Var.e = 0.5f;
                bt6Var.f = 1.0f;
                bt6Var.n = true;
                bt6Var.r = false;
                bt6Var.s = 0.0f;
                bt6Var.w = 0.5f;
                bt6Var.x = 0.0f;
                bt6Var.y = 1.0f;
                bt6Var.a = latLng;
                bt6Var.b = str;
                bt6Var.c = str2;
                if (iBinder == null) {
                    bt6Var.d = null;
                } else {
                    bt6Var.d = new dl0(o08.T(iBinder), (byte) 0);
                }
                bt6Var.e = f3;
                bt6Var.f = f4;
                bt6Var.h = z4;
                bt6Var.n = z5;
                bt6Var.r = z6;
                bt6Var.s = f5;
                bt6Var.w = f;
                bt6Var.x = f6;
                bt6Var.y = f2;
                bt6Var.E = f7;
                return bt6Var;
            case 1:
                int z7 = ucf.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = ucf.u(parcel, readInt2);
                    } else if (c != 3) {
                        ucf.y(parcel, readInt2);
                    } else {
                        z8 = ucf.n(parcel, readInt2);
                    }
                }
                ucf.m(parcel, z7);
                return new kve(i2, z8);
            case 2:
                int z9 = ucf.z(parcel);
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
                            str9 = ucf.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = ucf.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = ucf.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = ucf.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = ucf.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = ucf.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = ucf.h(parcel, readInt3);
                            break;
                        default:
                            ucf.y(parcel, readInt3);
                            break;
                    }
                }
                ucf.m(parcel, z9);
                dg0 dg0Var = new dg0();
                dg0Var.a = str9;
                dg0Var.b = str3;
                dg0Var.c = str4;
                dg0Var.d = str5;
                dg0Var.e = str6;
                dg0Var.f = str7;
                dg0Var.h = str8;
                return dg0Var;
            case 3:
                int z10 = ucf.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = ucf.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = ucf.h(parcel, readInt4);
                            break;
                        case 4:
                            d = ucf.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = ucf.h(parcel, readInt4);
                            break;
                        case 6:
                            j = ucf.w(parcel, readInt4);
                            break;
                        case 7:
                            i = ucf.u(parcel, readInt4);
                            break;
                        default:
                            ucf.y(parcel, readInt4);
                            break;
                    }
                }
                ucf.m(parcel, z10);
                sp6 sp6Var = new sp6();
                sp6Var.a = i11;
                sp6Var.b = str11;
                sp6Var.c = d;
                sp6Var.d = str10;
                sp6Var.e = j;
                sp6Var.f = i;
                return sp6Var;
            case 4:
                int z11 = ucf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = ucf.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        ucf.y(parcel, readInt5);
                    } else {
                        bArr = ucf.b(parcel, readInt5);
                    }
                }
                ucf.m(parcel, z11);
                return new nve(z2, bArr == null ? null : ste.o(bArr.length, bArr));
            case 5:
                int z12 = ucf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = ucf.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        ucf.y(parcel, readInt6);
                    } else {
                        z13 = ucf.n(parcel, readInt6);
                    }
                }
                ucf.m(parcel, z12);
                cbf cbfVar = new cbf();
                cbfVar.a = i10;
                cbfVar.b = z13;
                return cbfVar;
            case 6:
                int z14 = ucf.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        ucf.y(parcel, readInt7);
                    } else {
                        bArr2 = ucf.b(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z14);
                return new s0f(bArr2);
            case 7:
                int z15 = ucf.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = ucf.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        ucf.y(parcel, readInt8);
                    } else {
                        f8 = ucf.s(parcel, readInt8);
                    }
                }
                ucf.m(parcel, z15);
                return new ac8(i9, f8);
            case 8:
                int z16 = ucf.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = ucf.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) ucf.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) ucf.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = ucf.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        ucf.y(parcel, readInt9);
                    } else {
                        bArr3 = ucf.b(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z16);
                y2a y2aVar = new y2a();
                y2aVar.a = str12;
                y2aVar.b = dataHolder;
                y2aVar.c = parcelFileDescriptor;
                y2aVar.d = j;
                y2aVar.e = bArr3;
                return y2aVar;
            case 9:
                int z17 = ucf.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = ucf.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        ucf.y(parcel, readInt10);
                    } else {
                        d2 = ucf.q(parcel, readInt10);
                    }
                }
                ucf.m(parcel, z17);
                cg0 cg0Var = new cg0();
                cg0Var.a = d;
                cg0Var.b = d2;
                return cg0Var;
            case 10:
                int z18 = ucf.z(parcel);
                sp6 sp6Var2 = null;
                n4c n4cVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = ucf.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        sp6Var2 = (sp6) ucf.g(parcel, readInt11, sp6.CREATOR);
                    } else if (c7 != 5) {
                        ucf.y(parcel, readInt11);
                    } else {
                        n4cVar = (n4c) ucf.g(parcel, readInt11, n4c.CREATOR);
                    }
                }
                ucf.m(parcel, z18);
                rp6 rp6Var = new rp6();
                rp6Var.a = str13;
                rp6Var.b = sp6Var2;
                rp6Var.c = n4cVar;
                return rp6Var;
            case 11:
                int z19 = ucf.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = ucf.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = ucf.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        ucf.y(parcel, readInt12);
                    } else {
                        str14 = ucf.h(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z19);
                return new v0f(b, b2, str14);
            case 12:
                int z20 = ucf.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = ucf.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = ucf.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = ucf.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = ucf.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        ucf.y(parcel, readInt13);
                    } else {
                        bArr8 = ucf.b(parcel, readInt13);
                    }
                }
                ucf.m(parcel, z20);
                return new j60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = ucf.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = ucf.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = ucf.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        ucf.y(parcel, readInt14);
                    } else {
                        str16 = ucf.h(parcel, readInt14);
                    }
                }
                ucf.m(parcel, z21);
                return new x0f(str17, str15, str16);
            case 14:
                int z22 = ucf.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = ucf.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = ucf.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = ucf.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        ucf.y(parcel, readInt15);
                    } else {
                        i13 = ucf.u(parcel, readInt15);
                    }
                }
                ucf.m(parcel, z22);
                return new t5f(i8, i12, f9, i13);
            case 15:
                int z23 = ucf.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = ucf.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        ucf.y(parcel, readInt16);
                    } else {
                        str18 = ucf.h(parcel, readInt16);
                    }
                }
                ucf.m(parcel, z23);
                fg0 fg0Var = new fg0();
                fg0Var.a = str19;
                fg0Var.b = str18;
                return fg0Var;
            case 16:
                int z24 = ucf.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = ucf.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        ucf.y(parcel, readInt17);
                    } else {
                        str20 = ucf.h(parcel, readInt17);
                    }
                }
                ucf.m(parcel, z24);
                zxb zxbVar = new zxb();
                zxbVar.a = str21;
                zxbVar.b = str20;
                return zxbVar;
            case 17:
                int z25 = ucf.z(parcel);
                vb4[] vb4VarArr = null;
                mv2 mv2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = ucf.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        vb4VarArr = (vb4[]) ucf.k(parcel, readInt18, vb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = ucf.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        ucf.y(parcel, readInt18);
                    } else {
                        mv2Var = (mv2) ucf.g(parcel, readInt18, mv2.CREATOR);
                    }
                }
                ucf.m(parcel, z25);
                a6f a6fVar = new a6f();
                a6fVar.a = bundle;
                a6fVar.b = vb4VarArr;
                a6fVar.c = i7;
                a6fVar.d = mv2Var;
                return a6fVar;
            case 18:
                int z26 = ucf.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = ucf.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = ucf.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = ucf.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        ucf.y(parcel, readInt19);
                    } else {
                        strArr = ucf.i(parcel, readInt19);
                    }
                }
                ucf.m(parcel, z26);
                return new k60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = ucf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        ucf.y(parcel, readInt20);
                    } else {
                        z = ucf.n(parcel, readInt20);
                    }
                }
                ucf.m(parcel, z27);
                return new e6f(z);
            case 20:
                int z28 = ucf.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        ucf.y(parcel, readInt21);
                    } else {
                        bArr12 = ucf.b(parcel, readInt21);
                    }
                }
                ucf.m(parcel, z28);
                return new dbf(bArr12);
            case 21:
                int z29 = ucf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = ucf.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        ucf.y(parcel, readInt22);
                    } else {
                        str22 = ucf.h(parcel, readInt22);
                    }
                }
                ucf.m(parcel, z29);
                eg0 eg0Var = new eg0();
                eg0Var.a = i6;
                eg0Var.b = str22;
                return eg0Var;
            case 22:
                int z30 = ucf.z(parcel);
                String str23 = null;
                qqd qqdVar = null;
                String str24 = null;
                aod aodVar = null;
                aod aodVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ay5[] ay5VarArr = null;
                kd8 kd8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = ucf.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = ucf.h(parcel, readInt23);
                            break;
                        case 4:
                            qqdVar = (qqd) ucf.g(parcel, readInt23, qqd.CREATOR);
                            break;
                        case 5:
                            str24 = ucf.h(parcel, readInt23);
                            break;
                        case 6:
                            aodVar = (aod) ucf.g(parcel, readInt23, aod.CREATOR);
                            break;
                        case 7:
                            aodVar2 = (aod) ucf.g(parcel, readInt23, aod.CREATOR);
                            break;
                        case '\b':
                            strArr2 = ucf.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) ucf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) ucf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            ay5VarArr = (ay5[]) ucf.k(parcel, readInt23, ay5.CREATOR);
                            break;
                        case '\f':
                            kd8Var = (kd8) ucf.g(parcel, readInt23, kd8.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt23);
                            break;
                    }
                }
                ucf.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = qqdVar;
                fullWallet.d = str24;
                fullWallet.e = aodVar;
                fullWallet.f = aodVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = ay5VarArr;
                fullWallet.w = kd8Var;
                return fullWallet;
            case 23:
                int z31 = ucf.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = ucf.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        ucf.y(parcel, readInt24);
                    } else {
                        j2 = ucf.w(parcel, readInt24);
                    }
                }
                ucf.m(parcel, z31);
                n4c n4cVar2 = new n4c();
                n4cVar2.a = j;
                n4cVar2.b = j2;
                return n4cVar2;
            case 24:
                int z32 = ucf.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                wx9 wx9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            wx9Var = (wx9) ucf.g(parcel, readInt25, wx9.CREATOR);
                            break;
                        case 2:
                            z33 = ucf.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = ucf.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = ucf.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = ucf.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = ucf.d(parcel, readInt25);
                            break;
                        default:
                            ucf.y(parcel, readInt25);
                            break;
                    }
                }
                ucf.m(parcel, z32);
                return new mv2(wx9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = ucf.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = ucf.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = ucf.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        ucf.y(parcel, readInt26);
                    } else {
                        i15 = ucf.u(parcel, readInt26);
                    }
                }
                ucf.m(parcel, z35);
                return new l60(i5, i15, str26);
            case 26:
                int z36 = ucf.z(parcel);
                tvf tvfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = ucf.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        tvfVar = (tvf) ucf.g(parcel, readInt27, tvf.CREATOR);
                    } else if (c19 == 4) {
                        i = ucf.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        ucf.y(parcel, readInt27);
                    } else {
                        bArr13 = ucf.b(parcel, readInt27);
                    }
                }
                ucf.m(parcel, z36);
                return new ibf(str27, tvfVar, i, bArr13);
            case 27:
                int z37 = ucf.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = ucf.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = ucf.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        ucf.y(parcel, readInt28);
                    } else {
                        i4 = ucf.u(parcel, readInt28);
                    }
                }
                ucf.m(parcel, z37);
                hg0 hg0Var = new hg0();
                hg0Var.a = str29;
                hg0Var.b = str28;
                hg0Var.c = i4;
                return hg0Var;
            case 28:
                int z38 = ucf.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = ucf.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = ucf.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = ucf.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        ucf.y(parcel, readInt29);
                    } else {
                        i16 = ucf.u(parcel, readInt29);
                    }
                }
                ucf.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = ucf.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = ucf.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        ucf.y(parcel, readInt30);
                    } else {
                        str30 = ucf.h(parcel, readInt30);
                    }
                }
                ucf.m(parcel, z39);
                snc sncVar = new snc();
                sncVar.a = str31;
                sncVar.b = str30;
                return sncVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new bt6[i];
            case 1:
                return new kve[i];
            case 2:
                return new dg0[i];
            case 3:
                return new sp6[i];
            case 4:
                return new nve[i];
            case 5:
                return new cbf[i];
            case 6:
                return new s0f[i];
            case 7:
                return new ac8[i];
            case 8:
                return new y2a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new rp6[i];
            case 11:
                return new v0f[i];
            case 12:
                return new j60[i];
            case 13:
                return new x0f[i];
            case 14:
                return new t5f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new zxb[i];
            case 17:
                return new a6f[i];
            case 18:
                return new k60[i];
            case 19:
                return new e6f[i];
            case 20:
                return new dbf[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new n4c[i];
            case 24:
                return new mv2[i];
            case 25:
                return new l60[i];
            case 26:
                return new ibf[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new snc[i];
        }
    }
}
