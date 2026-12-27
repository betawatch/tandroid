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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ltg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ltg(byte b) {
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
                int z3 = e6h.z(parcel);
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
                            latLng = (LatLng) e6h.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = e6h.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = e6h.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = e6h.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = e6h.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = e6h.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = e6h.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = e6h.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = e6h.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = e6h.r(parcel, readInt);
                            break;
                        case '\f':
                            f = e6h.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = e6h.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = e6h.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = e6h.r(parcel, readInt);
                            break;
                        default:
                            e6h.y(parcel, readInt);
                            break;
                    }
                }
                e6h.m(parcel, z3);
                wy6 wy6Var = new wy6();
                wy6Var.e = 0.5f;
                wy6Var.f = 1.0f;
                wy6Var.n = true;
                wy6Var.r = false;
                wy6Var.s = 0.0f;
                wy6Var.w = 0.5f;
                wy6Var.x = 0.0f;
                wy6Var.y = 1.0f;
                wy6Var.a = latLng;
                wy6Var.b = str;
                wy6Var.c = str2;
                if (iBinder == null) {
                    wy6Var.d = null;
                } else {
                    wy6Var.d = new mm0(v68.T(iBinder), (byte) 0);
                }
                wy6Var.e = f3;
                wy6Var.f = f4;
                wy6Var.h = z4;
                wy6Var.n = z5;
                wy6Var.r = z6;
                wy6Var.s = f5;
                wy6Var.w = f;
                wy6Var.x = f6;
                wy6Var.y = f2;
                wy6Var.H = f7;
                return wy6Var;
            case 1:
                int z7 = e6h.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = e6h.u(parcel, readInt2);
                    } else if (c != 3) {
                        e6h.y(parcel, readInt2);
                    } else {
                        z8 = e6h.n(parcel, readInt2);
                    }
                }
                e6h.m(parcel, z7);
                return new cog(i2, z8);
            case 2:
                int z9 = e6h.z(parcel);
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
                            str9 = e6h.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = e6h.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = e6h.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = e6h.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = e6h.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = e6h.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = e6h.h(parcel, readInt3);
                            break;
                        default:
                            e6h.y(parcel, readInt3);
                            break;
                    }
                }
                e6h.m(parcel, z9);
                mh0 mh0Var = new mh0();
                mh0Var.a = str9;
                mh0Var.b = str3;
                mh0Var.c = str4;
                mh0Var.d = str5;
                mh0Var.e = str6;
                mh0Var.f = str7;
                mh0Var.h = str8;
                return mh0Var;
            case 3:
                int z10 = e6h.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = e6h.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = e6h.h(parcel, readInt4);
                            break;
                        case 4:
                            d = e6h.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = e6h.h(parcel, readInt4);
                            break;
                        case 6:
                            j = e6h.w(parcel, readInt4);
                            break;
                        case 7:
                            i = e6h.u(parcel, readInt4);
                            break;
                        default:
                            e6h.y(parcel, readInt4);
                            break;
                    }
                }
                e6h.m(parcel, z10);
                nv6 nv6Var = new nv6();
                nv6Var.a = i11;
                nv6Var.b = str11;
                nv6Var.c = d;
                nv6Var.d = str10;
                nv6Var.e = j;
                nv6Var.f = i;
                return nv6Var;
            case 4:
                int z11 = e6h.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = e6h.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        e6h.y(parcel, readInt5);
                    } else {
                        bArr = e6h.b(parcel, readInt5);
                    }
                }
                e6h.m(parcel, z11);
                return new fog(z2, bArr == null ? null : kmg.o(bArr.length, bArr));
            case 5:
                int z12 = e6h.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = e6h.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        e6h.y(parcel, readInt6);
                    } else {
                        z13 = e6h.n(parcel, readInt6);
                    }
                }
                e6h.m(parcel, z12);
                t3h t3hVar = new t3h();
                t3hVar.a = i10;
                t3hVar.b = z13;
                return t3hVar;
            case 6:
                int z14 = e6h.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        e6h.y(parcel, readInt7);
                    } else {
                        bArr2 = e6h.b(parcel, readInt7);
                    }
                }
                e6h.m(parcel, z14);
                return new ktg(bArr2);
            case 7:
                int z15 = e6h.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = e6h.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        e6h.y(parcel, readInt8);
                    } else {
                        f8 = e6h.s(parcel, readInt8);
                    }
                }
                e6h.m(parcel, z15);
                return new ji8(i9, f8);
            case 8:
                int z16 = e6h.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = e6h.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) e6h.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) e6h.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = e6h.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        e6h.y(parcel, readInt9);
                    } else {
                        bArr3 = e6h.b(parcel, readInt9);
                    }
                }
                e6h.m(parcel, z16);
                x9a x9aVar = new x9a();
                x9aVar.a = str12;
                x9aVar.b = dataHolder;
                x9aVar.c = parcelFileDescriptor;
                x9aVar.d = j;
                x9aVar.e = bArr3;
                return x9aVar;
            case 9:
                int z17 = e6h.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = e6h.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        e6h.y(parcel, readInt10);
                    } else {
                        d2 = e6h.q(parcel, readInt10);
                    }
                }
                e6h.m(parcel, z17);
                lh0 lh0Var = new lh0();
                lh0Var.a = d;
                lh0Var.b = d2;
                return lh0Var;
            case 10:
                int z18 = e6h.z(parcel);
                nv6 nv6Var2 = null;
                ovd ovdVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = e6h.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        nv6Var2 = (nv6) e6h.g(parcel, readInt11, nv6.CREATOR);
                    } else if (c7 != 5) {
                        e6h.y(parcel, readInt11);
                    } else {
                        ovdVar = (ovd) e6h.g(parcel, readInt11, ovd.CREATOR);
                    }
                }
                e6h.m(parcel, z18);
                mv6 mv6Var = new mv6();
                mv6Var.a = str13;
                mv6Var.b = nv6Var2;
                mv6Var.c = ovdVar;
                return mv6Var;
            case 11:
                int z19 = e6h.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = e6h.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = e6h.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        e6h.y(parcel, readInt12);
                    } else {
                        str14 = e6h.h(parcel, readInt12);
                    }
                }
                e6h.m(parcel, z19);
                return new ntg(b, b2, str14);
            case 12:
                int z20 = e6h.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = e6h.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = e6h.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = e6h.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = e6h.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        e6h.y(parcel, readInt13);
                    } else {
                        bArr8 = e6h.b(parcel, readInt13);
                    }
                }
                e6h.m(parcel, z20);
                return new s70(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = e6h.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = e6h.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = e6h.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        e6h.y(parcel, readInt14);
                    } else {
                        str16 = e6h.h(parcel, readInt14);
                    }
                }
                e6h.m(parcel, z21);
                return new ptg(str17, str15, str16);
            case 14:
                int z22 = e6h.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = e6h.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = e6h.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = e6h.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        e6h.y(parcel, readInt15);
                    } else {
                        i13 = e6h.u(parcel, readInt15);
                    }
                }
                e6h.m(parcel, z22);
                return new kyg(i8, i12, f9, i13);
            case 15:
                int z23 = e6h.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = e6h.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        e6h.y(parcel, readInt16);
                    } else {
                        str18 = e6h.h(parcel, readInt16);
                    }
                }
                e6h.m(parcel, z23);
                oh0 oh0Var = new oh0();
                oh0Var.a = str19;
                oh0Var.b = str18;
                return oh0Var;
            case 16:
                int z24 = e6h.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = e6h.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        e6h.y(parcel, readInt17);
                    } else {
                        str20 = e6h.h(parcel, readInt17);
                    }
                }
                e6h.m(parcel, z24);
                apd apdVar = new apd();
                apdVar.a = str21;
                apdVar.b = str20;
                return apdVar;
            case 17:
                int z25 = e6h.z(parcel);
                ig4[] ig4VarArr = null;
                px2 px2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = e6h.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        ig4VarArr = (ig4[]) e6h.k(parcel, readInt18, ig4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = e6h.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        e6h.y(parcel, readInt18);
                    } else {
                        px2Var = (px2) e6h.g(parcel, readInt18, px2.CREATOR);
                    }
                }
                e6h.m(parcel, z25);
                ryg rygVar = new ryg();
                rygVar.a = bundle;
                rygVar.b = ig4VarArr;
                rygVar.c = i7;
                rygVar.d = px2Var;
                return rygVar;
            case 18:
                int z26 = e6h.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = e6h.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = e6h.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = e6h.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        e6h.y(parcel, readInt19);
                    } else {
                        strArr = e6h.i(parcel, readInt19);
                    }
                }
                e6h.m(parcel, z26);
                return new t70(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = e6h.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        e6h.y(parcel, readInt20);
                    } else {
                        z = e6h.n(parcel, readInt20);
                    }
                }
                e6h.m(parcel, z27);
                return new vyg(z);
            case 20:
                int z28 = e6h.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        e6h.y(parcel, readInt21);
                    } else {
                        bArr12 = e6h.b(parcel, readInt21);
                    }
                }
                e6h.m(parcel, z28);
                return new u3h(bArr12);
            case 21:
                int z29 = e6h.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = e6h.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        e6h.y(parcel, readInt22);
                    } else {
                        str22 = e6h.h(parcel, readInt22);
                    }
                }
                e6h.m(parcel, z29);
                nh0 nh0Var = new nh0();
                nh0Var.a = i6;
                nh0Var.b = str22;
                return nh0Var;
            case 22:
                int z30 = e6h.z(parcel);
                String str23 = null;
                njf njfVar = null;
                String str24 = null;
                bhf bhfVar = null;
                bhf bhfVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                r36[] r36VarArr = null;
                uj8 uj8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = e6h.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = e6h.h(parcel, readInt23);
                            break;
                        case 4:
                            njfVar = (njf) e6h.g(parcel, readInt23, njf.CREATOR);
                            break;
                        case 5:
                            str24 = e6h.h(parcel, readInt23);
                            break;
                        case 6:
                            bhfVar = (bhf) e6h.g(parcel, readInt23, bhf.CREATOR);
                            break;
                        case 7:
                            bhfVar2 = (bhf) e6h.g(parcel, readInt23, bhf.CREATOR);
                            break;
                        case '\b':
                            strArr2 = e6h.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) e6h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) e6h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            r36VarArr = (r36[]) e6h.k(parcel, readInt23, r36.CREATOR);
                            break;
                        case '\f':
                            uj8Var = (uj8) e6h.g(parcel, readInt23, uj8.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt23);
                            break;
                    }
                }
                e6h.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = njfVar;
                fullWallet.d = str24;
                fullWallet.e = bhfVar;
                fullWallet.f = bhfVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = r36VarArr;
                fullWallet.w = uj8Var;
                return fullWallet;
            case 23:
                int z31 = e6h.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = e6h.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        e6h.y(parcel, readInt24);
                    } else {
                        j2 = e6h.w(parcel, readInt24);
                    }
                }
                e6h.m(parcel, z31);
                ovd ovdVar2 = new ovd();
                ovdVar2.a = j;
                ovdVar2.b = j2;
                return ovdVar2;
            case 24:
                int z32 = e6h.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                h4a h4aVar = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            h4aVar = (h4a) e6h.g(parcel, readInt25, h4a.CREATOR);
                            break;
                        case 2:
                            z33 = e6h.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = e6h.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = e6h.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = e6h.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = e6h.d(parcel, readInt25);
                            break;
                        default:
                            e6h.y(parcel, readInt25);
                            break;
                    }
                }
                e6h.m(parcel, z32);
                return new px2(h4aVar, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = e6h.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = e6h.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = e6h.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        e6h.y(parcel, readInt26);
                    } else {
                        i15 = e6h.u(parcel, readInt26);
                    }
                }
                e6h.m(parcel, z35);
                return new u70(i5, i15, str26);
            case 26:
                int z36 = e6h.z(parcel);
                joh johVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = e6h.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        johVar = (joh) e6h.g(parcel, readInt27, joh.CREATOR);
                    } else if (c19 == 4) {
                        i = e6h.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        e6h.y(parcel, readInt27);
                    } else {
                        bArr13 = e6h.b(parcel, readInt27);
                    }
                }
                e6h.m(parcel, z36);
                return new z3h(str27, johVar, i, bArr13);
            case 27:
                int z37 = e6h.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = e6h.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = e6h.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        e6h.y(parcel, readInt28);
                    } else {
                        i4 = e6h.u(parcel, readInt28);
                    }
                }
                e6h.m(parcel, z37);
                qh0 qh0Var = new qh0();
                qh0Var.a = str29;
                qh0Var.b = str28;
                qh0Var.c = i4;
                return qh0Var;
            case 28:
                int z38 = e6h.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = e6h.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = e6h.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = e6h.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        e6h.y(parcel, readInt29);
                    } else {
                        i16 = e6h.u(parcel, readInt29);
                    }
                }
                e6h.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = e6h.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = e6h.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        e6h.y(parcel, readInt30);
                    } else {
                        str30 = e6h.h(parcel, readInt30);
                    }
                }
                e6h.m(parcel, z39);
                ffe ffeVar = new ffe();
                ffeVar.a = str31;
                ffeVar.b = str30;
                return ffeVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wy6[i];
            case 1:
                return new cog[i];
            case 2:
                return new mh0[i];
            case 3:
                return new nv6[i];
            case 4:
                return new fog[i];
            case 5:
                return new t3h[i];
            case 6:
                return new ktg[i];
            case 7:
                return new ji8[i];
            case 8:
                return new x9a[i];
            case 9:
                return new lh0[i];
            case 10:
                return new mv6[i];
            case 11:
                return new ntg[i];
            case 12:
                return new s70[i];
            case 13:
                return new ptg[i];
            case 14:
                return new kyg[i];
            case 15:
                return new oh0[i];
            case 16:
                return new apd[i];
            case 17:
                return new ryg[i];
            case 18:
                return new t70[i];
            case 19:
                return new vyg[i];
            case 20:
                return new u3h[i];
            case 21:
                return new nh0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new ovd[i];
            case 24:
                return new px2[i];
            case 25:
                return new u70[i];
            case 26:
                return new z3h[i];
            case 27:
                return new qh0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new ffe[i];
        }
    }
}
