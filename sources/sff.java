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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class sff implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sff(byte b) {
        this.a = b;
    }

    public static void a(wz4 wz4Var, Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = wz4Var.a;
        m9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = wz4Var.b;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = wz4Var.c;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        m9f.l(parcel, 4, wz4Var.d);
        m9f.f(parcel, 5, wz4Var.e);
        m9f.o(parcel, 6, wz4Var.f, i);
        m9f.b(parcel, 7, wz4Var.h);
        m9f.k(parcel, 8, wz4Var.n, i);
        m9f.o(parcel, 10, wz4Var.r, i);
        m9f.o(parcel, 11, wz4Var.s, i);
        boolean z = wz4Var.w;
        m9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = wz4Var.x;
        m9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = wz4Var.y;
        m9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m9f.l(parcel, 15, wz4Var.E);
        m9f.s(parcel, r);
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
                int z = l9f.z(parcel);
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
                            i = l9f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = l9f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = l9f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = l9f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = l9f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = l9f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = l9f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = l9f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = l9f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = l9f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = l9f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = l9f.h(parcel, readInt);
                            break;
                        default:
                            l9f.y(parcel, readInt);
                            break;
                    }
                }
                l9f.m(parcel, z);
                return new ccf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = l9f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = wz4.F;
                xb4[] xb4VarArr = wz4.G;
                xb4[] xb4VarArr2 = xb4VarArr;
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
                            i2 = l9f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = l9f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = l9f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = l9f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = l9f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) l9f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = l9f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) l9f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            l9f.y(parcel, readInt2);
                            break;
                        case '\n':
                            xb4VarArr = (xb4[]) l9f.k(parcel, readInt2, xb4.CREATOR);
                            break;
                        case 11:
                            xb4VarArr2 = (xb4[]) l9f.k(parcel, readInt2, xb4.CREATOR);
                            break;
                        case '\f':
                            z3 = l9f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = l9f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = l9f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = l9f.h(parcel, readInt2);
                            break;
                    }
                }
                l9f.m(parcel, z2);
                return new wz4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, xb4VarArr, xb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = l9f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = l9f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = l9f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = l9f.h(parcel, readInt3);
                    } else if (c != 5) {
                        l9f.y(parcel, readInt3);
                    } else {
                        str18 = l9f.h(parcel, readInt3);
                    }
                }
                l9f.m(parcel, z5);
                return new n60(str, bool, str17, str18);
            case 3:
                int z6 = l9f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        l9f.y(parcel, readInt4);
                    } else {
                        i6 = l9f.u(parcel, readInt4);
                    }
                }
                l9f.m(parcel, z6);
                return new ecf(i6);
            case 4:
                int z7 = l9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        l9f.y(parcel, readInt5);
                    } else {
                        bArr = l9f.b(parcel, readInt5);
                    }
                }
                l9f.m(parcel, z7);
                return new qff(bArr);
            case 5:
                int z8 = l9f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = l9f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        l9f.y(parcel, readInt6);
                    } else {
                        str19 = l9f.h(parcel, readInt6);
                    }
                }
                l9f.m(parcel, z8);
                gg0 gg0Var = new gg0();
                gg0Var.a = str7;
                gg0Var.b = str19;
                return gg0Var;
            case 6:
                int z9 = l9f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = l9f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        l9f.y(parcel, readInt7);
                    } else {
                        bundle = l9f.a(parcel, readInt7);
                    }
                }
                l9f.m(parcel, z9);
                return new mff(i7, bundle);
            case 7:
                int z10 = l9f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                u86 u86Var = null;
                xe1 xe1Var = null;
                ArrayList arrayList6 = null;
                r2f r2fVar = null;
                ecf ecfVar = null;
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
                            str20 = l9f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = l9f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = l9f.n(parcel, readInt8);
                            break;
                        case 5:
                            u86Var = (u86) l9f.g(parcel, readInt8, u86.CREATOR);
                            break;
                        case 6:
                            z12 = l9f.n(parcel, readInt8);
                            break;
                        case 7:
                            xe1Var = (xe1) l9f.g(parcel, readInt8, xe1.CREATOR);
                            break;
                        case '\b':
                            z13 = l9f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = l9f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = l9f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = l9f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = l9f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = l9f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = l9f.n(parcel, readInt8);
                            break;
                        case 15:
                            l9f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = l9f.n(parcel, readInt8);
                            break;
                        case 17:
                            r2fVar = (r2f) l9f.g(parcel, readInt8, r2f.CREATOR);
                            break;
                        case 18:
                            ecfVar = (ecf) l9f.g(parcel, readInt8, ecf.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt8);
                            break;
                    }
                }
                l9f.m(parcel, z10);
                return new ze1(str20, arrayList5, z11, u86Var, z12, xe1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, r2fVar, ecfVar);
            case 8:
                int z19 = l9f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = l9f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = l9f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        l9f.y(parcel, readInt9);
                    } else {
                        i8 = l9f.u(parcel, readInt9);
                    }
                }
                l9f.m(parcel, z19);
                mx5 mx5Var = new mx5();
                mx5Var.a = str6;
                mx5Var.b = str21;
                mx5Var.c = i8;
                return mx5Var;
            case 9:
                int z20 = l9f.z(parcel);
                String str22 = null;
                w1c w1cVar = null;
                wkc wkcVar = null;
                wkc wkcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = l9f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = l9f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        w1cVar = (w1c) l9f.g(parcel, readInt10, w1c.CREATOR);
                    } else if (c5 == 5) {
                        wkcVar = (wkc) l9f.g(parcel, readInt10, wkc.CREATOR);
                    } else if (c5 != 6) {
                        l9f.y(parcel, readInt10);
                    } else {
                        wkcVar2 = (wkc) l9f.g(parcel, readInt10, wkc.CREATOR);
                    }
                }
                l9f.m(parcel, z20);
                y3d y3dVar = new y3d();
                y3dVar.a = str5;
                y3dVar.b = str22;
                y3dVar.c = w1cVar;
                y3dVar.d = wkcVar;
                y3dVar.e = wkcVar2;
                return y3dVar;
            case 10:
                int z21 = l9f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = l9f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = l9f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = l9f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        l9f.y(parcel, readInt11);
                    } else {
                        i9 = l9f.u(parcel, readInt11);
                    }
                }
                l9f.m(parcel, z21);
                return new tlf(f, i9, str4, str23);
            case 11:
                int z22 = l9f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = l9f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        l9f.y(parcel, readInt12);
                    } else {
                        i10 = l9f.u(parcel, readInt12);
                    }
                }
                l9f.m(parcel, z22);
                return new ylf(f, i10);
            case 12:
                int z23 = l9f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) l9f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = l9f.l(parcel, readInt13, dxf.CREATOR);
                    } else if (c8 != 3) {
                        l9f.y(parcel, readInt13);
                    } else {
                        strArr2 = l9f.i(parcel, readInt13);
                    }
                }
                l9f.m(parcel, z23);
                mkf mkfVar = new mkf();
                mkfVar.a = status;
                mkfVar.b = arrayList7;
                mkfVar.c = strArr2;
                return mkfVar;
            case 13:
                int z24 = l9f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        l9f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) l9f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                l9f.m(parcel, z24);
                return new qkf(pendingIntent);
            case 14:
                int z25 = l9f.z(parcel);
                String str24 = null;
                String str25 = null;
                p1f p1fVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                nsf nsfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = l9f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = l9f.h(parcel, readInt15);
                            break;
                        case 3:
                            p1fVar = (p1f) l9f.g(parcel, readInt15, p1f.CREATOR);
                            break;
                        case 4:
                            str26 = l9f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = l9f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = l9f.s(parcel, readInt15);
                            break;
                        case 7:
                            nsfVar = (nsf) l9f.g(parcel, readInt15, nsf.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt15);
                            break;
                    }
                }
                l9f.m(parcel, z25);
                return new rkf(str24, str25, p1fVar, str26, str27, f2, nsfVar);
            case 15:
                try {
                    return f71.a(parcel.readInt());
                } catch (e71 e) {
                    prb.c(e);
                    return null;
                }
            case 16:
                int z26 = l9f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = l9f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            l9f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = l9f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = l9f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = l9f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = l9f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = l9f.h(parcel, readInt16);
                            break;
                    }
                }
                l9f.m(parcel, z26);
                a06 a06Var = new a06();
                a06Var.a = arrayList4;
                a06Var.b = str28;
                a06Var.c = str29;
                a06Var.d = arrayList8;
                a06Var.e = z27;
                a06Var.f = str30;
                return a06Var;
            case 17:
                int z28 = l9f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = l9f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = l9f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) l9f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        l9f.y(parcel, readInt17);
                    } else {
                        bArr2 = l9f.b(parcel, readInt17);
                    }
                }
                l9f.m(parcel, z28);
                vof vofVar = new vof();
                vofVar.a = strArr;
                vofVar.b = iArr;
                vofVar.c = remoteViews;
                vofVar.d = bArr2;
                return vofVar;
            case 18:
                int z29 = l9f.z(parcel);
                p1f p1fVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = l9f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = l9f.l(parcel, readInt18, rkf.CREATOR);
                    } else if (c10 != 3) {
                        l9f.y(parcel, readInt18);
                    } else {
                        p1fVar2 = (p1f) l9f.g(parcel, readInt18, p1f.CREATOR);
                    }
                }
                l9f.m(parcel, z29);
                return new wof(i11, arrayList3, p1fVar2);
            case 19:
                int z30 = l9f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = l9f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = l9f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = l9f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        l9f.y(parcel, readInt19);
                    } else {
                        bArr5 = l9f.b(parcel, readInt19);
                    }
                }
                l9f.m(parcel, z30);
                return new bpf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = l9f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                w1c w1cVar2 = null;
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
                ap6 ap6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    w1c w1cVar3 = w1cVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = l9f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = l9f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = l9f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = l9f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = l9f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = l9f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = l9f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = l9f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = l9f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = l9f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = l9f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = l9f.l(parcel, readInt20, y3d.CREATOR);
                            break;
                        case 14:
                            w1cVar2 = (w1c) l9f.g(parcel, readInt20, w1c.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = l9f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = l9f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = l9f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = l9f.l(parcel, readInt20, m56.CREATOR);
                            break;
                        case 19:
                            z32 = l9f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = l9f.l(parcel, readInt20, wkc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = l9f.l(parcel, readInt20, pvb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = l9f.l(parcel, readInt20, wkc.CREATOR);
                            break;
                        case 23:
                            ap6Var = (ap6) l9f.g(parcel, readInt20, ap6.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt20);
                            break;
                    }
                    w1cVar2 = w1cVar3;
                }
                l9f.m(parcel, z31);
                cp6 cp6Var = new cp6();
                cp6Var.a = str3;
                cp6Var.b = str35;
                cp6Var.c = str36;
                cp6Var.d = str37;
                cp6Var.e = str38;
                cp6Var.f = str39;
                cp6Var.h = str33;
                cp6Var.n = str32;
                cp6Var.r = str31;
                cp6Var.s = str34;
                cp6Var.w = i12;
                cp6Var.x = arrayList9;
                cp6Var.y = w1cVar2;
                cp6Var.E = arrayList12;
                cp6Var.F = str40;
                cp6Var.G = str41;
                cp6Var.H = arrayList13;
                cp6Var.I = z32;
                cp6Var.J = arrayList14;
                cp6Var.K = arrayList15;
                cp6Var.L = arrayList16;
                cp6Var.M = ap6Var;
                return cp6Var;
            case 21:
                int z33 = l9f.z(parcel);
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
                rxf rxfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = l9f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = l9f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = l9f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = l9f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = l9f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = l9f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = l9f.l(parcel, readInt21, l8d.CREATOR);
                            break;
                        case '\t':
                            i15 = l9f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = l9f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = l9f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = l9f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = l9f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = l9f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = l9f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = l9f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = l9f.n(parcel, readInt21);
                            break;
                        case 18:
                            rxfVar = (rxf) l9f.g(parcel, readInt21, rxf.CREATOR);
                            break;
                        case 19:
                            num = l9f.v(parcel, readInt21);
                            break;
                        default:
                            l9f.y(parcel, readInt21);
                            break;
                    }
                }
                l9f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, rxfVar, num);
            case 22:
                int z35 = l9f.z(parcel);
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
                            str51 = l9f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = l9f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = l9f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = l9f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = l9f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = l9f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = l9f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = l9f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = l9f.u(parcel, readInt22);
                            break;
                        default:
                            l9f.y(parcel, readInt22);
                            break;
                    }
                }
                l9f.m(parcel, z35);
                return new vqf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = l9f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                okd okdVar = null;
                okd okdVar2 = null;
                cp6[] cp6VarArr = null;
                oz7[] oz7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                mx5[] mx5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = l9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = l9f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = l9f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = l9f.h(parcel, readInt23);
                            break;
                        case 6:
                            okdVar = (okd) l9f.g(parcel, readInt23, okd.CREATOR);
                            break;
                        case 7:
                            okdVar2 = (okd) l9f.g(parcel, readInt23, okd.CREATOR);
                            break;
                        case '\b':
                            cp6VarArr = (cp6[]) l9f.k(parcel, readInt23, cp6.CREATOR);
                            break;
                        case '\t':
                            oz7VarArr = (oz7[]) l9f.k(parcel, readInt23, oz7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) l9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) l9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            mx5VarArr = (mx5[]) l9f.k(parcel, readInt23, mx5.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt23);
                            break;
                    }
                }
                l9f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = okdVar;
                maskedWallet.f = okdVar2;
                maskedWallet.h = cp6VarArr;
                maskedWallet.n = oz7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = mx5VarArr;
                return maskedWallet;
            case 24:
                int z39 = l9f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = l9f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        l9f.y(parcel, readInt24);
                    } else {
                        arrayList2 = l9f.j(parcel, readInt24);
                    }
                }
                l9f.m(parcel, z39);
                return new nsf(arrayList2, z40);
            case 25:
                int z41 = l9f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        l9f.y(parcel, readInt25);
                    } else {
                        arrayList = l9f.l(parcel, readInt25, bpf.CREATOR);
                    }
                }
                l9f.m(parcel, z41);
                return new osf(arrayList);
            case 26:
                int z42 = l9f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                mff[] mffVarArr = null;
                String str60 = null;
                yuf yufVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = l9f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = l9f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = l9f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = l9f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = l9f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = l9f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = l9f.h(parcel, readInt26);
                                break;
                            case 7:
                                mffVarArr = (mff[]) l9f.k(parcel, readInt26, mff.CREATOR);
                                break;
                            default:
                                l9f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        yufVar = (yuf) l9f.g(parcel, readInt26, yuf.CREATOR);
                    }
                }
                l9f.m(parcel, z42);
                return new hsf(str57, str58, z43, i20, z44, str59, mffVarArr, str60, yufVar);
            case 27:
                int z45 = l9f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = l9f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = l9f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = l9f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = l9f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        l9f.y(parcel, readInt27);
                    } else {
                        j2 = l9f.w(parcel, readInt27);
                    }
                }
                l9f.m(parcel, z45);
                return new vuf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = l9f.z(parcel);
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
                            int x = l9f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) l9f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = l9f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = l9f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = l9f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = l9f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = l9f.u(parcel, readInt28);
                            break;
                        default:
                            l9f.y(parcel, readInt28);
                            break;
                    }
                }
                l9f.m(parcel, z46);
                return new hvf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = l9f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = l9f.l(parcel, readInt29, hvf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = l9f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) l9f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        l9f.y(parcel, readInt29);
                    } else {
                        int x3 = l9f.x(parcel, readInt29);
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
                l9f.m(parcel, z47);
                return new jvf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ccf[i];
            case 1:
                return new wz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new ecf[i];
            case 4:
                return new qff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new mff[i];
            case 7:
                return new ze1[i];
            case 8:
                return new mx5[i];
            case 9:
                return new y3d[i];
            case 10:
                return new tlf[i];
            case 11:
                return new ylf[i];
            case 12:
                return new mkf[i];
            case 13:
                return new qkf[i];
            case 14:
                return new rkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new a06[i];
            case 17:
                return new vof[i];
            case 18:
                return new wof[i];
            case 19:
                return new bpf[i];
            case 20:
                return new cp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new vqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new nsf[i];
            case 25:
                return new osf[i];
            case 26:
                return new hsf[i];
            case 27:
                return new vuf[i];
            case 28:
                return new hvf[i];
            default:
                return new jvf[i];
        }
    }
}
