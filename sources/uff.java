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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class uff implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ uff(byte b) {
        this.a = b;
    }

    public static void a(xz4 xz4Var, Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        int i2 = xz4Var.a;
        o9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = xz4Var.b;
        o9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = xz4Var.c;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        o9f.l(parcel, 4, xz4Var.d);
        o9f.f(parcel, 5, xz4Var.e);
        o9f.o(parcel, 6, xz4Var.f, i);
        o9f.b(parcel, 7, xz4Var.h);
        o9f.k(parcel, 8, xz4Var.n, i);
        o9f.o(parcel, 10, xz4Var.r, i);
        o9f.o(parcel, 11, xz4Var.s, i);
        boolean z = xz4Var.w;
        o9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = xz4Var.x;
        o9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = xz4Var.y;
        o9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o9f.l(parcel, 15, xz4Var.E);
        o9f.s(parcel, r);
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
                int z = n9f.z(parcel);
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
                            i = n9f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = n9f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = n9f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = n9f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = n9f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = n9f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = n9f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = n9f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = n9f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = n9f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = n9f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = n9f.h(parcel, readInt);
                            break;
                        default:
                            n9f.y(parcel, readInt);
                            break;
                    }
                }
                n9f.m(parcel, z);
                return new ecf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = n9f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = xz4.F;
                yb4[] yb4VarArr = xz4.G;
                yb4[] yb4VarArr2 = yb4VarArr;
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
                            i2 = n9f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = n9f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = n9f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = n9f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = n9f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) n9f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = n9f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) n9f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            n9f.y(parcel, readInt2);
                            break;
                        case '\n':
                            yb4VarArr = (yb4[]) n9f.k(parcel, readInt2, yb4.CREATOR);
                            break;
                        case 11:
                            yb4VarArr2 = (yb4[]) n9f.k(parcel, readInt2, yb4.CREATOR);
                            break;
                        case '\f':
                            z3 = n9f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = n9f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = n9f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = n9f.h(parcel, readInt2);
                            break;
                    }
                }
                n9f.m(parcel, z2);
                return new xz4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, yb4VarArr, yb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = n9f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = n9f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = n9f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = n9f.h(parcel, readInt3);
                    } else if (c != 5) {
                        n9f.y(parcel, readInt3);
                    } else {
                        str18 = n9f.h(parcel, readInt3);
                    }
                }
                n9f.m(parcel, z5);
                return new n60(str, bool, str17, str18);
            case 3:
                int z6 = n9f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        n9f.y(parcel, readInt4);
                    } else {
                        i6 = n9f.u(parcel, readInt4);
                    }
                }
                n9f.m(parcel, z6);
                return new gcf(i6);
            case 4:
                int z7 = n9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        n9f.y(parcel, readInt5);
                    } else {
                        bArr = n9f.b(parcel, readInt5);
                    }
                }
                n9f.m(parcel, z7);
                return new sff(bArr);
            case 5:
                int z8 = n9f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = n9f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        n9f.y(parcel, readInt6);
                    } else {
                        str19 = n9f.h(parcel, readInt6);
                    }
                }
                n9f.m(parcel, z8);
                gg0 gg0Var = new gg0();
                gg0Var.a = str7;
                gg0Var.b = str19;
                return gg0Var;
            case 6:
                int z9 = n9f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = n9f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        n9f.y(parcel, readInt7);
                    } else {
                        bundle = n9f.a(parcel, readInt7);
                    }
                }
                n9f.m(parcel, z9);
                return new off(i7, bundle);
            case 7:
                int z10 = n9f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                v86 v86Var = null;
                xe1 xe1Var = null;
                ArrayList arrayList6 = null;
                t2f t2fVar = null;
                gcf gcfVar = null;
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
                            str20 = n9f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = n9f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = n9f.n(parcel, readInt8);
                            break;
                        case 5:
                            v86Var = (v86) n9f.g(parcel, readInt8, v86.CREATOR);
                            break;
                        case 6:
                            z12 = n9f.n(parcel, readInt8);
                            break;
                        case 7:
                            xe1Var = (xe1) n9f.g(parcel, readInt8, xe1.CREATOR);
                            break;
                        case '\b':
                            z13 = n9f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = n9f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = n9f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = n9f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = n9f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = n9f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = n9f.n(parcel, readInt8);
                            break;
                        case 15:
                            n9f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = n9f.n(parcel, readInt8);
                            break;
                        case 17:
                            t2fVar = (t2f) n9f.g(parcel, readInt8, t2f.CREATOR);
                            break;
                        case 18:
                            gcfVar = (gcf) n9f.g(parcel, readInt8, gcf.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt8);
                            break;
                    }
                }
                n9f.m(parcel, z10);
                return new ze1(str20, arrayList5, z11, v86Var, z12, xe1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, t2fVar, gcfVar);
            case 8:
                int z19 = n9f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = n9f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = n9f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        n9f.y(parcel, readInt9);
                    } else {
                        i8 = n9f.u(parcel, readInt9);
                    }
                }
                n9f.m(parcel, z19);
                nx5 nx5Var = new nx5();
                nx5Var.a = str6;
                nx5Var.b = str21;
                nx5Var.c = i8;
                return nx5Var;
            case 9:
                int z20 = n9f.z(parcel);
                String str22 = null;
                y1c y1cVar = null;
                ykc ykcVar = null;
                ykc ykcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = n9f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = n9f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        y1cVar = (y1c) n9f.g(parcel, readInt10, y1c.CREATOR);
                    } else if (c5 == 5) {
                        ykcVar = (ykc) n9f.g(parcel, readInt10, ykc.CREATOR);
                    } else if (c5 != 6) {
                        n9f.y(parcel, readInt10);
                    } else {
                        ykcVar2 = (ykc) n9f.g(parcel, readInt10, ykc.CREATOR);
                    }
                }
                n9f.m(parcel, z20);
                a4d a4dVar = new a4d();
                a4dVar.a = str5;
                a4dVar.b = str22;
                a4dVar.c = y1cVar;
                a4dVar.d = ykcVar;
                a4dVar.e = ykcVar2;
                return a4dVar;
            case 10:
                int z21 = n9f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = n9f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = n9f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = n9f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        n9f.y(parcel, readInt11);
                    } else {
                        i9 = n9f.u(parcel, readInt11);
                    }
                }
                n9f.m(parcel, z21);
                return new vlf(f, i9, str4, str23);
            case 11:
                int z22 = n9f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = n9f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        n9f.y(parcel, readInt12);
                    } else {
                        i10 = n9f.u(parcel, readInt12);
                    }
                }
                n9f.m(parcel, z22);
                return new amf(f, i10);
            case 12:
                int z23 = n9f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) n9f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = n9f.l(parcel, readInt13, fxf.CREATOR);
                    } else if (c8 != 3) {
                        n9f.y(parcel, readInt13);
                    } else {
                        strArr2 = n9f.i(parcel, readInt13);
                    }
                }
                n9f.m(parcel, z23);
                okf okfVar = new okf();
                okfVar.a = status;
                okfVar.b = arrayList7;
                okfVar.c = strArr2;
                return okfVar;
            case 13:
                int z24 = n9f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        n9f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) n9f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                n9f.m(parcel, z24);
                return new skf(pendingIntent);
            case 14:
                int z25 = n9f.z(parcel);
                String str24 = null;
                String str25 = null;
                r1f r1fVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                psf psfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = n9f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = n9f.h(parcel, readInt15);
                            break;
                        case 3:
                            r1fVar = (r1f) n9f.g(parcel, readInt15, r1f.CREATOR);
                            break;
                        case 4:
                            str26 = n9f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = n9f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = n9f.s(parcel, readInt15);
                            break;
                        case 7:
                            psfVar = (psf) n9f.g(parcel, readInt15, psf.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt15);
                            break;
                    }
                }
                n9f.m(parcel, z25);
                return new tkf(str24, str25, r1fVar, str26, str27, f2, psfVar);
            case 15:
                try {
                    return f71.a(parcel.readInt());
                } catch (e71 e) {
                    trb.c(e);
                    return null;
                }
            case 16:
                int z26 = n9f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = n9f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            n9f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = n9f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = n9f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = n9f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = n9f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = n9f.h(parcel, readInt16);
                            break;
                    }
                }
                n9f.m(parcel, z26);
                b06 b06Var = new b06();
                b06Var.a = arrayList4;
                b06Var.b = str28;
                b06Var.c = str29;
                b06Var.d = arrayList8;
                b06Var.e = z27;
                b06Var.f = str30;
                return b06Var;
            case 17:
                int z28 = n9f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = n9f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = n9f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) n9f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        n9f.y(parcel, readInt17);
                    } else {
                        bArr2 = n9f.b(parcel, readInt17);
                    }
                }
                n9f.m(parcel, z28);
                xof xofVar = new xof();
                xofVar.a = strArr;
                xofVar.b = iArr;
                xofVar.c = remoteViews;
                xofVar.d = bArr2;
                return xofVar;
            case 18:
                int z29 = n9f.z(parcel);
                r1f r1fVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = n9f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = n9f.l(parcel, readInt18, tkf.CREATOR);
                    } else if (c10 != 3) {
                        n9f.y(parcel, readInt18);
                    } else {
                        r1fVar2 = (r1f) n9f.g(parcel, readInt18, r1f.CREATOR);
                    }
                }
                n9f.m(parcel, z29);
                return new yof(i11, arrayList3, r1fVar2);
            case 19:
                int z30 = n9f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = n9f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = n9f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = n9f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        n9f.y(parcel, readInt19);
                    } else {
                        bArr5 = n9f.b(parcel, readInt19);
                    }
                }
                n9f.m(parcel, z30);
                return new dpf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = n9f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                y1c y1cVar2 = null;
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
                bp6 bp6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    y1c y1cVar3 = y1cVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = n9f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = n9f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = n9f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = n9f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = n9f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = n9f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = n9f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = n9f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = n9f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = n9f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = n9f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = n9f.l(parcel, readInt20, a4d.CREATOR);
                            break;
                        case 14:
                            y1cVar2 = (y1c) n9f.g(parcel, readInt20, y1c.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = n9f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = n9f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = n9f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = n9f.l(parcel, readInt20, n56.CREATOR);
                            break;
                        case 19:
                            z32 = n9f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = n9f.l(parcel, readInt20, ykc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = n9f.l(parcel, readInt20, rvb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = n9f.l(parcel, readInt20, ykc.CREATOR);
                            break;
                        case 23:
                            bp6Var = (bp6) n9f.g(parcel, readInt20, bp6.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt20);
                            break;
                    }
                    y1cVar2 = y1cVar3;
                }
                n9f.m(parcel, z31);
                dp6 dp6Var = new dp6();
                dp6Var.a = str3;
                dp6Var.b = str35;
                dp6Var.c = str36;
                dp6Var.d = str37;
                dp6Var.e = str38;
                dp6Var.f = str39;
                dp6Var.h = str33;
                dp6Var.n = str32;
                dp6Var.r = str31;
                dp6Var.s = str34;
                dp6Var.w = i12;
                dp6Var.x = arrayList9;
                dp6Var.y = y1cVar2;
                dp6Var.E = arrayList12;
                dp6Var.F = str40;
                dp6Var.G = str41;
                dp6Var.H = arrayList13;
                dp6Var.I = z32;
                dp6Var.J = arrayList14;
                dp6Var.K = arrayList15;
                dp6Var.L = arrayList16;
                dp6Var.M = bp6Var;
                return dp6Var;
            case 21:
                int z33 = n9f.z(parcel);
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
                txf txfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = n9f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = n9f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = n9f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = n9f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = n9f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = n9f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = n9f.l(parcel, readInt21, o8d.CREATOR);
                            break;
                        case '\t':
                            i15 = n9f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = n9f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = n9f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = n9f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = n9f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = n9f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = n9f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = n9f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = n9f.n(parcel, readInt21);
                            break;
                        case 18:
                            txfVar = (txf) n9f.g(parcel, readInt21, txf.CREATOR);
                            break;
                        case 19:
                            num = n9f.v(parcel, readInt21);
                            break;
                        default:
                            n9f.y(parcel, readInt21);
                            break;
                    }
                }
                n9f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, txfVar, num);
            case 22:
                int z35 = n9f.z(parcel);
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
                            str51 = n9f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = n9f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = n9f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = n9f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = n9f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = n9f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = n9f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = n9f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = n9f.u(parcel, readInt22);
                            break;
                        default:
                            n9f.y(parcel, readInt22);
                            break;
                    }
                }
                n9f.m(parcel, z35);
                return new xqf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = n9f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                qkd qkdVar = null;
                qkd qkdVar2 = null;
                dp6[] dp6VarArr = null;
                pz7[] pz7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                nx5[] nx5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = n9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = n9f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = n9f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = n9f.h(parcel, readInt23);
                            break;
                        case 6:
                            qkdVar = (qkd) n9f.g(parcel, readInt23, qkd.CREATOR);
                            break;
                        case 7:
                            qkdVar2 = (qkd) n9f.g(parcel, readInt23, qkd.CREATOR);
                            break;
                        case '\b':
                            dp6VarArr = (dp6[]) n9f.k(parcel, readInt23, dp6.CREATOR);
                            break;
                        case '\t':
                            pz7VarArr = (pz7[]) n9f.k(parcel, readInt23, pz7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) n9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) n9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            nx5VarArr = (nx5[]) n9f.k(parcel, readInt23, nx5.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt23);
                            break;
                    }
                }
                n9f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = qkdVar;
                maskedWallet.f = qkdVar2;
                maskedWallet.h = dp6VarArr;
                maskedWallet.n = pz7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = nx5VarArr;
                return maskedWallet;
            case 24:
                int z39 = n9f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = n9f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        n9f.y(parcel, readInt24);
                    } else {
                        arrayList2 = n9f.j(parcel, readInt24);
                    }
                }
                n9f.m(parcel, z39);
                return new psf(arrayList2, z40);
            case 25:
                int z41 = n9f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        n9f.y(parcel, readInt25);
                    } else {
                        arrayList = n9f.l(parcel, readInt25, dpf.CREATOR);
                    }
                }
                n9f.m(parcel, z41);
                return new qsf(arrayList);
            case 26:
                int z42 = n9f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                off[] offVarArr = null;
                String str60 = null;
                avf avfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = n9f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = n9f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = n9f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = n9f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = n9f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = n9f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = n9f.h(parcel, readInt26);
                                break;
                            case 7:
                                offVarArr = (off[]) n9f.k(parcel, readInt26, off.CREATOR);
                                break;
                            default:
                                n9f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        avfVar = (avf) n9f.g(parcel, readInt26, avf.CREATOR);
                    }
                }
                n9f.m(parcel, z42);
                return new jsf(str57, str58, z43, i20, z44, str59, offVarArr, str60, avfVar);
            case 27:
                int z45 = n9f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = n9f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = n9f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = n9f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = n9f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        n9f.y(parcel, readInt27);
                    } else {
                        j2 = n9f.w(parcel, readInt27);
                    }
                }
                n9f.m(parcel, z45);
                return new xuf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = n9f.z(parcel);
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
                            int x = n9f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) n9f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = n9f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = n9f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = n9f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = n9f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = n9f.u(parcel, readInt28);
                            break;
                        default:
                            n9f.y(parcel, readInt28);
                            break;
                    }
                }
                n9f.m(parcel, z46);
                return new jvf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = n9f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = n9f.l(parcel, readInt29, jvf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = n9f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) n9f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        n9f.y(parcel, readInt29);
                    } else {
                        int x3 = n9f.x(parcel, readInt29);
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
                n9f.m(parcel, z47);
                return new lvf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ecf[i];
            case 1:
                return new xz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new gcf[i];
            case 4:
                return new sff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new off[i];
            case 7:
                return new ze1[i];
            case 8:
                return new nx5[i];
            case 9:
                return new a4d[i];
            case 10:
                return new vlf[i];
            case 11:
                return new amf[i];
            case 12:
                return new okf[i];
            case 13:
                return new skf[i];
            case 14:
                return new tkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new b06[i];
            case 17:
                return new xof[i];
            case 18:
                return new yof[i];
            case 19:
                return new dpf[i];
            case 20:
                return new dp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new xqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new psf[i];
            case 25:
                return new qsf[i];
            case 26:
                return new jsf[i];
            case 27:
                return new xuf[i];
            case 28:
                return new jvf[i];
            default:
                return new lvf[i];
        }
    }
}
