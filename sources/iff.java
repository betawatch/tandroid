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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class iff implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ iff(byte b) {
        this.a = b;
    }

    public static void a(uz4 uz4Var, Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = uz4Var.a;
        c9f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = uz4Var.b;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = uz4Var.c;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        c9f.l(parcel, 4, uz4Var.d);
        c9f.f(parcel, 5, uz4Var.e);
        c9f.o(parcel, 6, uz4Var.f, i);
        c9f.b(parcel, 7, uz4Var.h);
        c9f.k(parcel, 8, uz4Var.n, i);
        c9f.o(parcel, 10, uz4Var.r, i);
        c9f.o(parcel, 11, uz4Var.s, i);
        boolean z = uz4Var.w;
        c9f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = uz4Var.x;
        c9f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = uz4Var.y;
        c9f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        c9f.l(parcel, 15, uz4Var.E);
        c9f.s(parcel, r);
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
                int z = b9f.z(parcel);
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
                            i = b9f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = b9f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = b9f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = b9f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = b9f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = b9f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = b9f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = b9f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = b9f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = b9f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = b9f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = b9f.h(parcel, readInt);
                            break;
                        default:
                            b9f.y(parcel, readInt);
                            break;
                    }
                }
                b9f.m(parcel, z);
                return new sbf(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = b9f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = uz4.F;
                vb4[] vb4VarArr = uz4.G;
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
                            i2 = b9f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = b9f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = b9f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = b9f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = b9f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) b9f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = b9f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) b9f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            b9f.y(parcel, readInt2);
                            break;
                        case '\n':
                            vb4VarArr = (vb4[]) b9f.k(parcel, readInt2, vb4.CREATOR);
                            break;
                        case 11:
                            vb4VarArr2 = (vb4[]) b9f.k(parcel, readInt2, vb4.CREATOR);
                            break;
                        case '\f':
                            z3 = b9f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = b9f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = b9f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = b9f.h(parcel, readInt2);
                            break;
                    }
                }
                b9f.m(parcel, z2);
                return new uz4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, vb4VarArr, vb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = b9f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = b9f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = b9f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = b9f.h(parcel, readInt3);
                    } else if (c != 5) {
                        b9f.y(parcel, readInt3);
                    } else {
                        str18 = b9f.h(parcel, readInt3);
                    }
                }
                b9f.m(parcel, z5);
                return new n60(str, bool, str17, str18);
            case 3:
                int z6 = b9f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        b9f.y(parcel, readInt4);
                    } else {
                        i6 = b9f.u(parcel, readInt4);
                    }
                }
                b9f.m(parcel, z6);
                return new ubf(i6);
            case 4:
                int z7 = b9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        b9f.y(parcel, readInt5);
                    } else {
                        bArr = b9f.b(parcel, readInt5);
                    }
                }
                b9f.m(parcel, z7);
                return new gff(bArr);
            case 5:
                int z8 = b9f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = b9f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        b9f.y(parcel, readInt6);
                    } else {
                        str19 = b9f.h(parcel, readInt6);
                    }
                }
                b9f.m(parcel, z8);
                gg0 gg0Var = new gg0();
                gg0Var.a = str7;
                gg0Var.b = str19;
                return gg0Var;
            case 6:
                int z9 = b9f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = b9f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        b9f.y(parcel, readInt7);
                    } else {
                        bundle = b9f.a(parcel, readInt7);
                    }
                }
                b9f.m(parcel, z9);
                return new cff(i7, bundle);
            case 7:
                int z10 = b9f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                s86 s86Var = null;
                xe1 xe1Var = null;
                ArrayList arrayList6 = null;
                h2f h2fVar = null;
                ubf ubfVar = null;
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
                            str20 = b9f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = b9f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = b9f.n(parcel, readInt8);
                            break;
                        case 5:
                            s86Var = (s86) b9f.g(parcel, readInt8, s86.CREATOR);
                            break;
                        case 6:
                            z12 = b9f.n(parcel, readInt8);
                            break;
                        case 7:
                            xe1Var = (xe1) b9f.g(parcel, readInt8, xe1.CREATOR);
                            break;
                        case '\b':
                            z13 = b9f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = b9f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = b9f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = b9f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = b9f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = b9f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = b9f.n(parcel, readInt8);
                            break;
                        case 15:
                            b9f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = b9f.n(parcel, readInt8);
                            break;
                        case 17:
                            h2fVar = (h2f) b9f.g(parcel, readInt8, h2f.CREATOR);
                            break;
                        case 18:
                            ubfVar = (ubf) b9f.g(parcel, readInt8, ubf.CREATOR);
                            break;
                        default:
                            b9f.y(parcel, readInt8);
                            break;
                    }
                }
                b9f.m(parcel, z10);
                return new ze1(str20, arrayList5, z11, s86Var, z12, xe1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, h2fVar, ubfVar);
            case 8:
                int z19 = b9f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = b9f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = b9f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        b9f.y(parcel, readInt9);
                    } else {
                        i8 = b9f.u(parcel, readInt9);
                    }
                }
                b9f.m(parcel, z19);
                kx5 kx5Var = new kx5();
                kx5Var.a = str6;
                kx5Var.b = str21;
                kx5Var.c = i8;
                return kx5Var;
            case 9:
                int z20 = b9f.z(parcel);
                String str22 = null;
                p1c p1cVar = null;
                pkc pkcVar = null;
                pkc pkcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = b9f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = b9f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        p1cVar = (p1c) b9f.g(parcel, readInt10, p1c.CREATOR);
                    } else if (c5 == 5) {
                        pkcVar = (pkc) b9f.g(parcel, readInt10, pkc.CREATOR);
                    } else if (c5 != 6) {
                        b9f.y(parcel, readInt10);
                    } else {
                        pkcVar2 = (pkc) b9f.g(parcel, readInt10, pkc.CREATOR);
                    }
                }
                b9f.m(parcel, z20);
                o3d o3dVar = new o3d();
                o3dVar.a = str5;
                o3dVar.b = str22;
                o3dVar.c = p1cVar;
                o3dVar.d = pkcVar;
                o3dVar.e = pkcVar2;
                return o3dVar;
            case 10:
                int z21 = b9f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = b9f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = b9f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = b9f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        b9f.y(parcel, readInt11);
                    } else {
                        i9 = b9f.u(parcel, readInt11);
                    }
                }
                b9f.m(parcel, z21);
                return new jlf(f, i9, str4, str23);
            case 11:
                int z22 = b9f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = b9f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        b9f.y(parcel, readInt12);
                    } else {
                        i10 = b9f.u(parcel, readInt12);
                    }
                }
                b9f.m(parcel, z22);
                return new olf(f, i10);
            case 12:
                int z23 = b9f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) b9f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = b9f.l(parcel, readInt13, twf.CREATOR);
                    } else if (c8 != 3) {
                        b9f.y(parcel, readInt13);
                    } else {
                        strArr2 = b9f.i(parcel, readInt13);
                    }
                }
                b9f.m(parcel, z23);
                ckf ckfVar = new ckf();
                ckfVar.a = status;
                ckfVar.b = arrayList7;
                ckfVar.c = strArr2;
                return ckfVar;
            case 13:
                int z24 = b9f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        b9f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) b9f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                b9f.m(parcel, z24);
                return new gkf(pendingIntent);
            case 14:
                int z25 = b9f.z(parcel);
                String str24 = null;
                String str25 = null;
                f1f f1fVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                dsf dsfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = b9f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = b9f.h(parcel, readInt15);
                            break;
                        case 3:
                            f1fVar = (f1f) b9f.g(parcel, readInt15, f1f.CREATOR);
                            break;
                        case 4:
                            str26 = b9f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = b9f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = b9f.s(parcel, readInt15);
                            break;
                        case 7:
                            dsfVar = (dsf) b9f.g(parcel, readInt15, dsf.CREATOR);
                            break;
                        default:
                            b9f.y(parcel, readInt15);
                            break;
                    }
                }
                b9f.m(parcel, z25);
                return new hkf(str24, str25, f1fVar, str26, str27, f2, dsfVar);
            case 15:
                try {
                    return f71.a(parcel.readInt());
                } catch (e71 e) {
                    irb.c(e);
                    return null;
                }
            case 16:
                int z26 = b9f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = b9f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            b9f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = b9f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = b9f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = b9f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = b9f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = b9f.h(parcel, readInt16);
                            break;
                    }
                }
                b9f.m(parcel, z26);
                yz5 yz5Var = new yz5();
                yz5Var.a = arrayList4;
                yz5Var.b = str28;
                yz5Var.c = str29;
                yz5Var.d = arrayList8;
                yz5Var.e = z27;
                yz5Var.f = str30;
                return yz5Var;
            case 17:
                int z28 = b9f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = b9f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = b9f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) b9f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        b9f.y(parcel, readInt17);
                    } else {
                        bArr2 = b9f.b(parcel, readInt17);
                    }
                }
                b9f.m(parcel, z28);
                lof lofVar = new lof();
                lofVar.a = strArr;
                lofVar.b = iArr;
                lofVar.c = remoteViews;
                lofVar.d = bArr2;
                return lofVar;
            case 18:
                int z29 = b9f.z(parcel);
                f1f f1fVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = b9f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = b9f.l(parcel, readInt18, hkf.CREATOR);
                    } else if (c10 != 3) {
                        b9f.y(parcel, readInt18);
                    } else {
                        f1fVar2 = (f1f) b9f.g(parcel, readInt18, f1f.CREATOR);
                    }
                }
                b9f.m(parcel, z29);
                return new mof(i11, arrayList3, f1fVar2);
            case 19:
                int z30 = b9f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = b9f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = b9f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = b9f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        b9f.y(parcel, readInt19);
                    } else {
                        bArr5 = b9f.b(parcel, readInt19);
                    }
                }
                b9f.m(parcel, z30);
                return new rof(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = b9f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                p1c p1cVar2 = null;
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
                yo6 yo6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    p1c p1cVar3 = p1cVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = b9f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = b9f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = b9f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = b9f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = b9f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = b9f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = b9f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = b9f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = b9f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = b9f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = b9f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = b9f.l(parcel, readInt20, o3d.CREATOR);
                            break;
                        case 14:
                            p1cVar2 = (p1c) b9f.g(parcel, readInt20, p1c.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = b9f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = b9f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = b9f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = b9f.l(parcel, readInt20, k56.CREATOR);
                            break;
                        case 19:
                            z32 = b9f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = b9f.l(parcel, readInt20, pkc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = b9f.l(parcel, readInt20, ivb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = b9f.l(parcel, readInt20, pkc.CREATOR);
                            break;
                        case 23:
                            yo6Var = (yo6) b9f.g(parcel, readInt20, yo6.CREATOR);
                            break;
                        default:
                            b9f.y(parcel, readInt20);
                            break;
                    }
                    p1cVar2 = p1cVar3;
                }
                b9f.m(parcel, z31);
                ap6 ap6Var = new ap6();
                ap6Var.a = str3;
                ap6Var.b = str35;
                ap6Var.c = str36;
                ap6Var.d = str37;
                ap6Var.e = str38;
                ap6Var.f = str39;
                ap6Var.h = str33;
                ap6Var.n = str32;
                ap6Var.r = str31;
                ap6Var.s = str34;
                ap6Var.w = i12;
                ap6Var.x = arrayList9;
                ap6Var.y = p1cVar2;
                ap6Var.E = arrayList12;
                ap6Var.F = str40;
                ap6Var.G = str41;
                ap6Var.H = arrayList13;
                ap6Var.I = z32;
                ap6Var.J = arrayList14;
                ap6Var.K = arrayList15;
                ap6Var.L = arrayList16;
                ap6Var.M = yo6Var;
                return ap6Var;
            case 21:
                int z33 = b9f.z(parcel);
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
                hxf hxfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = b9f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = b9f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = b9f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = b9f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = b9f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = b9f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = b9f.l(parcel, readInt21, c8d.CREATOR);
                            break;
                        case '\t':
                            i15 = b9f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = b9f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = b9f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = b9f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = b9f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = b9f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = b9f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = b9f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = b9f.n(parcel, readInt21);
                            break;
                        case 18:
                            hxfVar = (hxf) b9f.g(parcel, readInt21, hxf.CREATOR);
                            break;
                        case 19:
                            num = b9f.v(parcel, readInt21);
                            break;
                        default:
                            b9f.y(parcel, readInt21);
                            break;
                    }
                }
                b9f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, hxfVar, num);
            case 22:
                int z35 = b9f.z(parcel);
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
                            str51 = b9f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = b9f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = b9f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = b9f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = b9f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = b9f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = b9f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = b9f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = b9f.u(parcel, readInt22);
                            break;
                        default:
                            b9f.y(parcel, readInt22);
                            break;
                    }
                }
                b9f.m(parcel, z35);
                return new lqf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = b9f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                fkd fkdVar = null;
                fkd fkdVar2 = null;
                ap6[] ap6VarArr = null;
                lz7[] lz7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                kx5[] kx5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = b9f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = b9f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = b9f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = b9f.h(parcel, readInt23);
                            break;
                        case 6:
                            fkdVar = (fkd) b9f.g(parcel, readInt23, fkd.CREATOR);
                            break;
                        case 7:
                            fkdVar2 = (fkd) b9f.g(parcel, readInt23, fkd.CREATOR);
                            break;
                        case '\b':
                            ap6VarArr = (ap6[]) b9f.k(parcel, readInt23, ap6.CREATOR);
                            break;
                        case '\t':
                            lz7VarArr = (lz7[]) b9f.k(parcel, readInt23, lz7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) b9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) b9f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            kx5VarArr = (kx5[]) b9f.k(parcel, readInt23, kx5.CREATOR);
                            break;
                        default:
                            b9f.y(parcel, readInt23);
                            break;
                    }
                }
                b9f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = fkdVar;
                maskedWallet.f = fkdVar2;
                maskedWallet.h = ap6VarArr;
                maskedWallet.n = lz7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = kx5VarArr;
                return maskedWallet;
            case 24:
                int z39 = b9f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = b9f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        b9f.y(parcel, readInt24);
                    } else {
                        arrayList2 = b9f.j(parcel, readInt24);
                    }
                }
                b9f.m(parcel, z39);
                return new dsf(arrayList2, z40);
            case 25:
                int z41 = b9f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        b9f.y(parcel, readInt25);
                    } else {
                        arrayList = b9f.l(parcel, readInt25, rof.CREATOR);
                    }
                }
                b9f.m(parcel, z41);
                return new esf(arrayList);
            case 26:
                int z42 = b9f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                cff[] cffVarArr = null;
                String str60 = null;
                ouf oufVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = b9f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = b9f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = b9f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = b9f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = b9f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = b9f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = b9f.h(parcel, readInt26);
                                break;
                            case 7:
                                cffVarArr = (cff[]) b9f.k(parcel, readInt26, cff.CREATOR);
                                break;
                            default:
                                b9f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        oufVar = (ouf) b9f.g(parcel, readInt26, ouf.CREATOR);
                    }
                }
                b9f.m(parcel, z42);
                return new xrf(str57, str58, z43, i20, z44, str59, cffVarArr, str60, oufVar);
            case 27:
                int z45 = b9f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = b9f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = b9f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = b9f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = b9f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        b9f.y(parcel, readInt27);
                    } else {
                        j2 = b9f.w(parcel, readInt27);
                    }
                }
                b9f.m(parcel, z45);
                return new luf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = b9f.z(parcel);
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
                            int x = b9f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) b9f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = b9f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = b9f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = b9f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = b9f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = b9f.u(parcel, readInt28);
                            break;
                        default:
                            b9f.y(parcel, readInt28);
                            break;
                    }
                }
                b9f.m(parcel, z46);
                return new xuf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = b9f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = b9f.l(parcel, readInt29, xuf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = b9f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) b9f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        b9f.y(parcel, readInt29);
                    } else {
                        int x3 = b9f.x(parcel, readInt29);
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
                b9f.m(parcel, z47);
                return new zuf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sbf[i];
            case 1:
                return new uz4[i];
            case 2:
                return new n60[i];
            case 3:
                return new ubf[i];
            case 4:
                return new gff[i];
            case 5:
                return new gg0[i];
            case 6:
                return new cff[i];
            case 7:
                return new ze1[i];
            case 8:
                return new kx5[i];
            case 9:
                return new o3d[i];
            case 10:
                return new jlf[i];
            case 11:
                return new olf[i];
            case 12:
                return new ckf[i];
            case 13:
                return new gkf[i];
            case 14:
                return new hkf[i];
            case 15:
                return new f71[i];
            case 16:
                return new yz5[i];
            case 17:
                return new lof[i];
            case 18:
                return new mof[i];
            case 19:
                return new rof[i];
            case 20:
                return new ap6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new lqf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new dsf[i];
            case 25:
                return new esf[i];
            case 26:
                return new xrf[i];
            case 27:
                return new luf[i];
            case 28:
                return new xuf[i];
            default:
                return new zuf[i];
        }
    }
}
