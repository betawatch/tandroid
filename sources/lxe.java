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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lxe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ lxe(byte b) {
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
                int z3 = p9f.z(parcel);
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
                            latLng = (LatLng) p9f.g(parcel, readInt, LatLng.CREATOR);
                            break;
                        case 3:
                            str = p9f.h(parcel, readInt);
                            break;
                        case 4:
                            str2 = p9f.h(parcel, readInt);
                            break;
                        case 5:
                            iBinder = p9f.t(parcel, readInt);
                            break;
                        case 6:
                            f3 = p9f.r(parcel, readInt);
                            break;
                        case 7:
                            f4 = p9f.r(parcel, readInt);
                            break;
                        case '\b':
                            z4 = p9f.n(parcel, readInt);
                            break;
                        case '\t':
                            z5 = p9f.n(parcel, readInt);
                            break;
                        case '\n':
                            z6 = p9f.n(parcel, readInt);
                            break;
                        case 11:
                            f5 = p9f.r(parcel, readInt);
                            break;
                        case '\f':
                            f = p9f.r(parcel, readInt);
                            break;
                        case '\r':
                            f6 = p9f.r(parcel, readInt);
                            break;
                        case 14:
                            f2 = p9f.r(parcel, readInt);
                            break;
                        case 15:
                            f7 = p9f.r(parcel, readInt);
                            break;
                        default:
                            p9f.y(parcel, readInt);
                            break;
                    }
                }
                p9f.m(parcel, z3);
                zr6 zr6Var = new zr6();
                zr6Var.e = 0.5f;
                zr6Var.f = 1.0f;
                zr6Var.n = true;
                zr6Var.r = false;
                zr6Var.s = 0.0f;
                zr6Var.w = 0.5f;
                zr6Var.x = 0.0f;
                zr6Var.y = 1.0f;
                zr6Var.a = latLng;
                zr6Var.b = str;
                zr6Var.c = str2;
                if (iBinder == null) {
                    zr6Var.d = null;
                } else {
                    zr6Var.d = new el0(kz7.T(iBinder), (byte) 0);
                }
                zr6Var.e = f3;
                zr6Var.f = f4;
                zr6Var.h = z4;
                zr6Var.n = z5;
                zr6Var.r = z6;
                zr6Var.s = f5;
                zr6Var.w = f;
                zr6Var.x = f6;
                zr6Var.y = f2;
                zr6Var.E = f7;
                return zr6Var;
            case 1:
                int z7 = p9f.z(parcel);
                boolean z8 = false;
                while (parcel.dataPosition() < z7) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        i2 = p9f.u(parcel, readInt2);
                    } else if (c != 3) {
                        p9f.y(parcel, readInt2);
                    } else {
                        z8 = p9f.n(parcel, readInt2);
                    }
                }
                p9f.m(parcel, z7);
                return new cse(i2, z8);
            case 2:
                int z9 = p9f.z(parcel);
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
                            str9 = p9f.h(parcel, readInt3);
                            break;
                        case 3:
                            str3 = p9f.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = p9f.h(parcel, readInt3);
                            break;
                        case 5:
                            str5 = p9f.h(parcel, readInt3);
                            break;
                        case 6:
                            str6 = p9f.h(parcel, readInt3);
                            break;
                        case 7:
                            str7 = p9f.h(parcel, readInt3);
                            break;
                        case '\b':
                            str8 = p9f.h(parcel, readInt3);
                            break;
                        default:
                            p9f.y(parcel, readInt3);
                            break;
                    }
                }
                p9f.m(parcel, z9);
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
                int z10 = p9f.z(parcel);
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            i11 = p9f.u(parcel, readInt4);
                            break;
                        case 3:
                            str11 = p9f.h(parcel, readInt4);
                            break;
                        case 4:
                            d = p9f.q(parcel, readInt4);
                            break;
                        case 5:
                            str10 = p9f.h(parcel, readInt4);
                            break;
                        case 6:
                            j = p9f.w(parcel, readInt4);
                            break;
                        case 7:
                            i = p9f.u(parcel, readInt4);
                            break;
                        default:
                            p9f.y(parcel, readInt4);
                            break;
                    }
                }
                p9f.m(parcel, z10);
                ep6 ep6Var = new ep6();
                ep6Var.a = i11;
                ep6Var.b = str11;
                ep6Var.c = d;
                ep6Var.d = str10;
                ep6Var.e = j;
                ep6Var.f = i;
                return ep6Var;
            case 4:
                int z11 = p9f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        z2 = p9f.n(parcel, readInt5);
                    } else if (c2 != 2) {
                        p9f.y(parcel, readInt5);
                    } else {
                        bArr = p9f.b(parcel, readInt5);
                    }
                }
                p9f.m(parcel, z11);
                return new fse(z2, bArr == null ? null : kqe.o(bArr.length, bArr));
            case 5:
                int z12 = p9f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c3 = (char) readInt6;
                    if (c3 == 2) {
                        i10 = p9f.u(parcel, readInt6);
                    } else if (c3 != 3) {
                        p9f.y(parcel, readInt6);
                    } else {
                        z13 = p9f.n(parcel, readInt6);
                    }
                }
                p9f.m(parcel, z12);
                t7f t7fVar = new t7f();
                t7fVar.a = i10;
                t7fVar.b = z13;
                return t7fVar;
            case 6:
                int z14 = p9f.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 2) {
                        p9f.y(parcel, readInt7);
                    } else {
                        bArr2 = p9f.b(parcel, readInt7);
                    }
                }
                p9f.m(parcel, z14);
                return new kxe(bArr2);
            case 7:
                int z15 = p9f.z(parcel);
                Float f8 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        i9 = p9f.u(parcel, readInt8);
                    } else if (c4 != 3) {
                        p9f.y(parcel, readInt8);
                    } else {
                        f8 = p9f.s(parcel, readInt8);
                    }
                }
                p9f.m(parcel, z15);
                return new la8(i9, f8);
            case 8:
                int z16 = p9f.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str12 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str12 = p9f.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        dataHolder = (DataHolder) p9f.g(parcel, readInt9, DataHolder.CREATOR);
                    } else if (c5 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) p9f.g(parcel, readInt9, ParcelFileDescriptor.CREATOR);
                    } else if (c5 == 5) {
                        j = p9f.w(parcel, readInt9);
                    } else if (c5 != 6) {
                        p9f.y(parcel, readInt9);
                    } else {
                        bArr3 = p9f.b(parcel, readInt9);
                    }
                }
                p9f.m(parcel, z16);
                f1a f1aVar = new f1a();
                f1aVar.a = str12;
                f1aVar.b = dataHolder;
                f1aVar.c = parcelFileDescriptor;
                f1aVar.d = j;
                f1aVar.e = bArr3;
                return f1aVar;
            case 9:
                int z17 = p9f.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        d = p9f.q(parcel, readInt10);
                    } else if (c6 != 3) {
                        p9f.y(parcel, readInt10);
                    } else {
                        d2 = p9f.q(parcel, readInt10);
                    }
                }
                p9f.m(parcel, z17);
                cg0 cg0Var = new cg0();
                cg0Var.a = d;
                cg0Var.b = d2;
                return cg0Var;
            case 10:
                int z18 = p9f.z(parcel);
                ep6 ep6Var2 = null;
                a2c a2cVar = null;
                String str13 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str13 = p9f.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        ep6Var2 = (ep6) p9f.g(parcel, readInt11, ep6.CREATOR);
                    } else if (c7 != 5) {
                        p9f.y(parcel, readInt11);
                    } else {
                        a2cVar = (a2c) p9f.g(parcel, readInt11, a2c.CREATOR);
                    }
                }
                p9f.m(parcel, z18);
                dp6 dp6Var = new dp6();
                dp6Var.a = str13;
                dp6Var.b = ep6Var2;
                dp6Var.c = a2cVar;
                return dp6Var;
            case 11:
                int z19 = p9f.z(parcel);
                byte b2 = 0;
                String str14 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        b = p9f.p(parcel, readInt12);
                    } else if (c8 == 3) {
                        b2 = p9f.p(parcel, readInt12);
                    } else if (c8 != 4) {
                        p9f.y(parcel, readInt12);
                    } else {
                        str14 = p9f.h(parcel, readInt12);
                    }
                }
                p9f.m(parcel, z19);
                return new nxe(b, b2, str14);
            case 12:
                int z20 = p9f.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        bArr4 = p9f.b(parcel, readInt13);
                    } else if (c9 == 3) {
                        bArr5 = p9f.b(parcel, readInt13);
                    } else if (c9 == 4) {
                        bArr6 = p9f.b(parcel, readInt13);
                    } else if (c9 == 5) {
                        bArr7 = p9f.b(parcel, readInt13);
                    } else if (c9 != 6) {
                        p9f.y(parcel, readInt13);
                    } else {
                        bArr8 = p9f.b(parcel, readInt13);
                    }
                }
                p9f.m(parcel, z20);
                return new j60(bArr4, bArr5, bArr6, bArr7, bArr8);
            case 13:
                int z21 = p9f.z(parcel);
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 1) {
                        str17 = p9f.h(parcel, readInt14);
                    } else if (c10 == 2) {
                        str15 = p9f.h(parcel, readInt14);
                    } else if (c10 != 3) {
                        p9f.y(parcel, readInt14);
                    } else {
                        str16 = p9f.h(parcel, readInt14);
                    }
                }
                p9f.m(parcel, z21);
                return new pxe(str17, str15, str16);
            case 14:
                int z22 = p9f.z(parcel);
                int i12 = 0;
                int i13 = 0;
                float f9 = 0.0f;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = p9f.u(parcel, readInt15);
                    } else if (c11 == 3) {
                        i12 = p9f.u(parcel, readInt15);
                    } else if (c11 == 4) {
                        f9 = p9f.r(parcel, readInt15);
                    } else if (c11 != 5) {
                        p9f.y(parcel, readInt15);
                    } else {
                        i13 = p9f.u(parcel, readInt15);
                    }
                }
                p9f.m(parcel, z22);
                return new k2f(i8, i12, f9, i13);
            case 15:
                int z23 = p9f.z(parcel);
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str19 = p9f.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        p9f.y(parcel, readInt16);
                    } else {
                        str18 = p9f.h(parcel, readInt16);
                    }
                }
                p9f.m(parcel, z23);
                fg0 fg0Var = new fg0();
                fg0Var.a = str19;
                fg0Var.b = str18;
                return fg0Var;
            case 16:
                int z24 = p9f.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        str21 = p9f.h(parcel, readInt17);
                    } else if (c13 != 3) {
                        p9f.y(parcel, readInt17);
                    } else {
                        str20 = p9f.h(parcel, readInt17);
                    }
                }
                p9f.m(parcel, z24);
                tvb tvbVar = new tvb();
                tvbVar.a = str21;
                tvbVar.b = str20;
                return tvbVar;
            case 17:
                int z25 = p9f.z(parcel);
                yb4[] yb4VarArr = null;
                ov2 ov2Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 1) {
                        bundle = p9f.a(parcel, readInt18);
                    } else if (c14 == 2) {
                        yb4VarArr = (yb4[]) p9f.k(parcel, readInt18, yb4.CREATOR);
                    } else if (c14 == 3) {
                        i7 = p9f.u(parcel, readInt18);
                    } else if (c14 != 4) {
                        p9f.y(parcel, readInt18);
                    } else {
                        ov2Var = (ov2) p9f.g(parcel, readInt18, ov2.CREATOR);
                    }
                }
                p9f.m(parcel, z25);
                r2f r2fVar = new r2f();
                r2fVar.a = bundle;
                r2fVar.b = yb4VarArr;
                r2fVar.c = i7;
                r2fVar.d = ov2Var;
                return r2fVar;
            case 18:
                int z26 = p9f.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        bArr11 = p9f.b(parcel, readInt19);
                    } else if (c15 == 3) {
                        bArr9 = p9f.b(parcel, readInt19);
                    } else if (c15 == 4) {
                        bArr10 = p9f.b(parcel, readInt19);
                    } else if (c15 != 5) {
                        p9f.y(parcel, readInt19);
                    } else {
                        strArr = p9f.i(parcel, readInt19);
                    }
                }
                p9f.m(parcel, z26);
                return new k60(bArr11, bArr9, bArr10, strArr);
            case 19:
                int z27 = p9f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 2) {
                        p9f.y(parcel, readInt20);
                    } else {
                        z = p9f.n(parcel, readInt20);
                    }
                }
                p9f.m(parcel, z27);
                return new v2f(z);
            case 20:
                int z28 = p9f.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 2) {
                        p9f.y(parcel, readInt21);
                    } else {
                        bArr12 = p9f.b(parcel, readInt21);
                    }
                }
                p9f.m(parcel, z28);
                return new u7f(bArr12);
            case 21:
                int z29 = p9f.z(parcel);
                String str22 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i6 = p9f.u(parcel, readInt22);
                    } else if (c16 != 3) {
                        p9f.y(parcel, readInt22);
                    } else {
                        str22 = p9f.h(parcel, readInt22);
                    }
                }
                p9f.m(parcel, z29);
                eg0 eg0Var = new eg0();
                eg0Var.a = i6;
                eg0Var.b = str22;
                return eg0Var;
            case 22:
                int z30 = p9f.z(parcel);
                String str23 = null;
                ind indVar = null;
                String str24 = null;
                skd skdVar = null;
                skd skdVar2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                px5[] px5VarArr = null;
                vb8 vb8Var = null;
                String str25 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str25 = p9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str23 = p9f.h(parcel, readInt23);
                            break;
                        case 4:
                            indVar = (ind) p9f.g(parcel, readInt23, ind.CREATOR);
                            break;
                        case 5:
                            str24 = p9f.h(parcel, readInt23);
                            break;
                        case 6:
                            skdVar = (skd) p9f.g(parcel, readInt23, skd.CREATOR);
                            break;
                        case 7:
                            skdVar2 = (skd) p9f.g(parcel, readInt23, skd.CREATOR);
                            break;
                        case '\b':
                            strArr2 = p9f.i(parcel, readInt23);
                            break;
                        case '\t':
                            userAddress = (UserAddress) p9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) p9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            px5VarArr = (px5[]) p9f.k(parcel, readInt23, px5.CREATOR);
                            break;
                        case '\f':
                            vb8Var = (vb8) p9f.g(parcel, readInt23, vb8.CREATOR);
                            break;
                        default:
                            p9f.y(parcel, readInt23);
                            break;
                    }
                }
                p9f.m(parcel, z30);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str25;
                fullWallet.b = str23;
                fullWallet.c = indVar;
                fullWallet.d = str24;
                fullWallet.e = skdVar;
                fullWallet.f = skdVar2;
                fullWallet.h = strArr2;
                fullWallet.n = userAddress;
                fullWallet.r = userAddress2;
                fullWallet.s = px5VarArr;
                fullWallet.w = vb8Var;
                return fullWallet;
            case 23:
                int z31 = p9f.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c17 = (char) readInt24;
                    if (c17 == 2) {
                        j = p9f.w(parcel, readInt24);
                    } else if (c17 != 3) {
                        p9f.y(parcel, readInt24);
                    } else {
                        j2 = p9f.w(parcel, readInt24);
                    }
                }
                p9f.m(parcel, z31);
                a2c a2cVar2 = new a2c();
                a2cVar2.a = j;
                a2cVar2.b = j2;
                return a2cVar2;
            case 24:
                int z32 = p9f.z(parcel);
                boolean z33 = false;
                boolean z34 = false;
                int i14 = 0;
                cw9 cw9Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            cw9Var = (cw9) p9f.g(parcel, readInt25, cw9.CREATOR);
                            break;
                        case 2:
                            z33 = p9f.n(parcel, readInt25);
                            break;
                        case 3:
                            z34 = p9f.n(parcel, readInt25);
                            break;
                        case 4:
                            iArr = p9f.d(parcel, readInt25);
                            break;
                        case 5:
                            i14 = p9f.u(parcel, readInt25);
                            break;
                        case 6:
                            iArr2 = p9f.d(parcel, readInt25);
                            break;
                        default:
                            p9f.y(parcel, readInt25);
                            break;
                    }
                }
                p9f.m(parcel, z32);
                return new ov2(cw9Var, z33, z34, iArr, i14, iArr2);
            case 25:
                int z35 = p9f.z(parcel);
                int i15 = 0;
                String str26 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt26 = parcel.readInt();
                    char c18 = (char) readInt26;
                    if (c18 == 2) {
                        i5 = p9f.u(parcel, readInt26);
                    } else if (c18 == 3) {
                        str26 = p9f.h(parcel, readInt26);
                    } else if (c18 != 4) {
                        p9f.y(parcel, readInt26);
                    } else {
                        i15 = p9f.u(parcel, readInt26);
                    }
                }
                p9f.m(parcel, z35);
                return new l60(i5, i15, str26);
            case 26:
                int z36 = p9f.z(parcel);
                lsf lsfVar = null;
                byte[] bArr13 = null;
                String str27 = null;
                while (parcel.dataPosition() < z36) {
                    int readInt27 = parcel.readInt();
                    char c19 = (char) readInt27;
                    if (c19 == 1) {
                        str27 = p9f.h(parcel, readInt27);
                    } else if (c19 == 3) {
                        lsfVar = (lsf) p9f.g(parcel, readInt27, lsf.CREATOR);
                    } else if (c19 == 4) {
                        i = p9f.u(parcel, readInt27);
                    } else if (c19 != 5) {
                        p9f.y(parcel, readInt27);
                    } else {
                        bArr13 = p9f.b(parcel, readInt27);
                    }
                }
                p9f.m(parcel, z36);
                return new z7f(str27, lsfVar, i, bArr13);
            case 27:
                int z37 = p9f.z(parcel);
                String str28 = null;
                String str29 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        str29 = p9f.h(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = p9f.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        p9f.y(parcel, readInt28);
                    } else {
                        i4 = p9f.u(parcel, readInt28);
                    }
                }
                p9f.m(parcel, z37);
                hg0 hg0Var = new hg0();
                hg0Var.a = str29;
                hg0Var.b = str28;
                hg0Var.c = i4;
                return hg0Var;
            case 28:
                int z38 = p9f.z(parcel);
                int i16 = 0;
                float f10 = 0.0f;
                float f11 = 0.0f;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        i3 = p9f.u(parcel, readInt29);
                    } else if (c21 == 2) {
                        f11 = p9f.r(parcel, readInt29);
                    } else if (c21 == 3) {
                        f10 = p9f.r(parcel, readInt29);
                    } else if (c21 != 4) {
                        p9f.y(parcel, readInt29);
                    } else {
                        i16 = p9f.u(parcel, readInt29);
                    }
                }
                p9f.m(parcel, z38);
                return new LandmarkParcel(i3, f11, f10, i16);
            default:
                int z39 = p9f.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = p9f.h(parcel, readInt30);
                    } else if (c22 != 3) {
                        p9f.y(parcel, readInt30);
                    } else {
                        str30 = p9f.h(parcel, readInt30);
                    }
                }
                p9f.m(parcel, z39);
                alc alcVar = new alc();
                alcVar.a = str31;
                alcVar.b = str30;
                return alcVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zr6[i];
            case 1:
                return new cse[i];
            case 2:
                return new dg0[i];
            case 3:
                return new ep6[i];
            case 4:
                return new fse[i];
            case 5:
                return new t7f[i];
            case 6:
                return new kxe[i];
            case 7:
                return new la8[i];
            case 8:
                return new f1a[i];
            case 9:
                return new cg0[i];
            case 10:
                return new dp6[i];
            case 11:
                return new nxe[i];
            case 12:
                return new j60[i];
            case 13:
                return new pxe[i];
            case 14:
                return new k2f[i];
            case 15:
                return new fg0[i];
            case 16:
                return new tvb[i];
            case 17:
                return new r2f[i];
            case 18:
                return new k60[i];
            case 19:
                return new v2f[i];
            case 20:
                return new u7f[i];
            case 21:
                return new eg0[i];
            case 22:
                return new FullWallet[i];
            case 23:
                return new a2c[i];
            case 24:
                return new ov2[i];
            case 25:
                return new l60[i];
            case 26:
                return new z7f[i];
            case 27:
                return new hg0[i];
            case 28:
                return new LandmarkParcel[i];
            default:
                return new alc[i];
        }
    }
}
