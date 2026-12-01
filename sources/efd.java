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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class efd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ efd(byte b) {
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
        vr vrVar = null;
        qd1 qd1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = w3f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = w3f.u(parcel, readInt);
                    } else if (c != 3) {
                        w3f.y(parcel, readInt);
                    } else {
                        strArr = w3f.i(parcel, readInt);
                    }
                }
                w3f.m(parcel, z7);
                xe0 xe0Var = new xe0();
                xe0Var.a = i;
                xe0Var.b = strArr;
                return xe0Var;
            case 1:
                int z8 = w3f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        w3f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) w3f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                w3f.m(parcel, z8);
                return new yk2(intent);
            case 2:
                int z9 = w3f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = w3f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = w3f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) w3f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = w3f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        w3f.y(parcel, readInt3);
                    } else {
                        num = w3f.v(parcel, readInt3);
                    }
                }
                w3f.m(parcel, z9);
                return new zt2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = w3f.z(parcel);
                xg6 xg6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) w3f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        w3f.y(parcel, readInt4);
                    } else {
                        xg6Var = (xg6) w3f.g(parcel, readInt4, xg6.CREATOR);
                    }
                }
                w3f.m(parcel, z10);
                return new wg6(status, xg6Var);
            case 4:
                int z11 = w3f.z(parcel);
                pd1 pd1Var = null;
                UserAddress userAddress = null;
                l78 l78Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = w3f.h(parcel, readInt5);
                            break;
                        case 2:
                            pd1Var = (pd1) w3f.g(parcel, readInt5, pd1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) w3f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            l78Var = (l78) w3f.g(parcel, readInt5, l78.CREATOR);
                            break;
                        case 5:
                            str11 = w3f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = w3f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = w3f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = w3f.a(parcel, readInt5);
                            break;
                        default:
                            w3f.y(parcel, readInt5);
                            break;
                    }
                }
                w3f.m(parcel, z11);
                c68 c68Var = new c68();
                c68Var.a = str9;
                c68Var.b = pd1Var;
                c68Var.c = userAddress;
                c68Var.d = l78Var;
                c68Var.e = str11;
                c68Var.f = bundle2;
                c68Var.h = str12;
                c68Var.n = bundle3;
                return c68Var;
            case 5:
                int z12 = w3f.z(parcel);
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
                            arrayList2 = w3f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = w3f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = w3f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = w3f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = w3f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = w3f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = w3f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = w3f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = w3f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = w3f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = w3f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = w3f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = w3f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = w3f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = w3f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = w3f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = w3f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = w3f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = w3f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = w3f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = w3f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = w3f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = w3f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = w3f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = w3f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = w3f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = w3f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = w3f.u(parcel, readInt6);
                            break;
                        case nr7.S /* 30 */:
                            i34 = w3f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = w3f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = w3f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = w3f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = w3f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = w3f.n(parcel, readInt6);
                            break;
                        default:
                            w3f.y(parcel, readInt6);
                            break;
                    }
                }
                w3f.m(parcel, z12);
                return new ts7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = w3f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = w3f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = w3f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        w3f.y(parcel, readInt7);
                    } else {
                        z17 = w3f.n(parcel, readInt7);
                    }
                }
                w3f.m(parcel, z15);
                return new isf(i7, z16, z17);
            case 7:
                int z18 = w3f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        w3f.y(parcel, readInt8);
                    } else {
                        z6 = w3f.n(parcel, readInt8);
                    }
                }
                w3f.m(parcel, z18);
                return new dsf(z6);
            case 8:
                int z19 = w3f.z(parcel);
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
                            z20 = w3f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = w3f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = w3f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = w3f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = w3f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = w3f.n(parcel, readInt9);
                            break;
                        default:
                            w3f.y(parcel, readInt9);
                            break;
                    }
                }
                w3f.m(parcel, z19);
                return new xg6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = w3f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                epa epaVar = null;
                ArrayList arrayList3 = null;
                m78 m78Var = null;
                p7c p7cVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = w3f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = w3f.n(parcel, readInt10);
                            break;
                        case 3:
                            qd1Var = (qd1) w3f.g(parcel, readInt10, qd1.CREATOR);
                            break;
                        case 4:
                            z28 = w3f.n(parcel, readInt10);
                            break;
                        case 5:
                            epaVar = (epa) w3f.g(parcel, readInt10, epa.CREATOR);
                            break;
                        case 6:
                            arrayList3 = w3f.e(parcel, readInt10);
                            break;
                        case 7:
                            m78Var = (m78) w3f.g(parcel, readInt10, m78.CREATOR);
                            break;
                        case '\b':
                            p7cVar = (p7c) w3f.g(parcel, readInt10, p7c.CREATOR);
                            break;
                        case '\t':
                            z = w3f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = w3f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = w3f.a(parcel, readInt10);
                            break;
                        default:
                            w3f.y(parcel, readInt10);
                            break;
                    }
                }
                w3f.m(parcel, z26);
                d68 d68Var = new d68();
                d68Var.a = z5;
                d68Var.b = z27;
                d68Var.c = qd1Var;
                d68Var.d = z28;
                d68Var.e = epaVar;
                d68Var.f = arrayList3;
                d68Var.h = m78Var;
                d68Var.n = p7cVar;
                d68Var.r = z;
                d68Var.s = str14;
                d68Var.w = bundle4;
                return d68Var;
            case 10:
                int z29 = w3f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                mkd mkdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = w3f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = w3f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = w3f.u(parcel, readInt11);
                            break;
                        case 5:
                            vrVar = (vr) w3f.g(parcel, readInt11, vr.CREATOR);
                            break;
                        case 6:
                            i38 = w3f.u(parcel, readInt11);
                            break;
                        case 7:
                            mkdVar = (mkd) w3f.g(parcel, readInt11, mkd.CREATOR);
                            break;
                        case '\b':
                            d2 = w3f.q(parcel, readInt11);
                            break;
                        default:
                            w3f.y(parcel, readInt11);
                            break;
                    }
                }
                w3f.m(parcel, z29);
                xfd xfdVar = new xfd();
                xfdVar.a = d;
                xfdVar.b = z4;
                xfdVar.c = i37;
                xfdVar.d = vrVar;
                xfdVar.e = i38;
                xfdVar.f = mkdVar;
                xfdVar.h = d2;
                return xfdVar;
            case 11:
                int z30 = w3f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        w3f.y(parcel, readInt12);
                    } else {
                        j = w3f.w(parcel, readInt12);
                    }
                }
                w3f.m(parcel, z30);
                return new yfd(j);
            case 12:
                int z31 = w3f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = w3f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = w3f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = w3f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        w3f.y(parcel, readInt13);
                    } else {
                        j4 = w3f.w(parcel, readInt13);
                    }
                }
                w3f.m(parcel, z31);
                return new ggd(i39, i40, j3, j4);
            case 13:
                int z32 = w3f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = w3f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        w3f.y(parcel, readInt14);
                    } else {
                        str8 = w3f.h(parcel, readInt14);
                    }
                }
                w3f.m(parcel, z32);
                l78 l78Var2 = new l78();
                l78Var2.a = i6;
                l78Var2.b = str8;
                return l78Var2;
            case 14:
                int z33 = w3f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        w3f.y(parcel, readInt15);
                    } else {
                        z3 = w3f.n(parcel, readInt15);
                    }
                }
                w3f.m(parcel, z33);
                return new kgd(z3);
            case 15:
                int z34 = w3f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = w3f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        w3f.y(parcel, readInt16);
                    } else {
                        bundle = w3f.a(parcel, readInt16);
                    }
                }
                w3f.m(parcel, z34);
                m78 m78Var2 = new m78();
                m78Var2.a = i5;
                m78Var2.b = bundle;
                return m78Var2;
            case 16:
                int z35 = w3f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        w3f.y(parcel, readInt17);
                    } else {
                        z2 = w3f.n(parcel, readInt17);
                    }
                }
                w3f.m(parcel, z35);
                return new x35(z2);
            case 17:
                int z36 = w3f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = w3f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = w3f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = w3f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = w3f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        w3f.y(parcel, readInt18);
                    } else {
                        i43 = w3f.u(parcel, readInt18);
                    }
                }
                w3f.m(parcel, z36);
                return new ur9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = w3f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        w3f.y(parcel, readInt19);
                    } else {
                        str7 = w3f.h(parcel, readInt19);
                    }
                }
                w3f.m(parcel, z39);
                return new dhd(str7);
            case 19:
                int z40 = w3f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = w3f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = w3f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = w3f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        w3f.y(parcel, readInt20);
                    } else {
                        i4 = w3f.u(parcel, readInt20);
                    }
                }
                w3f.m(parcel, z40);
                return new ohd(bArr2 == null ? null : yke.o(bArr2.length, bArr2), bArr3 == null ? null : yke.o(bArr3.length, bArr3), bArr4 != null ? yke.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = w3f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = w3f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = w3f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = w3f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        w3f.y(parcel, readInt21);
                    } else {
                        i44 = w3f.u(parcel, readInt21);
                    }
                }
                w3f.m(parcel, z41);
                return new whd(i3, i44, str6, str15);
            case 21:
                int z42 = w3f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        w3f.y(parcel, readInt22);
                    } else {
                        bArr = w3f.c(parcel, readInt22);
                    }
                }
                w3f.m(parcel, z42);
                return new hid(bArr);
            case 22:
                int z43 = w3f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        w3f.y(parcel, readInt23);
                    } else {
                        arrayList = w3f.j(parcel, readInt23);
                    }
                }
                w3f.m(parcel, z43);
                epa epaVar2 = new epa();
                epaVar2.a = arrayList;
                return epaVar2;
            case 23:
                int z44 = w3f.z(parcel);
                r29 r29Var = null;
                u29 u29Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                o50 o50Var = null;
                Integer num2 = null;
                ezb ezbVar = null;
                String str16 = null;
                h50 h50Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            r29Var = (r29) w3f.g(parcel, readInt24, r29.CREATOR);
                            break;
                        case 3:
                            u29Var = (u29) w3f.g(parcel, readInt24, u29.CREATOR);
                            break;
                        case 4:
                            bArr5 = w3f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = w3f.l(parcel, readInt24, q29.CREATOR);
                            break;
                        case 6:
                            int x = w3f.x(parcel, readInt24);
                            if (x != 0) {
                                w3f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = w3f.l(parcel, readInt24, p29.CREATOR);
                            break;
                        case '\b':
                            o50Var = (o50) w3f.g(parcel, readInt24, o50.CREATOR);
                            break;
                        case '\t':
                            num2 = w3f.v(parcel, readInt24);
                            break;
                        case '\n':
                            ezbVar = (ezb) w3f.g(parcel, readInt24, ezb.CREATOR);
                            break;
                        case 11:
                            str16 = w3f.h(parcel, readInt24);
                            break;
                        case '\f':
                            h50Var = (h50) w3f.g(parcel, readInt24, h50.CREATOR);
                            break;
                        case '\r':
                            str17 = w3f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) w3f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt24);
                            break;
                    }
                }
                w3f.m(parcel, z44);
                return new o29(r29Var, u29Var, bArr5, arrayList4, d3, arrayList5, o50Var, num2, ezbVar, str16, h50Var, str17, resultReceiver);
            case 24:
                int z45 = w3f.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                l50 l50Var = null;
                k50 k50Var = null;
                m50 m50Var = null;
                i50 i50Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = w3f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = w3f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = w3f.b(parcel, readInt25);
                            break;
                        case 4:
                            l50Var = (l50) w3f.g(parcel, readInt25, l50.CREATOR);
                            break;
                        case 5:
                            k50Var = (k50) w3f.g(parcel, readInt25, k50.CREATOR);
                            break;
                        case 6:
                            m50Var = (m50) w3f.g(parcel, readInt25, m50.CREATOR);
                            break;
                        case 7:
                            i50Var = (i50) w3f.g(parcel, readInt25, i50.CREATOR);
                            break;
                        case '\b':
                            str20 = w3f.h(parcel, readInt25);
                            break;
                        case '\t':
                            w3f.h(parcel, readInt25);
                            break;
                        default:
                            w3f.y(parcel, readInt25);
                            break;
                    }
                }
                w3f.m(parcel, z45);
                return new m29(str18, str19, bArr6, l50Var, k50Var, m50Var, i50Var, str20);
            case 25:
                int z46 = w3f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = w3f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = w3f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        w3f.y(parcel, readInt26);
                    } else {
                        str21 = w3f.h(parcel, readInt26);
                    }
                }
                w3f.m(parcel, z46);
                p7c p7cVar2 = new p7c();
                p7cVar2.a = i2;
                p7cVar2.b = str5;
                p7cVar2.c = str21;
                return p7cVar2;
            case 26:
                int z47 = w3f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = w3f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        w3f.y(parcel, readInt27);
                    } else {
                        arrayList6 = w3f.l(parcel, readInt27, ije.CREATOR);
                    }
                }
                w3f.m(parcel, z47);
                return new ajd(str4, arrayList6);
            case 27:
                int z48 = w3f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = w3f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = w3f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        w3f.y(parcel, readInt28);
                    } else {
                        arrayList7 = w3f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                w3f.m(parcel, z48);
                return new p29(str3, bArr7, arrayList7);
            case 28:
                int z49 = w3f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = w3f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        w3f.y(parcel, readInt29);
                    } else {
                        num3 = w3f.v(parcel, readInt29);
                    }
                }
                w3f.m(parcel, z49);
                return new q29(str2, num3.intValue());
            default:
                int z50 = w3f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = w3f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = w3f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        w3f.y(parcel, readInt30);
                    } else {
                        str23 = w3f.h(parcel, readInt30);
                    }
                }
                w3f.m(parcel, z50);
                return new r29(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xe0[i];
            case 1:
                return new yk2[i];
            case 2:
                return new zt2[i];
            case 3:
                return new wg6[i];
            case 4:
                return new c68[i];
            case 5:
                return new ts7[i];
            case 6:
                return new isf[i];
            case 7:
                return new dsf[i];
            case 8:
                return new xg6[i];
            case 9:
                return new d68[i];
            case 10:
                return new xfd[i];
            case 11:
                return new yfd[i];
            case 12:
                return new ggd[i];
            case 13:
                return new l78[i];
            case 14:
                return new kgd[i];
            case 15:
                return new m78[i];
            case 16:
                return new x35[i];
            case 17:
                return new ur9[i];
            case 18:
                return new dhd[i];
            case 19:
                return new ohd[i];
            case 20:
                return new whd[i];
            case 21:
                return new hid[i];
            case 22:
                return new epa[i];
            case 23:
                return new o29[i];
            case 24:
                return new m29[i];
            case 25:
                return new p7c[i];
            case 26:
                return new ajd[i];
            case 27:
                return new p29[i];
            case 28:
                return new q29[i];
            default:
                return new r29[i];
        }
    }
}
