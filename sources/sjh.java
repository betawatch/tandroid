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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sjh implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sjh(byte b) {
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
                int z3 = uwh.z(parcel);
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
                            latLng = (LatLng) uwh.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = uwh.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = uwh.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = uwh.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = uwh.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = uwh.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = uwh.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = uwh.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = uwh.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = uwh.r(parcel, readInt);
                            break;
                        case '\f':
                            f = uwh.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = uwh.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = uwh.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = uwh.r(parcel, readInt);
                            break;
                        default:
                            uwh.y(parcel, readInt);
                            break;
                    }
                }
                uwh.m(parcel, z3);
                yr6 yr6Var = new yr6();
                yr6Var.e = 0.5f;
                yr6Var.f = 1.0f;
                yr6Var.n = true;
                yr6Var.r = false;
                yr6Var.s = 0.0f;
                yr6Var.w = 0.5f;
                yr6Var.x = 0.0f;
                yr6Var.y = 1.0f;
                yr6Var.a = latLng;
                yr6Var.b = str;
                yr6Var.c = str2;
                if (iBinder == null) {
                    yr6Var.d = null;
                } else {
                    yr6Var.d = new pp6(oz7.T(iBinder));
                }
                yr6Var.e = f3;
                yr6Var.f = f4;
                yr6Var.h = z4;
                yr6Var.n = z5;
                yr6Var.r = z6;
                yr6Var.s = f5;
                yr6Var.w = f;
                yr6Var.x = f6;
                yr6Var.y = f2;
                yr6Var.H = f7;
                return yr6Var;
            case 1:
                int z7 = uwh.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = uwh.u(parcel, readInt2);
                    } else if (c != 3) {
                        uwh.y(parcel, readInt2);
                    } else {
                        z8 = uwh.n(parcel, readInt2);
                    }
                }
                uwh.m(parcel, z7);
                return new jeh(i2, z8);
            case 2:
                int z9 = uwh.z(parcel);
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
                            str9 = uwh.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = uwh.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = uwh.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = uwh.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = uwh.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = uwh.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = uwh.h(parcel, readInt3);
                            break;
                        default:
                            uwh.y(parcel, readInt3);
                            break;
                    }
                }
                uwh.m(parcel, z9);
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
                int z10 = uwh.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = uwh.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = uwh.h(parcel, readInt4);
                            break;
                        case 4:
                            d = uwh.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = uwh.h(parcel, readInt4);
                            break;
                        case 6:
                            j = uwh.w(parcel, readInt4);
                            break;
                        case 7:
                            i = uwh.u(parcel, readInt4);
                            break;
                        default:
                            uwh.y(parcel, readInt4);
                            break;
                    }
                }
                uwh.m(parcel, z10);
                fp6 fp6Var = new fp6();
                fp6Var.a = i11;
                fp6Var.b = str11;
                fp6Var.c = d;
                fp6Var.d = str10;
                fp6Var.e = j;
                fp6Var.f = i;
                return fp6Var;
            case 4:
                int z11 = uwh.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = uwh.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        uwh.y(parcel, readInt5);
                    } else {
                        bArr = uwh.b(parcel, readInt5);
                    }
                }
                uwh.m(parcel, z11);
                return new meh(z2, bArr == null ? null : rch.o(bArr.length, bArr));
            case 5:
                int z12 = uwh.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = uwh.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        uwh.y(parcel, readInt6);
                    } else {
                        z13 = uwh.n(parcel, readInt6);
                    }
                }
                uwh.m(parcel, z12);
                auh auhVar = new auh();
                auhVar.a = i10;
                auhVar.b = z13;
                return auhVar;
            case 6:
                int z14 = uwh.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        uwh.y(parcel, readInt7);
                    } else {
                        bArr2 = uwh.b(parcel, readInt7);
                    }
                }
                uwh.m(parcel, z14);
                return new rjh(bArr2);
            case 7:
                int z15 = uwh.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = uwh.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        uwh.y(parcel, readInt8);
                    } else {
                        f8 = uwh.s(parcel, readInt8);
                    }
                }
                uwh.m(parcel, z15);
                return new la8(i9, f8);
            case 8:
                int z16 = uwh.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = uwh.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) uwh.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) uwh.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = uwh.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        uwh.y(parcel, readInt9);
                    } else {
                        bArr3 = uwh.b(parcel, readInt9);
                    }
                }
                uwh.m(parcel, z16);
                i0a i0aVar = new i0a();
                i0aVar.a = str12;
                i0aVar.b = dataHolder;
                i0aVar.c = parcelFileDescriptor;
                i0aVar.d = j;
                i0aVar.e = bArr3;
                return i0aVar;
            case 9:
                int z17 = uwh.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = uwh.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        uwh.y(parcel, readInt10);
                    } else {
                        d2 = uwh.q(parcel, readInt10);
                    }
                }
                uwh.m(parcel, z17);
                sg0 sg0Var = new sg0();
                sg0Var.a = d;
                sg0Var.b = d2;
                return sg0Var;
            case 10:
                int z18 = uwh.z(parcel);
                fp6 fp6Var2 = null;
                qme qmeVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = uwh.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        fp6Var2 = (fp6) uwh.g(parcel, readInt11, fp6.CREATOR);
                    } else if (c7 != 5) {
                        uwh.y(parcel, readInt11);
                    } else {
                        qmeVar = (qme) uwh.g(parcel, readInt11, qme.CREATOR);
                    }
                }
                uwh.m(parcel, z18);
                ep6 ep6Var = new ep6();
                ep6Var.a = str13;
                ep6Var.b = fp6Var2;
                ep6Var.c = qmeVar;
                return ep6Var;
            case 11:
                int z19 = uwh.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = uwh.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = uwh.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        uwh.y(parcel, readInt12);
                    } else {
                        str14 = uwh.h(parcel, readInt12);
                    }
                }
                uwh.m(parcel, z19);
                return new ujh(b, b2, str14);
            case 12:
                int z20 = uwh.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = uwh.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = uwh.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = uwh.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = uwh.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        uwh.y(parcel, readInt13);
                    } else {
                        bArr8 = uwh.b(parcel, readInt13);
                    }
                }
                uwh.m(parcel, z20);
                return new c70(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = uwh.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = uwh.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = uwh.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        uwh.y(parcel, readInt14);
                    } else {
                        str16 = uwh.h(parcel, readInt14);
                    }
                }
                uwh.m(parcel, z21);
                return new wjh(str17, str15, str16);
            case 14:
                int z22 = uwh.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = uwh.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = uwh.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = uwh.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        uwh.y(parcel, readInt15);
                    } else {
                        i13 = uwh.u(parcel, readInt15);
                    }
                }
                uwh.m(parcel, z22);
                return new roh(i8, i12, f9, i13);
            case 15:
                int z23 = uwh.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = uwh.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        uwh.y(parcel, readInt16);
                    } else {
                        str18 = uwh.h(parcel, readInt16);
                    }
                }
                uwh.m(parcel, z23);
                vg0 vg0Var = new vg0();
                vg0Var.a = str19;
                vg0Var.b = str18;
                return vg0Var;
            case 16:
                int z24 = uwh.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = uwh.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        uwh.y(parcel, readInt17);
                    } else {
                        str20 = uwh.h(parcel, readInt17);
                    }
                }
                uwh.m(parcel, z24);
                mge mgeVar = new mge();
                mgeVar.a = str21;
                mgeVar.b = str20;
                return mgeVar;
            case 17:
                int z25 = uwh.z(parcel);
                sc4[] sc4VarArr = null;
                xu2 xu2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = uwh.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        sc4VarArr = (sc4[]) uwh.k(parcel, readInt18, sc4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = uwh.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        uwh.y(parcel, readInt18);
                    } else {
                        xu2Var = (xu2) uwh.g(parcel, readInt18, xu2.CREATOR);
                    }
                }
                uwh.m(parcel, z25);
                yoh yohVar = new yoh();
                yohVar.a = bundle;
                yohVar.b = sc4VarArr;
                yohVar.c = i7;
                yohVar.d = xu2Var;
                return yohVar;
            case 18:
                int z26 = uwh.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = uwh.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = uwh.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = uwh.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        uwh.y(parcel, readInt19);
                    } else {
                        strArr = uwh.i(parcel, readInt19);
                    }
                }
                uwh.m(parcel, z26);
                return new d70(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = uwh.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        uwh.y(parcel, readInt20);
                    } else {
                        z = uwh.n(parcel, readInt20);
                    }
                }
                uwh.m(parcel, z27);
                return new cph(z);
            case 20:
                int z28 = uwh.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        uwh.y(parcel, readInt21);
                    } else {
                        bArr12 = uwh.b(parcel, readInt21);
                    }
                }
                uwh.m(parcel, z28);
                return new buh(bArr12);
            case 21:
                int z29 = uwh.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = uwh.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        uwh.y(parcel, readInt22);
                    } else {
                        str22 = uwh.h(parcel, readInt22);
                    }
                }
                uwh.m(parcel, z29);
                ug0 ug0Var = new ug0();
                ug0Var.a = i6;
                ug0Var.b = str22;
                return ug0Var;
            case 22:
                int z30 = uwh.z(parcel);
                String str23 = null;
                u9g u9gVar = null;
                String str24 = null;
                h7g h7gVar = null;
                h7g h7gVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                dy5[] dy5VarArr = null;
                ob8 ob8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = uwh.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = uwh.h(parcel, readInt23);
                            break;
                        case 4:
                            u9gVar = (u9g) uwh.g(parcel, readInt23, u9g.CREATOR);
                            break;
                        case 5:
                            str24 = uwh.h(parcel, readInt23);
                            break;
                        case 6:
                            h7gVar = (h7g) uwh.g(parcel, readInt23, h7g.CREATOR);
                            break;
                        case 7:
                            h7gVar2 = (h7g) uwh.g(parcel, readInt23, h7g.CREATOR);
                            break;
                        case '\b':
                            strArr2 = uwh.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) uwh.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) uwh.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            dy5VarArr = (dy5[]) uwh.k(parcel, readInt23, dy5.CREATOR);
                            break;
                        case '\f':
                            ob8Var = (ob8) uwh.g(parcel, readInt23, ob8.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt23);
                            break;
                    }
                }
                uwh.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = u9gVar;
                fullWallet.d = str24;
                fullWallet.e = h7gVar;
                fullWallet.f = h7gVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = dy5VarArr;
                fullWallet.w = ob8Var;
                return fullWallet;
            case 23:
                int z31 = uwh.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = uwh.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        uwh.y(parcel, readInt24);
                    } else {
                        j2 = uwh.w(parcel, readInt24);
                    }
                }
                uwh.m(parcel, z31);
                qme qmeVar2 = new qme();
                qmeVar2.a = j;
                qmeVar2.b = j2;
                return qmeVar2;
            case 24:
                int z32 = uwh.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                zu9 zu9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            zu9Var = (zu9) uwh.g(parcel, readInt25, zu9.CREATOR);
                            break;
                        case 2:
                            z33 = uwh.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = uwh.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = uwh.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = uwh.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = uwh.d(parcel, readInt25);
                            break;
                        default:
                            uwh.y(parcel, readInt25);
                            break;
                    }
                }
                uwh.m(parcel, z32);
                return new xu2(zu9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = uwh.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = uwh.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = uwh.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        uwh.y(parcel, readInt26);
                    } else {
                        i15 = uwh.u(parcel, readInt26);
                    }
                }
                uwh.m(parcel, z35);
                return new e70(i5, i15, str26);
            case 26:
                int z36 = uwh.z(parcel);
                rei reiVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = uwh.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        reiVar = (rei) uwh.g(parcel, readInt27, rei.CREATOR);
                    } else if (c19 == 4) {
                        i = uwh.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        uwh.y(parcel, readInt27);
                    } else {
                        bArr13 = uwh.b(parcel, readInt27);
                    }
                }
                uwh.m(parcel, z36);
                return new guh(str27, reiVar, i, bArr13);
            case 27:
                int z37 = uwh.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = uwh.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = uwh.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        uwh.y(parcel, readInt28);
                    } else {
                        i4 = uwh.u(parcel, readInt28);
                    }
                }
                uwh.m(parcel, z37);
                xg0 xg0Var = new xg0();
                xg0Var.a = str29;
                xg0Var.b = str28;
                xg0Var.c = i4;
                return xg0Var;
            case 28:
                int z38 = uwh.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = uwh.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = uwh.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = uwh.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        uwh.y(parcel, readInt29);
                    } else {
                        i16 = uwh.u(parcel, readInt29);
                    }
                }
                uwh.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = uwh.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = uwh.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        uwh.y(parcel, readInt30);
                    } else {
                        str30 = uwh.h(parcel, readInt30);
                    }
                }
                uwh.m(parcel, z39);
                v5f v5fVar = new v5f();
                v5fVar.a = str31;
                v5fVar.b = str30;
                return v5fVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new yr6[i];
            case 1:
                return new jeh[i];
            case 2:
                return new tg0[i];
            case 3:
                return new fp6[i];
            case 4:
                return new meh[i];
            case 5:
                return new auh[i];
            case 6:
                return new rjh[i];
            case 7:
                return new la8[i];
            case 8:
                return new i0a[i];
            case 9:
                return new sg0[i];
            case 10:
                return new ep6[i];
            case 11:
                return new ujh[i];
            case 12:
                return new c70[i];
            case 13:
                return new wjh[i];
            case 14:
                return new roh[i];
            case 15:
                return new vg0[i];
            case 16:
                return new mge[i];
            case 17:
                return new yoh[i];
            case 18:
                return new d70[i];
            case 19:
                return new cph[i];
            case 20:
                return new buh[i];
            case 21:
                return new ug0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new qme[i];
            case 24:
                return new xu2[i];
            case 25:
                return new e70[i];
            case 26:
                return new guh[i];
            case 27:
                return new xg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new v5f[i];
        }
    }
}
