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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ukd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ukd(byte b) {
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
        ypd ypdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        xkd xkdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = u4f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = u4f.h(parcel, readInt);
                    } else if (c != 2) {
                        u4f.y(parcel, readInt);
                    } else {
                        str13 = u4f.h(parcel, readInt);
                    }
                }
                u4f.m(parcel, z5);
                return new f53(str, str13);
            case 1:
                try {
                    return l39.a(parcel.readString());
                } catch (k39 e) {
                    knb.h(e);
                    return null;
                }
            case 2:
                int z6 = u4f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = u4f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = u4f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = u4f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        u4f.y(parcel, readInt2);
                    } else {
                        str16 = u4f.h(parcel, readInt2);
                    }
                }
                u4f.m(parcel, z6);
                return new m39(str14, bArr, str15, str16);
            case 3:
                int z7 = u4f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = u4f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = u4f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        u4f.y(parcel, readInt3);
                    } else {
                        f3 = u4f.r(parcel, readInt3);
                    }
                }
                u4f.m(parcel, z7);
                return new xkd(f, f2, f3);
            case 4:
                int z8 = u4f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = u4f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        u4f.y(parcel, readInt4);
                    } else {
                        bundle = u4f.a(parcel, readInt4);
                    }
                }
                u4f.m(parcel, z8);
                dld dldVar = new dld();
                dldVar.a = str12;
                dldVar.b = bundle;
                return dldVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return aj9.a(readString);
                } catch (zi9 e2) {
                    knb.h(e2);
                    return null;
                }
            case 6:
                int z9 = u4f.z(parcel);
                xkd xkdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        xkdVar = (xkd) u4f.g(parcel, readInt5, xkd.CREATOR);
                    } else if (c5 != 3) {
                        u4f.y(parcel, readInt5);
                    } else {
                        xkdVar2 = (xkd) u4f.g(parcel, readInt5, xkd.CREATOR);
                    }
                }
                u4f.m(parcel, z9);
                return new mld(xkdVar, xkdVar2);
            case 7:
                int z10 = u4f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        u4f.y(parcel, readInt6);
                    } else {
                        str11 = u4f.h(parcel, readInt6);
                    }
                }
                u4f.m(parcel, z10);
                return new sld(str11);
            case 8:
                try {
                    return wzb.a(parcel.readString());
                } catch (xzb e3) {
                    knb.h(e3);
                    return null;
                }
            case 9:
                int z11 = u4f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = u4f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        u4f.y(parcel, readInt7);
                    } else {
                        str17 = u4f.h(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z11);
                return new yzb(str10, str17);
            case 10:
                try {
                    return dz.a(parcel.readString());
                } catch (cz e4) {
                    knb.h(e4);
                    return null;
                }
            case 11:
                int z12 = u4f.z(parcel);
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
                            str9 = u4f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = u4f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = u4f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = u4f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = u4f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = u4f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = u4f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = u4f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = u4f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = u4f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = u4f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = u4f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = u4f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = u4f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = u4f.h(parcel, readInt8);
                            break;
                        default:
                            u4f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                u4f.m(parcel, z12);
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
                int z14 = u4f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = u4f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        u4f.y(parcel, readInt9);
                    } else {
                        str31 = u4f.h(parcel, readInt9);
                    }
                }
                u4f.m(parcel, z14);
                o74 o74Var = new o74();
                o74Var.a = str8;
                o74Var.b = str31;
                return o74Var;
            case 13:
                int z15 = u4f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        u4f.y(parcel, readInt10);
                    } else {
                        str7 = u4f.h(parcel, readInt10);
                    }
                }
                u4f.m(parcel, z15);
                return new cgd(str7);
            case 14:
                int z16 = u4f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                qf0 qf0Var = null;
                tf0 tf0Var = null;
                uf0 uf0Var = null;
                wf0 wf0Var = null;
                vf0 vf0Var = null;
                rf0 rf0Var = null;
                byte[] bArr2 = null;
                of0 of0Var = null;
                nf0 nf0Var = null;
                pf0 pf0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    rf0 rf0Var2 = rf0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = u4f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = u4f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = u4f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = u4f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) u4f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            qf0Var = (qf0) u4f.g(parcel, readInt11, qf0.CREATOR);
                            break;
                        case '\b':
                            tf0Var = (tf0) u4f.g(parcel, readInt11, tf0.CREATOR);
                            break;
                        case '\t':
                            uf0Var = (uf0) u4f.g(parcel, readInt11, uf0.CREATOR);
                            break;
                        case '\n':
                            wf0Var = (wf0) u4f.g(parcel, readInt11, wf0.CREATOR);
                            break;
                        case 11:
                            vf0Var = (vf0) u4f.g(parcel, readInt11, vf0.CREATOR);
                            break;
                        case '\f':
                            rf0Var = (rf0) u4f.g(parcel, readInt11, rf0.CREATOR);
                            continue;
                        case '\r':
                            nf0Var = (nf0) u4f.g(parcel, readInt11, nf0.CREATOR);
                            break;
                        case 14:
                            of0Var = (of0) u4f.g(parcel, readInt11, of0.CREATOR);
                            break;
                        case 15:
                            pf0Var = (pf0) u4f.g(parcel, readInt11, pf0.CREATOR);
                            break;
                        case 16:
                            bArr2 = u4f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = u4f.n(parcel, readInt11);
                            break;
                        default:
                            u4f.y(parcel, readInt11);
                            break;
                    }
                    rf0Var = rf0Var2;
                }
                u4f.m(parcel, z16);
                xf0 xf0Var = new xf0();
                xf0Var.a = i4;
                xf0Var.b = str6;
                xf0Var.F = bArr2;
                xf0Var.c = str32;
                xf0Var.d = i5;
                xf0Var.e = pointArr;
                xf0Var.G = z17;
                xf0Var.f = qf0Var;
                xf0Var.h = tf0Var;
                xf0Var.n = uf0Var;
                xf0Var.r = wf0Var;
                xf0Var.s = vf0Var;
                xf0Var.w = rf0Var;
                xf0Var.x = nf0Var;
                xf0Var.y = of0Var;
                xf0Var.E = pf0Var;
                return xf0Var;
            case 15:
                int z18 = u4f.z(parcel);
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
                            str5 = u4f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = u4f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = u4f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = u4f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = u4f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = u4f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = u4f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = u4f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = u4f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = u4f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = u4f.h(parcel, readInt12);
                            break;
                        default:
                            u4f.y(parcel, readInt12);
                            break;
                    }
                }
                u4f.m(parcel, z18);
                fgd fgdVar = new fgd();
                fgdVar.a = str5;
                fgdVar.b = str33;
                fgdVar.c = str34;
                fgdVar.d = str35;
                fgdVar.e = str36;
                fgdVar.f = str37;
                fgdVar.h = str38;
                fgdVar.n = str39;
                fgdVar.r = str40;
                fgdVar.s = z4;
                fgdVar.w = str41;
                return fgdVar;
            case 16:
                int z19 = u4f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        u4f.y(parcel, readInt13);
                    } else {
                        str4 = u4f.h(parcel, readInt13);
                    }
                }
                u4f.m(parcel, z19);
                return new kgd(str4);
            case 17:
                return new ryd(parcel.readStrongBinder());
            case 18:
                int z20 = u4f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = u4f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = u4f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = u4f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        u4f.y(parcel, readInt14);
                    } else {
                        z21 = u4f.n(parcel, readInt14);
                    }
                }
                u4f.m(parcel, z20);
                return new bb4(str42, i6, j, z21);
            case 19:
                int z22 = u4f.z(parcel);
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
                            j2 = u4f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = u4f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = u4f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = u4f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = u4f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = u4f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = u4f.n(parcel, readInt15);
                            break;
                        default:
                            u4f.y(parcel, readInt15);
                            break;
                    }
                }
                u4f.m(parcel, z22);
                return new aa(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = u4f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        u4f.y(parcel, readInt16);
                    } else {
                        z3 = u4f.n(parcel, readInt16);
                    }
                }
                u4f.m(parcel, z26);
                return new uhc(z3);
            case 21:
                try {
                    return vhc.a(parcel.readString());
                } catch (pnd e5) {
                    knb.h(e5);
                    return null;
                }
            case 22:
                int z27 = u4f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        u4f.y(parcel, readInt17);
                    } else {
                        arrayList = u4f.l(parcel, readInt17, yic.CREATOR);
                    }
                }
                u4f.m(parcel, z27);
                return new xic(arrayList);
            case 23:
                int z28 = u4f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = u4f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        u4f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        u4f.y(parcel, readInt18);
                    } else {
                        u4f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                u4f.m(parcel, z28);
                return new yic(i3, s, s2);
            case 24:
                int z29 = u4f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        ypdVar = (ypd) u4f.g(parcel, readInt19, ypd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = u4f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = u4f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        u4f.y(parcel, readInt19);
                    } else {
                        i8 = u4f.u(parcel, readInt19);
                    }
                }
                u4f.m(parcel, z29);
                return new fod(ypdVar, i2, i7, i8);
            case 25:
                int z30 = u4f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = u4f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = u4f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        u4f.y(parcel, readInt20);
                    } else {
                        str45 = u4f.h(parcel, readInt20);
                    }
                }
                u4f.m(parcel, z30);
                return new ypd(str3, str44, str45);
            case 26:
                int z31 = u4f.z(parcel);
                boolean z32 = false;
                f53 f53Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = u4f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = u4f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = u4f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        u4f.y(parcel, readInt21);
                    } else {
                        f53Var = (f53) u4f.g(parcel, readInt21, f53.CREATOR);
                    }
                }
                u4f.m(parcel, z31);
                return new d66(z2, str2, z32, f53Var);
            case 27:
                int z33 = u4f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        u4f.y(parcel, readInt22);
                    } else {
                        i = u4f.u(parcel, readInt22);
                    }
                }
                u4f.m(parcel, z33);
                return new brd(i);
            case 28:
                int z34 = u4f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = u4f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = u4f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = u4f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = u4f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        u4f.y(parcel, readInt23);
                    } else {
                        str46 = u4f.h(parcel, readInt23);
                    }
                }
                u4f.m(parcel, z34);
                Pattern pattern = re1.a;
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
                int z35 = u4f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                kx6 kx6Var = null;
                ArrayList arrayList2 = null;
                rsb rsbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                ejc ejcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = u4f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = u4f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = u4f.h(parcel, readInt24);
                            break;
                        case 5:
                            kx6Var = (kx6) u4f.g(parcel, readInt24, kx6.CREATOR);
                            break;
                        case 6:
                            j5 = u4f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = u4f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            rsbVar = (rsb) u4f.g(parcel, readInt24, rsb.CREATOR);
                            break;
                        case '\t':
                            str51 = u4f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = u4f.l(parcel, readInt24, aa.CREATOR);
                            break;
                        case 11:
                            arrayList4 = u4f.l(parcel, readInt24, z9.CREATOR);
                            break;
                        case '\f':
                            str52 = u4f.h(parcel, readInt24);
                            break;
                        case '\r':
                            ejcVar = (ejc) u4f.g(parcel, readInt24, ejc.CREATOR);
                            break;
                        case 14:
                            j6 = u4f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = u4f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = u4f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = u4f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = u4f.h(parcel, readInt24);
                            break;
                        default:
                            u4f.y(parcel, readInt24);
                            break;
                    }
                }
                u4f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, kx6Var, j5, arrayList2, rsbVar, str51, arrayList3, arrayList4, str52, ejcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f53[i];
            case 1:
                return new l39[i];
            case 2:
                return new m39[i];
            case 3:
                return new xkd[i];
            case 4:
                return new dld[i];
            case 5:
                return new aj9[i];
            case 6:
                return new mld[i];
            case 7:
                return new sld[i];
            case 8:
                return new wzb[i];
            case 9:
                return new yzb[i];
            case 10:
                return new dz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new o74[i];
            case 13:
                return new cgd[i];
            case 14:
                return new xf0[i];
            case 15:
                return new fgd[i];
            case 16:
                return new kgd[i];
            case 17:
                return new ryd[i];
            case 18:
                return new bb4[i];
            case 19:
                return new aa[i];
            case 20:
                return new uhc[i];
            case 21:
                return new vhc[i];
            case 22:
                return new xic[i];
            case 23:
                return new yic[i];
            case 24:
                return new fod[i];
            case 25:
                return new ypd[i];
            case 26:
                return new d66[i];
            case 27:
                return new brd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
