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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dgd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ dgd(byte b) {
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
                int z7 = u4f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = u4f.u(parcel, readInt);
                    } else if (c != 3) {
                        u4f.y(parcel, readInt);
                    } else {
                        strArr = u4f.i(parcel, readInt);
                    }
                }
                u4f.m(parcel, z7);
                kf0 kf0Var = new kf0();
                kf0Var.a = i;
                kf0Var.b = strArr;
                return kf0Var;
            case 1:
                int z8 = u4f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        u4f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) u4f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                u4f.m(parcel, z8);
                return new ll2(intent);
            case 2:
                int z9 = u4f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = u4f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = u4f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) u4f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = u4f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        u4f.y(parcel, readInt3);
                    } else {
                        num = u4f.v(parcel, readInt3);
                    }
                }
                u4f.m(parcel, z9);
                return new ru2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = u4f.z(parcel);
                qh6 qh6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) u4f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        u4f.y(parcel, readInt4);
                    } else {
                        qh6Var = (qh6) u4f.g(parcel, readInt4, qh6.CREATOR);
                    }
                }
                u4f.m(parcel, z10);
                return new ph6(status, qh6Var);
            case 4:
                int z11 = u4f.z(parcel);
                be1 be1Var = null;
                UserAddress userAddress = null;
                b88 b88Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = u4f.h(parcel, readInt5);
                            break;
                        case 2:
                            be1Var = (be1) u4f.g(parcel, readInt5, be1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) u4f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            b88Var = (b88) u4f.g(parcel, readInt5, b88.CREATOR);
                            break;
                        case 5:
                            str11 = u4f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = u4f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = u4f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = u4f.a(parcel, readInt5);
                            break;
                        default:
                            u4f.y(parcel, readInt5);
                            break;
                    }
                }
                u4f.m(parcel, z11);
                t68 t68Var = new t68();
                t68Var.a = str9;
                t68Var.b = be1Var;
                t68Var.c = userAddress;
                t68Var.d = b88Var;
                t68Var.e = str11;
                t68Var.f = bundle2;
                t68Var.h = str12;
                t68Var.n = bundle3;
                return t68Var;
            case 5:
                int z12 = u4f.z(parcel);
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
                            arrayList2 = u4f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = u4f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = u4f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = u4f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = u4f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = u4f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = u4f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = u4f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = u4f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = u4f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = u4f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = u4f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = u4f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = u4f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = u4f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = u4f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = u4f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = u4f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = u4f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = u4f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = u4f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = u4f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = u4f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = u4f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = u4f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = u4f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = u4f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = u4f.u(parcel, readInt6);
                            break;
                        case ds7.S /* 30 */:
                            i34 = u4f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = u4f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = u4f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = u4f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = u4f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = u4f.n(parcel, readInt6);
                            break;
                        default:
                            u4f.y(parcel, readInt6);
                            break;
                    }
                }
                u4f.m(parcel, z12);
                return new jt7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = u4f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = u4f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = u4f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        u4f.y(parcel, readInt7);
                    } else {
                        z17 = u4f.n(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z15);
                return new itf(i7, z16, z17);
            case 7:
                int z18 = u4f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        u4f.y(parcel, readInt8);
                    } else {
                        z6 = u4f.n(parcel, readInt8);
                    }
                }
                u4f.m(parcel, z18);
                return new dtf(z6);
            case 8:
                int z19 = u4f.z(parcel);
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
                            z20 = u4f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = u4f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = u4f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = u4f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = u4f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = u4f.n(parcel, readInt9);
                            break;
                        default:
                            u4f.y(parcel, readInt9);
                            break;
                    }
                }
                u4f.m(parcel, z19);
                return new qh6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = u4f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                tpa tpaVar = null;
                ArrayList arrayList3 = null;
                c88 c88Var = null;
                j8c j8cVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = u4f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = u4f.n(parcel, readInt10);
                            break;
                        case 3:
                            ce1Var = (ce1) u4f.g(parcel, readInt10, ce1.CREATOR);
                            break;
                        case 4:
                            z28 = u4f.n(parcel, readInt10);
                            break;
                        case 5:
                            tpaVar = (tpa) u4f.g(parcel, readInt10, tpa.CREATOR);
                            break;
                        case 6:
                            arrayList3 = u4f.e(parcel, readInt10);
                            break;
                        case 7:
                            c88Var = (c88) u4f.g(parcel, readInt10, c88.CREATOR);
                            break;
                        case '\b':
                            j8cVar = (j8c) u4f.g(parcel, readInt10, j8c.CREATOR);
                            break;
                        case '\t':
                            z = u4f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = u4f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = u4f.a(parcel, readInt10);
                            break;
                        default:
                            u4f.y(parcel, readInt10);
                            break;
                    }
                }
                u4f.m(parcel, z26);
                u68 u68Var = new u68();
                u68Var.a = z5;
                u68Var.b = z27;
                u68Var.c = ce1Var;
                u68Var.d = z28;
                u68Var.e = tpaVar;
                u68Var.f = arrayList3;
                u68Var.h = c88Var;
                u68Var.n = j8cVar;
                u68Var.r = z;
                u68Var.s = str14;
                u68Var.w = bundle4;
                return u68Var;
            case 10:
                int z29 = u4f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                mld mldVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = u4f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = u4f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = u4f.u(parcel, readInt11);
                            break;
                        case 5:
                            isVar = (is) u4f.g(parcel, readInt11, is.CREATOR);
                            break;
                        case 6:
                            i38 = u4f.u(parcel, readInt11);
                            break;
                        case 7:
                            mldVar = (mld) u4f.g(parcel, readInt11, mld.CREATOR);
                            break;
                        case '\b':
                            d2 = u4f.q(parcel, readInt11);
                            break;
                        default:
                            u4f.y(parcel, readInt11);
                            break;
                    }
                }
                u4f.m(parcel, z29);
                wgd wgdVar = new wgd();
                wgdVar.a = d;
                wgdVar.b = z4;
                wgdVar.c = i37;
                wgdVar.d = isVar;
                wgdVar.e = i38;
                wgdVar.f = mldVar;
                wgdVar.h = d2;
                return wgdVar;
            case 11:
                int z30 = u4f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        u4f.y(parcel, readInt12);
                    } else {
                        j = u4f.w(parcel, readInt12);
                    }
                }
                u4f.m(parcel, z30);
                return new xgd(j);
            case 12:
                int z31 = u4f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = u4f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = u4f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = u4f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        u4f.y(parcel, readInt13);
                    } else {
                        j4 = u4f.w(parcel, readInt13);
                    }
                }
                u4f.m(parcel, z31);
                return new fhd(i39, i40, j3, j4);
            case 13:
                int z32 = u4f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = u4f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        u4f.y(parcel, readInt14);
                    } else {
                        str8 = u4f.h(parcel, readInt14);
                    }
                }
                u4f.m(parcel, z32);
                b88 b88Var2 = new b88();
                b88Var2.a = i6;
                b88Var2.b = str8;
                return b88Var2;
            case 14:
                int z33 = u4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        u4f.y(parcel, readInt15);
                    } else {
                        z3 = u4f.n(parcel, readInt15);
                    }
                }
                u4f.m(parcel, z33);
                return new jhd(z3);
            case 15:
                int z34 = u4f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = u4f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        u4f.y(parcel, readInt16);
                    } else {
                        bundle = u4f.a(parcel, readInt16);
                    }
                }
                u4f.m(parcel, z34);
                c88 c88Var2 = new c88();
                c88Var2.a = i5;
                c88Var2.b = bundle;
                return c88Var2;
            case 16:
                int z35 = u4f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        u4f.y(parcel, readInt17);
                    } else {
                        z2 = u4f.n(parcel, readInt17);
                    }
                }
                u4f.m(parcel, z35);
                return new q45(z2);
            case 17:
                int z36 = u4f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = u4f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = u4f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = u4f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = u4f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        u4f.y(parcel, readInt18);
                    } else {
                        i43 = u4f.u(parcel, readInt18);
                    }
                }
                u4f.m(parcel, z36);
                return new ls9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = u4f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        u4f.y(parcel, readInt19);
                    } else {
                        str7 = u4f.h(parcel, readInt19);
                    }
                }
                u4f.m(parcel, z39);
                return new cid(str7);
            case 19:
                int z40 = u4f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = u4f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = u4f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = u4f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        u4f.y(parcel, readInt20);
                    } else {
                        i4 = u4f.u(parcel, readInt20);
                    }
                }
                u4f.m(parcel, z40);
                return new nid(bArr2 == null ? null : xle.o(bArr2.length, bArr2), bArr3 == null ? null : xle.o(bArr3.length, bArr3), bArr4 != null ? xle.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = u4f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = u4f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = u4f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = u4f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        u4f.y(parcel, readInt21);
                    } else {
                        i44 = u4f.u(parcel, readInt21);
                    }
                }
                u4f.m(parcel, z41);
                return new vid(i3, i44, str6, str15);
            case 21:
                int z42 = u4f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        u4f.y(parcel, readInt22);
                    } else {
                        bArr = u4f.c(parcel, readInt22);
                    }
                }
                u4f.m(parcel, z42);
                return new gjd(bArr);
            case 22:
                int z43 = u4f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        u4f.y(parcel, readInt23);
                    } else {
                        arrayList = u4f.j(parcel, readInt23);
                    }
                }
                u4f.m(parcel, z43);
                tpa tpaVar2 = new tpa();
                tpaVar2.a = arrayList;
                return tpaVar2;
            case 23:
                int z44 = u4f.z(parcel);
                i39 i39Var = null;
                l39 l39Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                b60 b60Var = null;
                Integer num2 = null;
                yzb yzbVar = null;
                String str16 = null;
                u50 u50Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            i39Var = (i39) u4f.g(parcel, readInt24, i39.CREATOR);
                            break;
                        case 3:
                            l39Var = (l39) u4f.g(parcel, readInt24, l39.CREATOR);
                            break;
                        case 4:
                            bArr5 = u4f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = u4f.l(parcel, readInt24, h39.CREATOR);
                            break;
                        case 6:
                            int x = u4f.x(parcel, readInt24);
                            if (x != 0) {
                                u4f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = u4f.l(parcel, readInt24, g39.CREATOR);
                            break;
                        case '\b':
                            b60Var = (b60) u4f.g(parcel, readInt24, b60.CREATOR);
                            break;
                        case '\t':
                            num2 = u4f.v(parcel, readInt24);
                            break;
                        case '\n':
                            yzbVar = (yzb) u4f.g(parcel, readInt24, yzb.CREATOR);
                            break;
                        case 11:
                            str16 = u4f.h(parcel, readInt24);
                            break;
                        case '\f':
                            u50Var = (u50) u4f.g(parcel, readInt24, u50.CREATOR);
                            break;
                        case '\r':
                            str17 = u4f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) u4f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt24);
                            break;
                    }
                }
                u4f.m(parcel, z44);
                return new f39(i39Var, l39Var, bArr5, arrayList4, d3, arrayList5, b60Var, num2, yzbVar, str16, u50Var, str17, resultReceiver);
            case 24:
                int z45 = u4f.z(parcel);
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
                            str18 = u4f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = u4f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = u4f.b(parcel, readInt25);
                            break;
                        case 4:
                            y50Var = (y50) u4f.g(parcel, readInt25, y50.CREATOR);
                            break;
                        case 5:
                            x50Var = (x50) u4f.g(parcel, readInt25, x50.CREATOR);
                            break;
                        case 6:
                            z50Var = (z50) u4f.g(parcel, readInt25, z50.CREATOR);
                            break;
                        case 7:
                            v50Var = (v50) u4f.g(parcel, readInt25, v50.CREATOR);
                            break;
                        case '\b':
                            str20 = u4f.h(parcel, readInt25);
                            break;
                        case '\t':
                            u4f.h(parcel, readInt25);
                            break;
                        default:
                            u4f.y(parcel, readInt25);
                            break;
                    }
                }
                u4f.m(parcel, z45);
                return new d39(str18, str19, bArr6, y50Var, x50Var, z50Var, v50Var, str20);
            case 25:
                int z46 = u4f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = u4f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = u4f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        u4f.y(parcel, readInt26);
                    } else {
                        str21 = u4f.h(parcel, readInt26);
                    }
                }
                u4f.m(parcel, z46);
                j8c j8cVar2 = new j8c();
                j8cVar2.a = i2;
                j8cVar2.b = str5;
                j8cVar2.c = str21;
                return j8cVar2;
            case 26:
                int z47 = u4f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = u4f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        u4f.y(parcel, readInt27);
                    } else {
                        arrayList6 = u4f.l(parcel, readInt27, hke.CREATOR);
                    }
                }
                u4f.m(parcel, z47);
                return new zjd(str4, arrayList6);
            case 27:
                int z48 = u4f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = u4f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = u4f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        u4f.y(parcel, readInt28);
                    } else {
                        arrayList7 = u4f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                u4f.m(parcel, z48);
                return new g39(str3, bArr7, arrayList7);
            case 28:
                int z49 = u4f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = u4f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        u4f.y(parcel, readInt29);
                    } else {
                        num3 = u4f.v(parcel, readInt29);
                    }
                }
                u4f.m(parcel, z49);
                return new h39(str2, num3.intValue());
            default:
                int z50 = u4f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = u4f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = u4f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        u4f.y(parcel, readInt30);
                    } else {
                        str23 = u4f.h(parcel, readInt30);
                    }
                }
                u4f.m(parcel, z50);
                return new i39(str, str22, str23);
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
                return new ph6[i];
            case 4:
                return new t68[i];
            case 5:
                return new jt7[i];
            case 6:
                return new itf[i];
            case 7:
                return new dtf[i];
            case 8:
                return new qh6[i];
            case 9:
                return new u68[i];
            case 10:
                return new wgd[i];
            case 11:
                return new xgd[i];
            case 12:
                return new fhd[i];
            case 13:
                return new b88[i];
            case 14:
                return new jhd[i];
            case 15:
                return new c88[i];
            case 16:
                return new q45[i];
            case 17:
                return new ls9[i];
            case 18:
                return new cid[i];
            case 19:
                return new nid[i];
            case 20:
                return new vid[i];
            case 21:
                return new gjd[i];
            case 22:
                return new tpa[i];
            case 23:
                return new f39[i];
            case 24:
                return new d39[i];
            case 25:
                return new j8c[i];
            case 26:
                return new zjd[i];
            case 27:
                return new g39[i];
            case 28:
                return new h39[i];
            default:
                return new i39[i];
        }
    }
}
