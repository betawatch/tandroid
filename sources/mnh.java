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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mnh implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ mnh(byte b) {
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
                int z3 = m0i.z(parcel);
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
                            latLng = (LatLng) m0i.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = m0i.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = m0i.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = m0i.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = m0i.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = m0i.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = m0i.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = m0i.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = m0i.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = m0i.r(parcel, readInt);
                            break;
                        case '\f':
                            f = m0i.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = m0i.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = m0i.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = m0i.r(parcel, readInt);
                            break;
                        default:
                            m0i.y(parcel, readInt);
                            break;
                    }
                }
                m0i.m(parcel, z3);
                ft6 ft6Var = new ft6();
                ft6Var.e = 0.5f;
                ft6Var.f = 1.0f;
                ft6Var.n = true;
                ft6Var.r = false;
                ft6Var.s = 0.0f;
                ft6Var.w = 0.5f;
                ft6Var.x = 0.0f;
                ft6Var.y = 1.0f;
                ft6Var.a = latLng;
                ft6Var.b = str;
                ft6Var.c = str2;
                if (iBinder == null) {
                    ft6Var.d = null;
                } else {
                    ft6Var.d = new kq6(u08.T(iBinder));
                }
                ft6Var.e = f3;
                ft6Var.f = f4;
                ft6Var.h = z4;
                ft6Var.n = z5;
                ft6Var.r = z6;
                ft6Var.s = f5;
                ft6Var.w = f;
                ft6Var.x = f6;
                ft6Var.y = f2;
                ft6Var.H = f7;
                return ft6Var;
            case 1:
                int z7 = m0i.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = m0i.u(parcel, readInt2);
                    } else if (c != 3) {
                        m0i.y(parcel, readInt2);
                    } else {
                        z8 = m0i.n(parcel, readInt2);
                    }
                }
                m0i.m(parcel, z7);
                return new dih(i2, z8);
            case 2:
                int z9 = m0i.z(parcel);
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
                            str9 = m0i.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = m0i.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = m0i.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = m0i.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = m0i.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = m0i.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = m0i.h(parcel, readInt3);
                            break;
                        default:
                            m0i.y(parcel, readInt3);
                            break;
                    }
                }
                m0i.m(parcel, z9);
                tg0 tg0Var = new tg0();
                tg0Var.a = str9;
                tg0Var.b = str3;
                tg0Var.c = str4;
                tg0Var.d = str5;
                tg0Var.e = str6;
                tg0Var.f = str7;
                tg0Var.h = str8;
                return tg0Var;
            case 3:
                int z10 = m0i.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = m0i.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = m0i.h(parcel, readInt4);
                            break;
                        case 4:
                            d = m0i.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = m0i.h(parcel, readInt4);
                            break;
                        case 6:
                            j = m0i.w(parcel, readInt4);
                            break;
                        case 7:
                            i = m0i.u(parcel, readInt4);
                            break;
                        default:
                            m0i.y(parcel, readInt4);
                            break;
                    }
                }
                m0i.m(parcel, z10);
                aq6 aq6Var = new aq6();
                aq6Var.a = i11;
                aq6Var.b = str11;
                aq6Var.c = d;
                aq6Var.d = str10;
                aq6Var.e = j;
                aq6Var.f = i;
                return aq6Var;
            case 4:
                int z11 = m0i.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = m0i.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        m0i.y(parcel, readInt5);
                    } else {
                        bArr = m0i.b(parcel, readInt5);
                    }
                }
                m0i.m(parcel, z11);
                return new gih(z2, bArr == null ? null : lgh.o(bArr.length, bArr));
            case 5:
                int z12 = m0i.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = m0i.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        m0i.y(parcel, readInt6);
                    } else {
                        z13 = m0i.n(parcel, readInt6);
                    }
                }
                m0i.m(parcel, z12);
                uxh uxhVar = new uxh();
                uxhVar.a = i10;
                uxhVar.b = z13;
                return uxhVar;
            case 6:
                int z14 = m0i.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        m0i.y(parcel, readInt7);
                    } else {
                        bArr2 = m0i.b(parcel, readInt7);
                    }
                }
                m0i.m(parcel, z14);
                return new lnh(bArr2);
            case 7:
                int z15 = m0i.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = m0i.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        m0i.y(parcel, readInt8);
                    } else {
                        f8 = m0i.s(parcel, readInt8);
                    }
                }
                m0i.m(parcel, z15);
                return new dc8(i9, f8);
            case 8:
                int z16 = m0i.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = m0i.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) m0i.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) m0i.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = m0i.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        m0i.y(parcel, readInt9);
                    } else {
                        bArr3 = m0i.b(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z16);
                b2a b2aVar = new b2a();
                b2aVar.a = str12;
                b2aVar.b = dataHolder;
                b2aVar.c = parcelFileDescriptor;
                b2aVar.d = j;
                b2aVar.e = bArr3;
                return b2aVar;
            case 9:
                int z17 = m0i.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = m0i.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        m0i.y(parcel, readInt10);
                    } else {
                        d2 = m0i.q(parcel, readInt10);
                    }
                }
                m0i.m(parcel, z17);
                sg0 sg0Var = new sg0();
                sg0Var.a = d;
                sg0Var.b = d2;
                return sg0Var;
            case 10:
                int z18 = m0i.z(parcel);
                aq6 aq6Var2 = null;
                rpe rpeVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = m0i.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        aq6Var2 = (aq6) m0i.g(parcel, readInt11, aq6.CREATOR);
                    } else if (c7 != 5) {
                        m0i.y(parcel, readInt11);
                    } else {
                        rpeVar = (rpe) m0i.g(parcel, readInt11, rpe.CREATOR);
                    }
                }
                m0i.m(parcel, z18);
                zp6 zp6Var = new zp6();
                zp6Var.a = str13;
                zp6Var.b = aq6Var2;
                zp6Var.c = rpeVar;
                return zp6Var;
            case 11:
                int z19 = m0i.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = m0i.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = m0i.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        m0i.y(parcel, readInt12);
                    } else {
                        str14 = m0i.h(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z19);
                return new onh(b, b2, str14);
            case 12:
                int z20 = m0i.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = m0i.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = m0i.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = m0i.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = m0i.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        m0i.y(parcel, readInt13);
                    } else {
                        bArr8 = m0i.b(parcel, readInt13);
                    }
                }
                m0i.m(parcel, z20);
                return new c70(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = m0i.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = m0i.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = m0i.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        m0i.y(parcel, readInt14);
                    } else {
                        str16 = m0i.h(parcel, readInt14);
                    }
                }
                m0i.m(parcel, z21);
                return new qnh(str17, str15, str16);
            case 14:
                int z22 = m0i.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = m0i.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = m0i.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = m0i.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        m0i.y(parcel, readInt15);
                    } else {
                        i13 = m0i.u(parcel, readInt15);
                    }
                }
                m0i.m(parcel, z22);
                return new lsh(i8, i12, f9, i13);
            case 15:
                int z23 = m0i.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = m0i.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        m0i.y(parcel, readInt16);
                    } else {
                        str18 = m0i.h(parcel, readInt16);
                    }
                }
                m0i.m(parcel, z23);
                vg0 vg0Var = new vg0();
                vg0Var.a = str19;
                vg0Var.b = str18;
                return vg0Var;
            case 16:
                int z24 = m0i.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = m0i.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        m0i.y(parcel, readInt17);
                    } else {
                        str20 = m0i.h(parcel, readInt17);
                    }
                }
                m0i.m(parcel, z24);
                ije ijeVar = new ije();
                ijeVar.a = str21;
                ijeVar.b = str20;
                return ijeVar;
            case 17:
                int z25 = m0i.z(parcel);
                tc4[] tc4VarArr = null;
                yu2 yu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = m0i.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        tc4VarArr = (tc4[]) m0i.k(parcel, readInt18, tc4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = m0i.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        m0i.y(parcel, readInt18);
                    } else {
                        yu2Var = (yu2) m0i.g(parcel, readInt18, yu2.CREATOR);
                    }
                }
                m0i.m(parcel, z25);
                ssh sshVar = new ssh();
                sshVar.a = bundle;
                sshVar.b = tc4VarArr;
                sshVar.c = i7;
                sshVar.d = yu2Var;
                return sshVar;
            case 18:
                int z26 = m0i.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = m0i.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = m0i.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = m0i.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        m0i.y(parcel, readInt19);
                    } else {
                        strArr = m0i.i(parcel, readInt19);
                    }
                }
                m0i.m(parcel, z26);
                return new d70(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = m0i.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        m0i.y(parcel, readInt20);
                    } else {
                        z = m0i.n(parcel, readInt20);
                    }
                }
                m0i.m(parcel, z27);
                return new wsh(z);
            case 20:
                int z28 = m0i.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        m0i.y(parcel, readInt21);
                    } else {
                        bArr12 = m0i.b(parcel, readInt21);
                    }
                }
                m0i.m(parcel, z28);
                return new vxh(bArr12);
            case 21:
                int z29 = m0i.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = m0i.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        m0i.y(parcel, readInt22);
                    } else {
                        str22 = m0i.h(parcel, readInt22);
                    }
                }
                m0i.m(parcel, z29);
                ug0 ug0Var = new ug0();
                ug0Var.a = i6;
                ug0Var.b = str22;
                return ug0Var;
            case 22:
                int z30 = m0i.z(parcel);
                String str23 = null;
                odg odgVar = null;
                String str24 = null;
                bbg bbgVar = null;
                bbg bbgVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ey5[] ey5VarArr = null;
                id8 id8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = m0i.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = m0i.h(parcel, readInt23);
                            break;
                        case 4:
                            odgVar = (odg) m0i.g(parcel, readInt23, odg.CREATOR);
                            break;
                        case 5:
                            str24 = m0i.h(parcel, readInt23);
                            break;
                        case 6:
                            bbgVar = (bbg) m0i.g(parcel, readInt23, bbg.CREATOR);
                            break;
                        case 7:
                            bbgVar2 = (bbg) m0i.g(parcel, readInt23, bbg.CREATOR);
                            break;
                        case '\b':
                            strArr2 = m0i.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) m0i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) m0i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            ey5VarArr = (ey5[]) m0i.k(parcel, readInt23, ey5.CREATOR);
                            break;
                        case '\f':
                            id8Var = (id8) m0i.g(parcel, readInt23, id8.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt23);
                            break;
                    }
                }
                m0i.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = odgVar;
                fullWallet.d = str24;
                fullWallet.e = bbgVar;
                fullWallet.f = bbgVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = ey5VarArr;
                fullWallet.w = id8Var;
                return fullWallet;
            case 23:
                int z31 = m0i.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = m0i.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        m0i.y(parcel, readInt24);
                    } else {
                        j2 = m0i.w(parcel, readInt24);
                    }
                }
                m0i.m(parcel, z31);
                rpe rpeVar2 = new rpe();
                rpeVar2.a = j;
                rpeVar2.b = j2;
                return rpeVar2;
            case 24:
                int z32 = m0i.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                tw9 tw9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            tw9Var = (tw9) m0i.g(parcel, readInt25, tw9.CREATOR);
                            break;
                        case 2:
                            z33 = m0i.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = m0i.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = m0i.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = m0i.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = m0i.d(parcel, readInt25);
                            break;
                        default:
                            m0i.y(parcel, readInt25);
                            break;
                    }
                }
                m0i.m(parcel, z32);
                return new yu2(tw9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = m0i.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = m0i.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = m0i.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        m0i.y(parcel, readInt26);
                    } else {
                        i15 = m0i.u(parcel, readInt26);
                    }
                }
                m0i.m(parcel, z35);
                return new e70(i5, i15, str26);
            case 26:
                int z36 = m0i.z(parcel);
                lii liiVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = m0i.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        liiVar = (lii) m0i.g(parcel, readInt27, lii.CREATOR);
                    } else if (c19 == 4) {
                        i = m0i.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        m0i.y(parcel, readInt27);
                    } else {
                        bArr13 = m0i.b(parcel, readInt27);
                    }
                }
                m0i.m(parcel, z36);
                return new ayh(str27, liiVar, i, bArr13);
            case 27:
                int z37 = m0i.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = m0i.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = m0i.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        m0i.y(parcel, readInt28);
                    } else {
                        i4 = m0i.u(parcel, readInt28);
                    }
                }
                m0i.m(parcel, z37);
                xg0 xg0Var = new xg0();
                xg0Var.a = str29;
                xg0Var.b = str28;
                xg0Var.c = i4;
                return xg0Var;
            case 28:
                int z38 = m0i.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = m0i.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = m0i.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = m0i.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        m0i.y(parcel, readInt29);
                    } else {
                        i16 = m0i.u(parcel, readInt29);
                    }
                }
                m0i.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = m0i.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = m0i.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        m0i.y(parcel, readInt30);
                    } else {
                        str30 = m0i.h(parcel, readInt30);
                    }
                }
                m0i.m(parcel, z39);
                n9f n9fVar = new n9f();
                n9fVar.a = str31;
                n9fVar.b = str30;
                return n9fVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ft6[i];
            case 1:
                return new dih[i];
            case 2:
                return new tg0[i];
            case 3:
                return new aq6[i];
            case 4:
                return new gih[i];
            case 5:
                return new uxh[i];
            case 6:
                return new lnh[i];
            case 7:
                return new dc8[i];
            case 8:
                return new b2a[i];
            case 9:
                return new sg0[i];
            case 10:
                return new zp6[i];
            case 11:
                return new onh[i];
            case 12:
                return new c70[i];
            case 13:
                return new qnh[i];
            case 14:
                return new lsh[i];
            case 15:
                return new vg0[i];
            case 16:
                return new ije[i];
            case 17:
                return new ssh[i];
            case 18:
                return new d70[i];
            case 19:
                return new wsh[i];
            case 20:
                return new vxh[i];
            case 21:
                return new ug0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new rpe[i];
            case 24:
                return new yu2[i];
            case 25:
                return new e70[i];
            case 26:
                return new ayh[i];
            case 27:
                return new xg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new n9f[i];
        }
    }
}
