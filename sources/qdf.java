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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qdf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ qdf(byte b) {
        this.a = b;
    }

    public static void a(gz4 gz4Var, Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = gz4Var.a;
        i7f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = gz4Var.b;
        i7f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = gz4Var.c;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        i7f.l(parcel, 4, gz4Var.d);
        i7f.f(parcel, 5, gz4Var.e);
        i7f.o(parcel, 6, gz4Var.f, i);
        i7f.b(parcel, 7, gz4Var.h);
        i7f.k(parcel, 8, gz4Var.n, i);
        i7f.o(parcel, 10, gz4Var.r, i);
        i7f.o(parcel, 11, gz4Var.s, i);
        boolean z = gz4Var.w;
        i7f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = gz4Var.x;
        i7f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = gz4Var.y;
        i7f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        i7f.l(parcel, 15, gz4Var.E);
        i7f.s(parcel, r);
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
                int z = f7f.z(parcel);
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
                            i = f7f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = f7f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = f7f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = f7f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = f7f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = f7f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = f7f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = f7f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = f7f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = f7f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = f7f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = f7f.h(parcel, readInt);
                            break;
                        default:
                            f7f.y(parcel, readInt);
                            break;
                    }
                }
                f7f.m(parcel, z);
                return new z9f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = f7f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = gz4.F;
                hb4[] hb4VarArr = gz4.G;
                hb4[] hb4VarArr2 = hb4VarArr;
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
                            i2 = f7f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = f7f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = f7f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = f7f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = f7f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) f7f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = f7f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) f7f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            f7f.y(parcel, readInt2);
                            break;
                        case '\n':
                            hb4VarArr = (hb4[]) f7f.k(parcel, readInt2, hb4.CREATOR);
                            break;
                        case 11:
                            hb4VarArr2 = (hb4[]) f7f.k(parcel, readInt2, hb4.CREATOR);
                            break;
                        case '\f':
                            z3 = f7f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = f7f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = f7f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = f7f.h(parcel, readInt2);
                            break;
                    }
                }
                f7f.m(parcel, z2);
                return new gz4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, hb4VarArr, hb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = f7f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = f7f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = f7f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = f7f.h(parcel, readInt3);
                    } else if (c != 5) {
                        f7f.y(parcel, readInt3);
                    } else {
                        str18 = f7f.h(parcel, readInt3);
                    }
                }
                f7f.m(parcel, z5);
                return new m60(str, bool, str17, str18);
            case 3:
                int z6 = f7f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        f7f.y(parcel, readInt4);
                    } else {
                        i6 = f7f.u(parcel, readInt4);
                    }
                }
                f7f.m(parcel, z6);
                return new baf(i6);
            case 4:
                int z7 = f7f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        f7f.y(parcel, readInt5);
                    } else {
                        bArr = f7f.b(parcel, readInt5);
                    }
                }
                f7f.m(parcel, z7);
                return new odf(bArr);
            case 5:
                int z8 = f7f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = f7f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        f7f.y(parcel, readInt6);
                    } else {
                        str19 = f7f.h(parcel, readInt6);
                    }
                }
                f7f.m(parcel, z8);
                fg0 fg0Var = new fg0();
                fg0Var.a = str7;
                fg0Var.b = str19;
                return fg0Var;
            case 6:
                int z9 = f7f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = f7f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        f7f.y(parcel, readInt7);
                    } else {
                        bundle = f7f.a(parcel, readInt7);
                    }
                }
                f7f.m(parcel, z9);
                return new kdf(i7, bundle);
            case 7:
                int z10 = f7f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                w76 w76Var = null;
                te1 te1Var = null;
                ArrayList arrayList6 = null;
                o0f o0fVar = null;
                baf bafVar = null;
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
                            str20 = f7f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = f7f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = f7f.n(parcel, readInt8);
                            break;
                        case 5:
                            w76Var = (w76) f7f.g(parcel, readInt8, w76.CREATOR);
                            break;
                        case 6:
                            z12 = f7f.n(parcel, readInt8);
                            break;
                        case 7:
                            te1Var = (te1) f7f.g(parcel, readInt8, te1.CREATOR);
                            break;
                        case '\b':
                            z13 = f7f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = f7f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = f7f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = f7f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = f7f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = f7f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = f7f.n(parcel, readInt8);
                            break;
                        case 15:
                            f7f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = f7f.n(parcel, readInt8);
                            break;
                        case 17:
                            o0fVar = (o0f) f7f.g(parcel, readInt8, o0f.CREATOR);
                            break;
                        case 18:
                            bafVar = (baf) f7f.g(parcel, readInt8, baf.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt8);
                            break;
                    }
                }
                f7f.m(parcel, z10);
                return new ve1(str20, arrayList5, z11, w76Var, z12, te1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, o0fVar, bafVar);
            case 8:
                int z19 = f7f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = f7f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = f7f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        f7f.y(parcel, readInt9);
                    } else {
                        i8 = f7f.u(parcel, readInt9);
                    }
                }
                f7f.m(parcel, z19);
                ow5 ow5Var = new ow5();
                ow5Var.a = str6;
                ow5Var.b = str21;
                ow5Var.c = i8;
                return ow5Var;
            case 9:
                int z20 = f7f.z(parcel);
                String str22 = null;
                yzb yzbVar = null;
                wic wicVar = null;
                wic wicVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = f7f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = f7f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        yzbVar = (yzb) f7f.g(parcel, readInt10, yzb.CREATOR);
                    } else if (c5 == 5) {
                        wicVar = (wic) f7f.g(parcel, readInt10, wic.CREATOR);
                    } else if (c5 != 6) {
                        f7f.y(parcel, readInt10);
                    } else {
                        wicVar2 = (wic) f7f.g(parcel, readInt10, wic.CREATOR);
                    }
                }
                f7f.m(parcel, z20);
                u1d u1dVar = new u1d();
                u1dVar.a = str5;
                u1dVar.b = str22;
                u1dVar.c = yzbVar;
                u1dVar.d = wicVar;
                u1dVar.e = wicVar2;
                return u1dVar;
            case 10:
                int z21 = f7f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = f7f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = f7f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = f7f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        f7f.y(parcel, readInt11);
                    } else {
                        i9 = f7f.u(parcel, readInt11);
                    }
                }
                f7f.m(parcel, z21);
                return new rjf(f, i9, str4, str23);
            case 11:
                int z22 = f7f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = f7f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        f7f.y(parcel, readInt12);
                    } else {
                        i10 = f7f.u(parcel, readInt12);
                    }
                }
                f7f.m(parcel, z22);
                return new wjf(f, i10);
            case 12:
                int z23 = f7f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) f7f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = f7f.l(parcel, readInt13, bvf.CREATOR);
                    } else if (c8 != 3) {
                        f7f.y(parcel, readInt13);
                    } else {
                        strArr2 = f7f.i(parcel, readInt13);
                    }
                }
                f7f.m(parcel, z23);
                kif kifVar = new kif();
                kifVar.a = status;
                kifVar.b = arrayList7;
                kifVar.c = strArr2;
                return kifVar;
            case 13:
                int z24 = f7f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        f7f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) f7f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                f7f.m(parcel, z24);
                return new oif(pendingIntent);
            case 14:
                int z25 = f7f.z(parcel);
                String str24 = null;
                String str25 = null;
                mze mzeVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                kqf kqfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = f7f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = f7f.h(parcel, readInt15);
                            break;
                        case 3:
                            mzeVar = (mze) f7f.g(parcel, readInt15, mze.CREATOR);
                            break;
                        case 4:
                            str26 = f7f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = f7f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = f7f.s(parcel, readInt15);
                            break;
                        case 7:
                            kqfVar = (kqf) f7f.g(parcel, readInt15, kqf.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt15);
                            break;
                    }
                }
                f7f.m(parcel, z25);
                return new pif(str24, str25, mzeVar, str26, str27, f2, kqfVar);
            case 15:
                try {
                    return c71.a(parcel.readInt());
                } catch (b71 e) {
                    xpb.f(e);
                    return null;
                }
            case 16:
                int z26 = f7f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = f7f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            f7f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = f7f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = f7f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = f7f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = f7f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = f7f.h(parcel, readInt16);
                            break;
                    }
                }
                f7f.m(parcel, z26);
                cz5 cz5Var = new cz5();
                cz5Var.a = arrayList4;
                cz5Var.b = str28;
                cz5Var.c = str29;
                cz5Var.d = arrayList8;
                cz5Var.e = z27;
                cz5Var.f = str30;
                return cz5Var;
            case 17:
                int z28 = f7f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = f7f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = f7f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) f7f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        f7f.y(parcel, readInt17);
                    } else {
                        bArr2 = f7f.b(parcel, readInt17);
                    }
                }
                f7f.m(parcel, z28);
                tmf tmfVar = new tmf();
                tmfVar.a = strArr;
                tmfVar.b = iArr;
                tmfVar.c = remoteViews;
                tmfVar.d = bArr2;
                return tmfVar;
            case 18:
                int z29 = f7f.z(parcel);
                mze mzeVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = f7f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = f7f.l(parcel, readInt18, pif.CREATOR);
                    } else if (c10 != 3) {
                        f7f.y(parcel, readInt18);
                    } else {
                        mzeVar2 = (mze) f7f.g(parcel, readInt18, mze.CREATOR);
                    }
                }
                f7f.m(parcel, z29);
                return new umf(i11, arrayList3, mzeVar2);
            case 19:
                int z30 = f7f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = f7f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = f7f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = f7f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        f7f.y(parcel, readInt19);
                    } else {
                        bArr5 = f7f.b(parcel, readInt19);
                    }
                }
                f7f.m(parcel, z30);
                return new zmf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = f7f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                yzb yzbVar2 = null;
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
                co6 co6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    yzb yzbVar3 = yzbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = f7f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = f7f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = f7f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = f7f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = f7f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = f7f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = f7f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = f7f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = f7f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = f7f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = f7f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = f7f.l(parcel, readInt20, u1d.CREATOR);
                            break;
                        case 14:
                            yzbVar2 = (yzb) f7f.g(parcel, readInt20, yzb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = f7f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = f7f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = f7f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = f7f.l(parcel, readInt20, o46.CREATOR);
                            break;
                        case 19:
                            z32 = f7f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = f7f.l(parcel, readInt20, wic.CREATOR);
                            break;
                        case 21:
                            arrayList15 = f7f.l(parcel, readInt20, utb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = f7f.l(parcel, readInt20, wic.CREATOR);
                            break;
                        case 23:
                            co6Var = (co6) f7f.g(parcel, readInt20, co6.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt20);
                            break;
                    }
                    yzbVar2 = yzbVar3;
                }
                f7f.m(parcel, z31);
                eo6 eo6Var = new eo6();
                eo6Var.a = str3;
                eo6Var.b = str35;
                eo6Var.c = str36;
                eo6Var.d = str37;
                eo6Var.e = str38;
                eo6Var.f = str39;
                eo6Var.h = str33;
                eo6Var.n = str32;
                eo6Var.r = str31;
                eo6Var.s = str34;
                eo6Var.w = i12;
                eo6Var.x = arrayList9;
                eo6Var.y = yzbVar2;
                eo6Var.E = arrayList12;
                eo6Var.F = str40;
                eo6Var.G = str41;
                eo6Var.H = arrayList13;
                eo6Var.I = z32;
                eo6Var.J = arrayList14;
                eo6Var.K = arrayList15;
                eo6Var.L = arrayList16;
                eo6Var.M = co6Var;
                return eo6Var;
            case 21:
                int z33 = f7f.z(parcel);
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
                pvf pvfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = f7f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = f7f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = f7f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = f7f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = f7f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = f7f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = f7f.l(parcel, readInt21, h6d.CREATOR);
                            break;
                        case '\t':
                            i15 = f7f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = f7f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = f7f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = f7f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = f7f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = f7f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = f7f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = f7f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = f7f.n(parcel, readInt21);
                            break;
                        case 18:
                            pvfVar = (pvf) f7f.g(parcel, readInt21, pvf.CREATOR);
                            break;
                        case 19:
                            num = f7f.v(parcel, readInt21);
                            break;
                        default:
                            f7f.y(parcel, readInt21);
                            break;
                    }
                }
                f7f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, pvfVar, num);
            case 22:
                int z35 = f7f.z(parcel);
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
                            str51 = f7f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = f7f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = f7f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = f7f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = f7f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = f7f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = f7f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = f7f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = f7f.u(parcel, readInt22);
                            break;
                        default:
                            f7f.y(parcel, readInt22);
                            break;
                    }
                }
                f7f.m(parcel, z35);
                return new sof(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = f7f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                lid lidVar = null;
                lid lidVar2 = null;
                eo6[] eo6VarArr = null;
                my7[] my7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ow5[] ow5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = f7f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = f7f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = f7f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = f7f.h(parcel, readInt23);
                            break;
                        case 6:
                            lidVar = (lid) f7f.g(parcel, readInt23, lid.CREATOR);
                            break;
                        case 7:
                            lidVar2 = (lid) f7f.g(parcel, readInt23, lid.CREATOR);
                            break;
                        case '\b':
                            eo6VarArr = (eo6[]) f7f.k(parcel, readInt23, eo6.CREATOR);
                            break;
                        case '\t':
                            my7VarArr = (my7[]) f7f.k(parcel, readInt23, my7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) f7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) f7f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            ow5VarArr = (ow5[]) f7f.k(parcel, readInt23, ow5.CREATOR);
                            break;
                        default:
                            f7f.y(parcel, readInt23);
                            break;
                    }
                }
                f7f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = lidVar;
                maskedWallet.f = lidVar2;
                maskedWallet.h = eo6VarArr;
                maskedWallet.n = my7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = ow5VarArr;
                return maskedWallet;
            case 24:
                int z39 = f7f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = f7f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        f7f.y(parcel, readInt24);
                    } else {
                        arrayList2 = f7f.j(parcel, readInt24);
                    }
                }
                f7f.m(parcel, z39);
                return new kqf(arrayList2, z40);
            case 25:
                int z41 = f7f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        f7f.y(parcel, readInt25);
                    } else {
                        arrayList = f7f.l(parcel, readInt25, zmf.CREATOR);
                    }
                }
                f7f.m(parcel, z41);
                return new lqf(arrayList);
            case 26:
                int z42 = f7f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                kdf[] kdfVarArr = null;
                String str60 = null;
                vsf vsfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = f7f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = f7f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = f7f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = f7f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = f7f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = f7f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = f7f.h(parcel, readInt26);
                                break;
                            case 7:
                                kdfVarArr = (kdf[]) f7f.k(parcel, readInt26, kdf.CREATOR);
                                break;
                            default:
                                f7f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        vsfVar = (vsf) f7f.g(parcel, readInt26, vsf.CREATOR);
                    }
                }
                f7f.m(parcel, z42);
                return new eqf(str57, str58, z43, i20, z44, str59, kdfVarArr, str60, vsfVar);
            case 27:
                int z45 = f7f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = f7f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = f7f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = f7f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = f7f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        f7f.y(parcel, readInt27);
                    } else {
                        j2 = f7f.w(parcel, readInt27);
                    }
                }
                f7f.m(parcel, z45);
                return new ssf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = f7f.z(parcel);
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
                            int x = f7f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) f7f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = f7f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = f7f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = f7f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = f7f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = f7f.u(parcel, readInt28);
                            break;
                        default:
                            f7f.y(parcel, readInt28);
                            break;
                    }
                }
                f7f.m(parcel, z46);
                return new etf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = f7f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = f7f.l(parcel, readInt29, etf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = f7f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) f7f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        f7f.y(parcel, readInt29);
                    } else {
                        int x3 = f7f.x(parcel, readInt29);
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
                f7f.m(parcel, z47);
                return new gtf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z9f[i];
            case 1:
                return new gz4[i];
            case 2:
                return new m60[i];
            case 3:
                return new baf[i];
            case 4:
                return new odf[i];
            case 5:
                return new fg0[i];
            case 6:
                return new kdf[i];
            case 7:
                return new ve1[i];
            case 8:
                return new ow5[i];
            case 9:
                return new u1d[i];
            case 10:
                return new rjf[i];
            case 11:
                return new wjf[i];
            case 12:
                return new kif[i];
            case 13:
                return new oif[i];
            case 14:
                return new pif[i];
            case 15:
                return new c71[i];
            case 16:
                return new cz5[i];
            case 17:
                return new tmf[i];
            case 18:
                return new umf[i];
            case 19:
                return new zmf[i];
            case 20:
                return new eo6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new sof[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new kqf[i];
            case 25:
                return new lqf[i];
            case 26:
                return new eqf[i];
            case 27:
                return new ssf[i];
            case 28:
                return new etf[i];
            default:
                return new gtf[i];
        }
    }
}
