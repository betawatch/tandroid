// default package

import android.accounts.Account;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.MaskedWallet;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fdf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fdf(byte b) {
        this.a = b;
    }

    public static void a(ez4 ez4Var, Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = ez4Var.a;
        u6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ez4Var.b;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ez4Var.c;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        u6f.l(parcel, 4, ez4Var.d);
        u6f.f(parcel, 5, ez4Var.e);
        u6f.o(parcel, 6, ez4Var.f, i);
        u6f.b(parcel, 7, ez4Var.h);
        u6f.k(parcel, 8, ez4Var.n, i);
        u6f.o(parcel, 10, ez4Var.r, i);
        u6f.o(parcel, 11, ez4Var.s, i);
        boolean z = ez4Var.w;
        u6f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ez4Var.x;
        u6f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ez4Var.y;
        u6f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u6f.l(parcel, 15, ez4Var.E);
        u6f.s(parcel, r);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        float f = 0.0f;
        String str = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        String str2 = null;
        String str3 = null;
        ArrayList arrayList3 = null;
        String[] strArr = null;
        ArrayList arrayList4 = null;
        PendingIntent pendingIntent = null;
        Status status = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Bundle bundle = null;
        String str7 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z = t6f.z(parcel);
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                int i = 0;
                byte b = 0;
                byte b2 = 0;
                byte b3 = 0;
                byte b4 = 0;
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 2:
                            i = t6f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = t6f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = t6f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = t6f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = t6f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = t6f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = t6f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = t6f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = t6f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = t6f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = t6f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = t6f.h(parcel, readInt);
                            break;
                        default:
                            t6f.y(parcel, readInt);
                            break;
                    }
                }
                t6f.m(parcel, z);
                return new o9f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = t6f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = ez4.F;
                eb4[] eb4VarArr = ez4.G;
                eb4[] eb4VarArr2 = eb4VarArr;
                String str15 = null;
                IBinder iBinder = null;
                Account account = null;
                String str16 = null;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                boolean z3 = false;
                int i5 = 0;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i2 = t6f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = t6f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = t6f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = t6f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = t6f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) t6f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = t6f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) t6f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            t6f.y(parcel, readInt2);
                            break;
                        case '\n':
                            eb4VarArr = (eb4[]) t6f.k(parcel, readInt2, eb4.CREATOR);
                            break;
                        case 11:
                            eb4VarArr2 = (eb4[]) t6f.k(parcel, readInt2, eb4.CREATOR);
                            break;
                        case '\f':
                            z3 = t6f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = t6f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = t6f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = t6f.h(parcel, readInt2);
                            break;
                    }
                }
                t6f.m(parcel, z2);
                return new ez4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, eb4VarArr, eb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = t6f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = t6f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = t6f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = t6f.h(parcel, readInt3);
                    } else if (c != 5) {
                        t6f.y(parcel, readInt3);
                    } else {
                        str18 = t6f.h(parcel, readInt3);
                    }
                }
                t6f.m(parcel, z5);
                return new h60(str, bool, str17, str18);
            case 3:
                int z6 = t6f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        t6f.y(parcel, readInt4);
                    } else {
                        i6 = t6f.u(parcel, readInt4);
                    }
                }
                t6f.m(parcel, z6);
                return new q9f(i6);
            case 4:
                int z7 = t6f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        t6f.y(parcel, readInt5);
                    } else {
                        bArr = t6f.b(parcel, readInt5);
                    }
                }
                t6f.m(parcel, z7);
                return new ddf(bArr);
            case 5:
                int z8 = t6f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = t6f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        t6f.y(parcel, readInt6);
                    } else {
                        str19 = t6f.h(parcel, readInt6);
                    }
                }
                t6f.m(parcel, z8);
                ag0 ag0Var = new ag0();
                ag0Var.a = str7;
                ag0Var.b = str19;
                return ag0Var;
            case 6:
                int z9 = t6f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = t6f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        t6f.y(parcel, readInt7);
                    } else {
                        bundle = t6f.a(parcel, readInt7);
                    }
                }
                t6f.m(parcel, z9);
                return new zcf(i7, bundle);
            case 7:
                int z10 = t6f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                r66 r66Var = null;
                pe1 pe1Var = null;
                ArrayList arrayList6 = null;
                d0f d0fVar = null;
                q9f q9fVar = null;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                boolean z14 = false;
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                while (parcel.dataPosition() < z10) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            str20 = t6f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = t6f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = t6f.n(parcel, readInt8);
                            break;
                        case 5:
                            r66Var = (r66) t6f.g(parcel, readInt8, r66.CREATOR);
                            break;
                        case 6:
                            z12 = t6f.n(parcel, readInt8);
                            break;
                        case 7:
                            pe1Var = (pe1) t6f.g(parcel, readInt8, pe1.CREATOR);
                            break;
                        case '\b':
                            z13 = t6f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = t6f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = t6f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = t6f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = t6f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = t6f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = t6f.n(parcel, readInt8);
                            break;
                        case 15:
                            t6f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = t6f.n(parcel, readInt8);
                            break;
                        case 17:
                            d0fVar = (d0f) t6f.g(parcel, readInt8, d0f.CREATOR);
                            break;
                        case 18:
                            q9fVar = (q9f) t6f.g(parcel, readInt8, q9f.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt8);
                            break;
                    }
                }
                t6f.m(parcel, z10);
                return new re1(str20, arrayList5, z11, r66Var, z12, pe1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, d0fVar, q9fVar);
            case 8:
                int z19 = t6f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = t6f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = t6f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        t6f.y(parcel, readInt9);
                    } else {
                        i8 = t6f.u(parcel, readInt9);
                    }
                }
                t6f.m(parcel, z19);
                mv5 mv5Var = new mv5();
                mv5Var.a = str6;
                mv5Var.b = str21;
                mv5Var.c = i8;
                return mv5Var;
            case 9:
                int z20 = t6f.z(parcel);
                String str22 = null;
                jzb jzbVar = null;
                nic nicVar = null;
                nic nicVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = t6f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = t6f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        jzbVar = (jzb) t6f.g(parcel, readInt10, jzb.CREATOR);
                    } else if (c5 == 5) {
                        nicVar = (nic) t6f.g(parcel, readInt10, nic.CREATOR);
                    } else if (c5 != 6) {
                        t6f.y(parcel, readInt10);
                    } else {
                        nicVar2 = (nic) t6f.g(parcel, readInt10, nic.CREATOR);
                    }
                }
                t6f.m(parcel, z20);
                k1d k1dVar = new k1d();
                k1dVar.a = str5;
                k1dVar.b = str22;
                k1dVar.c = jzbVar;
                k1dVar.d = nicVar;
                k1dVar.e = nicVar2;
                return k1dVar;
            case 10:
                int z21 = t6f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = t6f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = t6f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = t6f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        t6f.y(parcel, readInt11);
                    } else {
                        i9 = t6f.u(parcel, readInt11);
                    }
                }
                t6f.m(parcel, z21);
                return new gjf(f, i9, str4, str23);
            case 11:
                int z22 = t6f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = t6f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        t6f.y(parcel, readInt12);
                    } else {
                        i10 = t6f.u(parcel, readInt12);
                    }
                }
                t6f.m(parcel, z22);
                return new ljf(f, i10);
            case 12:
                int z23 = t6f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) t6f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = t6f.l(parcel, readInt13, quf.CREATOR);
                    } else if (c8 != 3) {
                        t6f.y(parcel, readInt13);
                    } else {
                        strArr2 = t6f.i(parcel, readInt13);
                    }
                }
                t6f.m(parcel, z23);
                zhf zhfVar = new zhf();
                zhfVar.a = status;
                zhfVar.b = arrayList7;
                zhfVar.c = strArr2;
                return zhfVar;
            case 13:
                int z24 = t6f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        t6f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) t6f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                t6f.m(parcel, z24);
                return new dif(pendingIntent);
            case 14:
                int z25 = t6f.z(parcel);
                String str24 = null;
                String str25 = null;
                bze bzeVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                zpf zpfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = t6f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = t6f.h(parcel, readInt15);
                            break;
                        case 3:
                            bzeVar = (bze) t6f.g(parcel, readInt15, bze.CREATOR);
                            break;
                        case 4:
                            str26 = t6f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = t6f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = t6f.s(parcel, readInt15);
                            break;
                        case 7:
                            zpfVar = (zpf) t6f.g(parcel, readInt15, zpf.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt15);
                            break;
                    }
                }
                t6f.m(parcel, z25);
                return new eif(str24, str25, bzeVar, str26, str27, f2, zpfVar);
            case 15:
                try {
                    return x61.a(parcel.readInt());
                } catch (w61 e) {
                    fpb.d(e);
                    return null;
                }
            case 16:
                int z26 = t6f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = t6f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            t6f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = t6f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = t6f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = t6f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = t6f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = t6f.h(parcel, readInt16);
                            break;
                    }
                }
                t6f.m(parcel, z26);
                zx5 zx5Var = new zx5();
                zx5Var.a = arrayList4;
                zx5Var.b = str28;
                zx5Var.c = str29;
                zx5Var.d = arrayList8;
                zx5Var.e = z27;
                zx5Var.f = str30;
                return zx5Var;
            case 17:
                int z28 = t6f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = t6f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = t6f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) t6f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        t6f.y(parcel, readInt17);
                    } else {
                        bArr2 = t6f.b(parcel, readInt17);
                    }
                }
                t6f.m(parcel, z28);
                imf imfVar = new imf();
                imfVar.a = strArr;
                imfVar.b = iArr;
                imfVar.c = remoteViews;
                imfVar.d = bArr2;
                return imfVar;
            case 18:
                int z29 = t6f.z(parcel);
                bze bzeVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = t6f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = t6f.l(parcel, readInt18, eif.CREATOR);
                    } else if (c10 != 3) {
                        t6f.y(parcel, readInt18);
                    } else {
                        bzeVar2 = (bze) t6f.g(parcel, readInt18, bze.CREATOR);
                    }
                }
                t6f.m(parcel, z29);
                return new jmf(i11, arrayList3, bzeVar2);
            case 19:
                int z30 = t6f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = t6f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = t6f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = t6f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        t6f.y(parcel, readInt19);
                    } else {
                        bArr5 = t6f.b(parcel, readInt19);
                    }
                }
                t6f.m(parcel, z30);
                return new omf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = t6f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                jzb jzbVar2 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                xm6 xm6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    jzb jzbVar3 = jzbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = t6f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = t6f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = t6f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = t6f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = t6f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = t6f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = t6f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = t6f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = t6f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = t6f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = t6f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = t6f.l(parcel, readInt20, k1d.CREATOR);
                            break;
                        case 14:
                            jzbVar2 = (jzb) t6f.g(parcel, readInt20, jzb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = t6f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = t6f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = t6f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = t6f.l(parcel, readInt20, l36.CREATOR);
                            break;
                        case 19:
                            z32 = t6f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = t6f.l(parcel, readInt20, nic.CREATOR);
                            break;
                        case 21:
                            arrayList15 = t6f.l(parcel, readInt20, dtb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = t6f.l(parcel, readInt20, nic.CREATOR);
                            break;
                        case 23:
                            xm6Var = (xm6) t6f.g(parcel, readInt20, xm6.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt20);
                            break;
                    }
                    jzbVar2 = jzbVar3;
                }
                t6f.m(parcel, z31);
                zm6 zm6Var = new zm6();
                zm6Var.a = str3;
                zm6Var.b = str35;
                zm6Var.c = str36;
                zm6Var.d = str37;
                zm6Var.e = str38;
                zm6Var.f = str39;
                zm6Var.h = str33;
                zm6Var.n = str32;
                zm6Var.r = str31;
                zm6Var.s = str34;
                zm6Var.w = i12;
                zm6Var.x = arrayList9;
                zm6Var.y = jzbVar2;
                zm6Var.E = arrayList12;
                zm6Var.F = str40;
                zm6Var.G = str41;
                zm6Var.H = arrayList13;
                zm6Var.I = z32;
                zm6Var.J = arrayList14;
                zm6Var.K = arrayList15;
                zm6Var.L = arrayList16;
                zm6Var.M = xm6Var;
                return zm6Var;
            case 21:
                int z33 = t6f.z(parcel);
                int i13 = -1;
                String str42 = null;
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                ArrayList arrayList17 = null;
                String str47 = null;
                String str48 = null;
                String str49 = null;
                byte[] bArr6 = null;
                String str50 = null;
                evf evfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = t6f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = t6f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = t6f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = t6f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = t6f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = t6f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = t6f.l(parcel, readInt21, y5d.CREATOR);
                            break;
                        case '\t':
                            i15 = t6f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = t6f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = t6f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = t6f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = t6f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = t6f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = t6f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = t6f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = t6f.n(parcel, readInt21);
                            break;
                        case 18:
                            evfVar = (evf) t6f.g(parcel, readInt21, evf.CREATOR);
                            break;
                        case 19:
                            num = t6f.v(parcel, readInt21);
                            break;
                        default:
                            t6f.y(parcel, readInt21);
                            break;
                    }
                }
                t6f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, evfVar, num);
            case 22:
                int z35 = t6f.z(parcel);
                boolean z36 = true;
                String str51 = null;
                String str52 = null;
                String str53 = null;
                String str54 = null;
                int i17 = 0;
                int i18 = 0;
                boolean z37 = false;
                int i19 = 0;
                while (parcel.dataPosition() < z35) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            str51 = t6f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = t6f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = t6f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = t6f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = t6f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = t6f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = t6f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = t6f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = t6f.u(parcel, readInt22);
                            break;
                        default:
                            t6f.y(parcel, readInt22);
                            break;
                    }
                }
                t6f.m(parcel, z35);
                return new hof(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = t6f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                aid aidVar = null;
                aid aidVar2 = null;
                zm6[] zm6VarArr = null;
                ux7[] ux7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                mv5[] mv5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = t6f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = t6f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = t6f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = t6f.h(parcel, readInt23);
                            break;
                        case 6:
                            aidVar = (aid) t6f.g(parcel, readInt23, aid.CREATOR);
                            break;
                        case 7:
                            aidVar2 = (aid) t6f.g(parcel, readInt23, aid.CREATOR);
                            break;
                        case '\b':
                            zm6VarArr = (zm6[]) t6f.k(parcel, readInt23, zm6.CREATOR);
                            break;
                        case '\t':
                            ux7VarArr = (ux7[]) t6f.k(parcel, readInt23, ux7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) t6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) t6f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            mv5VarArr = (mv5[]) t6f.k(parcel, readInt23, mv5.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt23);
                            break;
                    }
                }
                t6f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = aidVar;
                maskedWallet.f = aidVar2;
                maskedWallet.h = zm6VarArr;
                maskedWallet.n = ux7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = mv5VarArr;
                return maskedWallet;
            case 24:
                int z39 = t6f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = t6f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        t6f.y(parcel, readInt24);
                    } else {
                        arrayList2 = t6f.j(parcel, readInt24);
                    }
                }
                t6f.m(parcel, z39);
                return new zpf(arrayList2, z40);
            case 25:
                int z41 = t6f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        t6f.y(parcel, readInt25);
                    } else {
                        arrayList = t6f.l(parcel, readInt25, omf.CREATOR);
                    }
                }
                t6f.m(parcel, z41);
                return new aqf(arrayList);
            case 26:
                int z42 = t6f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                zcf[] zcfVarArr = null;
                String str60 = null;
                ksf ksfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = t6f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = t6f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = t6f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = t6f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = t6f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = t6f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = t6f.h(parcel, readInt26);
                                break;
                            case 7:
                                zcfVarArr = (zcf[]) t6f.k(parcel, readInt26, zcf.CREATOR);
                                break;
                            default:
                                t6f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        ksfVar = (ksf) t6f.g(parcel, readInt26, ksf.CREATOR);
                    }
                }
                t6f.m(parcel, z42);
                return new tpf(str57, str58, z43, i20, z44, str59, zcfVarArr, str60, ksfVar);
            case 27:
                int z45 = t6f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = t6f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = t6f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = t6f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = t6f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        t6f.y(parcel, readInt27);
                    } else {
                        j2 = t6f.w(parcel, readInt27);
                    }
                }
                t6f.m(parcel, z45);
                return new hsf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = t6f.z(parcel);
                float[] fArr = null;
                Bitmap bitmap = null;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < z46) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 1:
                            int x = t6f.x(parcel, readInt28);
                            int dataPosition = parcel.dataPosition();
                            if (x == 0) {
                                fArr = null;
                                break;
                            } else {
                                float[] createFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(dataPosition + x);
                                fArr = createFloatArray;
                                break;
                            }
                        case 2:
                            bitmap = (Bitmap) t6f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = t6f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = t6f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = t6f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = t6f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = t6f.u(parcel, readInt28);
                            break;
                        default:
                            t6f.y(parcel, readInt28);
                            break;
                    }
                }
                t6f.m(parcel, z46);
                return new tsf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = t6f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = t6f.l(parcel, readInt29, tsf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = t6f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) t6f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        t6f.y(parcel, readInt29);
                    } else {
                        int x3 = t6f.x(parcel, readInt29);
                        int dataPosition3 = parcel.dataPosition();
                        if (x3 == 0) {
                            arrayList19 = null;
                        } else {
                            ArrayList arrayList20 = new ArrayList();
                            int readInt30 = parcel.readInt();
                            for (int i30 = 0; i30 < readInt30; i30++) {
                                arrayList20.add(Float.valueOf(parcel.readFloat()));
                            }
                            parcel.setDataPosition(dataPosition3 + x3);
                            arrayList19 = arrayList20;
                        }
                    }
                }
                t6f.m(parcel, z47);
                return new vsf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new o9f[i];
            case 1:
                return new ez4[i];
            case 2:
                return new h60[i];
            case 3:
                return new q9f[i];
            case 4:
                return new ddf[i];
            case 5:
                return new ag0[i];
            case 6:
                return new zcf[i];
            case 7:
                return new re1[i];
            case 8:
                return new mv5[i];
            case 9:
                return new k1d[i];
            case 10:
                return new gjf[i];
            case 11:
                return new ljf[i];
            case 12:
                return new zhf[i];
            case 13:
                return new dif[i];
            case 14:
                return new eif[i];
            case 15:
                return new x61[i];
            case 16:
                return new zx5[i];
            case 17:
                return new imf[i];
            case 18:
                return new jmf[i];
            case 19:
                return new omf[i];
            case 20:
                return new zm6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new hof[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new zpf[i];
            case 25:
                return new aqf[i];
            case 26:
                return new tpf[i];
            case 27:
                return new hsf[i];
            case 28:
                return new tsf[i];
            default:
                return new vsf[i];
        }
    }
}
