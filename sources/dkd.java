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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class dkd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ dkd(byte b) {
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
        vs vsVar = null;
        qe1 qe1Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = b9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = b9f.u(parcel, readInt);
                    } else if (c != 3) {
                        b9f.y(parcel, readInt);
                    } else {
                        strArr = b9f.i(parcel, readInt);
                    }
                }
                b9f.m(parcel, z7);
                wf0 wf0Var = new wf0();
                wf0Var.a = i;
                wf0Var.b = strArr;
                return wf0Var;
            case 1:
                int z8 = b9f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        b9f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) b9f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                b9f.m(parcel, z8);
                return new gm2(intent);
            case 2:
                int z9 = b9f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = b9f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = b9f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) b9f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = b9f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        b9f.y(parcel, readInt3);
                    } else {
                        num = b9f.v(parcel, readInt3);
                    }
                }
                b9f.m(parcel, z9);
                return new mv2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = b9f.z(parcel);
                hk6 hk6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) b9f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        b9f.y(parcel, readInt4);
                    } else {
                        hk6Var = (hk6) b9f.g(parcel, readInt4, hk6.CREATOR);
                    }
                }
                b9f.m(parcel, z10);
                return new gk6(status, hk6Var);
            case 4:
                int z11 = b9f.z(parcel);
                pe1 pe1Var = null;
                UserAddress userAddress = null;
                pb8 pb8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = b9f.h(parcel, readInt5);
                            break;
                        case 2:
                            pe1Var = (pe1) b9f.g(parcel, readInt5, pe1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) b9f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            pb8Var = (pb8) b9f.g(parcel, readInt5, pb8.CREATOR);
                            break;
                        case 5:
                            str11 = b9f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = b9f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = b9f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = b9f.a(parcel, readInt5);
                            break;
                        default:
                            b9f.y(parcel, readInt5);
                            break;
                    }
                }
                b9f.m(parcel, z11);
                ha8 ha8Var = new ha8();
                ha8Var.a = str9;
                ha8Var.b = pe1Var;
                ha8Var.c = userAddress;
                ha8Var.d = pb8Var;
                ha8Var.e = str11;
                ha8Var.f = bundle2;
                ha8Var.h = str12;
                ha8Var.n = bundle3;
                return ha8Var;
            case 5:
                int z12 = b9f.z(parcel);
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
                            arrayList2 = b9f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = b9f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = b9f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = b9f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = b9f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = b9f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = b9f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = b9f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = b9f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = b9f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = b9f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = b9f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = b9f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = b9f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = b9f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = b9f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = b9f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = b9f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = b9f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = b9f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = b9f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = b9f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = b9f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = b9f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = b9f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = b9f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = b9f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = b9f.u(parcel, readInt6);
                            break;
                        case ov7.S /* 30 */:
                            i34 = b9f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = b9f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = b9f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = b9f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = b9f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = b9f.n(parcel, readInt6);
                            break;
                        default:
                            b9f.y(parcel, readInt6);
                            break;
                    }
                }
                b9f.m(parcel, z12);
                return new uw7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = b9f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = b9f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = b9f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        b9f.y(parcel, readInt7);
                    } else {
                        z17 = b9f.n(parcel, readInt7);
                    }
                }
                b9f.m(parcel, z15);
                return new hxf(i7, z16, z17);
            case 7:
                int z18 = b9f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        b9f.y(parcel, readInt8);
                    } else {
                        z6 = b9f.n(parcel, readInt8);
                    }
                }
                b9f.m(parcel, z18);
                return new cxf(z6);
            case 8:
                int z19 = b9f.z(parcel);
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
                            z20 = b9f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = b9f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = b9f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = b9f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = b9f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = b9f.n(parcel, readInt9);
                            break;
                        default:
                            b9f.y(parcel, readInt9);
                            break;
                    }
                }
                b9f.m(parcel, z19);
                return new hk6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = b9f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                lta ltaVar = null;
                ArrayList arrayList3 = null;
                qb8 qb8Var = null;
                lcc lccVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = b9f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = b9f.n(parcel, readInt10);
                            break;
                        case 3:
                            qe1Var = (qe1) b9f.g(parcel, readInt10, qe1.CREATOR);
                            break;
                        case 4:
                            z28 = b9f.n(parcel, readInt10);
                            break;
                        case 5:
                            ltaVar = (lta) b9f.g(parcel, readInt10, lta.CREATOR);
                            break;
                        case 6:
                            arrayList3 = b9f.e(parcel, readInt10);
                            break;
                        case 7:
                            qb8Var = (qb8) b9f.g(parcel, readInt10, qb8.CREATOR);
                            break;
                        case '\b':
                            lccVar = (lcc) b9f.g(parcel, readInt10, lcc.CREATOR);
                            break;
                        case '\t':
                            z = b9f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = b9f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = b9f.a(parcel, readInt10);
                            break;
                        default:
                            b9f.y(parcel, readInt10);
                            break;
                    }
                }
                b9f.m(parcel, z26);
                ia8 ia8Var = new ia8();
                ia8Var.a = z5;
                ia8Var.b = z27;
                ia8Var.c = qe1Var;
                ia8Var.d = z28;
                ia8Var.e = ltaVar;
                ia8Var.f = arrayList3;
                ia8Var.h = qb8Var;
                ia8Var.n = lccVar;
                ia8Var.r = z;
                ia8Var.s = str14;
                ia8Var.w = bundle4;
                return ia8Var;
            case 10:
                int z29 = b9f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                lpd lpdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = b9f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = b9f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = b9f.u(parcel, readInt11);
                            break;
                        case 5:
                            vsVar = (vs) b9f.g(parcel, readInt11, vs.CREATOR);
                            break;
                        case 6:
                            i38 = b9f.u(parcel, readInt11);
                            break;
                        case 7:
                            lpdVar = (lpd) b9f.g(parcel, readInt11, lpd.CREATOR);
                            break;
                        case '\b':
                            d2 = b9f.q(parcel, readInt11);
                            break;
                        default:
                            b9f.y(parcel, readInt11);
                            break;
                    }
                }
                b9f.m(parcel, z29);
                wkd wkdVar = new wkd();
                wkdVar.a = d;
                wkdVar.b = z4;
                wkdVar.c = i37;
                wkdVar.d = vsVar;
                wkdVar.e = i38;
                wkdVar.f = lpdVar;
                wkdVar.h = d2;
                return wkdVar;
            case 11:
                int z30 = b9f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        b9f.y(parcel, readInt12);
                    } else {
                        j = b9f.w(parcel, readInt12);
                    }
                }
                b9f.m(parcel, z30);
                return new xkd(j);
            case 12:
                int z31 = b9f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = b9f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = b9f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = b9f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        b9f.y(parcel, readInt13);
                    } else {
                        j4 = b9f.w(parcel, readInt13);
                    }
                }
                b9f.m(parcel, z31);
                return new fld(i39, i40, j3, j4);
            case 13:
                int z32 = b9f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = b9f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        b9f.y(parcel, readInt14);
                    } else {
                        str8 = b9f.h(parcel, readInt14);
                    }
                }
                b9f.m(parcel, z32);
                pb8 pb8Var2 = new pb8();
                pb8Var2.a = i6;
                pb8Var2.b = str8;
                return pb8Var2;
            case 14:
                int z33 = b9f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        b9f.y(parcel, readInt15);
                    } else {
                        z3 = b9f.n(parcel, readInt15);
                    }
                }
                b9f.m(parcel, z33);
                return new jld(z3);
            case 15:
                int z34 = b9f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = b9f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        b9f.y(parcel, readInt16);
                    } else {
                        bundle = b9f.a(parcel, readInt16);
                    }
                }
                b9f.m(parcel, z34);
                qb8 qb8Var2 = new qb8();
                qb8Var2.a = i5;
                qb8Var2.b = bundle;
                return qb8Var2;
            case 16:
                int z35 = b9f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        b9f.y(parcel, readInt17);
                    } else {
                        z2 = b9f.n(parcel, readInt17);
                    }
                }
                b9f.m(parcel, z35);
                return new a75(z2);
            case 17:
                int z36 = b9f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = b9f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = b9f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = b9f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = b9f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        b9f.y(parcel, readInt18);
                    } else {
                        i43 = b9f.u(parcel, readInt18);
                    }
                }
                b9f.m(parcel, z36);
                return new wv9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = b9f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        b9f.y(parcel, readInt19);
                    } else {
                        str7 = b9f.h(parcel, readInt19);
                    }
                }
                b9f.m(parcel, z39);
                return new cmd(str7);
            case 19:
                int z40 = b9f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = b9f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = b9f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = b9f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        b9f.y(parcel, readInt20);
                    } else {
                        i4 = b9f.u(parcel, readInt20);
                    }
                }
                b9f.m(parcel, z40);
                return new nmd(bArr2 == null ? null : wpe.o(bArr2.length, bArr2), bArr3 == null ? null : wpe.o(bArr3.length, bArr3), bArr4 != null ? wpe.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = b9f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = b9f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = b9f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = b9f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        b9f.y(parcel, readInt21);
                    } else {
                        i44 = b9f.u(parcel, readInt21);
                    }
                }
                b9f.m(parcel, z41);
                return new vmd(i3, i44, str6, str15);
            case 21:
                int z42 = b9f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        b9f.y(parcel, readInt22);
                    } else {
                        bArr = b9f.c(parcel, readInt22);
                    }
                }
                b9f.m(parcel, z42);
                return new gnd(bArr);
            case 22:
                int z43 = b9f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        b9f.y(parcel, readInt23);
                    } else {
                        arrayList = b9f.j(parcel, readInt23);
                    }
                }
                b9f.m(parcel, z43);
                lta ltaVar2 = new lta();
                ltaVar2.a = arrayList;
                return ltaVar2;
            case 23:
                int z44 = b9f.z(parcel);
                a79 a79Var = null;
                d79 d79Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                n60 n60Var = null;
                Integer num2 = null;
                b4c b4cVar = null;
                String str16 = null;
                g60 g60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            a79Var = (a79) b9f.g(parcel, readInt24, a79.CREATOR);
                            break;
                        case 3:
                            d79Var = (d79) b9f.g(parcel, readInt24, d79.CREATOR);
                            break;
                        case 4:
                            bArr5 = b9f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = b9f.l(parcel, readInt24, z69.CREATOR);
                            break;
                        case 6:
                            int x = b9f.x(parcel, readInt24);
                            if (x != 0) {
                                b9f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = b9f.l(parcel, readInt24, y69.CREATOR);
                            break;
                        case '\b':
                            n60Var = (n60) b9f.g(parcel, readInt24, n60.CREATOR);
                            break;
                        case '\t':
                            num2 = b9f.v(parcel, readInt24);
                            break;
                        case '\n':
                            b4cVar = (b4c) b9f.g(parcel, readInt24, b4c.CREATOR);
                            break;
                        case 11:
                            str16 = b9f.h(parcel, readInt24);
                            break;
                        case '\f':
                            g60Var = (g60) b9f.g(parcel, readInt24, g60.CREATOR);
                            break;
                        case '\r':
                            str17 = b9f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) b9f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            b9f.y(parcel, readInt24);
                            break;
                    }
                }
                b9f.m(parcel, z44);
                return new x69(a79Var, d79Var, bArr5, arrayList4, d3, arrayList5, n60Var, num2, b4cVar, str16, g60Var, str17, resultReceiver);
            case 24:
                int z45 = b9f.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                k60 k60Var = null;
                j60 j60Var = null;
                l60 l60Var = null;
                h60 h60Var = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = b9f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = b9f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = b9f.b(parcel, readInt25);
                            break;
                        case 4:
                            k60Var = (k60) b9f.g(parcel, readInt25, k60.CREATOR);
                            break;
                        case 5:
                            j60Var = (j60) b9f.g(parcel, readInt25, j60.CREATOR);
                            break;
                        case 6:
                            l60Var = (l60) b9f.g(parcel, readInt25, l60.CREATOR);
                            break;
                        case 7:
                            h60Var = (h60) b9f.g(parcel, readInt25, h60.CREATOR);
                            break;
                        case '\b':
                            str20 = b9f.h(parcel, readInt25);
                            break;
                        case '\t':
                            b9f.h(parcel, readInt25);
                            break;
                        default:
                            b9f.y(parcel, readInt25);
                            break;
                    }
                }
                b9f.m(parcel, z45);
                return new v69(str18, str19, bArr6, k60Var, j60Var, l60Var, h60Var, str20);
            case 25:
                int z46 = b9f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = b9f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = b9f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        b9f.y(parcel, readInt26);
                    } else {
                        str21 = b9f.h(parcel, readInt26);
                    }
                }
                b9f.m(parcel, z46);
                lcc lccVar2 = new lcc();
                lccVar2.a = i2;
                lccVar2.b = str5;
                lccVar2.c = str21;
                return lccVar2;
            case 26:
                int z47 = b9f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = b9f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        b9f.y(parcel, readInt27);
                    } else {
                        arrayList6 = b9f.l(parcel, readInt27, goe.CREATOR);
                    }
                }
                b9f.m(parcel, z47);
                return new znd(str4, arrayList6);
            case 27:
                int z48 = b9f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = b9f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = b9f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        b9f.y(parcel, readInt28);
                    } else {
                        arrayList7 = b9f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                b9f.m(parcel, z48);
                return new y69(str3, bArr7, arrayList7);
            case 28:
                int z49 = b9f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = b9f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        b9f.y(parcel, readInt29);
                    } else {
                        num3 = b9f.v(parcel, readInt29);
                    }
                }
                b9f.m(parcel, z49);
                return new z69(str2, num3.intValue());
            default:
                int z50 = b9f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = b9f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = b9f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        b9f.y(parcel, readInt30);
                    } else {
                        str23 = b9f.h(parcel, readInt30);
                    }
                }
                b9f.m(parcel, z50);
                return new a79(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wf0[i];
            case 1:
                return new gm2[i];
            case 2:
                return new mv2[i];
            case 3:
                return new gk6[i];
            case 4:
                return new ha8[i];
            case 5:
                return new uw7[i];
            case 6:
                return new hxf[i];
            case 7:
                return new cxf[i];
            case 8:
                return new hk6[i];
            case 9:
                return new ia8[i];
            case 10:
                return new wkd[i];
            case 11:
                return new xkd[i];
            case 12:
                return new fld[i];
            case 13:
                return new pb8[i];
            case 14:
                return new jld[i];
            case 15:
                return new qb8[i];
            case 16:
                return new a75[i];
            case 17:
                return new wv9[i];
            case 18:
                return new cmd[i];
            case 19:
                return new nmd[i];
            case 20:
                return new vmd[i];
            case 21:
                return new gnd[i];
            case 22:
                return new lta[i];
            case 23:
                return new x69[i];
            case 24:
                return new v69[i];
            case 25:
                return new lcc[i];
            case 26:
                return new znd[i];
            case 27:
                return new y69[i];
            case 28:
                return new z69[i];
            default:
                return new a79[i];
        }
    }
}
