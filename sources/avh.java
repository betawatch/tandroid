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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class avh implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ avh(byte b) {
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
                int z3 = n8i.z(parcel);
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
                            latLng = (LatLng) n8i.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = n8i.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = n8i.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = n8i.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = n8i.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = n8i.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = n8i.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = n8i.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = n8i.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = n8i.r(parcel, readInt);
                            break;
                        case '\f':
                            f = n8i.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = n8i.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = n8i.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = n8i.r(parcel, readInt);
                            break;
                        default:
                            n8i.y(parcel, readInt);
                            break;
                    }
                }
                n8i.m(parcel, z3);
                kp6 kp6Var = new kp6();
                kp6Var.e = 0.5f;
                kp6Var.f = 1.0f;
                kp6Var.n = true;
                kp6Var.r = false;
                kp6Var.s = 0.0f;
                kp6Var.w = 0.5f;
                kp6Var.x = 0.0f;
                kp6Var.y = 1.0f;
                kp6Var.a = latLng;
                kp6Var.b = str;
                kp6Var.c = str2;
                if (iBinder == null) {
                    kp6Var.d = null;
                } else {
                    kp6Var.d = new tm6(nw7.T(iBinder));
                }
                kp6Var.e = f3;
                kp6Var.f = f4;
                kp6Var.h = z4;
                kp6Var.n = z5;
                kp6Var.r = z6;
                kp6Var.s = f5;
                kp6Var.w = f;
                kp6Var.x = f6;
                kp6Var.y = f2;
                kp6Var.H = f7;
                return kp6Var;
            case 1:
                int z7 = n8i.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = n8i.u(parcel, readInt2);
                    } else if (c != 3) {
                        n8i.y(parcel, readInt2);
                    } else {
                        z8 = n8i.n(parcel, readInt2);
                    }
                }
                n8i.m(parcel, z7);
                return new rph(i2, z8);
            case 2:
                int z9 = n8i.z(parcel);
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
                            str9 = n8i.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = n8i.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = n8i.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = n8i.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = n8i.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = n8i.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = n8i.h(parcel, readInt3);
                            break;
                        default:
                            n8i.y(parcel, readInt3);
                            break;
                    }
                }
                n8i.m(parcel, z9);
                ng0 ng0Var = new ng0();
                ng0Var.a = str9;
                ng0Var.b = str3;
                ng0Var.c = str4;
                ng0Var.d = str5;
                ng0Var.e = str6;
                ng0Var.f = str7;
                ng0Var.h = str8;
                return ng0Var;
            case 3:
                int z10 = n8i.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = n8i.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = n8i.h(parcel, readInt4);
                            break;
                        case 4:
                            d = n8i.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = n8i.h(parcel, readInt4);
                            break;
                        case 6:
                            j = n8i.w(parcel, readInt4);
                            break;
                        case 7:
                            i = n8i.u(parcel, readInt4);
                            break;
                        default:
                            n8i.y(parcel, readInt4);
                            break;
                    }
                }
                n8i.m(parcel, z10);
                jm6 jm6Var = new jm6();
                jm6Var.a = i11;
                jm6Var.b = str11;
                jm6Var.c = d;
                jm6Var.d = str10;
                jm6Var.e = j;
                jm6Var.f = i;
                return jm6Var;
            case 4:
                int z11 = n8i.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = n8i.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        n8i.y(parcel, readInt5);
                    } else {
                        bArr = n8i.b(parcel, readInt5);
                    }
                }
                n8i.m(parcel, z11);
                return new uph(z2, bArr == null ? null : znh.o(bArr.length, bArr));
            case 5:
                int z12 = n8i.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = n8i.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        n8i.y(parcel, readInt6);
                    } else {
                        z13 = n8i.n(parcel, readInt6);
                    }
                }
                n8i.m(parcel, z12);
                i5i i5iVar = new i5i();
                i5iVar.a = i10;
                i5iVar.b = z13;
                return i5iVar;
            case 6:
                int z14 = n8i.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        n8i.y(parcel, readInt7);
                    } else {
                        bArr2 = n8i.b(parcel, readInt7);
                    }
                }
                n8i.m(parcel, z14);
                return new zuh(bArr2);
            case 7:
                int z15 = n8i.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = n8i.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        n8i.y(parcel, readInt8);
                    } else {
                        f8 = n8i.s(parcel, readInt8);
                    }
                }
                n8i.m(parcel, z15);
                return new n78(i9, f8);
            case 8:
                int z16 = n8i.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = n8i.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) n8i.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) n8i.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = n8i.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        n8i.y(parcel, readInt9);
                    } else {
                        bArr3 = n8i.b(parcel, readInt9);
                    }
                }
                n8i.m(parcel, z16);
                dw9 dw9Var = new dw9();
                dw9Var.a = str12;
                dw9Var.b = dataHolder;
                dw9Var.c = parcelFileDescriptor;
                dw9Var.d = j;
                dw9Var.e = bArr3;
                return dw9Var;
            case 9:
                int z17 = n8i.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = n8i.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        n8i.y(parcel, readInt10);
                    } else {
                        d2 = n8i.q(parcel, readInt10);
                    }
                }
                n8i.m(parcel, z17);
                mg0 mg0Var = new mg0();
                mg0Var.a = d;
                mg0Var.b = d2;
                return mg0Var;
            case 10:
                int z18 = n8i.z(parcel);
                jm6 jm6Var2 = null;
                nye nyeVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = n8i.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        jm6Var2 = (jm6) n8i.g(parcel, readInt11, jm6.CREATOR);
                    } else if (c7 != 5) {
                        n8i.y(parcel, readInt11);
                    } else {
                        nyeVar = (nye) n8i.g(parcel, readInt11, nye.CREATOR);
                    }
                }
                n8i.m(parcel, z18);
                im6 im6Var = new im6();
                im6Var.a = str13;
                im6Var.b = jm6Var2;
                im6Var.c = nyeVar;
                return im6Var;
            case 11:
                int z19 = n8i.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = n8i.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = n8i.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        n8i.y(parcel, readInt12);
                    } else {
                        str14 = n8i.h(parcel, readInt12);
                    }
                }
                n8i.m(parcel, z19);
                return new cvh(b, b2, str14);
            case 12:
                int z20 = n8i.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = n8i.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = n8i.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = n8i.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = n8i.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        n8i.y(parcel, readInt13);
                    } else {
                        bArr8 = n8i.b(parcel, readInt13);
                    }
                }
                n8i.m(parcel, z20);
                return new x60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = n8i.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = n8i.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = n8i.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        n8i.y(parcel, readInt14);
                    } else {
                        str16 = n8i.h(parcel, readInt14);
                    }
                }
                n8i.m(parcel, z21);
                return new evh(str17, str15, str16);
            case 14:
                int z22 = n8i.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = n8i.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = n8i.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = n8i.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        n8i.y(parcel, readInt15);
                    } else {
                        i13 = n8i.u(parcel, readInt15);
                    }
                }
                n8i.m(parcel, z22);
                return new zzh(i8, i12, f9, i13);
            case 15:
                int z23 = n8i.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = n8i.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        n8i.y(parcel, readInt16);
                    } else {
                        str18 = n8i.h(parcel, readInt16);
                    }
                }
                n8i.m(parcel, z23);
                pg0 pg0Var = new pg0();
                pg0Var.a = str19;
                pg0Var.b = str18;
                return pg0Var;
            case 16:
                int z24 = n8i.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = n8i.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        n8i.y(parcel, readInt17);
                    } else {
                        str20 = n8i.h(parcel, readInt17);
                    }
                }
                n8i.m(parcel, z24);
                kse kseVar = new kse();
                kseVar.a = str21;
                kseVar.b = str20;
                return kseVar;
            case 17:
                int z25 = n8i.z(parcel);
                sa4[] sa4VarArr = null;
                it2 it2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = n8i.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        sa4VarArr = (sa4[]) n8i.k(parcel, readInt18, sa4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = n8i.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        n8i.y(parcel, readInt18);
                    } else {
                        it2Var = (it2) n8i.g(parcel, readInt18, it2.CREATOR);
                    }
                }
                n8i.m(parcel, z25);
                g0i g0iVar = new g0i();
                g0iVar.a = bundle;
                g0iVar.b = sa4VarArr;
                g0iVar.c = i7;
                g0iVar.d = it2Var;
                return g0iVar;
            case 18:
                int z26 = n8i.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = n8i.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = n8i.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = n8i.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        n8i.y(parcel, readInt19);
                    } else {
                        strArr = n8i.i(parcel, readInt19);
                    }
                }
                n8i.m(parcel, z26);
                return new y60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = n8i.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        n8i.y(parcel, readInt20);
                    } else {
                        z = n8i.n(parcel, readInt20);
                    }
                }
                n8i.m(parcel, z27);
                return new k0i(z);
            case 20:
                int z28 = n8i.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        n8i.y(parcel, readInt21);
                    } else {
                        bArr12 = n8i.b(parcel, readInt21);
                    }
                }
                n8i.m(parcel, z28);
                return new j5i(bArr12);
            case 21:
                int z29 = n8i.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = n8i.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        n8i.y(parcel, readInt22);
                    } else {
                        str22 = n8i.h(parcel, readInt22);
                    }
                }
                n8i.m(parcel, z29);
                og0 og0Var = new og0();
                og0Var.a = i6;
                og0Var.b = str22;
                return og0Var;
            case 22:
                int z30 = n8i.z(parcel);
                String str23 = null;
                dlg dlgVar = null;
                String str24 = null;
                rig rigVar = null;
                rig rigVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                uu5[] uu5VarArr = null;
                t88 t88Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = n8i.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = n8i.h(parcel, readInt23);
                            break;
                        case 4:
                            dlgVar = (dlg) n8i.g(parcel, readInt23, dlg.CREATOR);
                            break;
                        case 5:
                            str24 = n8i.h(parcel, readInt23);
                            break;
                        case 6:
                            rigVar = (rig) n8i.g(parcel, readInt23, rig.CREATOR);
                            break;
                        case 7:
                            rigVar2 = (rig) n8i.g(parcel, readInt23, rig.CREATOR);
                            break;
                        case '\b':
                            strArr2 = n8i.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) n8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) n8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            uu5VarArr = (uu5[]) n8i.k(parcel, readInt23, uu5.CREATOR);
                            break;
                        case '\f':
                            t88Var = (t88) n8i.g(parcel, readInt23, t88.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt23);
                            break;
                    }
                }
                n8i.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = dlgVar;
                fullWallet.d = str24;
                fullWallet.e = rigVar;
                fullWallet.f = rigVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = uu5VarArr;
                fullWallet.w = t88Var;
                return fullWallet;
            case 23:
                int z31 = n8i.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = n8i.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        n8i.y(parcel, readInt24);
                    } else {
                        j2 = n8i.w(parcel, readInt24);
                    }
                }
                n8i.m(parcel, z31);
                nye nyeVar2 = new nye();
                nyeVar2.a = j;
                nyeVar2.b = j2;
                return nyeVar2;
            case 24:
                int z32 = n8i.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                uq9 uq9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            uq9Var = (uq9) n8i.g(parcel, readInt25, uq9.CREATOR);
                            break;
                        case 2:
                            z33 = n8i.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = n8i.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = n8i.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = n8i.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = n8i.d(parcel, readInt25);
                            break;
                        default:
                            n8i.y(parcel, readInt25);
                            break;
                    }
                }
                n8i.m(parcel, z32);
                return new it2(uq9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = n8i.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = n8i.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = n8i.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        n8i.y(parcel, readInt26);
                    } else {
                        i15 = n8i.u(parcel, readInt26);
                    }
                }
                n8i.m(parcel, z35);
                return new z60(i5, i15, str26);
            case 26:
                int z36 = n8i.z(parcel);
                wpi wpiVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = n8i.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        wpiVar = (wpi) n8i.g(parcel, readInt27, wpi.CREATOR);
                    } else if (c19 == 4) {
                        i = n8i.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        n8i.y(parcel, readInt27);
                    } else {
                        bArr13 = n8i.b(parcel, readInt27);
                    }
                }
                n8i.m(parcel, z36);
                return new o5i(str27, wpiVar, i, bArr13);
            case 27:
                int z37 = n8i.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = n8i.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = n8i.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        n8i.y(parcel, readInt28);
                    } else {
                        i4 = n8i.u(parcel, readInt28);
                    }
                }
                n8i.m(parcel, z37);
                rg0 rg0Var = new rg0();
                rg0Var.a = str29;
                rg0Var.b = str28;
                rg0Var.c = i4;
                return rg0Var;
            case 28:
                int z38 = n8i.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = n8i.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = n8i.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = n8i.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        n8i.y(parcel, readInt29);
                    } else {
                        i16 = n8i.u(parcel, readInt29);
                    }
                }
                n8i.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = n8i.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = n8i.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        n8i.y(parcel, readInt30);
                    } else {
                        str30 = n8i.h(parcel, readInt30);
                    }
                }
                n8i.m(parcel, z39);
                thf thfVar = new thf();
                thfVar.a = str31;
                thfVar.b = str30;
                return thfVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kp6[i];
            case 1:
                return new rph[i];
            case 2:
                return new ng0[i];
            case 3:
                return new jm6[i];
            case 4:
                return new uph[i];
            case 5:
                return new i5i[i];
            case 6:
                return new zuh[i];
            case 7:
                return new n78[i];
            case 8:
                return new dw9[i];
            case 9:
                return new mg0[i];
            case 10:
                return new im6[i];
            case 11:
                return new cvh[i];
            case 12:
                return new x60[i];
            case 13:
                return new evh[i];
            case 14:
                return new zzh[i];
            case 15:
                return new pg0[i];
            case 16:
                return new kse[i];
            case 17:
                return new g0i[i];
            case 18:
                return new y60[i];
            case 19:
                return new k0i[i];
            case 20:
                return new j5i[i];
            case 21:
                return new og0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new nye[i];
            case 24:
                return new it2[i];
            case 25:
                return new z60[i];
            case 26:
                return new o5i[i];
            case 27:
                return new rg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new thf[i];
        }
    }
}
