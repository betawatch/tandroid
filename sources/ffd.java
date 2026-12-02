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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ffd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ffd(byte b) {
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
                int z7 = x3f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = x3f.u(parcel, readInt);
                    } else if (c != 3) {
                        x3f.y(parcel, readInt);
                    } else {
                        strArr = x3f.i(parcel, readInt);
                    }
                }
                x3f.m(parcel, z7);
                xe0 xe0Var = new xe0();
                xe0Var.a = i;
                xe0Var.b = strArr;
                return xe0Var;
            case 1:
                int z8 = x3f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        x3f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) x3f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                x3f.m(parcel, z8);
                return new yk2(intent);
            case 2:
                int z9 = x3f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = x3f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = x3f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) x3f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = x3f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        x3f.y(parcel, readInt3);
                    } else {
                        num = x3f.v(parcel, readInt3);
                    }
                }
                x3f.m(parcel, z9);
                return new zt2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = x3f.z(parcel);
                wg6 wg6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) x3f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        x3f.y(parcel, readInt4);
                    } else {
                        wg6Var = (wg6) x3f.g(parcel, readInt4, wg6.CREATOR);
                    }
                }
                x3f.m(parcel, z10);
                return new vg6(status, wg6Var);
            case 4:
                int z11 = x3f.z(parcel);
                pd1 pd1Var = null;
                UserAddress userAddress = null;
                m78 m78Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = x3f.h(parcel, readInt5);
                            break;
                        case 2:
                            pd1Var = (pd1) x3f.g(parcel, readInt5, pd1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) x3f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            m78Var = (m78) x3f.g(parcel, readInt5, m78.CREATOR);
                            break;
                        case 5:
                            str11 = x3f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = x3f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = x3f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = x3f.a(parcel, readInt5);
                            break;
                        default:
                            x3f.y(parcel, readInt5);
                            break;
                    }
                }
                x3f.m(parcel, z11);
                e68 e68Var = new e68();
                e68Var.a = str9;
                e68Var.b = pd1Var;
                e68Var.c = userAddress;
                e68Var.d = m78Var;
                e68Var.e = str11;
                e68Var.f = bundle2;
                e68Var.h = str12;
                e68Var.n = bundle3;
                return e68Var;
            case 5:
                int z12 = x3f.z(parcel);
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
                            arrayList2 = x3f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = x3f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = x3f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = x3f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = x3f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = x3f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = x3f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = x3f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = x3f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = x3f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = x3f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = x3f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = x3f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = x3f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = x3f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = x3f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = x3f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = x3f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = x3f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = x3f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = x3f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = x3f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = x3f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = x3f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = x3f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = x3f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = x3f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = x3f.u(parcel, readInt6);
                            break;
                        case or7.S /* 30 */:
                            i34 = x3f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = x3f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = x3f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = x3f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = x3f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = x3f.n(parcel, readInt6);
                            break;
                        default:
                            x3f.y(parcel, readInt6);
                            break;
                    }
                }
                x3f.m(parcel, z12);
                return new us7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = x3f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = x3f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = x3f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        x3f.y(parcel, readInt7);
                    } else {
                        z17 = x3f.n(parcel, readInt7);
                    }
                }
                x3f.m(parcel, z15);
                return new jsf(i7, z16, z17);
            case 7:
                int z18 = x3f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        x3f.y(parcel, readInt8);
                    } else {
                        z6 = x3f.n(parcel, readInt8);
                    }
                }
                x3f.m(parcel, z18);
                return new esf(z6);
            case 8:
                int z19 = x3f.z(parcel);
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
                            z20 = x3f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = x3f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = x3f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = x3f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = x3f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = x3f.n(parcel, readInt9);
                            break;
                        default:
                            x3f.y(parcel, readInt9);
                            break;
                    }
                }
                x3f.m(parcel, z19);
                return new wg6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = x3f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                fpa fpaVar = null;
                ArrayList arrayList3 = null;
                n78 n78Var = null;
                r7c r7cVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = x3f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = x3f.n(parcel, readInt10);
                            break;
                        case 3:
                            qd1Var = (qd1) x3f.g(parcel, readInt10, qd1.CREATOR);
                            break;
                        case 4:
                            z28 = x3f.n(parcel, readInt10);
                            break;
                        case 5:
                            fpaVar = (fpa) x3f.g(parcel, readInt10, fpa.CREATOR);
                            break;
                        case 6:
                            arrayList3 = x3f.e(parcel, readInt10);
                            break;
                        case 7:
                            n78Var = (n78) x3f.g(parcel, readInt10, n78.CREATOR);
                            break;
                        case '\b':
                            r7cVar = (r7c) x3f.g(parcel, readInt10, r7c.CREATOR);
                            break;
                        case '\t':
                            z = x3f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = x3f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = x3f.a(parcel, readInt10);
                            break;
                        default:
                            x3f.y(parcel, readInt10);
                            break;
                    }
                }
                x3f.m(parcel, z26);
                f68 f68Var = new f68();
                f68Var.a = z5;
                f68Var.b = z27;
                f68Var.c = qd1Var;
                f68Var.d = z28;
                f68Var.e = fpaVar;
                f68Var.f = arrayList3;
                f68Var.h = n78Var;
                f68Var.n = r7cVar;
                f68Var.r = z;
                f68Var.s = str14;
                f68Var.w = bundle4;
                return f68Var;
            case 10:
                int z29 = x3f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                nkd nkdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = x3f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = x3f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = x3f.u(parcel, readInt11);
                            break;
                        case 5:
                            vrVar = (vr) x3f.g(parcel, readInt11, vr.CREATOR);
                            break;
                        case 6:
                            i38 = x3f.u(parcel, readInt11);
                            break;
                        case 7:
                            nkdVar = (nkd) x3f.g(parcel, readInt11, nkd.CREATOR);
                            break;
                        case '\b':
                            d2 = x3f.q(parcel, readInt11);
                            break;
                        default:
                            x3f.y(parcel, readInt11);
                            break;
                    }
                }
                x3f.m(parcel, z29);
                yfd yfdVar = new yfd();
                yfdVar.a = d;
                yfdVar.b = z4;
                yfdVar.c = i37;
                yfdVar.d = vrVar;
                yfdVar.e = i38;
                yfdVar.f = nkdVar;
                yfdVar.h = d2;
                return yfdVar;
            case 11:
                int z30 = x3f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        x3f.y(parcel, readInt12);
                    } else {
                        j = x3f.w(parcel, readInt12);
                    }
                }
                x3f.m(parcel, z30);
                return new zfd(j);
            case 12:
                int z31 = x3f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = x3f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = x3f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = x3f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        x3f.y(parcel, readInt13);
                    } else {
                        j4 = x3f.w(parcel, readInt13);
                    }
                }
                x3f.m(parcel, z31);
                return new hgd(i39, i40, j3, j4);
            case 13:
                int z32 = x3f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = x3f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        x3f.y(parcel, readInt14);
                    } else {
                        str8 = x3f.h(parcel, readInt14);
                    }
                }
                x3f.m(parcel, z32);
                m78 m78Var2 = new m78();
                m78Var2.a = i6;
                m78Var2.b = str8;
                return m78Var2;
            case 14:
                int z33 = x3f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        x3f.y(parcel, readInt15);
                    } else {
                        z3 = x3f.n(parcel, readInt15);
                    }
                }
                x3f.m(parcel, z33);
                return new lgd(z3);
            case 15:
                int z34 = x3f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = x3f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        x3f.y(parcel, readInt16);
                    } else {
                        bundle = x3f.a(parcel, readInt16);
                    }
                }
                x3f.m(parcel, z34);
                n78 n78Var2 = new n78();
                n78Var2.a = i5;
                n78Var2.b = bundle;
                return n78Var2;
            case 16:
                int z35 = x3f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        x3f.y(parcel, readInt17);
                    } else {
                        z2 = x3f.n(parcel, readInt17);
                    }
                }
                x3f.m(parcel, z35);
                return new w35(z2);
            case 17:
                int z36 = x3f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = x3f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = x3f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = x3f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = x3f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        x3f.y(parcel, readInt18);
                    } else {
                        i43 = x3f.u(parcel, readInt18);
                    }
                }
                x3f.m(parcel, z36);
                return new wr9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = x3f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        x3f.y(parcel, readInt19);
                    } else {
                        str7 = x3f.h(parcel, readInt19);
                    }
                }
                x3f.m(parcel, z39);
                return new ehd(str7);
            case 19:
                int z40 = x3f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = x3f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = x3f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = x3f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        x3f.y(parcel, readInt20);
                    } else {
                        i4 = x3f.u(parcel, readInt20);
                    }
                }
                x3f.m(parcel, z40);
                return new phd(bArr2 == null ? null : zke.o(bArr2.length, bArr2), bArr3 == null ? null : zke.o(bArr3.length, bArr3), bArr4 != null ? zke.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = x3f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = x3f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = x3f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = x3f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        x3f.y(parcel, readInt21);
                    } else {
                        i44 = x3f.u(parcel, readInt21);
                    }
                }
                x3f.m(parcel, z41);
                return new xhd(i3, i44, str6, str15);
            case 21:
                int z42 = x3f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        x3f.y(parcel, readInt22);
                    } else {
                        bArr = x3f.c(parcel, readInt22);
                    }
                }
                x3f.m(parcel, z42);
                return new iid(bArr);
            case 22:
                int z43 = x3f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        x3f.y(parcel, readInt23);
                    } else {
                        arrayList = x3f.j(parcel, readInt23);
                    }
                }
                x3f.m(parcel, z43);
                fpa fpaVar2 = new fpa();
                fpaVar2.a = arrayList;
                return fpaVar2;
            case 23:
                int z44 = x3f.z(parcel);
                s29 s29Var = null;
                v29 v29Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                o50 o50Var = null;
                Integer num2 = null;
                gzb gzbVar = null;
                String str16 = null;
                h50 h50Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            s29Var = (s29) x3f.g(parcel, readInt24, s29.CREATOR);
                            break;
                        case 3:
                            v29Var = (v29) x3f.g(parcel, readInt24, v29.CREATOR);
                            break;
                        case 4:
                            bArr5 = x3f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = x3f.l(parcel, readInt24, r29.CREATOR);
                            break;
                        case 6:
                            int x = x3f.x(parcel, readInt24);
                            if (x != 0) {
                                x3f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = x3f.l(parcel, readInt24, q29.CREATOR);
                            break;
                        case '\b':
                            o50Var = (o50) x3f.g(parcel, readInt24, o50.CREATOR);
                            break;
                        case '\t':
                            num2 = x3f.v(parcel, readInt24);
                            break;
                        case '\n':
                            gzbVar = (gzb) x3f.g(parcel, readInt24, gzb.CREATOR);
                            break;
                        case 11:
                            str16 = x3f.h(parcel, readInt24);
                            break;
                        case '\f':
                            h50Var = (h50) x3f.g(parcel, readInt24, h50.CREATOR);
                            break;
                        case '\r':
                            str17 = x3f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) x3f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt24);
                            break;
                    }
                }
                x3f.m(parcel, z44);
                return new p29(s29Var, v29Var, bArr5, arrayList4, d3, arrayList5, o50Var, num2, gzbVar, str16, h50Var, str17, resultReceiver);
            case 24:
                int z45 = x3f.z(parcel);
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
                            str18 = x3f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = x3f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = x3f.b(parcel, readInt25);
                            break;
                        case 4:
                            l50Var = (l50) x3f.g(parcel, readInt25, l50.CREATOR);
                            break;
                        case 5:
                            k50Var = (k50) x3f.g(parcel, readInt25, k50.CREATOR);
                            break;
                        case 6:
                            m50Var = (m50) x3f.g(parcel, readInt25, m50.CREATOR);
                            break;
                        case 7:
                            i50Var = (i50) x3f.g(parcel, readInt25, i50.CREATOR);
                            break;
                        case '\b':
                            str20 = x3f.h(parcel, readInt25);
                            break;
                        case '\t':
                            x3f.h(parcel, readInt25);
                            break;
                        default:
                            x3f.y(parcel, readInt25);
                            break;
                    }
                }
                x3f.m(parcel, z45);
                return new n29(str18, str19, bArr6, l50Var, k50Var, m50Var, i50Var, str20);
            case 25:
                int z46 = x3f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = x3f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = x3f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        x3f.y(parcel, readInt26);
                    } else {
                        str21 = x3f.h(parcel, readInt26);
                    }
                }
                x3f.m(parcel, z46);
                r7c r7cVar2 = new r7c();
                r7cVar2.a = i2;
                r7cVar2.b = str5;
                r7cVar2.c = str21;
                return r7cVar2;
            case 26:
                int z47 = x3f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = x3f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        x3f.y(parcel, readInt27);
                    } else {
                        arrayList6 = x3f.l(parcel, readInt27, jje.CREATOR);
                    }
                }
                x3f.m(parcel, z47);
                return new bjd(str4, arrayList6);
            case 27:
                int z48 = x3f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = x3f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = x3f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        x3f.y(parcel, readInt28);
                    } else {
                        arrayList7 = x3f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                x3f.m(parcel, z48);
                return new q29(str3, bArr7, arrayList7);
            case 28:
                int z49 = x3f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = x3f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        x3f.y(parcel, readInt29);
                    } else {
                        num3 = x3f.v(parcel, readInt29);
                    }
                }
                x3f.m(parcel, z49);
                return new r29(str2, num3.intValue());
            default:
                int z50 = x3f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = x3f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = x3f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        x3f.y(parcel, readInt30);
                    } else {
                        str23 = x3f.h(parcel, readInt30);
                    }
                }
                x3f.m(parcel, z50);
                return new s29(str, str22, str23);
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
                return new vg6[i];
            case 4:
                return new e68[i];
            case 5:
                return new us7[i];
            case 6:
                return new jsf[i];
            case 7:
                return new esf[i];
            case 8:
                return new wg6[i];
            case 9:
                return new f68[i];
            case 10:
                return new yfd[i];
            case 11:
                return new zfd[i];
            case 12:
                return new hgd[i];
            case 13:
                return new m78[i];
            case 14:
                return new lgd[i];
            case 15:
                return new n78[i];
            case 16:
                return new w35[i];
            case 17:
                return new wr9[i];
            case 18:
                return new ehd[i];
            case 19:
                return new phd[i];
            case 20:
                return new xhd[i];
            case 21:
                return new iid[i];
            case 22:
                return new fpa[i];
            case 23:
                return new p29[i];
            case 24:
                return new n29[i];
            case 25:
                return new r7c[i];
            case 26:
                return new bjd[i];
            case 27:
                return new q29[i];
            case 28:
                return new r29[i];
            default:
                return new s29[i];
        }
    }
}
