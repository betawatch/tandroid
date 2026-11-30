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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class q7f implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ q7f(byte b) {
        this.a = b;
    }

    public static void a(dw4 dw4Var, Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        int i2 = dw4Var.a;
        a1f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = dw4Var.b;
        a1f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = dw4Var.c;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        a1f.l(parcel, 4, dw4Var.d);
        a1f.f(parcel, 5, dw4Var.e);
        a1f.o(parcel, 6, dw4Var.f, i);
        a1f.b(parcel, 7, dw4Var.h);
        a1f.k(parcel, 8, dw4Var.n, i);
        a1f.o(parcel, 10, dw4Var.r, i);
        a1f.o(parcel, 11, dw4Var.s, i);
        boolean z = dw4Var.w;
        a1f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = dw4Var.x;
        a1f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = dw4Var.y;
        a1f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        a1f.l(parcel, 15, dw4Var.E);
        a1f.s(parcel, r);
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
                int z = y0f.z(parcel);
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
                            i = y0f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = y0f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = y0f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = y0f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = y0f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = y0f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = y0f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = y0f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = y0f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = y0f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = y0f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = y0f.h(parcel, readInt);
                            break;
                        default:
                            y0f.y(parcel, readInt);
                            break;
                    }
                }
                y0f.m(parcel, z);
                return new a4f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = y0f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = dw4.F;
                j94[] j94VarArr = dw4.G;
                j94[] j94VarArr2 = j94VarArr;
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
                            i2 = y0f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = y0f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = y0f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = y0f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = y0f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) y0f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = y0f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) y0f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            y0f.y(parcel, readInt2);
                            break;
                        case '\n':
                            j94VarArr = (j94[]) y0f.k(parcel, readInt2, j94.CREATOR);
                            break;
                        case 11:
                            j94VarArr2 = (j94[]) y0f.k(parcel, readInt2, j94.CREATOR);
                            break;
                        case '\f':
                            z3 = y0f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = y0f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = y0f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = y0f.h(parcel, readInt2);
                            break;
                    }
                }
                y0f.m(parcel, z2);
                return new dw4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, j94VarArr, j94VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = y0f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = y0f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = y0f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = y0f.h(parcel, readInt3);
                    } else if (c != 5) {
                        y0f.y(parcel, readInt3);
                    } else {
                        str18 = y0f.h(parcel, readInt3);
                    }
                }
                y0f.m(parcel, z5);
                return new e50(str, bool, str17, str18);
            case 3:
                int z6 = y0f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        y0f.y(parcel, readInt4);
                    } else {
                        i6 = y0f.u(parcel, readInt4);
                    }
                }
                y0f.m(parcel, z6);
                return new c4f(i6);
            case 4:
                int z7 = y0f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        y0f.y(parcel, readInt5);
                    } else {
                        bArr = y0f.b(parcel, readInt5);
                    }
                }
                y0f.m(parcel, z7);
                return new o7f(bArr);
            case 5:
                int z8 = y0f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = y0f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        y0f.y(parcel, readInt6);
                    } else {
                        str19 = y0f.h(parcel, readInt6);
                    }
                }
                y0f.m(parcel, z8);
                xe0 xe0Var = new xe0();
                xe0Var.a = str7;
                xe0Var.b = str19;
                return xe0Var;
            case 6:
                int z9 = y0f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = y0f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        y0f.y(parcel, readInt7);
                    } else {
                        bundle = y0f.a(parcel, readInt7);
                    }
                }
                y0f.m(parcel, z9);
                return new k7f(i7, bundle);
            case 7:
                int z10 = y0f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                h36 h36Var = null;
                ld1 ld1Var = null;
                ArrayList arrayList6 = null;
                pue pueVar = null;
                c4f c4fVar = null;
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
                            str20 = y0f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = y0f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = y0f.n(parcel, readInt8);
                            break;
                        case 5:
                            h36Var = (h36) y0f.g(parcel, readInt8, h36.CREATOR);
                            break;
                        case 6:
                            z12 = y0f.n(parcel, readInt8);
                            break;
                        case 7:
                            ld1Var = (ld1) y0f.g(parcel, readInt8, ld1.CREATOR);
                            break;
                        case '\b':
                            z13 = y0f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = y0f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = y0f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = y0f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = y0f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = y0f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = y0f.n(parcel, readInt8);
                            break;
                        case 15:
                            y0f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = y0f.n(parcel, readInt8);
                            break;
                        case 17:
                            pueVar = (pue) y0f.g(parcel, readInt8, pue.CREATOR);
                            break;
                        case 18:
                            c4fVar = (c4f) y0f.g(parcel, readInt8, c4f.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt8);
                            break;
                    }
                }
                y0f.m(parcel, z10);
                return new nd1(str20, arrayList5, z11, h36Var, z12, ld1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, pueVar, c4fVar);
            case 8:
                int z19 = y0f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = y0f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = y0f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        y0f.y(parcel, readInt9);
                    } else {
                        i8 = y0f.u(parcel, readInt9);
                    }
                }
                y0f.m(parcel, z19);
                ds5 ds5Var = new ds5();
                ds5Var.a = str6;
                ds5Var.b = str21;
                ds5Var.c = i8;
                return ds5Var;
            case 9:
                int z20 = y0f.z(parcel);
                String str22 = null;
                fub fubVar = null;
                idc idcVar = null;
                idc idcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = y0f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = y0f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        fubVar = (fub) y0f.g(parcel, readInt10, fub.CREATOR);
                    } else if (c5 == 5) {
                        idcVar = (idc) y0f.g(parcel, readInt10, idc.CREATOR);
                    } else if (c5 != 6) {
                        y0f.y(parcel, readInt10);
                    } else {
                        idcVar2 = (idc) y0f.g(parcel, readInt10, idc.CREATOR);
                    }
                }
                y0f.m(parcel, z20);
                dwc dwcVar = new dwc();
                dwcVar.a = str5;
                dwcVar.b = str22;
                dwcVar.c = fubVar;
                dwcVar.d = idcVar;
                dwcVar.e = idcVar2;
                return dwcVar;
            case 10:
                int z21 = y0f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = y0f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = y0f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = y0f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        y0f.y(parcel, readInt11);
                    } else {
                        i9 = y0f.u(parcel, readInt11);
                    }
                }
                y0f.m(parcel, z21);
                return new rdf(f, i9, str4, str23);
            case 11:
                int z22 = y0f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = y0f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        y0f.y(parcel, readInt12);
                    } else {
                        i10 = y0f.u(parcel, readInt12);
                    }
                }
                y0f.m(parcel, z22);
                return new wdf(f, i10);
            case 12:
                int z23 = y0f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) y0f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = y0f.l(parcel, readInt13, apf.CREATOR);
                    } else if (c8 != 3) {
                        y0f.y(parcel, readInt13);
                    } else {
                        strArr2 = y0f.i(parcel, readInt13);
                    }
                }
                y0f.m(parcel, z23);
                kcf kcfVar = new kcf();
                kcfVar.a = status;
                kcfVar.b = arrayList7;
                kcfVar.c = strArr2;
                return kcfVar;
            case 13:
                int z24 = y0f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        y0f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) y0f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                y0f.m(parcel, z24);
                return new ocf(pendingIntent);
            case 14:
                int z25 = y0f.z(parcel);
                String str24 = null;
                String str25 = null;
                nte nteVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                kkf kkfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = y0f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = y0f.h(parcel, readInt15);
                            break;
                        case 3:
                            nteVar = (nte) y0f.g(parcel, readInt15, nte.CREATOR);
                            break;
                        case 4:
                            str26 = y0f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = y0f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = y0f.s(parcel, readInt15);
                            break;
                        case 7:
                            kkfVar = (kkf) y0f.g(parcel, readInt15, kkf.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt15);
                            break;
                    }
                }
                y0f.m(parcel, z25);
                return new pcf(str24, str25, nteVar, str26, str27, f2, kkfVar);
            case 15:
                try {
                    return u51.a(parcel.readInt());
                } catch (t51 e) {
                    wtb.m(e);
                    return null;
                }
            case 16:
                int z26 = y0f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = y0f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            y0f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = y0f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = y0f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = y0f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = y0f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = y0f.h(parcel, readInt16);
                            break;
                    }
                }
                y0f.m(parcel, z26);
                pu5 pu5Var = new pu5();
                pu5Var.a = arrayList4;
                pu5Var.b = str28;
                pu5Var.c = str29;
                pu5Var.d = arrayList8;
                pu5Var.e = z27;
                pu5Var.f = str30;
                return pu5Var;
            case 17:
                int z28 = y0f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = y0f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = y0f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) y0f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        y0f.y(parcel, readInt17);
                    } else {
                        bArr2 = y0f.b(parcel, readInt17);
                    }
                }
                y0f.m(parcel, z28);
                tgf tgfVar = new tgf();
                tgfVar.a = strArr;
                tgfVar.b = iArr;
                tgfVar.c = remoteViews;
                tgfVar.d = bArr2;
                return tgfVar;
            case 18:
                int z29 = y0f.z(parcel);
                nte nteVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = y0f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = y0f.l(parcel, readInt18, pcf.CREATOR);
                    } else if (c10 != 3) {
                        y0f.y(parcel, readInt18);
                    } else {
                        nteVar2 = (nte) y0f.g(parcel, readInt18, nte.CREATOR);
                    }
                }
                y0f.m(parcel, z29);
                return new ugf(i11, arrayList3, nteVar2);
            case 19:
                int z30 = y0f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = y0f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = y0f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = y0f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        y0f.y(parcel, readInt19);
                    } else {
                        bArr5 = y0f.b(parcel, readInt19);
                    }
                }
                y0f.m(parcel, z30);
                return new zgf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = y0f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                fub fubVar2 = null;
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
                lj6 lj6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    fub fubVar3 = fubVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = y0f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = y0f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = y0f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = y0f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = y0f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = y0f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = y0f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = y0f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = y0f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = y0f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = y0f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = y0f.l(parcel, readInt20, dwc.CREATOR);
                            break;
                        case 14:
                            fubVar2 = (fub) y0f.g(parcel, readInt20, fub.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = y0f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = y0f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = y0f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = y0f.l(parcel, readInt20, b06.CREATOR);
                            break;
                        case 19:
                            z32 = y0f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = y0f.l(parcel, readInt20, idc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = y0f.l(parcel, readInt20, aob.CREATOR);
                            break;
                        case 22:
                            arrayList16 = y0f.l(parcel, readInt20, idc.CREATOR);
                            break;
                        case 23:
                            lj6Var = (lj6) y0f.g(parcel, readInt20, lj6.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt20);
                            break;
                    }
                    fubVar2 = fubVar3;
                }
                y0f.m(parcel, z31);
                nj6 nj6Var = new nj6();
                nj6Var.a = str3;
                nj6Var.b = str35;
                nj6Var.c = str36;
                nj6Var.d = str37;
                nj6Var.e = str38;
                nj6Var.f = str39;
                nj6Var.h = str33;
                nj6Var.n = str32;
                nj6Var.r = str31;
                nj6Var.s = str34;
                nj6Var.w = i12;
                nj6Var.x = arrayList9;
                nj6Var.y = fubVar2;
                nj6Var.E = arrayList12;
                nj6Var.F = str40;
                nj6Var.G = str41;
                nj6Var.H = arrayList13;
                nj6Var.I = z32;
                nj6Var.J = arrayList14;
                nj6Var.K = arrayList15;
                nj6Var.L = arrayList16;
                nj6Var.M = lj6Var;
                return nj6Var;
            case 21:
                int z33 = y0f.z(parcel);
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
                opf opfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = y0f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = y0f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = y0f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = y0f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = y0f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = y0f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = y0f.l(parcel, readInt21, h0d.CREATOR);
                            break;
                        case '\t':
                            i15 = y0f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = y0f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = y0f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = y0f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = y0f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = y0f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = y0f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = y0f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = y0f.n(parcel, readInt21);
                            break;
                        case 18:
                            opfVar = (opf) y0f.g(parcel, readInt21, opf.CREATOR);
                            break;
                        case 19:
                            num = y0f.v(parcel, readInt21);
                            break;
                        default:
                            y0f.y(parcel, readInt21);
                            break;
                    }
                }
                y0f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, opfVar, num);
            case 22:
                int z35 = y0f.z(parcel);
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
                            str51 = y0f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = y0f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = y0f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = y0f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = y0f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = y0f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = y0f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = y0f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = y0f.u(parcel, readInt22);
                            break;
                        default:
                            y0f.y(parcel, readInt22);
                            break;
                    }
                }
                y0f.m(parcel, z35);
                return new sif(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = y0f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                lcd lcdVar = null;
                lcd lcdVar2 = null;
                nj6[] nj6VarArr = null;
                bt7[] bt7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ds5[] ds5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = y0f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = y0f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = y0f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = y0f.h(parcel, readInt23);
                            break;
                        case 6:
                            lcdVar = (lcd) y0f.g(parcel, readInt23, lcd.CREATOR);
                            break;
                        case 7:
                            lcdVar2 = (lcd) y0f.g(parcel, readInt23, lcd.CREATOR);
                            break;
                        case '\b':
                            nj6VarArr = (nj6[]) y0f.k(parcel, readInt23, nj6.CREATOR);
                            break;
                        case '\t':
                            bt7VarArr = (bt7[]) y0f.k(parcel, readInt23, bt7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) y0f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) y0f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            ds5VarArr = (ds5[]) y0f.k(parcel, readInt23, ds5.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt23);
                            break;
                    }
                }
                y0f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = lcdVar;
                maskedWallet.f = lcdVar2;
                maskedWallet.h = nj6VarArr;
                maskedWallet.n = bt7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = ds5VarArr;
                return maskedWallet;
            case 24:
                int z39 = y0f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = y0f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        y0f.y(parcel, readInt24);
                    } else {
                        arrayList2 = y0f.j(parcel, readInt24);
                    }
                }
                y0f.m(parcel, z39);
                return new kkf(arrayList2, z40);
            case 25:
                int z41 = y0f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        y0f.y(parcel, readInt25);
                    } else {
                        arrayList = y0f.l(parcel, readInt25, zgf.CREATOR);
                    }
                }
                y0f.m(parcel, z41);
                return new lkf(arrayList);
            case 26:
                int z42 = y0f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                k7f[] k7fVarArr = null;
                String str60 = null;
                vmf vmfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = y0f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = y0f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = y0f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = y0f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = y0f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = y0f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = y0f.h(parcel, readInt26);
                                break;
                            case 7:
                                k7fVarArr = (k7f[]) y0f.k(parcel, readInt26, k7f.CREATOR);
                                break;
                            default:
                                y0f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        vmfVar = (vmf) y0f.g(parcel, readInt26, vmf.CREATOR);
                    }
                }
                y0f.m(parcel, z42);
                return new ekf(str57, str58, z43, i20, z44, str59, k7fVarArr, str60, vmfVar);
            case 27:
                int z45 = y0f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = y0f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = y0f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = y0f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = y0f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        y0f.y(parcel, readInt27);
                    } else {
                        j2 = y0f.w(parcel, readInt27);
                    }
                }
                y0f.m(parcel, z45);
                return new smf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = y0f.z(parcel);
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
                            int x = y0f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) y0f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = y0f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = y0f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = y0f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = y0f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = y0f.u(parcel, readInt28);
                            break;
                        default:
                            y0f.y(parcel, readInt28);
                            break;
                    }
                }
                y0f.m(parcel, z46);
                return new enf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = y0f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = y0f.l(parcel, readInt29, enf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = y0f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) y0f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        y0f.y(parcel, readInt29);
                    } else {
                        int x3 = y0f.x(parcel, readInt29);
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
                y0f.m(parcel, z47);
                return new gnf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a4f[i];
            case 1:
                return new dw4[i];
            case 2:
                return new e50[i];
            case 3:
                return new c4f[i];
            case 4:
                return new o7f[i];
            case 5:
                return new xe0[i];
            case 6:
                return new k7f[i];
            case 7:
                return new nd1[i];
            case 8:
                return new ds5[i];
            case 9:
                return new dwc[i];
            case 10:
                return new rdf[i];
            case 11:
                return new wdf[i];
            case 12:
                return new kcf[i];
            case 13:
                return new ocf[i];
            case 14:
                return new pcf[i];
            case 15:
                return new u51[i];
            case 16:
                return new pu5[i];
            case 17:
                return new tgf[i];
            case 18:
                return new ugf[i];
            case 19:
                return new zgf[i];
            case 20:
                return new nj6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new sif[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new kkf[i];
            case 25:
                return new lkf[i];
            case 26:
                return new ekf[i];
            case 27:
                return new smf[i];
            case 28:
                return new enf[i];
            default:
                return new gnf[i];
        }
    }
}
