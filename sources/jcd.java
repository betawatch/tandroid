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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jcd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jcd(byte b) {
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
        wr wrVar = null;
        ed1 ed1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = y0f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = y0f.u(parcel, readInt);
                    } else if (c != 3) {
                        y0f.y(parcel, readInt);
                    } else {
                        strArr = y0f.i(parcel, readInt);
                    }
                }
                y0f.m(parcel, z7);
                ne0 ne0Var = new ne0();
                ne0Var.a = i;
                ne0Var.b = strArr;
                return ne0Var;
            case 1:
                int z8 = y0f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        y0f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) y0f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                y0f.m(parcel, z8);
                return new ek2(intent);
            case 2:
                int z9 = y0f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = y0f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = y0f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) y0f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = y0f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        y0f.y(parcel, readInt3);
                    } else {
                        num = y0f.v(parcel, readInt3);
                    }
                }
                y0f.m(parcel, z9);
                return new ft2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = y0f.z(parcel);
                ue6 ue6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) y0f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        y0f.y(parcel, readInt4);
                    } else {
                        ue6Var = (ue6) y0f.g(parcel, readInt4, ue6.CREATOR);
                    }
                }
                y0f.m(parcel, z10);
                return new te6(status, ue6Var);
            case 4:
                int z11 = y0f.z(parcel);
                dd1 dd1Var = null;
                UserAddress userAddress = null;
                a58 a58Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = y0f.h(parcel, readInt5);
                            break;
                        case 2:
                            dd1Var = (dd1) y0f.g(parcel, readInt5, dd1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) y0f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            a58Var = (a58) y0f.g(parcel, readInt5, a58.CREATOR);
                            break;
                        case 5:
                            str11 = y0f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = y0f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = y0f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = y0f.a(parcel, readInt5);
                            break;
                        default:
                            y0f.y(parcel, readInt5);
                            break;
                    }
                }
                y0f.m(parcel, z11);
                s38 s38Var = new s38();
                s38Var.a = str9;
                s38Var.b = dd1Var;
                s38Var.c = userAddress;
                s38Var.d = a58Var;
                s38Var.e = str11;
                s38Var.f = bundle2;
                s38Var.h = str12;
                s38Var.n = bundle3;
                return s38Var;
            case 5:
                int z12 = y0f.z(parcel);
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
                            arrayList2 = y0f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = y0f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = y0f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = y0f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = y0f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = y0f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = y0f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = y0f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = y0f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = y0f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = y0f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = y0f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = y0f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = y0f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = y0f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = y0f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = y0f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = y0f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = y0f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = y0f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = y0f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = y0f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = y0f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = y0f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = y0f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = y0f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = y0f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = y0f.u(parcel, readInt6);
                            break;
                        case ep7.S /* 30 */:
                            i34 = y0f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = y0f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = y0f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = y0f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = y0f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = y0f.n(parcel, readInt6);
                            break;
                        default:
                            y0f.y(parcel, readInt6);
                            break;
                    }
                }
                y0f.m(parcel, z12);
                return new kq7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = y0f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = y0f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = y0f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        y0f.y(parcel, readInt7);
                    } else {
                        z17 = y0f.n(parcel, readInt7);
                    }
                }
                y0f.m(parcel, z15);
                return new opf(i7, z16, z17);
            case 7:
                int z18 = y0f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        y0f.y(parcel, readInt8);
                    } else {
                        z6 = y0f.n(parcel, readInt8);
                    }
                }
                y0f.m(parcel, z18);
                return new jpf(z6);
            case 8:
                int z19 = y0f.z(parcel);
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
                            z20 = y0f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = y0f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = y0f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = y0f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = y0f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = y0f.n(parcel, readInt9);
                            break;
                        default:
                            y0f.y(parcel, readInt9);
                            break;
                    }
                }
                y0f.m(parcel, z19);
                return new ue6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = y0f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                qma qmaVar = null;
                ArrayList arrayList3 = null;
                b58 b58Var = null;
                d5c d5cVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = y0f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = y0f.n(parcel, readInt10);
                            break;
                        case 3:
                            ed1Var = (ed1) y0f.g(parcel, readInt10, ed1.CREATOR);
                            break;
                        case 4:
                            z28 = y0f.n(parcel, readInt10);
                            break;
                        case 5:
                            qmaVar = (qma) y0f.g(parcel, readInt10, qma.CREATOR);
                            break;
                        case 6:
                            arrayList3 = y0f.e(parcel, readInt10);
                            break;
                        case 7:
                            b58Var = (b58) y0f.g(parcel, readInt10, b58.CREATOR);
                            break;
                        case '\b':
                            d5cVar = (d5c) y0f.g(parcel, readInt10, d5c.CREATOR);
                            break;
                        case '\t':
                            z = y0f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = y0f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = y0f.a(parcel, readInt10);
                            break;
                        default:
                            y0f.y(parcel, readInt10);
                            break;
                    }
                }
                y0f.m(parcel, z26);
                t38 t38Var = new t38();
                t38Var.a = z5;
                t38Var.b = z27;
                t38Var.c = ed1Var;
                t38Var.d = z28;
                t38Var.e = qmaVar;
                t38Var.f = arrayList3;
                t38Var.h = b58Var;
                t38Var.n = d5cVar;
                t38Var.r = z;
                t38Var.s = str14;
                t38Var.w = bundle4;
                return t38Var;
            case 10:
                int z29 = y0f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                rhd rhdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = y0f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = y0f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = y0f.u(parcel, readInt11);
                            break;
                        case 5:
                            wrVar = (wr) y0f.g(parcel, readInt11, wr.CREATOR);
                            break;
                        case 6:
                            i38 = y0f.u(parcel, readInt11);
                            break;
                        case 7:
                            rhdVar = (rhd) y0f.g(parcel, readInt11, rhd.CREATOR);
                            break;
                        case '\b':
                            d2 = y0f.q(parcel, readInt11);
                            break;
                        default:
                            y0f.y(parcel, readInt11);
                            break;
                    }
                }
                y0f.m(parcel, z29);
                cdd cddVar = new cdd();
                cddVar.a = d;
                cddVar.b = z4;
                cddVar.c = i37;
                cddVar.d = wrVar;
                cddVar.e = i38;
                cddVar.f = rhdVar;
                cddVar.h = d2;
                return cddVar;
            case 11:
                int z30 = y0f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        y0f.y(parcel, readInt12);
                    } else {
                        j = y0f.w(parcel, readInt12);
                    }
                }
                y0f.m(parcel, z30);
                return new ddd(j);
            case 12:
                int z31 = y0f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = y0f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = y0f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = y0f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        y0f.y(parcel, readInt13);
                    } else {
                        j4 = y0f.w(parcel, readInt13);
                    }
                }
                y0f.m(parcel, z31);
                return new ldd(i39, i40, j3, j4);
            case 13:
                int z32 = y0f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = y0f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        y0f.y(parcel, readInt14);
                    } else {
                        str8 = y0f.h(parcel, readInt14);
                    }
                }
                y0f.m(parcel, z32);
                a58 a58Var2 = new a58();
                a58Var2.a = i6;
                a58Var2.b = str8;
                return a58Var2;
            case 14:
                int z33 = y0f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        y0f.y(parcel, readInt15);
                    } else {
                        z3 = y0f.n(parcel, readInt15);
                    }
                }
                y0f.m(parcel, z33);
                return new pdd(z3);
            case 15:
                int z34 = y0f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = y0f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        y0f.y(parcel, readInt16);
                    } else {
                        bundle = y0f.a(parcel, readInt16);
                    }
                }
                y0f.m(parcel, z34);
                b58 b58Var2 = new b58();
                b58Var2.a = i5;
                b58Var2.b = bundle;
                return b58Var2;
            case 16:
                int z35 = y0f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        y0f.y(parcel, readInt17);
                    } else {
                        z2 = y0f.n(parcel, readInt17);
                    }
                }
                y0f.m(parcel, z35);
                return new e25(z2);
            case 17:
                int z36 = y0f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = y0f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = y0f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = y0f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = y0f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        y0f.y(parcel, readInt18);
                    } else {
                        i43 = y0f.u(parcel, readInt18);
                    }
                }
                y0f.m(parcel, z36);
                return new lp9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = y0f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        y0f.y(parcel, readInt19);
                    } else {
                        str7 = y0f.h(parcel, readInt19);
                    }
                }
                y0f.m(parcel, z39);
                return new ied(str7);
            case 19:
                int z40 = y0f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = y0f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = y0f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = y0f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        y0f.y(parcel, readInt20);
                    } else {
                        i4 = y0f.u(parcel, readInt20);
                    }
                }
                y0f.m(parcel, z40);
                return new ted(bArr2 == null ? null : die.o(bArr2.length, bArr2), bArr3 == null ? null : die.o(bArr3.length, bArr3), bArr4 != null ? die.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = y0f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = y0f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = y0f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = y0f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        y0f.y(parcel, readInt21);
                    } else {
                        i44 = y0f.u(parcel, readInt21);
                    }
                }
                y0f.m(parcel, z41);
                return new bfd(i3, i44, str6, str15);
            case 21:
                int z42 = y0f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        y0f.y(parcel, readInt22);
                    } else {
                        bArr = y0f.c(parcel, readInt22);
                    }
                }
                y0f.m(parcel, z42);
                return new mfd(bArr);
            case 22:
                int z43 = y0f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        y0f.y(parcel, readInt23);
                    } else {
                        arrayList = y0f.j(parcel, readInt23);
                    }
                }
                y0f.m(parcel, z43);
                qma qmaVar2 = new qma();
                qmaVar2.a = arrayList;
                return qmaVar2;
            case 23:
                int z44 = y0f.z(parcel);
                f09 f09Var = null;
                i09 i09Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                e50 e50Var = null;
                Integer num2 = null;
                rwb rwbVar = null;
                String str16 = null;
                x40 x40Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            f09Var = (f09) y0f.g(parcel, readInt24, f09.CREATOR);
                            break;
                        case 3:
                            i09Var = (i09) y0f.g(parcel, readInt24, i09.CREATOR);
                            break;
                        case 4:
                            bArr5 = y0f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = y0f.l(parcel, readInt24, e09.CREATOR);
                            break;
                        case 6:
                            int x = y0f.x(parcel, readInt24);
                            if (x != 0) {
                                y0f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = y0f.l(parcel, readInt24, d09.CREATOR);
                            break;
                        case '\b':
                            e50Var = (e50) y0f.g(parcel, readInt24, e50.CREATOR);
                            break;
                        case '\t':
                            num2 = y0f.v(parcel, readInt24);
                            break;
                        case '\n':
                            rwbVar = (rwb) y0f.g(parcel, readInt24, rwb.CREATOR);
                            break;
                        case 11:
                            str16 = y0f.h(parcel, readInt24);
                            break;
                        case '\f':
                            x40Var = (x40) y0f.g(parcel, readInt24, x40.CREATOR);
                            break;
                        case '\r':
                            str17 = y0f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) y0f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt24);
                            break;
                    }
                }
                y0f.m(parcel, z44);
                return new c09(f09Var, i09Var, bArr5, arrayList4, d3, arrayList5, e50Var, num2, rwbVar, str16, x40Var, str17, resultReceiver);
            case 24:
                int z45 = y0f.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                b50 b50Var = null;
                a50 a50Var = null;
                c50 c50Var = null;
                y40 y40Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = y0f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = y0f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = y0f.b(parcel, readInt25);
                            break;
                        case 4:
                            b50Var = (b50) y0f.g(parcel, readInt25, b50.CREATOR);
                            break;
                        case 5:
                            a50Var = (a50) y0f.g(parcel, readInt25, a50.CREATOR);
                            break;
                        case 6:
                            c50Var = (c50) y0f.g(parcel, readInt25, c50.CREATOR);
                            break;
                        case 7:
                            y40Var = (y40) y0f.g(parcel, readInt25, y40.CREATOR);
                            break;
                        case '\b':
                            str20 = y0f.h(parcel, readInt25);
                            break;
                        case '\t':
                            y0f.h(parcel, readInt25);
                            break;
                        default:
                            y0f.y(parcel, readInt25);
                            break;
                    }
                }
                y0f.m(parcel, z45);
                return new a09(str18, str19, bArr6, b50Var, a50Var, c50Var, y40Var, str20);
            case 25:
                int z46 = y0f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = y0f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = y0f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        y0f.y(parcel, readInt26);
                    } else {
                        str21 = y0f.h(parcel, readInt26);
                    }
                }
                y0f.m(parcel, z46);
                d5c d5cVar2 = new d5c();
                d5cVar2.a = i2;
                d5cVar2.b = str5;
                d5cVar2.c = str21;
                return d5cVar2;
            case 26:
                int z47 = y0f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = y0f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        y0f.y(parcel, readInt27);
                    } else {
                        arrayList6 = y0f.l(parcel, readInt27, nge.CREATOR);
                    }
                }
                y0f.m(parcel, z47);
                return new fgd(str4, arrayList6);
            case 27:
                int z48 = y0f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = y0f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = y0f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        y0f.y(parcel, readInt28);
                    } else {
                        arrayList7 = y0f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                y0f.m(parcel, z48);
                return new d09(str3, bArr7, arrayList7);
            case 28:
                int z49 = y0f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = y0f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        y0f.y(parcel, readInt29);
                    } else {
                        num3 = y0f.v(parcel, readInt29);
                    }
                }
                y0f.m(parcel, z49);
                return new e09(str2, num3.intValue());
            default:
                int z50 = y0f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = y0f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = y0f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        y0f.y(parcel, readInt30);
                    } else {
                        str23 = y0f.h(parcel, readInt30);
                    }
                }
                y0f.m(parcel, z50);
                return new f09(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ne0[i];
            case 1:
                return new ek2[i];
            case 2:
                return new ft2[i];
            case 3:
                return new te6[i];
            case 4:
                return new s38[i];
            case 5:
                return new kq7[i];
            case 6:
                return new opf[i];
            case 7:
                return new jpf[i];
            case 8:
                return new ue6[i];
            case 9:
                return new t38[i];
            case 10:
                return new cdd[i];
            case 11:
                return new ddd[i];
            case 12:
                return new ldd[i];
            case 13:
                return new a58[i];
            case 14:
                return new pdd[i];
            case 15:
                return new b58[i];
            case 16:
                return new e25[i];
            case 17:
                return new lp9[i];
            case 18:
                return new ied[i];
            case 19:
                return new ted[i];
            case 20:
                return new bfd[i];
            case 21:
                return new mfd[i];
            case 22:
                return new qma[i];
            case 23:
                return new c09[i];
            case 24:
                return new a09[i];
            case 25:
                return new d5c[i];
            case 26:
                return new fgd[i];
            case 27:
                return new d09[i];
            case 28:
                return new e09[i];
            default:
                return new f09[i];
        }
    }
}
