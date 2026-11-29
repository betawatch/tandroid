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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class c8f implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ c8f(byte b) {
        this.a = b;
    }

    public static void a(yw4 yw4Var, Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = yw4Var.a;
        m1f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = yw4Var.b;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = yw4Var.c;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        m1f.l(parcel, 4, yw4Var.d);
        m1f.f(parcel, 5, yw4Var.e);
        m1f.o(parcel, 6, yw4Var.f, i);
        m1f.b(parcel, 7, yw4Var.h);
        m1f.k(parcel, 8, yw4Var.n, i);
        m1f.o(parcel, 10, yw4Var.r, i);
        m1f.o(parcel, 11, yw4Var.s, i);
        boolean z = yw4Var.w;
        m1f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = yw4Var.x;
        m1f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = yw4Var.y;
        m1f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        m1f.l(parcel, 15, yw4Var.E);
        m1f.s(parcel, r);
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
                int z = k1f.z(parcel);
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
                            i = k1f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = k1f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = k1f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = k1f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = k1f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = k1f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = k1f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = k1f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = k1f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = k1f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = k1f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = k1f.h(parcel, readInt);
                            break;
                        default:
                            k1f.y(parcel, readInt);
                            break;
                    }
                }
                k1f.m(parcel, z);
                return new m4f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = k1f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = yw4.F;
                da4[] da4VarArr = yw4.G;
                da4[] da4VarArr2 = da4VarArr;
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
                            i2 = k1f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = k1f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = k1f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = k1f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = k1f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) k1f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = k1f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) k1f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            k1f.y(parcel, readInt2);
                            break;
                        case '\n':
                            da4VarArr = (da4[]) k1f.k(parcel, readInt2, da4.CREATOR);
                            break;
                        case 11:
                            da4VarArr2 = (da4[]) k1f.k(parcel, readInt2, da4.CREATOR);
                            break;
                        case '\f':
                            z3 = k1f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = k1f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = k1f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = k1f.h(parcel, readInt2);
                            break;
                    }
                }
                k1f.m(parcel, z2);
                return new yw4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, da4VarArr, da4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = k1f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = k1f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = k1f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = k1f.h(parcel, readInt3);
                    } else if (c != 5) {
                        k1f.y(parcel, readInt3);
                    } else {
                        str18 = k1f.h(parcel, readInt3);
                    }
                }
                k1f.m(parcel, z5);
                return new e60(str, bool, str17, str18);
            case 3:
                int z6 = k1f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        k1f.y(parcel, readInt4);
                    } else {
                        i6 = k1f.u(parcel, readInt4);
                    }
                }
                k1f.m(parcel, z6);
                return new o4f(i6);
            case 4:
                int z7 = k1f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        k1f.y(parcel, readInt5);
                    } else {
                        bArr = k1f.b(parcel, readInt5);
                    }
                }
                k1f.m(parcel, z7);
                return new a8f(bArr);
            case 5:
                int z8 = k1f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = k1f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        k1f.y(parcel, readInt6);
                    } else {
                        str19 = k1f.h(parcel, readInt6);
                    }
                }
                k1f.m(parcel, z8);
                xf0 xf0Var = new xf0();
                xf0Var.a = str7;
                xf0Var.b = str19;
                return xf0Var;
            case 6:
                int z9 = k1f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = k1f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        k1f.y(parcel, readInt7);
                    } else {
                        bundle = k1f.a(parcel, readInt7);
                    }
                }
                k1f.m(parcel, z9);
                return new w7f(i7, bundle);
            case 7:
                int z10 = k1f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                c46 c46Var = null;
                ke1 ke1Var = null;
                ArrayList arrayList6 = null;
                bve bveVar = null;
                o4f o4fVar = null;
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
                            str20 = k1f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = k1f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = k1f.n(parcel, readInt8);
                            break;
                        case 5:
                            c46Var = (c46) k1f.g(parcel, readInt8, c46.CREATOR);
                            break;
                        case 6:
                            z12 = k1f.n(parcel, readInt8);
                            break;
                        case 7:
                            ke1Var = (ke1) k1f.g(parcel, readInt8, ke1.CREATOR);
                            break;
                        case '\b':
                            z13 = k1f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = k1f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = k1f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = k1f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = k1f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = k1f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = k1f.n(parcel, readInt8);
                            break;
                        case 15:
                            k1f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = k1f.n(parcel, readInt8);
                            break;
                        case 17:
                            bveVar = (bve) k1f.g(parcel, readInt8, bve.CREATOR);
                            break;
                        case 18:
                            o4fVar = (o4f) k1f.g(parcel, readInt8, o4f.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt8);
                            break;
                    }
                }
                k1f.m(parcel, z10);
                return new me1(str20, arrayList5, z11, c46Var, z12, ke1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, bveVar, o4fVar);
            case 8:
                int z19 = k1f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = k1f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = k1f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        k1f.y(parcel, readInt9);
                    } else {
                        i8 = k1f.u(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z19);
                ys5 ys5Var = new ys5();
                ys5Var.a = str6;
                ys5Var.b = str21;
                ys5Var.c = i8;
                return ys5Var;
            case 9:
                int z20 = k1f.z(parcel);
                String str22 = null;
                rub rubVar = null;
                tdc tdcVar = null;
                tdc tdcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = k1f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = k1f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        rubVar = (rub) k1f.g(parcel, readInt10, rub.CREATOR);
                    } else if (c5 == 5) {
                        tdcVar = (tdc) k1f.g(parcel, readInt10, tdc.CREATOR);
                    } else if (c5 != 6) {
                        k1f.y(parcel, readInt10);
                    } else {
                        tdcVar2 = (tdc) k1f.g(parcel, readInt10, tdc.CREATOR);
                    }
                }
                k1f.m(parcel, z20);
                nwc nwcVar = new nwc();
                nwcVar.a = str5;
                nwcVar.b = str22;
                nwcVar.c = rubVar;
                nwcVar.d = tdcVar;
                nwcVar.e = tdcVar2;
                return nwcVar;
            case 10:
                int z21 = k1f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = k1f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = k1f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = k1f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        k1f.y(parcel, readInt11);
                    } else {
                        i9 = k1f.u(parcel, readInt11);
                    }
                }
                k1f.m(parcel, z21);
                return new def(f, i9, str4, str23);
            case 11:
                int z22 = k1f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = k1f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        k1f.y(parcel, readInt12);
                    } else {
                        i10 = k1f.u(parcel, readInt12);
                    }
                }
                k1f.m(parcel, z22);
                return new ief(f, i10);
            case 12:
                int z23 = k1f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) k1f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = k1f.l(parcel, readInt13, mpf.CREATOR);
                    } else if (c8 != 3) {
                        k1f.y(parcel, readInt13);
                    } else {
                        strArr2 = k1f.i(parcel, readInt13);
                    }
                }
                k1f.m(parcel, z23);
                wcf wcfVar = new wcf();
                wcfVar.a = status;
                wcfVar.b = arrayList7;
                wcfVar.c = strArr2;
                return wcfVar;
            case 13:
                int z24 = k1f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        k1f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) k1f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                k1f.m(parcel, z24);
                return new adf(pendingIntent);
            case 14:
                int z25 = k1f.z(parcel);
                String str24 = null;
                String str25 = null;
                zte zteVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                wkf wkfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = k1f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = k1f.h(parcel, readInt15);
                            break;
                        case 3:
                            zteVar = (zte) k1f.g(parcel, readInt15, zte.CREATOR);
                            break;
                        case 4:
                            str26 = k1f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = k1f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = k1f.s(parcel, readInt15);
                            break;
                        case 7:
                            wkfVar = (wkf) k1f.g(parcel, readInt15, wkf.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt15);
                            break;
                    }
                }
                k1f.m(parcel, z25);
                return new bdf(str24, str25, zteVar, str26, str27, f2, wkfVar);
            case 15:
                try {
                    return t61.a(parcel.readInt());
                } catch (s61 e) {
                    okb.i(e);
                    return null;
                }
            case 16:
                int z26 = k1f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = k1f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            k1f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = k1f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = k1f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = k1f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = k1f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = k1f.h(parcel, readInt16);
                            break;
                    }
                }
                k1f.m(parcel, z26);
                kv5 kv5Var = new kv5();
                kv5Var.a = arrayList4;
                kv5Var.b = str28;
                kv5Var.c = str29;
                kv5Var.d = arrayList8;
                kv5Var.e = z27;
                kv5Var.f = str30;
                return kv5Var;
            case 17:
                int z28 = k1f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = k1f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = k1f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) k1f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        k1f.y(parcel, readInt17);
                    } else {
                        bArr2 = k1f.b(parcel, readInt17);
                    }
                }
                k1f.m(parcel, z28);
                fhf fhfVar = new fhf();
                fhfVar.a = strArr;
                fhfVar.b = iArr;
                fhfVar.c = remoteViews;
                fhfVar.d = bArr2;
                return fhfVar;
            case 18:
                int z29 = k1f.z(parcel);
                zte zteVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = k1f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = k1f.l(parcel, readInt18, bdf.CREATOR);
                    } else if (c10 != 3) {
                        k1f.y(parcel, readInt18);
                    } else {
                        zteVar2 = (zte) k1f.g(parcel, readInt18, zte.CREATOR);
                    }
                }
                k1f.m(parcel, z29);
                return new ghf(i11, arrayList3, zteVar2);
            case 19:
                int z30 = k1f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = k1f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = k1f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = k1f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        k1f.y(parcel, readInt19);
                    } else {
                        bArr5 = k1f.b(parcel, readInt19);
                    }
                }
                k1f.m(parcel, z30);
                return new lhf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = k1f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                rub rubVar2 = null;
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
                gk6 gk6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    rub rubVar3 = rubVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = k1f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = k1f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = k1f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = k1f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = k1f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = k1f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = k1f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = k1f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = k1f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = k1f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = k1f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = k1f.l(parcel, readInt20, nwc.CREATOR);
                            break;
                        case 14:
                            rubVar2 = (rub) k1f.g(parcel, readInt20, rub.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = k1f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = k1f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = k1f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = k1f.l(parcel, readInt20, w06.CREATOR);
                            break;
                        case 19:
                            z32 = k1f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = k1f.l(parcel, readInt20, tdc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = k1f.l(parcel, readInt20, mob.CREATOR);
                            break;
                        case 22:
                            arrayList16 = k1f.l(parcel, readInt20, tdc.CREATOR);
                            break;
                        case 23:
                            gk6Var = (gk6) k1f.g(parcel, readInt20, gk6.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt20);
                            break;
                    }
                    rubVar2 = rubVar3;
                }
                k1f.m(parcel, z31);
                ik6 ik6Var = new ik6();
                ik6Var.a = str3;
                ik6Var.b = str35;
                ik6Var.c = str36;
                ik6Var.d = str37;
                ik6Var.e = str38;
                ik6Var.f = str39;
                ik6Var.h = str33;
                ik6Var.n = str32;
                ik6Var.r = str31;
                ik6Var.s = str34;
                ik6Var.w = i12;
                ik6Var.x = arrayList9;
                ik6Var.y = rubVar2;
                ik6Var.E = arrayList12;
                ik6Var.F = str40;
                ik6Var.G = str41;
                ik6Var.H = arrayList13;
                ik6Var.I = z32;
                ik6Var.J = arrayList14;
                ik6Var.K = arrayList15;
                ik6Var.L = arrayList16;
                ik6Var.M = gk6Var;
                return ik6Var;
            case 21:
                int z33 = k1f.z(parcel);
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
                aqf aqfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = k1f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = k1f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = k1f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = k1f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = k1f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = k1f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = k1f.l(parcel, readInt21, s0d.CREATOR);
                            break;
                        case '\t':
                            i15 = k1f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = k1f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = k1f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = k1f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = k1f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = k1f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = k1f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = k1f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = k1f.n(parcel, readInt21);
                            break;
                        case 18:
                            aqfVar = (aqf) k1f.g(parcel, readInt21, aqf.CREATOR);
                            break;
                        case 19:
                            num = k1f.v(parcel, readInt21);
                            break;
                        default:
                            k1f.y(parcel, readInt21);
                            break;
                    }
                }
                k1f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, aqfVar, num);
            case 22:
                int z35 = k1f.z(parcel);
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
                            str51 = k1f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = k1f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = k1f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = k1f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = k1f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = k1f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = k1f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = k1f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = k1f.u(parcel, readInt22);
                            break;
                        default:
                            k1f.y(parcel, readInt22);
                            break;
                    }
                }
                k1f.m(parcel, z35);
                return new ejf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = k1f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                xcd xcdVar = null;
                xcd xcdVar2 = null;
                ik6[] ik6VarArr = null;
                lt7[] lt7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ys5[] ys5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = k1f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = k1f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = k1f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = k1f.h(parcel, readInt23);
                            break;
                        case 6:
                            xcdVar = (xcd) k1f.g(parcel, readInt23, xcd.CREATOR);
                            break;
                        case 7:
                            xcdVar2 = (xcd) k1f.g(parcel, readInt23, xcd.CREATOR);
                            break;
                        case '\b':
                            ik6VarArr = (ik6[]) k1f.k(parcel, readInt23, ik6.CREATOR);
                            break;
                        case '\t':
                            lt7VarArr = (lt7[]) k1f.k(parcel, readInt23, lt7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) k1f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) k1f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            ys5VarArr = (ys5[]) k1f.k(parcel, readInt23, ys5.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt23);
                            break;
                    }
                }
                k1f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = xcdVar;
                maskedWallet.f = xcdVar2;
                maskedWallet.h = ik6VarArr;
                maskedWallet.n = lt7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = ys5VarArr;
                return maskedWallet;
            case 24:
                int z39 = k1f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = k1f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        k1f.y(parcel, readInt24);
                    } else {
                        arrayList2 = k1f.j(parcel, readInt24);
                    }
                }
                k1f.m(parcel, z39);
                return new wkf(arrayList2, z40);
            case 25:
                int z41 = k1f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        k1f.y(parcel, readInt25);
                    } else {
                        arrayList = k1f.l(parcel, readInt25, lhf.CREATOR);
                    }
                }
                k1f.m(parcel, z41);
                return new xkf(arrayList);
            case 26:
                int z42 = k1f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                w7f[] w7fVarArr = null;
                String str60 = null;
                hnf hnfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = k1f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = k1f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = k1f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = k1f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = k1f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = k1f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = k1f.h(parcel, readInt26);
                                break;
                            case 7:
                                w7fVarArr = (w7f[]) k1f.k(parcel, readInt26, w7f.CREATOR);
                                break;
                            default:
                                k1f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        hnfVar = (hnf) k1f.g(parcel, readInt26, hnf.CREATOR);
                    }
                }
                k1f.m(parcel, z42);
                return new qkf(str57, str58, z43, i20, z44, str59, w7fVarArr, str60, hnfVar);
            case 27:
                int z45 = k1f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = k1f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = k1f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = k1f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = k1f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        k1f.y(parcel, readInt27);
                    } else {
                        j2 = k1f.w(parcel, readInt27);
                    }
                }
                k1f.m(parcel, z45);
                return new enf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = k1f.z(parcel);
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
                            int x = k1f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) k1f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = k1f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = k1f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = k1f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = k1f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = k1f.u(parcel, readInt28);
                            break;
                        default:
                            k1f.y(parcel, readInt28);
                            break;
                    }
                }
                k1f.m(parcel, z46);
                return new qnf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = k1f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = k1f.l(parcel, readInt29, qnf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = k1f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) k1f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        k1f.y(parcel, readInt29);
                    } else {
                        int x3 = k1f.x(parcel, readInt29);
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
                k1f.m(parcel, z47);
                return new snf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m4f[i];
            case 1:
                return new yw4[i];
            case 2:
                return new e60[i];
            case 3:
                return new o4f[i];
            case 4:
                return new a8f[i];
            case 5:
                return new xf0[i];
            case 6:
                return new w7f[i];
            case 7:
                return new me1[i];
            case 8:
                return new ys5[i];
            case 9:
                return new nwc[i];
            case 10:
                return new def[i];
            case 11:
                return new ief[i];
            case 12:
                return new wcf[i];
            case 13:
                return new adf[i];
            case 14:
                return new bdf[i];
            case 15:
                return new t61[i];
            case 16:
                return new kv5[i];
            case 17:
                return new fhf[i];
            case 18:
                return new ghf[i];
            case 19:
                return new lhf[i];
            case 20:
                return new ik6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new ejf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new wkf[i];
            case 25:
                return new xkf[i];
            case 26:
                return new qkf[i];
            case 27:
                return new enf[i];
            case 28:
                return new qnf[i];
            default:
                return new snf[i];
        }
    }
}
