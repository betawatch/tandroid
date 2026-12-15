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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mkd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ mkd(byte b) {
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
                int z7 = l9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = l9f.u(parcel, readInt);
                    } else if (c != 3) {
                        l9f.y(parcel, readInt);
                    } else {
                        strArr = l9f.i(parcel, readInt);
                    }
                }
                l9f.m(parcel, z7);
                wf0 wf0Var = new wf0();
                wf0Var.a = i;
                wf0Var.b = strArr;
                return wf0Var;
            case 1:
                int z8 = l9f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        l9f.y(parcel, readInt2);
                    } else {
                        intent = (Intent) l9f.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                l9f.m(parcel, z8);
                return new gm2(intent);
            case 2:
                int z9 = l9f.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = l9f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = l9f.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) l9f.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = l9f.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        l9f.y(parcel, readInt3);
                    } else {
                        num = l9f.v(parcel, readInt3);
                    }
                }
                l9f.m(parcel, z9);
                return new mv2(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = l9f.z(parcel);
                jk6 jk6Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) l9f.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        l9f.y(parcel, readInt4);
                    } else {
                        jk6Var = (jk6) l9f.g(parcel, readInt4, jk6.CREATOR);
                    }
                }
                l9f.m(parcel, z10);
                return new ik6(status, jk6Var);
            case 4:
                int z11 = l9f.z(parcel);
                pe1 pe1Var = null;
                UserAddress userAddress = null;
                sb8 sb8Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = l9f.h(parcel, readInt5);
                            break;
                        case 2:
                            pe1Var = (pe1) l9f.g(parcel, readInt5, pe1.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) l9f.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            sb8Var = (sb8) l9f.g(parcel, readInt5, sb8.CREATOR);
                            break;
                        case 5:
                            str11 = l9f.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = l9f.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = l9f.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = l9f.a(parcel, readInt5);
                            break;
                        default:
                            l9f.y(parcel, readInt5);
                            break;
                    }
                }
                l9f.m(parcel, z11);
                ka8 ka8Var = new ka8();
                ka8Var.a = str9;
                ka8Var.b = pe1Var;
                ka8Var.c = userAddress;
                ka8Var.d = sb8Var;
                ka8Var.e = str11;
                ka8Var.f = bundle2;
                ka8Var.h = str12;
                ka8Var.n = bundle3;
                return ka8Var;
            case 5:
                int z12 = l9f.z(parcel);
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
                            arrayList2 = l9f.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = l9f.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = l9f.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = l9f.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = l9f.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = l9f.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = l9f.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = l9f.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = l9f.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = l9f.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = l9f.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = l9f.u(parcel, readInt6);
                            break;
                        case 14:
                            i18 = l9f.u(parcel, readInt6);
                            break;
                        case 15:
                            i19 = l9f.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = l9f.u(parcel, readInt6);
                            break;
                        case 17:
                            i21 = l9f.u(parcel, readInt6);
                            break;
                        case 18:
                            i22 = l9f.u(parcel, readInt6);
                            break;
                        case 19:
                            i23 = l9f.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = l9f.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = l9f.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = l9f.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = l9f.u(parcel, readInt6);
                            break;
                        case 24:
                            i28 = l9f.u(parcel, readInt6);
                            break;
                        case 25:
                            i29 = l9f.u(parcel, readInt6);
                            break;
                        case 26:
                            i30 = l9f.u(parcel, readInt6);
                            break;
                        case 27:
                            i31 = l9f.u(parcel, readInt6);
                            break;
                        case 28:
                            i32 = l9f.u(parcel, readInt6);
                            break;
                        case 29:
                            i33 = l9f.u(parcel, readInt6);
                            break;
                        case rv7.S /* 30 */:
                            i34 = l9f.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = l9f.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = l9f.u(parcel, readInt6);
                            break;
                        case '!':
                            iBinder = l9f.t(parcel, readInt6);
                            break;
                        case '\"':
                            z13 = l9f.n(parcel, readInt6);
                            break;
                        case '#':
                            z14 = l9f.n(parcel, readInt6);
                            break;
                        default:
                            l9f.y(parcel, readInt6);
                            break;
                    }
                }
                l9f.m(parcel, z12);
                return new xw7(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = l9f.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = l9f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = l9f.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        l9f.y(parcel, readInt7);
                    } else {
                        z17 = l9f.n(parcel, readInt7);
                    }
                }
                l9f.m(parcel, z15);
                return new rxf(i7, z16, z17);
            case 7:
                int z18 = l9f.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        l9f.y(parcel, readInt8);
                    } else {
                        z6 = l9f.n(parcel, readInt8);
                    }
                }
                l9f.m(parcel, z18);
                return new mxf(z6);
            case 8:
                int z19 = l9f.z(parcel);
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
                            z20 = l9f.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = l9f.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = l9f.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = l9f.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = l9f.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = l9f.n(parcel, readInt9);
                            break;
                        default:
                            l9f.y(parcel, readInt9);
                            break;
                    }
                }
                l9f.m(parcel, z19);
                return new jk6(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = l9f.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                ota otaVar = null;
                ArrayList arrayList3 = null;
                tb8 tb8Var = null;
                scc sccVar = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = l9f.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = l9f.n(parcel, readInt10);
                            break;
                        case 3:
                            qe1Var = (qe1) l9f.g(parcel, readInt10, qe1.CREATOR);
                            break;
                        case 4:
                            z28 = l9f.n(parcel, readInt10);
                            break;
                        case 5:
                            otaVar = (ota) l9f.g(parcel, readInt10, ota.CREATOR);
                            break;
                        case 6:
                            arrayList3 = l9f.e(parcel, readInt10);
                            break;
                        case 7:
                            tb8Var = (tb8) l9f.g(parcel, readInt10, tb8.CREATOR);
                            break;
                        case '\b':
                            sccVar = (scc) l9f.g(parcel, readInt10, scc.CREATOR);
                            break;
                        case '\t':
                            z = l9f.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = l9f.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = l9f.a(parcel, readInt10);
                            break;
                        default:
                            l9f.y(parcel, readInt10);
                            break;
                    }
                }
                l9f.m(parcel, z26);
                la8 la8Var = new la8();
                la8Var.a = z5;
                la8Var.b = z27;
                la8Var.c = qe1Var;
                la8Var.d = z28;
                la8Var.e = otaVar;
                la8Var.f = arrayList3;
                la8Var.h = tb8Var;
                la8Var.n = sccVar;
                la8Var.r = z;
                la8Var.s = str14;
                la8Var.w = bundle4;
                return la8Var;
            case 10:
                int z29 = l9f.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                vpd vpdVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = l9f.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = l9f.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = l9f.u(parcel, readInt11);
                            break;
                        case 5:
                            vsVar = (vs) l9f.g(parcel, readInt11, vs.CREATOR);
                            break;
                        case 6:
                            i38 = l9f.u(parcel, readInt11);
                            break;
                        case 7:
                            vpdVar = (vpd) l9f.g(parcel, readInt11, vpd.CREATOR);
                            break;
                        case '\b':
                            d2 = l9f.q(parcel, readInt11);
                            break;
                        default:
                            l9f.y(parcel, readInt11);
                            break;
                    }
                }
                l9f.m(parcel, z29);
                fld fldVar = new fld();
                fldVar.a = d;
                fldVar.b = z4;
                fldVar.c = i37;
                fldVar.d = vsVar;
                fldVar.e = i38;
                fldVar.f = vpdVar;
                fldVar.h = d2;
                return fldVar;
            case 11:
                int z30 = l9f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        l9f.y(parcel, readInt12);
                    } else {
                        j = l9f.w(parcel, readInt12);
                    }
                }
                l9f.m(parcel, z30);
                return new gld(j);
            case 12:
                int z31 = l9f.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = l9f.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = l9f.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = l9f.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        l9f.y(parcel, readInt13);
                    } else {
                        j4 = l9f.w(parcel, readInt13);
                    }
                }
                l9f.m(parcel, z31);
                return new old(i39, i40, j3, j4);
            case 13:
                int z32 = l9f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = l9f.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        l9f.y(parcel, readInt14);
                    } else {
                        str8 = l9f.h(parcel, readInt14);
                    }
                }
                l9f.m(parcel, z32);
                sb8 sb8Var2 = new sb8();
                sb8Var2.a = i6;
                sb8Var2.b = str8;
                return sb8Var2;
            case 14:
                int z33 = l9f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        l9f.y(parcel, readInt15);
                    } else {
                        z3 = l9f.n(parcel, readInt15);
                    }
                }
                l9f.m(parcel, z33);
                return new sld(z3);
            case 15:
                int z34 = l9f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = l9f.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        l9f.y(parcel, readInt16);
                    } else {
                        bundle = l9f.a(parcel, readInt16);
                    }
                }
                l9f.m(parcel, z34);
                tb8 tb8Var2 = new tb8();
                tb8Var2.a = i5;
                tb8Var2.b = bundle;
                return tb8Var2;
            case 16:
                int z35 = l9f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        l9f.y(parcel, readInt17);
                    } else {
                        z2 = l9f.n(parcel, readInt17);
                    }
                }
                l9f.m(parcel, z35);
                return new c75(z2);
            case 17:
                int z36 = l9f.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = l9f.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = l9f.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = l9f.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = l9f.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        l9f.y(parcel, readInt18);
                    } else {
                        i43 = l9f.u(parcel, readInt18);
                    }
                }
                l9f.m(parcel, z36);
                return new zv9(i41, i42, i43, z37, z38);
            case 18:
                int z39 = l9f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        l9f.y(parcel, readInt19);
                    } else {
                        str7 = l9f.h(parcel, readInt19);
                    }
                }
                l9f.m(parcel, z39);
                return new lmd(str7);
            case 19:
                int z40 = l9f.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = l9f.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = l9f.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = l9f.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        l9f.y(parcel, readInt20);
                    } else {
                        i4 = l9f.u(parcel, readInt20);
                    }
                }
                l9f.m(parcel, z40);
                return new wmd(bArr2 == null ? null : gqe.o(bArr2.length, bArr2), bArr3 == null ? null : gqe.o(bArr3.length, bArr3), bArr4 != null ? gqe.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = l9f.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = l9f.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = l9f.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = l9f.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        l9f.y(parcel, readInt21);
                    } else {
                        i44 = l9f.u(parcel, readInt21);
                    }
                }
                l9f.m(parcel, z41);
                return new end(i3, i44, str6, str15);
            case 21:
                int z42 = l9f.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        l9f.y(parcel, readInt22);
                    } else {
                        bArr = l9f.c(parcel, readInt22);
                    }
                }
                l9f.m(parcel, z42);
                return new pnd(bArr);
            case 22:
                int z43 = l9f.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        l9f.y(parcel, readInt23);
                    } else {
                        arrayList = l9f.j(parcel, readInt23);
                    }
                }
                l9f.m(parcel, z43);
                ota otaVar2 = new ota();
                otaVar2.a = arrayList;
                return otaVar2;
            case 23:
                int z44 = l9f.z(parcel);
                d79 d79Var = null;
                g79 g79Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                n60 n60Var = null;
                Integer num2 = null;
                i4c i4cVar = null;
                String str16 = null;
                g60 g60Var = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            d79Var = (d79) l9f.g(parcel, readInt24, d79.CREATOR);
                            break;
                        case 3:
                            g79Var = (g79) l9f.g(parcel, readInt24, g79.CREATOR);
                            break;
                        case 4:
                            bArr5 = l9f.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = l9f.l(parcel, readInt24, c79.CREATOR);
                            break;
                        case 6:
                            int x = l9f.x(parcel, readInt24);
                            if (x != 0) {
                                l9f.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = l9f.l(parcel, readInt24, b79.CREATOR);
                            break;
                        case '\b':
                            n60Var = (n60) l9f.g(parcel, readInt24, n60.CREATOR);
                            break;
                        case '\t':
                            num2 = l9f.v(parcel, readInt24);
                            break;
                        case '\n':
                            i4cVar = (i4c) l9f.g(parcel, readInt24, i4c.CREATOR);
                            break;
                        case 11:
                            str16 = l9f.h(parcel, readInt24);
                            break;
                        case '\f':
                            g60Var = (g60) l9f.g(parcel, readInt24, g60.CREATOR);
                            break;
                        case '\r':
                            str17 = l9f.h(parcel, readInt24);
                            break;
                        case 14:
                            resultReceiver = (ResultReceiver) l9f.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt24);
                            break;
                    }
                }
                l9f.m(parcel, z44);
                return new a79(d79Var, g79Var, bArr5, arrayList4, d3, arrayList5, n60Var, num2, i4cVar, str16, g60Var, str17, resultReceiver);
            case 24:
                int z45 = l9f.z(parcel);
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
                            str18 = l9f.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = l9f.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = l9f.b(parcel, readInt25);
                            break;
                        case 4:
                            k60Var = (k60) l9f.g(parcel, readInt25, k60.CREATOR);
                            break;
                        case 5:
                            j60Var = (j60) l9f.g(parcel, readInt25, j60.CREATOR);
                            break;
                        case 6:
                            l60Var = (l60) l9f.g(parcel, readInt25, l60.CREATOR);
                            break;
                        case 7:
                            h60Var = (h60) l9f.g(parcel, readInt25, h60.CREATOR);
                            break;
                        case '\b':
                            str20 = l9f.h(parcel, readInt25);
                            break;
                        case '\t':
                            l9f.h(parcel, readInt25);
                            break;
                        default:
                            l9f.y(parcel, readInt25);
                            break;
                    }
                }
                l9f.m(parcel, z45);
                return new y69(str18, str19, bArr6, k60Var, j60Var, l60Var, h60Var, str20);
            case 25:
                int z46 = l9f.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = l9f.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = l9f.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        l9f.y(parcel, readInt26);
                    } else {
                        str21 = l9f.h(parcel, readInt26);
                    }
                }
                l9f.m(parcel, z46);
                scc sccVar2 = new scc();
                sccVar2.a = i2;
                sccVar2.b = str5;
                sccVar2.c = str21;
                return sccVar2;
            case 26:
                int z47 = l9f.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = l9f.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        l9f.y(parcel, readInt27);
                    } else {
                        arrayList6 = l9f.l(parcel, readInt27, qoe.CREATOR);
                    }
                }
                l9f.m(parcel, z47);
                return new iod(str4, arrayList6);
            case 27:
                int z48 = l9f.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = l9f.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = l9f.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        l9f.y(parcel, readInt28);
                    } else {
                        arrayList7 = l9f.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                l9f.m(parcel, z48);
                return new b79(str3, bArr7, arrayList7);
            case 28:
                int z49 = l9f.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = l9f.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        l9f.y(parcel, readInt29);
                    } else {
                        num3 = l9f.v(parcel, readInt29);
                    }
                }
                l9f.m(parcel, z49);
                return new c79(str2, num3.intValue());
            default:
                int z50 = l9f.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = l9f.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = l9f.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        l9f.y(parcel, readInt30);
                    } else {
                        str23 = l9f.h(parcel, readInt30);
                    }
                }
                l9f.m(parcel, z50);
                return new d79(str, str22, str23);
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
                return new ik6[i];
            case 4:
                return new ka8[i];
            case 5:
                return new xw7[i];
            case 6:
                return new rxf[i];
            case 7:
                return new mxf[i];
            case 8:
                return new jk6[i];
            case 9:
                return new la8[i];
            case 10:
                return new fld[i];
            case 11:
                return new gld[i];
            case 12:
                return new old[i];
            case 13:
                return new sb8[i];
            case 14:
                return new sld[i];
            case 15:
                return new tb8[i];
            case 16:
                return new c75[i];
            case 17:
                return new zv9[i];
            case 18:
                return new lmd[i];
            case 19:
                return new wmd[i];
            case 20:
                return new end[i];
            case 21:
                return new pnd[i];
            case 22:
                return new ota[i];
            case 23:
                return new a79[i];
            case 24:
                return new y69[i];
            case 25:
                return new scc[i];
            case 26:
                return new iod[i];
            case 27:
                return new b79[i];
            case 28:
                return new c79[i];
            default:
                return new d79[i];
        }
    }
}
