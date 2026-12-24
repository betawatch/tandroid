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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class psf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ psf(byte b) {
        this.a = b;
    }

    public static void a(e55 e55Var, Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = e55Var.a;
        umf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = e55Var.b;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = e55Var.c;
        umf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        umf.l(parcel, 4, e55Var.d);
        umf.f(parcel, 5, e55Var.e);
        umf.o(parcel, 6, e55Var.f, i);
        umf.b(parcel, 7, e55Var.h);
        umf.k(parcel, 8, e55Var.n, i);
        umf.o(parcel, 10, e55Var.r, i);
        umf.o(parcel, 11, e55Var.s, i);
        boolean z = e55Var.w;
        umf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = e55Var.x;
        umf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = e55Var.y;
        umf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        umf.l(parcel, 15, e55Var.H);
        umf.s(parcel, r);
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
                int z = tmf.z(parcel);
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
                            i = tmf.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = tmf.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = tmf.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = tmf.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = tmf.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = tmf.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = tmf.h(parcel, readInt);
                            break;
                        case '\t':
                            b = tmf.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = tmf.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = tmf.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = tmf.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = tmf.h(parcel, readInt);
                            break;
                        default:
                            tmf.y(parcel, readInt);
                            break;
                    }
                }
                tmf.m(parcel, z);
                return new zof(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = tmf.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = e55.I;
                pg4[] pg4VarArr = e55.J;
                pg4[] pg4VarArr2 = pg4VarArr;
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
                            i2 = tmf.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = tmf.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = tmf.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = tmf.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = tmf.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) tmf.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = tmf.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) tmf.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            tmf.y(parcel, readInt2);
                            break;
                        case '\n':
                            pg4VarArr = (pg4[]) tmf.k(parcel, readInt2, pg4.CREATOR);
                            break;
                        case 11:
                            pg4VarArr2 = (pg4[]) tmf.k(parcel, readInt2, pg4.CREATOR);
                            break;
                        case '\f':
                            z3 = tmf.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = tmf.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = tmf.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = tmf.h(parcel, readInt2);
                            break;
                    }
                }
                tmf.m(parcel, z2);
                return new e55(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, pg4VarArr, pg4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = tmf.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = tmf.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = tmf.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = tmf.h(parcel, readInt3);
                    } else if (c != 5) {
                        tmf.y(parcel, readInt3);
                    } else {
                        str18 = tmf.h(parcel, readInt3);
                    }
                }
                tmf.m(parcel, z5);
                return new y70(str, bool, str17, str18);
            case 3:
                int z6 = tmf.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        tmf.y(parcel, readInt4);
                    } else {
                        i6 = tmf.u(parcel, readInt4);
                    }
                }
                tmf.m(parcel, z6);
                return new bpf(i6);
            case 4:
                int z7 = tmf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        tmf.y(parcel, readInt5);
                    } else {
                        bArr = tmf.b(parcel, readInt5);
                    }
                }
                tmf.m(parcel, z7);
                return new nsf(bArr);
            case 5:
                int z8 = tmf.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = tmf.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        tmf.y(parcel, readInt6);
                    } else {
                        str19 = tmf.h(parcel, readInt6);
                    }
                }
                tmf.m(parcel, z8);
                sh0 sh0Var = new sh0();
                sh0Var.a = str7;
                sh0Var.b = str19;
                return sh0Var;
            case 6:
                int z9 = tmf.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = tmf.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        tmf.y(parcel, readInt7);
                    } else {
                        bundle = tmf.a(parcel, readInt7);
                    }
                }
                tmf.m(parcel, z9);
                return new jsf(i7, bundle);
            case 7:
                int z10 = tmf.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                kf6 kf6Var = null;
                og1 og1Var = null;
                ArrayList arrayList6 = null;
                pff pffVar = null;
                bpf bpfVar = null;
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
                            str20 = tmf.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = tmf.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = tmf.n(parcel, readInt8);
                            break;
                        case 5:
                            kf6Var = (kf6) tmf.g(parcel, readInt8, kf6.CREATOR);
                            break;
                        case 6:
                            z12 = tmf.n(parcel, readInt8);
                            break;
                        case 7:
                            og1Var = (og1) tmf.g(parcel, readInt8, og1.CREATOR);
                            break;
                        case '\b':
                            z13 = tmf.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = tmf.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = tmf.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = tmf.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = tmf.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = tmf.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = tmf.n(parcel, readInt8);
                            break;
                        case 15:
                            tmf.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = tmf.n(parcel, readInt8);
                            break;
                        case 17:
                            pffVar = (pff) tmf.g(parcel, readInt8, pff.CREATOR);
                            break;
                        case 18:
                            bpfVar = (bpf) tmf.g(parcel, readInt8, bpf.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt8);
                            break;
                    }
                }
                tmf.m(parcel, z10);
                return new qg1(str20, arrayList5, z11, kf6Var, z12, og1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, pffVar, bpfVar);
            case 8:
                int z19 = tmf.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = tmf.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = tmf.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        tmf.y(parcel, readInt9);
                    } else {
                        i8 = tmf.u(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z19);
                z36 z36Var = new z36();
                z36Var.a = str6;
                z36Var.b = str21;
                z36Var.c = i8;
                return z36Var;
            case 9:
                int z20 = tmf.z(parcel);
                String str22 = null;
                kcc kccVar = null;
                awc awcVar = null;
                awc awcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = tmf.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = tmf.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        kccVar = (kcc) tmf.g(parcel, readInt10, kcc.CREATOR);
                    } else if (c5 == 5) {
                        awcVar = (awc) tmf.g(parcel, readInt10, awc.CREATOR);
                    } else if (c5 != 6) {
                        tmf.y(parcel, readInt10);
                    } else {
                        awcVar2 = (awc) tmf.g(parcel, readInt10, awc.CREATOR);
                    }
                }
                tmf.m(parcel, z20);
                xgd xgdVar = new xgd();
                xgdVar.a = str5;
                xgdVar.b = str22;
                xgdVar.c = kccVar;
                xgdVar.d = awcVar;
                xgdVar.e = awcVar2;
                return xgdVar;
            case 10:
                int z21 = tmf.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = tmf.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = tmf.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = tmf.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        tmf.y(parcel, readInt11);
                    } else {
                        i9 = tmf.u(parcel, readInt11);
                    }
                }
                tmf.m(parcel, z21);
                return new qyf(f, i9, str4, str23);
            case 11:
                int z22 = tmf.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = tmf.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        tmf.y(parcel, readInt12);
                    } else {
                        i10 = tmf.u(parcel, readInt12);
                    }
                }
                tmf.m(parcel, z22);
                return new vyf(f, i10);
            case 12:
                int z23 = tmf.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) tmf.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = tmf.l(parcel, readInt13, z9g.CREATOR);
                    } else if (c8 != 3) {
                        tmf.y(parcel, readInt13);
                    } else {
                        strArr2 = tmf.i(parcel, readInt13);
                    }
                }
                tmf.m(parcel, z23);
                kxf kxfVar = new kxf();
                kxfVar.a = status;
                kxfVar.b = arrayList7;
                kxfVar.c = strArr2;
                return kxfVar;
            case 13:
                int z24 = tmf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        tmf.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) tmf.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                tmf.m(parcel, z24);
                return new oxf(pendingIntent);
            case 14:
                int z25 = tmf.z(parcel);
                String str24 = null;
                String str25 = null;
                nef nefVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                j5g j5gVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = tmf.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = tmf.h(parcel, readInt15);
                            break;
                        case 3:
                            nefVar = (nef) tmf.g(parcel, readInt15, nef.CREATOR);
                            break;
                        case 4:
                            str26 = tmf.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = tmf.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = tmf.s(parcel, readInt15);
                            break;
                        case 7:
                            j5gVar = (j5g) tmf.g(parcel, readInt15, j5g.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt15);
                            break;
                    }
                }
                tmf.m(parcel, z25);
                return new pxf(str24, str25, nefVar, str26, str27, f2, j5gVar);
            case 15:
                try {
                    return w81.a(parcel.readInt());
                } catch (v81 e) {
                    w5c.m(e);
                    return null;
                }
            case 16:
                int z26 = tmf.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = tmf.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            tmf.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = tmf.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = tmf.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = tmf.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = tmf.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = tmf.h(parcel, readInt16);
                            break;
                    }
                }
                tmf.m(parcel, z26);
                o66 o66Var = new o66();
                o66Var.a = arrayList4;
                o66Var.b = str28;
                o66Var.c = str29;
                o66Var.d = arrayList8;
                o66Var.e = z27;
                o66Var.f = str30;
                return o66Var;
            case 17:
                int z28 = tmf.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = tmf.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = tmf.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) tmf.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        tmf.y(parcel, readInt17);
                    } else {
                        bArr2 = tmf.b(parcel, readInt17);
                    }
                }
                tmf.m(parcel, z28);
                s1g s1gVar = new s1g();
                s1gVar.a = strArr;
                s1gVar.b = iArr;
                s1gVar.c = remoteViews;
                s1gVar.d = bArr2;
                return s1gVar;
            case 18:
                int z29 = tmf.z(parcel);
                nef nefVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = tmf.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = tmf.l(parcel, readInt18, pxf.CREATOR);
                    } else if (c10 != 3) {
                        tmf.y(parcel, readInt18);
                    } else {
                        nefVar2 = (nef) tmf.g(parcel, readInt18, nef.CREATOR);
                    }
                }
                tmf.m(parcel, z29);
                return new t1g(i11, arrayList3, nefVar2);
            case 19:
                int z30 = tmf.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = tmf.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = tmf.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = tmf.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        tmf.y(parcel, readInt19);
                    } else {
                        bArr5 = tmf.b(parcel, readInt19);
                    }
                }
                tmf.m(parcel, z30);
                return new y1g(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = tmf.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                kcc kccVar2 = null;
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
                tv6 tv6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    kcc kccVar3 = kccVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = tmf.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = tmf.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = tmf.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = tmf.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = tmf.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = tmf.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = tmf.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = tmf.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = tmf.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = tmf.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = tmf.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = tmf.l(parcel, readInt20, xgd.CREATOR);
                            break;
                        case 14:
                            kccVar2 = (kcc) tmf.g(parcel, readInt20, kcc.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = tmf.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = tmf.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = tmf.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = tmf.l(parcel, readInt20, cc6.CREATOR);
                            break;
                        case 19:
                            z32 = tmf.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = tmf.l(parcel, readInt20, awc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = tmf.l(parcel, readInt20, v5c.CREATOR);
                            break;
                        case 22:
                            arrayList16 = tmf.l(parcel, readInt20, awc.CREATOR);
                            break;
                        case 23:
                            tv6Var = (tv6) tmf.g(parcel, readInt20, tv6.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt20);
                            break;
                    }
                    kccVar2 = kccVar3;
                }
                tmf.m(parcel, z31);
                vv6 vv6Var = new vv6();
                vv6Var.a = str3;
                vv6Var.b = str35;
                vv6Var.c = str36;
                vv6Var.d = str37;
                vv6Var.e = str38;
                vv6Var.f = str39;
                vv6Var.h = str33;
                vv6Var.n = str32;
                vv6Var.r = str31;
                vv6Var.s = str34;
                vv6Var.w = i12;
                vv6Var.x = arrayList9;
                vv6Var.y = kccVar2;
                vv6Var.H = arrayList12;
                vv6Var.I = str40;
                vv6Var.J = str41;
                vv6Var.K = arrayList13;
                vv6Var.L = z32;
                vv6Var.M = arrayList14;
                vv6Var.N = arrayList15;
                vv6Var.O = arrayList16;
                vv6Var.P = tv6Var;
                return vv6Var;
            case 21:
                int z33 = tmf.z(parcel);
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
                nag nagVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = tmf.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = tmf.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = tmf.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = tmf.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = tmf.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = tmf.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = tmf.l(parcel, readInt21, lld.CREATOR);
                            break;
                        case '\t':
                            i15 = tmf.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = tmf.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = tmf.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = tmf.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = tmf.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = tmf.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = tmf.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = tmf.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = tmf.n(parcel, readInt21);
                            break;
                        case 18:
                            nagVar = (nag) tmf.g(parcel, readInt21, nag.CREATOR);
                            break;
                        case 19:
                            num = tmf.v(parcel, readInt21);
                            break;
                        default:
                            tmf.y(parcel, readInt21);
                            break;
                    }
                }
                tmf.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, nagVar, num);
            case 22:
                int z35 = tmf.z(parcel);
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
                            str51 = tmf.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = tmf.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = tmf.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = tmf.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = tmf.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = tmf.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = tmf.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = tmf.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = tmf.u(parcel, readInt22);
                            break;
                        default:
                            tmf.y(parcel, readInt22);
                            break;
                    }
                }
                tmf.m(parcel, z35);
                return new r3g(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = tmf.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                uxd uxdVar = null;
                uxd uxdVar2 = null;
                vv6[] vv6VarArr = null;
                h78[] h78VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                z36[] z36VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = tmf.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = tmf.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = tmf.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = tmf.h(parcel, readInt23);
                            break;
                        case 6:
                            uxdVar = (uxd) tmf.g(parcel, readInt23, uxd.CREATOR);
                            break;
                        case 7:
                            uxdVar2 = (uxd) tmf.g(parcel, readInt23, uxd.CREATOR);
                            break;
                        case '\b':
                            vv6VarArr = (vv6[]) tmf.k(parcel, readInt23, vv6.CREATOR);
                            break;
                        case '\t':
                            h78VarArr = (h78[]) tmf.k(parcel, readInt23, h78.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) tmf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) tmf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            z36VarArr = (z36[]) tmf.k(parcel, readInt23, z36.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt23);
                            break;
                    }
                }
                tmf.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = uxdVar;
                maskedWallet.f = uxdVar2;
                maskedWallet.h = vv6VarArr;
                maskedWallet.n = h78VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = z36VarArr;
                return maskedWallet;
            case 24:
                int z39 = tmf.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = tmf.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        tmf.y(parcel, readInt24);
                    } else {
                        arrayList2 = tmf.j(parcel, readInt24);
                    }
                }
                tmf.m(parcel, z39);
                return new j5g(arrayList2, z40);
            case 25:
                int z41 = tmf.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        tmf.y(parcel, readInt25);
                    } else {
                        arrayList = tmf.l(parcel, readInt25, y1g.CREATOR);
                    }
                }
                tmf.m(parcel, z41);
                return new k5g(arrayList);
            case 26:
                int z42 = tmf.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                jsf[] jsfVarArr = null;
                String str60 = null;
                u7g u7gVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = tmf.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = tmf.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = tmf.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = tmf.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = tmf.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = tmf.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = tmf.h(parcel, readInt26);
                                break;
                            case 7:
                                jsfVarArr = (jsf[]) tmf.k(parcel, readInt26, jsf.CREATOR);
                                break;
                            default:
                                tmf.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        u7gVar = (u7g) tmf.g(parcel, readInt26, u7g.CREATOR);
                    }
                }
                tmf.m(parcel, z42);
                return new d5g(str57, str58, z43, i20, z44, str59, jsfVarArr, str60, u7gVar);
            case 27:
                int z45 = tmf.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = tmf.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = tmf.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = tmf.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = tmf.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        tmf.y(parcel, readInt27);
                    } else {
                        j2 = tmf.w(parcel, readInt27);
                    }
                }
                tmf.m(parcel, z45);
                return new r7g(i21, i22, i23, j2, i24);
            case 28:
                int z46 = tmf.z(parcel);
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
                            int x = tmf.x(parcel, readInt28);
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
                            bitmap = (Bitmap) tmf.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = tmf.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = tmf.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = tmf.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = tmf.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = tmf.u(parcel, readInt28);
                            break;
                        default:
                            tmf.y(parcel, readInt28);
                            break;
                    }
                }
                tmf.m(parcel, z46);
                return new d8g(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = tmf.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = tmf.l(parcel, readInt29, d8g.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = tmf.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) tmf.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        tmf.y(parcel, readInt29);
                    } else {
                        int x3 = tmf.x(parcel, readInt29);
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
                tmf.m(parcel, z47);
                return new f8g(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zof[i];
            case 1:
                return new e55[i];
            case 2:
                return new y70[i];
            case 3:
                return new bpf[i];
            case 4:
                return new nsf[i];
            case 5:
                return new sh0[i];
            case 6:
                return new jsf[i];
            case 7:
                return new qg1[i];
            case 8:
                return new z36[i];
            case 9:
                return new xgd[i];
            case 10:
                return new qyf[i];
            case 11:
                return new vyf[i];
            case 12:
                return new kxf[i];
            case 13:
                return new oxf[i];
            case 14:
                return new pxf[i];
            case 15:
                return new w81[i];
            case 16:
                return new o66[i];
            case 17:
                return new s1g[i];
            case 18:
                return new t1g[i];
            case 19:
                return new y1g[i];
            case 20:
                return new vv6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new r3g[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new j5g[i];
            case 25:
                return new k5g[i];
            case 26:
                return new d5g[i];
            case 27:
                return new r7g[i];
            case 28:
                return new d8g[i];
            default:
                return new f8g[i];
        }
    }
}
