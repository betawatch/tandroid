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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class egd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ egd(byte b) {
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
        is isVar = null;
        ce1 ce1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = v4f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = v4f.u(parcel, readInt);
                    } else if (c != 3) {
                        v4f.y(parcel, readInt);
                    } else {
                        strArr = v4f.i(parcel, readInt);
                    }
                }
                v4f.m(parcel, z7);
                kf0 kf0Var = new kf0();
                kf0Var.a = i;
                kf0Var.b = strArr;
                return kf0Var;
            case 1:
                int z8 = v4f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        v4f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) v4f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                v4f.m(parcel, z8);
                return new ll2(intent);
            case 2:
                int z9 = v4f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = v4f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = v4f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) v4f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = v4f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        v4f.y(parcel, readInt3);
                    } else {
                        num = v4f.v(parcel, readInt3);
                    }
                }
                v4f.m(parcel, z9);
                return new ru2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = v4f.z(parcel);
                rh6 rh6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) v4f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        v4f.y(parcel, readInt4);
                    } else {
                        rh6Var = (rh6) v4f.g(parcel, readInt4, rh6.CREATOR);
                    }
                }
                v4f.m(parcel, z10);
                return new qh6(status, rh6Var);
            case 4:
                int z11 = v4f.z(parcel);
                be1 be1Var = null;
                UserAddress userAddress = null;
                c88 c88Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = v4f.h(parcel, readInt5);
                            break;
                        case 2:
                            be1Var = (be1) v4f.g(parcel, readInt5, be1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) v4f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            c88Var = (c88) v4f.g(parcel, readInt5, c88.CREATOR);
                            break;
                        case 5:
                            str11 = v4f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = v4f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = v4f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = v4f.a(parcel, readInt5);
                            break;
                        default:
                            v4f.y(parcel, readInt5);
                            break;
                    }
                }
                v4f.m(parcel, z11);
                u68 u68Var = new u68();
                u68Var.a = str9;
                u68Var.b = be1Var;
                u68Var.c = userAddress;
                u68Var.d = c88Var;
                u68Var.e = str11;
                u68Var.f = bundle2;
                u68Var.h = str12;
                u68Var.n = bundle3;
                return u68Var;
            case 5:
                int z12 = v4f.z(parcel);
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
                            arrayList2 = v4f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = v4f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = v4f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = v4f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = v4f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = v4f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = v4f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = v4f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = v4f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = v4f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = v4f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = v4f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = v4f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = v4f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = v4f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = v4f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = v4f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = v4f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = v4f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = v4f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = v4f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = v4f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = v4f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = v4f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = v4f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = v4f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = v4f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = v4f.u(parcel, readInt6);
                            break;
                        case es7.S /* 30 */:
                            i34 = v4f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = v4f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = v4f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = v4f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = v4f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = v4f.n(parcel, readInt6);
                            break;
                        default:
                            v4f.y(parcel, readInt6);
                            break;
                    }
                }
                v4f.m(parcel, z12);
                return new kt7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = v4f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = v4f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = v4f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        v4f.y(parcel, readInt7);
                    } else {
                        z17 = v4f.n(parcel, readInt7);
                    }
                }
                v4f.m(parcel, z15);
                return new jtf(i7, z16, z17);
            case 7:
                int z18 = v4f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        v4f.y(parcel, readInt8);
                    } else {
                        z6 = v4f.n(parcel, readInt8);
                    }
                }
                v4f.m(parcel, z18);
                return new etf(z6);
            case 8:
                int z19 = v4f.z(parcel);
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
                            z20 = v4f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = v4f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = v4f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = v4f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = v4f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = v4f.n(parcel, readInt9);
                            break;
                        default:
                            v4f.y(parcel, readInt9);
                            break;
                    }
                }
                v4f.m(parcel, z19);
                return new rh6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = v4f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                upa upaVar = null;
                ArrayList arrayList3 = null;
                d88 d88Var = null;
                k8c k8cVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = v4f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = v4f.n(parcel, readInt10);
                            break;
                        case 3:
                            ce1Var = (ce1) v4f.g(parcel, readInt10, ce1.CREATOR);
                            break;
                        case 4:
                            z28 = v4f.n(parcel, readInt10);
                            break;
                        case 5:
                            upaVar = (upa) v4f.g(parcel, readInt10, upa.CREATOR);
                            break;
                        case 6:
                            arrayList3 = v4f.e(parcel, readInt10);
                            break;
                        case 7:
                            d88Var = (d88) v4f.g(parcel, readInt10, d88.CREATOR);
                            break;
                        case '\b':
                            k8cVar = (k8c) v4f.g(parcel, readInt10, k8c.CREATOR);
                            break;
                        case '\t':
                            z = v4f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = v4f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = v4f.a(parcel, readInt10);
                            break;
                        default:
                            v4f.y(parcel, readInt10);
                            break;
                    }
                }
                v4f.m(parcel, z26);
                v68 v68Var = new v68();
                v68Var.a = z5;
                v68Var.b = z27;
                v68Var.c = ce1Var;
                v68Var.d = z28;
                v68Var.e = upaVar;
                v68Var.f = arrayList3;
                v68Var.h = d88Var;
                v68Var.n = k8cVar;
                v68Var.r = z;
                v68Var.s = str14;
                v68Var.w = bundle4;
                return v68Var;
            case 10:
                int z29 = v4f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                nld nldVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = v4f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = v4f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = v4f.u(parcel, readInt11);
                            break;
                        case 5:
                            isVar = (is) v4f.g(parcel, readInt11, is.CREATOR);
                            break;
                        case 6:
                            i38 = v4f.u(parcel, readInt11);
                            break;
                        case 7:
                            nldVar = (nld) v4f.g(parcel, readInt11, nld.CREATOR);
                            break;
                        case '\b':
                            d2 = v4f.q(parcel, readInt11);
                            break;
                        default:
                            v4f.y(parcel, readInt11);
                            break;
                    }
                }
                v4f.m(parcel, z29);
                xgd xgdVar = new xgd();
                xgdVar.a = d;
                xgdVar.b = z4;
                xgdVar.c = i37;
                xgdVar.d = isVar;
                xgdVar.e = i38;
                xgdVar.f = nldVar;
                xgdVar.h = d2;
                return xgdVar;
            case 11:
                int z30 = v4f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        v4f.y(parcel, readInt12);
                    } else {
                        j = v4f.w(parcel, readInt12);
                    }
                }
                v4f.m(parcel, z30);
                return new ygd(j);
            case 12:
                int z31 = v4f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = v4f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = v4f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = v4f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        v4f.y(parcel, readInt13);
                    } else {
                        j4 = v4f.w(parcel, readInt13);
                    }
                }
                v4f.m(parcel, z31);
                return new ghd(i39, i40, j3, j4);
            case 13:
                int z32 = v4f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = v4f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        v4f.y(parcel, readInt14);
                    } else {
                        str8 = v4f.h(parcel, readInt14);
                    }
                }
                v4f.m(parcel, z32);
                c88 c88Var2 = new c88();
                c88Var2.a = i6;
                c88Var2.b = str8;
                return c88Var2;
            case 14:
                int z33 = v4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        v4f.y(parcel, readInt15);
                    } else {
                        z3 = v4f.n(parcel, readInt15);
                    }
                }
                v4f.m(parcel, z33);
                return new khd(z3);
            case 15:
                int z34 = v4f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = v4f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        v4f.y(parcel, readInt16);
                    } else {
                        bundle = v4f.a(parcel, readInt16);
                    }
                }
                v4f.m(parcel, z34);
                d88 d88Var2 = new d88();
                d88Var2.a = i5;
                d88Var2.b = bundle;
                return d88Var2;
            case 16:
                int z35 = v4f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        v4f.y(parcel, readInt17);
                    } else {
                        z2 = v4f.n(parcel, readInt17);
                    }
                }
                v4f.m(parcel, z35);
                return new r45(z2);
            case 17:
                int z36 = v4f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = v4f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = v4f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = v4f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = v4f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        v4f.y(parcel, readInt18);
                    } else {
                        i43 = v4f.u(parcel, readInt18);
                    }
                }
                v4f.m(parcel, z36);
                return new ms9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = v4f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        v4f.y(parcel, readInt19);
                    } else {
                        str7 = v4f.h(parcel, readInt19);
                    }
                }
                v4f.m(parcel, z39);
                return new did(str7);
            case 19:
                int z40 = v4f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = v4f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = v4f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = v4f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        v4f.y(parcel, readInt20);
                    } else {
                        i4 = v4f.u(parcel, readInt20);
                    }
                }
                v4f.m(parcel, z40);
                return new oid(bArr2 == null ? null : yle.o(bArr2.length, bArr2), bArr3 == null ? null : yle.o(bArr3.length, bArr3), bArr4 != null ? yle.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = v4f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = v4f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = v4f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = v4f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        v4f.y(parcel, readInt21);
                    } else {
                        i44 = v4f.u(parcel, readInt21);
                    }
                }
                v4f.m(parcel, z41);
                return new wid(i3, i44, str6, str15);
            case 21:
                int z42 = v4f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        v4f.y(parcel, readInt22);
                    } else {
                        bArr = v4f.c(parcel, readInt22);
                    }
                }
                v4f.m(parcel, z42);
                return new hjd(bArr);
            case 22:
                int z43 = v4f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        v4f.y(parcel, readInt23);
                    } else {
                        arrayList = v4f.j(parcel, readInt23);
                    }
                }
                v4f.m(parcel, z43);
                upa upaVar2 = new upa();
                upaVar2.a = arrayList;
                return upaVar2;
            case 23:
                int z44 = v4f.z(parcel);
                j39 j39Var = null;
                m39 m39Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                b60 b60Var = null;
                Integer num2 = null;
                zzb zzbVar = null;
                String str16 = null;
                u50 u50Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            j39Var = (j39) v4f.g(parcel, readInt24, j39.CREATOR);
                            break;
                        case 3:
                            m39Var = (m39) v4f.g(parcel, readInt24, m39.CREATOR);
                            break;
                        case 4:
                            bArr5 = v4f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = v4f.l(parcel, readInt24, i39.CREATOR);
                            break;
                        case 6:
                            int x = v4f.x(parcel, readInt24);
                            if (x != 0) {
                                v4f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = v4f.l(parcel, readInt24, h39.CREATOR);
                            break;
                        case '\b':
                            b60Var = (b60) v4f.g(parcel, readInt24, b60.CREATOR);
                            break;
                        case '\t':
                            num2 = v4f.v(parcel, readInt24);
                            break;
                        case '\n':
                            zzbVar = (zzb) v4f.g(parcel, readInt24, zzb.CREATOR);
                            break;
                        case 11:
                            str16 = v4f.h(parcel, readInt24);
                            break;
                        case '\f':
                            u50Var = (u50) v4f.g(parcel, readInt24, u50.CREATOR);
                            break;
                        case '\r':
                            str17 = v4f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) v4f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt24);
                            break;
                    }
                }
                v4f.m(parcel, z44);
                return new g39(j39Var, m39Var, bArr5, arrayList4, d3, arrayList5, b60Var, num2, zzbVar, str16, u50Var, str17, resultReceiver);
            case 24:
                int z45 = v4f.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                y50 y50Var = null;
                x50 x50Var = null;
                z50 z50Var = null;
                v50 v50Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = v4f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = v4f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = v4f.b(parcel, readInt25);
                            break;
                        case 4:
                            y50Var = (y50) v4f.g(parcel, readInt25, y50.CREATOR);
                            break;
                        case 5:
                            x50Var = (x50) v4f.g(parcel, readInt25, x50.CREATOR);
                            break;
                        case 6:
                            z50Var = (z50) v4f.g(parcel, readInt25, z50.CREATOR);
                            break;
                        case 7:
                            v50Var = (v50) v4f.g(parcel, readInt25, v50.CREATOR);
                            break;
                        case '\b':
                            str20 = v4f.h(parcel, readInt25);
                            break;
                        case '\t':
                            v4f.h(parcel, readInt25);
                            break;
                        default:
                            v4f.y(parcel, readInt25);
                            break;
                    }
                }
                v4f.m(parcel, z45);
                return new e39(str18, str19, bArr6, y50Var, x50Var, z50Var, v50Var, str20);
            case 25:
                int z46 = v4f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = v4f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = v4f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        v4f.y(parcel, readInt26);
                    } else {
                        str21 = v4f.h(parcel, readInt26);
                    }
                }
                v4f.m(parcel, z46);
                k8c k8cVar2 = new k8c();
                k8cVar2.a = i2;
                k8cVar2.b = str5;
                k8cVar2.c = str21;
                return k8cVar2;
            case 26:
                int z47 = v4f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = v4f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        v4f.y(parcel, readInt27);
                    } else {
                        arrayList6 = v4f.l(parcel, readInt27, ike.CREATOR);
                    }
                }
                v4f.m(parcel, z47);
                return new akd(str4, arrayList6);
            case 27:
                int z48 = v4f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = v4f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = v4f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        v4f.y(parcel, readInt28);
                    } else {
                        arrayList7 = v4f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                v4f.m(parcel, z48);
                return new h39(str3, bArr7, arrayList7);
            case 28:
                int z49 = v4f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = v4f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        v4f.y(parcel, readInt29);
                    } else {
                        num3 = v4f.v(parcel, readInt29);
                    }
                }
                v4f.m(parcel, z49);
                return new i39(str2, num3.intValue());
            default:
                int z50 = v4f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = v4f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = v4f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        v4f.y(parcel, readInt30);
                    } else {
                        str23 = v4f.h(parcel, readInt30);
                    }
                }
                v4f.m(parcel, z50);
                return new j39(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kf0[i];
            case 1:
                return new ll2[i];
            case 2:
                return new ru2[i];
            case 3:
                return new qh6[i];
            case 4:
                return new u68[i];
            case 5:
                return new kt7[i];
            case 6:
                return new jtf[i];
            case 7:
                return new etf[i];
            case 8:
                return new rh6[i];
            case 9:
                return new v68[i];
            case 10:
                return new xgd[i];
            case 11:
                return new ygd[i];
            case 12:
                return new ghd[i];
            case 13:
                return new c88[i];
            case 14:
                return new khd[i];
            case 15:
                return new d88[i];
            case 16:
                return new r45[i];
            case 17:
                return new ms9[i];
            case 18:
                return new did[i];
            case 19:
                return new oid[i];
            case 20:
                return new wid[i];
            case 21:
                return new hjd[i];
            case 22:
                return new upa[i];
            case 23:
                return new g39[i];
            case 24:
                return new e39[i];
            case 25:
                return new k8c[i];
            case 26:
                return new akd[i];
            case 27:
                return new h39[i];
            case 28:
                return new i39[i];
            default:
                return new j39[i];
        }
    }
}
