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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mve implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ mve(byte b) {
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
                int z3 = o7f.z(parcel);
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
                            latLng = (LatLng) o7f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = o7f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = o7f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = o7f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = o7f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = o7f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = o7f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = o7f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = o7f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = o7f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = o7f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = o7f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = o7f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = o7f.r(parcel, readInt);
                            break;
                        default:
                            o7f.y(parcel, readInt);
                            break;
                    }
                }
                o7f.m(parcel, z3);
                br6 br6Var = new br6();
                br6Var.e = 0.5f;
                br6Var.f = 1.0f;
                br6Var.n = true;
                br6Var.r = false;
                br6Var.s = 0.0f;
                br6Var.w = 0.5f;
                br6Var.x = 0.0f;
                br6Var.y = 1.0f;
                br6Var.a = latLng;
                br6Var.b = str;
                br6Var.c = str2;
                if (iBinder == null) {
                    br6Var.d = null;
                } else {
                    br6Var.d = new dl0(uy7.T(iBinder), (byte) 0);
                }
                br6Var.e = f3;
                br6Var.f = f4;
                br6Var.h = z4;
                br6Var.n = z5;
                br6Var.r = z6;
                br6Var.s = f5;
                br6Var.w = f;
                br6Var.x = f6;
                br6Var.y = f2;
                br6Var.E = f7;
                return br6Var;
            case 1:
                int z7 = o7f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = o7f.u(parcel, readInt2);
                    } else if (c != 3) {
                        o7f.y(parcel, readInt2);
                    } else {
                        z8 = o7f.n(parcel, readInt2);
                    }
                }
                o7f.m(parcel, z7);
                return new dqe(i2, z8);
            case 2:
                int z9 = o7f.z(parcel);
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
                            str9 = o7f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = o7f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = o7f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = o7f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = o7f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = o7f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = o7f.h(parcel, readInt3);
                            break;
                        default:
                            o7f.y(parcel, readInt3);
                            break;
                    }
                }
                o7f.m(parcel, z9);
                cg0 cg0Var = new cg0();
                cg0Var.a = str9;
                cg0Var.b = str3;
                cg0Var.c = str4;
                cg0Var.d = str5;
                cg0Var.e = str6;
                cg0Var.f = str7;
                cg0Var.h = str8;
                return cg0Var;
            case 3:
                int z10 = o7f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = o7f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = o7f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = o7f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = o7f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = o7f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = o7f.u(parcel, readInt4);
                            break;
                        default:
                            o7f.y(parcel, readInt4);
                            break;
                    }
                }
                o7f.m(parcel, z10);
                eo6 eo6Var = new eo6();
                eo6Var.a = i11;
                eo6Var.b = str11;
                eo6Var.c = d;
                eo6Var.d = str10;
                eo6Var.e = j;
                eo6Var.f = i;
                return eo6Var;
            case 4:
                int z11 = o7f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = o7f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        o7f.y(parcel, readInt5);
                    } else {
                        bArr = o7f.b(parcel, readInt5);
                    }
                }
                o7f.m(parcel, z11);
                return new gqe(z2, bArr == null ? null : loe.o(bArr.length, bArr));
            case 5:
                int z12 = o7f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = o7f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        o7f.y(parcel, readInt6);
                    } else {
                        z13 = o7f.n(parcel, readInt6);
                    }
                }
                o7f.m(parcel, z12);
                v5f v5fVar = new v5f();
                v5fVar.a = i10;
                v5fVar.b = z13;
                return v5fVar;
            case 6:
                int z14 = o7f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        o7f.y(parcel, readInt7);
                    } else {
                        bArr2 = o7f.b(parcel, readInt7);
                    }
                }
                o7f.m(parcel, z14);
                return new lve(bArr2);
            case 7:
                int z15 = o7f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = o7f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        o7f.y(parcel, readInt8);
                    } else {
                        f8 = o7f.s(parcel, readInt8);
                    }
                }
                o7f.m(parcel, z15);
                return new n98(i9, f8);
            case 8:
                int z16 = o7f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = o7f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) o7f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) o7f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = o7f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        o7f.y(parcel, readInt9);
                    } else {
                        bArr3 = o7f.b(parcel, readInt9);
                    }
                }
                o7f.m(parcel, z16);
                c0a c0aVar = new c0a();
                c0aVar.a = str12;
                c0aVar.b = dataHolder;
                c0aVar.c = parcelFileDescriptor;
                c0aVar.d = j;
                c0aVar.e = bArr3;
                return c0aVar;
            case 9:
                int z17 = o7f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = o7f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        o7f.y(parcel, readInt10);
                    } else {
                        d2 = o7f.q(parcel, readInt10);
                    }
                }
                o7f.m(parcel, z17);
                bg0 bg0Var = new bg0();
                bg0Var.a = d;
                bg0Var.b = d2;
                return bg0Var;
            case 10:
                int z18 = o7f.z(parcel);
                eo6 eo6Var2 = null;
                d0c d0cVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = o7f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        eo6Var2 = (eo6) o7f.g(parcel, readInt11, eo6.CREATOR);
                    } else if (c7 != 5) {
                        o7f.y(parcel, readInt11);
                    } else {
                        d0cVar = (d0c) o7f.g(parcel, readInt11, d0c.CREATOR);
                    }
                }
                o7f.m(parcel, z18);
                do6 do6Var = new do6();
                do6Var.a = str13;
                do6Var.b = eo6Var2;
                do6Var.c = d0cVar;
                return do6Var;
            case 11:
                int z19 = o7f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = o7f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = o7f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        o7f.y(parcel, readInt12);
                    } else {
                        str14 = o7f.h(parcel, readInt12);
                    }
                }
                o7f.m(parcel, z19);
                return new ove(b, b2, str14);
            case 12:
                int z20 = o7f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = o7f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = o7f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = o7f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = o7f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        o7f.y(parcel, readInt13);
                    } else {
                        bArr8 = o7f.b(parcel, readInt13);
                    }
                }
                o7f.m(parcel, z20);
                return new i60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = o7f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = o7f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = o7f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        o7f.y(parcel, readInt14);
                    } else {
                        str16 = o7f.h(parcel, readInt14);
                    }
                }
                o7f.m(parcel, z21);
                return new qve(str17, str15, str16);
            case 14:
                int z22 = o7f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = o7f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = o7f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = o7f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        o7f.y(parcel, readInt15);
                    } else {
                        i13 = o7f.u(parcel, readInt15);
                    }
                }
                o7f.m(parcel, z22);
                return new m0f(i8, i12, f9, i13);
            case 15:
                int z23 = o7f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = o7f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        o7f.y(parcel, readInt16);
                    } else {
                        str18 = o7f.h(parcel, readInt16);
                    }
                }
                o7f.m(parcel, z23);
                eg0 eg0Var = new eg0();
                eg0Var.a = str19;
                eg0Var.b = str18;
                return eg0Var;
            case 16:
                int z24 = o7f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = o7f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        o7f.y(parcel, readInt17);
                    } else {
                        str20 = o7f.h(parcel, readInt17);
                    }
                }
                o7f.m(parcel, z24);
                ztb ztbVar = new ztb();
                ztbVar.a = str21;
                ztbVar.b = str20;
                return ztbVar;
            case 17:
                int z25 = o7f.z(parcel);
                ib4[] ib4VarArr = null;
                dv2 dv2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = o7f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        ib4VarArr = (ib4[]) o7f.k(parcel, readInt18, ib4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = o7f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        o7f.y(parcel, readInt18);
                    } else {
                        dv2Var = (dv2) o7f.g(parcel, readInt18, dv2.CREATOR);
                    }
                }
                o7f.m(parcel, z25);
                t0f t0fVar = new t0f();
                t0fVar.a = bundle;
                t0fVar.b = ib4VarArr;
                t0fVar.c = i7;
                t0fVar.d = dv2Var;
                return t0fVar;
            case 18:
                int z26 = o7f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = o7f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = o7f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = o7f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        o7f.y(parcel, readInt19);
                    } else {
                        strArr = o7f.i(parcel, readInt19);
                    }
                }
                o7f.m(parcel, z26);
                return new j60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = o7f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        o7f.y(parcel, readInt20);
                    } else {
                        z = o7f.n(parcel, readInt20);
                    }
                }
                o7f.m(parcel, z27);
                return new x0f(z);
            case 20:
                int z28 = o7f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        o7f.y(parcel, readInt21);
                    } else {
                        bArr12 = o7f.b(parcel, readInt21);
                    }
                }
                o7f.m(parcel, z28);
                return new w5f(bArr12);
            case 21:
                int z29 = o7f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = o7f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        o7f.y(parcel, readInt22);
                    } else {
                        str22 = o7f.h(parcel, readInt22);
                    }
                }
                o7f.m(parcel, z29);
                dg0 dg0Var = new dg0();
                dg0Var.a = i6;
                dg0Var.b = str22;
                return dg0Var;
            case 22:
                int z30 = o7f.z(parcel);
                String str23 = null;
                jld jldVar = null;
                String str24 = null;
                tid tidVar = null;
                tid tidVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                qw5[] qw5VarArr = null;
                wa8 wa8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = o7f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = o7f.h(parcel, readInt23);
                            break;
                        case 4:
                            jldVar = (jld) o7f.g(parcel, readInt23, jld.CREATOR);
                            break;
                        case 5:
                            str24 = o7f.h(parcel, readInt23);
                            break;
                        case 6:
                            tidVar = (tid) o7f.g(parcel, readInt23, tid.CREATOR);
                            break;
                        case 7:
                            tidVar2 = (tid) o7f.g(parcel, readInt23, tid.CREATOR);
                            break;
                        case '\b':
                            strArr2 = o7f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) o7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) o7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            qw5VarArr = (qw5[]) o7f.k(parcel, readInt23, qw5.CREATOR);
                            break;
                        case '\f':
                            wa8Var = (wa8) o7f.g(parcel, readInt23, wa8.CREATOR);
                            break;
                        default:
                            o7f.y(parcel, readInt23);
                            break;
                    }
                }
                o7f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = jldVar;
                fullWallet.d = str24;
                fullWallet.e = tidVar;
                fullWallet.f = tidVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = qw5VarArr;
                fullWallet.w = wa8Var;
                return fullWallet;
            case 23:
                int z31 = o7f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = o7f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        o7f.y(parcel, readInt24);
                    } else {
                        j2 = o7f.w(parcel, readInt24);
                    }
                }
                o7f.m(parcel, z31);
                d0c d0cVar2 = new d0c();
                d0cVar2.a = j;
                d0cVar2.b = j2;
                return d0cVar2;
            case 24:
                int z32 = o7f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                yu9 yu9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            yu9Var = (yu9) o7f.g(parcel, readInt25, yu9.CREATOR);
                            break;
                        case 2:
                            z33 = o7f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = o7f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = o7f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = o7f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = o7f.d(parcel, readInt25);
                            break;
                        default:
                            o7f.y(parcel, readInt25);
                            break;
                    }
                }
                o7f.m(parcel, z32);
                return new dv2(yu9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = o7f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = o7f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = o7f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        o7f.y(parcel, readInt26);
                    } else {
                        i15 = o7f.u(parcel, readInt26);
                    }
                }
                o7f.m(parcel, z35);
                return new k60(i5, i15, str26);
            case 26:
                int z36 = o7f.z(parcel);
                mqf mqfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = o7f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        mqfVar = (mqf) o7f.g(parcel, readInt27, mqf.CREATOR);
                    } else if (c19 == 4) {
                        i = o7f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        o7f.y(parcel, readInt27);
                    } else {
                        bArr13 = o7f.b(parcel, readInt27);
                    }
                }
                o7f.m(parcel, z36);
                return new b6f(str27, mqfVar, i, bArr13);
            case 27:
                int z37 = o7f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = o7f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = o7f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        o7f.y(parcel, readInt28);
                    } else {
                        i4 = o7f.u(parcel, readInt28);
                    }
                }
                o7f.m(parcel, z37);
                gg0 gg0Var = new gg0();
                gg0Var.a = str29;
                gg0Var.b = str28;
                gg0Var.c = i4;
                return gg0Var;
            case 28:
                int z38 = o7f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = o7f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = o7f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = o7f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        o7f.y(parcel, readInt29);
                    } else {
                        i16 = o7f.u(parcel, readInt29);
                    }
                }
                o7f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = o7f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = o7f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        o7f.y(parcel, readInt30);
                    } else {
                        str30 = o7f.h(parcel, readInt30);
                    }
                }
                o7f.m(parcel, z39);
                gjc gjcVar = new gjc();
                gjcVar.a = str31;
                gjcVar.b = str30;
                return gjcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new br6[i];
            case 1:
                return new dqe[i];
            case 2:
                return new cg0[i];
            case 3:
                return new eo6[i];
            case 4:
                return new gqe[i];
            case 5:
                return new v5f[i];
            case 6:
                return new lve[i];
            case 7:
                return new n98[i];
            case 8:
                return new c0a[i];
            case 9:
                return new bg0[i];
            case 10:
                return new do6[i];
            case 11:
                return new ove[i];
            case 12:
                return new i60[i];
            case 13:
                return new qve[i];
            case 14:
                return new m0f[i];
            case 15:
                return new eg0[i];
            case 16:
                return new ztb[i];
            case 17:
                return new t0f[i];
            case 18:
                return new j60[i];
            case 19:
                return new x0f[i];
            case 20:
                return new w5f[i];
            case 21:
                return new dg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new d0c[i];
            case 24:
                return new dv2[i];
            case 25:
                return new k60[i];
            case 26:
                return new b6f[i];
            case 27:
                return new gg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new gjc[i];
        }
    }
}
