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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bed implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ bed(byte b) {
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
                int z7 = t2f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = t2f.u(parcel, readInt);
                    } else if (c != 3) {
                        t2f.y(parcel, readInt);
                    } else {
                        strArr = t2f.i(parcel, readInt);
                    }
                }
                t2f.m(parcel, z7);
                ne0 ne0Var = new ne0();
                ne0Var.a = i;
                ne0Var.b = strArr;
                return ne0Var;
            case 1:
                int z8 = t2f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        t2f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) t2f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                t2f.m(parcel, z8);
                return new fk2(intent);
            case 2:
                int z9 = t2f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = t2f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = t2f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) t2f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = t2f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        t2f.y(parcel, readInt3);
                    } else {
                        num = t2f.v(parcel, readInt3);
                    }
                }
                t2f.m(parcel, z9);
                return new gt2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = t2f.z(parcel);
                zf6 zf6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) t2f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        t2f.y(parcel, readInt4);
                    } else {
                        zf6Var = (zf6) t2f.g(parcel, readInt4, zf6.CREATOR);
                    }
                }
                t2f.m(parcel, z10);
                return new yf6(status, zf6Var);
            case 4:
                int z11 = t2f.z(parcel);
                dd1 dd1Var = null;
                UserAddress userAddress = null;
                i68 i68Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = t2f.h(parcel, readInt5);
                            break;
                        case 2:
                            dd1Var = (dd1) t2f.g(parcel, readInt5, dd1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) t2f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            i68Var = (i68) t2f.g(parcel, readInt5, i68.CREATOR);
                            break;
                        case 5:
                            str11 = t2f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = t2f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = t2f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = t2f.a(parcel, readInt5);
                            break;
                        default:
                            t2f.y(parcel, readInt5);
                            break;
                    }
                }
                t2f.m(parcel, z11);
                z48 z48Var = new z48();
                z48Var.a = str9;
                z48Var.b = dd1Var;
                z48Var.c = userAddress;
                z48Var.d = i68Var;
                z48Var.e = str11;
                z48Var.f = bundle2;
                z48Var.h = str12;
                z48Var.n = bundle3;
                return z48Var;
            case 5:
                int z12 = t2f.z(parcel);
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
                            arrayList2 = t2f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = t2f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = t2f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = t2f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = t2f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = t2f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = t2f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = t2f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = t2f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = t2f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = t2f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = t2f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = t2f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = t2f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = t2f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = t2f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = t2f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = t2f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = t2f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = t2f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = t2f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = t2f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = t2f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = t2f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = t2f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = t2f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = t2f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = t2f.u(parcel, readInt6);
                            break;
                        case lq7.S /* 30 */:
                            i34 = t2f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = t2f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = t2f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = t2f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = t2f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = t2f.n(parcel, readInt6);
                            break;
                        default:
                            t2f.y(parcel, readInt6);
                            break;
                    }
                }
                t2f.m(parcel, z12);
                return new rr7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = t2f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = t2f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = t2f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        t2f.y(parcel, readInt7);
                    } else {
                        z17 = t2f.n(parcel, readInt7);
                    }
                }
                t2f.m(parcel, z15);
                return new grf(i7, z16, z17);
            case 7:
                int z18 = t2f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        t2f.y(parcel, readInt8);
                    } else {
                        z6 = t2f.n(parcel, readInt8);
                    }
                }
                t2f.m(parcel, z18);
                return new brf(z6);
            case 8:
                int z19 = t2f.z(parcel);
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
                            z20 = t2f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = t2f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = t2f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = t2f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = t2f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = t2f.n(parcel, readInt9);
                            break;
                        default:
                            t2f.y(parcel, readInt9);
                            break;
                    }
                }
                t2f.m(parcel, z19);
                return new zf6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = t2f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                xna xnaVar = null;
                ArrayList arrayList3 = null;
                j68 j68Var = null;
                k6c k6cVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = t2f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = t2f.n(parcel, readInt10);
                            break;
                        case 3:
                            ed1Var = (ed1) t2f.g(parcel, readInt10, ed1.CREATOR);
                            break;
                        case 4:
                            z28 = t2f.n(parcel, readInt10);
                            break;
                        case 5:
                            xnaVar = (xna) t2f.g(parcel, readInt10, xna.CREATOR);
                            break;
                        case 6:
                            arrayList3 = t2f.e(parcel, readInt10);
                            break;
                        case 7:
                            j68Var = (j68) t2f.g(parcel, readInt10, j68.CREATOR);
                            break;
                        case '\b':
                            k6cVar = (k6c) t2f.g(parcel, readInt10, k6c.CREATOR);
                            break;
                        case '\t':
                            z = t2f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = t2f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = t2f.a(parcel, readInt10);
                            break;
                        default:
                            t2f.y(parcel, readInt10);
                            break;
                    }
                }
                t2f.m(parcel, z26);
                a58 a58Var = new a58();
                a58Var.a = z5;
                a58Var.b = z27;
                a58Var.c = ed1Var;
                a58Var.d = z28;
                a58Var.e = xnaVar;
                a58Var.f = arrayList3;
                a58Var.h = j68Var;
                a58Var.n = k6cVar;
                a58Var.r = z;
                a58Var.s = str14;
                a58Var.w = bundle4;
                return a58Var;
            case 10:
                int z29 = t2f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                jjd jjdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = t2f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = t2f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = t2f.u(parcel, readInt11);
                            break;
                        case 5:
                            wrVar = (wr) t2f.g(parcel, readInt11, wr.CREATOR);
                            break;
                        case 6:
                            i38 = t2f.u(parcel, readInt11);
                            break;
                        case 7:
                            jjdVar = (jjd) t2f.g(parcel, readInt11, jjd.CREATOR);
                            break;
                        case '\b':
                            d2 = t2f.q(parcel, readInt11);
                            break;
                        default:
                            t2f.y(parcel, readInt11);
                            break;
                    }
                }
                t2f.m(parcel, z29);
                ued uedVar = new ued();
                uedVar.a = d;
                uedVar.b = z4;
                uedVar.c = i37;
                uedVar.d = wrVar;
                uedVar.e = i38;
                uedVar.f = jjdVar;
                uedVar.h = d2;
                return uedVar;
            case 11:
                int z30 = t2f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        t2f.y(parcel, readInt12);
                    } else {
                        j = t2f.w(parcel, readInt12);
                    }
                }
                t2f.m(parcel, z30);
                return new ved(j);
            case 12:
                int z31 = t2f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = t2f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = t2f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = t2f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        t2f.y(parcel, readInt13);
                    } else {
                        j4 = t2f.w(parcel, readInt13);
                    }
                }
                t2f.m(parcel, z31);
                return new dfd(i39, i40, j3, j4);
            case 13:
                int z32 = t2f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = t2f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        t2f.y(parcel, readInt14);
                    } else {
                        str8 = t2f.h(parcel, readInt14);
                    }
                }
                t2f.m(parcel, z32);
                i68 i68Var2 = new i68();
                i68Var2.a = i6;
                i68Var2.b = str8;
                return i68Var2;
            case 14:
                int z33 = t2f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        t2f.y(parcel, readInt15);
                    } else {
                        z3 = t2f.n(parcel, readInt15);
                    }
                }
                t2f.m(parcel, z33);
                return new hfd(z3);
            case 15:
                int z34 = t2f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = t2f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        t2f.y(parcel, readInt16);
                    } else {
                        bundle = t2f.a(parcel, readInt16);
                    }
                }
                t2f.m(parcel, z34);
                j68 j68Var2 = new j68();
                j68Var2.a = i5;
                j68Var2.b = bundle;
                return j68Var2;
            case 16:
                int z35 = t2f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        t2f.y(parcel, readInt17);
                    } else {
                        z2 = t2f.n(parcel, readInt17);
                    }
                }
                t2f.m(parcel, z35);
                return new z25(z2);
            case 17:
                int z36 = t2f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = t2f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = t2f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = t2f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = t2f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        t2f.y(parcel, readInt18);
                    } else {
                        i43 = t2f.u(parcel, readInt18);
                    }
                }
                t2f.m(parcel, z36);
                return new sq9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = t2f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        t2f.y(parcel, readInt19);
                    } else {
                        str7 = t2f.h(parcel, readInt19);
                    }
                }
                t2f.m(parcel, z39);
                return new agd(str7);
            case 19:
                int z40 = t2f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = t2f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = t2f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = t2f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        t2f.y(parcel, readInt20);
                    } else {
                        i4 = t2f.u(parcel, readInt20);
                    }
                }
                t2f.m(parcel, z40);
                return new lgd(bArr2 == null ? null : wje.o(bArr2.length, bArr2), bArr3 == null ? null : wje.o(bArr3.length, bArr3), bArr4 != null ? wje.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = t2f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = t2f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = t2f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = t2f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        t2f.y(parcel, readInt21);
                    } else {
                        i44 = t2f.u(parcel, readInt21);
                    }
                }
                t2f.m(parcel, z41);
                return new tgd(i3, i44, str6, str15);
            case 21:
                int z42 = t2f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        t2f.y(parcel, readInt22);
                    } else {
                        bArr = t2f.c(parcel, readInt22);
                    }
                }
                t2f.m(parcel, z42);
                return new ehd(bArr);
            case 22:
                int z43 = t2f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        t2f.y(parcel, readInt23);
                    } else {
                        arrayList = t2f.j(parcel, readInt23);
                    }
                }
                t2f.m(parcel, z43);
                xna xnaVar2 = new xna();
                xnaVar2.a = arrayList;
                return xnaVar2;
            case 23:
                int z44 = t2f.z(parcel);
                o19 o19Var = null;
                r19 r19Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                e50 e50Var = null;
                Integer num2 = null;
                yxb yxbVar = null;
                String str16 = null;
                x40 x40Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            o19Var = (o19) t2f.g(parcel, readInt24, o19.CREATOR);
                            break;
                        case 3:
                            r19Var = (r19) t2f.g(parcel, readInt24, r19.CREATOR);
                            break;
                        case 4:
                            bArr5 = t2f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = t2f.l(parcel, readInt24, n19.CREATOR);
                            break;
                        case 6:
                            int x = t2f.x(parcel, readInt24);
                            if (x != 0) {
                                t2f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = t2f.l(parcel, readInt24, m19.CREATOR);
                            break;
                        case '\b':
                            e50Var = (e50) t2f.g(parcel, readInt24, e50.CREATOR);
                            break;
                        case '\t':
                            num2 = t2f.v(parcel, readInt24);
                            break;
                        case '\n':
                            yxbVar = (yxb) t2f.g(parcel, readInt24, yxb.CREATOR);
                            break;
                        case 11:
                            str16 = t2f.h(parcel, readInt24);
                            break;
                        case '\f':
                            x40Var = (x40) t2f.g(parcel, readInt24, x40.CREATOR);
                            break;
                        case '\r':
                            str17 = t2f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) t2f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt24);
                            break;
                    }
                }
                t2f.m(parcel, z44);
                return new l19(o19Var, r19Var, bArr5, arrayList4, d3, arrayList5, e50Var, num2, yxbVar, str16, x40Var, str17, resultReceiver);
            case 24:
                int z45 = t2f.z(parcel);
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
                            str18 = t2f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = t2f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = t2f.b(parcel, readInt25);
                            break;
                        case 4:
                            b50Var = (b50) t2f.g(parcel, readInt25, b50.CREATOR);
                            break;
                        case 5:
                            a50Var = (a50) t2f.g(parcel, readInt25, a50.CREATOR);
                            break;
                        case 6:
                            c50Var = (c50) t2f.g(parcel, readInt25, c50.CREATOR);
                            break;
                        case 7:
                            y40Var = (y40) t2f.g(parcel, readInt25, y40.CREATOR);
                            break;
                        case '\b':
                            str20 = t2f.h(parcel, readInt25);
                            break;
                        case '\t':
                            t2f.h(parcel, readInt25);
                            break;
                        default:
                            t2f.y(parcel, readInt25);
                            break;
                    }
                }
                t2f.m(parcel, z45);
                return new j19(str18, str19, bArr6, b50Var, a50Var, c50Var, y40Var, str20);
            case 25:
                int z46 = t2f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = t2f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = t2f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        t2f.y(parcel, readInt26);
                    } else {
                        str21 = t2f.h(parcel, readInt26);
                    }
                }
                t2f.m(parcel, z46);
                k6c k6cVar2 = new k6c();
                k6cVar2.a = i2;
                k6cVar2.b = str5;
                k6cVar2.c = str21;
                return k6cVar2;
            case 26:
                int z47 = t2f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = t2f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        t2f.y(parcel, readInt27);
                    } else {
                        arrayList6 = t2f.l(parcel, readInt27, gie.CREATOR);
                    }
                }
                t2f.m(parcel, z47);
                return new xhd(str4, arrayList6);
            case 27:
                int z48 = t2f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = t2f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = t2f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        t2f.y(parcel, readInt28);
                    } else {
                        arrayList7 = t2f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                t2f.m(parcel, z48);
                return new m19(str3, bArr7, arrayList7);
            case 28:
                int z49 = t2f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = t2f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        t2f.y(parcel, readInt29);
                    } else {
                        num3 = t2f.v(parcel, readInt29);
                    }
                }
                t2f.m(parcel, z49);
                return new n19(str2, num3.intValue());
            default:
                int z50 = t2f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = t2f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = t2f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        t2f.y(parcel, readInt30);
                    } else {
                        str23 = t2f.h(parcel, readInt30);
                    }
                }
                t2f.m(parcel, z50);
                return new o19(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ne0[i];
            case 1:
                return new fk2[i];
            case 2:
                return new gt2[i];
            case 3:
                return new yf6[i];
            case 4:
                return new z48[i];
            case 5:
                return new rr7[i];
            case 6:
                return new grf[i];
            case 7:
                return new brf[i];
            case 8:
                return new zf6[i];
            case 9:
                return new a58[i];
            case 10:
                return new ued[i];
            case 11:
                return new ved[i];
            case 12:
                return new dfd[i];
            case 13:
                return new i68[i];
            case 14:
                return new hfd[i];
            case 15:
                return new j68[i];
            case 16:
                return new z25[i];
            case 17:
                return new sq9[i];
            case 18:
                return new agd[i];
            case 19:
                return new lgd[i];
            case 20:
                return new tgd[i];
            case 21:
                return new ehd[i];
            case 22:
                return new xna[i];
            case 23:
                return new l19[i];
            case 24:
                return new j19[i];
            case 25:
                return new k6c[i];
            case 26:
                return new xhd[i];
            case 27:
                return new m19[i];
            case 28:
                return new n19[i];
            default:
                return new o19[i];
        }
    }
}
