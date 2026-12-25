// default package

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jwd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jwd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i7 = 0;
        String[] strArr = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ArrayList arrayList = null;
        byte[][] bArr = null;
        String str6 = null;
        String str7 = null;
        Bundle bundle = null;
        String str8 = null;
        xt xtVar = null;
        fg1 fg1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = llf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = llf.u(parcel, readInt);
                    } else if (c != 3) {
                        llf.y(parcel, readInt);
                    } else {
                        strArr = llf.i(parcel, readInt);
                    }
                }
                llf.m(parcel, z7);
                ih0 ih0Var = new ih0();
                ih0Var.a = i;
                ih0Var.b = strArr;
                return ih0Var;
            case 1:
                int z8 = llf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        llf.y(parcel, readInt2);
                    } else {
                        intent = (Intent) llf.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                llf.m(parcel, z8);
                return new ko2(intent);
            case 2:
                int z9 = llf.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = llf.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = llf.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) llf.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = llf.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        llf.y(parcel, readInt3);
                    } else {
                        num = llf.v(parcel, readInt3);
                    }
                }
                llf.m(parcel, z9);
                return new tx2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = llf.z(parcel);
                xq6 xq6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) llf.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        llf.y(parcel, readInt4);
                    } else {
                        xq6Var = (xq6) llf.g(parcel, readInt4, xq6.CREATOR);
                    }
                }
                llf.m(parcel, z10);
                return new wq6(status, xq6Var);
            case 4:
                int z11 = llf.z(parcel);
                eg1 eg1Var = null;
                UserAddress userAddress = null;
                xi8 xi8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = llf.h(parcel, readInt5);
                            break;
                        case 2:
                            eg1Var = (eg1) llf.g(parcel, readInt5, eg1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) llf.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            xi8Var = (xi8) llf.g(parcel, readInt5, xi8.CREATOR);
                            break;
                        case 5:
                            str11 = llf.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = llf.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = llf.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = llf.a(parcel, readInt5);
                            break;
                        default:
                            llf.y(parcel, readInt5);
                            break;
                    }
                }
                llf.m(parcel, z11);
                qh8 qh8Var = new qh8();
                qh8Var.a = str9;
                qh8Var.b = eg1Var;
                qh8Var.c = userAddress;
                qh8Var.d = xi8Var;
                qh8Var.e = str11;
                qh8Var.f = bundle2;
                qh8Var.h = str12;
                qh8Var.n = bundle3;
                return qh8Var;
            case 5:
                int z12 = llf.z(parcel);
                long j2 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                int i36 = 0;
                boolean z13 = false;
                boolean z14 = false;
                ArrayList arrayList2 = null;
                int[] iArr = null;
                String str13 = null;
                IBinder iBinder = null;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            arrayList2 = llf.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = llf.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = llf.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = llf.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = llf.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = llf.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = llf.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = llf.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = llf.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = llf.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = llf.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = llf.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = llf.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = llf.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = llf.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = llf.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = llf.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = llf.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = llf.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = llf.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = llf.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = llf.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = llf.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = llf.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = llf.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = llf.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = llf.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = llf.u(parcel, readInt6);
                            break;
                        case v28.S /* 30 */:
                            i34 = llf.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = llf.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = llf.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = llf.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = llf.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = llf.n(parcel, readInt6);
                            break;
                        default:
                            llf.y(parcel, readInt6);
                            break;
                    }
                }
                llf.m(parcel, z12);
                return new b48(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = llf.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = llf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = llf.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        llf.y(parcel, readInt7);
                    } else {
                        z17 = llf.n(parcel, readInt7);
                    }
                }
                llf.m(parcel, z15);
                return new e9g(i7, z16, z17);
            case 7:
                int z18 = llf.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        llf.y(parcel, readInt8);
                    } else {
                        z6 = llf.n(parcel, readInt8);
                    }
                }
                llf.m(parcel, z18);
                return new z8g(z6);
            case 8:
                int z19 = llf.z(parcel);
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            z20 = llf.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = llf.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = llf.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = llf.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = llf.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = llf.n(parcel, readInt9);
                            break;
                        default:
                            llf.y(parcel, readInt9);
                            break;
                    }
                }
                llf.m(parcel, z19);
                return new xq6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = llf.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                y1b y1bVar = null;
                ArrayList arrayList3 = null;
                yi8 yi8Var = null;
                bmc bmcVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = llf.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = llf.n(parcel, readInt10);
                            break;
                        case 3:
                            fg1Var = (fg1) llf.g(parcel, readInt10, fg1.CREATOR);
                            break;
                        case 4:
                            z28 = llf.n(parcel, readInt10);
                            break;
                        case 5:
                            y1bVar = (y1b) llf.g(parcel, readInt10, y1b.CREATOR);
                            break;
                        case 6:
                            arrayList3 = llf.e(parcel, readInt10);
                            break;
                        case 7:
                            yi8Var = (yi8) llf.g(parcel, readInt10, yi8.CREATOR);
                            break;
                        case '\b':
                            bmcVar = (bmc) llf.g(parcel, readInt10, bmc.CREATOR);
                            break;
                        case '\t':
                            z = llf.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = llf.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = llf.a(parcel, readInt10);
                            break;
                        default:
                            llf.y(parcel, readInt10);
                            break;
                    }
                }
                llf.m(parcel, z26);
                rh8 rh8Var = new rh8();
                rh8Var.a = z5;
                rh8Var.b = z27;
                rh8Var.c = fg1Var;
                rh8Var.d = z28;
                rh8Var.e = y1bVar;
                rh8Var.f = arrayList3;
                rh8Var.h = yi8Var;
                rh8Var.n = bmcVar;
                rh8Var.r = z;
                rh8Var.s = str14;
                rh8Var.w = bundle4;
                return rh8Var;
            case 10:
                int z29 = llf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                m1e m1eVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = llf.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = llf.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = llf.u(parcel, readInt11);
                            break;
                        case 5:
                            xtVar = (xt) llf.g(parcel, readInt11, xt.CREATOR);
                            break;
                        case 6:
                            i38 = llf.u(parcel, readInt11);
                            break;
                        case 7:
                            m1eVar = (m1e) llf.g(parcel, readInt11, m1e.CREATOR);
                            break;
                        case '\b':
                            d2 = llf.q(parcel, readInt11);
                            break;
                        default:
                            llf.y(parcel, readInt11);
                            break;
                    }
                }
                llf.m(parcel, z29);
                bxd bxdVar = new bxd();
                bxdVar.a = d;
                bxdVar.b = z4;
                bxdVar.c = i37;
                bxdVar.d = xtVar;
                bxdVar.e = i38;
                bxdVar.f = m1eVar;
                bxdVar.h = d2;
                return bxdVar;
            case 11:
                int z30 = llf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        llf.y(parcel, readInt12);
                    } else {
                        j = llf.w(parcel, readInt12);
                    }
                }
                llf.m(parcel, z30);
                return new cxd(j);
            case 12:
                int z31 = llf.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = llf.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = llf.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = llf.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        llf.y(parcel, readInt13);
                    } else {
                        j4 = llf.w(parcel, readInt13);
                    }
                }
                llf.m(parcel, z31);
                return new kxd(i39, i40, j3, j4);
            case 13:
                int z32 = llf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = llf.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        llf.y(parcel, readInt14);
                    } else {
                        str8 = llf.h(parcel, readInt14);
                    }
                }
                llf.m(parcel, z32);
                xi8 xi8Var2 = new xi8();
                xi8Var2.a = i6;
                xi8Var2.b = str8;
                return xi8Var2;
            case 14:
                int z33 = llf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        llf.y(parcel, readInt15);
                    } else {
                        z3 = llf.n(parcel, readInt15);
                    }
                }
                llf.m(parcel, z33);
                return new nxd(z3);
            case 15:
                int z34 = llf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = llf.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        llf.y(parcel, readInt16);
                    } else {
                        bundle = llf.a(parcel, readInt16);
                    }
                }
                llf.m(parcel, z34);
                yi8 yi8Var2 = new yi8();
                yi8Var2.a = i5;
                yi8Var2.b = bundle;
                return yi8Var2;
            case 16:
                int z35 = llf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        llf.y(parcel, readInt17);
                    } else {
                        z2 = llf.n(parcel, readInt17);
                    }
                }
                llf.m(parcel, z35);
                return new zc5(z2);
            case 17:
                int z36 = llf.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = llf.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = llf.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = llf.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = llf.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        llf.y(parcel, readInt18);
                    } else {
                        i43 = llf.u(parcel, readInt18);
                    }
                }
                llf.m(parcel, z36);
                return new n3a(i41, i42, i43, z37, z38);
            case 18:
                int z39 = llf.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        llf.y(parcel, readInt19);
                    } else {
                        str7 = llf.h(parcel, readInt19);
                    }
                }
                llf.m(parcel, z39);
                return new eyd(str7);
            case 19:
                int z40 = llf.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = llf.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = llf.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = llf.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        llf.y(parcel, readInt20);
                    } else {
                        i4 = llf.u(parcel, readInt20);
                    }
                }
                llf.m(parcel, z40);
                return new pyd(bArr2 == null ? null : v1f.o(bArr2.length, bArr2), bArr3 == null ? null : v1f.o(bArr3.length, bArr3), bArr4 != null ? v1f.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = llf.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = llf.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = llf.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = llf.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        llf.y(parcel, readInt21);
                    } else {
                        i44 = llf.u(parcel, readInt21);
                    }
                }
                llf.m(parcel, z41);
                return new xyd(i3, i44, str6, str15);
            case 21:
                int z42 = llf.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        llf.y(parcel, readInt22);
                    } else {
                        bArr = llf.c(parcel, readInt22);
                    }
                }
                llf.m(parcel, z42);
                return new izd(bArr);
            case 22:
                int z43 = llf.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        llf.y(parcel, readInt23);
                    } else {
                        arrayList = llf.j(parcel, readInt23);
                    }
                }
                llf.m(parcel, z43);
                y1b y1bVar2 = new y1b();
                y1bVar2.a = arrayList;
                return y1bVar2;
            case 23:
                int z44 = llf.z(parcel);
                re9 re9Var = null;
                ue9 ue9Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                y70 y70Var = null;
                Integer num2 = null;
                qdc qdcVar = null;
                String str16 = null;
                r70 r70Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            re9Var = (re9) llf.g(parcel, readInt24, re9.CREATOR);
                            break;
                        case 3:
                            ue9Var = (ue9) llf.g(parcel, readInt24, ue9.CREATOR);
                            break;
                        case 4:
                            bArr5 = llf.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = llf.l(parcel, readInt24, qe9.CREATOR);
                            break;
                        case 6:
                            int x = llf.x(parcel, readInt24);
                            if (x != 0) {
                                llf.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = llf.l(parcel, readInt24, pe9.CREATOR);
                            break;
                        case '\b':
                            y70Var = (y70) llf.g(parcel, readInt24, y70.CREATOR);
                            break;
                        case '\t':
                            num2 = llf.v(parcel, readInt24);
                            break;
                        case '\n':
                            qdcVar = (qdc) llf.g(parcel, readInt24, qdc.CREATOR);
                            break;
                        case 11:
                            str16 = llf.h(parcel, readInt24);
                            break;
                        case '\f':
                            r70Var = (r70) llf.g(parcel, readInt24, r70.CREATOR);
                            break;
                        case '\r':
                            str17 = llf.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) llf.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt24);
                            break;
                    }
                }
                llf.m(parcel, z44);
                return new oe9(re9Var, ue9Var, bArr5, arrayList4, d3, arrayList5, y70Var, num2, qdcVar, str16, r70Var, str17, resultReceiver);
            case 24:
                int z45 = llf.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                v70 v70Var = null;
                u70 u70Var = null;
                w70 w70Var = null;
                s70 s70Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = llf.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = llf.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = llf.b(parcel, readInt25);
                            break;
                        case 4:
                            v70Var = (v70) llf.g(parcel, readInt25, v70.CREATOR);
                            break;
                        case 5:
                            u70Var = (u70) llf.g(parcel, readInt25, u70.CREATOR);
                            break;
                        case 6:
                            w70Var = (w70) llf.g(parcel, readInt25, w70.CREATOR);
                            break;
                        case 7:
                            s70Var = (s70) llf.g(parcel, readInt25, s70.CREATOR);
                            break;
                        case '\b':
                            str20 = llf.h(parcel, readInt25);
                            break;
                        case '\t':
                            llf.h(parcel, readInt25);
                            break;
                        default:
                            llf.y(parcel, readInt25);
                            break;
                    }
                }
                llf.m(parcel, z45);
                return new me9(str18, str19, bArr6, v70Var, u70Var, w70Var, s70Var, str20);
            case 25:
                int z46 = llf.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = llf.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = llf.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        llf.y(parcel, readInt26);
                    } else {
                        str21 = llf.h(parcel, readInt26);
                    }
                }
                llf.m(parcel, z46);
                bmc bmcVar2 = new bmc();
                bmcVar2.a = i2;
                bmcVar2.b = str5;
                bmcVar2.c = str21;
                return bmcVar2;
            case 26:
                int z47 = llf.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = llf.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        llf.y(parcel, readInt27);
                    } else {
                        arrayList6 = llf.l(parcel, readInt27, f0f.CREATOR);
                    }
                }
                llf.m(parcel, z47);
                return new b0e(str4, arrayList6);
            case 27:
                int z48 = llf.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = llf.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = llf.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        llf.y(parcel, readInt28);
                    } else {
                        arrayList7 = llf.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                llf.m(parcel, z48);
                return new pe9(str3, bArr7, arrayList7);
            case 28:
                int z49 = llf.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = llf.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        llf.y(parcel, readInt29);
                    } else {
                        num3 = llf.v(parcel, readInt29);
                    }
                }
                llf.m(parcel, z49);
                return new qe9(str2, num3.intValue());
            default:
                int z50 = llf.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = llf.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = llf.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        llf.y(parcel, readInt30);
                    } else {
                        str23 = llf.h(parcel, readInt30);
                    }
                }
                llf.m(parcel, z50);
                return new re9(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ih0[i];
            case 1:
                return new ko2[i];
            case 2:
                return new tx2[i];
            case 3:
                return new wq6[i];
            case 4:
                return new qh8[i];
            case 5:
                return new b48[i];
            case 6:
                return new e9g[i];
            case 7:
                return new z8g[i];
            case 8:
                return new xq6[i];
            case 9:
                return new rh8[i];
            case 10:
                return new bxd[i];
            case 11:
                return new cxd[i];
            case 12:
                return new kxd[i];
            case 13:
                return new xi8[i];
            case 14:
                return new nxd[i];
            case 15:
                return new yi8[i];
            case 16:
                return new zc5[i];
            case 17:
                return new n3a[i];
            case 18:
                return new eyd[i];
            case 19:
                return new pyd[i];
            case 20:
                return new xyd[i];
            case 21:
                return new izd[i];
            case 22:
                return new y1b[i];
            case 23:
                return new oe9[i];
            case 24:
                return new me9[i];
            case 25:
                return new bmc[i];
            case 26:
                return new b0e[i];
            case 27:
                return new pe9[i];
            case 28:
                return new qe9[i];
            default:
                return new re9[i];
        }
    }
}
