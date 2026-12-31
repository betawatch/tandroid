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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kdi implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ kdi(byte b) {
        this.a = b;
    }

    public static void a(jy4 jy4Var, Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = jy4Var.a;
        o8i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = jy4Var.b;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = jy4Var.c;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(i4);
        o8i.l(parcel, 4, jy4Var.d);
        o8i.f(parcel, 5, jy4Var.e);
        o8i.o(parcel, 6, jy4Var.f, i);
        o8i.b(parcel, 7, jy4Var.h);
        o8i.k(parcel, 8, jy4Var.n, i);
        o8i.o(parcel, 10, jy4Var.r, i);
        o8i.o(parcel, 11, jy4Var.s, i);
        boolean z = jy4Var.w;
        o8i.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = jy4Var.x;
        o8i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = jy4Var.y;
        o8i.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o8i.l(parcel, 15, jy4Var.H);
        o8i.s(parcel, r);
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
                int z = n8i.z(parcel);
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
                            i = n8i.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = n8i.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = n8i.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = n8i.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = n8i.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = n8i.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = n8i.h(parcel, readInt);
                            break;
                        case '\t':
                            b = n8i.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = n8i.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = n8i.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = n8i.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = n8i.h(parcel, readInt);
                            break;
                        default:
                            n8i.y(parcel, readInt);
                            break;
                    }
                }
                n8i.m(parcel, z);
                return new v9i(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = n8i.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = jy4.I;
                sa4[] sa4VarArr = jy4.J;
                sa4[] sa4VarArr2 = sa4VarArr;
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
                            i2 = n8i.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = n8i.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = n8i.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = n8i.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = n8i.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) n8i.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = n8i.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) n8i.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            n8i.y(parcel, readInt2);
                            break;
                        case '\n':
                            sa4VarArr = (sa4[]) n8i.k(parcel, readInt2, sa4.CREATOR);
                            break;
                        case 11:
                            sa4VarArr2 = (sa4[]) n8i.k(parcel, readInt2, sa4.CREATOR);
                            break;
                        case '\f':
                            z3 = n8i.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = n8i.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = n8i.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = n8i.h(parcel, readInt2);
                            break;
                    }
                }
                n8i.m(parcel, z2);
                return new jy4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, sa4VarArr, sa4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = n8i.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = n8i.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = n8i.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = n8i.h(parcel, readInt3);
                    } else if (c != 5) {
                        n8i.y(parcel, readInt3);
                    } else {
                        str18 = n8i.h(parcel, readInt3);
                    }
                }
                n8i.m(parcel, z5);
                return new b70(str, bool, str17, str18);
            case 3:
                int z6 = n8i.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        n8i.y(parcel, readInt4);
                    } else {
                        i6 = n8i.u(parcel, readInt4);
                    }
                }
                n8i.m(parcel, z6);
                return new x9i(i6);
            case 4:
                int z7 = n8i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        n8i.y(parcel, readInt5);
                    } else {
                        bArr = n8i.b(parcel, readInt5);
                    }
                }
                n8i.m(parcel, z7);
                return new idi(bArr);
            case 5:
                int z8 = n8i.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = n8i.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        n8i.y(parcel, readInt6);
                    } else {
                        str19 = n8i.h(parcel, readInt6);
                    }
                }
                n8i.m(parcel, z8);
                qg0 qg0Var = new qg0();
                qg0Var.a = str7;
                qg0Var.b = str19;
                return qg0Var;
            case 6:
                int z9 = n8i.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = n8i.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        n8i.y(parcel, readInt7);
                    } else {
                        bundle = n8i.a(parcel, readInt7);
                    }
                }
                n8i.m(parcel, z9);
                return new edi(i7, bundle);
            case 7:
                int z10 = n8i.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                t56 t56Var = null;
                le1 le1Var = null;
                ArrayList arrayList6 = null;
                k0i k0iVar = null;
                x9i x9iVar = null;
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
                            str20 = n8i.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = n8i.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = n8i.n(parcel, readInt8);
                            break;
                        case 5:
                            t56Var = (t56) n8i.g(parcel, readInt8, t56.CREATOR);
                            break;
                        case 6:
                            z12 = n8i.n(parcel, readInt8);
                            break;
                        case 7:
                            le1Var = (le1) n8i.g(parcel, readInt8, le1.CREATOR);
                            break;
                        case '\b':
                            z13 = n8i.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = n8i.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = n8i.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = n8i.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = n8i.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = n8i.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = n8i.n(parcel, readInt8);
                            break;
                        case 15:
                            n8i.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = n8i.n(parcel, readInt8);
                            break;
                        case 17:
                            k0iVar = (k0i) n8i.g(parcel, readInt8, k0i.CREATOR);
                            break;
                        case 18:
                            x9iVar = (x9i) n8i.g(parcel, readInt8, x9i.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt8);
                            break;
                    }
                }
                n8i.m(parcel, z10);
                return new ne1(str20, arrayList5, z11, t56Var, z12, le1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, k0iVar, x9iVar);
            case 8:
                int z19 = n8i.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = n8i.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = n8i.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        n8i.y(parcel, readInt9);
                    } else {
                        i8 = n8i.u(parcel, readInt9);
                    }
                }
                n8i.m(parcel, z19);
                uu5 uu5Var = new uu5();
                uu5Var.a = str6;
                uu5Var.b = str21;
                uu5Var.c = i8;
                return uu5Var;
            case 9:
                int z20 = n8i.z(parcel);
                String str22 = null;
                nye nyeVar = null;
                thf thfVar = null;
                thf thfVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = n8i.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = n8i.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        nyeVar = (nye) n8i.g(parcel, readInt10, nye.CREATOR);
                    } else if (c5 == 5) {
                        thfVar = (thf) n8i.g(parcel, readInt10, thf.CREATOR);
                    } else if (c5 != 6) {
                        n8i.y(parcel, readInt10);
                    } else {
                        thfVar2 = (thf) n8i.g(parcel, readInt10, thf.CREATOR);
                    }
                }
                n8i.m(parcel, z20);
                k2g k2gVar = new k2g();
                k2gVar.a = str5;
                k2gVar.b = str22;
                k2gVar.c = nyeVar;
                k2gVar.d = thfVar;
                k2gVar.e = thfVar2;
                return k2gVar;
            case 10:
                int z21 = n8i.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = n8i.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = n8i.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = n8i.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        n8i.y(parcel, readInt11);
                    } else {
                        i9 = n8i.u(parcel, readInt11);
                    }
                }
                n8i.m(parcel, z21);
                return new lji(f, i9, str4, str23);
            case 11:
                int z22 = n8i.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = n8i.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        n8i.y(parcel, readInt12);
                    } else {
                        i10 = n8i.u(parcel, readInt12);
                    }
                }
                n8i.m(parcel, z22);
                return new qji(f, i10);
            case 12:
                int z23 = n8i.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) n8i.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = n8i.l(parcel, readInt13, sui.CREATOR);
                    } else if (c8 != 3) {
                        n8i.y(parcel, readInt13);
                    } else {
                        strArr2 = n8i.i(parcel, readInt13);
                    }
                }
                n8i.m(parcel, z23);
                eii eiiVar = new eii();
                eiiVar.a = status;
                eiiVar.b = arrayList7;
                eiiVar.c = strArr2;
                return eiiVar;
            case 13:
                int z24 = n8i.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        n8i.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) n8i.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                n8i.m(parcel, z24);
                return new iii(pendingIntent);
            case 14:
                int z25 = n8i.z(parcel);
                String str24 = null;
                String str25 = null;
                izh izhVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                cqi cqiVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = n8i.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = n8i.h(parcel, readInt15);
                            break;
                        case 3:
                            izhVar = (izh) n8i.g(parcel, readInt15, izh.CREATOR);
                            break;
                        case 4:
                            str26 = n8i.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = n8i.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = n8i.s(parcel, readInt15);
                            break;
                        case 7:
                            cqiVar = (cqi) n8i.g(parcel, readInt15, cqi.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt15);
                            break;
                    }
                }
                n8i.m(parcel, z25);
                return new jii(str24, str25, izhVar, str26, str27, f2, cqiVar);
            case 15:
                try {
                    return b71.a(parcel.readInt());
                } catch (a71 e) {
                    une.c(e);
                    return null;
                }
            case 16:
                int z26 = n8i.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = n8i.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            n8i.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = n8i.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = n8i.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = n8i.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = n8i.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = n8i.h(parcel, readInt16);
                            break;
                    }
                }
                n8i.m(parcel, z26);
                dx5 dx5Var = new dx5();
                dx5Var.a = arrayList4;
                dx5Var.b = str28;
                dx5Var.c = str29;
                dx5Var.d = arrayList8;
                dx5Var.e = z27;
                dx5Var.f = str30;
                return dx5Var;
            case 17:
                int z28 = n8i.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = n8i.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = n8i.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) n8i.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        n8i.y(parcel, readInt17);
                    } else {
                        bArr2 = n8i.b(parcel, readInt17);
                    }
                }
                n8i.m(parcel, z28);
                lmi lmiVar = new lmi();
                lmiVar.a = strArr;
                lmiVar.b = iArr;
                lmiVar.c = remoteViews;
                lmiVar.d = bArr2;
                return lmiVar;
            case 18:
                int z29 = n8i.z(parcel);
                izh izhVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = n8i.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = n8i.l(parcel, readInt18, jii.CREATOR);
                    } else if (c10 != 3) {
                        n8i.y(parcel, readInt18);
                    } else {
                        izhVar2 = (izh) n8i.g(parcel, readInt18, izh.CREATOR);
                    }
                }
                n8i.m(parcel, z29);
                return new mmi(i11, arrayList3, izhVar2);
            case 19:
                int z30 = n8i.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = n8i.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = n8i.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = n8i.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        n8i.y(parcel, readInt19);
                    } else {
                        bArr5 = n8i.b(parcel, readInt19);
                    }
                }
                n8i.m(parcel, z30);
                return new rmi(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = n8i.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                nye nyeVar2 = null;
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
                im6 im6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    nye nyeVar3 = nyeVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = n8i.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = n8i.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = n8i.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = n8i.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = n8i.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = n8i.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = n8i.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = n8i.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = n8i.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = n8i.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = n8i.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = n8i.l(parcel, readInt20, k2g.CREATOR);
                            break;
                        case 14:
                            nyeVar2 = (nye) n8i.g(parcel, readInt20, nye.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = n8i.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = n8i.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = n8i.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = n8i.l(parcel, readInt20, m26.CREATOR);
                            break;
                        case 19:
                            z32 = n8i.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = n8i.l(parcel, readInt20, thf.CREATOR);
                            break;
                        case 21:
                            arrayList15 = n8i.l(parcel, readInt20, kse.CREATOR);
                            break;
                        case 22:
                            arrayList16 = n8i.l(parcel, readInt20, thf.CREATOR);
                            break;
                        case 23:
                            im6Var = (im6) n8i.g(parcel, readInt20, im6.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt20);
                            break;
                    }
                    nyeVar2 = nyeVar3;
                }
                n8i.m(parcel, z31);
                km6 km6Var = new km6();
                km6Var.a = str3;
                km6Var.b = str35;
                km6Var.c = str36;
                km6Var.d = str37;
                km6Var.e = str38;
                km6Var.f = str39;
                km6Var.h = str33;
                km6Var.n = str32;
                km6Var.r = str31;
                km6Var.s = str34;
                km6Var.w = i12;
                km6Var.x = arrayList9;
                km6Var.y = nyeVar2;
                km6Var.H = arrayList12;
                km6Var.I = str40;
                km6Var.J = str41;
                km6Var.K = arrayList13;
                km6Var.L = z32;
                km6Var.M = arrayList14;
                km6Var.N = arrayList15;
                km6Var.O = arrayList16;
                km6Var.P = im6Var;
                return km6Var;
            case 21:
                int z33 = n8i.z(parcel);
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
                gvi gviVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = n8i.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = n8i.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = n8i.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = n8i.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = n8i.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = n8i.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = n8i.l(parcel, readInt21, p6g.CREATOR);
                            break;
                        case '\t':
                            i15 = n8i.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = n8i.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = n8i.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = n8i.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = n8i.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = n8i.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = n8i.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = n8i.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = n8i.n(parcel, readInt21);
                            break;
                        case 18:
                            gviVar = (gvi) n8i.g(parcel, readInt21, gvi.CREATOR);
                            break;
                        case 19:
                            num = n8i.v(parcel, readInt21);
                            break;
                        default:
                            n8i.y(parcel, readInt21);
                            break;
                    }
                }
                n8i.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, gviVar, num);
            case 22:
                int z35 = n8i.z(parcel);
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
                            str51 = n8i.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = n8i.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = n8i.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = n8i.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = n8i.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = n8i.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = n8i.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = n8i.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = n8i.u(parcel, readInt22);
                            break;
                        default:
                            n8i.y(parcel, readInt22);
                            break;
                    }
                }
                n8i.m(parcel, z35);
                return new koi(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = n8i.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                rig rigVar = null;
                rig rigVar2 = null;
                km6[] km6VarArr = null;
                uw7[] uw7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                uu5[] uu5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = n8i.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = n8i.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = n8i.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = n8i.h(parcel, readInt23);
                            break;
                        case 6:
                            rigVar = (rig) n8i.g(parcel, readInt23, rig.CREATOR);
                            break;
                        case 7:
                            rigVar2 = (rig) n8i.g(parcel, readInt23, rig.CREATOR);
                            break;
                        case '\b':
                            km6VarArr = (km6[]) n8i.k(parcel, readInt23, km6.CREATOR);
                            break;
                        case '\t':
                            uw7VarArr = (uw7[]) n8i.k(parcel, readInt23, uw7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) n8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) n8i.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            uu5VarArr = (uu5[]) n8i.k(parcel, readInt23, uu5.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt23);
                            break;
                    }
                }
                n8i.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = rigVar;
                maskedWallet.f = rigVar2;
                maskedWallet.h = km6VarArr;
                maskedWallet.n = uw7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = uu5VarArr;
                return maskedWallet;
            case 24:
                int z39 = n8i.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = n8i.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        n8i.y(parcel, readInt24);
                    } else {
                        arrayList2 = n8i.j(parcel, readInt24);
                    }
                }
                n8i.m(parcel, z39);
                return new cqi(arrayList2, z40);
            case 25:
                int z41 = n8i.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        n8i.y(parcel, readInt25);
                    } else {
                        arrayList = n8i.l(parcel, readInt25, rmi.CREATOR);
                    }
                }
                n8i.m(parcel, z41);
                return new dqi(arrayList);
            case 26:
                int z42 = n8i.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                edi[] ediVarArr = null;
                String str60 = null;
                nsi nsiVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = n8i.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = n8i.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = n8i.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = n8i.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = n8i.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = n8i.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = n8i.h(parcel, readInt26);
                                break;
                            case 7:
                                ediVarArr = (edi[]) n8i.k(parcel, readInt26, edi.CREATOR);
                                break;
                            default:
                                n8i.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        nsiVar = (nsi) n8i.g(parcel, readInt26, nsi.CREATOR);
                    }
                }
                n8i.m(parcel, z42);
                return new wpi(str57, str58, z43, i20, z44, str59, ediVarArr, str60, nsiVar);
            case 27:
                int z45 = n8i.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = n8i.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = n8i.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = n8i.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = n8i.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        n8i.y(parcel, readInt27);
                    } else {
                        j2 = n8i.w(parcel, readInt27);
                    }
                }
                n8i.m(parcel, z45);
                return new ksi(i21, i22, i23, j2, i24);
            case 28:
                int z46 = n8i.z(parcel);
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
                            int x = n8i.x(parcel, readInt28);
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
                            bitmap = (Bitmap) n8i.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = n8i.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = n8i.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = n8i.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = n8i.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = n8i.u(parcel, readInt28);
                            break;
                        default:
                            n8i.y(parcel, readInt28);
                            break;
                    }
                }
                n8i.m(parcel, z46);
                return new wsi(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = n8i.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = n8i.l(parcel, readInt29, wsi.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = n8i.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) n8i.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        n8i.y(parcel, readInt29);
                    } else {
                        int x3 = n8i.x(parcel, readInt29);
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
                n8i.m(parcel, z47);
                return new ysi(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v9i[i];
            case 1:
                return new jy4[i];
            case 2:
                return new b70[i];
            case 3:
                return new x9i[i];
            case 4:
                return new idi[i];
            case 5:
                return new qg0[i];
            case 6:
                return new edi[i];
            case 7:
                return new ne1[i];
            case 8:
                return new uu5[i];
            case 9:
                return new k2g[i];
            case 10:
                return new lji[i];
            case 11:
                return new qji[i];
            case 12:
                return new eii[i];
            case 13:
                return new iii[i];
            case 14:
                return new jii[i];
            case 15:
                return new b71[i];
            case 16:
                return new dx5[i];
            case 17:
                return new lmi[i];
            case 18:
                return new mmi[i];
            case 19:
                return new rmi[i];
            case 20:
                return new km6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new koi[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new cqi[i];
            case 25:
                return new dqi[i];
            case 26:
                return new wpi[i];
            case 27:
                return new ksi[i];
            case 28:
                return new wsi[i];
            default:
                return new ysi[i];
        }
    }
}
