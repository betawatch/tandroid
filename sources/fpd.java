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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class fpd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fpd(byte b) {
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
        iud iudVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        ipd ipdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = n9f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = n9f.h(parcel, readInt);
                    } else if (c != 2) {
                        n9f.y(parcel, readInt);
                    } else {
                        str13 = n9f.h(parcel, readInt);
                    }
                }
                n9f.m(parcel, z5);
                return new a63(str, str13);
            case 1:
                try {
                    return g79.a(parcel.readString());
                } catch (f79 e) {
                    trb.c(e);
                    return null;
                }
            case 2:
                int z6 = n9f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = n9f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = n9f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = n9f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        n9f.y(parcel, readInt2);
                    } else {
                        str16 = n9f.h(parcel, readInt2);
                    }
                }
                n9f.m(parcel, z6);
                return new h79(str14, bArr, str15, str16);
            case 3:
                int z7 = n9f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = n9f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = n9f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        n9f.y(parcel, readInt3);
                    } else {
                        f3 = n9f.r(parcel, readInt3);
                    }
                }
                n9f.m(parcel, z7);
                return new ipd(f, f2, f3);
            case 4:
                int z8 = n9f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = n9f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        n9f.y(parcel, readInt4);
                    } else {
                        bundle = n9f.a(parcel, readInt4);
                    }
                }
                n9f.m(parcel, z8);
                opd opdVar = new opd();
                opdVar.a = str12;
                opdVar.b = bundle;
                return opdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return km9.a(readString);
                } catch (jm9 e2) {
                    trb.c(e2);
                    return null;
                }
            case 6:
                int z9 = n9f.z(parcel);
                ipd ipdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        ipdVar = (ipd) n9f.g(parcel, readInt5, ipd.CREATOR);
                    } else if (c5 != 3) {
                        n9f.y(parcel, readInt5);
                    } else {
                        ipdVar2 = (ipd) n9f.g(parcel, readInt5, ipd.CREATOR);
                    }
                }
                n9f.m(parcel, z9);
                return new xpd(ipdVar, ipdVar2);
            case 7:
                int z10 = n9f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        n9f.y(parcel, readInt6);
                    } else {
                        str11 = n9f.h(parcel, readInt6);
                    }
                }
                n9f.m(parcel, z10);
                return new dqd(str11);
            case 8:
                try {
                    return i4c.a(parcel.readString());
                } catch (j4c e3) {
                    trb.c(e3);
                    return null;
                }
            case 9:
                int z11 = n9f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = n9f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        n9f.y(parcel, readInt7);
                    } else {
                        str17 = n9f.h(parcel, readInt7);
                    }
                }
                n9f.m(parcel, z11);
                return new k4c(str10, str17);
            case 10:
                try {
                    return nz.a(parcel.readString());
                } catch (mz e4) {
                    trb.c(e4);
                    return null;
                }
            case 11:
                int z12 = n9f.z(parcel);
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
                            str9 = n9f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = n9f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = n9f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = n9f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = n9f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = n9f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = n9f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = n9f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = n9f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = n9f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = n9f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = n9f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = n9f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = n9f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = n9f.h(parcel, readInt8);
                            break;
                        default:
                            n9f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                n9f.m(parcel, z12);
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
                int z14 = n9f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = n9f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        n9f.y(parcel, readInt9);
                    } else {
                        str31 = n9f.h(parcel, readInt9);
                    }
                }
                n9f.m(parcel, z14);
                l84 l84Var = new l84();
                l84Var.a = str8;
                l84Var.b = str31;
                return l84Var;
            case 13:
                int z15 = n9f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        n9f.y(parcel, readInt10);
                    } else {
                        str7 = n9f.h(parcel, readInt10);
                    }
                }
                n9f.m(parcel, z15);
                return new nkd(str7);
            case 14:
                int z16 = n9f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                bg0 bg0Var = null;
                eg0 eg0Var = null;
                fg0 fg0Var = null;
                hg0 hg0Var = null;
                gg0 gg0Var = null;
                cg0 cg0Var = null;
                byte[] bArr2 = null;
                zf0 zf0Var = null;
                yf0 yf0Var = null;
                ag0 ag0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    cg0 cg0Var2 = cg0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = n9f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = n9f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = n9f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = n9f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) n9f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            bg0Var = (bg0) n9f.g(parcel, readInt11, bg0.CREATOR);
                            break;
                        case '\b':
                            eg0Var = (eg0) n9f.g(parcel, readInt11, eg0.CREATOR);
                            break;
                        case '\t':
                            fg0Var = (fg0) n9f.g(parcel, readInt11, fg0.CREATOR);
                            break;
                        case '\n':
                            hg0Var = (hg0) n9f.g(parcel, readInt11, hg0.CREATOR);
                            break;
                        case 11:
                            gg0Var = (gg0) n9f.g(parcel, readInt11, gg0.CREATOR);
                            break;
                        case '\f':
                            cg0Var = (cg0) n9f.g(parcel, readInt11, cg0.CREATOR);
                            continue;
                        case '\r':
                            yf0Var = (yf0) n9f.g(parcel, readInt11, yf0.CREATOR);
                            break;
                        case 14:
                            zf0Var = (zf0) n9f.g(parcel, readInt11, zf0.CREATOR);
                            break;
                        case 15:
                            ag0Var = (ag0) n9f.g(parcel, readInt11, ag0.CREATOR);
                            break;
                        case 16:
                            bArr2 = n9f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = n9f.n(parcel, readInt11);
                            break;
                        default:
                            n9f.y(parcel, readInt11);
                            break;
                    }
                    cg0Var = cg0Var2;
                }
                n9f.m(parcel, z16);
                ig0 ig0Var = new ig0();
                ig0Var.a = i4;
                ig0Var.b = str6;
                ig0Var.F = bArr2;
                ig0Var.c = str32;
                ig0Var.d = i5;
                ig0Var.e = pointArr;
                ig0Var.G = z17;
                ig0Var.f = bg0Var;
                ig0Var.h = eg0Var;
                ig0Var.n = fg0Var;
                ig0Var.r = hg0Var;
                ig0Var.s = gg0Var;
                ig0Var.w = cg0Var;
                ig0Var.x = yf0Var;
                ig0Var.y = zf0Var;
                ig0Var.E = ag0Var;
                return ig0Var;
            case 15:
                int z18 = n9f.z(parcel);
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
                            str5 = n9f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = n9f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = n9f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = n9f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = n9f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = n9f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = n9f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = n9f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = n9f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = n9f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = n9f.h(parcel, readInt12);
                            break;
                        default:
                            n9f.y(parcel, readInt12);
                            break;
                    }
                }
                n9f.m(parcel, z18);
                qkd qkdVar = new qkd();
                qkdVar.a = str5;
                qkdVar.b = str33;
                qkdVar.c = str34;
                qkdVar.d = str35;
                qkdVar.e = str36;
                qkdVar.f = str37;
                qkdVar.h = str38;
                qkdVar.n = str39;
                qkdVar.r = str40;
                qkdVar.s = z4;
                qkdVar.w = str41;
                return qkdVar;
            case 16:
                int z19 = n9f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        n9f.y(parcel, readInt13);
                    } else {
                        str4 = n9f.h(parcel, readInt13);
                    }
                }
                n9f.m(parcel, z19);
                return new vkd(str4);
            case 17:
                return new b3e(parcel.readStrongBinder());
            case 18:
                int z20 = n9f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = n9f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = n9f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = n9f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        n9f.y(parcel, readInt14);
                    } else {
                        z21 = n9f.n(parcel, readInt14);
                    }
                }
                n9f.m(parcel, z20);
                return new yb4(str42, i6, j, z21);
            case 19:
                int z22 = n9f.z(parcel);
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
                            j2 = n9f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = n9f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = n9f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = n9f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = n9f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = n9f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = n9f.n(parcel, readInt15);
                            break;
                        default:
                            n9f.y(parcel, readInt15);
                            break;
                    }
                }
                n9f.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = n9f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        n9f.y(parcel, readInt16);
                    } else {
                        z3 = n9f.n(parcel, readInt16);
                    }
                }
                n9f.m(parcel, z26);
                return new bmc(z3);
            case 21:
                try {
                    return cmc.a(parcel.readString());
                } catch (asd e5) {
                    trb.c(e5);
                    return null;
                }
            case 22:
                int z27 = n9f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        n9f.y(parcel, readInt17);
                    } else {
                        arrayList = n9f.l(parcel, readInt17, hnc.CREATOR);
                    }
                }
                n9f.m(parcel, z27);
                return new gnc(arrayList);
            case 23:
                int z28 = n9f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = n9f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        n9f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        n9f.y(parcel, readInt18);
                    } else {
                        n9f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                n9f.m(parcel, z28);
                return new hnc(i3, s, s2);
            case 24:
                int z29 = n9f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        iudVar = (iud) n9f.g(parcel, readInt19, iud.CREATOR);
                    } else if (c10 == 3) {
                        i2 = n9f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = n9f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        n9f.y(parcel, readInt19);
                    } else {
                        i8 = n9f.u(parcel, readInt19);
                    }
                }
                n9f.m(parcel, z29);
                return new psd(iudVar, i2, i7, i8);
            case 25:
                int z30 = n9f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = n9f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = n9f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        n9f.y(parcel, readInt20);
                    } else {
                        str45 = n9f.h(parcel, readInt20);
                    }
                }
                n9f.m(parcel, z30);
                return new iud(str3, str44, str45);
            case 26:
                int z31 = n9f.z(parcel);
                boolean z32 = false;
                a63 a63Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = n9f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = n9f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = n9f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        n9f.y(parcel, readInt21);
                    } else {
                        a63Var = (a63) n9f.g(parcel, readInt21, a63.CREATOR);
                    }
                }
                n9f.m(parcel, z31);
                return new v86(z2, str2, z32, a63Var);
            case 27:
                int z33 = n9f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        n9f.y(parcel, readInt22);
                    } else {
                        i = n9f.u(parcel, readInt22);
                    }
                }
                n9f.m(parcel, z33);
                return new lvd(i);
            case 28:
                int z34 = n9f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = n9f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = n9f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = n9f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = n9f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        n9f.y(parcel, readInt23);
                    } else {
                        str46 = n9f.h(parcel, readInt23);
                    }
                }
                n9f.m(parcel, z34);
                Pattern pattern = ef1.a;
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
                int z35 = n9f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                sz6 sz6Var = null;
                ArrayList arrayList2 = null;
                zwb zwbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                nnc nncVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = n9f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = n9f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = n9f.h(parcel, readInt24);
                            break;
                        case 5:
                            sz6Var = (sz6) n9f.g(parcel, readInt24, sz6.CREATOR);
                            break;
                        case 6:
                            j5 = n9f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = n9f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            zwbVar = (zwb) n9f.g(parcel, readInt24, zwb.CREATOR);
                            break;
                        case '\t':
                            str51 = n9f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = n9f.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = n9f.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = n9f.h(parcel, readInt24);
                            break;
                        case '\r':
                            nncVar = (nnc) n9f.g(parcel, readInt24, nnc.CREATOR);
                            break;
                        case 14:
                            j6 = n9f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = n9f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = n9f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = n9f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = n9f.h(parcel, readInt24);
                            break;
                        default:
                            n9f.y(parcel, readInt24);
                            break;
                    }
                }
                n9f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, sz6Var, j5, arrayList2, zwbVar, str51, arrayList3, arrayList4, str52, nncVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a63[i];
            case 1:
                return new g79[i];
            case 2:
                return new h79[i];
            case 3:
                return new ipd[i];
            case 4:
                return new opd[i];
            case 5:
                return new km9[i];
            case 6:
                return new xpd[i];
            case 7:
                return new dqd[i];
            case 8:
                return new i4c[i];
            case 9:
                return new k4c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new l84[i];
            case 13:
                return new nkd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new qkd[i];
            case 16:
                return new vkd[i];
            case 17:
                return new b3e[i];
            case 18:
                return new yb4[i];
            case 19:
                return new da[i];
            case 20:
                return new bmc[i];
            case 21:
                return new cmc[i];
            case 22:
                return new gnc[i];
            case 23:
                return new hnc[i];
            case 24:
                return new psd[i];
            case 25:
                return new iud[i];
            case 26:
                return new v86[i];
            case 27:
                return new lvd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
