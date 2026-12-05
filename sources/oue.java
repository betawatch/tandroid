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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oue implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ oue(byte b) {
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
                int z3 = p6f.z(parcel);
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
                            latLng = (LatLng) p6f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = p6f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = p6f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = p6f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = p6f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = p6f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = p6f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = p6f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = p6f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = p6f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = p6f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = p6f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = p6f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = p6f.r(parcel, readInt);
                            break;
                        default:
                            p6f.y(parcel, readInt);
                            break;
                    }
                }
                p6f.m(parcel, z3);
                op6 op6Var = new op6();
                op6Var.e = 0.5f;
                op6Var.f = 1.0f;
                op6Var.n = true;
                op6Var.r = false;
                op6Var.s = 0.0f;
                op6Var.w = 0.5f;
                op6Var.x = 0.0f;
                op6Var.y = 1.0f;
                op6Var.a = latLng;
                op6Var.b = str;
                op6Var.c = str2;
                if (iBinder == null) {
                    op6Var.d = null;
                } else {
                    op6Var.d = new qt9(ix7.T(iBinder));
                }
                op6Var.e = f3;
                op6Var.f = f4;
                op6Var.h = z4;
                op6Var.n = z5;
                op6Var.r = z6;
                op6Var.s = f5;
                op6Var.w = f;
                op6Var.x = f6;
                op6Var.y = f2;
                op6Var.E = f7;
                return op6Var;
            case 1:
                int z7 = p6f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = p6f.u(parcel, readInt2);
                    } else if (c != 3) {
                        p6f.y(parcel, readInt2);
                    } else {
                        z8 = p6f.n(parcel, readInt2);
                    }
                }
                p6f.m(parcel, z7);
                return new epe(i2, z8);
            case 2:
                int z9 = p6f.z(parcel);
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
                            str9 = p6f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = p6f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = p6f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = p6f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = p6f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = p6f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = p6f.h(parcel, readInt3);
                            break;
                        default:
                            p6f.y(parcel, readInt3);
                            break;
                    }
                }
                p6f.m(parcel, z9);
                sf0 sf0Var = new sf0();
                sf0Var.a = str9;
                sf0Var.b = str3;
                sf0Var.c = str4;
                sf0Var.d = str5;
                sf0Var.e = str6;
                sf0Var.f = str7;
                sf0Var.h = str8;
                return sf0Var;
            case 3:
                int z10 = p6f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = p6f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = p6f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = p6f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = p6f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = p6f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = p6f.u(parcel, readInt4);
                            break;
                        default:
                            p6f.y(parcel, readInt4);
                            break;
                    }
                }
                p6f.m(parcel, z10);
                tm6 tm6Var = new tm6();
                tm6Var.a = i11;
                tm6Var.b = str11;
                tm6Var.c = d;
                tm6Var.d = str10;
                tm6Var.e = j;
                tm6Var.f = i;
                return tm6Var;
            case 4:
                int z11 = p6f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = p6f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        p6f.y(parcel, readInt5);
                    } else {
                        bArr = p6f.b(parcel, readInt5);
                    }
                }
                p6f.m(parcel, z11);
                return new ipe(z2, bArr == null ? null : mne.o(bArr.length, bArr));
            case 5:
                int z12 = p6f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = p6f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        p6f.y(parcel, readInt6);
                    } else {
                        z13 = p6f.n(parcel, readInt6);
                    }
                }
                p6f.m(parcel, z12);
                x4f x4fVar = new x4f();
                x4fVar.a = i10;
                x4fVar.b = z13;
                return x4fVar;
            case 6:
                int z14 = p6f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        p6f.y(parcel, readInt7);
                    } else {
                        bArr2 = p6f.b(parcel, readInt7);
                    }
                }
                p6f.m(parcel, z14);
                return new nue(bArr2);
            case 7:
                int z15 = p6f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = p6f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        p6f.y(parcel, readInt8);
                    } else {
                        f8 = p6f.s(parcel, readInt8);
                    }
                }
                p6f.m(parcel, z15);
                return new b88(i9, f8);
            case 8:
                int z16 = p6f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = p6f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) p6f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) p6f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = p6f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        p6f.y(parcel, readInt9);
                    } else {
                        bArr3 = p6f.b(parcel, readInt9);
                    }
                }
                p6f.m(parcel, z16);
                wy9 wy9Var = new wy9();
                wy9Var.a = str12;
                wy9Var.b = dataHolder;
                wy9Var.c = parcelFileDescriptor;
                wy9Var.d = j;
                wy9Var.e = bArr3;
                return wy9Var;
            case 9:
                int z17 = p6f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = p6f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        p6f.y(parcel, readInt10);
                    } else {
                        d2 = p6f.q(parcel, readInt10);
                    }
                }
                p6f.m(parcel, z17);
                rf0 rf0Var = new rf0();
                rf0Var.a = d;
                rf0Var.b = d2;
                return rf0Var;
            case 10:
                int z18 = p6f.z(parcel);
                tm6 tm6Var2 = null;
                czb czbVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = p6f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        tm6Var2 = (tm6) p6f.g(parcel, readInt11, tm6.CREATOR);
                    } else if (c7 != 5) {
                        p6f.y(parcel, readInt11);
                    } else {
                        czbVar = (czb) p6f.g(parcel, readInt11, czb.CREATOR);
                    }
                }
                p6f.m(parcel, z18);
                sm6 sm6Var = new sm6();
                sm6Var.a = str13;
                sm6Var.b = tm6Var2;
                sm6Var.c = czbVar;
                return sm6Var;
            case 11:
                int z19 = p6f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = p6f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = p6f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        p6f.y(parcel, readInt12);
                    } else {
                        str14 = p6f.h(parcel, readInt12);
                    }
                }
                p6f.m(parcel, z19);
                return new que(b, b2, str14);
            case 12:
                int z20 = p6f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = p6f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = p6f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = p6f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = p6f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        p6f.y(parcel, readInt13);
                    } else {
                        bArr8 = p6f.b(parcel, readInt13);
                    }
                }
                p6f.m(parcel, z20);
                return new y50(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = p6f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = p6f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = p6f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        p6f.y(parcel, readInt14);
                    } else {
                        str16 = p6f.h(parcel, readInt14);
                    }
                }
                p6f.m(parcel, z21);
                return new sue(str17, str15, str16);
            case 14:
                int z22 = p6f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = p6f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = p6f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = p6f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        p6f.y(parcel, readInt15);
                    } else {
                        i13 = p6f.u(parcel, readInt15);
                    }
                }
                p6f.m(parcel, z22);
                return new oze(i8, i12, f9, i13);
            case 15:
                int z23 = p6f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = p6f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        p6f.y(parcel, readInt16);
                    } else {
                        str18 = p6f.h(parcel, readInt16);
                    }
                }
                p6f.m(parcel, z23);
                uf0 uf0Var = new uf0();
                uf0Var.a = str19;
                uf0Var.b = str18;
                return uf0Var;
            case 16:
                int z24 = p6f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = p6f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        p6f.y(parcel, readInt17);
                    } else {
                        str20 = p6f.h(parcel, readInt17);
                    }
                }
                p6f.m(parcel, z24);
                wsb wsbVar = new wsb();
                wsbVar.a = str21;
                wsbVar.b = str20;
                return wsbVar;
            case 17:
                int z25 = p6f.z(parcel);
                ab4[] ab4VarArr = null;
                uu2 uu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = p6f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        ab4VarArr = (ab4[]) p6f.k(parcel, readInt18, ab4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = p6f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        p6f.y(parcel, readInt18);
                    } else {
                        uu2Var = (uu2) p6f.g(parcel, readInt18, uu2.CREATOR);
                    }
                }
                p6f.m(parcel, z25);
                vze vzeVar = new vze();
                vzeVar.a = bundle;
                vzeVar.b = ab4VarArr;
                vzeVar.c = i7;
                vzeVar.d = uu2Var;
                return vzeVar;
            case 18:
                int z26 = p6f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = p6f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = p6f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = p6f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        p6f.y(parcel, readInt19);
                    } else {
                        strArr = p6f.i(parcel, readInt19);
                    }
                }
                p6f.m(parcel, z26);
                return new z50(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = p6f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        p6f.y(parcel, readInt20);
                    } else {
                        z = p6f.n(parcel, readInt20);
                    }
                }
                p6f.m(parcel, z27);
                return new zze(z);
            case 20:
                int z28 = p6f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        p6f.y(parcel, readInt21);
                    } else {
                        bArr12 = p6f.b(parcel, readInt21);
                    }
                }
                p6f.m(parcel, z28);
                return new y4f(bArr12);
            case 21:
                int z29 = p6f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = p6f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        p6f.y(parcel, readInt22);
                    } else {
                        str22 = p6f.h(parcel, readInt22);
                    }
                }
                p6f.m(parcel, z29);
                tf0 tf0Var = new tf0();
                tf0Var.a = i6;
                tf0Var.b = str22;
                return tf0Var;
            case 22:
                int z30 = p6f.z(parcel);
                String str23 = null;
                lkd lkdVar = null;
                String str24 = null;
                uhd uhdVar = null;
                uhd uhdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                hv5[] hv5VarArr = null;
                k98 k98Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = p6f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = p6f.h(parcel, readInt23);
                            break;
                        case 4:
                            lkdVar = (lkd) p6f.g(parcel, readInt23, lkd.CREATOR);
                            break;
                        case 5:
                            str24 = p6f.h(parcel, readInt23);
                            break;
                        case 6:
                            uhdVar = (uhd) p6f.g(parcel, readInt23, uhd.CREATOR);
                            break;
                        case 7:
                            uhdVar2 = (uhd) p6f.g(parcel, readInt23, uhd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = p6f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) p6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) p6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            hv5VarArr = (hv5[]) p6f.k(parcel, readInt23, hv5.CREATOR);
                            break;
                        case '\f':
                            k98Var = (k98) p6f.g(parcel, readInt23, k98.CREATOR);
                            break;
                        default:
                            p6f.y(parcel, readInt23);
                            break;
                    }
                }
                p6f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = lkdVar;
                fullWallet.d = str24;
                fullWallet.e = uhdVar;
                fullWallet.f = uhdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = hv5VarArr;
                fullWallet.w = k98Var;
                return fullWallet;
            case 23:
                int z31 = p6f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = p6f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        p6f.y(parcel, readInt24);
                    } else {
                        j2 = p6f.w(parcel, readInt24);
                    }
                }
                p6f.m(parcel, z31);
                czb czbVar2 = new czb();
                czbVar2.a = j;
                czbVar2.b = j2;
                return czbVar2;
            case 24:
                int z32 = p6f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                rt9 rt9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            rt9Var = (rt9) p6f.g(parcel, readInt25, rt9.CREATOR);
                            break;
                        case 2:
                            z33 = p6f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = p6f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = p6f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = p6f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = p6f.d(parcel, readInt25);
                            break;
                        default:
                            p6f.y(parcel, readInt25);
                            break;
                    }
                }
                p6f.m(parcel, z32);
                return new uu2(rt9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = p6f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = p6f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = p6f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        p6f.y(parcel, readInt26);
                    } else {
                        i15 = p6f.u(parcel, readInt26);
                    }
                }
                p6f.m(parcel, z35);
                return new a60(i5, i15, str26);
            case 26:
                int z36 = p6f.z(parcel);
                npf npfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = p6f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        npfVar = (npf) p6f.g(parcel, readInt27, npf.CREATOR);
                    } else if (c19 == 4) {
                        i = p6f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        p6f.y(parcel, readInt27);
                    } else {
                        bArr13 = p6f.b(parcel, readInt27);
                    }
                }
                p6f.m(parcel, z36);
                return new d5f(str27, npfVar, i, bArr13);
            case 27:
                int z37 = p6f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = p6f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = p6f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        p6f.y(parcel, readInt28);
                    } else {
                        i4 = p6f.u(parcel, readInt28);
                    }
                }
                p6f.m(parcel, z37);
                wf0 wf0Var = new wf0();
                wf0Var.a = str29;
                wf0Var.b = str28;
                wf0Var.c = i4;
                return wf0Var;
            case 28:
                int z38 = p6f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = p6f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = p6f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = p6f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        p6f.y(parcel, readInt29);
                    } else {
                        i16 = p6f.u(parcel, readInt29);
                    }
                }
                p6f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = p6f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = p6f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        p6f.y(parcel, readInt30);
                    } else {
                        str30 = p6f.h(parcel, readInt30);
                    }
                }
                p6f.m(parcel, z39);
                gic gicVar = new gic();
                gicVar.a = str31;
                gicVar.b = str30;
                return gicVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new op6[i];
            case 1:
                return new epe[i];
            case 2:
                return new sf0[i];
            case 3:
                return new tm6[i];
            case 4:
                return new ipe[i];
            case 5:
                return new x4f[i];
            case 6:
                return new nue[i];
            case 7:
                return new b88[i];
            case 8:
                return new wy9[i];
            case 9:
                return new rf0[i];
            case 10:
                return new sm6[i];
            case 11:
                return new que[i];
            case 12:
                return new y50[i];
            case 13:
                return new sue[i];
            case 14:
                return new oze[i];
            case 15:
                return new uf0[i];
            case 16:
                return new wsb[i];
            case 17:
                return new vze[i];
            case 18:
                return new z50[i];
            case 19:
                return new zze[i];
            case 20:
                return new y4f[i];
            case 21:
                return new tf0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new czb[i];
            case 24:
                return new uu2[i];
            case 25:
                return new a60[i];
            case 26:
                return new d5f[i];
            case 27:
                return new wf0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new gic[i];
        }
    }
}
