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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d2i implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ d2i(byte b) {
        this.a = b;
    }

    public static void a(y05 y05Var, Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        int i2 = y05Var.a;
        wwh.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = y05Var.b;
        wwh.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = y05Var.c;
        wwh.q(parcel, 3, 4);
        parcel.writeInt(i4);
        wwh.l(parcel, 4, y05Var.d);
        wwh.f(parcel, 5, y05Var.e);
        wwh.o(parcel, 6, y05Var.f, i);
        wwh.b(parcel, 7, y05Var.h);
        wwh.k(parcel, 8, y05Var.n, i);
        wwh.o(parcel, 10, y05Var.r, i);
        wwh.o(parcel, 11, y05Var.s, i);
        boolean z = y05Var.w;
        wwh.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = y05Var.x;
        wwh.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = y05Var.y;
        wwh.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        wwh.l(parcel, 15, y05Var.H);
        wwh.s(parcel, r);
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
                int z = uwh.z(parcel);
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
                            i = uwh.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = uwh.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = uwh.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = uwh.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = uwh.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = uwh.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = uwh.h(parcel, readInt);
                            break;
                        case '\t':
                            b = uwh.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = uwh.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = uwh.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = uwh.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = uwh.h(parcel, readInt);
                            break;
                        default:
                            uwh.y(parcel, readInt);
                            break;
                    }
                }
                uwh.m(parcel, z);
                return new nyh(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = uwh.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = y05.I;
                sc4[] sc4VarArr = y05.J;
                sc4[] sc4VarArr2 = sc4VarArr;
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
                            i2 = uwh.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = uwh.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = uwh.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = uwh.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = uwh.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) uwh.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = uwh.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) uwh.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            uwh.y(parcel, readInt2);
                            break;
                        case '\n':
                            sc4VarArr = (sc4[]) uwh.k(parcel, readInt2, sc4.CREATOR);
                            break;
                        case 11:
                            sc4VarArr2 = (sc4[]) uwh.k(parcel, readInt2, sc4.CREATOR);
                            break;
                        case '\f':
                            z3 = uwh.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = uwh.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = uwh.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = uwh.h(parcel, readInt2);
                            break;
                    }
                }
                uwh.m(parcel, z2);
                return new y05(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, sc4VarArr, sc4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = uwh.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = uwh.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = uwh.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = uwh.h(parcel, readInt3);
                    } else if (c != 5) {
                        uwh.y(parcel, readInt3);
                    } else {
                        str18 = uwh.h(parcel, readInt3);
                    }
                }
                uwh.m(parcel, z5);
                return new g70(str, bool, str17, str18);
            case 3:
                int z6 = uwh.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        uwh.y(parcel, readInt4);
                    } else {
                        i6 = uwh.u(parcel, readInt4);
                    }
                }
                uwh.m(parcel, z6);
                return new pyh(i6);
            case 4:
                int z7 = uwh.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        uwh.y(parcel, readInt5);
                    } else {
                        bArr = uwh.b(parcel, readInt5);
                    }
                }
                uwh.m(parcel, z7);
                return new b2i(bArr);
            case 5:
                int z8 = uwh.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = uwh.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        uwh.y(parcel, readInt6);
                    } else {
                        str19 = uwh.h(parcel, readInt6);
                    }
                }
                uwh.m(parcel, z8);
                wg0 wg0Var = new wg0();
                wg0Var.a = str7;
                wg0Var.b = str19;
                return wg0Var;
            case 6:
                int z9 = uwh.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = uwh.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        uwh.y(parcel, readInt7);
                    } else {
                        bundle = uwh.a(parcel, readInt7);
                    }
                }
                uwh.m(parcel, z9);
                return new x1i(i7, bundle);
            case 7:
                int z10 = uwh.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                a96 a96Var = null;
                ze1 ze1Var = null;
                ArrayList arrayList6 = null;
                cph cphVar = null;
                pyh pyhVar = null;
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
                            str20 = uwh.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = uwh.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = uwh.n(parcel, readInt8);
                            break;
                        case 5:
                            a96Var = (a96) uwh.g(parcel, readInt8, a96.CREATOR);
                            break;
                        case 6:
                            z12 = uwh.n(parcel, readInt8);
                            break;
                        case 7:
                            ze1Var = (ze1) uwh.g(parcel, readInt8, ze1.CREATOR);
                            break;
                        case '\b':
                            z13 = uwh.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = uwh.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = uwh.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = uwh.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = uwh.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = uwh.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = uwh.n(parcel, readInt8);
                            break;
                        case 15:
                            uwh.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = uwh.n(parcel, readInt8);
                            break;
                        case 17:
                            cphVar = (cph) uwh.g(parcel, readInt8, cph.CREATOR);
                            break;
                        case 18:
                            pyhVar = (pyh) uwh.g(parcel, readInt8, pyh.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt8);
                            break;
                    }
                }
                uwh.m(parcel, z10);
                return new bf1(str20, arrayList5, z11, a96Var, z12, ze1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, cphVar, pyhVar);
            case 8:
                int z19 = uwh.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = uwh.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = uwh.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        uwh.y(parcel, readInt9);
                    } else {
                        i8 = uwh.u(parcel, readInt9);
                    }
                }
                uwh.m(parcel, z19);
                dy5 dy5Var = new dy5();
                dy5Var.a = str6;
                dy5Var.b = str21;
                dy5Var.c = i8;
                return dy5Var;
            case 9:
                int z20 = uwh.z(parcel);
                String str22 = null;
                qme qmeVar = null;
                v5f v5fVar = null;
                v5f v5fVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = uwh.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = uwh.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        qmeVar = (qme) uwh.g(parcel, readInt10, qme.CREATOR);
                    } else if (c5 == 5) {
                        v5fVar = (v5f) uwh.g(parcel, readInt10, v5f.CREATOR);
                    } else if (c5 != 6) {
                        uwh.y(parcel, readInt10);
                    } else {
                        v5fVar2 = (v5f) uwh.g(parcel, readInt10, v5f.CREATOR);
                    }
                }
                uwh.m(parcel, z20);
                tqf tqfVar = new tqf();
                tqfVar.a = str5;
                tqfVar.b = str22;
                tqfVar.c = qmeVar;
                tqfVar.d = v5fVar;
                tqfVar.e = v5fVar2;
                return tqfVar;
            case 10:
                int z21 = uwh.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = uwh.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = uwh.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = uwh.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        uwh.y(parcel, readInt11);
                    } else {
                        i9 = uwh.u(parcel, readInt11);
                    }
                }
                uwh.m(parcel, z21);
                return new f8i(f, i9, str4, str23);
            case 11:
                int z22 = uwh.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = uwh.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        uwh.y(parcel, readInt12);
                    } else {
                        i10 = uwh.u(parcel, readInt12);
                    }
                }
                uwh.m(parcel, z22);
                return new k8i(f, i10);
            case 12:
                int z23 = uwh.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) uwh.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = uwh.l(parcel, readInt13, nji.CREATOR);
                    } else if (c8 != 3) {
                        uwh.y(parcel, readInt13);
                    } else {
                        strArr2 = uwh.i(parcel, readInt13);
                    }
                }
                uwh.m(parcel, z23);
                y6i y6iVar = new y6i();
                y6iVar.a = status;
                y6iVar.b = arrayList7;
                y6iVar.c = strArr2;
                return y6iVar;
            case 13:
                int z24 = uwh.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        uwh.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) uwh.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                uwh.m(parcel, z24);
                return new c7i(pendingIntent);
            case 14:
                int z25 = uwh.z(parcel);
                String str24 = null;
                String str25 = null;
                aoh aohVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                xei xeiVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = uwh.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = uwh.h(parcel, readInt15);
                            break;
                        case 3:
                            aohVar = (aoh) uwh.g(parcel, readInt15, aoh.CREATOR);
                            break;
                        case 4:
                            str26 = uwh.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = uwh.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = uwh.s(parcel, readInt15);
                            break;
                        case 7:
                            xeiVar = (xei) uwh.g(parcel, readInt15, xei.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt15);
                            break;
                    }
                }
                uwh.m(parcel, z25);
                return new d7i(str24, str25, aohVar, str26, str27, f2, xeiVar);
            case 15:
                try {
                    return m71.a(parcel.readInt());
                } catch (l71 e) {
                    wte.l(e);
                    return null;
                }
            case 16:
                int z26 = uwh.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = uwh.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            uwh.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = uwh.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = uwh.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = uwh.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = uwh.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = uwh.h(parcel, readInt16);
                            break;
                    }
                }
                uwh.m(parcel, z26);
                o06 o06Var = new o06();
                o06Var.a = arrayList4;
                o06Var.b = str28;
                o06Var.c = str29;
                o06Var.d = arrayList8;
                o06Var.e = z27;
                o06Var.f = str30;
                return o06Var;
            case 17:
                int z28 = uwh.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = uwh.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = uwh.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) uwh.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        uwh.y(parcel, readInt17);
                    } else {
                        bArr2 = uwh.b(parcel, readInt17);
                    }
                }
                uwh.m(parcel, z28);
                gbi gbiVar = new gbi();
                gbiVar.a = strArr;
                gbiVar.b = iArr;
                gbiVar.c = remoteViews;
                gbiVar.d = bArr2;
                return gbiVar;
            case 18:
                int z29 = uwh.z(parcel);
                aoh aohVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = uwh.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = uwh.l(parcel, readInt18, d7i.CREATOR);
                    } else if (c10 != 3) {
                        uwh.y(parcel, readInt18);
                    } else {
                        aohVar2 = (aoh) uwh.g(parcel, readInt18, aoh.CREATOR);
                    }
                }
                uwh.m(parcel, z29);
                return new hbi(i11, arrayList3, aohVar2);
            case 19:
                int z30 = uwh.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = uwh.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = uwh.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = uwh.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        uwh.y(parcel, readInt19);
                    } else {
                        bArr5 = uwh.b(parcel, readInt19);
                    }
                }
                uwh.m(parcel, z30);
                return new mbi(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = uwh.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                qme qmeVar2 = null;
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
                ep6 ep6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    qme qmeVar3 = qmeVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = uwh.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = uwh.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = uwh.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = uwh.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = uwh.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = uwh.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = uwh.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = uwh.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = uwh.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = uwh.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = uwh.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = uwh.l(parcel, readInt20, tqf.CREATOR);
                            break;
                        case 14:
                            qmeVar2 = (qme) uwh.g(parcel, readInt20, qme.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = uwh.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = uwh.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = uwh.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = uwh.l(parcel, readInt20, w56.CREATOR);
                            break;
                        case 19:
                            z32 = uwh.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = uwh.l(parcel, readInt20, v5f.CREATOR);
                            break;
                        case 21:
                            arrayList15 = uwh.l(parcel, readInt20, mge.CREATOR);
                            break;
                        case 22:
                            arrayList16 = uwh.l(parcel, readInt20, v5f.CREATOR);
                            break;
                        case 23:
                            ep6Var = (ep6) uwh.g(parcel, readInt20, ep6.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt20);
                            break;
                    }
                    qmeVar2 = qmeVar3;
                }
                uwh.m(parcel, z31);
                gp6 gp6Var = new gp6();
                gp6Var.a = str3;
                gp6Var.b = str35;
                gp6Var.c = str36;
                gp6Var.d = str37;
                gp6Var.e = str38;
                gp6Var.f = str39;
                gp6Var.h = str33;
                gp6Var.n = str32;
                gp6Var.r = str31;
                gp6Var.s = str34;
                gp6Var.w = i12;
                gp6Var.x = arrayList9;
                gp6Var.y = qmeVar2;
                gp6Var.H = arrayList12;
                gp6Var.I = str40;
                gp6Var.J = str41;
                gp6Var.K = arrayList13;
                gp6Var.L = z32;
                gp6Var.M = arrayList14;
                gp6Var.N = arrayList15;
                gp6Var.O = arrayList16;
                gp6Var.P = ep6Var;
                return gp6Var;
            case 21:
                int z33 = uwh.z(parcel);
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
                bki bkiVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = uwh.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = uwh.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = uwh.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = uwh.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = uwh.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = uwh.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = uwh.l(parcel, readInt21, avf.CREATOR);
                            break;
                        case '\t':
                            i15 = uwh.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = uwh.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = uwh.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = uwh.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = uwh.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = uwh.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = uwh.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = uwh.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = uwh.n(parcel, readInt21);
                            break;
                        case 18:
                            bkiVar = (bki) uwh.g(parcel, readInt21, bki.CREATOR);
                            break;
                        case 19:
                            num = uwh.v(parcel, readInt21);
                            break;
                        default:
                            uwh.y(parcel, readInt21);
                            break;
                    }
                }
                uwh.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, bkiVar, num);
            case 22:
                int z35 = uwh.z(parcel);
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
                            str51 = uwh.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = uwh.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = uwh.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = uwh.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = uwh.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = uwh.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = uwh.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = uwh.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = uwh.u(parcel, readInt22);
                            break;
                        default:
                            uwh.y(parcel, readInt22);
                            break;
                    }
                }
                uwh.m(parcel, z35);
                return new fdi(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = uwh.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                h7g h7gVar = null;
                h7g h7gVar2 = null;
                gp6[] gp6VarArr = null;
                vz7[] vz7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                dy5[] dy5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = uwh.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = uwh.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = uwh.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = uwh.h(parcel, readInt23);
                            break;
                        case 6:
                            h7gVar = (h7g) uwh.g(parcel, readInt23, h7g.CREATOR);
                            break;
                        case 7:
                            h7gVar2 = (h7g) uwh.g(parcel, readInt23, h7g.CREATOR);
                            break;
                        case '\b':
                            gp6VarArr = (gp6[]) uwh.k(parcel, readInt23, gp6.CREATOR);
                            break;
                        case '\t':
                            vz7VarArr = (vz7[]) uwh.k(parcel, readInt23, vz7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) uwh.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) uwh.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            dy5VarArr = (dy5[]) uwh.k(parcel, readInt23, dy5.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt23);
                            break;
                    }
                }
                uwh.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = h7gVar;
                maskedWallet.f = h7gVar2;
                maskedWallet.h = gp6VarArr;
                maskedWallet.n = vz7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = dy5VarArr;
                return maskedWallet;
            case 24:
                int z39 = uwh.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = uwh.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        uwh.y(parcel, readInt24);
                    } else {
                        arrayList2 = uwh.j(parcel, readInt24);
                    }
                }
                uwh.m(parcel, z39);
                return new xei(arrayList2, z40);
            case 25:
                int z41 = uwh.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        uwh.y(parcel, readInt25);
                    } else {
                        arrayList = uwh.l(parcel, readInt25, mbi.CREATOR);
                    }
                }
                uwh.m(parcel, z41);
                return new yei(arrayList);
            case 26:
                int z42 = uwh.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                x1i[] x1iVarArr = null;
                String str60 = null;
                ihi ihiVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = uwh.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = uwh.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = uwh.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = uwh.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = uwh.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = uwh.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = uwh.h(parcel, readInt26);
                                break;
                            case 7:
                                x1iVarArr = (x1i[]) uwh.k(parcel, readInt26, x1i.CREATOR);
                                break;
                            default:
                                uwh.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        ihiVar = (ihi) uwh.g(parcel, readInt26, ihi.CREATOR);
                    }
                }
                uwh.m(parcel, z42);
                return new rei(str57, str58, z43, i20, z44, str59, x1iVarArr, str60, ihiVar);
            case 27:
                int z45 = uwh.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = uwh.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = uwh.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = uwh.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = uwh.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        uwh.y(parcel, readInt27);
                    } else {
                        j2 = uwh.w(parcel, readInt27);
                    }
                }
                uwh.m(parcel, z45);
                return new fhi(i21, i22, i23, j2, i24);
            case 28:
                int z46 = uwh.z(parcel);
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
                            int x = uwh.x(parcel, readInt28);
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
                            bitmap = (Bitmap) uwh.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = uwh.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = uwh.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = uwh.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = uwh.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = uwh.u(parcel, readInt28);
                            break;
                        default:
                            uwh.y(parcel, readInt28);
                            break;
                    }
                }
                uwh.m(parcel, z46);
                return new rhi(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = uwh.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = uwh.l(parcel, readInt29, rhi.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = uwh.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) uwh.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        uwh.y(parcel, readInt29);
                    } else {
                        int x3 = uwh.x(parcel, readInt29);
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
                uwh.m(parcel, z47);
                return new thi(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new nyh[i];
            case 1:
                return new y05[i];
            case 2:
                return new g70[i];
            case 3:
                return new pyh[i];
            case 4:
                return new b2i[i];
            case 5:
                return new wg0[i];
            case 6:
                return new x1i[i];
            case 7:
                return new bf1[i];
            case 8:
                return new dy5[i];
            case 9:
                return new tqf[i];
            case 10:
                return new f8i[i];
            case 11:
                return new k8i[i];
            case 12:
                return new y6i[i];
            case 13:
                return new c7i[i];
            case 14:
                return new d7i[i];
            case 15:
                return new m71[i];
            case 16:
                return new o06[i];
            case 17:
                return new gbi[i];
            case 18:
                return new hbi[i];
            case 19:
                return new mbi[i];
            case 20:
                return new gp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new fdi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new xei[i];
            case 25:
                return new yei[i];
            case 26:
                return new rei[i];
            case 27:
                return new fhi[i];
            case 28:
                return new rhi[i];
            default:
                return new thi[i];
        }
    }
}
