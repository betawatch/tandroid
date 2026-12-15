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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jxe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jxe(byte b) {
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
                int z3 = n9f.z(parcel);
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
                            latLng = (LatLng) n9f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = n9f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = n9f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = n9f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = n9f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = n9f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = n9f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = n9f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = n9f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = n9f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = n9f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = n9f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = n9f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = n9f.r(parcel, readInt);
                            break;
                        default:
                            n9f.y(parcel, readInt);
                            break;
                    }
                }
                n9f.m(parcel, z3);
                xr6 xr6Var = new xr6();
                xr6Var.e = 0.5f;
                xr6Var.f = 1.0f;
                xr6Var.n = true;
                xr6Var.r = false;
                xr6Var.s = 0.0f;
                xr6Var.w = 0.5f;
                xr6Var.x = 0.0f;
                xr6Var.y = 1.0f;
                xr6Var.a = latLng;
                xr6Var.b = str;
                xr6Var.c = str2;
                if (iBinder == null) {
                    xr6Var.d = null;
                } else {
                    xr6Var.d = new el0(iz7.T(iBinder), (byte) 0);
                }
                xr6Var.e = f3;
                xr6Var.f = f4;
                xr6Var.h = z4;
                xr6Var.n = z5;
                xr6Var.r = z6;
                xr6Var.s = f5;
                xr6Var.w = f;
                xr6Var.x = f6;
                xr6Var.y = f2;
                xr6Var.E = f7;
                return xr6Var;
            case 1:
                int z7 = n9f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = n9f.u(parcel, readInt2);
                    } else if (c != 3) {
                        n9f.y(parcel, readInt2);
                    } else {
                        z8 = n9f.n(parcel, readInt2);
                    }
                }
                n9f.m(parcel, z7);
                return new ase(i2, z8);
            case 2:
                int z9 = n9f.z(parcel);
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
                            str9 = n9f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = n9f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = n9f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = n9f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = n9f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = n9f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = n9f.h(parcel, readInt3);
                            break;
                        default:
                            n9f.y(parcel, readInt3);
                            break;
                    }
                }
                n9f.m(parcel, z9);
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
                int z10 = n9f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = n9f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = n9f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = n9f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = n9f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = n9f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = n9f.u(parcel, readInt4);
                            break;
                        default:
                            n9f.y(parcel, readInt4);
                            break;
                    }
                }
                n9f.m(parcel, z10);
                cp6 cp6Var = new cp6();
                cp6Var.a = i11;
                cp6Var.b = str11;
                cp6Var.c = d;
                cp6Var.d = str10;
                cp6Var.e = j;
                cp6Var.f = i;
                return cp6Var;
            case 4:
                int z11 = n9f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = n9f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        n9f.y(parcel, readInt5);
                    } else {
                        bArr = n9f.b(parcel, readInt5);
                    }
                }
                n9f.m(parcel, z11);
                return new dse(z2, bArr == null ? null : iqe.o(bArr.length, bArr));
            case 5:
                int z12 = n9f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = n9f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        n9f.y(parcel, readInt6);
                    } else {
                        z13 = n9f.n(parcel, readInt6);
                    }
                }
                n9f.m(parcel, z12);
                r7f r7fVar = new r7f();
                r7fVar.a = i10;
                r7fVar.b = z13;
                return r7fVar;
            case 6:
                int z14 = n9f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        n9f.y(parcel, readInt7);
                    } else {
                        bArr2 = n9f.b(parcel, readInt7);
                    }
                }
                n9f.m(parcel, z14);
                return new ixe(bArr2);
            case 7:
                int z15 = n9f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = n9f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        n9f.y(parcel, readInt8);
                    } else {
                        f8 = n9f.s(parcel, readInt8);
                    }
                }
                n9f.m(parcel, z15);
                return new ja8(i9, f8);
            case 8:
                int z16 = n9f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = n9f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) n9f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) n9f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = n9f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        n9f.y(parcel, readInt9);
                    } else {
                        bArr3 = n9f.b(parcel, readInt9);
                    }
                }
                n9f.m(parcel, z16);
                d1a d1aVar = new d1a();
                d1aVar.a = str12;
                d1aVar.b = dataHolder;
                d1aVar.c = parcelFileDescriptor;
                d1aVar.d = j;
                d1aVar.e = bArr3;
                return d1aVar;
            case 9:
                int z17 = n9f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = n9f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        n9f.y(parcel, readInt10);
                    } else {
                        d2 = n9f.q(parcel, readInt10);
                    }
                }
                n9f.m(parcel, z17);
                cg0 cg0Var = new cg0();
                cg0Var.a = d;
                cg0Var.b = d2;
                return cg0Var;
            case 10:
                int z18 = n9f.z(parcel);
                cp6 cp6Var2 = null;
                y1c y1cVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = n9f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        cp6Var2 = (cp6) n9f.g(parcel, readInt11, cp6.CREATOR);
                    } else if (c7 != 5) {
                        n9f.y(parcel, readInt11);
                    } else {
                        y1cVar = (y1c) n9f.g(parcel, readInt11, y1c.CREATOR);
                    }
                }
                n9f.m(parcel, z18);
                bp6 bp6Var = new bp6();
                bp6Var.a = str13;
                bp6Var.b = cp6Var2;
                bp6Var.c = y1cVar;
                return bp6Var;
            case 11:
                int z19 = n9f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = n9f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = n9f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        n9f.y(parcel, readInt12);
                    } else {
                        str14 = n9f.h(parcel, readInt12);
                    }
                }
                n9f.m(parcel, z19);
                return new lxe(b, b2, str14);
            case 12:
                int z20 = n9f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = n9f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = n9f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = n9f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = n9f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        n9f.y(parcel, readInt13);
                    } else {
                        bArr8 = n9f.b(parcel, readInt13);
                    }
                }
                n9f.m(parcel, z20);
                return new j60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = n9f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = n9f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = n9f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        n9f.y(parcel, readInt14);
                    } else {
                        str16 = n9f.h(parcel, readInt14);
                    }
                }
                n9f.m(parcel, z21);
                return new nxe(str17, str15, str16);
            case 14:
                int z22 = n9f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = n9f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = n9f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = n9f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        n9f.y(parcel, readInt15);
                    } else {
                        i13 = n9f.u(parcel, readInt15);
                    }
                }
                n9f.m(parcel, z22);
                return new i2f(i8, i12, f9, i13);
            case 15:
                int z23 = n9f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = n9f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        n9f.y(parcel, readInt16);
                    } else {
                        str18 = n9f.h(parcel, readInt16);
                    }
                }
                n9f.m(parcel, z23);
                fg0 fg0Var = new fg0();
                fg0Var.a = str19;
                fg0Var.b = str18;
                return fg0Var;
            case 16:
                int z24 = n9f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = n9f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        n9f.y(parcel, readInt17);
                    } else {
                        str20 = n9f.h(parcel, readInt17);
                    }
                }
                n9f.m(parcel, z24);
                rvb rvbVar = new rvb();
                rvbVar.a = str21;
                rvbVar.b = str20;
                return rvbVar;
            case 17:
                int z25 = n9f.z(parcel);
                yb4[] yb4VarArr = null;
                ov2 ov2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = n9f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        yb4VarArr = (yb4[]) n9f.k(parcel, readInt18, yb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = n9f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        n9f.y(parcel, readInt18);
                    } else {
                        ov2Var = (ov2) n9f.g(parcel, readInt18, ov2.CREATOR);
                    }
                }
                n9f.m(parcel, z25);
                p2f p2fVar = new p2f();
                p2fVar.a = bundle;
                p2fVar.b = yb4VarArr;
                p2fVar.c = i7;
                p2fVar.d = ov2Var;
                return p2fVar;
            case 18:
                int z26 = n9f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = n9f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = n9f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = n9f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        n9f.y(parcel, readInt19);
                    } else {
                        strArr = n9f.i(parcel, readInt19);
                    }
                }
                n9f.m(parcel, z26);
                return new k60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = n9f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        n9f.y(parcel, readInt20);
                    } else {
                        z = n9f.n(parcel, readInt20);
                    }
                }
                n9f.m(parcel, z27);
                return new t2f(z);
            case 20:
                int z28 = n9f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        n9f.y(parcel, readInt21);
                    } else {
                        bArr12 = n9f.b(parcel, readInt21);
                    }
                }
                n9f.m(parcel, z28);
                return new s7f(bArr12);
            case 21:
                int z29 = n9f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = n9f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        n9f.y(parcel, readInt22);
                    } else {
                        str22 = n9f.h(parcel, readInt22);
                    }
                }
                n9f.m(parcel, z29);
                eg0 eg0Var = new eg0();
                eg0Var.a = i6;
                eg0Var.b = str22;
                return eg0Var;
            case 22:
                int z30 = n9f.z(parcel);
                String str23 = null;
                gnd gndVar = null;
                String str24 = null;
                qkd qkdVar = null;
                qkd qkdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                nx5[] nx5VarArr = null;
                tb8 tb8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = n9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = n9f.h(parcel, readInt23);
                            break;
                        case 4:
                            gndVar = (gnd) n9f.g(parcel, readInt23, gnd.CREATOR);
                            break;
                        case 5:
                            str24 = n9f.h(parcel, readInt23);
                            break;
                        case 6:
                            qkdVar = (qkd) n9f.g(parcel, readInt23, qkd.CREATOR);
                            break;
                        case 7:
                            qkdVar2 = (qkd) n9f.g(parcel, readInt23, qkd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = n9f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) n9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) n9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            nx5VarArr = (nx5[]) n9f.k(parcel, readInt23, nx5.CREATOR);
                            break;
                        case '\f':
                            tb8Var = (tb8) n9f.g(parcel, readInt23, tb8.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt23);
                            break;
                    }
                }
                n9f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = gndVar;
                fullWallet.d = str24;
                fullWallet.e = qkdVar;
                fullWallet.f = qkdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = nx5VarArr;
                fullWallet.w = tb8Var;
                return fullWallet;
            case 23:
                int z31 = n9f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = n9f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        n9f.y(parcel, readInt24);
                    } else {
                        j2 = n9f.w(parcel, readInt24);
                    }
                }
                n9f.m(parcel, z31);
                y1c y1cVar2 = new y1c();
                y1cVar2.a = j;
                y1cVar2.b = j2;
                return y1cVar2;
            case 24:
                int z32 = n9f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                aw9 aw9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            aw9Var = (aw9) n9f.g(parcel, readInt25, aw9.CREATOR);
                            break;
                        case 2:
                            z33 = n9f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = n9f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = n9f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = n9f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = n9f.d(parcel, readInt25);
                            break;
                        default:
                            n9f.y(parcel, readInt25);
                            break;
                    }
                }
                n9f.m(parcel, z32);
                return new ov2(aw9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = n9f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = n9f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = n9f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        n9f.y(parcel, readInt26);
                    } else {
                        i15 = n9f.u(parcel, readInt26);
                    }
                }
                n9f.m(parcel, z35);
                return new l60(i5, i15, str26);
            case 26:
                int z36 = n9f.z(parcel);
                jsf jsfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = n9f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        jsfVar = (jsf) n9f.g(parcel, readInt27, jsf.CREATOR);
                    } else if (c19 == 4) {
                        i = n9f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        n9f.y(parcel, readInt27);
                    } else {
                        bArr13 = n9f.b(parcel, readInt27);
                    }
                }
                n9f.m(parcel, z36);
                return new x7f(str27, jsfVar, i, bArr13);
            case 27:
                int z37 = n9f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = n9f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = n9f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        n9f.y(parcel, readInt28);
                    } else {
                        i4 = n9f.u(parcel, readInt28);
                    }
                }
                n9f.m(parcel, z37);
                hg0 hg0Var = new hg0();
                hg0Var.a = str29;
                hg0Var.b = str28;
                hg0Var.c = i4;
                return hg0Var;
            case 28:
                int z38 = n9f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = n9f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = n9f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = n9f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        n9f.y(parcel, readInt29);
                    } else {
                        i16 = n9f.u(parcel, readInt29);
                    }
                }
                n9f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = n9f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = n9f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        n9f.y(parcel, readInt30);
                    } else {
                        str30 = n9f.h(parcel, readInt30);
                    }
                }
                n9f.m(parcel, z39);
                ykc ykcVar = new ykc();
                ykcVar.a = str31;
                ykcVar.b = str30;
                return ykcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xr6[i];
            case 1:
                return new ase[i];
            case 2:
                return new dg0[i];
            case 3:
                return new cp6[i];
            case 4:
                return new dse[i];
            case 5:
                return new r7f[i];
            case 6:
                return new ixe[i];
            case 7:
                return new ja8[i];
            case 8:
                return new d1a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new bp6[i];
            case 11:
                return new lxe[i];
            case 12:
                return new j60[i];
            case 13:
                return new nxe[i];
            case 14:
                return new i2f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new rvb[i];
            case 17:
                return new p2f[i];
            case 18:
                return new k60[i];
            case 19:
                return new t2f[i];
            case 20:
                return new s7f[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new y1c[i];
            case 24:
                return new ov2[i];
            case 25:
                return new l60[i];
            case 26:
                return new x7f[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ykc[i];
        }
    }
}
