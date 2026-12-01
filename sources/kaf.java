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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class kaf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ kaf(byte b) {
        this.a = b;
    }

    public static void a(vx4 vx4Var, Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        int i2 = vx4Var.a;
        x3f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = vx4Var.b;
        x3f.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = vx4Var.c;
        x3f.q(parcel, 3, 4);
        parcel.writeInt(i4);
        x3f.l(parcel, 4, vx4Var.d);
        x3f.f(parcel, 5, vx4Var.e);
        x3f.o(parcel, 6, vx4Var.f, i);
        x3f.b(parcel, 7, vx4Var.h);
        x3f.k(parcel, 8, vx4Var.n, i);
        x3f.o(parcel, 10, vx4Var.r, i);
        x3f.o(parcel, 11, vx4Var.s, i);
        boolean z = vx4Var.w;
        x3f.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = vx4Var.x;
        x3f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = vx4Var.y;
        x3f.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        x3f.l(parcel, 15, vx4Var.E);
        x3f.s(parcel, r);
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
                int z = w3f.z(parcel);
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
                            i = w3f.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = w3f.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = w3f.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = w3f.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = w3f.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = w3f.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = w3f.h(parcel, readInt);
                            break;
                        case '\t':
                            b = w3f.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = w3f.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = w3f.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = w3f.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = w3f.h(parcel, readInt);
                            break;
                        default:
                            w3f.y(parcel, readInt);
                            break;
                    }
                }
                w3f.m(parcel, z);
                return new u6f(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = w3f.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = vx4.F;
                ha4[] ha4VarArr = vx4.G;
                ha4[] ha4VarArr2 = ha4VarArr;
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
                            i2 = w3f.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = w3f.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = w3f.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = w3f.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = w3f.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) w3f.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = w3f.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) w3f.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            w3f.y(parcel, readInt2);
                            break;
                        case '\n':
                            ha4VarArr = (ha4[]) w3f.k(parcel, readInt2, ha4.CREATOR);
                            break;
                        case 11:
                            ha4VarArr2 = (ha4[]) w3f.k(parcel, readInt2, ha4.CREATOR);
                            break;
                        case '\f':
                            z3 = w3f.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = w3f.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = w3f.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = w3f.h(parcel, readInt2);
                            break;
                    }
                }
                w3f.m(parcel, z2);
                return new vx4(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, ha4VarArr, ha4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = w3f.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = w3f.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = w3f.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = w3f.h(parcel, readInt3);
                    } else if (c != 5) {
                        w3f.y(parcel, readInt3);
                    } else {
                        str18 = w3f.h(parcel, readInt3);
                    }
                }
                w3f.m(parcel, z5);
                return new o50(str, bool, str17, str18);
            case 3:
                int z6 = w3f.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        w3f.y(parcel, readInt4);
                    } else {
                        i6 = w3f.u(parcel, readInt4);
                    }
                }
                w3f.m(parcel, z6);
                return new w6f(i6);
            case 4:
                int z7 = w3f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        w3f.y(parcel, readInt5);
                    } else {
                        bArr = w3f.b(parcel, readInt5);
                    }
                }
                w3f.m(parcel, z7);
                return new iaf(bArr);
            case 5:
                int z8 = w3f.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = w3f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        w3f.y(parcel, readInt6);
                    } else {
                        str19 = w3f.h(parcel, readInt6);
                    }
                }
                w3f.m(parcel, z8);
                hf0 hf0Var = new hf0();
                hf0Var.a = str7;
                hf0Var.b = str19;
                return hf0Var;
            case 6:
                int z9 = w3f.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = w3f.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        w3f.y(parcel, readInt7);
                    } else {
                        bundle = w3f.a(parcel, readInt7);
                    }
                }
                w3f.m(parcel, z9);
                return new eaf(i7, bundle);
            case 7:
                int z10 = w3f.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                i56 i56Var = null;
                xd1 xd1Var = null;
                ArrayList arrayList6 = null;
                kxe kxeVar = null;
                w6f w6fVar = null;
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
                            str20 = w3f.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = w3f.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = w3f.n(parcel, readInt8);
                            break;
                        case 5:
                            i56Var = (i56) w3f.g(parcel, readInt8, i56.CREATOR);
                            break;
                        case 6:
                            z12 = w3f.n(parcel, readInt8);
                            break;
                        case 7:
                            xd1Var = (xd1) w3f.g(parcel, readInt8, xd1.CREATOR);
                            break;
                        case '\b':
                            z13 = w3f.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = w3f.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = w3f.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = w3f.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = w3f.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = w3f.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = w3f.n(parcel, readInt8);
                            break;
                        case 15:
                            w3f.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = w3f.n(parcel, readInt8);
                            break;
                        case 17:
                            kxeVar = (kxe) w3f.g(parcel, readInt8, kxe.CREATOR);
                            break;
                        case 18:
                            w6fVar = (w6f) w3f.g(parcel, readInt8, w6f.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt8);
                            break;
                    }
                }
                w3f.m(parcel, z10);
                return new zd1(str20, arrayList5, z11, i56Var, z12, xd1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, kxeVar, w6fVar);
            case 8:
                int z19 = w3f.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = w3f.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = w3f.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        w3f.y(parcel, readInt9);
                    } else {
                        i8 = w3f.u(parcel, readInt9);
                    }
                }
                w3f.m(parcel, z19);
                eu5 eu5Var = new eu5();
                eu5Var.a = str6;
                eu5Var.b = str21;
                eu5Var.c = i8;
                return eu5Var;
            case 9:
                int z20 = w3f.z(parcel);
                String str22 = null;
                rwb rwbVar = null;
                ufc ufcVar = null;
                ufc ufcVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = w3f.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = w3f.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        rwbVar = (rwb) w3f.g(parcel, readInt10, rwb.CREATOR);
                    } else if (c5 == 5) {
                        ufcVar = (ufc) w3f.g(parcel, readInt10, ufc.CREATOR);
                    } else if (c5 != 6) {
                        w3f.y(parcel, readInt10);
                    } else {
                        ufcVar2 = (ufc) w3f.g(parcel, readInt10, ufc.CREATOR);
                    }
                }
                w3f.m(parcel, z20);
                syc sycVar = new syc();
                sycVar.a = str5;
                sycVar.b = str22;
                sycVar.c = rwbVar;
                sycVar.d = ufcVar;
                sycVar.e = ufcVar2;
                return sycVar;
            case 10:
                int z21 = w3f.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = w3f.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = w3f.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = w3f.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        w3f.y(parcel, readInt11);
                    } else {
                        i9 = w3f.u(parcel, readInt11);
                    }
                }
                w3f.m(parcel, z21);
                return new lgf(f, i9, str4, str23);
            case 11:
                int z22 = w3f.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = w3f.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        w3f.y(parcel, readInt12);
                    } else {
                        i10 = w3f.u(parcel, readInt12);
                    }
                }
                w3f.m(parcel, z22);
                return new qgf(f, i10);
            case 12:
                int z23 = w3f.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) w3f.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = w3f.l(parcel, readInt13, urf.CREATOR);
                    } else if (c8 != 3) {
                        w3f.y(parcel, readInt13);
                    } else {
                        strArr2 = w3f.i(parcel, readInt13);
                    }
                }
                w3f.m(parcel, z23);
                eff effVar = new eff();
                effVar.a = status;
                effVar.b = arrayList7;
                effVar.c = strArr2;
                return effVar;
            case 13:
                int z24 = w3f.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        w3f.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) w3f.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                w3f.m(parcel, z24);
                return new iff(pendingIntent);
            case 14:
                int z25 = w3f.z(parcel);
                String str24 = null;
                String str25 = null;
                iwe iweVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                enf enfVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = w3f.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = w3f.h(parcel, readInt15);
                            break;
                        case 3:
                            iweVar = (iwe) w3f.g(parcel, readInt15, iwe.CREATOR);
                            break;
                        case 4:
                            str26 = w3f.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = w3f.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = w3f.s(parcel, readInt15);
                            break;
                        case 7:
                            enfVar = (enf) w3f.g(parcel, readInt15, enf.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt15);
                            break;
                    }
                }
                w3f.m(parcel, z25);
                return new jff(str24, str25, iweVar, str26, str27, f2, enfVar);
            case 15:
                try {
                    return f61.a(parcel.readInt());
                } catch (e61 e) {
                    qmb.h(e);
                    return null;
                }
            case 16:
                int z26 = w3f.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = w3f.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            w3f.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = w3f.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = w3f.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = w3f.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = w3f.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = w3f.h(parcel, readInt16);
                            break;
                    }
                }
                w3f.m(parcel, z26);
                rw5 rw5Var = new rw5();
                rw5Var.a = arrayList4;
                rw5Var.b = str28;
                rw5Var.c = str29;
                rw5Var.d = arrayList8;
                rw5Var.e = z27;
                rw5Var.f = str30;
                return rw5Var;
            case 17:
                int z28 = w3f.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = w3f.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = w3f.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) w3f.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        w3f.y(parcel, readInt17);
                    } else {
                        bArr2 = w3f.b(parcel, readInt17);
                    }
                }
                w3f.m(parcel, z28);
                njf njfVar = new njf();
                njfVar.a = strArr;
                njfVar.b = iArr;
                njfVar.c = remoteViews;
                njfVar.d = bArr2;
                return njfVar;
            case 18:
                int z29 = w3f.z(parcel);
                iwe iweVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = w3f.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = w3f.l(parcel, readInt18, jff.CREATOR);
                    } else if (c10 != 3) {
                        w3f.y(parcel, readInt18);
                    } else {
                        iweVar2 = (iwe) w3f.g(parcel, readInt18, iwe.CREATOR);
                    }
                }
                w3f.m(parcel, z29);
                return new ojf(i11, arrayList3, iweVar2);
            case 19:
                int z30 = w3f.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = w3f.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = w3f.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = w3f.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        w3f.y(parcel, readInt19);
                    } else {
                        bArr5 = w3f.b(parcel, readInt19);
                    }
                }
                w3f.m(parcel, z30);
                return new tjf(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = w3f.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                rwb rwbVar2 = null;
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
                nl6 nl6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    rwb rwbVar3 = rwbVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = w3f.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = w3f.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = w3f.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = w3f.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = w3f.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = w3f.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = w3f.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = w3f.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = w3f.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = w3f.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = w3f.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = w3f.l(parcel, readInt20, syc.CREATOR);
                            break;
                        case 14:
                            rwbVar2 = (rwb) w3f.g(parcel, readInt20, rwb.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = w3f.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = w3f.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = w3f.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = w3f.l(parcel, readInt20, c26.CREATOR);
                            break;
                        case 19:
                            z32 = w3f.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = w3f.l(parcel, readInt20, ufc.CREATOR);
                            break;
                        case 21:
                            arrayList15 = w3f.l(parcel, readInt20, oqb.CREATOR);
                            break;
                        case 22:
                            arrayList16 = w3f.l(parcel, readInt20, ufc.CREATOR);
                            break;
                        case 23:
                            nl6Var = (nl6) w3f.g(parcel, readInt20, nl6.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt20);
                            break;
                    }
                    rwbVar2 = rwbVar3;
                }
                w3f.m(parcel, z31);
                pl6 pl6Var = new pl6();
                pl6Var.a = str3;
                pl6Var.b = str35;
                pl6Var.c = str36;
                pl6Var.d = str37;
                pl6Var.e = str38;
                pl6Var.f = str39;
                pl6Var.h = str33;
                pl6Var.n = str32;
                pl6Var.r = str31;
                pl6Var.s = str34;
                pl6Var.w = i12;
                pl6Var.x = arrayList9;
                pl6Var.y = rwbVar2;
                pl6Var.E = arrayList12;
                pl6Var.F = str40;
                pl6Var.G = str41;
                pl6Var.H = arrayList13;
                pl6Var.I = z32;
                pl6Var.J = arrayList14;
                pl6Var.K = arrayList15;
                pl6Var.L = arrayList16;
                pl6Var.M = nl6Var;
                return pl6Var;
            case 21:
                int z33 = w3f.z(parcel);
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
                isf isfVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = w3f.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = w3f.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = w3f.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = w3f.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = w3f.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = w3f.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = w3f.l(parcel, readInt21, c3d.CREATOR);
                            break;
                        case '\t':
                            i15 = w3f.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = w3f.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = w3f.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = w3f.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = w3f.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = w3f.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = w3f.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = w3f.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = w3f.n(parcel, readInt21);
                            break;
                        case 18:
                            isfVar = (isf) w3f.g(parcel, readInt21, isf.CREATOR);
                            break;
                        case 19:
                            num = w3f.v(parcel, readInt21);
                            break;
                        default:
                            w3f.y(parcel, readInt21);
                            break;
                    }
                }
                w3f.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, isfVar, num);
            case 22:
                int z35 = w3f.z(parcel);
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
                            str51 = w3f.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = w3f.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = w3f.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = w3f.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = w3f.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = w3f.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = w3f.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = w3f.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = w3f.u(parcel, readInt22);
                            break;
                        default:
                            w3f.y(parcel, readInt22);
                            break;
                    }
                }
                w3f.m(parcel, z35);
                return new mlf(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = w3f.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                gfd gfdVar = null;
                gfd gfdVar2 = null;
                pl6[] pl6VarArr = null;
                nv7[] nv7VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                eu5[] eu5VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = w3f.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = w3f.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = w3f.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = w3f.h(parcel, readInt23);
                            break;
                        case 6:
                            gfdVar = (gfd) w3f.g(parcel, readInt23, gfd.CREATOR);
                            break;
                        case 7:
                            gfdVar2 = (gfd) w3f.g(parcel, readInt23, gfd.CREATOR);
                            break;
                        case '\b':
                            pl6VarArr = (pl6[]) w3f.k(parcel, readInt23, pl6.CREATOR);
                            break;
                        case '\t':
                            nv7VarArr = (nv7[]) w3f.k(parcel, readInt23, nv7.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) w3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) w3f.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            eu5VarArr = (eu5[]) w3f.k(parcel, readInt23, eu5.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt23);
                            break;
                    }
                }
                w3f.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = gfdVar;
                maskedWallet.f = gfdVar2;
                maskedWallet.h = pl6VarArr;
                maskedWallet.n = nv7VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = eu5VarArr;
                return maskedWallet;
            case 24:
                int z39 = w3f.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = w3f.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        w3f.y(parcel, readInt24);
                    } else {
                        arrayList2 = w3f.j(parcel, readInt24);
                    }
                }
                w3f.m(parcel, z39);
                return new enf(arrayList2, z40);
            case 25:
                int z41 = w3f.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        w3f.y(parcel, readInt25);
                    } else {
                        arrayList = w3f.l(parcel, readInt25, tjf.CREATOR);
                    }
                }
                w3f.m(parcel, z41);
                return new fnf(arrayList);
            case 26:
                int z42 = w3f.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                eaf[] eafVarArr = null;
                String str60 = null;
                ppf ppfVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = w3f.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = w3f.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = w3f.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = w3f.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = w3f.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = w3f.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = w3f.h(parcel, readInt26);
                                break;
                            case 7:
                                eafVarArr = (eaf[]) w3f.k(parcel, readInt26, eaf.CREATOR);
                                break;
                            default:
                                w3f.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        ppfVar = (ppf) w3f.g(parcel, readInt26, ppf.CREATOR);
                    }
                }
                w3f.m(parcel, z42);
                return new ymf(str57, str58, z43, i20, z44, str59, eafVarArr, str60, ppfVar);
            case 27:
                int z45 = w3f.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = w3f.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = w3f.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = w3f.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = w3f.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        w3f.y(parcel, readInt27);
                    } else {
                        j2 = w3f.w(parcel, readInt27);
                    }
                }
                w3f.m(parcel, z45);
                return new mpf(i21, i22, i23, j2, i24);
            case 28:
                int z46 = w3f.z(parcel);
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
                            int x = w3f.x(parcel, readInt28);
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
                            bitmap = (Bitmap) w3f.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = w3f.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = w3f.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = w3f.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = w3f.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = w3f.u(parcel, readInt28);
                            break;
                        default:
                            w3f.y(parcel, readInt28);
                            break;
                    }
                }
                w3f.m(parcel, z46);
                return new ypf(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = w3f.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = w3f.l(parcel, readInt29, ypf.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = w3f.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) w3f.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        w3f.y(parcel, readInt29);
                    } else {
                        int x3 = w3f.x(parcel, readInt29);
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
                w3f.m(parcel, z47);
                return new aqf(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new u6f[i];
            case 1:
                return new vx4[i];
            case 2:
                return new o50[i];
            case 3:
                return new w6f[i];
            case 4:
                return new iaf[i];
            case 5:
                return new hf0[i];
            case 6:
                return new eaf[i];
            case 7:
                return new zd1[i];
            case 8:
                return new eu5[i];
            case 9:
                return new syc[i];
            case 10:
                return new lgf[i];
            case 11:
                return new qgf[i];
            case 12:
                return new eff[i];
            case 13:
                return new iff[i];
            case 14:
                return new jff[i];
            case 15:
                return new f61[i];
            case 16:
                return new rw5[i];
            case 17:
                return new njf[i];
            case 18:
                return new ojf[i];
            case 19:
                return new tjf[i];
            case 20:
                return new pl6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new mlf[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new enf[i];
            case 25:
                return new fnf[i];
            case 26:
                return new ymf[i];
            case 27:
                return new mpf[i];
            case 28:
                return new ypf[i];
            default:
                return new aqf[i];
        }
    }
}
