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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fjf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fjf(byte b) {
        this.a = b;
    }

    public static void a(d05 d05Var, Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        int i2 = d05Var.a;
        vcf.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = d05Var.b;
        vcf.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = d05Var.c;
        vcf.q(parcel, 3, 4);
        parcel.writeInt(i4);
        vcf.l(parcel, 4, d05Var.d);
        vcf.f(parcel, 5, d05Var.e);
        vcf.o(parcel, 6, d05Var.f, i);
        vcf.b(parcel, 7, d05Var.h);
        vcf.k(parcel, 8, d05Var.n, i);
        vcf.o(parcel, 10, d05Var.r, i);
        vcf.o(parcel, 11, d05Var.s, i);
        boolean z = d05Var.w;
        vcf.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = d05Var.x;
        vcf.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = d05Var.y;
        vcf.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        vcf.l(parcel, 15, d05Var.E);
        vcf.s(parcel, r);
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
                int z = ucf.z(parcel);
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
                            i = ucf.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = ucf.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = ucf.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = ucf.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = ucf.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = ucf.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = ucf.h(parcel, readInt);
                            break;
                        case '\t':
                            b = ucf.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = ucf.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = ucf.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = ucf.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = ucf.h(parcel, readInt);
                            break;
                        default:
                            ucf.y(parcel, readInt);
                            break;
                    }
                }
                ucf.m(parcel, z);
                return new pff(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = ucf.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = d05.F;
                vb4[] vb4VarArr = d05.G;
                vb4[] vb4VarArr2 = vb4VarArr;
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
                            i2 = ucf.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = ucf.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = ucf.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = ucf.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = ucf.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) ucf.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = ucf.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) ucf.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            ucf.y(parcel, readInt2);
                            break;
                        case '\n':
                            vb4VarArr = (vb4[]) ucf.k(parcel, readInt2, vb4.CREATOR);
                            break;
                        case 11:
                            vb4VarArr2 = (vb4[]) ucf.k(parcel, readInt2, vb4.CREATOR);
                            break;
                        case '\f':
                            z3 = ucf.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = ucf.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = ucf.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = ucf.h(parcel, readInt2);
                            break;
                    }
                }
                ucf.m(parcel, z2);
                return new d05(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, vb4VarArr, vb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = ucf.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = ucf.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = ucf.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = ucf.h(parcel, readInt3);
                    } else if (c != 5) {
                        ucf.y(parcel, readInt3);
                    } else {
                        str18 = ucf.h(parcel, readInt3);
                    }
                }
                ucf.m(parcel, z5);
                return new n60(str, bool, str17, str18);
            case 3:
                int z6 = ucf.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        ucf.y(parcel, readInt4);
                    } else {
                        i6 = ucf.u(parcel, readInt4);
                    }
                }
                ucf.m(parcel, z6);
                return new rff(i6);
            case 4:
                int z7 = ucf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        ucf.y(parcel, readInt5);
                    } else {
                        bArr = ucf.b(parcel, readInt5);
                    }
                }
                ucf.m(parcel, z7);
                return new djf(bArr);
            case 5:
                int z8 = ucf.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = ucf.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        ucf.y(parcel, readInt6);
                    } else {
                        str19 = ucf.h(parcel, readInt6);
                    }
                }
                ucf.m(parcel, z8);
                gg0 gg0Var = new gg0();
                gg0Var.a = str7;
                gg0Var.b = str19;
                return gg0Var;
            case 6:
                int z9 = ucf.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = ucf.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        ucf.y(parcel, readInt7);
                    } else {
                        bundle = ucf.a(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z9);
                return new zif(i7, bundle);
            case 7:
                int z10 = ucf.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                j96 j96Var = null;
                te1 te1Var = null;
                ArrayList arrayList6 = null;
                e6f e6fVar = null;
                rff rffVar = null;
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
                            str20 = ucf.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = ucf.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = ucf.n(parcel, readInt8);
                            break;
                        case 5:
                            j96Var = (j96) ucf.g(parcel, readInt8, j96.CREATOR);
                            break;
                        case 6:
                            z12 = ucf.n(parcel, readInt8);
                            break;
                        case 7:
                            te1Var = (te1) ucf.g(parcel, readInt8, te1.CREATOR);
                            break;
                        case '\b':
                            z13 = ucf.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = ucf.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = ucf.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = ucf.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = ucf.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = ucf.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = ucf.n(parcel, readInt8);
                            break;
                        case 15:
                            ucf.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = ucf.n(parcel, readInt8);
                            break;
                        case 17:
                            e6fVar = (e6f) ucf.g(parcel, readInt8, e6f.CREATOR);
                            break;
                        case 18:
                            rffVar = (rff) ucf.g(parcel, readInt8, rff.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt8);
                            break;
                    }
                }
                ucf.m(parcel, z10);
                return new ve1(str20, arrayList5, z11, j96Var, z12, te1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, e6fVar, rffVar);
            case 8:
                int z19 = ucf.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = ucf.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = ucf.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        ucf.y(parcel, readInt9);
                    } else {
                        i8 = ucf.u(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z19);
                ay5 ay5Var = new ay5();
                ay5Var.a = str6;
                ay5Var.b = str21;
                ay5Var.c = i8;
                return ay5Var;
            case 9:
                int z20 = ucf.z(parcel);
                String str22 = null;
                n4c n4cVar = null;
                snc sncVar = null;
                snc sncVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = ucf.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = ucf.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        n4cVar = (n4c) ucf.g(parcel, readInt10, n4c.CREATOR);
                    } else if (c5 == 5) {
                        sncVar = (snc) ucf.g(parcel, readInt10, snc.CREATOR);
                    } else if (c5 != 6) {
                        ucf.y(parcel, readInt10);
                    } else {
                        sncVar2 = (snc) ucf.g(parcel, readInt10, snc.CREATOR);
                    }
                }
                ucf.m(parcel, z20);
                i7d i7dVar = new i7d();
                i7dVar.a = str5;
                i7dVar.b = str22;
                i7dVar.c = n4cVar;
                i7dVar.d = sncVar;
                i7dVar.e = sncVar2;
                return i7dVar;
            case 10:
                int z21 = ucf.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = ucf.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = ucf.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = ucf.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        ucf.y(parcel, readInt11);
                    } else {
                        i9 = ucf.u(parcel, readInt11);
                    }
                }
                ucf.m(parcel, z21);
                return new gpf(f, i9, str4, str23);
            case 11:
                int z22 = ucf.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = ucf.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        ucf.y(parcel, readInt12);
                    } else {
                        i10 = ucf.u(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z22);
                return new lpf(f, i10);
            case 12:
                int z23 = ucf.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) ucf.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = ucf.l(parcel, readInt13, p0g.CREATOR);
                    } else if (c8 != 3) {
                        ucf.y(parcel, readInt13);
                    } else {
                        strArr2 = ucf.i(parcel, readInt13);
                    }
                }
                ucf.m(parcel, z23);
                znf znfVar = new znf();
                znfVar.a = status;
                znfVar.b = arrayList7;
                znfVar.c = strArr2;
                return znfVar;
            case 13:
                int z24 = ucf.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        ucf.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) ucf.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                ucf.m(parcel, z24);
                return new dof(pendingIntent);
            case 14:
                int z25 = ucf.z(parcel);
                String str24 = null;
                String str25 = null;
                c5f c5fVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                zvf zvfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = ucf.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = ucf.h(parcel, readInt15);
                            break;
                        case 3:
                            c5fVar = (c5f) ucf.g(parcel, readInt15, c5f.CREATOR);
                            break;
                        case 4:
                            str26 = ucf.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = ucf.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = ucf.s(parcel, readInt15);
                            break;
                        case 7:
                            zvfVar = (zvf) ucf.g(parcel, readInt15, zvf.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt15);
                            break;
                    }
                }
                ucf.m(parcel, z25);
                return new eof(str24, str25, c5fVar, str26, str27, f2, zvfVar);
            case 15:
                try {
                    return c71.a(parcel.readInt());
                } catch (b71 e) {
                    cub.c(e);
                    return null;
                }
            case 16:
                int z26 = ucf.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = ucf.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            ucf.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = ucf.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = ucf.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = ucf.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = ucf.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = ucf.h(parcel, readInt16);
                            break;
                    }
                }
                ucf.m(parcel, z26);
                o06 o06Var = new o06();
                o06Var.a = arrayList4;
                o06Var.b = str28;
                o06Var.c = str29;
                o06Var.d = arrayList8;
                o06Var.e = z27;
                o06Var.f = str30;
                return o06Var;
            case 17:
                int z28 = ucf.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = ucf.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = ucf.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) ucf.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        ucf.y(parcel, readInt17);
                    } else {
                        bArr2 = ucf.b(parcel, readInt17);
                    }
                }
                ucf.m(parcel, z28);
                isf isfVar = new isf();
                isfVar.a = strArr;
                isfVar.b = iArr;
                isfVar.c = remoteViews;
                isfVar.d = bArr2;
                return isfVar;
            case 18:
                int z29 = ucf.z(parcel);
                c5f c5fVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = ucf.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = ucf.l(parcel, readInt18, eof.CREATOR);
                    } else if (c10 != 3) {
                        ucf.y(parcel, readInt18);
                    } else {
                        c5fVar2 = (c5f) ucf.g(parcel, readInt18, c5f.CREATOR);
                    }
                }
                ucf.m(parcel, z29);
                return new jsf(i11, arrayList3, c5fVar2);
            case 19:
                int z30 = ucf.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = ucf.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = ucf.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = ucf.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        ucf.y(parcel, readInt19);
                    } else {
                        bArr5 = ucf.b(parcel, readInt19);
                    }
                }
                ucf.m(parcel, z30);
                return new osf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = ucf.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                n4c n4cVar2 = null;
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
                rp6 rp6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    n4c n4cVar3 = n4cVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = ucf.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = ucf.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = ucf.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = ucf.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = ucf.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = ucf.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = ucf.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = ucf.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = ucf.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = ucf.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = ucf.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = ucf.l(parcel, readInt20, i7d.CREATOR);
                            break;
                        case 14:
                            n4cVar2 = (n4c) ucf.g(parcel, readInt20, n4c.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = ucf.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = ucf.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = ucf.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = ucf.l(parcel, readInt20, b66.CREATOR);
                            break;
                        case 19:
                            z32 = ucf.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = ucf.l(parcel, readInt20, snc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = ucf.l(parcel, readInt20, zxb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = ucf.l(parcel, readInt20, snc.CREATOR);
                            break;
                        case 23:
                            rp6Var = (rp6) ucf.g(parcel, readInt20, rp6.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt20);
                            break;
                    }
                    n4cVar2 = n4cVar3;
                }
                ucf.m(parcel, z31);
                tp6 tp6Var = new tp6();
                tp6Var.a = str3;
                tp6Var.b = str35;
                tp6Var.c = str36;
                tp6Var.d = str37;
                tp6Var.e = str38;
                tp6Var.f = str39;
                tp6Var.h = str33;
                tp6Var.n = str32;
                tp6Var.r = str31;
                tp6Var.s = str34;
                tp6Var.w = i12;
                tp6Var.x = arrayList9;
                tp6Var.y = n4cVar2;
                tp6Var.E = arrayList12;
                tp6Var.F = str40;
                tp6Var.G = str41;
                tp6Var.H = arrayList13;
                tp6Var.I = z32;
                tp6Var.J = arrayList14;
                tp6Var.K = arrayList15;
                tp6Var.L = arrayList16;
                tp6Var.M = rp6Var;
                return tp6Var;
            case 21:
                int z33 = ucf.z(parcel);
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
                d1g d1gVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = ucf.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = ucf.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = ucf.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = ucf.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = ucf.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = ucf.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = ucf.l(parcel, readInt21, wbd.CREATOR);
                            break;
                        case '\t':
                            i15 = ucf.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = ucf.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = ucf.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = ucf.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = ucf.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = ucf.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = ucf.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = ucf.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = ucf.n(parcel, readInt21);
                            break;
                        case 18:
                            d1gVar = (d1g) ucf.g(parcel, readInt21, d1g.CREATOR);
                            break;
                        case 19:
                            num = ucf.v(parcel, readInt21);
                            break;
                        default:
                            ucf.y(parcel, readInt21);
                            break;
                    }
                }
                ucf.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, d1gVar, num);
            case 22:
                int z35 = ucf.z(parcel);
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
                            str51 = ucf.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = ucf.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = ucf.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = ucf.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = ucf.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = ucf.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = ucf.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = ucf.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = ucf.u(parcel, readInt22);
                            break;
                        default:
                            ucf.y(parcel, readInt22);
                            break;
                    }
                }
                ucf.m(parcel, z35);
                return new huf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = ucf.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                aod aodVar = null;
                aod aodVar2 = null;
                tp6[] tp6VarArr = null;
                v08[] v08VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                ay5[] ay5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = ucf.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = ucf.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = ucf.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = ucf.h(parcel, readInt23);
                            break;
                        case 6:
                            aodVar = (aod) ucf.g(parcel, readInt23, aod.CREATOR);
                            break;
                        case 7:
                            aodVar2 = (aod) ucf.g(parcel, readInt23, aod.CREATOR);
                            break;
                        case '\b':
                            tp6VarArr = (tp6[]) ucf.k(parcel, readInt23, tp6.CREATOR);
                            break;
                        case '\t':
                            v08VarArr = (v08[]) ucf.k(parcel, readInt23, v08.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) ucf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) ucf.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            ay5VarArr = (ay5[]) ucf.k(parcel, readInt23, ay5.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt23);
                            break;
                    }
                }
                ucf.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = aodVar;
                maskedWallet.f = aodVar2;
                maskedWallet.h = tp6VarArr;
                maskedWallet.n = v08VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = ay5VarArr;
                return maskedWallet;
            case 24:
                int z39 = ucf.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = ucf.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        ucf.y(parcel, readInt24);
                    } else {
                        arrayList2 = ucf.j(parcel, readInt24);
                    }
                }
                ucf.m(parcel, z39);
                return new zvf(arrayList2, z40);
            case 25:
                int z41 = ucf.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        ucf.y(parcel, readInt25);
                    } else {
                        arrayList = ucf.l(parcel, readInt25, osf.CREATOR);
                    }
                }
                ucf.m(parcel, z41);
                return new awf(arrayList);
            case 26:
                int z42 = ucf.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                zif[] zifVarArr = null;
                String str60 = null;
                kyf kyfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = ucf.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = ucf.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = ucf.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = ucf.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = ucf.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = ucf.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = ucf.h(parcel, readInt26);
                                break;
                            case 7:
                                zifVarArr = (zif[]) ucf.k(parcel, readInt26, zif.CREATOR);
                                break;
                            default:
                                ucf.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        kyfVar = (kyf) ucf.g(parcel, readInt26, kyf.CREATOR);
                    }
                }
                ucf.m(parcel, z42);
                return new tvf(str57, str58, z43, i20, z44, str59, zifVarArr, str60, kyfVar);
            case 27:
                int z45 = ucf.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = ucf.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = ucf.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = ucf.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = ucf.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        ucf.y(parcel, readInt27);
                    } else {
                        j2 = ucf.w(parcel, readInt27);
                    }
                }
                ucf.m(parcel, z45);
                return new hyf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = ucf.z(parcel);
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
                            int x = ucf.x(parcel, readInt28);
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
                            bitmap = (Bitmap) ucf.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = ucf.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = ucf.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = ucf.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = ucf.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = ucf.u(parcel, readInt28);
                            break;
                        default:
                            ucf.y(parcel, readInt28);
                            break;
                    }
                }
                ucf.m(parcel, z46);
                return new tyf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = ucf.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = ucf.l(parcel, readInt29, tyf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = ucf.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) ucf.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        ucf.y(parcel, readInt29);
                    } else {
                        int x3 = ucf.x(parcel, readInt29);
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
                ucf.m(parcel, z47);
                return new vyf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new pff[i];
            case 1:
                return new d05[i];
            case 2:
                return new n60[i];
            case 3:
                return new rff[i];
            case 4:
                return new djf[i];
            case 5:
                return new gg0[i];
            case 6:
                return new zif[i];
            case 7:
                return new ve1[i];
            case 8:
                return new ay5[i];
            case 9:
                return new i7d[i];
            case 10:
                return new gpf[i];
            case 11:
                return new lpf[i];
            case 12:
                return new znf[i];
            case 13:
                return new dof[i];
            case 14:
                return new eof[i];
            case 15:
                return new c71[i];
            case 16:
                return new o06[i];
            case 17:
                return new isf[i];
            case 18:
                return new jsf[i];
            case 19:
                return new osf[i];
            case 20:
                return new tp6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new huf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new zvf[i];
            case 25:
                return new awf[i];
            case 26:
                return new tvf[i];
            case 27:
                return new hyf[i];
            case 28:
                return new tyf[i];
            default:
                return new vyf[i];
        }
    }
}
