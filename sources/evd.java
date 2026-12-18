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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class evd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ evd(byte b) {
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
        ws wsVar = null;
        hf1 hf1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = gkf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = gkf.u(parcel, readInt);
                    } else if (c != 3) {
                        gkf.y(parcel, readInt);
                    } else {
                        strArr = gkf.i(parcel, readInt);
                    }
                }
                gkf.m(parcel, z7);
                hg0 hg0Var = new hg0();
                hg0Var.a = i;
                hg0Var.b = strArr;
                return hg0Var;
            case 1:
                int z8 = gkf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        gkf.y(parcel, readInt2);
                    } else {
                        intent = (Intent) gkf.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                gkf.m(parcel, z8);
                return new jn2(intent);
            case 2:
                int z9 = gkf.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = gkf.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = gkf.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) gkf.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = gkf.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        gkf.y(parcel, readInt3);
                    } else {
                        num = gkf.v(parcel, readInt3);
                    }
                }
                gkf.m(parcel, z9);
                return new sw2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = gkf.z(parcel);
                rp6 rp6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) gkf.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        gkf.y(parcel, readInt4);
                    } else {
                        rp6Var = (rp6) gkf.g(parcel, readInt4, rp6.CREATOR);
                    }
                }
                gkf.m(parcel, z10);
                return new qp6(status, rp6Var);
            case 4:
                int z11 = gkf.z(parcel);
                gf1 gf1Var = null;
                UserAddress userAddress = null;
                mi8 mi8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = gkf.h(parcel, readInt5);
                            break;
                        case 2:
                            gf1Var = (gf1) gkf.g(parcel, readInt5, gf1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) gkf.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            mi8Var = (mi8) gkf.g(parcel, readInt5, mi8.CREATOR);
                            break;
                        case 5:
                            str11 = gkf.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = gkf.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = gkf.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = gkf.a(parcel, readInt5);
                            break;
                        default:
                            gkf.y(parcel, readInt5);
                            break;
                    }
                }
                gkf.m(parcel, z11);
                eh8 eh8Var = new eh8();
                eh8Var.a = str9;
                eh8Var.b = gf1Var;
                eh8Var.c = userAddress;
                eh8Var.d = mi8Var;
                eh8Var.e = str11;
                eh8Var.f = bundle2;
                eh8Var.h = str12;
                eh8Var.n = bundle3;
                return eh8Var;
            case 5:
                int z12 = gkf.z(parcel);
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
                            arrayList2 = gkf.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = gkf.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = gkf.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = gkf.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = gkf.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = gkf.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = gkf.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = gkf.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = gkf.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = gkf.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = gkf.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = gkf.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = gkf.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = gkf.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = gkf.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = gkf.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = gkf.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = gkf.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = gkf.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = gkf.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = gkf.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = gkf.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = gkf.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = gkf.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = gkf.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = gkf.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = gkf.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = gkf.u(parcel, readInt6);
                            break;
                        case v18.S /* 30 */:
                            i34 = gkf.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = gkf.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = gkf.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = gkf.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = gkf.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = gkf.n(parcel, readInt6);
                            break;
                        default:
                            gkf.y(parcel, readInt6);
                            break;
                    }
                }
                gkf.m(parcel, z12);
                return new b38(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = gkf.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = gkf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = gkf.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        gkf.y(parcel, readInt7);
                    } else {
                        z17 = gkf.n(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z15);
                return new b8g(i7, z16, z17);
            case 7:
                int z18 = gkf.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        gkf.y(parcel, readInt8);
                    } else {
                        z6 = gkf.n(parcel, readInt8);
                    }
                }
                gkf.m(parcel, z18);
                return new w7g(z6);
            case 8:
                int z19 = gkf.z(parcel);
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
                            z20 = gkf.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = gkf.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = gkf.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = gkf.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = gkf.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = gkf.n(parcel, readInt9);
                            break;
                        default:
                            gkf.y(parcel, readInt9);
                            break;
                    }
                }
                gkf.m(parcel, z19);
                return new rp6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = gkf.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                k1b k1bVar = null;
                ArrayList arrayList3 = null;
                ni8 ni8Var = null;
                flc flcVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = gkf.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = gkf.n(parcel, readInt10);
                            break;
                        case 3:
                            hf1Var = (hf1) gkf.g(parcel, readInt10, hf1.CREATOR);
                            break;
                        case 4:
                            z28 = gkf.n(parcel, readInt10);
                            break;
                        case 5:
                            k1bVar = (k1b) gkf.g(parcel, readInt10, k1b.CREATOR);
                            break;
                        case 6:
                            arrayList3 = gkf.e(parcel, readInt10);
                            break;
                        case 7:
                            ni8Var = (ni8) gkf.g(parcel, readInt10, ni8.CREATOR);
                            break;
                        case '\b':
                            flcVar = (flc) gkf.g(parcel, readInt10, flc.CREATOR);
                            break;
                        case '\t':
                            z = gkf.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = gkf.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = gkf.a(parcel, readInt10);
                            break;
                        default:
                            gkf.y(parcel, readInt10);
                            break;
                    }
                }
                gkf.m(parcel, z26);
                fh8 fh8Var = new fh8();
                fh8Var.a = z5;
                fh8Var.b = z27;
                fh8Var.c = hf1Var;
                fh8Var.d = z28;
                fh8Var.e = k1bVar;
                fh8Var.f = arrayList3;
                fh8Var.h = ni8Var;
                fh8Var.n = flcVar;
                fh8Var.r = z;
                fh8Var.s = str14;
                fh8Var.w = bundle4;
                return fh8Var;
            case 10:
                int z29 = gkf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                h0e h0eVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = gkf.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = gkf.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = gkf.u(parcel, readInt11);
                            break;
                        case 5:
                            wsVar = (ws) gkf.g(parcel, readInt11, ws.CREATOR);
                            break;
                        case 6:
                            i38 = gkf.u(parcel, readInt11);
                            break;
                        case 7:
                            h0eVar = (h0e) gkf.g(parcel, readInt11, h0e.CREATOR);
                            break;
                        case '\b':
                            d2 = gkf.q(parcel, readInt11);
                            break;
                        default:
                            gkf.y(parcel, readInt11);
                            break;
                    }
                }
                gkf.m(parcel, z29);
                wvd wvdVar = new wvd();
                wvdVar.a = d;
                wvdVar.b = z4;
                wvdVar.c = i37;
                wvdVar.d = wsVar;
                wvdVar.e = i38;
                wvdVar.f = h0eVar;
                wvdVar.h = d2;
                return wvdVar;
            case 11:
                int z30 = gkf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        gkf.y(parcel, readInt12);
                    } else {
                        j = gkf.w(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z30);
                return new xvd(j);
            case 12:
                int z31 = gkf.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = gkf.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = gkf.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = gkf.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        gkf.y(parcel, readInt13);
                    } else {
                        j4 = gkf.w(parcel, readInt13);
                    }
                }
                gkf.m(parcel, z31);
                return new fwd(i39, i40, j3, j4);
            case 13:
                int z32 = gkf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = gkf.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        gkf.y(parcel, readInt14);
                    } else {
                        str8 = gkf.h(parcel, readInt14);
                    }
                }
                gkf.m(parcel, z32);
                mi8 mi8Var2 = new mi8();
                mi8Var2.a = i6;
                mi8Var2.b = str8;
                return mi8Var2;
            case 14:
                int z33 = gkf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        gkf.y(parcel, readInt15);
                    } else {
                        z3 = gkf.n(parcel, readInt15);
                    }
                }
                gkf.m(parcel, z33);
                return new iwd(z3);
            case 15:
                int z34 = gkf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = gkf.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        gkf.y(parcel, readInt16);
                    } else {
                        bundle = gkf.a(parcel, readInt16);
                    }
                }
                gkf.m(parcel, z34);
                ni8 ni8Var2 = new ni8();
                ni8Var2.a = i5;
                ni8Var2.b = bundle;
                return ni8Var2;
            case 16:
                int z35 = gkf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        gkf.y(parcel, readInt17);
                    } else {
                        z2 = gkf.n(parcel, readInt17);
                    }
                }
                gkf.m(parcel, z35);
                return new tb5(z2);
            case 17:
                int z36 = gkf.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = gkf.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = gkf.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = gkf.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = gkf.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        gkf.y(parcel, readInt18);
                    } else {
                        i43 = gkf.u(parcel, readInt18);
                    }
                }
                gkf.m(parcel, z36);
                return new z2a(i41, i42, i43, z37, z38);
            case 18:
                int z39 = gkf.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        gkf.y(parcel, readInt19);
                    } else {
                        str7 = gkf.h(parcel, readInt19);
                    }
                }
                gkf.m(parcel, z39);
                return new zwd(str7);
            case 19:
                int z40 = gkf.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = gkf.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = gkf.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = gkf.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        gkf.y(parcel, readInt20);
                    } else {
                        i4 = gkf.u(parcel, readInt20);
                    }
                }
                gkf.m(parcel, z40);
                return new kxd(bArr2 == null ? null : q0f.o(bArr2.length, bArr2), bArr3 == null ? null : q0f.o(bArr3.length, bArr3), bArr4 != null ? q0f.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = gkf.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = gkf.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = gkf.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = gkf.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        gkf.y(parcel, readInt21);
                    } else {
                        i44 = gkf.u(parcel, readInt21);
                    }
                }
                gkf.m(parcel, z41);
                return new sxd(i3, i44, str6, str15);
            case 21:
                int z42 = gkf.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        gkf.y(parcel, readInt22);
                    } else {
                        bArr = gkf.c(parcel, readInt22);
                    }
                }
                gkf.m(parcel, z42);
                return new dyd(bArr);
            case 22:
                int z43 = gkf.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        gkf.y(parcel, readInt23);
                    } else {
                        arrayList = gkf.j(parcel, readInt23);
                    }
                }
                gkf.m(parcel, z43);
                k1b k1bVar2 = new k1b();
                k1bVar2.a = arrayList;
                return k1bVar2;
            case 23:
                int z44 = gkf.z(parcel);
                yd9 yd9Var = null;
                be9 be9Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                y60 y60Var = null;
                Integer num2 = null;
                ucc uccVar = null;
                String str16 = null;
                r60 r60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            yd9Var = (yd9) gkf.g(parcel, readInt24, yd9.CREATOR);
                            break;
                        case 3:
                            be9Var = (be9) gkf.g(parcel, readInt24, be9.CREATOR);
                            break;
                        case 4:
                            bArr5 = gkf.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = gkf.l(parcel, readInt24, xd9.CREATOR);
                            break;
                        case 6:
                            int x = gkf.x(parcel, readInt24);
                            if (x != 0) {
                                gkf.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = gkf.l(parcel, readInt24, wd9.CREATOR);
                            break;
                        case '\b':
                            y60Var = (y60) gkf.g(parcel, readInt24, y60.CREATOR);
                            break;
                        case '\t':
                            num2 = gkf.v(parcel, readInt24);
                            break;
                        case '\n':
                            uccVar = (ucc) gkf.g(parcel, readInt24, ucc.CREATOR);
                            break;
                        case 11:
                            str16 = gkf.h(parcel, readInt24);
                            break;
                        case '\f':
                            r60Var = (r60) gkf.g(parcel, readInt24, r60.CREATOR);
                            break;
                        case '\r':
                            str17 = gkf.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) gkf.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt24);
                            break;
                    }
                }
                gkf.m(parcel, z44);
                return new vd9(yd9Var, be9Var, bArr5, arrayList4, d3, arrayList5, y60Var, num2, uccVar, str16, r60Var, str17, resultReceiver);
            case 24:
                int z45 = gkf.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                v60 v60Var = null;
                u60 u60Var = null;
                w60 w60Var = null;
                s60 s60Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = gkf.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = gkf.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = gkf.b(parcel, readInt25);
                            break;
                        case 4:
                            v60Var = (v60) gkf.g(parcel, readInt25, v60.CREATOR);
                            break;
                        case 5:
                            u60Var = (u60) gkf.g(parcel, readInt25, u60.CREATOR);
                            break;
                        case 6:
                            w60Var = (w60) gkf.g(parcel, readInt25, w60.CREATOR);
                            break;
                        case 7:
                            s60Var = (s60) gkf.g(parcel, readInt25, s60.CREATOR);
                            break;
                        case '\b':
                            str20 = gkf.h(parcel, readInt25);
                            break;
                        case '\t':
                            gkf.h(parcel, readInt25);
                            break;
                        default:
                            gkf.y(parcel, readInt25);
                            break;
                    }
                }
                gkf.m(parcel, z45);
                return new td9(str18, str19, bArr6, v60Var, u60Var, w60Var, s60Var, str20);
            case 25:
                int z46 = gkf.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = gkf.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = gkf.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        gkf.y(parcel, readInt26);
                    } else {
                        str21 = gkf.h(parcel, readInt26);
                    }
                }
                gkf.m(parcel, z46);
                flc flcVar2 = new flc();
                flcVar2.a = i2;
                flcVar2.b = str5;
                flcVar2.c = str21;
                return flcVar2;
            case 26:
                int z47 = gkf.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = gkf.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        gkf.y(parcel, readInt27);
                    } else {
                        arrayList6 = gkf.l(parcel, readInt27, aze.CREATOR);
                    }
                }
                gkf.m(parcel, z47);
                return new wyd(str4, arrayList6);
            case 27:
                int z48 = gkf.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = gkf.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = gkf.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        gkf.y(parcel, readInt28);
                    } else {
                        arrayList7 = gkf.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                gkf.m(parcel, z48);
                return new wd9(str3, bArr7, arrayList7);
            case 28:
                int z49 = gkf.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = gkf.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        gkf.y(parcel, readInt29);
                    } else {
                        num3 = gkf.v(parcel, readInt29);
                    }
                }
                gkf.m(parcel, z49);
                return new xd9(str2, num3.intValue());
            default:
                int z50 = gkf.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = gkf.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = gkf.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        gkf.y(parcel, readInt30);
                    } else {
                        str23 = gkf.h(parcel, readInt30);
                    }
                }
                gkf.m(parcel, z50);
                return new yd9(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hg0[i];
            case 1:
                return new jn2[i];
            case 2:
                return new sw2[i];
            case 3:
                return new qp6[i];
            case 4:
                return new eh8[i];
            case 5:
                return new b38[i];
            case 6:
                return new b8g[i];
            case 7:
                return new w7g[i];
            case 8:
                return new rp6[i];
            case 9:
                return new fh8[i];
            case 10:
                return new wvd[i];
            case 11:
                return new xvd[i];
            case 12:
                return new fwd[i];
            case 13:
                return new mi8[i];
            case 14:
                return new iwd[i];
            case 15:
                return new ni8[i];
            case 16:
                return new tb5[i];
            case 17:
                return new z2a[i];
            case 18:
                return new zwd[i];
            case 19:
                return new kxd[i];
            case 20:
                return new sxd[i];
            case 21:
                return new dyd[i];
            case 22:
                return new k1b[i];
            case 23:
                return new vd9[i];
            case 24:
                return new td9[i];
            case 25:
                return new flc[i];
            case 26:
                return new wyd[i];
            case 27:
                return new wd9[i];
            case 28:
                return new xd9[i];
            default:
                return new yd9[i];
        }
    }
}
