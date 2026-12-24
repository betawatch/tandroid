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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sxd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sxd(byte b) {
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
        hg1 hg1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = tmf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = tmf.u(parcel, readInt);
                    } else if (c != 3) {
                        tmf.y(parcel, readInt);
                    } else {
                        strArr = tmf.i(parcel, readInt);
                    }
                }
                tmf.m(parcel, z7);
                ih0 ih0Var = new ih0();
                ih0Var.a = i;
                ih0Var.b = strArr;
                return ih0Var;
            case 1:
                int z8 = tmf.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        tmf.y(parcel, readInt2);
                    } else {
                        intent = (Intent) tmf.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                tmf.m(parcel, z8);
                return new mo2(intent);
            case 2:
                int z9 = tmf.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = tmf.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = tmf.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) tmf.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = tmf.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        tmf.y(parcel, readInt3);
                    } else {
                        num = tmf.v(parcel, readInt3);
                    }
                }
                tmf.m(parcel, z9);
                return new vx2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = tmf.z(parcel);
                ar6 ar6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) tmf.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        tmf.y(parcel, readInt4);
                    } else {
                        ar6Var = (ar6) tmf.g(parcel, readInt4, ar6.CREATOR);
                    }
                }
                tmf.m(parcel, z10);
                return new zq6(status, ar6Var);
            case 4:
                int z11 = tmf.z(parcel);
                gg1 gg1Var = null;
                UserAddress userAddress = null;
                zj8 zj8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = tmf.h(parcel, readInt5);
                            break;
                        case 2:
                            gg1Var = (gg1) tmf.g(parcel, readInt5, gg1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) tmf.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            zj8Var = (zj8) tmf.g(parcel, readInt5, zj8.CREATOR);
                            break;
                        case 5:
                            str11 = tmf.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = tmf.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = tmf.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = tmf.a(parcel, readInt5);
                            break;
                        default:
                            tmf.y(parcel, readInt5);
                            break;
                    }
                }
                tmf.m(parcel, z11);
                qi8 qi8Var = new qi8();
                qi8Var.a = str9;
                qi8Var.b = gg1Var;
                qi8Var.c = userAddress;
                qi8Var.d = zj8Var;
                qi8Var.e = str11;
                qi8Var.f = bundle2;
                qi8Var.h = str12;
                qi8Var.n = bundle3;
                return qi8Var;
            case 5:
                int z12 = tmf.z(parcel);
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
                            arrayList2 = tmf.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = tmf.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = tmf.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = tmf.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = tmf.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = tmf.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = tmf.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = tmf.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = tmf.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = tmf.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = tmf.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = tmf.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = tmf.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = tmf.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = tmf.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = tmf.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = tmf.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = tmf.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = tmf.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = tmf.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = tmf.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = tmf.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = tmf.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = tmf.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = tmf.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = tmf.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = tmf.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = tmf.u(parcel, readInt6);
                            break;
                        case j38.S /* 30 */:
                            i34 = tmf.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = tmf.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = tmf.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = tmf.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = tmf.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = tmf.n(parcel, readInt6);
                            break;
                        default:
                            tmf.y(parcel, readInt6);
                            break;
                    }
                }
                tmf.m(parcel, z12);
                return new p48(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = tmf.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = tmf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = tmf.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        tmf.y(parcel, readInt7);
                    } else {
                        z17 = tmf.n(parcel, readInt7);
                    }
                }
                tmf.m(parcel, z15);
                return new nag(i7, z16, z17);
            case 7:
                int z18 = tmf.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        tmf.y(parcel, readInt8);
                    } else {
                        z6 = tmf.n(parcel, readInt8);
                    }
                }
                tmf.m(parcel, z18);
                return new iag(z6);
            case 8:
                int z19 = tmf.z(parcel);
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
                            z20 = tmf.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = tmf.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = tmf.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = tmf.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = tmf.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = tmf.n(parcel, readInt9);
                            break;
                        default:
                            tmf.y(parcel, readInt9);
                            break;
                    }
                }
                tmf.m(parcel, z19);
                return new ar6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = tmf.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                y2b y2bVar = null;
                ArrayList arrayList3 = null;
                ak8 ak8Var = null;
                jnc jncVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = tmf.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = tmf.n(parcel, readInt10);
                            break;
                        case 3:
                            hg1Var = (hg1) tmf.g(parcel, readInt10, hg1.CREATOR);
                            break;
                        case 4:
                            z28 = tmf.n(parcel, readInt10);
                            break;
                        case 5:
                            y2bVar = (y2b) tmf.g(parcel, readInt10, y2b.CREATOR);
                            break;
                        case 6:
                            arrayList3 = tmf.e(parcel, readInt10);
                            break;
                        case 7:
                            ak8Var = (ak8) tmf.g(parcel, readInt10, ak8.CREATOR);
                            break;
                        case '\b':
                            jncVar = (jnc) tmf.g(parcel, readInt10, jnc.CREATOR);
                            break;
                        case '\t':
                            z = tmf.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = tmf.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = tmf.a(parcel, readInt10);
                            break;
                        default:
                            tmf.y(parcel, readInt10);
                            break;
                    }
                }
                tmf.m(parcel, z26);
                ri8 ri8Var = new ri8();
                ri8Var.a = z5;
                ri8Var.b = z27;
                ri8Var.c = hg1Var;
                ri8Var.d = z28;
                ri8Var.e = y2bVar;
                ri8Var.f = arrayList3;
                ri8Var.h = ak8Var;
                ri8Var.n = jncVar;
                ri8Var.r = z;
                ri8Var.s = str14;
                ri8Var.w = bundle4;
                return ri8Var;
            case 10:
                int z29 = tmf.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                v2e v2eVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = tmf.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = tmf.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = tmf.u(parcel, readInt11);
                            break;
                        case 5:
                            xtVar = (xt) tmf.g(parcel, readInt11, xt.CREATOR);
                            break;
                        case 6:
                            i38 = tmf.u(parcel, readInt11);
                            break;
                        case 7:
                            v2eVar = (v2e) tmf.g(parcel, readInt11, v2e.CREATOR);
                            break;
                        case '\b':
                            d2 = tmf.q(parcel, readInt11);
                            break;
                        default:
                            tmf.y(parcel, readInt11);
                            break;
                    }
                }
                tmf.m(parcel, z29);
                kyd kydVar = new kyd();
                kydVar.a = d;
                kydVar.b = z4;
                kydVar.c = i37;
                kydVar.d = xtVar;
                kydVar.e = i38;
                kydVar.f = v2eVar;
                kydVar.h = d2;
                return kydVar;
            case 11:
                int z30 = tmf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        tmf.y(parcel, readInt12);
                    } else {
                        j = tmf.w(parcel, readInt12);
                    }
                }
                tmf.m(parcel, z30);
                return new lyd(j);
            case 12:
                int z31 = tmf.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = tmf.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = tmf.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = tmf.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        tmf.y(parcel, readInt13);
                    } else {
                        j4 = tmf.w(parcel, readInt13);
                    }
                }
                tmf.m(parcel, z31);
                return new tyd(i39, i40, j3, j4);
            case 13:
                int z32 = tmf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = tmf.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        tmf.y(parcel, readInt14);
                    } else {
                        str8 = tmf.h(parcel, readInt14);
                    }
                }
                tmf.m(parcel, z32);
                zj8 zj8Var2 = new zj8();
                zj8Var2.a = i6;
                zj8Var2.b = str8;
                return zj8Var2;
            case 14:
                int z33 = tmf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        tmf.y(parcel, readInt15);
                    } else {
                        z3 = tmf.n(parcel, readInt15);
                    }
                }
                tmf.m(parcel, z33);
                return new wyd(z3);
            case 15:
                int z34 = tmf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = tmf.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        tmf.y(parcel, readInt16);
                    } else {
                        bundle = tmf.a(parcel, readInt16);
                    }
                }
                tmf.m(parcel, z34);
                ak8 ak8Var2 = new ak8();
                ak8Var2.a = i5;
                ak8Var2.b = bundle;
                return ak8Var2;
            case 16:
                int z35 = tmf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        tmf.y(parcel, readInt17);
                    } else {
                        z2 = tmf.n(parcel, readInt17);
                    }
                }
                tmf.m(parcel, z35);
                return new cd5(z2);
            case 17:
                int z36 = tmf.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = tmf.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = tmf.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = tmf.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = tmf.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        tmf.y(parcel, readInt18);
                    } else {
                        i43 = tmf.u(parcel, readInt18);
                    }
                }
                tmf.m(parcel, z36);
                return new o4a(i41, i42, i43, z37, z38);
            case 18:
                int z39 = tmf.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        tmf.y(parcel, readInt19);
                    } else {
                        str7 = tmf.h(parcel, readInt19);
                    }
                }
                tmf.m(parcel, z39);
                return new nzd(str7);
            case 19:
                int z40 = tmf.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = tmf.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = tmf.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = tmf.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        tmf.y(parcel, readInt20);
                    } else {
                        i4 = tmf.u(parcel, readInt20);
                    }
                }
                tmf.m(parcel, z40);
                return new yzd(bArr2 == null ? null : e3f.o(bArr2.length, bArr2), bArr3 == null ? null : e3f.o(bArr3.length, bArr3), bArr4 != null ? e3f.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = tmf.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = tmf.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = tmf.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = tmf.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        tmf.y(parcel, readInt21);
                    } else {
                        i44 = tmf.u(parcel, readInt21);
                    }
                }
                tmf.m(parcel, z41);
                return new g0e(i3, i44, str6, str15);
            case 21:
                int z42 = tmf.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        tmf.y(parcel, readInt22);
                    } else {
                        bArr = tmf.c(parcel, readInt22);
                    }
                }
                tmf.m(parcel, z42);
                return new r0e(bArr);
            case 22:
                int z43 = tmf.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        tmf.y(parcel, readInt23);
                    } else {
                        arrayList = tmf.j(parcel, readInt23);
                    }
                }
                tmf.m(parcel, z43);
                y2b y2bVar2 = new y2b();
                y2bVar2.a = arrayList;
                return y2bVar2;
            case 23:
                int z44 = tmf.z(parcel);
                qf9 qf9Var = null;
                tf9 tf9Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                y70 y70Var = null;
                Integer num2 = null;
                afc afcVar = null;
                String str16 = null;
                r70 r70Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            qf9Var = (qf9) tmf.g(parcel, readInt24, qf9.CREATOR);
                            break;
                        case 3:
                            tf9Var = (tf9) tmf.g(parcel, readInt24, tf9.CREATOR);
                            break;
                        case 4:
                            bArr5 = tmf.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = tmf.l(parcel, readInt24, pf9.CREATOR);
                            break;
                        case 6:
                            int x = tmf.x(parcel, readInt24);
                            if (x != 0) {
                                tmf.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = tmf.l(parcel, readInt24, of9.CREATOR);
                            break;
                        case '\b':
                            y70Var = (y70) tmf.g(parcel, readInt24, y70.CREATOR);
                            break;
                        case '\t':
                            num2 = tmf.v(parcel, readInt24);
                            break;
                        case '\n':
                            afcVar = (afc) tmf.g(parcel, readInt24, afc.CREATOR);
                            break;
                        case 11:
                            str16 = tmf.h(parcel, readInt24);
                            break;
                        case '\f':
                            r70Var = (r70) tmf.g(parcel, readInt24, r70.CREATOR);
                            break;
                        case '\r':
                            str17 = tmf.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) tmf.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt24);
                            break;
                    }
                }
                tmf.m(parcel, z44);
                return new nf9(qf9Var, tf9Var, bArr5, arrayList4, d3, arrayList5, y70Var, num2, afcVar, str16, r70Var, str17, resultReceiver);
            case 24:
                int z45 = tmf.z(parcel);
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
                            str18 = tmf.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = tmf.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = tmf.b(parcel, readInt25);
                            break;
                        case 4:
                            v70Var = (v70) tmf.g(parcel, readInt25, v70.CREATOR);
                            break;
                        case 5:
                            u70Var = (u70) tmf.g(parcel, readInt25, u70.CREATOR);
                            break;
                        case 6:
                            w70Var = (w70) tmf.g(parcel, readInt25, w70.CREATOR);
                            break;
                        case 7:
                            s70Var = (s70) tmf.g(parcel, readInt25, s70.CREATOR);
                            break;
                        case '\b':
                            str20 = tmf.h(parcel, readInt25);
                            break;
                        case '\t':
                            tmf.h(parcel, readInt25);
                            break;
                        default:
                            tmf.y(parcel, readInt25);
                            break;
                    }
                }
                tmf.m(parcel, z45);
                return new lf9(str18, str19, bArr6, v70Var, u70Var, w70Var, s70Var, str20);
            case 25:
                int z46 = tmf.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = tmf.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = tmf.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        tmf.y(parcel, readInt26);
                    } else {
                        str21 = tmf.h(parcel, readInt26);
                    }
                }
                tmf.m(parcel, z46);
                jnc jncVar2 = new jnc();
                jncVar2.a = i2;
                jncVar2.b = str5;
                jncVar2.c = str21;
                return jncVar2;
            case 26:
                int z47 = tmf.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = tmf.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        tmf.y(parcel, readInt27);
                    } else {
                        arrayList6 = tmf.l(parcel, readInt27, o1f.CREATOR);
                    }
                }
                tmf.m(parcel, z47);
                return new k1e(str4, arrayList6);
            case 27:
                int z48 = tmf.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = tmf.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = tmf.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        tmf.y(parcel, readInt28);
                    } else {
                        arrayList7 = tmf.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                tmf.m(parcel, z48);
                return new of9(str3, bArr7, arrayList7);
            case 28:
                int z49 = tmf.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = tmf.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        tmf.y(parcel, readInt29);
                    } else {
                        num3 = tmf.v(parcel, readInt29);
                    }
                }
                tmf.m(parcel, z49);
                return new pf9(str2, num3.intValue());
            default:
                int z50 = tmf.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = tmf.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = tmf.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        tmf.y(parcel, readInt30);
                    } else {
                        str23 = tmf.h(parcel, readInt30);
                    }
                }
                tmf.m(parcel, z50);
                return new qf9(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ih0[i];
            case 1:
                return new mo2[i];
            case 2:
                return new vx2[i];
            case 3:
                return new zq6[i];
            case 4:
                return new qi8[i];
            case 5:
                return new p48[i];
            case 6:
                return new nag[i];
            case 7:
                return new iag[i];
            case 8:
                return new ar6[i];
            case 9:
                return new ri8[i];
            case 10:
                return new kyd[i];
            case 11:
                return new lyd[i];
            case 12:
                return new tyd[i];
            case 13:
                return new zj8[i];
            case 14:
                return new wyd[i];
            case 15:
                return new ak8[i];
            case 16:
                return new cd5[i];
            case 17:
                return new o4a[i];
            case 18:
                return new nzd[i];
            case 19:
                return new yzd[i];
            case 20:
                return new g0e[i];
            case 21:
                return new r0e[i];
            case 22:
                return new y2b[i];
            case 23:
                return new nf9[i];
            case 24:
                return new lf9[i];
            case 25:
                return new jnc[i];
            case 26:
                return new k1e[i];
            case 27:
                return new of9[i];
            case 28:
                return new pf9[i];
            default:
                return new qf9[i];
        }
    }
}
