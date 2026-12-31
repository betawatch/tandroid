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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pig implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ pig(byte b) {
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
        ee1 ee1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = n8i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = n8i.u(parcel, readInt);
                    } else if (c != 3) {
                        n8i.y(parcel, readInt);
                    } else {
                        strArr = n8i.i(parcel, readInt);
                    }
                }
                n8i.m(parcel, z7);
                gg0 gg0Var = new gg0();
                gg0Var.a = i;
                gg0Var.b = strArr;
                return gg0Var;
            case 1:
                int z8 = n8i.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        n8i.y(parcel, readInt2);
                    } else {
                        intent = (Intent) n8i.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                n8i.m(parcel, z8);
                return new dk2(intent);
            case 2:
                int z9 = n8i.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = n8i.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = n8i.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) n8i.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = n8i.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        n8i.y(parcel, readInt3);
                    } else {
                        num = n8i.v(parcel, readInt3);
                    }
                }
                n8i.m(parcel, z9);
                return new gt2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = n8i.z(parcel);
                qh6 qh6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) n8i.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        n8i.y(parcel, readInt4);
                    } else {
                        qh6Var = (qh6) n8i.g(parcel, readInt4, qh6.CREATOR);
                    }
                }
                n8i.m(parcel, z10);
                return new ph6(status, qh6Var);
            case 4:
                int z11 = n8i.z(parcel);
                de1 de1Var = null;
                UserAddress userAddress = null;
                t88 t88Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = n8i.h(parcel, readInt5);
                            break;
                        case 2:
                            de1Var = (de1) n8i.g(parcel, readInt5, de1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) n8i.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            t88Var = (t88) n8i.g(parcel, readInt5, t88.CREATOR);
                            break;
                        case 5:
                            str11 = n8i.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = n8i.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = n8i.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = n8i.a(parcel, readInt5);
                            break;
                        default:
                            n8i.y(parcel, readInt5);
                            break;
                    }
                }
                n8i.m(parcel, z11);
                p78 p78Var = new p78();
                p78Var.a = str9;
                p78Var.b = de1Var;
                p78Var.c = userAddress;
                p78Var.d = t88Var;
                p78Var.e = str11;
                p78Var.f = bundle2;
                p78Var.h = str12;
                p78Var.n = bundle3;
                return p78Var;
            case 5:
                int z12 = n8i.z(parcel);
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
                            arrayList2 = n8i.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = n8i.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = n8i.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = n8i.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = n8i.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = n8i.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = n8i.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = n8i.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = n8i.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = n8i.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = n8i.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = n8i.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = n8i.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = n8i.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = n8i.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = n8i.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = n8i.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = n8i.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = n8i.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = n8i.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = n8i.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = n8i.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = n8i.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = n8i.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = n8i.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = n8i.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = n8i.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = n8i.u(parcel, readInt6);
                            break;
                        case ws7.S /* 30 */:
                            i34 = n8i.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = n8i.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = n8i.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = n8i.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = n8i.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = n8i.n(parcel, readInt6);
                            break;
                        default:
                            n8i.y(parcel, readInt6);
                            break;
                    }
                }
                n8i.m(parcel, z12);
                return new cu7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = n8i.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = n8i.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = n8i.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        n8i.y(parcel, readInt7);
                    } else {
                        z17 = n8i.n(parcel, readInt7);
                    }
                }
                n8i.m(parcel, z15);
                return new gvi(i7, z16, z17);
            case 7:
                int z18 = n8i.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        n8i.y(parcel, readInt8);
                    } else {
                        z6 = n8i.n(parcel, readInt8);
                    }
                }
                n8i.m(parcel, z18);
                return new bvi(z6);
            case 8:
                int z19 = n8i.z(parcel);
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
                            z20 = n8i.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = n8i.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = n8i.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = n8i.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = n8i.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = n8i.n(parcel, readInt9);
                            break;
                        default:
                            n8i.y(parcel, readInt9);
                            break;
                    }
                }
                n8i.m(parcel, z19);
                return new qh6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = n8i.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                tma tmaVar = null;
                ArrayList arrayList3 = null;
                u88 u88Var = null;
                c9f c9fVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = n8i.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = n8i.n(parcel, readInt10);
                            break;
                        case 3:
                            ee1Var = (ee1) n8i.g(parcel, readInt10, ee1.CREATOR);
                            break;
                        case 4:
                            z28 = n8i.n(parcel, readInt10);
                            break;
                        case 5:
                            tmaVar = (tma) n8i.g(parcel, readInt10, tma.CREATOR);
                            break;
                        case 6:
                            arrayList3 = n8i.e(parcel, readInt10);
                            break;
                        case 7:
                            u88Var = (u88) n8i.g(parcel, readInt10, u88.CREATOR);
                            break;
                        case '\b':
                            c9fVar = (c9f) n8i.g(parcel, readInt10, c9f.CREATOR);
                            break;
                        case '\t':
                            z = n8i.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = n8i.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = n8i.a(parcel, readInt10);
                            break;
                        default:
                            n8i.y(parcel, readInt10);
                            break;
                    }
                }
                n8i.m(parcel, z26);
                q78 q78Var = new q78();
                q78Var.a = z5;
                q78Var.b = z27;
                q78Var.c = ee1Var;
                q78Var.d = z28;
                q78Var.e = tmaVar;
                q78Var.f = arrayList3;
                q78Var.h = u88Var;
                q78Var.n = c9fVar;
                q78Var.r = z;
                q78Var.s = str14;
                q78Var.w = bundle4;
                return q78Var;
            case 10:
                int z29 = n8i.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                tng tngVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = n8i.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = n8i.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = n8i.u(parcel, readInt11);
                            break;
                        case 5:
                            ktVar = (kt) n8i.g(parcel, readInt11, kt.CREATOR);
                            break;
                        case 6:
                            i38 = n8i.u(parcel, readInt11);
                            break;
                        case 7:
                            tngVar = (tng) n8i.g(parcel, readInt11, tng.CREATOR);
                            break;
                        case '\b':
                            d2 = n8i.q(parcel, readInt11);
                            break;
                        default:
                            n8i.y(parcel, readInt11);
                            break;
                    }
                }
                n8i.m(parcel, z29);
                hjg hjgVar = new hjg();
                hjgVar.a = d;
                hjgVar.b = z4;
                hjgVar.c = i37;
                hjgVar.d = ktVar;
                hjgVar.e = i38;
                hjgVar.f = tngVar;
                hjgVar.h = d2;
                return hjgVar;
            case 11:
                int z30 = n8i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        n8i.y(parcel, readInt12);
                    } else {
                        j = n8i.w(parcel, readInt12);
                    }
                }
                n8i.m(parcel, z30);
                return new ijg(j);
            case 12:
                int z31 = n8i.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = n8i.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = n8i.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = n8i.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        n8i.y(parcel, readInt13);
                    } else {
                        j4 = n8i.w(parcel, readInt13);
                    }
                }
                n8i.m(parcel, z31);
                return new qjg(i39, i40, j3, j4);
            case 13:
                int z32 = n8i.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = n8i.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        n8i.y(parcel, readInt14);
                    } else {
                        str8 = n8i.h(parcel, readInt14);
                    }
                }
                n8i.m(parcel, z32);
                t88 t88Var2 = new t88();
                t88Var2.a = i6;
                t88Var2.b = str8;
                return t88Var2;
            case 14:
                int z33 = n8i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        n8i.y(parcel, readInt15);
                    } else {
                        z3 = n8i.n(parcel, readInt15);
                    }
                }
                n8i.m(parcel, z33);
                return new tjg(z3);
            case 15:
                int z34 = n8i.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = n8i.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        n8i.y(parcel, readInt16);
                    } else {
                        bundle = n8i.a(parcel, readInt16);
                    }
                }
                n8i.m(parcel, z34);
                u88 u88Var2 = new u88();
                u88Var2.a = i5;
                u88Var2.b = bundle;
                return u88Var2;
            case 16:
                int z35 = n8i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        n8i.y(parcel, readInt17);
                    } else {
                        z2 = n8i.n(parcel, readInt17);
                    }
                }
                n8i.m(parcel, z35);
                return new z55(z2);
            case 17:
                int z36 = n8i.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = n8i.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = n8i.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = n8i.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = n8i.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        n8i.y(parcel, readInt18);
                    } else {
                        i43 = n8i.u(parcel, readInt18);
                    }
                }
                n8i.m(parcel, z36);
                return new uq9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = n8i.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        n8i.y(parcel, readInt19);
                    } else {
                        str7 = n8i.h(parcel, readInt19);
                    }
                }
                n8i.m(parcel, z39);
                return new kkg(str7);
            case 19:
                int z40 = n8i.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = n8i.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = n8i.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = n8i.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        n8i.y(parcel, readInt20);
                    } else {
                        i4 = n8i.u(parcel, readInt20);
                    }
                }
                n8i.m(parcel, z40);
                return new vkg(bArr2 == null ? null : znh.o(bArr2.length, bArr2), bArr3 == null ? null : znh.o(bArr3.length, bArr3), bArr4 != null ? znh.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = n8i.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = n8i.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = n8i.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = n8i.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        n8i.y(parcel, readInt21);
                    } else {
                        i44 = n8i.u(parcel, readInt21);
                    }
                }
                n8i.m(parcel, z41);
                return new dlg(i3, i44, str6, str15);
            case 21:
                int z42 = n8i.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        n8i.y(parcel, readInt22);
                    } else {
                        bArr = n8i.c(parcel, readInt22);
                    }
                }
                n8i.m(parcel, z42);
                return new olg(bArr);
            case 22:
                int z43 = n8i.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        n8i.y(parcel, readInt23);
                    } else {
                        arrayList = n8i.j(parcel, readInt23);
                    }
                }
                n8i.m(parcel, z43);
                tma tmaVar2 = new tma();
                tmaVar2.a = arrayList;
                return tmaVar2;
            case 23:
                int z44 = n8i.z(parcel);
                x29 x29Var = null;
                a39 a39Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                b70 b70Var = null;
                Integer num2 = null;
                b1f b1fVar = null;
                String str16 = null;
                u60 u60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            x29Var = (x29) n8i.g(parcel, readInt24, x29.CREATOR);
                            break;
                        case 3:
                            a39Var = (a39) n8i.g(parcel, readInt24, a39.CREATOR);
                            break;
                        case 4:
                            bArr5 = n8i.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = n8i.l(parcel, readInt24, w29.CREATOR);
                            break;
                        case 6:
                            int x = n8i.x(parcel, readInt24);
                            if (x != 0) {
                                n8i.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = n8i.l(parcel, readInt24, v29.CREATOR);
                            break;
                        case '\b':
                            b70Var = (b70) n8i.g(parcel, readInt24, b70.CREATOR);
                            break;
                        case '\t':
                            num2 = n8i.v(parcel, readInt24);
                            break;
                        case '\n':
                            b1fVar = (b1f) n8i.g(parcel, readInt24, b1f.CREATOR);
                            break;
                        case 11:
                            str16 = n8i.h(parcel, readInt24);
                            break;
                        case '\f':
                            u60Var = (u60) n8i.g(parcel, readInt24, u60.CREATOR);
                            break;
                        case '\r':
                            str17 = n8i.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) n8i.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt24);
                            break;
                    }
                }
                n8i.m(parcel, z44);
                return new u29(x29Var, a39Var, bArr5, arrayList4, d3, arrayList5, b70Var, num2, b1fVar, str16, u60Var, str17, resultReceiver);
            case 24:
                int z45 = n8i.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                y60 y60Var = null;
                x60 x60Var = null;
                z60 z60Var = null;
                v60 v60Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = n8i.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = n8i.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = n8i.b(parcel, readInt25);
                            break;
                        case 4:
                            y60Var = (y60) n8i.g(parcel, readInt25, y60.CREATOR);
                            break;
                        case 5:
                            x60Var = (x60) n8i.g(parcel, readInt25, x60.CREATOR);
                            break;
                        case 6:
                            z60Var = (z60) n8i.g(parcel, readInt25, z60.CREATOR);
                            break;
                        case 7:
                            v60Var = (v60) n8i.g(parcel, readInt25, v60.CREATOR);
                            break;
                        case '\b':
                            str20 = n8i.h(parcel, readInt25);
                            break;
                        case '\t':
                            n8i.h(parcel, readInt25);
                            break;
                        default:
                            n8i.y(parcel, readInt25);
                            break;
                    }
                }
                n8i.m(parcel, z45);
                return new s29(str18, str19, bArr6, y60Var, x60Var, z60Var, v60Var, str20);
            case 25:
                int z46 = n8i.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = n8i.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = n8i.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        n8i.y(parcel, readInt26);
                    } else {
                        str21 = n8i.h(parcel, readInt26);
                    }
                }
                n8i.m(parcel, z46);
                c9f c9fVar2 = new c9f();
                c9fVar2.a = i2;
                c9fVar2.b = str5;
                c9fVar2.c = str21;
                return c9fVar2;
            case 26:
                int z47 = n8i.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = n8i.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        n8i.y(parcel, readInt27);
                    } else {
                        arrayList6 = n8i.l(parcel, readInt27, kmh.CREATOR);
                    }
                }
                n8i.m(parcel, z47);
                return new img(str4, arrayList6);
            case 27:
                int z48 = n8i.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = n8i.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = n8i.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        n8i.y(parcel, readInt28);
                    } else {
                        arrayList7 = n8i.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                n8i.m(parcel, z48);
                return new v29(str3, bArr7, arrayList7);
            case 28:
                int z49 = n8i.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = n8i.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        n8i.y(parcel, readInt29);
                    } else {
                        num3 = n8i.v(parcel, readInt29);
                    }
                }
                n8i.m(parcel, z49);
                return new w29(str2, num3.intValue());
            default:
                int z50 = n8i.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = n8i.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = n8i.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        n8i.y(parcel, readInt30);
                    } else {
                        str23 = n8i.h(parcel, readInt30);
                    }
                }
                n8i.m(parcel, z50);
                return new x29(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new gg0[i];
            case 1:
                return new dk2[i];
            case 2:
                return new gt2[i];
            case 3:
                return new ph6[i];
            case 4:
                return new p78[i];
            case 5:
                return new cu7[i];
            case 6:
                return new gvi[i];
            case 7:
                return new bvi[i];
            case 8:
                return new qh6[i];
            case 9:
                return new q78[i];
            case 10:
                return new hjg[i];
            case 11:
                return new ijg[i];
            case 12:
                return new qjg[i];
            case 13:
                return new t88[i];
            case 14:
                return new tjg[i];
            case 15:
                return new u88[i];
            case 16:
                return new z55[i];
            case 17:
                return new uq9[i];
            case 18:
                return new kkg[i];
            case 19:
                return new vkg[i];
            case 20:
                return new dlg[i];
            case 21:
                return new olg[i];
            case 22:
                return new tma[i];
            case 23:
                return new u29[i];
            case 24:
                return new s29[i];
            case 25:
                return new c9f[i];
            case 26:
                return new img[i];
            case 27:
                return new v29[i];
            case 28:
                return new w29[i];
            default:
                return new x29[i];
        }
    }
}
