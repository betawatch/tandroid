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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class faf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ faf(byte b) {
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
                int z3 = tmf.z(parcel);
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
                            latLng = (LatLng) tmf.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = tmf.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = tmf.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = tmf.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = tmf.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = tmf.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = tmf.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = tmf.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = tmf.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = tmf.r(parcel, readInt);
                            break;
                        case '\f':
                            f = tmf.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = tmf.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = tmf.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = tmf.r(parcel, readInt);
                            break;
                        default:
                            tmf.y(parcel, readInt);
                            break;
                    }
                }
                tmf.m(parcel, z3);
                dz6 dz6Var = new dz6();
                dz6Var.e = 0.5f;
                dz6Var.f = 1.0f;
                dz6Var.n = true;
                dz6Var.r = false;
                dz6Var.s = 0.0f;
                dz6Var.w = 0.5f;
                dz6Var.x = 0.0f;
                dz6Var.y = 1.0f;
                dz6Var.a = latLng;
                dz6Var.b = str;
                dz6Var.c = str2;
                if (iBinder == null) {
                    dz6Var.d = null;
                } else {
                    dz6Var.d = new pm0(a78.T(iBinder), (byte) 0);
                }
                dz6Var.e = f3;
                dz6Var.f = f4;
                dz6Var.h = z4;
                dz6Var.n = z5;
                dz6Var.r = z6;
                dz6Var.s = f5;
                dz6Var.w = f;
                dz6Var.x = f6;
                dz6Var.y = f2;
                dz6Var.H = f7;
                return dz6Var;
            case 1:
                int z7 = tmf.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = tmf.u(parcel, readInt2);
                    } else if (c != 3) {
                        tmf.y(parcel, readInt2);
                    } else {
                        z8 = tmf.n(parcel, readInt2);
                    }
                }
                tmf.m(parcel, z7);
                return new w4f(i2, z8);
            case 2:
                int z9 = tmf.z(parcel);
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
                            str9 = tmf.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = tmf.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = tmf.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = tmf.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = tmf.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = tmf.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = tmf.h(parcel, readInt3);
                            break;
                        default:
                            tmf.y(parcel, readInt3);
                            break;
                    }
                }
                tmf.m(parcel, z9);
                ph0 ph0Var = new ph0();
                ph0Var.a = str9;
                ph0Var.b = str3;
                ph0Var.c = str4;
                ph0Var.d = str5;
                ph0Var.e = str6;
                ph0Var.f = str7;
                ph0Var.h = str8;
                return ph0Var;
            case 3:
                int z10 = tmf.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = tmf.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = tmf.h(parcel, readInt4);
                            break;
                        case 4:
                            d = tmf.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = tmf.h(parcel, readInt4);
                            break;
                        case 6:
                            j = tmf.w(parcel, readInt4);
                            break;
                        case 7:
                            i = tmf.u(parcel, readInt4);
                            break;
                        default:
                            tmf.y(parcel, readInt4);
                            break;
                    }
                }
                tmf.m(parcel, z10);
                uv6 uv6Var = new uv6();
                uv6Var.a = i11;
                uv6Var.b = str11;
                uv6Var.c = d;
                uv6Var.d = str10;
                uv6Var.e = j;
                uv6Var.f = i;
                return uv6Var;
            case 4:
                int z11 = tmf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = tmf.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        tmf.y(parcel, readInt5);
                    } else {
                        bArr = tmf.b(parcel, readInt5);
                    }
                }
                tmf.m(parcel, z11);
                return new z4f(z2, bArr == null ? null : e3f.o(bArr.length, bArr));
            case 5:
                int z12 = tmf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = tmf.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        tmf.y(parcel, readInt6);
                    } else {
                        z13 = tmf.n(parcel, readInt6);
                    }
                }
                tmf.m(parcel, z12);
                nkf nkfVar = new nkf();
                nkfVar.a = i10;
                nkfVar.b = z13;
                return nkfVar;
            case 6:
                int z14 = tmf.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        tmf.y(parcel, readInt7);
                    } else {
                        bArr2 = tmf.b(parcel, readInt7);
                    }
                }
                tmf.m(parcel, z14);
                return new eaf(bArr2);
            case 7:
                int z15 = tmf.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = tmf.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        tmf.y(parcel, readInt8);
                    } else {
                        f8 = tmf.s(parcel, readInt8);
                    }
                }
                tmf.m(parcel, z15);
                return new oi8(i9, f8);
            case 8:
                int z16 = tmf.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = tmf.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) tmf.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) tmf.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = tmf.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        tmf.y(parcel, readInt9);
                    } else {
                        bArr3 = tmf.b(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z16);
                faa faaVar = new faa();
                faaVar.a = str12;
                faaVar.b = dataHolder;
                faaVar.c = parcelFileDescriptor;
                faaVar.d = j;
                faaVar.e = bArr3;
                return faaVar;
            case 9:
                int z17 = tmf.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = tmf.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        tmf.y(parcel, readInt10);
                    } else {
                        d2 = tmf.q(parcel, readInt10);
                    }
                }
                tmf.m(parcel, z17);
                oh0 oh0Var = new oh0();
                oh0Var.a = d;
                oh0Var.b = d2;
                return oh0Var;
            case 10:
                int z18 = tmf.z(parcel);
                uv6 uv6Var2 = null;
                kcc kccVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = tmf.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        uv6Var2 = (uv6) tmf.g(parcel, readInt11, uv6.CREATOR);
                    } else if (c7 != 5) {
                        tmf.y(parcel, readInt11);
                    } else {
                        kccVar = (kcc) tmf.g(parcel, readInt11, kcc.CREATOR);
                    }
                }
                tmf.m(parcel, z18);
                tv6 tv6Var = new tv6();
                tv6Var.a = str13;
                tv6Var.b = uv6Var2;
                tv6Var.c = kccVar;
                return tv6Var;
            case 11:
                int z19 = tmf.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = tmf.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = tmf.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        tmf.y(parcel, readInt12);
                    } else {
                        str14 = tmf.h(parcel, readInt12);
                    }
                }
                tmf.m(parcel, z19);
                return new haf(b, b2, str14);
            case 12:
                int z20 = tmf.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = tmf.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = tmf.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = tmf.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = tmf.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        tmf.y(parcel, readInt13);
                    } else {
                        bArr8 = tmf.b(parcel, readInt13);
                    }
                }
                tmf.m(parcel, z20);
                return new u70(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = tmf.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = tmf.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = tmf.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        tmf.y(parcel, readInt14);
                    } else {
                        str16 = tmf.h(parcel, readInt14);
                    }
                }
                tmf.m(parcel, z21);
                return new jaf(str17, str15, str16);
            case 14:
                int z22 = tmf.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = tmf.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = tmf.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = tmf.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        tmf.y(parcel, readInt15);
                    } else {
                        i13 = tmf.u(parcel, readInt15);
                    }
                }
                tmf.m(parcel, z22);
                return new eff(i8, i12, f9, i13);
            case 15:
                int z23 = tmf.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = tmf.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        tmf.y(parcel, readInt16);
                    } else {
                        str18 = tmf.h(parcel, readInt16);
                    }
                }
                tmf.m(parcel, z23);
                rh0 rh0Var = new rh0();
                rh0Var.a = str19;
                rh0Var.b = str18;
                return rh0Var;
            case 16:
                int z24 = tmf.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = tmf.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        tmf.y(parcel, readInt17);
                    } else {
                        str20 = tmf.h(parcel, readInt17);
                    }
                }
                tmf.m(parcel, z24);
                v5c v5cVar = new v5c();
                v5cVar.a = str21;
                v5cVar.b = str20;
                return v5cVar;
            case 17:
                int z25 = tmf.z(parcel);
                pg4[] pg4VarArr = null;
                xx2 xx2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = tmf.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        pg4VarArr = (pg4[]) tmf.k(parcel, readInt18, pg4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = tmf.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        tmf.y(parcel, readInt18);
                    } else {
                        xx2Var = (xx2) tmf.g(parcel, readInt18, xx2.CREATOR);
                    }
                }
                tmf.m(parcel, z25);
                lff lffVar = new lff();
                lffVar.a = bundle;
                lffVar.b = pg4VarArr;
                lffVar.c = i7;
                lffVar.d = xx2Var;
                return lffVar;
            case 18:
                int z26 = tmf.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = tmf.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = tmf.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = tmf.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        tmf.y(parcel, readInt19);
                    } else {
                        strArr = tmf.i(parcel, readInt19);
                    }
                }
                tmf.m(parcel, z26);
                return new v70(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = tmf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        tmf.y(parcel, readInt20);
                    } else {
                        z = tmf.n(parcel, readInt20);
                    }
                }
                tmf.m(parcel, z27);
                return new pff(z);
            case 20:
                int z28 = tmf.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        tmf.y(parcel, readInt21);
                    } else {
                        bArr12 = tmf.b(parcel, readInt21);
                    }
                }
                tmf.m(parcel, z28);
                return new okf(bArr12);
            case 21:
                int z29 = tmf.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = tmf.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        tmf.y(parcel, readInt22);
                    } else {
                        str22 = tmf.h(parcel, readInt22);
                    }
                }
                tmf.m(parcel, z29);
                qh0 qh0Var = new qh0();
                qh0Var.a = i6;
                qh0Var.b = str22;
                return qh0Var;
            case 22:
                int z30 = tmf.z(parcel);
                String str23 = null;
                g0e g0eVar = null;
                String str24 = null;
                uxd uxdVar = null;
                uxd uxdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                z36[] z36VarArr = null;
                zj8 zj8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = tmf.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = tmf.h(parcel, readInt23);
                            break;
                        case 4:
                            g0eVar = (g0e) tmf.g(parcel, readInt23, g0e.CREATOR);
                            break;
                        case 5:
                            str24 = tmf.h(parcel, readInt23);
                            break;
                        case 6:
                            uxdVar = (uxd) tmf.g(parcel, readInt23, uxd.CREATOR);
                            break;
                        case 7:
                            uxdVar2 = (uxd) tmf.g(parcel, readInt23, uxd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = tmf.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) tmf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) tmf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            z36VarArr = (z36[]) tmf.k(parcel, readInt23, z36.CREATOR);
                            break;
                        case '\f':
                            zj8Var = (zj8) tmf.g(parcel, readInt23, zj8.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt23);
                            break;
                    }
                }
                tmf.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = g0eVar;
                fullWallet.d = str24;
                fullWallet.e = uxdVar;
                fullWallet.f = uxdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = z36VarArr;
                fullWallet.w = zj8Var;
                return fullWallet;
            case 23:
                int z31 = tmf.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = tmf.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        tmf.y(parcel, readInt24);
                    } else {
                        j2 = tmf.w(parcel, readInt24);
                    }
                }
                tmf.m(parcel, z31);
                kcc kccVar2 = new kcc();
                kccVar2.a = j;
                kccVar2.b = j2;
                return kccVar2;
            case 24:
                int z32 = tmf.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                o4a o4aVar = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            o4aVar = (o4a) tmf.g(parcel, readInt25, o4a.CREATOR);
                            break;
                        case 2:
                            z33 = tmf.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = tmf.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = tmf.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = tmf.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = tmf.d(parcel, readInt25);
                            break;
                        default:
                            tmf.y(parcel, readInt25);
                            break;
                    }
                }
                tmf.m(parcel, z32);
                return new xx2(o4aVar, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = tmf.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = tmf.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = tmf.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        tmf.y(parcel, readInt26);
                    } else {
                        i15 = tmf.u(parcel, readInt26);
                    }
                }
                tmf.m(parcel, z35);
                return new w70(i5, i15, str26);
            case 26:
                int z36 = tmf.z(parcel);
                d5g d5gVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = tmf.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        d5gVar = (d5g) tmf.g(parcel, readInt27, d5g.CREATOR);
                    } else if (c19 == 4) {
                        i = tmf.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        tmf.y(parcel, readInt27);
                    } else {
                        bArr13 = tmf.b(parcel, readInt27);
                    }
                }
                tmf.m(parcel, z36);
                return new tkf(str27, d5gVar, i, bArr13);
            case 27:
                int z37 = tmf.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = tmf.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = tmf.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        tmf.y(parcel, readInt28);
                    } else {
                        i4 = tmf.u(parcel, readInt28);
                    }
                }
                tmf.m(parcel, z37);
                th0 th0Var = new th0();
                th0Var.a = str29;
                th0Var.b = str28;
                th0Var.c = i4;
                return th0Var;
            case 28:
                int z38 = tmf.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = tmf.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = tmf.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = tmf.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        tmf.y(parcel, readInt29);
                    } else {
                        i16 = tmf.u(parcel, readInt29);
                    }
                }
                tmf.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = tmf.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = tmf.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        tmf.y(parcel, readInt30);
                    } else {
                        str30 = tmf.h(parcel, readInt30);
                    }
                }
                tmf.m(parcel, z39);
                awc awcVar = new awc();
                awcVar.a = str31;
                awcVar.b = str30;
                return awcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new dz6[i];
            case 1:
                return new w4f[i];
            case 2:
                return new ph0[i];
            case 3:
                return new uv6[i];
            case 4:
                return new z4f[i];
            case 5:
                return new nkf[i];
            case 6:
                return new eaf[i];
            case 7:
                return new oi8[i];
            case 8:
                return new faa[i];
            case 9:
                return new oh0[i];
            case 10:
                return new tv6[i];
            case 11:
                return new haf[i];
            case 12:
                return new u70[i];
            case 13:
                return new jaf[i];
            case 14:
                return new eff[i];
            case 15:
                return new rh0[i];
            case 16:
                return new v5c[i];
            case 17:
                return new lff[i];
            case 18:
                return new v70[i];
            case 19:
                return new pff[i];
            case 20:
                return new okf[i];
            case 21:
                return new qh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new kcc[i];
            case 24:
                return new xx2[i];
            case 25:
                return new w70[i];
            case 26:
                return new tkf[i];
            case 27:
                return new th0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new awc[i];
        }
    }
}
