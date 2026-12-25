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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class grf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ grf(byte b) {
        this.a = b;
    }

    public static void a(c55 c55Var, Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = c55Var.a;
        nlf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = c55Var.b;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = c55Var.c;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        nlf.l(parcel, 4, c55Var.d);
        nlf.f(parcel, 5, c55Var.e);
        nlf.o(parcel, 6, c55Var.f, i);
        nlf.b(parcel, 7, c55Var.h);
        nlf.k(parcel, 8, c55Var.n, i);
        nlf.o(parcel, 10, c55Var.r, i);
        nlf.o(parcel, 11, c55Var.s, i);
        boolean z = c55Var.w;
        nlf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = c55Var.x;
        nlf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = c55Var.y;
        nlf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        nlf.l(parcel, 15, c55Var.H);
        nlf.s(parcel, r);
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
                int z = llf.z(parcel);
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
                            i = llf.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = llf.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = llf.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = llf.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = llf.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = llf.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = llf.h(parcel, readInt);
                            break;
                        case '\t':
                            b = llf.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = llf.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = llf.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = llf.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = llf.h(parcel, readInt);
                            break;
                        default:
                            llf.y(parcel, readInt);
                            break;
                    }
                }
                llf.m(parcel, z);
                return new qnf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = llf.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = c55.I;
                ng4[] ng4VarArr = c55.J;
                ng4[] ng4VarArr2 = ng4VarArr;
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
                            i2 = llf.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = llf.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = llf.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = llf.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = llf.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) llf.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = llf.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) llf.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            llf.y(parcel, readInt2);
                            break;
                        case '\n':
                            ng4VarArr = (ng4[]) llf.k(parcel, readInt2, ng4.CREATOR);
                            break;
                        case 11:
                            ng4VarArr2 = (ng4[]) llf.k(parcel, readInt2, ng4.CREATOR);
                            break;
                        case '\f':
                            z3 = llf.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = llf.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = llf.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = llf.h(parcel, readInt2);
                            break;
                    }
                }
                llf.m(parcel, z2);
                return new c55(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, ng4VarArr, ng4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = llf.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = llf.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = llf.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = llf.h(parcel, readInt3);
                    } else if (c != 5) {
                        llf.y(parcel, readInt3);
                    } else {
                        str18 = llf.h(parcel, readInt3);
                    }
                }
                llf.m(parcel, z5);
                return new y70(str, bool, str17, str18);
            case 3:
                int z6 = llf.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        llf.y(parcel, readInt4);
                    } else {
                        i6 = llf.u(parcel, readInt4);
                    }
                }
                llf.m(parcel, z6);
                return new snf(i6);
            case 4:
                int z7 = llf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        llf.y(parcel, readInt5);
                    } else {
                        bArr = llf.b(parcel, readInt5);
                    }
                }
                llf.m(parcel, z7);
                return new erf(bArr);
            case 5:
                int z8 = llf.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = llf.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        llf.y(parcel, readInt6);
                    } else {
                        str19 = llf.h(parcel, readInt6);
                    }
                }
                llf.m(parcel, z8);
                sh0 sh0Var = new sh0();
                sh0Var.a = str7;
                sh0Var.b = str19;
                return sh0Var;
            case 6:
                int z9 = llf.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = llf.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        llf.y(parcel, readInt7);
                    } else {
                        bundle = llf.a(parcel, readInt7);
                    }
                }
                llf.m(parcel, z9);
                return new arf(i7, bundle);
            case 7:
                int z10 = llf.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                hf6 hf6Var = null;
                mg1 mg1Var = null;
                ArrayList arrayList6 = null;
                gef gefVar = null;
                snf snfVar = null;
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
                            str20 = llf.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = llf.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = llf.n(parcel, readInt8);
                            break;
                        case 5:
                            hf6Var = (hf6) llf.g(parcel, readInt8, hf6.CREATOR);
                            break;
                        case 6:
                            z12 = llf.n(parcel, readInt8);
                            break;
                        case 7:
                            mg1Var = (mg1) llf.g(parcel, readInt8, mg1.CREATOR);
                            break;
                        case '\b':
                            z13 = llf.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = llf.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = llf.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = llf.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = llf.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = llf.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = llf.n(parcel, readInt8);
                            break;
                        case 15:
                            llf.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = llf.n(parcel, readInt8);
                            break;
                        case 17:
                            gefVar = (gef) llf.g(parcel, readInt8, gef.CREATOR);
                            break;
                        case 18:
                            snfVar = (snf) llf.g(parcel, readInt8, snf.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt8);
                            break;
                    }
                }
                llf.m(parcel, z10);
                return new og1(str20, arrayList5, z11, hf6Var, z12, mg1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, gefVar, snfVar);
            case 8:
                int z19 = llf.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = llf.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = llf.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        llf.y(parcel, readInt9);
                    } else {
                        i8 = llf.u(parcel, readInt9);
                    }
                }
                llf.m(parcel, z19);
                w36 w36Var = new w36();
                w36Var.a = str6;
                w36Var.b = str21;
                w36Var.c = i8;
                return w36Var;
            case 9:
                int z20 = llf.z(parcel);
                String str22 = null;
                zac zacVar = null;
                ruc rucVar = null;
                ruc rucVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = llf.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = llf.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        zacVar = (zac) llf.g(parcel, readInt10, zac.CREATOR);
                    } else if (c5 == 5) {
                        rucVar = (ruc) llf.g(parcel, readInt10, ruc.CREATOR);
                    } else if (c5 != 6) {
                        llf.y(parcel, readInt10);
                    } else {
                        rucVar2 = (ruc) llf.g(parcel, readInt10, ruc.CREATOR);
                    }
                }
                llf.m(parcel, z20);
                qfd qfdVar = new qfd();
                qfdVar.a = str5;
                qfdVar.b = str22;
                qfdVar.c = zacVar;
                qfdVar.d = rucVar;
                qfdVar.e = rucVar2;
                return qfdVar;
            case 10:
                int z21 = llf.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = llf.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = llf.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = llf.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        llf.y(parcel, readInt11);
                    } else {
                        i9 = llf.u(parcel, readInt11);
                    }
                }
                llf.m(parcel, z21);
                return new hxf(f, i9, str4, str23);
            case 11:
                int z22 = llf.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = llf.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        llf.y(parcel, readInt12);
                    } else {
                        i10 = llf.u(parcel, readInt12);
                    }
                }
                llf.m(parcel, z22);
                return new mxf(f, i10);
            case 12:
                int z23 = llf.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) llf.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = llf.l(parcel, readInt13, q8g.CREATOR);
                    } else if (c8 != 3) {
                        llf.y(parcel, readInt13);
                    } else {
                        strArr2 = llf.i(parcel, readInt13);
                    }
                }
                llf.m(parcel, z23);
                bwf bwfVar = new bwf();
                bwfVar.a = status;
                bwfVar.b = arrayList7;
                bwfVar.c = strArr2;
                return bwfVar;
            case 13:
                int z24 = llf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        llf.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) llf.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                llf.m(parcel, z24);
                return new fwf(pendingIntent);
            case 14:
                int z25 = llf.z(parcel);
                String str24 = null;
                String str25 = null;
                edf edfVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                a4g a4gVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = llf.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = llf.h(parcel, readInt15);
                            break;
                        case 3:
                            edfVar = (edf) llf.g(parcel, readInt15, edf.CREATOR);
                            break;
                        case 4:
                            str26 = llf.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = llf.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = llf.s(parcel, readInt15);
                            break;
                        case 7:
                            a4gVar = (a4g) llf.g(parcel, readInt15, a4g.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt15);
                            break;
                    }
                }
                llf.m(parcel, z25);
                return new gwf(str24, str25, edfVar, str26, str27, f2, a4gVar);
            case 15:
                try {
                    return u81.a(parcel.readInt());
                } catch (t81 e) {
                    qac.k(e);
                    return null;
                }
            case 16:
                int z26 = llf.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = llf.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            llf.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = llf.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = llf.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = llf.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = llf.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = llf.h(parcel, readInt16);
                            break;
                    }
                }
                llf.m(parcel, z26);
                l66 l66Var = new l66();
                l66Var.a = arrayList4;
                l66Var.b = str28;
                l66Var.c = str29;
                l66Var.d = arrayList8;
                l66Var.e = z27;
                l66Var.f = str30;
                return l66Var;
            case 17:
                int z28 = llf.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = llf.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = llf.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) llf.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        llf.y(parcel, readInt17);
                    } else {
                        bArr2 = llf.b(parcel, readInt17);
                    }
                }
                llf.m(parcel, z28);
                j0g j0gVar = new j0g();
                j0gVar.a = strArr;
                j0gVar.b = iArr;
                j0gVar.c = remoteViews;
                j0gVar.d = bArr2;
                return j0gVar;
            case 18:
                int z29 = llf.z(parcel);
                edf edfVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = llf.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = llf.l(parcel, readInt18, gwf.CREATOR);
                    } else if (c10 != 3) {
                        llf.y(parcel, readInt18);
                    } else {
                        edfVar2 = (edf) llf.g(parcel, readInt18, edf.CREATOR);
                    }
                }
                llf.m(parcel, z29);
                return new k0g(i11, arrayList3, edfVar2);
            case 19:
                int z30 = llf.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = llf.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = llf.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = llf.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        llf.y(parcel, readInt19);
                    } else {
                        bArr5 = llf.b(parcel, readInt19);
                    }
                }
                llf.m(parcel, z30);
                return new p0g(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = llf.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                zac zacVar2 = null;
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
                qv6 qv6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    zac zacVar3 = zacVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = llf.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = llf.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = llf.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = llf.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = llf.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = llf.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = llf.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = llf.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = llf.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = llf.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = llf.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = llf.l(parcel, readInt20, qfd.CREATOR);
                            break;
                        case 14:
                            zacVar2 = (zac) llf.g(parcel, readInt20, zac.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = llf.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = llf.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = llf.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = llf.l(parcel, readInt20, zb6.CREATOR);
                            break;
                        case 19:
                            z32 = llf.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = llf.l(parcel, readInt20, ruc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = llf.l(parcel, readInt20, p4c.CREATOR);
                            break;
                        case 22:
                            arrayList16 = llf.l(parcel, readInt20, ruc.CREATOR);
                            break;
                        case 23:
                            qv6Var = (qv6) llf.g(parcel, readInt20, qv6.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt20);
                            break;
                    }
                    zacVar2 = zacVar3;
                }
                llf.m(parcel, z31);
                sv6 sv6Var = new sv6();
                sv6Var.a = str3;
                sv6Var.b = str35;
                sv6Var.c = str36;
                sv6Var.d = str37;
                sv6Var.e = str38;
                sv6Var.f = str39;
                sv6Var.h = str33;
                sv6Var.n = str32;
                sv6Var.r = str31;
                sv6Var.s = str34;
                sv6Var.w = i12;
                sv6Var.x = arrayList9;
                sv6Var.y = zacVar2;
                sv6Var.H = arrayList12;
                sv6Var.I = str40;
                sv6Var.J = str41;
                sv6Var.K = arrayList13;
                sv6Var.L = z32;
                sv6Var.M = arrayList14;
                sv6Var.N = arrayList15;
                sv6Var.O = arrayList16;
                sv6Var.P = qv6Var;
                return sv6Var;
            case 21:
                int z33 = llf.z(parcel);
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
                e9g e9gVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = llf.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = llf.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = llf.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = llf.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = llf.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = llf.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = llf.l(parcel, readInt21, ckd.CREATOR);
                            break;
                        case '\t':
                            i15 = llf.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = llf.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = llf.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = llf.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = llf.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = llf.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = llf.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = llf.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = llf.n(parcel, readInt21);
                            break;
                        case 18:
                            e9gVar = (e9g) llf.g(parcel, readInt21, e9g.CREATOR);
                            break;
                        case 19:
                            num = llf.v(parcel, readInt21);
                            break;
                        default:
                            llf.y(parcel, readInt21);
                            break;
                    }
                }
                llf.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, e9gVar, num);
            case 22:
                int z35 = llf.z(parcel);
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
                            str51 = llf.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = llf.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = llf.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = llf.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = llf.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = llf.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = llf.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = llf.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = llf.u(parcel, readInt22);
                            break;
                        default:
                            llf.y(parcel, readInt22);
                            break;
                    }
                }
                llf.m(parcel, z35);
                return new i2g(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = llf.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                lwd lwdVar = null;
                lwd lwdVar2 = null;
                sv6[] sv6VarArr = null;
                t68[] t68VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                w36[] w36VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = llf.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = llf.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = llf.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = llf.h(parcel, readInt23);
                            break;
                        case 6:
                            lwdVar = (lwd) llf.g(parcel, readInt23, lwd.CREATOR);
                            break;
                        case 7:
                            lwdVar2 = (lwd) llf.g(parcel, readInt23, lwd.CREATOR);
                            break;
                        case '\b':
                            sv6VarArr = (sv6[]) llf.k(parcel, readInt23, sv6.CREATOR);
                            break;
                        case '\t':
                            t68VarArr = (t68[]) llf.k(parcel, readInt23, t68.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) llf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) llf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            w36VarArr = (w36[]) llf.k(parcel, readInt23, w36.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt23);
                            break;
                    }
                }
                llf.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = lwdVar;
                maskedWallet.f = lwdVar2;
                maskedWallet.h = sv6VarArr;
                maskedWallet.n = t68VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = w36VarArr;
                return maskedWallet;
            case 24:
                int z39 = llf.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = llf.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        llf.y(parcel, readInt24);
                    } else {
                        arrayList2 = llf.j(parcel, readInt24);
                    }
                }
                llf.m(parcel, z39);
                return new a4g(arrayList2, z40);
            case 25:
                int z41 = llf.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        llf.y(parcel, readInt25);
                    } else {
                        arrayList = llf.l(parcel, readInt25, p0g.CREATOR);
                    }
                }
                llf.m(parcel, z41);
                return new b4g(arrayList);
            case 26:
                int z42 = llf.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                arf[] arfVarArr = null;
                String str60 = null;
                l6g l6gVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = llf.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = llf.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = llf.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = llf.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = llf.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = llf.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = llf.h(parcel, readInt26);
                                break;
                            case 7:
                                arfVarArr = (arf[]) llf.k(parcel, readInt26, arf.CREATOR);
                                break;
                            default:
                                llf.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        l6gVar = (l6g) llf.g(parcel, readInt26, l6g.CREATOR);
                    }
                }
                llf.m(parcel, z42);
                return new u3g(str57, str58, z43, i20, z44, str59, arfVarArr, str60, l6gVar);
            case 27:
                int z45 = llf.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = llf.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = llf.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = llf.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = llf.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        llf.y(parcel, readInt27);
                    } else {
                        j2 = llf.w(parcel, readInt27);
                    }
                }
                llf.m(parcel, z45);
                return new i6g(i21, i22, i23, j2, i24);
            case 28:
                int z46 = llf.z(parcel);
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
                            int x = llf.x(parcel, readInt28);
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
                            bitmap = (Bitmap) llf.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = llf.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = llf.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = llf.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = llf.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = llf.u(parcel, readInt28);
                            break;
                        default:
                            llf.y(parcel, readInt28);
                            break;
                    }
                }
                llf.m(parcel, z46);
                return new u6g(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = llf.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = llf.l(parcel, readInt29, u6g.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = llf.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) llf.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        llf.y(parcel, readInt29);
                    } else {
                        int x3 = llf.x(parcel, readInt29);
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
                llf.m(parcel, z47);
                return new w6g(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qnf[i];
            case 1:
                return new c55[i];
            case 2:
                return new y70[i];
            case 3:
                return new snf[i];
            case 4:
                return new erf[i];
            case 5:
                return new sh0[i];
            case 6:
                return new arf[i];
            case 7:
                return new og1[i];
            case 8:
                return new w36[i];
            case 9:
                return new qfd[i];
            case 10:
                return new hxf[i];
            case 11:
                return new mxf[i];
            case 12:
                return new bwf[i];
            case 13:
                return new fwf[i];
            case 14:
                return new gwf[i];
            case 15:
                return new u81[i];
            case 16:
                return new l66[i];
            case 17:
                return new j0g[i];
            case 18:
                return new k0g[i];
            case 19:
                return new p0g[i];
            case 20:
                return new sv6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new i2g[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new a4g[i];
            case 25:
                return new b4g[i];
            case 26:
                return new u3g[i];
            case 27:
                return new i6g[i];
            case 28:
                return new u6g[i];
            default:
                return new w6g[i];
        }
    }
}
