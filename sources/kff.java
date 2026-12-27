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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kff implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ kff(byte b) {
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
        vt vtVar = null;
        ag1 ag1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = r4h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = r4h.u(parcel, readInt);
                    } else if (c != 3) {
                        r4h.y(parcel, readInt);
                    } else {
                        strArr = r4h.i(parcel, readInt);
                    }
                }
                r4h.m(parcel, z7);
                fh0 fh0Var = new fh0();
                fh0Var.a = i;
                fh0Var.b = strArr;
                return fh0Var;
            case 1:
                int z8 = r4h.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        r4h.y(parcel, readInt2);
                    } else {
                        intent = (Intent) r4h.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                r4h.m(parcel, z8);
                return new do2(intent);
            case 2:
                int z9 = r4h.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = r4h.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = r4h.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) r4h.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = r4h.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        r4h.y(parcel, readInt3);
                    } else {
                        num = r4h.v(parcel, readInt3);
                    }
                }
                r4h.m(parcel, z9);
                return new mx2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = r4h.z(parcel);
                rq6 rq6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) r4h.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        r4h.y(parcel, readInt4);
                    } else {
                        rq6Var = (rq6) r4h.g(parcel, readInt4, rq6.CREATOR);
                    }
                }
                r4h.m(parcel, z10);
                return new qq6(status, rq6Var);
            case 4:
                int z11 = r4h.z(parcel);
                zf1 zf1Var = null;
                UserAddress userAddress = null;
                si8 si8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = r4h.h(parcel, readInt5);
                            break;
                        case 2:
                            zf1Var = (zf1) r4h.g(parcel, readInt5, zf1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) r4h.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            si8Var = (si8) r4h.g(parcel, readInt5, si8.CREATOR);
                            break;
                        case 5:
                            str11 = r4h.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = r4h.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = r4h.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = r4h.a(parcel, readInt5);
                            break;
                        default:
                            r4h.y(parcel, readInt5);
                            break;
                    }
                }
                r4h.m(parcel, z11);
                lh8 lh8Var = new lh8();
                lh8Var.a = str9;
                lh8Var.b = zf1Var;
                lh8Var.c = userAddress;
                lh8Var.d = si8Var;
                lh8Var.e = str11;
                lh8Var.f = bundle2;
                lh8Var.h = str12;
                lh8Var.n = bundle3;
                return lh8Var;
            case 5:
                int z12 = r4h.z(parcel);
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
                            arrayList2 = r4h.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = r4h.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = r4h.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = r4h.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = r4h.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = r4h.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = r4h.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = r4h.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = r4h.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = r4h.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = r4h.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = r4h.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = r4h.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = r4h.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = r4h.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = r4h.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = r4h.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = r4h.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = r4h.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = r4h.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = r4h.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = r4h.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = r4h.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = r4h.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = r4h.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = r4h.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = r4h.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = r4h.u(parcel, readInt6);
                            break;
                        case q28.S /* 30 */:
                            i34 = r4h.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = r4h.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = r4h.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = r4h.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = r4h.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = r4h.n(parcel, readInt6);
                            break;
                        default:
                            r4h.y(parcel, readInt6);
                            break;
                    }
                }
                r4h.m(parcel, z12);
                return new w38(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = r4h.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = r4h.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = r4h.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        r4h.y(parcel, readInt7);
                    } else {
                        z17 = r4h.n(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z15);
                return new fsh(i7, z16, z17);
            case 7:
                int z18 = r4h.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        r4h.y(parcel, readInt8);
                    } else {
                        z6 = r4h.n(parcel, readInt8);
                    }
                }
                r4h.m(parcel, z18);
                return new ash(z6);
            case 8:
                int z19 = r4h.z(parcel);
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
                            z20 = r4h.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = r4h.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = r4h.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = r4h.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = r4h.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = r4h.n(parcel, readInt9);
                            break;
                        default:
                            r4h.y(parcel, readInt9);
                            break;
                    }
                }
                r4h.m(parcel, z19);
                return new rq6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = r4h.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                r1b r1bVar = null;
                ArrayList arrayList3 = null;
                ti8 ti8Var = null;
                b5e b5eVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = r4h.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = r4h.n(parcel, readInt10);
                            break;
                        case 3:
                            ag1Var = (ag1) r4h.g(parcel, readInt10, ag1.CREATOR);
                            break;
                        case 4:
                            z28 = r4h.n(parcel, readInt10);
                            break;
                        case 5:
                            r1bVar = (r1b) r4h.g(parcel, readInt10, r1b.CREATOR);
                            break;
                        case 6:
                            arrayList3 = r4h.e(parcel, readInt10);
                            break;
                        case 7:
                            ti8Var = (ti8) r4h.g(parcel, readInt10, ti8.CREATOR);
                            break;
                        case '\b':
                            b5eVar = (b5e) r4h.g(parcel, readInt10, b5e.CREATOR);
                            break;
                        case '\t':
                            z = r4h.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = r4h.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = r4h.a(parcel, readInt10);
                            break;
                        default:
                            r4h.y(parcel, readInt10);
                            break;
                    }
                }
                r4h.m(parcel, z26);
                mh8 mh8Var = new mh8();
                mh8Var.a = z5;
                mh8Var.b = z27;
                mh8Var.c = ag1Var;
                mh8Var.d = z28;
                mh8Var.e = r1bVar;
                mh8Var.f = arrayList3;
                mh8Var.h = ti8Var;
                mh8Var.n = b5eVar;
                mh8Var.r = z;
                mh8Var.s = str14;
                mh8Var.w = bundle4;
                return mh8Var;
            case 10:
                int z29 = r4h.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                nkf nkfVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = r4h.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = r4h.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = r4h.u(parcel, readInt11);
                            break;
                        case 5:
                            vtVar = (vt) r4h.g(parcel, readInt11, vt.CREATOR);
                            break;
                        case 6:
                            i38 = r4h.u(parcel, readInt11);
                            break;
                        case 7:
                            nkfVar = (nkf) r4h.g(parcel, readInt11, nkf.CREATOR);
                            break;
                        case '\b':
                            d2 = r4h.q(parcel, readInt11);
                            break;
                        default:
                            r4h.y(parcel, readInt11);
                            break;
                    }
                }
                r4h.m(parcel, z29);
                cgf cgfVar = new cgf();
                cgfVar.a = d;
                cgfVar.b = z4;
                cgfVar.c = i37;
                cgfVar.d = vtVar;
                cgfVar.e = i38;
                cgfVar.f = nkfVar;
                cgfVar.h = d2;
                return cgfVar;
            case 11:
                int z30 = r4h.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        r4h.y(parcel, readInt12);
                    } else {
                        j = r4h.w(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z30);
                return new dgf(j);
            case 12:
                int z31 = r4h.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = r4h.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = r4h.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = r4h.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        r4h.y(parcel, readInt13);
                    } else {
                        j4 = r4h.w(parcel, readInt13);
                    }
                }
                r4h.m(parcel, z31);
                return new lgf(i39, i40, j3, j4);
            case 13:
                int z32 = r4h.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = r4h.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        r4h.y(parcel, readInt14);
                    } else {
                        str8 = r4h.h(parcel, readInt14);
                    }
                }
                r4h.m(parcel, z32);
                si8 si8Var2 = new si8();
                si8Var2.a = i6;
                si8Var2.b = str8;
                return si8Var2;
            case 14:
                int z33 = r4h.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        r4h.y(parcel, readInt15);
                    } else {
                        z3 = r4h.n(parcel, readInt15);
                    }
                }
                r4h.m(parcel, z33);
                return new ogf(z3);
            case 15:
                int z34 = r4h.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = r4h.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        r4h.y(parcel, readInt16);
                    } else {
                        bundle = r4h.a(parcel, readInt16);
                    }
                }
                r4h.m(parcel, z34);
                ti8 ti8Var2 = new ti8();
                ti8Var2.a = i5;
                ti8Var2.b = bundle;
                return ti8Var2;
            case 16:
                int z35 = r4h.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        r4h.y(parcel, readInt17);
                    } else {
                        z2 = r4h.n(parcel, readInt17);
                    }
                }
                r4h.m(parcel, z35);
                return new vc5(z2);
            case 17:
                int z36 = r4h.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = r4h.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = r4h.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = r4h.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = r4h.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        r4h.y(parcel, readInt18);
                    } else {
                        i43 = r4h.u(parcel, readInt18);
                    }
                }
                r4h.m(parcel, z36);
                return new i3a(i41, i42, i43, z37, z38);
            case 18:
                int z39 = r4h.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        r4h.y(parcel, readInt19);
                    } else {
                        str7 = r4h.h(parcel, readInt19);
                    }
                }
                r4h.m(parcel, z39);
                return new fhf(str7);
            case 19:
                int z40 = r4h.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = r4h.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = r4h.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = r4h.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        r4h.y(parcel, readInt20);
                    } else {
                        i4 = r4h.u(parcel, readInt20);
                    }
                }
                r4h.m(parcel, z40);
                return new qhf(bArr2 == null ? null : vkg.o(bArr2.length, bArr2), bArr3 == null ? null : vkg.o(bArr3.length, bArr3), bArr4 != null ? vkg.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = r4h.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = r4h.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = r4h.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = r4h.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        r4h.y(parcel, readInt21);
                    } else {
                        i44 = r4h.u(parcel, readInt21);
                    }
                }
                r4h.m(parcel, z41);
                return new yhf(i3, i44, str6, str15);
            case 21:
                int z42 = r4h.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        r4h.y(parcel, readInt22);
                    } else {
                        bArr = r4h.c(parcel, readInt22);
                    }
                }
                r4h.m(parcel, z42);
                return new jif(bArr);
            case 22:
                int z43 = r4h.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        r4h.y(parcel, readInt23);
                    } else {
                        arrayList = r4h.j(parcel, readInt23);
                    }
                }
                r4h.m(parcel, z43);
                r1b r1bVar2 = new r1b();
                r1bVar2.a = arrayList;
                return r1bVar2;
            case 23:
                int z44 = r4h.z(parcel);
                ne9 ne9Var = null;
                qe9 qe9Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                w70 w70Var = null;
                Integer num2 = null;
                rwd rwdVar = null;
                String str16 = null;
                p70 p70Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            ne9Var = (ne9) r4h.g(parcel, readInt24, ne9.CREATOR);
                            break;
                        case 3:
                            qe9Var = (qe9) r4h.g(parcel, readInt24, qe9.CREATOR);
                            break;
                        case 4:
                            bArr5 = r4h.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = r4h.l(parcel, readInt24, me9.CREATOR);
                            break;
                        case 6:
                            int x = r4h.x(parcel, readInt24);
                            if (x != 0) {
                                r4h.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = r4h.l(parcel, readInt24, le9.CREATOR);
                            break;
                        case '\b':
                            w70Var = (w70) r4h.g(parcel, readInt24, w70.CREATOR);
                            break;
                        case '\t':
                            num2 = r4h.v(parcel, readInt24);
                            break;
                        case '\n':
                            rwdVar = (rwd) r4h.g(parcel, readInt24, rwd.CREATOR);
                            break;
                        case 11:
                            str16 = r4h.h(parcel, readInt24);
                            break;
                        case '\f':
                            p70Var = (p70) r4h.g(parcel, readInt24, p70.CREATOR);
                            break;
                        case '\r':
                            str17 = r4h.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) r4h.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt24);
                            break;
                    }
                }
                r4h.m(parcel, z44);
                return new ke9(ne9Var, qe9Var, bArr5, arrayList4, d3, arrayList5, w70Var, num2, rwdVar, str16, p70Var, str17, resultReceiver);
            case 24:
                int z45 = r4h.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                t70 t70Var = null;
                s70 s70Var = null;
                u70 u70Var = null;
                q70 q70Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = r4h.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = r4h.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = r4h.b(parcel, readInt25);
                            break;
                        case 4:
                            t70Var = (t70) r4h.g(parcel, readInt25, t70.CREATOR);
                            break;
                        case 5:
                            s70Var = (s70) r4h.g(parcel, readInt25, s70.CREATOR);
                            break;
                        case 6:
                            u70Var = (u70) r4h.g(parcel, readInt25, u70.CREATOR);
                            break;
                        case 7:
                            q70Var = (q70) r4h.g(parcel, readInt25, q70.CREATOR);
                            break;
                        case '\b':
                            str20 = r4h.h(parcel, readInt25);
                            break;
                        case '\t':
                            r4h.h(parcel, readInt25);
                            break;
                        default:
                            r4h.y(parcel, readInt25);
                            break;
                    }
                }
                r4h.m(parcel, z45);
                return new ie9(str18, str19, bArr6, t70Var, s70Var, u70Var, q70Var, str20);
            case 25:
                int z46 = r4h.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = r4h.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = r4h.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        r4h.y(parcel, readInt26);
                    } else {
                        str21 = r4h.h(parcel, readInt26);
                    }
                }
                r4h.m(parcel, z46);
                b5e b5eVar2 = new b5e();
                b5eVar2.a = i2;
                b5eVar2.b = str5;
                b5eVar2.c = str21;
                return b5eVar2;
            case 26:
                int z47 = r4h.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = r4h.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        r4h.y(parcel, readInt27);
                    } else {
                        arrayList6 = r4h.l(parcel, readInt27, fjg.CREATOR);
                    }
                }
                r4h.m(parcel, z47);
                return new cjf(str4, arrayList6);
            case 27:
                int z48 = r4h.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = r4h.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = r4h.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        r4h.y(parcel, readInt28);
                    } else {
                        arrayList7 = r4h.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                r4h.m(parcel, z48);
                return new le9(str3, bArr7, arrayList7);
            case 28:
                int z49 = r4h.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = r4h.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        r4h.y(parcel, readInt29);
                    } else {
                        num3 = r4h.v(parcel, readInt29);
                    }
                }
                r4h.m(parcel, z49);
                return new me9(str2, num3.intValue());
            default:
                int z50 = r4h.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = r4h.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = r4h.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        r4h.y(parcel, readInt30);
                    } else {
                        str23 = r4h.h(parcel, readInt30);
                    }
                }
                r4h.m(parcel, z50);
                return new ne9(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new fh0[i];
            case 1:
                return new do2[i];
            case 2:
                return new mx2[i];
            case 3:
                return new qq6[i];
            case 4:
                return new lh8[i];
            case 5:
                return new w38[i];
            case 6:
                return new fsh[i];
            case 7:
                return new ash[i];
            case 8:
                return new rq6[i];
            case 9:
                return new mh8[i];
            case 10:
                return new cgf[i];
            case 11:
                return new dgf[i];
            case 12:
                return new lgf[i];
            case 13:
                return new si8[i];
            case 14:
                return new ogf[i];
            case 15:
                return new ti8[i];
            case 16:
                return new vc5[i];
            case 17:
                return new i3a[i];
            case 18:
                return new fhf[i];
            case 19:
                return new qhf[i];
            case 20:
                return new yhf[i];
            case 21:
                return new jif[i];
            case 22:
                return new r1b[i];
            case 23:
                return new ke9[i];
            case 24:
                return new ie9[i];
            case 25:
                return new b5e[i];
            case 26:
                return new cjf[i];
            case 27:
                return new le9[i];
            case 28:
                return new me9[i];
            default:
                return new ne9[i];
        }
    }
}
