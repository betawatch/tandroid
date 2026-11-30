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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class i9f implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ i9f(byte b) {
        this.a = b;
    }

    public static void a(yw4 yw4Var, Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        int i2 = yw4Var.a;
        u2f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = yw4Var.b;
        u2f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = yw4Var.c;
        u2f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        u2f.l(parcel, 4, yw4Var.d);
        u2f.f(parcel, 5, yw4Var.e);
        u2f.o(parcel, 6, yw4Var.f, i);
        u2f.b(parcel, 7, yw4Var.h);
        u2f.k(parcel, 8, yw4Var.n, i);
        u2f.o(parcel, 10, yw4Var.r, i);
        u2f.o(parcel, 11, yw4Var.s, i);
        boolean z = yw4Var.w;
        u2f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = yw4Var.x;
        u2f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = yw4Var.y;
        u2f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u2f.l(parcel, 15, yw4Var.E);
        u2f.s(parcel, r);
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
                int z = t2f.z(parcel);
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
                            i = t2f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = t2f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = t2f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = t2f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = t2f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = t2f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = t2f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = t2f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = t2f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = t2f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = t2f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = t2f.h(parcel, readInt);
                            break;
                        default:
                            t2f.y(parcel, readInt);
                            break;
                    }
                }
                t2f.m(parcel, z);
                return new s5f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = t2f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = yw4.F;
                l94[] l94VarArr = yw4.G;
                l94[] l94VarArr2 = l94VarArr;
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
                            i2 = t2f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = t2f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = t2f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = t2f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = t2f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) t2f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = t2f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) t2f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            t2f.y(parcel, readInt2);
                            break;
                        case '\n':
                            l94VarArr = (l94[]) t2f.k(parcel, readInt2, l94.CREATOR);
                            break;
                        case 11:
                            l94VarArr2 = (l94[]) t2f.k(parcel, readInt2, l94.CREATOR);
                            break;
                        case '\f':
                            z3 = t2f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = t2f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = t2f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = t2f.h(parcel, readInt2);
                            break;
                    }
                }
                t2f.m(parcel, z2);
                return new yw4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, l94VarArr, l94VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = t2f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = t2f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = t2f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = t2f.h(parcel, readInt3);
                    } else if (c != 5) {
                        t2f.y(parcel, readInt3);
                    } else {
                        str18 = t2f.h(parcel, readInt3);
                    }
                }
                t2f.m(parcel, z5);
                return new e50(str, bool, str17, str18);
            case 3:
                int z6 = t2f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        t2f.y(parcel, readInt4);
                    } else {
                        i6 = t2f.u(parcel, readInt4);
                    }
                }
                t2f.m(parcel, z6);
                return new u5f(i6);
            case 4:
                int z7 = t2f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        t2f.y(parcel, readInt5);
                    } else {
                        bArr = t2f.b(parcel, readInt5);
                    }
                }
                t2f.m(parcel, z7);
                return new g9f(bArr);
            case 5:
                int z8 = t2f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = t2f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        t2f.y(parcel, readInt6);
                    } else {
                        str19 = t2f.h(parcel, readInt6);
                    }
                }
                t2f.m(parcel, z8);
                xe0 xe0Var = new xe0();
                xe0Var.a = str7;
                xe0Var.b = str19;
                return xe0Var;
            case 6:
                int z9 = t2f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = t2f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        t2f.y(parcel, readInt7);
                    } else {
                        bundle = t2f.a(parcel, readInt7);
                    }
                }
                t2f.m(parcel, z9);
                return new c9f(i7, bundle);
            case 7:
                int z10 = t2f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                k46 k46Var = null;
                ld1 ld1Var = null;
                ArrayList arrayList6 = null;
                iwe iweVar = null;
                u5f u5fVar = null;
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
                            str20 = t2f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = t2f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = t2f.n(parcel, readInt8);
                            break;
                        case 5:
                            k46Var = (k46) t2f.g(parcel, readInt8, k46.CREATOR);
                            break;
                        case 6:
                            z12 = t2f.n(parcel, readInt8);
                            break;
                        case 7:
                            ld1Var = (ld1) t2f.g(parcel, readInt8, ld1.CREATOR);
                            break;
                        case '\b':
                            z13 = t2f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = t2f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = t2f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = t2f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = t2f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = t2f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = t2f.n(parcel, readInt8);
                            break;
                        case 15:
                            t2f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = t2f.n(parcel, readInt8);
                            break;
                        case 17:
                            iweVar = (iwe) t2f.g(parcel, readInt8, iwe.CREATOR);
                            break;
                        case 18:
                            u5fVar = (u5f) t2f.g(parcel, readInt8, u5f.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt8);
                            break;
                    }
                }
                t2f.m(parcel, z10);
                return new nd1(str20, arrayList5, z11, k46Var, z12, ld1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, iweVar, u5fVar);
            case 8:
                int z19 = t2f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = t2f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = t2f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        t2f.y(parcel, readInt9);
                    } else {
                        i8 = t2f.u(parcel, readInt9);
                    }
                }
                t2f.m(parcel, z19);
                gt5 gt5Var = new gt5();
                gt5Var.a = str6;
                gt5Var.b = str21;
                gt5Var.c = i8;
                return gt5Var;
            case 9:
                int z20 = t2f.z(parcel);
                String str22 = null;
                mvb mvbVar = null;
                pec pecVar = null;
                pec pecVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = t2f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = t2f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        mvbVar = (mvb) t2f.g(parcel, readInt10, mvb.CREATOR);
                    } else if (c5 == 5) {
                        pecVar = (pec) t2f.g(parcel, readInt10, pec.CREATOR);
                    } else if (c5 != 6) {
                        t2f.y(parcel, readInt10);
                    } else {
                        pecVar2 = (pec) t2f.g(parcel, readInt10, pec.CREATOR);
                    }
                }
                t2f.m(parcel, z20);
                oxc oxcVar = new oxc();
                oxcVar.a = str5;
                oxcVar.b = str22;
                oxcVar.c = mvbVar;
                oxcVar.d = pecVar;
                oxcVar.e = pecVar2;
                return oxcVar;
            case 10:
                int z21 = t2f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = t2f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = t2f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = t2f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        t2f.y(parcel, readInt11);
                    } else {
                        i9 = t2f.u(parcel, readInt11);
                    }
                }
                t2f.m(parcel, z21);
                return new jff(f, i9, str4, str23);
            case 11:
                int z22 = t2f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = t2f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        t2f.y(parcel, readInt12);
                    } else {
                        i10 = t2f.u(parcel, readInt12);
                    }
                }
                t2f.m(parcel, z22);
                return new off(f, i10);
            case 12:
                int z23 = t2f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) t2f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = t2f.l(parcel, readInt13, sqf.CREATOR);
                    } else if (c8 != 3) {
                        t2f.y(parcel, readInt13);
                    } else {
                        strArr2 = t2f.i(parcel, readInt13);
                    }
                }
                t2f.m(parcel, z23);
                cef cefVar = new cef();
                cefVar.a = status;
                cefVar.b = arrayList7;
                cefVar.c = strArr2;
                return cefVar;
            case 13:
                int z24 = t2f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        t2f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) t2f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                t2f.m(parcel, z24);
                return new gef(pendingIntent);
            case 14:
                int z25 = t2f.z(parcel);
                String str24 = null;
                String str25 = null;
                gve gveVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                cmf cmfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = t2f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = t2f.h(parcel, readInt15);
                            break;
                        case 3:
                            gveVar = (gve) t2f.g(parcel, readInt15, gve.CREATOR);
                            break;
                        case 4:
                            str26 = t2f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = t2f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = t2f.s(parcel, readInt15);
                            break;
                        case 7:
                            cmfVar = (cmf) t2f.g(parcel, readInt15, cmf.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt15);
                            break;
                    }
                }
                t2f.m(parcel, z25);
                return new hef(str24, str25, gveVar, str26, str27, f2, cmfVar);
            case 15:
                try {
                    return u51.a(parcel.readInt());
                } catch (t51 e) {
                    llb.h(e);
                    return null;
                }
            case 16:
                int z26 = t2f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = t2f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            t2f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = t2f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = t2f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = t2f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = t2f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = t2f.h(parcel, readInt16);
                            break;
                    }
                }
                t2f.m(parcel, z26);
                sv5 sv5Var = new sv5();
                sv5Var.a = arrayList4;
                sv5Var.b = str28;
                sv5Var.c = str29;
                sv5Var.d = arrayList8;
                sv5Var.e = z27;
                sv5Var.f = str30;
                return sv5Var;
            case 17:
                int z28 = t2f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = t2f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = t2f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) t2f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        t2f.y(parcel, readInt17);
                    } else {
                        bArr2 = t2f.b(parcel, readInt17);
                    }
                }
                t2f.m(parcel, z28);
                lif lifVar = new lif();
                lifVar.a = strArr;
                lifVar.b = iArr;
                lifVar.c = remoteViews;
                lifVar.d = bArr2;
                return lifVar;
            case 18:
                int z29 = t2f.z(parcel);
                gve gveVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = t2f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = t2f.l(parcel, readInt18, hef.CREATOR);
                    } else if (c10 != 3) {
                        t2f.y(parcel, readInt18);
                    } else {
                        gveVar2 = (gve) t2f.g(parcel, readInt18, gve.CREATOR);
                    }
                }
                t2f.m(parcel, z29);
                return new mif(i11, arrayList3, gveVar2);
            case 19:
                int z30 = t2f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = t2f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = t2f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = t2f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        t2f.y(parcel, readInt19);
                    } else {
                        bArr5 = t2f.b(parcel, readInt19);
                    }
                }
                t2f.m(parcel, z30);
                return new rif(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = t2f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                mvb mvbVar2 = null;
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
                pk6 pk6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    mvb mvbVar3 = mvbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = t2f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = t2f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = t2f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = t2f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = t2f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = t2f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = t2f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = t2f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = t2f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = t2f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = t2f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = t2f.l(parcel, readInt20, oxc.CREATOR);
                            break;
                        case 14:
                            mvbVar2 = (mvb) t2f.g(parcel, readInt20, mvb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = t2f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = t2f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = t2f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = t2f.l(parcel, readInt20, e16.CREATOR);
                            break;
                        case 19:
                            z32 = t2f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = t2f.l(parcel, readInt20, pec.CREATOR);
                            break;
                        case 21:
                            arrayList15 = t2f.l(parcel, readInt20, ipb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = t2f.l(parcel, readInt20, pec.CREATOR);
                            break;
                        case 23:
                            pk6Var = (pk6) t2f.g(parcel, readInt20, pk6.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt20);
                            break;
                    }
                    mvbVar2 = mvbVar3;
                }
                t2f.m(parcel, z31);
                rk6 rk6Var = new rk6();
                rk6Var.a = str3;
                rk6Var.b = str35;
                rk6Var.c = str36;
                rk6Var.d = str37;
                rk6Var.e = str38;
                rk6Var.f = str39;
                rk6Var.h = str33;
                rk6Var.n = str32;
                rk6Var.r = str31;
                rk6Var.s = str34;
                rk6Var.w = i12;
                rk6Var.x = arrayList9;
                rk6Var.y = mvbVar2;
                rk6Var.E = arrayList12;
                rk6Var.F = str40;
                rk6Var.G = str41;
                rk6Var.H = arrayList13;
                rk6Var.I = z32;
                rk6Var.J = arrayList14;
                rk6Var.K = arrayList15;
                rk6Var.L = arrayList16;
                rk6Var.M = pk6Var;
                return rk6Var;
            case 21:
                int z33 = t2f.z(parcel);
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
                grf grfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = t2f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = t2f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = t2f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = t2f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = t2f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = t2f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = t2f.l(parcel, readInt21, z1d.CREATOR);
                            break;
                        case '\t':
                            i15 = t2f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = t2f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = t2f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = t2f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = t2f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = t2f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = t2f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = t2f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = t2f.n(parcel, readInt21);
                            break;
                        case 18:
                            grfVar = (grf) t2f.g(parcel, readInt21, grf.CREATOR);
                            break;
                        case 19:
                            num = t2f.v(parcel, readInt21);
                            break;
                        default:
                            t2f.y(parcel, readInt21);
                            break;
                    }
                }
                t2f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, grfVar, num);
            case 22:
                int z35 = t2f.z(parcel);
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
                            str51 = t2f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = t2f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = t2f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = t2f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = t2f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = t2f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = t2f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = t2f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = t2f.u(parcel, readInt22);
                            break;
                        default:
                            t2f.y(parcel, readInt22);
                            break;
                    }
                }
                t2f.m(parcel, z35);
                return new kkf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = t2f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                ded dedVar = null;
                ded dedVar2 = null;
                rk6[] rk6VarArr = null;
                ju7[] ju7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                gt5[] gt5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = t2f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = t2f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = t2f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = t2f.h(parcel, readInt23);
                            break;
                        case 6:
                            dedVar = (ded) t2f.g(parcel, readInt23, ded.CREATOR);
                            break;
                        case 7:
                            dedVar2 = (ded) t2f.g(parcel, readInt23, ded.CREATOR);
                            break;
                        case '\b':
                            rk6VarArr = (rk6[]) t2f.k(parcel, readInt23, rk6.CREATOR);
                            break;
                        case '\t':
                            ju7VarArr = (ju7[]) t2f.k(parcel, readInt23, ju7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) t2f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) t2f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            gt5VarArr = (gt5[]) t2f.k(parcel, readInt23, gt5.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt23);
                            break;
                    }
                }
                t2f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = dedVar;
                maskedWallet.f = dedVar2;
                maskedWallet.h = rk6VarArr;
                maskedWallet.n = ju7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = gt5VarArr;
                return maskedWallet;
            case 24:
                int z39 = t2f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = t2f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        t2f.y(parcel, readInt24);
                    } else {
                        arrayList2 = t2f.j(parcel, readInt24);
                    }
                }
                t2f.m(parcel, z39);
                return new cmf(arrayList2, z40);
            case 25:
                int z41 = t2f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        t2f.y(parcel, readInt25);
                    } else {
                        arrayList = t2f.l(parcel, readInt25, rif.CREATOR);
                    }
                }
                t2f.m(parcel, z41);
                return new dmf(arrayList);
            case 26:
                int z42 = t2f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                c9f[] c9fVarArr = null;
                String str60 = null;
                nof nofVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = t2f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = t2f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = t2f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = t2f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = t2f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = t2f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = t2f.h(parcel, readInt26);
                                break;
                            case 7:
                                c9fVarArr = (c9f[]) t2f.k(parcel, readInt26, c9f.CREATOR);
                                break;
                            default:
                                t2f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        nofVar = (nof) t2f.g(parcel, readInt26, nof.CREATOR);
                    }
                }
                t2f.m(parcel, z42);
                return new wlf(str57, str58, z43, i20, z44, str59, c9fVarArr, str60, nofVar);
            case 27:
                int z45 = t2f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = t2f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = t2f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = t2f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = t2f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        t2f.y(parcel, readInt27);
                    } else {
                        j2 = t2f.w(parcel, readInt27);
                    }
                }
                t2f.m(parcel, z45);
                return new kof(i21, i22, i23, j2, i24);
            case 28:
                int z46 = t2f.z(parcel);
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
                            int x = t2f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) t2f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = t2f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = t2f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = t2f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = t2f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = t2f.u(parcel, readInt28);
                            break;
                        default:
                            t2f.y(parcel, readInt28);
                            break;
                    }
                }
                t2f.m(parcel, z46);
                return new wof(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = t2f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = t2f.l(parcel, readInt29, wof.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = t2f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) t2f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        t2f.y(parcel, readInt29);
                    } else {
                        int x3 = t2f.x(parcel, readInt29);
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
                t2f.m(parcel, z47);
                return new yof(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new s5f[i];
            case 1:
                return new yw4[i];
            case 2:
                return new e50[i];
            case 3:
                return new u5f[i];
            case 4:
                return new g9f[i];
            case 5:
                return new xe0[i];
            case 6:
                return new c9f[i];
            case 7:
                return new nd1[i];
            case 8:
                return new gt5[i];
            case 9:
                return new oxc[i];
            case 10:
                return new jff[i];
            case 11:
                return new off[i];
            case 12:
                return new cef[i];
            case 13:
                return new gef[i];
            case 14:
                return new hef[i];
            case 15:
                return new u51[i];
            case 16:
                return new sv5[i];
            case 17:
                return new lif[i];
            case 18:
                return new mif[i];
            case 19:
                return new rif[i];
            case 20:
                return new rk6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new kkf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new cmf[i];
            case 25:
                return new dmf[i];
            case 26:
                return new wlf[i];
            case 27:
                return new kof[i];
            case 28:
                return new wof[i];
            default:
                return new yof[i];
        }
    }
}
