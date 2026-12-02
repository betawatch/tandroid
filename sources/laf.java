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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class laf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ laf(byte b) {
        this.a = b;
    }

    public static void a(ux4 ux4Var, Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = ux4Var.a;
        y3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = ux4Var.b;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = ux4Var.c;
        y3f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        y3f.l(parcel, 4, ux4Var.d);
        y3f.f(parcel, 5, ux4Var.e);
        y3f.o(parcel, 6, ux4Var.f, i);
        y3f.b(parcel, 7, ux4Var.h);
        y3f.k(parcel, 8, ux4Var.n, i);
        y3f.o(parcel, 10, ux4Var.r, i);
        y3f.o(parcel, 11, ux4Var.s, i);
        boolean z = ux4Var.w;
        y3f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = ux4Var.x;
        y3f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = ux4Var.y;
        y3f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        y3f.l(parcel, 15, ux4Var.E);
        y3f.s(parcel, r);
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
                int z = x3f.z(parcel);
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
                            i = x3f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = x3f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = x3f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = x3f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = x3f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = x3f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = x3f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = x3f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = x3f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = x3f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = x3f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = x3f.h(parcel, readInt);
                            break;
                        default:
                            x3f.y(parcel, readInt);
                            break;
                    }
                }
                x3f.m(parcel, z);
                return new v6f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = x3f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = ux4.F;
                ga4[] ga4VarArr = ux4.G;
                ga4[] ga4VarArr2 = ga4VarArr;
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
                            i2 = x3f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = x3f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = x3f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = x3f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = x3f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) x3f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = x3f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) x3f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            x3f.y(parcel, readInt2);
                            break;
                        case '\n':
                            ga4VarArr = (ga4[]) x3f.k(parcel, readInt2, ga4.CREATOR);
                            break;
                        case 11:
                            ga4VarArr2 = (ga4[]) x3f.k(parcel, readInt2, ga4.CREATOR);
                            break;
                        case '\f':
                            z3 = x3f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = x3f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = x3f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = x3f.h(parcel, readInt2);
                            break;
                    }
                }
                x3f.m(parcel, z2);
                return new ux4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, ga4VarArr, ga4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = x3f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = x3f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = x3f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = x3f.h(parcel, readInt3);
                    } else if (c != 5) {
                        x3f.y(parcel, readInt3);
                    } else {
                        str18 = x3f.h(parcel, readInt3);
                    }
                }
                x3f.m(parcel, z5);
                return new o50(str, bool, str17, str18);
            case 3:
                int z6 = x3f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        x3f.y(parcel, readInt4);
                    } else {
                        i6 = x3f.u(parcel, readInt4);
                    }
                }
                x3f.m(parcel, z6);
                return new x6f(i6);
            case 4:
                int z7 = x3f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        x3f.y(parcel, readInt5);
                    } else {
                        bArr = x3f.b(parcel, readInt5);
                    }
                }
                x3f.m(parcel, z7);
                return new jaf(bArr);
            case 5:
                int z8 = x3f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = x3f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        x3f.y(parcel, readInt6);
                    } else {
                        str19 = x3f.h(parcel, readInt6);
                    }
                }
                x3f.m(parcel, z8);
                hf0 hf0Var = new hf0();
                hf0Var.a = str7;
                hf0Var.b = str19;
                return hf0Var;
            case 6:
                int z9 = x3f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = x3f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        x3f.y(parcel, readInt7);
                    } else {
                        bundle = x3f.a(parcel, readInt7);
                    }
                }
                x3f.m(parcel, z9);
                return new faf(i7, bundle);
            case 7:
                int z10 = x3f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                h56 h56Var = null;
                xd1 xd1Var = null;
                ArrayList arrayList6 = null;
                lxe lxeVar = null;
                x6f x6fVar = null;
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
                            str20 = x3f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = x3f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = x3f.n(parcel, readInt8);
                            break;
                        case 5:
                            h56Var = (h56) x3f.g(parcel, readInt8, h56.CREATOR);
                            break;
                        case 6:
                            z12 = x3f.n(parcel, readInt8);
                            break;
                        case 7:
                            xd1Var = (xd1) x3f.g(parcel, readInt8, xd1.CREATOR);
                            break;
                        case '\b':
                            z13 = x3f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = x3f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = x3f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = x3f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = x3f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = x3f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = x3f.n(parcel, readInt8);
                            break;
                        case 15:
                            x3f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = x3f.n(parcel, readInt8);
                            break;
                        case 17:
                            lxeVar = (lxe) x3f.g(parcel, readInt8, lxe.CREATOR);
                            break;
                        case 18:
                            x6fVar = (x6f) x3f.g(parcel, readInt8, x6f.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt8);
                            break;
                    }
                }
                x3f.m(parcel, z10);
                return new zd1(str20, arrayList5, z11, h56Var, z12, xd1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, lxeVar, x6fVar);
            case 8:
                int z19 = x3f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = x3f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = x3f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        x3f.y(parcel, readInt9);
                    } else {
                        i8 = x3f.u(parcel, readInt9);
                    }
                }
                x3f.m(parcel, z19);
                du5 du5Var = new du5();
                du5Var.a = str6;
                du5Var.b = str21;
                du5Var.c = i8;
                return du5Var;
            case 9:
                int z20 = x3f.z(parcel);
                String str22 = null;
                twb twbVar = null;
                wfc wfcVar = null;
                wfc wfcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = x3f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = x3f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        twbVar = (twb) x3f.g(parcel, readInt10, twb.CREATOR);
                    } else if (c5 == 5) {
                        wfcVar = (wfc) x3f.g(parcel, readInt10, wfc.CREATOR);
                    } else if (c5 != 6) {
                        x3f.y(parcel, readInt10);
                    } else {
                        wfcVar2 = (wfc) x3f.g(parcel, readInt10, wfc.CREATOR);
                    }
                }
                x3f.m(parcel, z20);
                tyc tycVar = new tyc();
                tycVar.a = str5;
                tycVar.b = str22;
                tycVar.c = twbVar;
                tycVar.d = wfcVar;
                tycVar.e = wfcVar2;
                return tycVar;
            case 10:
                int z21 = x3f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = x3f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = x3f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = x3f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        x3f.y(parcel, readInt11);
                    } else {
                        i9 = x3f.u(parcel, readInt11);
                    }
                }
                x3f.m(parcel, z21);
                return new mgf(f, i9, str4, str23);
            case 11:
                int z22 = x3f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = x3f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        x3f.y(parcel, readInt12);
                    } else {
                        i10 = x3f.u(parcel, readInt12);
                    }
                }
                x3f.m(parcel, z22);
                return new rgf(f, i10);
            case 12:
                int z23 = x3f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) x3f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = x3f.l(parcel, readInt13, vrf.CREATOR);
                    } else if (c8 != 3) {
                        x3f.y(parcel, readInt13);
                    } else {
                        strArr2 = x3f.i(parcel, readInt13);
                    }
                }
                x3f.m(parcel, z23);
                fff fffVar = new fff();
                fffVar.a = status;
                fffVar.b = arrayList7;
                fffVar.c = strArr2;
                return fffVar;
            case 13:
                int z24 = x3f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        x3f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) x3f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                x3f.m(parcel, z24);
                return new jff(pendingIntent);
            case 14:
                int z25 = x3f.z(parcel);
                String str24 = null;
                String str25 = null;
                jwe jweVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                fnf fnfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = x3f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = x3f.h(parcel, readInt15);
                            break;
                        case 3:
                            jweVar = (jwe) x3f.g(parcel, readInt15, jwe.CREATOR);
                            break;
                        case 4:
                            str26 = x3f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = x3f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = x3f.s(parcel, readInt15);
                            break;
                        case 7:
                            fnfVar = (fnf) x3f.g(parcel, readInt15, fnf.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt15);
                            break;
                    }
                }
                x3f.m(parcel, z25);
                return new kff(str24, str25, jweVar, str26, str27, f2, fnfVar);
            case 15:
                try {
                    return f61.a(parcel.readInt());
                } catch (e61 e) {
                    rmb.h(e);
                    return null;
                }
            case 16:
                int z26 = x3f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = x3f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            x3f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = x3f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = x3f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = x3f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = x3f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = x3f.h(parcel, readInt16);
                            break;
                    }
                }
                x3f.m(parcel, z26);
                qw5 qw5Var = new qw5();
                qw5Var.a = arrayList4;
                qw5Var.b = str28;
                qw5Var.c = str29;
                qw5Var.d = arrayList8;
                qw5Var.e = z27;
                qw5Var.f = str30;
                return qw5Var;
            case 17:
                int z28 = x3f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = x3f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = x3f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) x3f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        x3f.y(parcel, readInt17);
                    } else {
                        bArr2 = x3f.b(parcel, readInt17);
                    }
                }
                x3f.m(parcel, z28);
                ojf ojfVar = new ojf();
                ojfVar.a = strArr;
                ojfVar.b = iArr;
                ojfVar.c = remoteViews;
                ojfVar.d = bArr2;
                return ojfVar;
            case 18:
                int z29 = x3f.z(parcel);
                jwe jweVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = x3f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = x3f.l(parcel, readInt18, kff.CREATOR);
                    } else if (c10 != 3) {
                        x3f.y(parcel, readInt18);
                    } else {
                        jweVar2 = (jwe) x3f.g(parcel, readInt18, jwe.CREATOR);
                    }
                }
                x3f.m(parcel, z29);
                return new pjf(i11, arrayList3, jweVar2);
            case 19:
                int z30 = x3f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = x3f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = x3f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = x3f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        x3f.y(parcel, readInt19);
                    } else {
                        bArr5 = x3f.b(parcel, readInt19);
                    }
                }
                x3f.m(parcel, z30);
                return new ujf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = x3f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                twb twbVar2 = null;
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
                ml6 ml6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    twb twbVar3 = twbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = x3f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = x3f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = x3f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = x3f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = x3f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = x3f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = x3f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = x3f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = x3f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = x3f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = x3f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = x3f.l(parcel, readInt20, tyc.CREATOR);
                            break;
                        case 14:
                            twbVar2 = (twb) x3f.g(parcel, readInt20, twb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = x3f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = x3f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = x3f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = x3f.l(parcel, readInt20, b26.CREATOR);
                            break;
                        case 19:
                            z32 = x3f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = x3f.l(parcel, readInt20, wfc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = x3f.l(parcel, readInt20, qqb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = x3f.l(parcel, readInt20, wfc.CREATOR);
                            break;
                        case 23:
                            ml6Var = (ml6) x3f.g(parcel, readInt20, ml6.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt20);
                            break;
                    }
                    twbVar2 = twbVar3;
                }
                x3f.m(parcel, z31);
                ol6 ol6Var = new ol6();
                ol6Var.a = str3;
                ol6Var.b = str35;
                ol6Var.c = str36;
                ol6Var.d = str37;
                ol6Var.e = str38;
                ol6Var.f = str39;
                ol6Var.h = str33;
                ol6Var.n = str32;
                ol6Var.r = str31;
                ol6Var.s = str34;
                ol6Var.w = i12;
                ol6Var.x = arrayList9;
                ol6Var.y = twbVar2;
                ol6Var.E = arrayList12;
                ol6Var.F = str40;
                ol6Var.G = str41;
                ol6Var.H = arrayList13;
                ol6Var.I = z32;
                ol6Var.J = arrayList14;
                ol6Var.K = arrayList15;
                ol6Var.L = arrayList16;
                ol6Var.M = ml6Var;
                return ol6Var;
            case 21:
                int z33 = x3f.z(parcel);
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
                jsf jsfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = x3f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = x3f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = x3f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = x3f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = x3f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = x3f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = x3f.l(parcel, readInt21, d3d.CREATOR);
                            break;
                        case '\t':
                            i15 = x3f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = x3f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = x3f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = x3f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = x3f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = x3f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = x3f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = x3f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = x3f.n(parcel, readInt21);
                            break;
                        case 18:
                            jsfVar = (jsf) x3f.g(parcel, readInt21, jsf.CREATOR);
                            break;
                        case 19:
                            num = x3f.v(parcel, readInt21);
                            break;
                        default:
                            x3f.y(parcel, readInt21);
                            break;
                    }
                }
                x3f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, jsfVar, num);
            case 22:
                int z35 = x3f.z(parcel);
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
                            str51 = x3f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = x3f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = x3f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = x3f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = x3f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = x3f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = x3f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = x3f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = x3f.u(parcel, readInt22);
                            break;
                        default:
                            x3f.y(parcel, readInt22);
                            break;
                    }
                }
                x3f.m(parcel, z35);
                return new nlf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = x3f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                hfd hfdVar = null;
                hfd hfdVar2 = null;
                ol6[] ol6VarArr = null;
                ov7[] ov7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                du5[] du5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = x3f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = x3f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = x3f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = x3f.h(parcel, readInt23);
                            break;
                        case 6:
                            hfdVar = (hfd) x3f.g(parcel, readInt23, hfd.CREATOR);
                            break;
                        case 7:
                            hfdVar2 = (hfd) x3f.g(parcel, readInt23, hfd.CREATOR);
                            break;
                        case '\b':
                            ol6VarArr = (ol6[]) x3f.k(parcel, readInt23, ol6.CREATOR);
                            break;
                        case '\t':
                            ov7VarArr = (ov7[]) x3f.k(parcel, readInt23, ov7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) x3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) x3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            du5VarArr = (du5[]) x3f.k(parcel, readInt23, du5.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt23);
                            break;
                    }
                }
                x3f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = hfdVar;
                maskedWallet.f = hfdVar2;
                maskedWallet.h = ol6VarArr;
                maskedWallet.n = ov7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = du5VarArr;
                return maskedWallet;
            case 24:
                int z39 = x3f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = x3f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        x3f.y(parcel, readInt24);
                    } else {
                        arrayList2 = x3f.j(parcel, readInt24);
                    }
                }
                x3f.m(parcel, z39);
                return new fnf(arrayList2, z40);
            case 25:
                int z41 = x3f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        x3f.y(parcel, readInt25);
                    } else {
                        arrayList = x3f.l(parcel, readInt25, ujf.CREATOR);
                    }
                }
                x3f.m(parcel, z41);
                return new gnf(arrayList);
            case 26:
                int z42 = x3f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                faf[] fafVarArr = null;
                String str60 = null;
                qpf qpfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = x3f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = x3f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = x3f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = x3f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = x3f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = x3f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = x3f.h(parcel, readInt26);
                                break;
                            case 7:
                                fafVarArr = (faf[]) x3f.k(parcel, readInt26, faf.CREATOR);
                                break;
                            default:
                                x3f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        qpfVar = (qpf) x3f.g(parcel, readInt26, qpf.CREATOR);
                    }
                }
                x3f.m(parcel, z42);
                return new zmf(str57, str58, z43, i20, z44, str59, fafVarArr, str60, qpfVar);
            case 27:
                int z45 = x3f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = x3f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = x3f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = x3f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = x3f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        x3f.y(parcel, readInt27);
                    } else {
                        j2 = x3f.w(parcel, readInt27);
                    }
                }
                x3f.m(parcel, z45);
                return new npf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = x3f.z(parcel);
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
                            int x = x3f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) x3f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = x3f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = x3f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = x3f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = x3f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = x3f.u(parcel, readInt28);
                            break;
                        default:
                            x3f.y(parcel, readInt28);
                            break;
                    }
                }
                x3f.m(parcel, z46);
                return new zpf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = x3f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = x3f.l(parcel, readInt29, zpf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = x3f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) x3f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        x3f.y(parcel, readInt29);
                    } else {
                        int x3 = x3f.x(parcel, readInt29);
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
                x3f.m(parcel, z47);
                return new bqf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v6f[i];
            case 1:
                return new ux4[i];
            case 2:
                return new o50[i];
            case 3:
                return new x6f[i];
            case 4:
                return new jaf[i];
            case 5:
                return new hf0[i];
            case 6:
                return new faf[i];
            case 7:
                return new zd1[i];
            case 8:
                return new du5[i];
            case 9:
                return new tyc[i];
            case 10:
                return new mgf[i];
            case 11:
                return new rgf[i];
            case 12:
                return new fff[i];
            case 13:
                return new jff[i];
            case 14:
                return new kff[i];
            case 15:
                return new f61[i];
            case 16:
                return new qw5[i];
            case 17:
                return new ojf[i];
            case 18:
                return new pjf[i];
            case 19:
                return new ujf[i];
            case 20:
                return new ol6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new nlf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new fnf[i];
            case 25:
                return new gnf[i];
            case 26:
                return new zmf[i];
            case 27:
                return new npf[i];
            case 28:
                return new zpf[i];
            default:
                return new bqf[i];
        }
    }
}
