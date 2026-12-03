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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lbf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ lbf(byte b) {
        this.a = b;
    }

    public static void a(py4 py4Var, Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = py4Var.a;
        w4f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = py4Var.b;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = py4Var.c;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        w4f.l(parcel, 4, py4Var.d);
        w4f.f(parcel, 5, py4Var.e);
        w4f.o(parcel, 6, py4Var.f, i);
        w4f.b(parcel, 7, py4Var.h);
        w4f.k(parcel, 8, py4Var.n, i);
        w4f.o(parcel, 10, py4Var.r, i);
        w4f.o(parcel, 11, py4Var.s, i);
        boolean z = py4Var.w;
        w4f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = py4Var.x;
        w4f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = py4Var.y;
        w4f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        w4f.l(parcel, 15, py4Var.E);
        w4f.s(parcel, r);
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
                int z = v4f.z(parcel);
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
                            i = v4f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = v4f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = v4f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = v4f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = v4f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = v4f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = v4f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = v4f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = v4f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = v4f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = v4f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = v4f.h(parcel, readInt);
                            break;
                        default:
                            v4f.y(parcel, readInt);
                            break;
                    }
                }
                v4f.m(parcel, z);
                return new u7f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = v4f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = py4.F;
                bb4[] bb4VarArr = py4.G;
                bb4[] bb4VarArr2 = bb4VarArr;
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
                            i2 = v4f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = v4f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = v4f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = v4f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = v4f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) v4f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = v4f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) v4f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            v4f.y(parcel, readInt2);
                            break;
                        case '\n':
                            bb4VarArr = (bb4[]) v4f.k(parcel, readInt2, bb4.CREATOR);
                            break;
                        case 11:
                            bb4VarArr2 = (bb4[]) v4f.k(parcel, readInt2, bb4.CREATOR);
                            break;
                        case '\f':
                            z3 = v4f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = v4f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = v4f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = v4f.h(parcel, readInt2);
                            break;
                    }
                }
                v4f.m(parcel, z2);
                return new py4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, bb4VarArr, bb4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = v4f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = v4f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = v4f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = v4f.h(parcel, readInt3);
                    } else if (c != 5) {
                        v4f.y(parcel, readInt3);
                    } else {
                        str18 = v4f.h(parcel, readInt3);
                    }
                }
                v4f.m(parcel, z5);
                return new b60(str, bool, str17, str18);
            case 3:
                int z6 = v4f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        v4f.y(parcel, readInt4);
                    } else {
                        i6 = v4f.u(parcel, readInt4);
                    }
                }
                v4f.m(parcel, z6);
                return new w7f(i6);
            case 4:
                int z7 = v4f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        v4f.y(parcel, readInt5);
                    } else {
                        bArr = v4f.b(parcel, readInt5);
                    }
                }
                v4f.m(parcel, z7);
                return new jbf(bArr);
            case 5:
                int z8 = v4f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = v4f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        v4f.y(parcel, readInt6);
                    } else {
                        str19 = v4f.h(parcel, readInt6);
                    }
                }
                v4f.m(parcel, z8);
                uf0 uf0Var = new uf0();
                uf0Var.a = str7;
                uf0Var.b = str19;
                return uf0Var;
            case 6:
                int z9 = v4f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = v4f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        v4f.y(parcel, readInt7);
                    } else {
                        bundle = v4f.a(parcel, readInt7);
                    }
                }
                v4f.m(parcel, z9);
                return new fbf(i7, bundle);
            case 7:
                int z10 = v4f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                c66 c66Var = null;
                je1 je1Var = null;
                ArrayList arrayList6 = null;
                jye jyeVar = null;
                w7f w7fVar = null;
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
                            str20 = v4f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = v4f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = v4f.n(parcel, readInt8);
                            break;
                        case 5:
                            c66Var = (c66) v4f.g(parcel, readInt8, c66.CREATOR);
                            break;
                        case 6:
                            z12 = v4f.n(parcel, readInt8);
                            break;
                        case 7:
                            je1Var = (je1) v4f.g(parcel, readInt8, je1.CREATOR);
                            break;
                        case '\b':
                            z13 = v4f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = v4f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = v4f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = v4f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = v4f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = v4f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = v4f.n(parcel, readInt8);
                            break;
                        case 15:
                            v4f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = v4f.n(parcel, readInt8);
                            break;
                        case 17:
                            jyeVar = (jye) v4f.g(parcel, readInt8, jye.CREATOR);
                            break;
                        case 18:
                            w7fVar = (w7f) v4f.g(parcel, readInt8, w7f.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt8);
                            break;
                    }
                }
                v4f.m(parcel, z10);
                return new le1(str20, arrayList5, z11, c66Var, z12, je1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, jyeVar, w7fVar);
            case 8:
                int z19 = v4f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = v4f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = v4f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        v4f.y(parcel, readInt9);
                    } else {
                        i8 = v4f.u(parcel, readInt9);
                    }
                }
                v4f.m(parcel, z19);
                yu5 yu5Var = new yu5();
                yu5Var.a = str6;
                yu5Var.b = str21;
                yu5Var.c = i8;
                return yu5Var;
            case 9:
                int z20 = v4f.z(parcel);
                String str22 = null;
                mxb mxbVar = null;
                rgc rgcVar = null;
                rgc rgcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = v4f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = v4f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        mxbVar = (mxb) v4f.g(parcel, readInt10, mxb.CREATOR);
                    } else if (c5 == 5) {
                        rgcVar = (rgc) v4f.g(parcel, readInt10, rgc.CREATOR);
                    } else if (c5 != 6) {
                        v4f.y(parcel, readInt10);
                    } else {
                        rgcVar2 = (rgc) v4f.g(parcel, readInt10, rgc.CREATOR);
                    }
                }
                v4f.m(parcel, z20);
                ozc ozcVar = new ozc();
                ozcVar.a = str5;
                ozcVar.b = str22;
                ozcVar.c = mxbVar;
                ozcVar.d = rgcVar;
                ozcVar.e = rgcVar2;
                return ozcVar;
            case 10:
                int z21 = v4f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = v4f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = v4f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = v4f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        v4f.y(parcel, readInt11);
                    } else {
                        i9 = v4f.u(parcel, readInt11);
                    }
                }
                v4f.m(parcel, z21);
                return new mhf(f, i9, str4, str23);
            case 11:
                int z22 = v4f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = v4f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        v4f.y(parcel, readInt12);
                    } else {
                        i10 = v4f.u(parcel, readInt12);
                    }
                }
                v4f.m(parcel, z22);
                return new rhf(f, i10);
            case 12:
                int z23 = v4f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) v4f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = v4f.l(parcel, readInt13, vsf.CREATOR);
                    } else if (c8 != 3) {
                        v4f.y(parcel, readInt13);
                    } else {
                        strArr2 = v4f.i(parcel, readInt13);
                    }
                }
                v4f.m(parcel, z23);
                fgf fgfVar = new fgf();
                fgfVar.a = status;
                fgfVar.b = arrayList7;
                fgfVar.c = strArr2;
                return fgfVar;
            case 13:
                int z24 = v4f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        v4f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) v4f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                v4f.m(parcel, z24);
                return new jgf(pendingIntent);
            case 14:
                int z25 = v4f.z(parcel);
                String str24 = null;
                String str25 = null;
                hxe hxeVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                fof fofVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = v4f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = v4f.h(parcel, readInt15);
                            break;
                        case 3:
                            hxeVar = (hxe) v4f.g(parcel, readInt15, hxe.CREATOR);
                            break;
                        case 4:
                            str26 = v4f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = v4f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = v4f.s(parcel, readInt15);
                            break;
                        case 7:
                            fofVar = (fof) v4f.g(parcel, readInt15, fof.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt15);
                            break;
                    }
                }
                v4f.m(parcel, z25);
                return new kgf(str24, str25, hxeVar, str26, str27, f2, fofVar);
            case 15:
                try {
                    return r61.a(parcel.readInt());
                } catch (q61 e) {
                    knb.h(e);
                    return null;
                }
            case 16:
                int z26 = v4f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = v4f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            v4f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = v4f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = v4f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = v4f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = v4f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = v4f.h(parcel, readInt16);
                            break;
                    }
                }
                v4f.m(parcel, z26);
                lx5 lx5Var = new lx5();
                lx5Var.a = arrayList4;
                lx5Var.b = str28;
                lx5Var.c = str29;
                lx5Var.d = arrayList8;
                lx5Var.e = z27;
                lx5Var.f = str30;
                return lx5Var;
            case 17:
                int z28 = v4f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = v4f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = v4f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) v4f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        v4f.y(parcel, readInt17);
                    } else {
                        bArr2 = v4f.b(parcel, readInt17);
                    }
                }
                v4f.m(parcel, z28);
                okf okfVar = new okf();
                okfVar.a = strArr;
                okfVar.b = iArr;
                okfVar.c = remoteViews;
                okfVar.d = bArr2;
                return okfVar;
            case 18:
                int z29 = v4f.z(parcel);
                hxe hxeVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = v4f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = v4f.l(parcel, readInt18, kgf.CREATOR);
                    } else if (c10 != 3) {
                        v4f.y(parcel, readInt18);
                    } else {
                        hxeVar2 = (hxe) v4f.g(parcel, readInt18, hxe.CREATOR);
                    }
                }
                v4f.m(parcel, z29);
                return new pkf(i11, arrayList3, hxeVar2);
            case 19:
                int z30 = v4f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = v4f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = v4f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = v4f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        v4f.y(parcel, readInt19);
                    } else {
                        bArr5 = v4f.b(parcel, readInt19);
                    }
                }
                v4f.m(parcel, z30);
                return new ukf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = v4f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                mxb mxbVar2 = null;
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
                hm6 hm6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    mxb mxbVar3 = mxbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = v4f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = v4f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = v4f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = v4f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = v4f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = v4f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = v4f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = v4f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = v4f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = v4f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = v4f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = v4f.l(parcel, readInt20, ozc.CREATOR);
                            break;
                        case 14:
                            mxbVar2 = (mxb) v4f.g(parcel, readInt20, mxb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = v4f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = v4f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = v4f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = v4f.l(parcel, readInt20, w26.CREATOR);
                            break;
                        case 19:
                            z32 = v4f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = v4f.l(parcel, readInt20, rgc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = v4f.l(parcel, readInt20, jrb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = v4f.l(parcel, readInt20, rgc.CREATOR);
                            break;
                        case 23:
                            hm6Var = (hm6) v4f.g(parcel, readInt20, hm6.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt20);
                            break;
                    }
                    mxbVar2 = mxbVar3;
                }
                v4f.m(parcel, z31);
                jm6 jm6Var = new jm6();
                jm6Var.a = str3;
                jm6Var.b = str35;
                jm6Var.c = str36;
                jm6Var.d = str37;
                jm6Var.e = str38;
                jm6Var.f = str39;
                jm6Var.h = str33;
                jm6Var.n = str32;
                jm6Var.r = str31;
                jm6Var.s = str34;
                jm6Var.w = i12;
                jm6Var.x = arrayList9;
                jm6Var.y = mxbVar2;
                jm6Var.E = arrayList12;
                jm6Var.F = str40;
                jm6Var.G = str41;
                jm6Var.H = arrayList13;
                jm6Var.I = z32;
                jm6Var.J = arrayList14;
                jm6Var.K = arrayList15;
                jm6Var.L = arrayList16;
                jm6Var.M = hm6Var;
                return jm6Var;
            case 21:
                int z33 = v4f.z(parcel);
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
                jtf jtfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = v4f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = v4f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = v4f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = v4f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = v4f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = v4f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = v4f.l(parcel, readInt21, c4d.CREATOR);
                            break;
                        case '\t':
                            i15 = v4f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = v4f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = v4f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = v4f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = v4f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = v4f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = v4f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = v4f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = v4f.n(parcel, readInt21);
                            break;
                        case 18:
                            jtfVar = (jtf) v4f.g(parcel, readInt21, jtf.CREATOR);
                            break;
                        case 19:
                            num = v4f.v(parcel, readInt21);
                            break;
                        default:
                            v4f.y(parcel, readInt21);
                            break;
                    }
                }
                v4f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, jtfVar, num);
            case 22:
                int z35 = v4f.z(parcel);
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
                            str51 = v4f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = v4f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = v4f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = v4f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = v4f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = v4f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = v4f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = v4f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = v4f.u(parcel, readInt22);
                            break;
                        default:
                            v4f.y(parcel, readInt22);
                            break;
                    }
                }
                v4f.m(parcel, z35);
                return new nmf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = v4f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                ggd ggdVar = null;
                ggd ggdVar2 = null;
                jm6[] jm6VarArr = null;
                ew7[] ew7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                yu5[] yu5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = v4f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = v4f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = v4f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = v4f.h(parcel, readInt23);
                            break;
                        case 6:
                            ggdVar = (ggd) v4f.g(parcel, readInt23, ggd.CREATOR);
                            break;
                        case 7:
                            ggdVar2 = (ggd) v4f.g(parcel, readInt23, ggd.CREATOR);
                            break;
                        case '\b':
                            jm6VarArr = (jm6[]) v4f.k(parcel, readInt23, jm6.CREATOR);
                            break;
                        case '\t':
                            ew7VarArr = (ew7[]) v4f.k(parcel, readInt23, ew7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) v4f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) v4f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            yu5VarArr = (yu5[]) v4f.k(parcel, readInt23, yu5.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt23);
                            break;
                    }
                }
                v4f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = ggdVar;
                maskedWallet.f = ggdVar2;
                maskedWallet.h = jm6VarArr;
                maskedWallet.n = ew7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = yu5VarArr;
                return maskedWallet;
            case 24:
                int z39 = v4f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = v4f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        v4f.y(parcel, readInt24);
                    } else {
                        arrayList2 = v4f.j(parcel, readInt24);
                    }
                }
                v4f.m(parcel, z39);
                return new fof(arrayList2, z40);
            case 25:
                int z41 = v4f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        v4f.y(parcel, readInt25);
                    } else {
                        arrayList = v4f.l(parcel, readInt25, ukf.CREATOR);
                    }
                }
                v4f.m(parcel, z41);
                return new gof(arrayList);
            case 26:
                int z42 = v4f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                fbf[] fbfVarArr = null;
                String str60 = null;
                qqf qqfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = v4f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = v4f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = v4f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = v4f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = v4f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = v4f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = v4f.h(parcel, readInt26);
                                break;
                            case 7:
                                fbfVarArr = (fbf[]) v4f.k(parcel, readInt26, fbf.CREATOR);
                                break;
                            default:
                                v4f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        qqfVar = (qqf) v4f.g(parcel, readInt26, qqf.CREATOR);
                    }
                }
                v4f.m(parcel, z42);
                return new znf(str57, str58, z43, i20, z44, str59, fbfVarArr, str60, qqfVar);
            case 27:
                int z45 = v4f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = v4f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = v4f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = v4f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = v4f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        v4f.y(parcel, readInt27);
                    } else {
                        j2 = v4f.w(parcel, readInt27);
                    }
                }
                v4f.m(parcel, z45);
                return new nqf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = v4f.z(parcel);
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
                            int x = v4f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) v4f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = v4f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = v4f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = v4f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = v4f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = v4f.u(parcel, readInt28);
                            break;
                        default:
                            v4f.y(parcel, readInt28);
                            break;
                    }
                }
                v4f.m(parcel, z46);
                return new zqf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = v4f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = v4f.l(parcel, readInt29, zqf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = v4f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) v4f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        v4f.y(parcel, readInt29);
                    } else {
                        int x3 = v4f.x(parcel, readInt29);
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
                v4f.m(parcel, z47);
                return new brf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new u7f[i];
            case 1:
                return new py4[i];
            case 2:
                return new b60[i];
            case 3:
                return new w7f[i];
            case 4:
                return new jbf[i];
            case 5:
                return new uf0[i];
            case 6:
                return new fbf[i];
            case 7:
                return new le1[i];
            case 8:
                return new yu5[i];
            case 9:
                return new ozc[i];
            case 10:
                return new mhf[i];
            case 11:
                return new rhf[i];
            case 12:
                return new fgf[i];
            case 13:
                return new jgf[i];
            case 14:
                return new kgf[i];
            case 15:
                return new r61[i];
            case 16:
                return new lx5[i];
            case 17:
                return new okf[i];
            case 18:
                return new pkf[i];
            case 19:
                return new ukf[i];
            case 20:
                return new jm6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new nmf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new fof[i];
            case 25:
                return new gof[i];
            case 26:
                return new znf[i];
            case 27:
                return new nqf[i];
            case 28:
                return new zqf[i];
            default:
                return new brf[i];
        }
    }
}
