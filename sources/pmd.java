// default package

import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pmd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ pmd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        int i3 = 0;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        trd trdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        smd smdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = t6f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = t6f.h(parcel, readInt);
                    } else if (c != 2) {
                        t6f.y(parcel, readInt);
                    } else {
                        str13 = t6f.h(parcel, readInt);
                    }
                }
                t6f.m(parcel, z5);
                return new i53(str, str13);
            case 1:
                try {
                    return c59.a(parcel.readString());
                } catch (b59 e) {
                    fpb.d(e);
                    return null;
                }
            case 2:
                int z6 = t6f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = t6f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = t6f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = t6f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        t6f.y(parcel, readInt2);
                    } else {
                        str16 = t6f.h(parcel, readInt2);
                    }
                }
                t6f.m(parcel, z6);
                return new d59(str14, bArr, str15, str16);
            case 3:
                int z7 = t6f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = t6f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = t6f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        t6f.y(parcel, readInt3);
                    } else {
                        f3 = t6f.r(parcel, readInt3);
                    }
                }
                t6f.m(parcel, z7);
                return new smd(f, f2, f3);
            case 4:
                int z8 = t6f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = t6f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        t6f.y(parcel, readInt4);
                    } else {
                        bundle = t6f.a(parcel, readInt4);
                    }
                }
                t6f.m(parcel, z8);
                ymd ymdVar = new ymd();
                ymdVar.a = str12;
                ymdVar.b = bundle;
                return ymdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return rk9.a(readString);
                } catch (qk9 e2) {
                    fpb.d(e2);
                    return null;
                }
            case 6:
                int z9 = t6f.z(parcel);
                smd smdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        smdVar = (smd) t6f.g(parcel, readInt5, smd.CREATOR);
                    } else if (c5 != 3) {
                        t6f.y(parcel, readInt5);
                    } else {
                        smdVar2 = (smd) t6f.g(parcel, readInt5, smd.CREATOR);
                    }
                }
                t6f.m(parcel, z9);
                return new hnd(smdVar, smdVar2);
            case 7:
                int z10 = t6f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        t6f.y(parcel, readInt6);
                    } else {
                        str11 = t6f.h(parcel, readInt6);
                    }
                }
                t6f.m(parcel, z10);
                return new nnd(str11);
            case 8:
                try {
                    return t1c.a(parcel.readString());
                } catch (u1c e3) {
                    fpb.d(e3);
                    return null;
                }
            case 9:
                int z11 = t6f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = t6f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        t6f.y(parcel, readInt7);
                    } else {
                        str17 = t6f.h(parcel, readInt7);
                    }
                }
                t6f.m(parcel, z11);
                return new v1c(str10, str17);
            case 10:
                try {
                    return iz.a(parcel.readString());
                } catch (hz e4) {
                    fpb.d(e4);
                    return null;
                }
            case 11:
                int z12 = t6f.z(parcel);
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt8 = parcel.readInt();
                    boolean z13 = z;
                    switch ((char) readInt8) {
                        case 2:
                            str9 = t6f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = t6f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = t6f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = t6f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = t6f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = t6f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = t6f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = t6f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = t6f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = t6f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = t6f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = t6f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = t6f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = t6f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = t6f.h(parcel, readInt8);
                            break;
                        default:
                            t6f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                t6f.m(parcel, z12);
                UserAddress userAddress = new UserAddress();
                userAddress.a = str9;
                userAddress.b = str18;
                userAddress.c = str19;
                userAddress.d = str20;
                userAddress.e = str21;
                userAddress.f = str22;
                userAddress.h = str23;
                userAddress.n = str24;
                userAddress.r = str25;
                userAddress.s = str26;
                userAddress.w = str27;
                userAddress.x = str28;
                userAddress.y = z;
                userAddress.E = str29;
                userAddress.F = str30;
                return userAddress;
            case 12:
                int z14 = t6f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = t6f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        t6f.y(parcel, readInt9);
                    } else {
                        str31 = t6f.h(parcel, readInt9);
                    }
                }
                t6f.m(parcel, z14);
                r74 r74Var = new r74();
                r74Var.a = str8;
                r74Var.b = str31;
                return r74Var;
            case 13:
                int z15 = t6f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        t6f.y(parcel, readInt10);
                    } else {
                        str7 = t6f.h(parcel, readInt10);
                    }
                }
                t6f.m(parcel, z15);
                return new xhd(str7);
            case 14:
                int z16 = t6f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                vf0 vf0Var = null;
                yf0 yf0Var = null;
                zf0 zf0Var = null;
                bg0 bg0Var = null;
                ag0 ag0Var = null;
                wf0 wf0Var = null;
                byte[] bArr2 = null;
                tf0 tf0Var = null;
                sf0 sf0Var = null;
                uf0 uf0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    wf0 wf0Var2 = wf0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = t6f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = t6f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = t6f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = t6f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) t6f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            vf0Var = (vf0) t6f.g(parcel, readInt11, vf0.CREATOR);
                            break;
                        case '\b':
                            yf0Var = (yf0) t6f.g(parcel, readInt11, yf0.CREATOR);
                            break;
                        case '\t':
                            zf0Var = (zf0) t6f.g(parcel, readInt11, zf0.CREATOR);
                            break;
                        case '\n':
                            bg0Var = (bg0) t6f.g(parcel, readInt11, bg0.CREATOR);
                            break;
                        case 11:
                            ag0Var = (ag0) t6f.g(parcel, readInt11, ag0.CREATOR);
                            break;
                        case '\f':
                            wf0Var = (wf0) t6f.g(parcel, readInt11, wf0.CREATOR);
                            continue;
                        case '\r':
                            sf0Var = (sf0) t6f.g(parcel, readInt11, sf0.CREATOR);
                            break;
                        case 14:
                            tf0Var = (tf0) t6f.g(parcel, readInt11, tf0.CREATOR);
                            break;
                        case 15:
                            uf0Var = (uf0) t6f.g(parcel, readInt11, uf0.CREATOR);
                            break;
                        case 16:
                            bArr2 = t6f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = t6f.n(parcel, readInt11);
                            break;
                        default:
                            t6f.y(parcel, readInt11);
                            break;
                    }
                    wf0Var = wf0Var2;
                }
                t6f.m(parcel, z16);
                cg0 cg0Var = new cg0();
                cg0Var.a = i4;
                cg0Var.b = str6;
                cg0Var.F = bArr2;
                cg0Var.c = str32;
                cg0Var.d = i5;
                cg0Var.e = pointArr;
                cg0Var.G = z17;
                cg0Var.f = vf0Var;
                cg0Var.h = yf0Var;
                cg0Var.n = zf0Var;
                cg0Var.r = bg0Var;
                cg0Var.s = ag0Var;
                cg0Var.w = wf0Var;
                cg0Var.x = sf0Var;
                cg0Var.y = tf0Var;
                cg0Var.E = uf0Var;
                return cg0Var;
            case 15:
                int z18 = t6f.z(parcel);
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            str5 = t6f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = t6f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = t6f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = t6f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = t6f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = t6f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = t6f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = t6f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = t6f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = t6f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = t6f.h(parcel, readInt12);
                            break;
                        default:
                            t6f.y(parcel, readInt12);
                            break;
                    }
                }
                t6f.m(parcel, z18);
                aid aidVar = new aid();
                aidVar.a = str5;
                aidVar.b = str33;
                aidVar.c = str34;
                aidVar.d = str35;
                aidVar.e = str36;
                aidVar.f = str37;
                aidVar.h = str38;
                aidVar.n = str39;
                aidVar.r = str40;
                aidVar.s = z4;
                aidVar.w = str41;
                return aidVar;
            case 16:
                int z19 = t6f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        t6f.y(parcel, readInt13);
                    } else {
                        str4 = t6f.h(parcel, readInt13);
                    }
                }
                t6f.m(parcel, z19);
                return new fid(str4);
            case 17:
                return new l0e(parcel.readStrongBinder());
            case 18:
                int z20 = t6f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = t6f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = t6f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = t6f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        t6f.y(parcel, readInt14);
                    } else {
                        z21 = t6f.n(parcel, readInt14);
                    }
                }
                t6f.m(parcel, z20);
                return new eb4(str42, i6, j, z21);
            case 19:
                int z22 = t6f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                String str43 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            j2 = t6f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = t6f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = t6f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = t6f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = t6f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = t6f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = t6f.n(parcel, readInt15);
                            break;
                        default:
                            t6f.y(parcel, readInt15);
                            break;
                    }
                }
                t6f.m(parcel, z22);
                return new ca(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = t6f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        t6f.y(parcel, readInt16);
                    } else {
                        z3 = t6f.n(parcel, readInt16);
                    }
                }
                t6f.m(parcel, z26);
                return new qjc(z3);
            case 21:
                try {
                    return rjc.a(parcel.readString());
                } catch (kpd e5) {
                    fpb.d(e5);
                    return null;
                }
            case 22:
                int z27 = t6f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        t6f.y(parcel, readInt17);
                    } else {
                        arrayList = t6f.l(parcel, readInt17, ukc.CREATOR);
                    }
                }
                t6f.m(parcel, z27);
                return new tkc(arrayList);
            case 23:
                int z28 = t6f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = t6f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        t6f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        t6f.y(parcel, readInt18);
                    } else {
                        t6f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                t6f.m(parcel, z28);
                return new ukc(i3, s, s2);
            case 24:
                int z29 = t6f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        trdVar = (trd) t6f.g(parcel, readInt19, trd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = t6f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = t6f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        t6f.y(parcel, readInt19);
                    } else {
                        i8 = t6f.u(parcel, readInt19);
                    }
                }
                t6f.m(parcel, z29);
                return new zpd(trdVar, i2, i7, i8);
            case 25:
                int z30 = t6f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = t6f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = t6f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        t6f.y(parcel, readInt20);
                    } else {
                        str45 = t6f.h(parcel, readInt20);
                    }
                }
                t6f.m(parcel, z30);
                return new trd(str3, str44, str45);
            case 26:
                int z31 = t6f.z(parcel);
                boolean z32 = false;
                i53 i53Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = t6f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = t6f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = t6f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        t6f.y(parcel, readInt21);
                    } else {
                        i53Var = (i53) t6f.g(parcel, readInt21, i53.CREATOR);
                    }
                }
                t6f.m(parcel, z31);
                return new r66(z2, str2, z32, i53Var);
            case 27:
                int z33 = t6f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        t6f.y(parcel, readInt22);
                    } else {
                        i = t6f.u(parcel, readInt22);
                    }
                }
                t6f.m(parcel, z33);
                return new wsd(i);
            case 28:
                int z34 = t6f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = t6f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = t6f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = t6f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = t6f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        t6f.y(parcel, readInt23);
                    } else {
                        str46 = t6f.h(parcel, readInt23);
                    }
                }
                t6f.m(parcel, z34);
                Pattern pattern = we1.a;
                if (str46 != null) {
                    try {
                        jSONObject = new JSONObject(str46);
                    } catch (JSONException unused) {
                    }
                    return new MediaError(str47, j4, num, str48, jSONObject);
                }
                jSONObject = null;
                return new MediaError(str47, j4, num, str48, jSONObject);
            default:
                int z35 = t6f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                ay6 ay6Var = null;
                ArrayList arrayList2 = null;
                lub lubVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                alc alcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = t6f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = t6f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = t6f.h(parcel, readInt24);
                            break;
                        case 5:
                            ay6Var = (ay6) t6f.g(parcel, readInt24, ay6.CREATOR);
                            break;
                        case 6:
                            j5 = t6f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = t6f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            lubVar = (lub) t6f.g(parcel, readInt24, lub.CREATOR);
                            break;
                        case '\t':
                            str51 = t6f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = t6f.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case 11:
                            arrayList4 = t6f.l(parcel, readInt24, ba.CREATOR);
                            break;
                        case '\f':
                            str52 = t6f.h(parcel, readInt24);
                            break;
                        case '\r':
                            alcVar = (alc) t6f.g(parcel, readInt24, alc.CREATOR);
                            break;
                        case 14:
                            j6 = t6f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = t6f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = t6f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = t6f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = t6f.h(parcel, readInt24);
                            break;
                        default:
                            t6f.y(parcel, readInt24);
                            break;
                    }
                }
                t6f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, ay6Var, j5, arrayList2, lubVar, str51, arrayList3, arrayList4, str52, alcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new i53[i];
            case 1:
                return new c59[i];
            case 2:
                return new d59[i];
            case 3:
                return new smd[i];
            case 4:
                return new ymd[i];
            case 5:
                return new rk9[i];
            case 6:
                return new hnd[i];
            case 7:
                return new nnd[i];
            case 8:
                return new t1c[i];
            case 9:
                return new v1c[i];
            case 10:
                return new iz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new r74[i];
            case 13:
                return new xhd[i];
            case 14:
                return new cg0[i];
            case 15:
                return new aid[i];
            case 16:
                return new fid[i];
            case 17:
                return new l0e[i];
            case 18:
                return new eb4[i];
            case 19:
                return new ca[i];
            case 20:
                return new qjc[i];
            case 21:
                return new rjc[i];
            case 22:
                return new tkc[i];
            case 23:
                return new ukc[i];
            case 24:
                return new zpd[i];
            case 25:
                return new trd[i];
            case 26:
                return new r66[i];
            case 27:
                return new wsd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
