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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jig implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jig(byte b) {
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
        kt ktVar = null;
        yd1 yd1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = z8i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = z8i.u(parcel, readInt);
                    } else if (c != 3) {
                        z8i.y(parcel, readInt);
                    } else {
                        strArr = z8i.i(parcel, readInt);
                    }
                }
                z8i.m(parcel, z7);
                fg0 fg0Var = new fg0();
                fg0Var.a = i;
                fg0Var.b = strArr;
                return fg0Var;
            case 1:
                int z8 = z8i.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        z8i.y(parcel, readInt2);
                    } else {
                        intent = (Intent) z8i.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                z8i.m(parcel, z8);
                return new hj2(intent);
            case 2:
                int z9 = z8i.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = z8i.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = z8i.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) z8i.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = z8i.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        z8i.y(parcel, readInt3);
                    } else {
                        num = z8i.v(parcel, readInt3);
                    }
                }
                z8i.m(parcel, z9);
                return new ks2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = z8i.z(parcel);
                lf6 lf6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) z8i.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        z8i.y(parcel, readInt4);
                    } else {
                        lf6Var = (lf6) z8i.g(parcel, readInt4, lf6.CREATOR);
                    }
                }
                z8i.m(parcel, z10);
                return new kf6(status, lf6Var);
            case 4:
                int z11 = z8i.z(parcel);
                xd1 xd1Var = null;
                UserAddress userAddress = null;
                c68 c68Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = z8i.h(parcel, readInt5);
                            break;
                        case 2:
                            xd1Var = (xd1) z8i.g(parcel, readInt5, xd1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) z8i.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            c68Var = (c68) z8i.g(parcel, readInt5, c68.CREATOR);
                            break;
                        case 5:
                            str11 = z8i.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = z8i.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = z8i.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = z8i.a(parcel, readInt5);
                            break;
                        default:
                            z8i.y(parcel, readInt5);
                            break;
                    }
                }
                z8i.m(parcel, z11);
                a58 a58Var = new a58();
                a58Var.a = str9;
                a58Var.b = xd1Var;
                a58Var.c = userAddress;
                a58Var.d = c68Var;
                a58Var.e = str11;
                a58Var.f = bundle2;
                a58Var.h = str12;
                a58Var.n = bundle3;
                return a58Var;
            case 5:
                int z12 = z8i.z(parcel);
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
                            arrayList2 = z8i.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = z8i.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = z8i.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = z8i.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = z8i.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = z8i.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = z8i.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = z8i.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = z8i.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = z8i.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = z8i.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = z8i.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = z8i.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = z8i.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = z8i.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = z8i.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = z8i.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = z8i.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = z8i.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = z8i.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = z8i.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = z8i.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = z8i.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = z8i.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = z8i.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = z8i.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = z8i.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = z8i.u(parcel, readInt6);
                            break;
                        case jq7.S /* 30 */:
                            i34 = z8i.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = z8i.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = z8i.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = z8i.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = z8i.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = z8i.n(parcel, readInt6);
                            break;
                        default:
                            z8i.y(parcel, readInt6);
                            break;
                    }
                }
                z8i.m(parcel, z12);
                return new pr7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = z8i.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = z8i.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = z8i.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        z8i.y(parcel, readInt7);
                    } else {
                        z17 = z8i.n(parcel, readInt7);
                    }
                }
                z8i.m(parcel, z15);
                return new zui(i7, z16, z17);
            case 7:
                int z18 = z8i.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        z8i.y(parcel, readInt8);
                    } else {
                        z6 = z8i.n(parcel, readInt8);
                    }
                }
                z8i.m(parcel, z18);
                return new uui(z6);
            case 8:
                int z19 = z8i.z(parcel);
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
                            z20 = z8i.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = z8i.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = z8i.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = z8i.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = z8i.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = z8i.n(parcel, readInt9);
                            break;
                        default:
                            z8i.y(parcel, readInt9);
                            break;
                    }
                }
                z8i.m(parcel, z19);
                return new lf6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = z8i.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                xha xhaVar = null;
                ArrayList arrayList3 = null;
                d68 d68Var = null;
                d9f d9fVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = z8i.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = z8i.n(parcel, readInt10);
                            break;
                        case 3:
                            yd1Var = (yd1) z8i.g(parcel, readInt10, yd1.CREATOR);
                            break;
                        case 4:
                            z28 = z8i.n(parcel, readInt10);
                            break;
                        case 5:
                            xhaVar = (xha) z8i.g(parcel, readInt10, xha.CREATOR);
                            break;
                        case 6:
                            arrayList3 = z8i.e(parcel, readInt10);
                            break;
                        case 7:
                            d68Var = (d68) z8i.g(parcel, readInt10, d68.CREATOR);
                            break;
                        case '\b':
                            d9fVar = (d9f) z8i.g(parcel, readInt10, d9f.CREATOR);
                            break;
                        case '\t':
                            z = z8i.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = z8i.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = z8i.a(parcel, readInt10);
                            break;
                        default:
                            z8i.y(parcel, readInt10);
                            break;
                    }
                }
                z8i.m(parcel, z26);
                b58 b58Var = new b58();
                b58Var.a = z5;
                b58Var.b = z27;
                b58Var.c = yd1Var;
                b58Var.d = z28;
                b58Var.e = xhaVar;
                b58Var.f = arrayList3;
                b58Var.h = d68Var;
                b58Var.n = d9fVar;
                b58Var.r = z;
                b58Var.s = str14;
                b58Var.w = bundle4;
                return b58Var;
            case 10:
                int z29 = z8i.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                ong ongVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = z8i.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = z8i.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = z8i.u(parcel, readInt11);
                            break;
                        case 5:
                            ktVar = (kt) z8i.g(parcel, readInt11, kt.CREATOR);
                            break;
                        case 6:
                            i38 = z8i.u(parcel, readInt11);
                            break;
                        case 7:
                            ongVar = (ong) z8i.g(parcel, readInt11, ong.CREATOR);
                            break;
                        case '\b':
                            d2 = z8i.q(parcel, readInt11);
                            break;
                        default:
                            z8i.y(parcel, readInt11);
                            break;
                    }
                }
                z8i.m(parcel, z29);
                bjg bjgVar = new bjg();
                bjgVar.a = d;
                bjgVar.b = z4;
                bjgVar.c = i37;
                bjgVar.d = ktVar;
                bjgVar.e = i38;
                bjgVar.f = ongVar;
                bjgVar.h = d2;
                return bjgVar;
            case 11:
                int z30 = z8i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        z8i.y(parcel, readInt12);
                    } else {
                        j = z8i.w(parcel, readInt12);
                    }
                }
                z8i.m(parcel, z30);
                return new cjg(j);
            case 12:
                int z31 = z8i.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = z8i.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = z8i.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = z8i.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        z8i.y(parcel, readInt13);
                    } else {
                        j4 = z8i.w(parcel, readInt13);
                    }
                }
                z8i.m(parcel, z31);
                return new kjg(i39, i40, j3, j4);
            case 13:
                int z32 = z8i.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = z8i.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        z8i.y(parcel, readInt14);
                    } else {
                        str8 = z8i.h(parcel, readInt14);
                    }
                }
                z8i.m(parcel, z32);
                c68 c68Var2 = new c68();
                c68Var2.a = i6;
                c68Var2.b = str8;
                return c68Var2;
            case 14:
                int z33 = z8i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        z8i.y(parcel, readInt15);
                    } else {
                        z3 = z8i.n(parcel, readInt15);
                    }
                }
                z8i.m(parcel, z33);
                return new njg(z3);
            case 15:
                int z34 = z8i.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = z8i.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        z8i.y(parcel, readInt16);
                    } else {
                        bundle = z8i.a(parcel, readInt16);
                    }
                }
                z8i.m(parcel, z34);
                d68 d68Var2 = new d68();
                d68Var2.a = i5;
                d68Var2.b = bundle;
                return d68Var2;
            case 16:
                int z35 = z8i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        z8i.y(parcel, readInt17);
                    } else {
                        z2 = z8i.n(parcel, readInt17);
                    }
                }
                z8i.m(parcel, z35);
                return new d45(z2);
            case 17:
                int z36 = z8i.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = z8i.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = z8i.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = z8i.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = z8i.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        z8i.y(parcel, readInt18);
                    } else {
                        i43 = z8i.u(parcel, readInt18);
                    }
                }
                z8i.m(parcel, z36);
                return new nm9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = z8i.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        z8i.y(parcel, readInt19);
                    } else {
                        str7 = z8i.h(parcel, readInt19);
                    }
                }
                z8i.m(parcel, z39);
                return new ekg(str7);
            case 19:
                int z40 = z8i.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = z8i.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = z8i.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = z8i.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        z8i.y(parcel, readInt20);
                    } else {
                        i4 = z8i.u(parcel, readInt20);
                    }
                }
                z8i.m(parcel, z40);
                return new pkg(bArr2 == null ? null : tnh.o(bArr2.length, bArr2), bArr3 == null ? null : tnh.o(bArr3.length, bArr3), bArr4 != null ? tnh.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = z8i.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = z8i.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = z8i.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = z8i.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        z8i.y(parcel, readInt21);
                    } else {
                        i44 = z8i.u(parcel, readInt21);
                    }
                }
                z8i.m(parcel, z41);
                return new xkg(i3, i44, str6, str15);
            case 21:
                int z42 = z8i.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        z8i.y(parcel, readInt22);
                    } else {
                        bArr = z8i.c(parcel, readInt22);
                    }
                }
                z8i.m(parcel, z42);
                return new ilg(bArr);
            case 22:
                int z43 = z8i.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        z8i.y(parcel, readInt23);
                    } else {
                        arrayList = z8i.j(parcel, readInt23);
                    }
                }
                z8i.m(parcel, z43);
                xha xhaVar2 = new xha();
                xhaVar2.a = arrayList;
                return xhaVar2;
            case 23:
                int z44 = z8i.z(parcel);
                oz8 oz8Var = null;
                rz8 rz8Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                a70 a70Var = null;
                Integer num2 = null;
                f1f f1fVar = null;
                String str16 = null;
                t60 t60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            oz8Var = (oz8) z8i.g(parcel, readInt24, oz8.CREATOR);
                            break;
                        case 3:
                            rz8Var = (rz8) z8i.g(parcel, readInt24, rz8.CREATOR);
                            break;
                        case 4:
                            bArr5 = z8i.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = z8i.l(parcel, readInt24, nz8.CREATOR);
                            break;
                        case 6:
                            int x = z8i.x(parcel, readInt24);
                            if (x != 0) {
                                z8i.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = z8i.l(parcel, readInt24, mz8.CREATOR);
                            break;
                        case '\b':
                            a70Var = (a70) z8i.g(parcel, readInt24, a70.CREATOR);
                            break;
                        case '\t':
                            num2 = z8i.v(parcel, readInt24);
                            break;
                        case '\n':
                            f1fVar = (f1f) z8i.g(parcel, readInt24, f1f.CREATOR);
                            break;
                        case 11:
                            str16 = z8i.h(parcel, readInt24);
                            break;
                        case '\f':
                            t60Var = (t60) z8i.g(parcel, readInt24, t60.CREATOR);
                            break;
                        case '\r':
                            str17 = z8i.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) z8i.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt24);
                            break;
                    }
                }
                z8i.m(parcel, z44);
                return new lz8(oz8Var, rz8Var, bArr5, arrayList4, d3, arrayList5, a70Var, num2, f1fVar, str16, t60Var, str17, resultReceiver);
            case 24:
                int z45 = z8i.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                x60 x60Var = null;
                w60 w60Var = null;
                y60 y60Var = null;
                u60 u60Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = z8i.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = z8i.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = z8i.b(parcel, readInt25);
                            break;
                        case 4:
                            x60Var = (x60) z8i.g(parcel, readInt25, x60.CREATOR);
                            break;
                        case 5:
                            w60Var = (w60) z8i.g(parcel, readInt25, w60.CREATOR);
                            break;
                        case 6:
                            y60Var = (y60) z8i.g(parcel, readInt25, y60.CREATOR);
                            break;
                        case 7:
                            u60Var = (u60) z8i.g(parcel, readInt25, u60.CREATOR);
                            break;
                        case '\b':
                            str20 = z8i.h(parcel, readInt25);
                            break;
                        case '\t':
                            z8i.h(parcel, readInt25);
                            break;
                        default:
                            z8i.y(parcel, readInt25);
                            break;
                    }
                }
                z8i.m(parcel, z45);
                return new jz8(str18, str19, bArr6, x60Var, w60Var, y60Var, u60Var, str20);
            case 25:
                int z46 = z8i.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = z8i.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = z8i.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        z8i.y(parcel, readInt26);
                    } else {
                        str21 = z8i.h(parcel, readInt26);
                    }
                }
                z8i.m(parcel, z46);
                d9f d9fVar2 = new d9f();
                d9fVar2.a = i2;
                d9fVar2.b = str5;
                d9fVar2.c = str21;
                return d9fVar2;
            case 26:
                int z47 = z8i.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = z8i.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        z8i.y(parcel, readInt27);
                    } else {
                        arrayList6 = z8i.l(parcel, readInt27, dmh.CREATOR);
                    }
                }
                z8i.m(parcel, z47);
                return new dmg(str4, arrayList6);
            case 27:
                int z48 = z8i.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = z8i.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = z8i.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        z8i.y(parcel, readInt28);
                    } else {
                        arrayList7 = z8i.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                z8i.m(parcel, z48);
                return new mz8(str3, bArr7, arrayList7);
            case 28:
                int z49 = z8i.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = z8i.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        z8i.y(parcel, readInt29);
                    } else {
                        num3 = z8i.v(parcel, readInt29);
                    }
                }
                z8i.m(parcel, z49);
                return new nz8(str2, num3.intValue());
            default:
                int z50 = z8i.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = z8i.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = z8i.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        z8i.y(parcel, readInt30);
                    } else {
                        str23 = z8i.h(parcel, readInt30);
                    }
                }
                z8i.m(parcel, z50);
                return new oz8(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fg0[i];
            case 1:
                return new hj2[i];
            case 2:
                return new ks2[i];
            case 3:
                return new kf6[i];
            case 4:
                return new a58[i];
            case 5:
                return new pr7[i];
            case 6:
                return new zui[i];
            case 7:
                return new uui[i];
            case 8:
                return new lf6[i];
            case 9:
                return new b58[i];
            case 10:
                return new bjg[i];
            case 11:
                return new cjg[i];
            case 12:
                return new kjg[i];
            case 13:
                return new c68[i];
            case 14:
                return new njg[i];
            case 15:
                return new d68[i];
            case 16:
                return new d45[i];
            case 17:
                return new nm9[i];
            case 18:
                return new ekg[i];
            case 19:
                return new pkg[i];
            case 20:
                return new xkg[i];
            case 21:
                return new ilg[i];
            case 22:
                return new xha[i];
            case 23:
                return new lz8[i];
            case 24:
                return new jz8[i];
            case 25:
                return new d9f[i];
            case 26:
                return new dmg[i];
            case 27:
                return new mz8[i];
            case 28:
                return new nz8[i];
            default:
                return new oz8[i];
        }
    }
}
