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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gah implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ gah(byte b) {
        this.a = b;
    }

    public static void a(y45 y45Var, Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = y45Var.a;
        s4h.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = y45Var.b;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = y45Var.c;
        s4h.q(parcel, 3, 4);
        parcel.writeInt(i4);
        s4h.l(parcel, 4, y45Var.d);
        s4h.f(parcel, 5, y45Var.e);
        s4h.o(parcel, 6, y45Var.f, i);
        s4h.b(parcel, 7, y45Var.h);
        s4h.k(parcel, 8, y45Var.n, i);
        s4h.o(parcel, 10, y45Var.r, i);
        s4h.o(parcel, 11, y45Var.s, i);
        boolean z = y45Var.w;
        s4h.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = y45Var.x;
        s4h.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = y45Var.y;
        s4h.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        s4h.l(parcel, 15, y45Var.H);
        s4h.s(parcel, r);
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
                int z = r4h.z(parcel);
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
                            i = r4h.u(parcel, readInt);
                            break;
                        case 3:
                            str8 = r4h.h(parcel, readInt);
                            break;
                        case 4:
                            str9 = r4h.h(parcel, readInt);
                            break;
                        case 5:
                            str10 = r4h.h(parcel, readInt);
                            break;
                        case 6:
                            str11 = r4h.h(parcel, readInt);
                            break;
                        case 7:
                            str12 = r4h.h(parcel, readInt);
                            break;
                        case '\b':
                            str13 = r4h.h(parcel, readInt);
                            break;
                        case '\t':
                            b = r4h.p(parcel, readInt);
                            break;
                        case '\n':
                            b2 = r4h.p(parcel, readInt);
                            break;
                        case 11:
                            b3 = r4h.p(parcel, readInt);
                            break;
                        case '\f':
                            b4 = r4h.p(parcel, readInt);
                            break;
                        case '\r':
                            str14 = r4h.h(parcel, readInt);
                            break;
                        default:
                            r4h.y(parcel, readInt);
                            break;
                    }
                }
                r4h.m(parcel, z);
                return new r6h(i, str8, str9, str10, str11, str12, str13, b, b2, b3, b4, str14);
            case 1:
                int z2 = r4h.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = y45.I;
                hg4[] hg4VarArr = y45.J;
                hg4[] hg4VarArr2 = hg4VarArr;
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
                            i2 = r4h.u(parcel, readInt2);
                            break;
                        case 2:
                            i3 = r4h.u(parcel, readInt2);
                            break;
                        case 3:
                            i4 = r4h.u(parcel, readInt2);
                            break;
                        case 4:
                            str15 = r4h.h(parcel, readInt2);
                            break;
                        case 5:
                            iBinder = r4h.t(parcel, readInt2);
                            break;
                        case 6:
                            scopeArr = (Scope[]) r4h.k(parcel, readInt2, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = r4h.a(parcel, readInt2);
                            break;
                        case '\b':
                            account = (Account) r4h.g(parcel, readInt2, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            r4h.y(parcel, readInt2);
                            break;
                        case '\n':
                            hg4VarArr = (hg4[]) r4h.k(parcel, readInt2, hg4.CREATOR);
                            break;
                        case 11:
                            hg4VarArr2 = (hg4[]) r4h.k(parcel, readInt2, hg4.CREATOR);
                            break;
                        case '\f':
                            z3 = r4h.n(parcel, readInt2);
                            break;
                        case '\r':
                            i5 = r4h.u(parcel, readInt2);
                            break;
                        case 14:
                            z4 = r4h.n(parcel, readInt2);
                            break;
                        case 15:
                            str16 = r4h.h(parcel, readInt2);
                            break;
                    }
                }
                r4h.m(parcel, z2);
                return new y45(i2, i3, i4, str15, iBinder, scopeArr, bundle2, account, hg4VarArr, hg4VarArr2, z3, i5, z4, str16);
            case 2:
                int z5 = r4h.z(parcel);
                Boolean bool = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    char c = (char) readInt3;
                    if (c == 2) {
                        str = r4h.h(parcel, readInt3);
                    } else if (c == 3) {
                        bool = r4h.o(parcel, readInt3);
                    } else if (c == 4) {
                        str17 = r4h.h(parcel, readInt3);
                    } else if (c != 5) {
                        r4h.y(parcel, readInt3);
                    } else {
                        str18 = r4h.h(parcel, readInt3);
                    }
                }
                r4h.m(parcel, z5);
                return new w70(str, bool, str17, str18);
            case 3:
                int z6 = r4h.z(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 2) {
                        r4h.y(parcel, readInt4);
                    } else {
                        i6 = r4h.u(parcel, readInt4);
                    }
                }
                r4h.m(parcel, z6);
                return new t6h(i6);
            case 4:
                int z7 = r4h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        r4h.y(parcel, readInt5);
                    } else {
                        bArr = r4h.b(parcel, readInt5);
                    }
                }
                r4h.m(parcel, z7);
                return new eah(bArr);
            case 5:
                int z8 = r4h.z(parcel);
                String str19 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 2) {
                        str7 = r4h.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        r4h.y(parcel, readInt6);
                    } else {
                        str19 = r4h.h(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z8);
                ph0 ph0Var = new ph0();
                ph0Var.a = str7;
                ph0Var.b = str19;
                return ph0Var;
            case 6:
                int z9 = r4h.z(parcel);
                int i7 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        i7 = r4h.u(parcel, readInt7);
                    } else if (c3 != 2) {
                        r4h.y(parcel, readInt7);
                    } else {
                        bundle = r4h.a(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z9);
                return new aah(i7, bundle);
            case 7:
                int z10 = r4h.z(parcel);
                double d = 0.0d;
                String str20 = null;
                ArrayList arrayList5 = null;
                af6 af6Var = null;
                hg1 hg1Var = null;
                ArrayList arrayList6 = null;
                gxg gxgVar = null;
                t6h t6hVar = null;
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
                            str20 = r4h.h(parcel, readInt8);
                            break;
                        case 3:
                            arrayList5 = r4h.j(parcel, readInt8);
                            break;
                        case 4:
                            z11 = r4h.n(parcel, readInt8);
                            break;
                        case 5:
                            af6Var = (af6) r4h.g(parcel, readInt8, af6.CREATOR);
                            break;
                        case 6:
                            z12 = r4h.n(parcel, readInt8);
                            break;
                        case 7:
                            hg1Var = (hg1) r4h.g(parcel, readInt8, hg1.CREATOR);
                            break;
                        case '\b':
                            z13 = r4h.n(parcel, readInt8);
                            break;
                        case '\t':
                            d = r4h.q(parcel, readInt8);
                            break;
                        case '\n':
                            z14 = r4h.n(parcel, readInt8);
                            break;
                        case 11:
                            z15 = r4h.n(parcel, readInt8);
                            break;
                        case '\f':
                            z16 = r4h.n(parcel, readInt8);
                            break;
                        case '\r':
                            arrayList6 = r4h.j(parcel, readInt8);
                            break;
                        case 14:
                            z17 = r4h.n(parcel, readInt8);
                            break;
                        case 15:
                            r4h.u(parcel, readInt8);
                            break;
                        case 16:
                            z18 = r4h.n(parcel, readInt8);
                            break;
                        case 17:
                            gxgVar = (gxg) r4h.g(parcel, readInt8, gxg.CREATOR);
                            break;
                        case 18:
                            t6hVar = (t6h) r4h.g(parcel, readInt8, t6h.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt8);
                            break;
                    }
                }
                r4h.m(parcel, z10);
                return new jg1(str20, arrayList5, z11, af6Var, z12, hg1Var, z13, d, z14, z15, z16, arrayList6, z17, z18, gxgVar, t6hVar);
            case 8:
                int z19 = r4h.z(parcel);
                String str21 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c4 = (char) readInt9;
                    if (c4 == 2) {
                        str6 = r4h.h(parcel, readInt9);
                    } else if (c4 == 3) {
                        str21 = r4h.h(parcel, readInt9);
                    } else if (c4 != 4) {
                        r4h.y(parcel, readInt9);
                    } else {
                        i8 = r4h.u(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z19);
                p36 p36Var = new p36();
                p36Var.a = str6;
                p36Var.b = str21;
                p36Var.c = i8;
                return p36Var;
            case 9:
                int z20 = r4h.z(parcel);
                String str22 = null;
                bud budVar = null;
                tde tdeVar = null;
                tde tdeVar2 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    char c5 = (char) readInt10;
                    if (c5 == 2) {
                        str5 = r4h.h(parcel, readInt10);
                    } else if (c5 == 3) {
                        str22 = r4h.h(parcel, readInt10);
                    } else if (c5 == 4) {
                        budVar = (bud) r4h.g(parcel, readInt10, bud.CREATOR);
                    } else if (c5 == 5) {
                        tdeVar = (tde) r4h.g(parcel, readInt10, tde.CREATOR);
                    } else if (c5 != 6) {
                        r4h.y(parcel, readInt10);
                    } else {
                        tdeVar2 = (tde) r4h.g(parcel, readInt10, tde.CREATOR);
                    }
                }
                r4h.m(parcel, z20);
                sye syeVar = new sye();
                syeVar.a = str5;
                syeVar.b = str22;
                syeVar.c = budVar;
                syeVar.d = tdeVar;
                syeVar.e = tdeVar2;
                return syeVar;
            case 10:
                int z21 = r4h.z(parcel);
                String str23 = null;
                int i9 = 0;
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 1) {
                        str4 = r4h.h(parcel, readInt11);
                    } else if (c6 == 2) {
                        f = r4h.r(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = r4h.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        r4h.y(parcel, readInt11);
                    } else {
                        i9 = r4h.u(parcel, readInt11);
                    }
                }
                r4h.m(parcel, z21);
                return new igh(f, i9, str4, str23);
            case 11:
                int z22 = r4h.z(parcel);
                int i10 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 1) {
                        f = r4h.r(parcel, readInt12);
                    } else if (c7 != 2) {
                        r4h.y(parcel, readInt12);
                    } else {
                        i10 = r4h.u(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z22);
                return new ngh(f, i10);
            case 12:
                int z23 = r4h.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        status = (Status) r4h.g(parcel, readInt13, Status.CREATOR);
                    } else if (c8 == 2) {
                        arrayList7 = r4h.l(parcel, readInt13, rrh.CREATOR);
                    } else if (c8 != 3) {
                        r4h.y(parcel, readInt13);
                    } else {
                        strArr2 = r4h.i(parcel, readInt13);
                    }
                }
                r4h.m(parcel, z23);
                bfh bfhVar = new bfh();
                bfhVar.a = status;
                bfhVar.b = arrayList7;
                bfhVar.c = strArr2;
                return bfhVar;
            case 13:
                int z24 = r4h.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 1) {
                        r4h.y(parcel, readInt14);
                    } else {
                        pendingIntent = (PendingIntent) r4h.g(parcel, readInt14, PendingIntent.CREATOR);
                    }
                }
                r4h.m(parcel, z24);
                return new ffh(pendingIntent);
            case 14:
                int z25 = r4h.z(parcel);
                String str24 = null;
                String str25 = null;
                ewg ewgVar = null;
                String str26 = null;
                String str27 = null;
                Float f2 = null;
                anh anhVar = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 1:
                            str24 = r4h.h(parcel, readInt15);
                            break;
                        case 2:
                            str25 = r4h.h(parcel, readInt15);
                            break;
                        case 3:
                            ewgVar = (ewg) r4h.g(parcel, readInt15, ewg.CREATOR);
                            break;
                        case 4:
                            str26 = r4h.h(parcel, readInt15);
                            break;
                        case 5:
                            str27 = r4h.h(parcel, readInt15);
                            break;
                        case 6:
                            f2 = r4h.s(parcel, readInt15);
                            break;
                        case 7:
                            anhVar = (anh) r4h.g(parcel, readInt15, anh.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt15);
                            break;
                    }
                }
                r4h.m(parcel, z25);
                return new gfh(str24, str25, ewgVar, str26, str27, f2, anhVar);
            case 15:
                try {
                    return p81.a(parcel.readInt());
                } catch (o81 e) {
                    mvd.j(e);
                    return null;
                }
            case 16:
                int z26 = r4h.z(parcel);
                String str28 = null;
                String str29 = null;
                ArrayList arrayList8 = null;
                String str30 = null;
                boolean z27 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            arrayList4 = r4h.e(parcel, readInt16);
                            break;
                        case 3:
                        default:
                            r4h.y(parcel, readInt16);
                            break;
                        case 4:
                            str28 = r4h.h(parcel, readInt16);
                            break;
                        case 5:
                            str29 = r4h.h(parcel, readInt16);
                            break;
                        case 6:
                            arrayList8 = r4h.e(parcel, readInt16);
                            break;
                        case 7:
                            z27 = r4h.n(parcel, readInt16);
                            break;
                        case '\b':
                            str30 = r4h.h(parcel, readInt16);
                            break;
                    }
                }
                r4h.m(parcel, z26);
                e66 e66Var = new e66();
                e66Var.a = arrayList4;
                e66Var.b = str28;
                e66Var.c = str29;
                e66Var.d = arrayList8;
                e66Var.e = z27;
                e66Var.f = str30;
                return e66Var;
            case 17:
                int z28 = r4h.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c9 = (char) readInt17;
                    if (c9 == 1) {
                        strArr = r4h.i(parcel, readInt17);
                    } else if (c9 == 2) {
                        iArr = r4h.d(parcel, readInt17);
                    } else if (c9 == 3) {
                        remoteViews = (RemoteViews) r4h.g(parcel, readInt17, RemoteViews.CREATOR);
                    } else if (c9 != 4) {
                        r4h.y(parcel, readInt17);
                    } else {
                        bArr2 = r4h.b(parcel, readInt17);
                    }
                }
                r4h.m(parcel, z28);
                jjh jjhVar = new jjh();
                jjhVar.a = strArr;
                jjhVar.b = iArr;
                jjhVar.c = remoteViews;
                jjhVar.d = bArr2;
                return jjhVar;
            case 18:
                int z29 = r4h.z(parcel);
                ewg ewgVar2 = null;
                int i11 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    char c10 = (char) readInt18;
                    if (c10 == 1) {
                        i11 = r4h.u(parcel, readInt18);
                    } else if (c10 == 2) {
                        arrayList3 = r4h.l(parcel, readInt18, gfh.CREATOR);
                    } else if (c10 != 3) {
                        r4h.y(parcel, readInt18);
                    } else {
                        ewgVar2 = (ewg) r4h.g(parcel, readInt18, ewg.CREATOR);
                    }
                }
                r4h.m(parcel, z29);
                return new kjh(i11, arrayList3, ewgVar2);
            case 19:
                int z30 = r4h.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        j = r4h.w(parcel, readInt19);
                    } else if (c11 == 2) {
                        bArr3 = r4h.b(parcel, readInt19);
                    } else if (c11 == 3) {
                        bArr4 = r4h.b(parcel, readInt19);
                    } else if (c11 != 4) {
                        r4h.y(parcel, readInt19);
                    } else {
                        bArr5 = r4h.b(parcel, readInt19);
                    }
                }
                r4h.m(parcel, z30);
                return new pjh(j, bArr3, bArr4, bArr5);
            case 20:
                int z31 = r4h.z(parcel);
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = arrayList10;
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                bud budVar2 = null;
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
                kv6 kv6Var = null;
                int i12 = 0;
                boolean z32 = false;
                while (parcel.dataPosition() < z31) {
                    int readInt20 = parcel.readInt();
                    bud budVar3 = budVar2;
                    switch ((char) readInt20) {
                        case 2:
                            str3 = r4h.h(parcel, readInt20);
                            break;
                        case 3:
                            str35 = r4h.h(parcel, readInt20);
                            break;
                        case 4:
                            str36 = r4h.h(parcel, readInt20);
                            break;
                        case 5:
                            str37 = r4h.h(parcel, readInt20);
                            break;
                        case 6:
                            str38 = r4h.h(parcel, readInt20);
                            break;
                        case 7:
                            str39 = r4h.h(parcel, readInt20);
                            break;
                        case '\b':
                            str33 = r4h.h(parcel, readInt20);
                            break;
                        case '\t':
                            str32 = r4h.h(parcel, readInt20);
                            break;
                        case '\n':
                            str31 = r4h.h(parcel, readInt20);
                            break;
                        case 11:
                            str34 = r4h.h(parcel, readInt20);
                            break;
                        case '\f':
                            i12 = r4h.u(parcel, readInt20);
                            break;
                        case '\r':
                            arrayList9 = r4h.l(parcel, readInt20, sye.CREATOR);
                            break;
                        case 14:
                            budVar2 = (bud) r4h.g(parcel, readInt20, bud.CREATOR);
                            continue;
                        case 15:
                            arrayList12 = r4h.l(parcel, readInt20, LatLng.CREATOR);
                            break;
                        case 16:
                            str40 = r4h.h(parcel, readInt20);
                            break;
                        case 17:
                            str41 = r4h.h(parcel, readInt20);
                            break;
                        case 18:
                            arrayList13 = r4h.l(parcel, readInt20, sb6.CREATOR);
                            break;
                        case 19:
                            z32 = r4h.n(parcel, readInt20);
                            break;
                        case 20:
                            arrayList14 = r4h.l(parcel, readInt20, tde.CREATOR);
                            break;
                        case 21:
                            arrayList15 = r4h.l(parcel, readInt20, rnd.CREATOR);
                            break;
                        case 22:
                            arrayList16 = r4h.l(parcel, readInt20, tde.CREATOR);
                            break;
                        case 23:
                            kv6Var = (kv6) r4h.g(parcel, readInt20, kv6.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt20);
                            break;
                    }
                    budVar2 = budVar3;
                }
                r4h.m(parcel, z31);
                mv6 mv6Var = new mv6();
                mv6Var.a = str3;
                mv6Var.b = str35;
                mv6Var.c = str36;
                mv6Var.d = str37;
                mv6Var.e = str38;
                mv6Var.f = str39;
                mv6Var.h = str33;
                mv6Var.n = str32;
                mv6Var.r = str31;
                mv6Var.s = str34;
                mv6Var.w = i12;
                mv6Var.x = arrayList9;
                mv6Var.y = budVar2;
                mv6Var.H = arrayList12;
                mv6Var.I = str40;
                mv6Var.J = str41;
                mv6Var.K = arrayList13;
                mv6Var.L = z32;
                mv6Var.M = arrayList14;
                mv6Var.N = arrayList15;
                mv6Var.O = arrayList16;
                mv6Var.P = kv6Var;
                return mv6Var;
            case 21:
                int z33 = r4h.z(parcel);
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
                fsh fshVar = null;
                Integer num = null;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            str42 = r4h.h(parcel, readInt21);
                            break;
                        case 3:
                            str43 = r4h.h(parcel, readInt21);
                            break;
                        case 4:
                            str44 = r4h.h(parcel, readInt21);
                            break;
                        case 5:
                            str45 = r4h.h(parcel, readInt21);
                            break;
                        case 6:
                            str46 = r4h.h(parcel, readInt21);
                            break;
                        case 7:
                            i14 = r4h.u(parcel, readInt21);
                            break;
                        case '\b':
                            arrayList17 = r4h.l(parcel, readInt21, c3f.CREATOR);
                            break;
                        case '\t':
                            i15 = r4h.u(parcel, readInt21);
                            break;
                        case '\n':
                            i13 = r4h.u(parcel, readInt21);
                            break;
                        case 11:
                            str47 = r4h.h(parcel, readInt21);
                            break;
                        case '\f':
                            str48 = r4h.h(parcel, readInt21);
                            break;
                        case '\r':
                            i16 = r4h.u(parcel, readInt21);
                            break;
                        case 14:
                            str49 = r4h.h(parcel, readInt21);
                            break;
                        case 15:
                            bArr6 = r4h.b(parcel, readInt21);
                            break;
                        case 16:
                            str50 = r4h.h(parcel, readInt21);
                            break;
                        case 17:
                            z34 = r4h.n(parcel, readInt21);
                            break;
                        case 18:
                            fshVar = (fsh) r4h.g(parcel, readInt21, fsh.CREATOR);
                            break;
                        case 19:
                            num = r4h.v(parcel, readInt21);
                            break;
                        default:
                            r4h.y(parcel, readInt21);
                            break;
                    }
                }
                r4h.m(parcel, z33);
                return new CastDevice(str42, str43, str44, str45, str46, i14, arrayList17, i15, i13, str47, str48, i16, str49, bArr6, str50, z34, fshVar, num);
            case 22:
                int z35 = r4h.z(parcel);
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
                            str51 = r4h.h(parcel, readInt22);
                            break;
                        case 3:
                            i17 = r4h.u(parcel, readInt22);
                            break;
                        case 4:
                            i18 = r4h.u(parcel, readInt22);
                            break;
                        case 5:
                            str52 = r4h.h(parcel, readInt22);
                            break;
                        case 6:
                            str53 = r4h.h(parcel, readInt22);
                            break;
                        case 7:
                            z36 = r4h.n(parcel, readInt22);
                            break;
                        case '\b':
                            str54 = r4h.h(parcel, readInt22);
                            break;
                        case '\t':
                            z37 = r4h.n(parcel, readInt22);
                            break;
                        case '\n':
                            i19 = r4h.u(parcel, readInt22);
                            break;
                        default:
                            r4h.y(parcel, readInt22);
                            break;
                    }
                }
                r4h.m(parcel, z35);
                return new ilh(str51, i17, i18, str52, str53, z36, str54, z37, i19);
            case 23:
                int z38 = r4h.z(parcel);
                String str55 = null;
                String[] strArr3 = null;
                String str56 = null;
                mff mffVar = null;
                mff mffVar2 = null;
                mv6[] mv6VarArr = null;
                o68[] o68VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                p36[] p36VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt23 = parcel.readInt();
                    switch ((char) readInt23) {
                        case 2:
                            str2 = r4h.h(parcel, readInt23);
                            break;
                        case 3:
                            str55 = r4h.h(parcel, readInt23);
                            break;
                        case 4:
                            strArr3 = r4h.i(parcel, readInt23);
                            break;
                        case 5:
                            str56 = r4h.h(parcel, readInt23);
                            break;
                        case 6:
                            mffVar = (mff) r4h.g(parcel, readInt23, mff.CREATOR);
                            break;
                        case 7:
                            mffVar2 = (mff) r4h.g(parcel, readInt23, mff.CREATOR);
                            break;
                        case '\b':
                            mv6VarArr = (mv6[]) r4h.k(parcel, readInt23, mv6.CREATOR);
                            break;
                        case '\t':
                            o68VarArr = (o68[]) r4h.k(parcel, readInt23, o68.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) r4h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) r4h.g(parcel, readInt23, UserAddress.CREATOR);
                            break;
                        case '\f':
                            p36VarArr = (p36[]) r4h.k(parcel, readInt23, p36.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt23);
                            break;
                    }
                }
                r4h.m(parcel, z38);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str55;
                maskedWallet.c = strArr3;
                maskedWallet.d = str56;
                maskedWallet.e = mffVar;
                maskedWallet.f = mffVar2;
                maskedWallet.h = mv6VarArr;
                maskedWallet.n = o68VarArr;
                maskedWallet.r = userAddress;
                maskedWallet.s = userAddress2;
                maskedWallet.w = p36VarArr;
                return maskedWallet;
            case 24:
                int z39 = r4h.z(parcel);
                boolean z40 = false;
                while (parcel.dataPosition() < z39) {
                    int readInt24 = parcel.readInt();
                    char c12 = (char) readInt24;
                    if (c12 == 1) {
                        z40 = r4h.n(parcel, readInt24);
                    } else if (c12 != 2) {
                        r4h.y(parcel, readInt24);
                    } else {
                        arrayList2 = r4h.j(parcel, readInt24);
                    }
                }
                r4h.m(parcel, z39);
                return new anh(arrayList2, z40);
            case 25:
                int z41 = r4h.z(parcel);
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    if (((char) readInt25) != 1) {
                        r4h.y(parcel, readInt25);
                    } else {
                        arrayList = r4h.l(parcel, readInt25, pjh.CREATOR);
                    }
                }
                r4h.m(parcel, z41);
                return new bnh(arrayList);
            case 26:
                int z42 = r4h.z(parcel);
                int i20 = 1;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                aah[] aahVarArr = null;
                String str60 = null;
                mph mphVar = null;
                boolean z43 = false;
                boolean z44 = false;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c13 = (char) readInt26;
                    if (c13 == 11) {
                        str60 = r4h.h(parcel, readInt26);
                    } else if (c13 != '\f') {
                        switch (c13) {
                            case 1:
                                str57 = r4h.h(parcel, readInt26);
                                break;
                            case 2:
                                str58 = r4h.h(parcel, readInt26);
                                break;
                            case 3:
                                z43 = r4h.n(parcel, readInt26);
                                break;
                            case 4:
                                i20 = r4h.u(parcel, readInt26);
                                break;
                            case 5:
                                z44 = r4h.n(parcel, readInt26);
                                break;
                            case 6:
                                str59 = r4h.h(parcel, readInt26);
                                break;
                            case 7:
                                aahVarArr = (aah[]) r4h.k(parcel, readInt26, aah.CREATOR);
                                break;
                            default:
                                r4h.y(parcel, readInt26);
                                break;
                        }
                    } else {
                        mphVar = (mph) r4h.g(parcel, readInt26, mph.CREATOR);
                    }
                }
                r4h.m(parcel, z42);
                return new umh(str57, str58, z43, i20, z44, str59, aahVarArr, str60, mphVar);
            case 27:
                int z45 = r4h.z(parcel);
                long j2 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                while (parcel.dataPosition() < z45) {
                    int readInt27 = parcel.readInt();
                    char c14 = (char) readInt27;
                    if (c14 == 1) {
                        i21 = r4h.u(parcel, readInt27);
                    } else if (c14 == 2) {
                        i22 = r4h.u(parcel, readInt27);
                    } else if (c14 == 3) {
                        i23 = r4h.u(parcel, readInt27);
                    } else if (c14 == 4) {
                        i24 = r4h.u(parcel, readInt27);
                    } else if (c14 != 5) {
                        r4h.y(parcel, readInt27);
                    } else {
                        j2 = r4h.w(parcel, readInt27);
                    }
                }
                r4h.m(parcel, z45);
                return new jph(i21, i22, i23, j2, i24);
            case 28:
                int z46 = r4h.z(parcel);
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
                            int x = r4h.x(parcel, readInt28);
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
                            bitmap = (Bitmap) r4h.g(parcel, readInt28, Bitmap.CREATOR);
                            break;
                        case 3:
                            i25 = r4h.u(parcel, readInt28);
                            break;
                        case 4:
                            i26 = r4h.u(parcel, readInt28);
                            break;
                        case 5:
                            i27 = r4h.u(parcel, readInt28);
                            break;
                        case 6:
                            i28 = r4h.u(parcel, readInt28);
                            break;
                        case 7:
                            i29 = r4h.u(parcel, readInt28);
                            break;
                        default:
                            r4h.y(parcel, readInt28);
                            break;
                    }
                }
                r4h.m(parcel, z46);
                return new vph(fArr, bitmap, i25, i26, i27, i28, i29);
            default:
                int z47 = r4h.z(parcel);
                ArrayList arrayList18 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList19 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c15 = (char) readInt29;
                    if (c15 == 1) {
                        arrayList18 = r4h.l(parcel, readInt29, vph.CREATOR);
                    } else if (c15 == 2) {
                        int x2 = r4h.x(parcel, readInt29);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c15 == 3) {
                        bitmap2 = (Bitmap) r4h.g(parcel, readInt29, Bitmap.CREATOR);
                    } else if (c15 != 4) {
                        r4h.y(parcel, readInt29);
                    } else {
                        int x3 = r4h.x(parcel, readInt29);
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
                r4h.m(parcel, z47);
                return new xph(arrayList18, fArr2, bitmap2, arrayList19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new r6h[i];
            case 1:
                return new y45[i];
            case 2:
                return new w70[i];
            case 3:
                return new t6h[i];
            case 4:
                return new eah[i];
            case 5:
                return new ph0[i];
            case 6:
                return new aah[i];
            case 7:
                return new jg1[i];
            case 8:
                return new p36[i];
            case 9:
                return new sye[i];
            case 10:
                return new igh[i];
            case 11:
                return new ngh[i];
            case 12:
                return new bfh[i];
            case 13:
                return new ffh[i];
            case 14:
                return new gfh[i];
            case 15:
                return new p81[i];
            case 16:
                return new e66[i];
            case 17:
                return new jjh[i];
            case 18:
                return new kjh[i];
            case 19:
                return new pjh[i];
            case 20:
                return new mv6[i];
            case 21:
                return new CastDevice[i];
            case 22:
                return new ilh[i];
            case 23:
                return new MaskedWallet[i];
            case 24:
                return new anh[i];
            case 25:
                return new bnh[i];
            case 26:
                return new umh[i];
            case 27:
                return new jph[i];
            case 28:
                return new vph[i];
            default:
                return new xph[i];
        }
    }
}
