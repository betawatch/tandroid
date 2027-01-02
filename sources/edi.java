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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class edi implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ edi(byte b) {
        this.a = b;
    }

    public static void a(pw4 pw4Var, Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        int i2 = pw4Var.a;
        c9i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = pw4Var.b;
        c9i.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = pw4Var.c;
        c9i.q(parcel, 3, 4);
        parcel.writeInt(i4);
        c9i.l(parcel, 4, pw4Var.d);
        c9i.f(parcel, 5, pw4Var.e);
        c9i.o(parcel, 6, pw4Var.f, i);
        c9i.b(parcel, 7, pw4Var.h);
        c9i.k(parcel, 8, pw4Var.n, i);
        c9i.o(parcel, 10, pw4Var.r, i);
        c9i.o(parcel, 11, pw4Var.s, i);
        boolean z = pw4Var.w;
        c9i.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = pw4Var.x;
        c9i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = pw4Var.y;
        c9i.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9i.l(parcel, 15, pw4Var.H);
        c9i.s(parcel, r);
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
                int z = z8i.z(parcel);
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
                            i = z8i.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = z8i.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = z8i.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = z8i.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = z8i.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = z8i.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = z8i.h(parcel, readInt);
                            break;
                        case '\t':
                            b = z8i.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = z8i.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = z8i.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = z8i.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = z8i.h(parcel, readInt);
                            break;
                        default:
                            z8i.y(parcel, readInt);
                            break;
                    }
                }
                z8i.m(parcel, z);
                return new p9i(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = z8i.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = pw4.I;
                a94[] a94VarArr = pw4.J;
                a94[] a94VarArr2 = a94VarArr;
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
                            i2 = z8i.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = z8i.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = z8i.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = z8i.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = z8i.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) z8i.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = z8i.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) z8i.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            z8i.y(parcel, readInt2);
                            break;
                        case '\n':
                            a94VarArr = (a94[]) z8i.k(parcel, readInt2, a94.CREATOR);
                            break;
                        case 11:
                            a94VarArr2 = (a94[]) z8i.k(parcel, readInt2, a94.CREATOR);
                            break;
                        case '\f':
                            z3 = z8i.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = z8i.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = z8i.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = z8i.h(parcel, readInt2);
                            break;
                    }
                }
                z8i.m(parcel, z2);
                return new pw4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, a94VarArr, a94VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = z8i.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = z8i.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = z8i.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = z8i.h(parcel, readInt3);
                    } else if (c != 5) {
                        z8i.y(parcel, readInt3);
                    } else {
                        str18 = z8i.h(parcel, readInt3);
                    }
                }
                z8i.m(parcel, z5);
                return new a70(str, bool, str17, str18);
            case 3:
                int z6 = z8i.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        z8i.y(parcel, readInt4);
                    } else {
                        i6 = z8i.u(parcel, readInt4);
                    }
                }
                z8i.m(parcel, z6);
                return new r9i(i6);
            case 4:
                int z7 = z8i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        z8i.y(parcel, readInt5);
                    } else {
                        bArr = z8i.b(parcel, readInt5);
                    }
                }
                z8i.m(parcel, z7);
                return new cdi(bArr);
            case 5:
                int z8 = z8i.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = z8i.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        z8i.y(parcel, readInt6);
                    } else {
                        str19 = z8i.h(parcel, readInt6);
                    }
                }
                z8i.m(parcel, z8);
                pg0 pg0Var = new pg0();
                pg0Var.a = str7;
                pg0Var.b = str19;
                return pg0Var;
            case 6:
                int z9 = z8i.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = z8i.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        z8i.y(parcel, readInt7);
                    } else {
                        bundle = z8i.a(parcel, readInt7);
                    }
                }
                z8i.m(parcel, z9);
                return new yci(i7, bundle);
            case 7:
                int z10 = z8i.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                o36 o36Var = null;
                fe1 fe1Var = null;
                ArrayList arrayList6 = null;
                d0i d0iVar = null;
                r9i r9iVar = null;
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
                            str20 = z8i.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = z8i.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = z8i.n(parcel, readInt8);
                            break;
                        case 5:
                            o36Var = (o36) z8i.g(parcel, readInt8, o36.CREATOR);
                            break;
                        case 6:
                            z12 = z8i.n(parcel, readInt8);
                            break;
                        case 7:
                            fe1Var = (fe1) z8i.g(parcel, readInt8, fe1.CREATOR);
                            break;
                        case '\b':
                            z13 = z8i.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = z8i.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = z8i.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = z8i.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = z8i.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = z8i.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = z8i.n(parcel, readInt8);
                            break;
                        case 15:
                            z8i.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = z8i.n(parcel, readInt8);
                            break;
                        case 17:
                            d0iVar = (d0i) z8i.g(parcel, readInt8, d0i.CREATOR);
                            break;
                        case 18:
                            r9iVar = (r9i) z8i.g(parcel, readInt8, r9i.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt8);
                            break;
                    }
                }
                z8i.m(parcel, z10);
                return new he1(str20, arrayList5, z11, o36Var, z12, fe1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, d0iVar, r9iVar);
            case 8:
                int z19 = z8i.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = z8i.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = z8i.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        z8i.y(parcel, readInt9);
                    } else {
                        i8 = z8i.u(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z19);
                vs5 vs5Var = new vs5();
                vs5Var.a = str6;
                vs5Var.b = str21;
                vs5Var.c = i8;
                return vs5Var;
            case 9:
                int z20 = z8i.z(parcel);
                String str22 = null;
                rye ryeVar = null;
                shf shfVar = null;
                shf shfVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = z8i.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = z8i.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        ryeVar = (rye) z8i.g(parcel, readInt10, rye.CREATOR);
                    } else if (c5 == 5) {
                        shfVar = (shf) z8i.g(parcel, readInt10, shf.CREATOR);
                    } else if (c5 != 6) {
                        z8i.y(parcel, readInt10);
                    } else {
                        shfVar2 = (shf) z8i.g(parcel, readInt10, shf.CREATOR);
                    }
                }
                z8i.m(parcel, z20);
                g2g g2gVar = new g2g();
                g2gVar.a = str5;
                g2gVar.b = str22;
                g2gVar.c = ryeVar;
                g2gVar.d = shfVar;
                g2gVar.e = shfVar2;
                return g2gVar;
            case 10:
                int z21 = z8i.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = z8i.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = z8i.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = z8i.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        z8i.y(parcel, readInt11);
                    } else {
                        i9 = z8i.u(parcel, readInt11);
                    }
                }
                z8i.m(parcel, z21);
                return new fji(f, i9, str4, str23);
            case 11:
                int z22 = z8i.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = z8i.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        z8i.y(parcel, readInt12);
                    } else {
                        i10 = z8i.u(parcel, readInt12);
                    }
                }
                z8i.m(parcel, z22);
                return new jji(f, i10);
            case 12:
                int z23 = z8i.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) z8i.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = z8i.l(parcel, readInt13, lui.CREATOR);
                    } else if (c8 != 3) {
                        z8i.y(parcel, readInt13);
                    } else {
                        strArr2 = z8i.i(parcel, readInt13);
                    }
                }
                z8i.m(parcel, z23);
                yhi yhiVar = new yhi();
                yhiVar.a = status;
                yhiVar.b = arrayList7;
                yhiVar.c = strArr2;
                return yhiVar;
            case 13:
                int z24 = z8i.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        z8i.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) z8i.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                z8i.m(parcel, z24);
                return new cii(pendingIntent);
            case 14:
                int z25 = z8i.z(parcel);
                String str24 = null;
                String str25 = null;
                bzh bzhVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                vpi vpiVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = z8i.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = z8i.h(parcel, readInt15);
                            break;
                        case 3:
                            bzhVar = (bzh) z8i.g(parcel, readInt15, bzh.CREATOR);
                            break;
                        case 4:
                            str26 = z8i.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = z8i.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = z8i.s(parcel, readInt15);
                            break;
                        case 7:
                            vpiVar = (vpi) z8i.g(parcel, readInt15, vpi.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt15);
                            break;
                    }
                }
                z8i.m(parcel, z25);
                return new dii(str24, str25, bzhVar, str26, str27, f2, vpiVar);
            case 15:
                try {
                    return v61.a(parcel.readInt());
                } catch (u61 e) {
                    o7f.i(e);
                    return null;
                }
            case 16:
                int z26 = z8i.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = z8i.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            z8i.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = z8i.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = z8i.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = z8i.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = z8i.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = z8i.h(parcel, readInt16);
                            break;
                    }
                }
                z8i.m(parcel, z26);
                bv5 bv5Var = new bv5();
                bv5Var.a = arrayList4;
                bv5Var.b = str28;
                bv5Var.c = str29;
                bv5Var.d = arrayList8;
                bv5Var.e = z27;
                bv5Var.f = str30;
                return bv5Var;
            case 17:
                int z28 = z8i.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = z8i.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = z8i.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) z8i.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        z8i.y(parcel, readInt17);
                    } else {
                        bArr2 = z8i.b(parcel, readInt17);
                    }
                }
                z8i.m(parcel, z28);
                fmi fmiVar = new fmi();
                fmiVar.a = strArr;
                fmiVar.b = iArr;
                fmiVar.c = remoteViews;
                fmiVar.d = bArr2;
                return fmiVar;
            case 18:
                int z29 = z8i.z(parcel);
                bzh bzhVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = z8i.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = z8i.l(parcel, readInt18, dii.CREATOR);
                    } else if (c10 != 3) {
                        z8i.y(parcel, readInt18);
                    } else {
                        bzhVar2 = (bzh) z8i.g(parcel, readInt18, bzh.CREATOR);
                    }
                }
                z8i.m(parcel, z29);
                return new gmi(i11, arrayList3, bzhVar2);
            case 19:
                int z30 = z8i.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = z8i.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = z8i.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = z8i.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        z8i.y(parcel, readInt19);
                    } else {
                        bArr5 = z8i.b(parcel, readInt19);
                    }
                }
                z8i.m(parcel, z30);
                return new lmi(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = z8i.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                rye ryeVar2 = null;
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
                ek6 ek6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    rye ryeVar3 = ryeVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = z8i.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = z8i.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = z8i.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = z8i.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = z8i.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = z8i.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = z8i.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = z8i.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = z8i.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = z8i.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = z8i.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = z8i.l(parcel, readInt20, g2g.CREATOR);
                            break;
                        case 14:
                            ryeVar2 = (rye) z8i.g(parcel, readInt20, rye.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = z8i.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = z8i.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = z8i.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = z8i.l(parcel, readInt20, j06.CREATOR);
                            break;
                        case 19:
                            z32 = z8i.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = z8i.l(parcel, readInt20, shf.CREATOR);
                            break;
                        case 21:
                            arrayList15 = z8i.l(parcel, readInt20, pse.CREATOR);
                            break;
                        case 22:
                            arrayList16 = z8i.l(parcel, readInt20, shf.CREATOR);
                            break;
                        case 23:
                            ek6Var = (ek6) z8i.g(parcel, readInt20, ek6.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt20);
                            break;
                    }
                    ryeVar2 = ryeVar3;
                }
                z8i.m(parcel, z31);
                gk6 gk6Var = new gk6();
                gk6Var.a = str3;
                gk6Var.b = str35;
                gk6Var.c = str36;
                gk6Var.d = str37;
                gk6Var.e = str38;
                gk6Var.f = str39;
                gk6Var.h = str33;
                gk6Var.n = str32;
                gk6Var.r = str31;
                gk6Var.s = str34;
                gk6Var.w = i12;
                gk6Var.x = arrayList9;
                gk6Var.y = ryeVar2;
                gk6Var.H = arrayList12;
                gk6Var.I = str40;
                gk6Var.J = str41;
                gk6Var.K = arrayList13;
                gk6Var.L = z32;
                gk6Var.M = arrayList14;
                gk6Var.N = arrayList15;
                gk6Var.O = arrayList16;
                gk6Var.P = ek6Var;
                return gk6Var;
            case 21:
                int z33 = z8i.z(parcel);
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
                zui zuiVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = z8i.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = z8i.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = z8i.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = z8i.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = z8i.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = z8i.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = z8i.l(parcel, readInt21, l6g.CREATOR);
                            break;
                        case '\t':
                            i15 = z8i.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = z8i.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = z8i.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = z8i.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = z8i.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = z8i.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = z8i.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = z8i.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = z8i.n(parcel, readInt21);
                            break;
                        case 18:
                            zuiVar = (zui) z8i.g(parcel, readInt21, zui.CREATOR);
                            break;
                        case 19:
                            num = z8i.v(parcel, readInt21);
                            break;
                        default:
                            z8i.y(parcel, readInt21);
                            break;
                    }
                }
                z8i.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, zuiVar, num);
            case 22:
                int z35 = z8i.z(parcel);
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
                            str51 = z8i.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = z8i.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = z8i.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = z8i.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = z8i.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = z8i.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = z8i.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = z8i.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = z8i.u(parcel, readInt22);
                            break;
                        default:
                            z8i.y(parcel, readInt22);
                            break;
                    }
                }
                z8i.m(parcel, z35);
                return new doi(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = z8i.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                lig ligVar = null;
                lig ligVar2 = null;
                gk6[] gk6VarArr = null;
                eu7[] eu7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                vs5[] vs5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = z8i.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = z8i.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = z8i.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = z8i.h(parcel, readInt23);
                            break;
                        case 6:
                            ligVar = (lig) z8i.g(parcel, readInt23, lig.CREATOR);
                            break;
                        case 7:
                            ligVar2 = (lig) z8i.g(parcel, readInt23, lig.CREATOR);
                            break;
                        case '\b':
                            gk6VarArr = (gk6[]) z8i.k(parcel, readInt23, gk6.CREATOR);
                            break;
                        case '\t':
                            eu7VarArr = (eu7[]) z8i.k(parcel, readInt23, eu7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) z8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) z8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            vs5VarArr = (vs5[]) z8i.k(parcel, readInt23, vs5.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt23);
                            break;
                    }
                }
                z8i.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = ligVar;
                maskedWallet.f = ligVar2;
                maskedWallet.h = gk6VarArr;
                maskedWallet.n = eu7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = vs5VarArr;
                return maskedWallet;
            case 24:
                int z39 = z8i.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = z8i.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        z8i.y(parcel, readInt24);
                    } else {
                        arrayList2 = z8i.j(parcel, readInt24);
                    }
                }
                z8i.m(parcel, z39);
                return new vpi(arrayList2, z40);
            case 25:
                int z41 = z8i.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        z8i.y(parcel, readInt25);
                    } else {
                        arrayList = z8i.l(parcel, readInt25, lmi.CREATOR);
                    }
                }
                z8i.m(parcel, z41);
                return new wpi(arrayList);
            case 26:
                int z42 = z8i.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                yci[] yciVarArr = null;
                String str60 = null;
                gsi gsiVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = z8i.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = z8i.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = z8i.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = z8i.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = z8i.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = z8i.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = z8i.h(parcel, readInt26);
                                break;
                            case 7:
                                yciVarArr = (yci[]) z8i.k(parcel, readInt26, yci.CREATOR);
                                break;
                            default:
                                z8i.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        gsiVar = (gsi) z8i.g(parcel, readInt26, gsi.CREATOR);
                    }
                }
                z8i.m(parcel, z42);
                return new ppi(str57, str58, z43, i20, z44, str59, yciVarArr, str60, gsiVar);
            case 27:
                int z45 = z8i.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = z8i.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = z8i.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = z8i.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = z8i.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        z8i.y(parcel, readInt27);
                    } else {
                        j2 = z8i.w(parcel, readInt27);
                    }
                }
                z8i.m(parcel, z45);
                return new dsi(i21, i22, i23, j2, i24);
            case 28:
                int z46 = z8i.z(parcel);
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
                            int x = z8i.x(parcel, readInt28);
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
                            bitmap = (Bitmap) z8i.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = z8i.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = z8i.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = z8i.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = z8i.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = z8i.u(parcel, readInt28);
                            break;
                        default:
                            z8i.y(parcel, readInt28);
                            break;
                    }
                }
                z8i.m(parcel, z46);
                return new psi(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = z8i.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = z8i.l(parcel, readInt29, psi.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = z8i.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) z8i.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        z8i.y(parcel, readInt29);
                    } else {
                        int x3 = z8i.x(parcel, readInt29);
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
                z8i.m(parcel, z47);
                return new rsi(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new p9i[i];
            case 1:
                return new pw4[i];
            case 2:
                return new a70[i];
            case 3:
                return new r9i[i];
            case 4:
                return new cdi[i];
            case 5:
                return new pg0[i];
            case 6:
                return new yci[i];
            case 7:
                return new he1[i];
            case 8:
                return new vs5[i];
            case 9:
                return new g2g[i];
            case 10:
                return new fji[i];
            case 11:
                return new jji[i];
            case 12:
                return new yhi[i];
            case 13:
                return new cii[i];
            case 14:
                return new dii[i];
            case 15:
                return new v61[i];
            case 16:
                return new bv5[i];
            case 17:
                return new fmi[i];
            case 18:
                return new gmi[i];
            case 19:
                return new lmi[i];
            case 20:
                return new gk6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new doi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new vpi[i];
            case 25:
                return new wpi[i];
            case 26:
                return new ppi[i];
            case 27:
                return new dsi[i];
            case 28:
                return new psi[i];
            default:
                return new rsi[i];
        }
    }
}
