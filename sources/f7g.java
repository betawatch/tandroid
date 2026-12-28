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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class f7g implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ f7g(byte b) {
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
        ht htVar = null;
        se1 se1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = uwh.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = uwh.u(parcel, readInt);
                    } else if (c != 3) {
                        uwh.y(parcel, readInt);
                    } else {
                        strArr = uwh.i(parcel, readInt);
                    }
                }
                uwh.m(parcel, z7);
                mg0 mg0Var = new mg0();
                mg0Var.a = i;
                mg0Var.b = strArr;
                return mg0Var;
            case 1:
                int z8 = uwh.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        uwh.y(parcel, readInt2);
                    } else {
                        intent = (Intent) uwh.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                uwh.m(parcel, z8);
                return new pl2(intent);
            case 2:
                int z9 = uwh.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = uwh.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = uwh.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) uwh.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = uwh.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        uwh.y(parcel, readInt3);
                    } else {
                        num = uwh.v(parcel, readInt3);
                    }
                }
                uwh.m(parcel, z9);
                return new vu2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = uwh.z(parcel);
                mk6 mk6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) uwh.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        uwh.y(parcel, readInt4);
                    } else {
                        mk6Var = (mk6) uwh.g(parcel, readInt4, mk6.CREATOR);
                    }
                }
                uwh.m(parcel, z10);
                return new lk6(status, mk6Var);
            case 4:
                int z11 = uwh.z(parcel);
                re1 re1Var = null;
                UserAddress userAddress = null;
                ob8 ob8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = uwh.h(parcel, readInt5);
                            break;
                        case 2:
                            re1Var = (re1) uwh.g(parcel, readInt5, re1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) uwh.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            ob8Var = (ob8) uwh.g(parcel, readInt5, ob8.CREATOR);
                            break;
                        case 5:
                            str11 = uwh.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = uwh.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = uwh.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = uwh.a(parcel, readInt5);
                            break;
                        default:
                            uwh.y(parcel, readInt5);
                            break;
                    }
                }
                uwh.m(parcel, z11);
                na8 na8Var = new na8();
                na8Var.a = str9;
                na8Var.b = re1Var;
                na8Var.c = userAddress;
                na8Var.d = ob8Var;
                na8Var.e = str11;
                na8Var.f = bundle2;
                na8Var.h = str12;
                na8Var.n = bundle3;
                return na8Var;
            case 5:
                int z12 = uwh.z(parcel);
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
                            arrayList2 = uwh.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = uwh.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = uwh.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = uwh.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = uwh.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = uwh.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = uwh.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = uwh.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = uwh.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = uwh.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = uwh.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = uwh.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = uwh.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = uwh.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = uwh.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = uwh.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = uwh.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = uwh.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = uwh.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = uwh.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = uwh.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = uwh.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = uwh.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = uwh.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = uwh.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = uwh.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = uwh.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = uwh.u(parcel, readInt6);
                            break;
                        case yv7.S /* 30 */:
                            i34 = uwh.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = uwh.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = uwh.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = uwh.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = uwh.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = uwh.n(parcel, readInt6);
                            break;
                        default:
                            uwh.y(parcel, readInt6);
                            break;
                    }
                }
                uwh.m(parcel, z12);
                return new ex7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = uwh.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = uwh.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = uwh.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        uwh.y(parcel, readInt7);
                    } else {
                        z17 = uwh.n(parcel, readInt7);
                    }
                }
                uwh.m(parcel, z15);
                return new bki(i7, z16, z17);
            case 7:
                int z18 = uwh.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        uwh.y(parcel, readInt8);
                    } else {
                        z6 = uwh.n(parcel, readInt8);
                    }
                }
                uwh.m(parcel, z18);
                return new wji(z6);
            case 8:
                int z19 = uwh.z(parcel);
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
                            z20 = uwh.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = uwh.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = uwh.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = uwh.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = uwh.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = uwh.n(parcel, readInt9);
                            break;
                        default:
                            uwh.y(parcel, readInt9);
                            break;
                    }
                }
                uwh.m(parcel, z19);
                return new mk6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = uwh.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                sra sraVar = null;
                ArrayList arrayList3 = null;
                pb8 pb8Var = null;
                pxe pxeVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = uwh.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = uwh.n(parcel, readInt10);
                            break;
                        case 3:
                            se1Var = (se1) uwh.g(parcel, readInt10, se1.CREATOR);
                            break;
                        case 4:
                            z28 = uwh.n(parcel, readInt10);
                            break;
                        case 5:
                            sraVar = (sra) uwh.g(parcel, readInt10, sra.CREATOR);
                            break;
                        case 6:
                            arrayList3 = uwh.e(parcel, readInt10);
                            break;
                        case 7:
                            pb8Var = (pb8) uwh.g(parcel, readInt10, pb8.CREATOR);
                            break;
                        case '\b':
                            pxeVar = (pxe) uwh.g(parcel, readInt10, pxe.CREATOR);
                            break;
                        case '\t':
                            z = uwh.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = uwh.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = uwh.a(parcel, readInt10);
                            break;
                        default:
                            uwh.y(parcel, readInt10);
                            break;
                    }
                }
                uwh.m(parcel, z26);
                oa8 oa8Var = new oa8();
                oa8Var.a = z5;
                oa8Var.b = z27;
                oa8Var.c = se1Var;
                oa8Var.d = z28;
                oa8Var.e = sraVar;
                oa8Var.f = arrayList3;
                oa8Var.h = pb8Var;
                oa8Var.n = pxeVar;
                oa8Var.r = z;
                oa8Var.s = str14;
                oa8Var.w = bundle4;
                return oa8Var;
            case 10:
                int z29 = uwh.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                kcg kcgVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = uwh.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = uwh.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = uwh.u(parcel, readInt11);
                            break;
                        case 5:
                            htVar = (ht) uwh.g(parcel, readInt11, ht.CREATOR);
                            break;
                        case 6:
                            i38 = uwh.u(parcel, readInt11);
                            break;
                        case 7:
                            kcgVar = (kcg) uwh.g(parcel, readInt11, kcg.CREATOR);
                            break;
                        case '\b':
                            d2 = uwh.q(parcel, readInt11);
                            break;
                        default:
                            uwh.y(parcel, readInt11);
                            break;
                    }
                }
                uwh.m(parcel, z29);
                x7g x7gVar = new x7g();
                x7gVar.a = d;
                x7gVar.b = z4;
                x7gVar.c = i37;
                x7gVar.d = htVar;
                x7gVar.e = i38;
                x7gVar.f = kcgVar;
                x7gVar.h = d2;
                return x7gVar;
            case 11:
                int z30 = uwh.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        uwh.y(parcel, readInt12);
                    } else {
                        j = uwh.w(parcel, readInt12);
                    }
                }
                uwh.m(parcel, z30);
                return new z7g(j);
            case 12:
                int z31 = uwh.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = uwh.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = uwh.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = uwh.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        uwh.y(parcel, readInt13);
                    } else {
                        j4 = uwh.w(parcel, readInt13);
                    }
                }
                uwh.m(parcel, z31);
                return new h8g(i39, i40, j3, j4);
            case 13:
                int z32 = uwh.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = uwh.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        uwh.y(parcel, readInt14);
                    } else {
                        str8 = uwh.h(parcel, readInt14);
                    }
                }
                uwh.m(parcel, z32);
                ob8 ob8Var2 = new ob8();
                ob8Var2.a = i6;
                ob8Var2.b = str8;
                return ob8Var2;
            case 14:
                int z33 = uwh.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        uwh.y(parcel, readInt15);
                    } else {
                        z3 = uwh.n(parcel, readInt15);
                    }
                }
                uwh.m(parcel, z33);
                return new k8g(z3);
            case 15:
                int z34 = uwh.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = uwh.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        uwh.y(parcel, readInt16);
                    } else {
                        bundle = uwh.a(parcel, readInt16);
                    }
                }
                uwh.m(parcel, z34);
                pb8 pb8Var2 = new pb8();
                pb8Var2.a = i5;
                pb8Var2.b = bundle;
                return pb8Var2;
            case 16:
                int z35 = uwh.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        uwh.y(parcel, readInt17);
                    } else {
                        z2 = uwh.n(parcel, readInt17);
                    }
                }
                uwh.m(parcel, z35);
                return new t85(z2);
            case 17:
                int z36 = uwh.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = uwh.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = uwh.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = uwh.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = uwh.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        uwh.y(parcel, readInt18);
                    } else {
                        i43 = uwh.u(parcel, readInt18);
                    }
                }
                uwh.m(parcel, z36);
                return new zu9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = uwh.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        uwh.y(parcel, readInt19);
                    } else {
                        str7 = uwh.h(parcel, readInt19);
                    }
                }
                uwh.m(parcel, z39);
                return new b9g(str7);
            case 19:
                int z40 = uwh.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = uwh.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = uwh.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = uwh.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        uwh.y(parcel, readInt20);
                    } else {
                        i4 = uwh.u(parcel, readInt20);
                    }
                }
                uwh.m(parcel, z40);
                return new m9g(bArr2 == null ? null : rch.o(bArr2.length, bArr2), bArr3 == null ? null : rch.o(bArr3.length, bArr3), bArr4 != null ? rch.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = uwh.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = uwh.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = uwh.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = uwh.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        uwh.y(parcel, readInt21);
                    } else {
                        i44 = uwh.u(parcel, readInt21);
                    }
                }
                uwh.m(parcel, z41);
                return new u9g(i3, i44, str6, str15);
            case 21:
                int z42 = uwh.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        uwh.y(parcel, readInt22);
                    } else {
                        bArr = uwh.c(parcel, readInt22);
                    }
                }
                uwh.m(parcel, z42);
                return new fag(bArr);
            case 22:
                int z43 = uwh.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        uwh.y(parcel, readInt23);
                    } else {
                        arrayList = uwh.j(parcel, readInt23);
                    }
                }
                uwh.m(parcel, z43);
                sra sraVar2 = new sra();
                sraVar2.a = arrayList;
                return sraVar2;
            case 23:
                int z44 = uwh.z(parcel);
                n69 n69Var = null;
                q69 q69Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                g70 g70Var = null;
                Integer num2 = null;
                epe epeVar = null;
                String str16 = null;
                z60 z60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            n69Var = (n69) uwh.g(parcel, readInt24, n69.CREATOR);
                            break;
                        case 3:
                            q69Var = (q69) uwh.g(parcel, readInt24, q69.CREATOR);
                            break;
                        case 4:
                            bArr5 = uwh.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = uwh.l(parcel, readInt24, m69.CREATOR);
                            break;
                        case 6:
                            int x = uwh.x(parcel, readInt24);
                            if (x != 0) {
                                uwh.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = uwh.l(parcel, readInt24, l69.CREATOR);
                            break;
                        case '\b':
                            g70Var = (g70) uwh.g(parcel, readInt24, g70.CREATOR);
                            break;
                        case '\t':
                            num2 = uwh.v(parcel, readInt24);
                            break;
                        case '\n':
                            epeVar = (epe) uwh.g(parcel, readInt24, epe.CREATOR);
                            break;
                        case 11:
                            str16 = uwh.h(parcel, readInt24);
                            break;
                        case '\f':
                            z60Var = (z60) uwh.g(parcel, readInt24, z60.CREATOR);
                            break;
                        case '\r':
                            str17 = uwh.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) uwh.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt24);
                            break;
                    }
                }
                uwh.m(parcel, z44);
                return new k69(n69Var, q69Var, bArr5, arrayList4, d3, arrayList5, g70Var, num2, epeVar, str16, z60Var, str17, resultReceiver);
            case 24:
                int z45 = uwh.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                d70 d70Var = null;
                c70 c70Var = null;
                e70 e70Var = null;
                a70 a70Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = uwh.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = uwh.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = uwh.b(parcel, readInt25);
                            break;
                        case 4:
                            d70Var = (d70) uwh.g(parcel, readInt25, d70.CREATOR);
                            break;
                        case 5:
                            c70Var = (c70) uwh.g(parcel, readInt25, c70.CREATOR);
                            break;
                        case 6:
                            e70Var = (e70) uwh.g(parcel, readInt25, e70.CREATOR);
                            break;
                        case 7:
                            a70Var = (a70) uwh.g(parcel, readInt25, a70.CREATOR);
                            break;
                        case '\b':
                            str20 = uwh.h(parcel, readInt25);
                            break;
                        case '\t':
                            uwh.h(parcel, readInt25);
                            break;
                        default:
                            uwh.y(parcel, readInt25);
                            break;
                    }
                }
                uwh.m(parcel, z45);
                return new i69(str18, str19, bArr6, d70Var, c70Var, e70Var, a70Var, str20);
            case 25:
                int z46 = uwh.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = uwh.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = uwh.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        uwh.y(parcel, readInt26);
                    } else {
                        str21 = uwh.h(parcel, readInt26);
                    }
                }
                uwh.m(parcel, z46);
                pxe pxeVar2 = new pxe();
                pxeVar2.a = i2;
                pxeVar2.b = str5;
                pxeVar2.c = str21;
                return pxeVar2;
            case 26:
                int z47 = uwh.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = uwh.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        uwh.y(parcel, readInt27);
                    } else {
                        arrayList6 = uwh.l(parcel, readInt27, cbh.CREATOR);
                    }
                }
                uwh.m(parcel, z47);
                return new yag(str4, arrayList6);
            case 27:
                int z48 = uwh.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = uwh.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = uwh.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        uwh.y(parcel, readInt28);
                    } else {
                        arrayList7 = uwh.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                uwh.m(parcel, z48);
                return new l69(str3, bArr7, arrayList7);
            case 28:
                int z49 = uwh.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = uwh.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        uwh.y(parcel, readInt29);
                    } else {
                        num3 = uwh.v(parcel, readInt29);
                    }
                }
                uwh.m(parcel, z49);
                return new m69(str2, num3.intValue());
            default:
                int z50 = uwh.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = uwh.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = uwh.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        uwh.y(parcel, readInt30);
                    } else {
                        str23 = uwh.h(parcel, readInt30);
                    }
                }
                uwh.m(parcel, z50);
                return new n69(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mg0[i];
            case 1:
                return new pl2[i];
            case 2:
                return new vu2[i];
            case 3:
                return new lk6[i];
            case 4:
                return new na8[i];
            case 5:
                return new ex7[i];
            case 6:
                return new bki[i];
            case 7:
                return new wji[i];
            case 8:
                return new mk6[i];
            case 9:
                return new oa8[i];
            case 10:
                return new x7g[i];
            case 11:
                return new z7g[i];
            case 12:
                return new h8g[i];
            case 13:
                return new ob8[i];
            case 14:
                return new k8g[i];
            case 15:
                return new pb8[i];
            case 16:
                return new t85[i];
            case 17:
                return new zu9[i];
            case 18:
                return new b9g[i];
            case 19:
                return new m9g[i];
            case 20:
                return new u9g[i];
            case 21:
                return new fag[i];
            case 22:
                return new sra[i];
            case 23:
                return new k69[i];
            case 24:
                return new i69[i];
            case 25:
                return new pxe[i];
            case 26:
                return new yag[i];
            case 27:
                return new l69[i];
            case 28:
                return new m69[i];
            default:
                return new n69[i];
        }
    }
}
