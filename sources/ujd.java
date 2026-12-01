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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ujd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ujd(byte b) {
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
        yod yodVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        xjd xjdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = w3f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = w3f.h(parcel, readInt);
                    } else if (c != 2) {
                        w3f.y(parcel, readInt);
                    } else {
                        str13 = w3f.h(parcel, readInt);
                    }
                }
                w3f.m(parcel, z5);
                return new l43(str, str13);
            case 1:
                try {
                    return t29.a(parcel.readString());
                } catch (s29 e) {
                    qmb.h(e);
                    return null;
                }
            case 2:
                int z6 = w3f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = w3f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = w3f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = w3f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        w3f.y(parcel, readInt2);
                    } else {
                        str16 = w3f.h(parcel, readInt2);
                    }
                }
                w3f.m(parcel, z6);
                return new u29(str14, bArr, str15, str16);
            case 3:
                int z7 = w3f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = w3f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = w3f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        w3f.y(parcel, readInt3);
                    } else {
                        f3 = w3f.r(parcel, readInt3);
                    }
                }
                w3f.m(parcel, z7);
                return new xjd(f, f2, f3);
            case 4:
                int z8 = w3f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = w3f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        w3f.y(parcel, readInt4);
                    } else {
                        bundle = w3f.a(parcel, readInt4);
                    }
                }
                w3f.m(parcel, z8);
                dkd dkdVar = new dkd();
                dkdVar.a = str12;
                dkdVar.b = bundle;
                return dkdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return ki9.a(readString);
                } catch (ji9 e2) {
                    qmb.h(e2);
                    return null;
                }
            case 6:
                int z9 = w3f.z(parcel);
                xjd xjdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        xjdVar = (xjd) w3f.g(parcel, readInt5, xjd.CREATOR);
                    } else if (c5 != 3) {
                        w3f.y(parcel, readInt5);
                    } else {
                        xjdVar2 = (xjd) w3f.g(parcel, readInt5, xjd.CREATOR);
                    }
                }
                w3f.m(parcel, z9);
                return new mkd(xjdVar, xjdVar2);
            case 7:
                int z10 = w3f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        w3f.y(parcel, readInt6);
                    } else {
                        str11 = w3f.h(parcel, readInt6);
                    }
                }
                w3f.m(parcel, z10);
                return new skd(str11);
            case 8:
                try {
                    return czb.a(parcel.readString());
                } catch (dzb e3) {
                    qmb.h(e3);
                    return null;
                }
            case 9:
                int z11 = w3f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = w3f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        w3f.y(parcel, readInt7);
                    } else {
                        str17 = w3f.h(parcel, readInt7);
                    }
                }
                w3f.m(parcel, z11);
                return new ezb(str10, str17);
            case 10:
                try {
                    return py.a(parcel.readString());
                } catch (oy e4) {
                    qmb.h(e4);
                    return null;
                }
            case 11:
                int z12 = w3f.z(parcel);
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
                            str9 = w3f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = w3f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = w3f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = w3f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = w3f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = w3f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = w3f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = w3f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = w3f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = w3f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = w3f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = w3f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = w3f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = w3f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = w3f.h(parcel, readInt8);
                            break;
                        default:
                            w3f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                w3f.m(parcel, z12);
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
                int z14 = w3f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = w3f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        w3f.y(parcel, readInt9);
                    } else {
                        str31 = w3f.h(parcel, readInt9);
                    }
                }
                w3f.m(parcel, z14);
                t64 t64Var = new t64();
                t64Var.a = str8;
                t64Var.b = str31;
                return t64Var;
            case 13:
                int z15 = w3f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        w3f.y(parcel, readInt10);
                    } else {
                        str7 = w3f.h(parcel, readInt10);
                    }
                }
                w3f.m(parcel, z15);
                return new dfd(str7);
            case 14:
                int z16 = w3f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                cf0 cf0Var = null;
                ff0 ff0Var = null;
                gf0 gf0Var = null;
                if0 if0Var = null;
                hf0 hf0Var = null;
                df0 df0Var = null;
                byte[] bArr2 = null;
                af0 af0Var = null;
                ze0 ze0Var = null;
                bf0 bf0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    df0 df0Var2 = df0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = w3f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = w3f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = w3f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = w3f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) w3f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            cf0Var = (cf0) w3f.g(parcel, readInt11, cf0.CREATOR);
                            break;
                        case '\b':
                            ff0Var = (ff0) w3f.g(parcel, readInt11, ff0.CREATOR);
                            break;
                        case '\t':
                            gf0Var = (gf0) w3f.g(parcel, readInt11, gf0.CREATOR);
                            break;
                        case '\n':
                            if0Var = (if0) w3f.g(parcel, readInt11, if0.CREATOR);
                            break;
                        case 11:
                            hf0Var = (hf0) w3f.g(parcel, readInt11, hf0.CREATOR);
                            break;
                        case '\f':
                            df0Var = (df0) w3f.g(parcel, readInt11, df0.CREATOR);
                            continue;
                        case '\r':
                            ze0Var = (ze0) w3f.g(parcel, readInt11, ze0.CREATOR);
                            break;
                        case 14:
                            af0Var = (af0) w3f.g(parcel, readInt11, af0.CREATOR);
                            break;
                        case 15:
                            bf0Var = (bf0) w3f.g(parcel, readInt11, bf0.CREATOR);
                            break;
                        case 16:
                            bArr2 = w3f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = w3f.n(parcel, readInt11);
                            break;
                        default:
                            w3f.y(parcel, readInt11);
                            break;
                    }
                    df0Var = df0Var2;
                }
                w3f.m(parcel, z16);
                jf0 jf0Var = new jf0();
                jf0Var.a = i4;
                jf0Var.b = str6;
                jf0Var.F = bArr2;
                jf0Var.c = str32;
                jf0Var.d = i5;
                jf0Var.e = pointArr;
                jf0Var.G = z17;
                jf0Var.f = cf0Var;
                jf0Var.h = ff0Var;
                jf0Var.n = gf0Var;
                jf0Var.r = if0Var;
                jf0Var.s = hf0Var;
                jf0Var.w = df0Var;
                jf0Var.x = ze0Var;
                jf0Var.y = af0Var;
                jf0Var.E = bf0Var;
                return jf0Var;
            case 15:
                int z18 = w3f.z(parcel);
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
                            str5 = w3f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = w3f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = w3f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = w3f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = w3f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = w3f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = w3f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = w3f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = w3f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = w3f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = w3f.h(parcel, readInt12);
                            break;
                        default:
                            w3f.y(parcel, readInt12);
                            break;
                    }
                }
                w3f.m(parcel, z18);
                gfd gfdVar = new gfd();
                gfdVar.a = str5;
                gfdVar.b = str33;
                gfdVar.c = str34;
                gfdVar.d = str35;
                gfdVar.e = str36;
                gfdVar.f = str37;
                gfdVar.h = str38;
                gfdVar.n = str39;
                gfdVar.r = str40;
                gfdVar.s = z4;
                gfdVar.w = str41;
                return gfdVar;
            case 16:
                int z19 = w3f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        w3f.y(parcel, readInt13);
                    } else {
                        str4 = w3f.h(parcel, readInt13);
                    }
                }
                w3f.m(parcel, z19);
                return new lfd(str4);
            case 17:
                return new rxd(parcel.readStrongBinder());
            case 18:
                int z20 = w3f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = w3f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = w3f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = w3f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        w3f.y(parcel, readInt14);
                    } else {
                        z21 = w3f.n(parcel, readInt14);
                    }
                }
                w3f.m(parcel, z20);
                return new ha4(str42, i6, j, z21);
            case 19:
                int z22 = w3f.z(parcel);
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
                            j2 = w3f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = w3f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = w3f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = w3f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = w3f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = w3f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = w3f.n(parcel, readInt15);
                            break;
                        default:
                            w3f.y(parcel, readInt15);
                            break;
                    }
                }
                w3f.m(parcel, z22);
                return new z9(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = w3f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        w3f.y(parcel, readInt16);
                    } else {
                        z3 = w3f.n(parcel, readInt16);
                    }
                }
                w3f.m(parcel, z26);
                return new wgc(z3);
            case 21:
                try {
                    return xgc.a(parcel.readString());
                } catch (pmd e5) {
                    qmb.h(e5);
                    return null;
                }
            case 22:
                int z27 = w3f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        w3f.y(parcel, readInt17);
                    } else {
                        arrayList = w3f.l(parcel, readInt17, aic.CREATOR);
                    }
                }
                w3f.m(parcel, z27);
                return new zhc(arrayList);
            case 23:
                int z28 = w3f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = w3f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        w3f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        w3f.y(parcel, readInt18);
                    } else {
                        w3f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                w3f.m(parcel, z28);
                return new aic(i3, s, s2);
            case 24:
                int z29 = w3f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        yodVar = (yod) w3f.g(parcel, readInt19, yod.CREATOR);
                    } else if (c10 == 3) {
                        i2 = w3f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = w3f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        w3f.y(parcel, readInt19);
                    } else {
                        i8 = w3f.u(parcel, readInt19);
                    }
                }
                w3f.m(parcel, z29);
                return new fnd(yodVar, i2, i7, i8);
            case 25:
                int z30 = w3f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = w3f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = w3f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        w3f.y(parcel, readInt20);
                    } else {
                        str45 = w3f.h(parcel, readInt20);
                    }
                }
                w3f.m(parcel, z30);
                return new yod(str3, str44, str45);
            case 26:
                int z31 = w3f.z(parcel);
                boolean z32 = false;
                l43 l43Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = w3f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = w3f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = w3f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        w3f.y(parcel, readInt21);
                    } else {
                        l43Var = (l43) w3f.g(parcel, readInt21, l43.CREATOR);
                    }
                }
                w3f.m(parcel, z31);
                return new i56(z2, str2, z32, l43Var);
            case 27:
                int z33 = w3f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        w3f.y(parcel, readInt22);
                    } else {
                        i = w3f.u(parcel, readInt22);
                    }
                }
                w3f.m(parcel, z33);
                return new bqd(i);
            case 28:
                int z34 = w3f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = w3f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = w3f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = w3f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = w3f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        w3f.y(parcel, readInt23);
                    } else {
                        str46 = w3f.h(parcel, readInt23);
                    }
                }
                w3f.m(parcel, z34);
                Pattern pattern = ee1.a;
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
                int z35 = w3f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                qw6 qw6Var = null;
                ArrayList arrayList2 = null;
                wrb wrbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                gic gicVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = w3f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = w3f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = w3f.h(parcel, readInt24);
                            break;
                        case 5:
                            qw6Var = (qw6) w3f.g(parcel, readInt24, qw6.CREATOR);
                            break;
                        case 6:
                            j5 = w3f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = w3f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            wrbVar = (wrb) w3f.g(parcel, readInt24, wrb.CREATOR);
                            break;
                        case '\t':
                            str51 = w3f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = w3f.l(parcel, readInt24, z9.CREATOR);
                            break;
                        case 11:
                            arrayList4 = w3f.l(parcel, readInt24, y9.CREATOR);
                            break;
                        case '\f':
                            str52 = w3f.h(parcel, readInt24);
                            break;
                        case '\r':
                            gicVar = (gic) w3f.g(parcel, readInt24, gic.CREATOR);
                            break;
                        case 14:
                            j6 = w3f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = w3f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = w3f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = w3f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = w3f.h(parcel, readInt24);
                            break;
                        default:
                            w3f.y(parcel, readInt24);
                            break;
                    }
                }
                w3f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, qw6Var, j5, arrayList2, wrbVar, str51, arrayList3, arrayList4, str52, gicVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new l43[i];
            case 1:
                return new t29[i];
            case 2:
                return new u29[i];
            case 3:
                return new xjd[i];
            case 4:
                return new dkd[i];
            case 5:
                return new ki9[i];
            case 6:
                return new mkd[i];
            case 7:
                return new skd[i];
            case 8:
                return new czb[i];
            case 9:
                return new ezb[i];
            case 10:
                return new py[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new t64[i];
            case 13:
                return new dfd[i];
            case 14:
                return new jf0[i];
            case 15:
                return new gfd[i];
            case 16:
                return new lfd[i];
            case 17:
                return new rxd[i];
            case 18:
                return new ha4[i];
            case 19:
                return new z9[i];
            case 20:
                return new wgc[i];
            case 21:
                return new xgc[i];
            case 22:
                return new zhc[i];
            case 23:
                return new aic[i];
            case 24:
                return new fnd[i];
            case 25:
                return new yod[i];
            case 26:
                return new i56[i];
            case 27:
                return new bqd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
