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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cqf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ cqf(byte b) {
        this.a = b;
    }

    public static void a(a45 a45Var, Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = a45Var.a;
        hkf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = a45Var.b;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = a45Var.c;
        hkf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        hkf.l(parcel, 4, a45Var.d);
        hkf.f(parcel, 5, a45Var.e);
        hkf.o(parcel, 6, a45Var.f, i);
        hkf.b(parcel, 7, a45Var.h);
        hkf.k(parcel, 8, a45Var.n, i);
        hkf.o(parcel, 10, a45Var.r, i);
        hkf.o(parcel, 11, a45Var.s, i);
        boolean z = a45Var.w;
        hkf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = a45Var.x;
        hkf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = a45Var.y;
        hkf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        hkf.l(parcel, 15, a45Var.H);
        hkf.s(parcel, r);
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
                int z = gkf.z(parcel);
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
                            i = gkf.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = gkf.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = gkf.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = gkf.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = gkf.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = gkf.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = gkf.h(parcel, readInt);
                            break;
                        case '\t':
                            b = gkf.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = gkf.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = gkf.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = gkf.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = gkf.h(parcel, readInt);
                            break;
                        default:
                            gkf.y(parcel, readInt);
                            break;
                    }
                }
                gkf.m(parcel, z);
                return new mmf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = gkf.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = a45.I;
                lf4[] lf4VarArr = a45.J;
                lf4[] lf4VarArr2 = lf4VarArr;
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
                            i2 = gkf.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = gkf.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = gkf.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = gkf.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = gkf.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) gkf.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = gkf.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) gkf.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            gkf.y(parcel, readInt2);
                            break;
                        case '\n':
                            lf4VarArr = (lf4[]) gkf.k(parcel, readInt2, lf4.CREATOR);
                            break;
                        case 11:
                            lf4VarArr2 = (lf4[]) gkf.k(parcel, readInt2, lf4.CREATOR);
                            break;
                        case '\f':
                            z3 = gkf.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = gkf.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = gkf.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = gkf.h(parcel, readInt2);
                            break;
                    }
                }
                gkf.m(parcel, z2);
                return new a45(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, lf4VarArr, lf4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = gkf.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = gkf.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = gkf.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = gkf.h(parcel, readInt3);
                    } else if (c != 5) {
                        gkf.y(parcel, readInt3);
                    } else {
                        str18 = gkf.h(parcel, readInt3);
                    }
                }
                gkf.m(parcel, z5);
                return new y60(str, bool, str17, str18);
            case 3:
                int z6 = gkf.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        gkf.y(parcel, readInt4);
                    } else {
                        i6 = gkf.u(parcel, readInt4);
                    }
                }
                gkf.m(parcel, z6);
                return new omf(i6);
            case 4:
                int z7 = gkf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        gkf.y(parcel, readInt5);
                    } else {
                        bArr = gkf.b(parcel, readInt5);
                    }
                }
                gkf.m(parcel, z7);
                return new aqf(bArr);
            case 5:
                int z8 = gkf.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = gkf.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        gkf.y(parcel, readInt6);
                    } else {
                        str19 = gkf.h(parcel, readInt6);
                    }
                }
                gkf.m(parcel, z8);
                rg0 rg0Var = new rg0();
                rg0Var.a = str7;
                rg0Var.b = str19;
                return rg0Var;
            case 6:
                int z9 = gkf.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = gkf.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        gkf.y(parcel, readInt7);
                    } else {
                        bundle = gkf.a(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z9);
                return new wpf(i7, bundle);
            case 7:
                int z10 = gkf.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                be6 be6Var = null;
                of1 of1Var = null;
                ArrayList arrayList6 = null;
                cdf cdfVar = null;
                omf omfVar = null;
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
                            str20 = gkf.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = gkf.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = gkf.n(parcel, readInt8);
                            break;
                        case 5:
                            be6Var = (be6) gkf.g(parcel, readInt8, be6.CREATOR);
                            break;
                        case 6:
                            z12 = gkf.n(parcel, readInt8);
                            break;
                        case 7:
                            of1Var = (of1) gkf.g(parcel, readInt8, of1.CREATOR);
                            break;
                        case '\b':
                            z13 = gkf.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = gkf.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = gkf.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = gkf.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = gkf.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = gkf.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = gkf.n(parcel, readInt8);
                            break;
                        case 15:
                            gkf.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = gkf.n(parcel, readInt8);
                            break;
                        case 17:
                            cdfVar = (cdf) gkf.g(parcel, readInt8, cdf.CREATOR);
                            break;
                        case 18:
                            omfVar = (omf) gkf.g(parcel, readInt8, omf.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt8);
                            break;
                    }
                }
                gkf.m(parcel, z10);
                return new qf1(str20, arrayList5, z11, be6Var, z12, of1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, cdfVar, omfVar);
            case 8:
                int z19 = gkf.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = gkf.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = gkf.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        gkf.y(parcel, readInt9);
                    } else {
                        i8 = gkf.u(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z19);
                s26 s26Var = new s26();
                s26Var.a = str6;
                s26Var.b = str21;
                s26Var.c = i8;
                return s26Var;
            case 9:
                int z20 = gkf.z(parcel);
                String str22 = null;
                iac iacVar = null;
                stc stcVar = null;
                stc stcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = gkf.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = gkf.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        iacVar = (iac) gkf.g(parcel, readInt10, iac.CREATOR);
                    } else if (c5 == 5) {
                        stcVar = (stc) gkf.g(parcel, readInt10, stc.CREATOR);
                    } else if (c5 != 6) {
                        gkf.y(parcel, readInt10);
                    } else {
                        stcVar2 = (stc) gkf.g(parcel, readInt10, stc.CREATOR);
                    }
                }
                gkf.m(parcel, z20);
                ked kedVar = new ked();
                kedVar.a = str5;
                kedVar.b = str22;
                kedVar.c = iacVar;
                kedVar.d = stcVar;
                kedVar.e = stcVar2;
                return kedVar;
            case 10:
                int z21 = gkf.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = gkf.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = gkf.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = gkf.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        gkf.y(parcel, readInt11);
                    } else {
                        i9 = gkf.u(parcel, readInt11);
                    }
                }
                gkf.m(parcel, z21);
                return new dwf(f, i9, str4, str23);
            case 11:
                int z22 = gkf.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = gkf.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        gkf.y(parcel, readInt12);
                    } else {
                        i10 = gkf.u(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z22);
                return new iwf(f, i10);
            case 12:
                int z23 = gkf.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) gkf.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = gkf.l(parcel, readInt13, n7g.CREATOR);
                    } else if (c8 != 3) {
                        gkf.y(parcel, readInt13);
                    } else {
                        strArr2 = gkf.i(parcel, readInt13);
                    }
                }
                gkf.m(parcel, z23);
                xuf xufVar = new xuf();
                xufVar.a = status;
                xufVar.b = arrayList7;
                xufVar.c = strArr2;
                return xufVar;
            case 13:
                int z24 = gkf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        gkf.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) gkf.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                gkf.m(parcel, z24);
                return new bvf(pendingIntent);
            case 14:
                int z25 = gkf.z(parcel);
                String str24 = null;
                String str25 = null;
                acf acfVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                x2g x2gVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = gkf.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = gkf.h(parcel, readInt15);
                            break;
                        case 3:
                            acfVar = (acf) gkf.g(parcel, readInt15, acf.CREATOR);
                            break;
                        case 4:
                            str26 = gkf.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = gkf.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = gkf.s(parcel, readInt15);
                            break;
                        case 7:
                            x2gVar = (x2g) gkf.g(parcel, readInt15, x2g.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt15);
                            break;
                    }
                }
                gkf.m(parcel, z25);
                return new cvf(str24, str25, acfVar, str26, str27, f2, x2gVar);
            case 15:
                try {
                    return w71.a(parcel.readInt());
                } catch (v71 e) {
                    nhc.n(e);
                    return null;
                }
            case 16:
                int z26 = gkf.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = gkf.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            gkf.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = gkf.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = gkf.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = gkf.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = gkf.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = gkf.h(parcel, readInt16);
                            break;
                    }
                }
                gkf.m(parcel, z26);
                g56 g56Var = new g56();
                g56Var.a = arrayList4;
                g56Var.b = str28;
                g56Var.c = str29;
                g56Var.d = arrayList8;
                g56Var.e = z27;
                g56Var.f = str30;
                return g56Var;
            case 17:
                int z28 = gkf.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = gkf.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = gkf.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) gkf.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        gkf.y(parcel, readInt17);
                    } else {
                        bArr2 = gkf.b(parcel, readInt17);
                    }
                }
                gkf.m(parcel, z28);
                fzf fzfVar = new fzf();
                fzfVar.a = strArr;
                fzfVar.b = iArr;
                fzfVar.c = remoteViews;
                fzfVar.d = bArr2;
                return fzfVar;
            case 18:
                int z29 = gkf.z(parcel);
                acf acfVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = gkf.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = gkf.l(parcel, readInt18, cvf.CREATOR);
                    } else if (c10 != 3) {
                        gkf.y(parcel, readInt18);
                    } else {
                        acfVar2 = (acf) gkf.g(parcel, readInt18, acf.CREATOR);
                    }
                }
                gkf.m(parcel, z29);
                return new gzf(i11, arrayList3, acfVar2);
            case 19:
                int z30 = gkf.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = gkf.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = gkf.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = gkf.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        gkf.y(parcel, readInt19);
                    } else {
                        bArr5 = gkf.b(parcel, readInt19);
                    }
                }
                gkf.m(parcel, z30);
                return new mzf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = gkf.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                iac iacVar2 = null;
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
                ju6 ju6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    iac iacVar3 = iacVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = gkf.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = gkf.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = gkf.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = gkf.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = gkf.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = gkf.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = gkf.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = gkf.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = gkf.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = gkf.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = gkf.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = gkf.l(parcel, readInt20, ked.CREATOR);
                            break;
                        case 14:
                            iacVar2 = (iac) gkf.g(parcel, readInt20, iac.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = gkf.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = gkf.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = gkf.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = gkf.l(parcel, readInt20, ua6.CREATOR);
                            break;
                        case 19:
                            z32 = gkf.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = gkf.l(parcel, readInt20, stc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = gkf.l(parcel, readInt20, u3c.CREATOR);
                            break;
                        case 22:
                            arrayList16 = gkf.l(parcel, readInt20, stc.CREATOR);
                            break;
                        case 23:
                            ju6Var = (ju6) gkf.g(parcel, readInt20, ju6.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt20);
                            break;
                    }
                    iacVar2 = iacVar3;
                }
                gkf.m(parcel, z31);
                lu6 lu6Var = new lu6();
                lu6Var.a = str3;
                lu6Var.b = str35;
                lu6Var.c = str36;
                lu6Var.d = str37;
                lu6Var.e = str38;
                lu6Var.f = str39;
                lu6Var.h = str33;
                lu6Var.n = str32;
                lu6Var.r = str31;
                lu6Var.s = str34;
                lu6Var.w = i12;
                lu6Var.x = arrayList9;
                lu6Var.y = iacVar2;
                lu6Var.H = arrayList12;
                lu6Var.I = str40;
                lu6Var.J = str41;
                lu6Var.K = arrayList13;
                lu6Var.L = z32;
                lu6Var.M = arrayList14;
                lu6Var.N = arrayList15;
                lu6Var.O = arrayList16;
                lu6Var.P = ju6Var;
                return lu6Var;
            case 21:
                int z33 = gkf.z(parcel);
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
                b8g b8gVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = gkf.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = gkf.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = gkf.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = gkf.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = gkf.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = gkf.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = gkf.l(parcel, readInt21, wid.CREATOR);
                            break;
                        case '\t':
                            i15 = gkf.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = gkf.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = gkf.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = gkf.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = gkf.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = gkf.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = gkf.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = gkf.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = gkf.n(parcel, readInt21);
                            break;
                        case 18:
                            b8gVar = (b8g) gkf.g(parcel, readInt21, b8g.CREATOR);
                            break;
                        case 19:
                            num = gkf.v(parcel, readInt21);
                            break;
                        default:
                            gkf.y(parcel, readInt21);
                            break;
                    }
                }
                gkf.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, b8gVar, num);
            case 22:
                int z35 = gkf.z(parcel);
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
                            str51 = gkf.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = gkf.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = gkf.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = gkf.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = gkf.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = gkf.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = gkf.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = gkf.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = gkf.u(parcel, readInt22);
                            break;
                        default:
                            gkf.y(parcel, readInt22);
                            break;
                    }
                }
                gkf.m(parcel, z35);
                return new f1g(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = gkf.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                gvd gvdVar = null;
                gvd gvdVar2 = null;
                lu6[] lu6VarArr = null;
                s58[] s58VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                s26[] s26VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = gkf.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = gkf.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = gkf.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = gkf.h(parcel, readInt23);
                            break;
                        case 6:
                            gvdVar = (gvd) gkf.g(parcel, readInt23, gvd.CREATOR);
                            break;
                        case 7:
                            gvdVar2 = (gvd) gkf.g(parcel, readInt23, gvd.CREATOR);
                            break;
                        case '\b':
                            lu6VarArr = (lu6[]) gkf.k(parcel, readInt23, lu6.CREATOR);
                            break;
                        case '\t':
                            s58VarArr = (s58[]) gkf.k(parcel, readInt23, s58.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) gkf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) gkf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            s26VarArr = (s26[]) gkf.k(parcel, readInt23, s26.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt23);
                            break;
                    }
                }
                gkf.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = gvdVar;
                maskedWallet.f = gvdVar2;
                maskedWallet.h = lu6VarArr;
                maskedWallet.n = s58VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = s26VarArr;
                return maskedWallet;
            case 24:
                int z39 = gkf.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = gkf.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        gkf.y(parcel, readInt24);
                    } else {
                        arrayList2 = gkf.j(parcel, readInt24);
                    }
                }
                gkf.m(parcel, z39);
                return new x2g(arrayList2, z40);
            case 25:
                int z41 = gkf.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        gkf.y(parcel, readInt25);
                    } else {
                        arrayList = gkf.l(parcel, readInt25, mzf.CREATOR);
                    }
                }
                gkf.m(parcel, z41);
                return new y2g(arrayList);
            case 26:
                int z42 = gkf.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                wpf[] wpfVarArr = null;
                String str60 = null;
                i5g i5gVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = gkf.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = gkf.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = gkf.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = gkf.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = gkf.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = gkf.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = gkf.h(parcel, readInt26);
                                break;
                            case 7:
                                wpfVarArr = (wpf[]) gkf.k(parcel, readInt26, wpf.CREATOR);
                                break;
                            default:
                                gkf.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        i5gVar = (i5g) gkf.g(parcel, readInt26, i5g.CREATOR);
                    }
                }
                gkf.m(parcel, z42);
                return new r2g(str57, str58, z43, i20, z44, str59, wpfVarArr, str60, i5gVar);
            case 27:
                int z45 = gkf.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = gkf.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = gkf.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = gkf.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = gkf.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        gkf.y(parcel, readInt27);
                    } else {
                        j2 = gkf.w(parcel, readInt27);
                    }
                }
                gkf.m(parcel, z45);
                return new f5g(i21, i22, i23, j2, i24);
            case 28:
                int z46 = gkf.z(parcel);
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
                            int x = gkf.x(parcel, readInt28);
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
                            bitmap = (Bitmap) gkf.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = gkf.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = gkf.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = gkf.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = gkf.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = gkf.u(parcel, readInt28);
                            break;
                        default:
                            gkf.y(parcel, readInt28);
                            break;
                    }
                }
                gkf.m(parcel, z46);
                return new r5g(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = gkf.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = gkf.l(parcel, readInt29, r5g.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = gkf.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) gkf.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        gkf.y(parcel, readInt29);
                    } else {
                        int x3 = gkf.x(parcel, readInt29);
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
                gkf.m(parcel, z47);
                return new t5g(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mmf[i];
            case 1:
                return new a45[i];
            case 2:
                return new y60[i];
            case 3:
                return new omf[i];
            case 4:
                return new aqf[i];
            case 5:
                return new rg0[i];
            case 6:
                return new wpf[i];
            case 7:
                return new qf1[i];
            case 8:
                return new s26[i];
            case 9:
                return new ked[i];
            case 10:
                return new dwf[i];
            case 11:
                return new iwf[i];
            case 12:
                return new xuf[i];
            case 13:
                return new bvf[i];
            case 14:
                return new cvf[i];
            case 15:
                return new w71[i];
            case 16:
                return new g56[i];
            case 17:
                return new fzf[i];
            case 18:
                return new gzf[i];
            case 19:
                return new mzf[i];
            case 20:
                return new lu6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new f1g[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new x2g[i];
            case 25:
                return new y2g[i];
            case 26:
                return new r2g[i];
            case 27:
                return new f5g[i];
            case 28:
                return new r5g[i];
            default:
                return new t5g[i];
        }
    }
}
