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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bnd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ bnd(byte b) {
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
        fsd fsdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        end endVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = f7f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = f7f.h(parcel, readInt);
                    } else if (c != 2) {
                        f7f.y(parcel, readInt);
                    } else {
                        str13 = f7f.h(parcel, readInt);
                    }
                }
                f7f.m(parcel, z5);
                return new m53(str, str13);
            case 1:
                try {
                    return b69.a(parcel.readString());
                } catch (a69 e) {
                    xpb.f(e);
                    return null;
                }
            case 2:
                int z6 = f7f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = f7f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = f7f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = f7f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        f7f.y(parcel, readInt2);
                    } else {
                        str16 = f7f.h(parcel, readInt2);
                    }
                }
                f7f.m(parcel, z6);
                return new c69(str14, bArr, str15, str16);
            case 3:
                int z7 = f7f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = f7f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = f7f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        f7f.y(parcel, readInt3);
                    } else {
                        f3 = f7f.r(parcel, readInt3);
                    }
                }
                f7f.m(parcel, z7);
                return new end(f, f2, f3);
            case 4:
                int z8 = f7f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = f7f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        f7f.y(parcel, readInt4);
                    } else {
                        bundle = f7f.a(parcel, readInt4);
                    }
                }
                f7f.m(parcel, z8);
                knd kndVar = new knd();
                kndVar.a = str12;
                kndVar.b = bundle;
                return kndVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return dl9.a(readString);
                } catch (cl9 e2) {
                    xpb.f(e2);
                    return null;
                }
            case 6:
                int z9 = f7f.z(parcel);
                end endVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        endVar = (end) f7f.g(parcel, readInt5, end.CREATOR);
                    } else if (c5 != 3) {
                        f7f.y(parcel, readInt5);
                    } else {
                        endVar2 = (end) f7f.g(parcel, readInt5, end.CREATOR);
                    }
                }
                f7f.m(parcel, z9);
                return new tnd(endVar, endVar2);
            case 7:
                int z10 = f7f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        f7f.y(parcel, readInt6);
                    } else {
                        str11 = f7f.h(parcel, readInt6);
                    }
                }
                f7f.m(parcel, z10);
                return new znd(str11);
            case 8:
                try {
                    return h2c.a(parcel.readString());
                } catch (i2c e3) {
                    xpb.f(e3);
                    return null;
                }
            case 9:
                int z11 = f7f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = f7f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        f7f.y(parcel, readInt7);
                    } else {
                        str17 = f7f.h(parcel, readInt7);
                    }
                }
                f7f.m(parcel, z11);
                return new j2c(str10, str17);
            case 10:
                try {
                    return mz.a(parcel.readString());
                } catch (lz e4) {
                    xpb.f(e4);
                    return null;
                }
            case 11:
                int z12 = f7f.z(parcel);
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
                            str9 = f7f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = f7f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = f7f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = f7f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = f7f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = f7f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = f7f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = f7f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = f7f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = f7f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = f7f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = f7f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = f7f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = f7f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = f7f.h(parcel, readInt8);
                            break;
                        default:
                            f7f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                f7f.m(parcel, z12);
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
                int z14 = f7f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = f7f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        f7f.y(parcel, readInt9);
                    } else {
                        str31 = f7f.h(parcel, readInt9);
                    }
                }
                f7f.m(parcel, z14);
                u74 u74Var = new u74();
                u74Var.a = str8;
                u74Var.b = str31;
                return u74Var;
            case 13:
                int z15 = f7f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        f7f.y(parcel, readInt10);
                    } else {
                        str7 = f7f.h(parcel, readInt10);
                    }
                }
                f7f.m(parcel, z15);
                return new iid(str7);
            case 14:
                int z16 = f7f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                ag0 ag0Var = null;
                dg0 dg0Var = null;
                eg0 eg0Var = null;
                gg0 gg0Var = null;
                fg0 fg0Var = null;
                bg0 bg0Var = null;
                byte[] bArr2 = null;
                yf0 yf0Var = null;
                xf0 xf0Var = null;
                zf0 zf0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    bg0 bg0Var2 = bg0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = f7f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = f7f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = f7f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = f7f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) f7f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            ag0Var = (ag0) f7f.g(parcel, readInt11, ag0.CREATOR);
                            break;
                        case '\b':
                            dg0Var = (dg0) f7f.g(parcel, readInt11, dg0.CREATOR);
                            break;
                        case '\t':
                            eg0Var = (eg0) f7f.g(parcel, readInt11, eg0.CREATOR);
                            break;
                        case '\n':
                            gg0Var = (gg0) f7f.g(parcel, readInt11, gg0.CREATOR);
                            break;
                        case 11:
                            fg0Var = (fg0) f7f.g(parcel, readInt11, fg0.CREATOR);
                            break;
                        case '\f':
                            bg0Var = (bg0) f7f.g(parcel, readInt11, bg0.CREATOR);
                            continue;
                        case '\r':
                            xf0Var = (xf0) f7f.g(parcel, readInt11, xf0.CREATOR);
                            break;
                        case 14:
                            yf0Var = (yf0) f7f.g(parcel, readInt11, yf0.CREATOR);
                            break;
                        case 15:
                            zf0Var = (zf0) f7f.g(parcel, readInt11, zf0.CREATOR);
                            break;
                        case 16:
                            bArr2 = f7f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = f7f.n(parcel, readInt11);
                            break;
                        default:
                            f7f.y(parcel, readInt11);
                            break;
                    }
                    bg0Var = bg0Var2;
                }
                f7f.m(parcel, z16);
                hg0 hg0Var = new hg0();
                hg0Var.a = i4;
                hg0Var.b = str6;
                hg0Var.F = bArr2;
                hg0Var.c = str32;
                hg0Var.d = i5;
                hg0Var.e = pointArr;
                hg0Var.G = z17;
                hg0Var.f = ag0Var;
                hg0Var.h = dg0Var;
                hg0Var.n = eg0Var;
                hg0Var.r = gg0Var;
                hg0Var.s = fg0Var;
                hg0Var.w = bg0Var;
                hg0Var.x = xf0Var;
                hg0Var.y = yf0Var;
                hg0Var.E = zf0Var;
                return hg0Var;
            case 15:
                int z18 = f7f.z(parcel);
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
                            str5 = f7f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = f7f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = f7f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = f7f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = f7f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = f7f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = f7f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = f7f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = f7f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = f7f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = f7f.h(parcel, readInt12);
                            break;
                        default:
                            f7f.y(parcel, readInt12);
                            break;
                    }
                }
                f7f.m(parcel, z18);
                lid lidVar = new lid();
                lidVar.a = str5;
                lidVar.b = str33;
                lidVar.c = str34;
                lidVar.d = str35;
                lidVar.e = str36;
                lidVar.f = str37;
                lidVar.h = str38;
                lidVar.n = str39;
                lidVar.r = str40;
                lidVar.s = z4;
                lidVar.w = str41;
                return lidVar;
            case 16:
                int z19 = f7f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        f7f.y(parcel, readInt13);
                    } else {
                        str4 = f7f.h(parcel, readInt13);
                    }
                }
                f7f.m(parcel, z19);
                return new qid(str4);
            case 17:
                return new x0e(parcel.readStrongBinder());
            case 18:
                int z20 = f7f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = f7f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = f7f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = f7f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        f7f.y(parcel, readInt14);
                    } else {
                        z21 = f7f.n(parcel, readInt14);
                    }
                }
                f7f.m(parcel, z20);
                return new hb4(str42, i6, j, z21);
            case 19:
                int z22 = f7f.z(parcel);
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
                            j2 = f7f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = f7f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = f7f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = f7f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = f7f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = f7f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = f7f.n(parcel, readInt15);
                            break;
                        default:
                            f7f.y(parcel, readInt15);
                            break;
                    }
                }
                f7f.m(parcel, z22);
                return new ca(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = f7f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        f7f.y(parcel, readInt16);
                    } else {
                        z3 = f7f.n(parcel, readInt16);
                    }
                }
                f7f.m(parcel, z26);
                return new zjc(z3);
            case 21:
                try {
                    return akc.a(parcel.readString());
                } catch (wpd e5) {
                    xpb.f(e5);
                    return null;
                }
            case 22:
                int z27 = f7f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        f7f.y(parcel, readInt17);
                    } else {
                        arrayList = f7f.l(parcel, readInt17, flc.CREATOR);
                    }
                }
                f7f.m(parcel, z27);
                return new elc(arrayList);
            case 23:
                int z28 = f7f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = f7f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        f7f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        f7f.y(parcel, readInt18);
                    } else {
                        f7f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                f7f.m(parcel, z28);
                return new flc(i3, s, s2);
            case 24:
                int z29 = f7f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        fsdVar = (fsd) f7f.g(parcel, readInt19, fsd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = f7f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = f7f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        f7f.y(parcel, readInt19);
                    } else {
                        i8 = f7f.u(parcel, readInt19);
                    }
                }
                f7f.m(parcel, z29);
                return new lqd(fsdVar, i2, i7, i8);
            case 25:
                int z30 = f7f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = f7f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = f7f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        f7f.y(parcel, readInt20);
                    } else {
                        str45 = f7f.h(parcel, readInt20);
                    }
                }
                f7f.m(parcel, z30);
                return new fsd(str3, str44, str45);
            case 26:
                int z31 = f7f.z(parcel);
                boolean z32 = false;
                m53 m53Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = f7f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = f7f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = f7f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        f7f.y(parcel, readInt21);
                    } else {
                        m53Var = (m53) f7f.g(parcel, readInt21, m53.CREATOR);
                    }
                }
                f7f.m(parcel, z31);
                return new w76(z2, str2, z32, m53Var);
            case 27:
                int z33 = f7f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        f7f.y(parcel, readInt22);
                    } else {
                        i = f7f.u(parcel, readInt22);
                    }
                }
                f7f.m(parcel, z33);
                return new itd(i);
            case 28:
                int z34 = f7f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = f7f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = f7f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = f7f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = f7f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        f7f.y(parcel, readInt23);
                    } else {
                        str46 = f7f.h(parcel, readInt23);
                    }
                }
                f7f.m(parcel, z34);
                Pattern pattern = af1.a;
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
                int z35 = f7f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                ty6 ty6Var = null;
                ArrayList arrayList2 = null;
                dvb dvbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                llc llcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = f7f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = f7f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = f7f.h(parcel, readInt24);
                            break;
                        case 5:
                            ty6Var = (ty6) f7f.g(parcel, readInt24, ty6.CREATOR);
                            break;
                        case 6:
                            j5 = f7f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = f7f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            dvbVar = (dvb) f7f.g(parcel, readInt24, dvb.CREATOR);
                            break;
                        case '\t':
                            str51 = f7f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = f7f.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case 11:
                            arrayList4 = f7f.l(parcel, readInt24, ba.CREATOR);
                            break;
                        case '\f':
                            str52 = f7f.h(parcel, readInt24);
                            break;
                        case '\r':
                            llcVar = (llc) f7f.g(parcel, readInt24, llc.CREATOR);
                            break;
                        case 14:
                            j6 = f7f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = f7f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = f7f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = f7f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = f7f.h(parcel, readInt24);
                            break;
                        default:
                            f7f.y(parcel, readInt24);
                            break;
                    }
                }
                f7f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, ty6Var, j5, arrayList2, dvbVar, str51, arrayList3, arrayList4, str52, llcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m53[i];
            case 1:
                return new b69[i];
            case 2:
                return new c69[i];
            case 3:
                return new end[i];
            case 4:
                return new knd[i];
            case 5:
                return new dl9[i];
            case 6:
                return new tnd[i];
            case 7:
                return new znd[i];
            case 8:
                return new h2c[i];
            case 9:
                return new j2c[i];
            case 10:
                return new mz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new u74[i];
            case 13:
                return new iid[i];
            case 14:
                return new hg0[i];
            case 15:
                return new lid[i];
            case 16:
                return new qid[i];
            case 17:
                return new x0e[i];
            case 18:
                return new hb4[i];
            case 19:
                return new ca[i];
            case 20:
                return new zjc[i];
            case 21:
                return new akc[i];
            case 22:
                return new elc[i];
            case 23:
                return new flc[i];
            case 24:
                return new lqd[i];
            case 25:
                return new fsd[i];
            case 26:
                return new w76[i];
            case 27:
                return new itd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
