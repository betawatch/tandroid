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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ase implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ase(byte b) {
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
                int z3 = x3f.z(parcel);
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
                            latLng = (LatLng) x3f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = x3f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = x3f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = x3f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = x3f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = x3f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = x3f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = x3f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = x3f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = x3f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = x3f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = x3f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = x3f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = x3f.r(parcel, readInt);
                            break;
                        default:
                            x3f.y(parcel, readInt);
                            break;
                    }
                }
                x3f.m(parcel, z3);
                jo6 jo6Var = new jo6();
                jo6Var.e = 0.5f;
                jo6Var.f = 1.0f;
                jo6Var.n = true;
                jo6Var.r = false;
                jo6Var.s = 0.0f;
                jo6Var.w = 0.5f;
                jo6Var.x = 0.0f;
                jo6Var.y = 1.0f;
                jo6Var.a = latLng;
                jo6Var.b = str;
                jo6Var.c = str2;
                if (iBinder == null) {
                    jo6Var.d = null;
                } else {
                    jo6Var.d = new vr9(jv7.T(iBinder));
                }
                jo6Var.e = f3;
                jo6Var.f = f4;
                jo6Var.h = z4;
                jo6Var.n = z5;
                jo6Var.r = z6;
                jo6Var.s = f5;
                jo6Var.w = f;
                jo6Var.x = f6;
                jo6Var.y = f2;
                jo6Var.E = f7;
                return jo6Var;
            case 1:
                int z7 = x3f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = x3f.u(parcel, readInt2);
                    } else if (c != 3) {
                        x3f.y(parcel, readInt2);
                    } else {
                        z8 = x3f.n(parcel, readInt2);
                    }
                }
                x3f.m(parcel, z7);
                return new rme(i2, z8);
            case 2:
                int z9 = x3f.z(parcel);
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
                            str9 = x3f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = x3f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = x3f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = x3f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = x3f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = x3f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = x3f.h(parcel, readInt3);
                            break;
                        default:
                            x3f.y(parcel, readInt3);
                            break;
                    }
                }
                x3f.m(parcel, z9);
                ef0 ef0Var = new ef0();
                ef0Var.a = str9;
                ef0Var.b = str3;
                ef0Var.c = str4;
                ef0Var.d = str5;
                ef0Var.e = str6;
                ef0Var.f = str7;
                ef0Var.h = str8;
                return ef0Var;
            case 3:
                int z10 = x3f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = x3f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = x3f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = x3f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = x3f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = x3f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = x3f.u(parcel, readInt4);
                            break;
                        default:
                            x3f.y(parcel, readInt4);
                            break;
                    }
                }
                x3f.m(parcel, z10);
                nl6 nl6Var = new nl6();
                nl6Var.a = i11;
                nl6Var.b = str11;
                nl6Var.c = d;
                nl6Var.d = str10;
                nl6Var.e = j;
                nl6Var.f = i;
                return nl6Var;
            case 4:
                int z11 = x3f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = x3f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        x3f.y(parcel, readInt5);
                    } else {
                        bArr = x3f.b(parcel, readInt5);
                    }
                }
                x3f.m(parcel, z11);
                return new ume(z2, bArr == null ? null : zke.o(bArr.length, bArr));
            case 5:
                int z12 = x3f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = x3f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        x3f.y(parcel, readInt6);
                    } else {
                        z13 = x3f.n(parcel, readInt6);
                    }
                }
                x3f.m(parcel, z12);
                j2f j2fVar = new j2f();
                j2fVar.a = i10;
                j2fVar.b = z13;
                return j2fVar;
            case 6:
                int z14 = x3f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        x3f.y(parcel, readInt7);
                    } else {
                        bArr2 = x3f.b(parcel, readInt7);
                    }
                }
                x3f.m(parcel, z14);
                return new zre(bArr2);
            case 7:
                int z15 = x3f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = x3f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        x3f.y(parcel, readInt8);
                    } else {
                        f8 = x3f.s(parcel, readInt8);
                    }
                }
                x3f.m(parcel, z15);
                return new c68(i9, f8);
            case 8:
                int z16 = x3f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = x3f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) x3f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) x3f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = x3f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        x3f.y(parcel, readInt9);
                    } else {
                        bArr3 = x3f.b(parcel, readInt9);
                    }
                }
                x3f.m(parcel, z16);
                zw9 zw9Var = new zw9();
                zw9Var.a = str12;
                zw9Var.b = dataHolder;
                zw9Var.c = parcelFileDescriptor;
                zw9Var.d = j;
                zw9Var.e = bArr3;
                return zw9Var;
            case 9:
                int z17 = x3f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = x3f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        x3f.y(parcel, readInt10);
                    } else {
                        d2 = x3f.q(parcel, readInt10);
                    }
                }
                x3f.m(parcel, z17);
                df0 df0Var = new df0();
                df0Var.a = d;
                df0Var.b = d2;
                return df0Var;
            case 10:
                int z18 = x3f.z(parcel);
                nl6 nl6Var2 = null;
                twb twbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = x3f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        nl6Var2 = (nl6) x3f.g(parcel, readInt11, nl6.CREATOR);
                    } else if (c7 != 5) {
                        x3f.y(parcel, readInt11);
                    } else {
                        twbVar = (twb) x3f.g(parcel, readInt11, twb.CREATOR);
                    }
                }
                x3f.m(parcel, z18);
                ml6 ml6Var = new ml6();
                ml6Var.a = str13;
                ml6Var.b = nl6Var2;
                ml6Var.c = twbVar;
                return ml6Var;
            case 11:
                int z19 = x3f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = x3f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = x3f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        x3f.y(parcel, readInt12);
                    } else {
                        str14 = x3f.h(parcel, readInt12);
                    }
                }
                x3f.m(parcel, z19);
                return new cse(b, b2, str14);
            case 12:
                int z20 = x3f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = x3f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = x3f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = x3f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = x3f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        x3f.y(parcel, readInt13);
                    } else {
                        bArr8 = x3f.b(parcel, readInt13);
                    }
                }
                x3f.m(parcel, z20);
                return new k50(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = x3f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = x3f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = x3f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        x3f.y(parcel, readInt14);
                    } else {
                        str16 = x3f.h(parcel, readInt14);
                    }
                }
                x3f.m(parcel, z21);
                return new ese(str17, str15, str16);
            case 14:
                int z22 = x3f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = x3f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = x3f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = x3f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        x3f.y(parcel, readInt15);
                    } else {
                        i13 = x3f.u(parcel, readInt15);
                    }
                }
                x3f.m(parcel, z22);
                return new axe(i8, i12, f9, i13);
            case 15:
                int z23 = x3f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = x3f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        x3f.y(parcel, readInt16);
                    } else {
                        str18 = x3f.h(parcel, readInt16);
                    }
                }
                x3f.m(parcel, z23);
                gf0 gf0Var = new gf0();
                gf0Var.a = str19;
                gf0Var.b = str18;
                return gf0Var;
            case 16:
                int z24 = x3f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = x3f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        x3f.y(parcel, readInt17);
                    } else {
                        str20 = x3f.h(parcel, readInt17);
                    }
                }
                x3f.m(parcel, z24);
                qqb qqbVar = new qqb();
                qqbVar.a = str21;
                qqbVar.b = str20;
                return qqbVar;
            case 17:
                int z25 = x3f.z(parcel);
                ga4[] ga4VarArr = null;
                bu2 bu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = x3f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        ga4VarArr = (ga4[]) x3f.k(parcel, readInt18, ga4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = x3f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        x3f.y(parcel, readInt18);
                    } else {
                        bu2Var = (bu2) x3f.g(parcel, readInt18, bu2.CREATOR);
                    }
                }
                x3f.m(parcel, z25);
                hxe hxeVar = new hxe();
                hxeVar.a = bundle;
                hxeVar.b = ga4VarArr;
                hxeVar.c = i7;
                hxeVar.d = bu2Var;
                return hxeVar;
            case 18:
                int z26 = x3f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = x3f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = x3f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = x3f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        x3f.y(parcel, readInt19);
                    } else {
                        strArr = x3f.i(parcel, readInt19);
                    }
                }
                x3f.m(parcel, z26);
                return new l50(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = x3f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        x3f.y(parcel, readInt20);
                    } else {
                        z = x3f.n(parcel, readInt20);
                    }
                }
                x3f.m(parcel, z27);
                return new lxe(z);
            case 20:
                int z28 = x3f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        x3f.y(parcel, readInt21);
                    } else {
                        bArr12 = x3f.b(parcel, readInt21);
                    }
                }
                x3f.m(parcel, z28);
                return new k2f(bArr12);
            case 21:
                int z29 = x3f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = x3f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        x3f.y(parcel, readInt22);
                    } else {
                        str22 = x3f.h(parcel, readInt22);
                    }
                }
                x3f.m(parcel, z29);
                ff0 ff0Var = new ff0();
                ff0Var.a = i6;
                ff0Var.b = str22;
                return ff0Var;
            case 22:
                int z30 = x3f.z(parcel);
                String str23 = null;
                xhd xhdVar = null;
                String str24 = null;
                hfd hfdVar = null;
                hfd hfdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                du5[] du5VarArr = null;
                m78 m78Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = x3f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = x3f.h(parcel, readInt23);
                            break;
                        case 4:
                            xhdVar = (xhd) x3f.g(parcel, readInt23, xhd.CREATOR);
                            break;
                        case 5:
                            str24 = x3f.h(parcel, readInt23);
                            break;
                        case 6:
                            hfdVar = (hfd) x3f.g(parcel, readInt23, hfd.CREATOR);
                            break;
                        case 7:
                            hfdVar2 = (hfd) x3f.g(parcel, readInt23, hfd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = x3f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) x3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) x3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            du5VarArr = (du5[]) x3f.k(parcel, readInt23, du5.CREATOR);
                            break;
                        case '\f':
                            m78Var = (m78) x3f.g(parcel, readInt23, m78.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt23);
                            break;
                    }
                }
                x3f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = xhdVar;
                fullWallet.d = str24;
                fullWallet.e = hfdVar;
                fullWallet.f = hfdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = du5VarArr;
                fullWallet.w = m78Var;
                return fullWallet;
            case 23:
                int z31 = x3f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = x3f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        x3f.y(parcel, readInt24);
                    } else {
                        j2 = x3f.w(parcel, readInt24);
                    }
                }
                x3f.m(parcel, z31);
                twb twbVar2 = new twb();
                twbVar2.a = j;
                twbVar2.b = j2;
                return twbVar2;
            case 24:
                int z32 = x3f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                wr9 wr9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            wr9Var = (wr9) x3f.g(parcel, readInt25, wr9.CREATOR);
                            break;
                        case 2:
                            z33 = x3f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = x3f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = x3f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = x3f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = x3f.d(parcel, readInt25);
                            break;
                        default:
                            x3f.y(parcel, readInt25);
                            break;
                    }
                }
                x3f.m(parcel, z32);
                return new bu2(wr9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = x3f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = x3f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = x3f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        x3f.y(parcel, readInt26);
                    } else {
                        i15 = x3f.u(parcel, readInt26);
                    }
                }
                x3f.m(parcel, z35);
                return new m50(i5, i15, str26);
            case 26:
                int z36 = x3f.z(parcel);
                zmf zmfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = x3f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        zmfVar = (zmf) x3f.g(parcel, readInt27, zmf.CREATOR);
                    } else if (c19 == 4) {
                        i = x3f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        x3f.y(parcel, readInt27);
                    } else {
                        bArr13 = x3f.b(parcel, readInt27);
                    }
                }
                x3f.m(parcel, z36);
                return new p2f(str27, zmfVar, i, bArr13);
            case 27:
                int z37 = x3f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = x3f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = x3f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        x3f.y(parcel, readInt28);
                    } else {
                        i4 = x3f.u(parcel, readInt28);
                    }
                }
                x3f.m(parcel, z37);
                if0 if0Var = new if0();
                if0Var.a = str29;
                if0Var.b = str28;
                if0Var.c = i4;
                return if0Var;
            case 28:
                int z38 = x3f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = x3f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = x3f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = x3f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        x3f.y(parcel, readInt29);
                    } else {
                        i16 = x3f.u(parcel, readInt29);
                    }
                }
                x3f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = x3f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = x3f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        x3f.y(parcel, readInt30);
                    } else {
                        str30 = x3f.h(parcel, readInt30);
                    }
                }
                x3f.m(parcel, z39);
                wfc wfcVar = new wfc();
                wfcVar.a = str31;
                wfcVar.b = str30;
                return wfcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jo6[i];
            case 1:
                return new rme[i];
            case 2:
                return new ef0[i];
            case 3:
                return new nl6[i];
            case 4:
                return new ume[i];
            case 5:
                return new j2f[i];
            case 6:
                return new zre[i];
            case 7:
                return new c68[i];
            case 8:
                return new zw9[i];
            case 9:
                return new df0[i];
            case 10:
                return new ml6[i];
            case 11:
                return new cse[i];
            case 12:
                return new k50[i];
            case 13:
                return new ese[i];
            case 14:
                return new axe[i];
            case 15:
                return new gf0[i];
            case 16:
                return new qqb[i];
            case 17:
                return new hxe[i];
            case 18:
                return new l50[i];
            case 19:
                return new lxe[i];
            case 20:
                return new k2f[i];
            case 21:
                return new ff0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new twb[i];
            case 24:
                return new bu2[i];
            case 25:
                return new m50[i];
            case 26:
                return new p2f[i];
            case 27:
                return new if0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new wfc[i];
        }
    }
}
