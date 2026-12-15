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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tod implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ tod(byte b) {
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
        wtd wtdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        wod wodVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = b9f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = b9f.h(parcel, readInt);
                    } else if (c != 2) {
                        b9f.y(parcel, readInt);
                    } else {
                        str13 = b9f.h(parcel, readInt);
                    }
                }
                b9f.m(parcel, z5);
                return new a63(str, str13);
            case 1:
                try {
                    return c79.a(parcel.readString());
                } catch (b79 e) {
                    irb.c(e);
                    return null;
                }
            case 2:
                int z6 = b9f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = b9f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = b9f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = b9f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        b9f.y(parcel, readInt2);
                    } else {
                        str16 = b9f.h(parcel, readInt2);
                    }
                }
                b9f.m(parcel, z6);
                return new d79(str14, bArr, str15, str16);
            case 3:
                int z7 = b9f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = b9f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = b9f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        b9f.y(parcel, readInt3);
                    } else {
                        f3 = b9f.r(parcel, readInt3);
                    }
                }
                b9f.m(parcel, z7);
                return new wod(f, f2, f3);
            case 4:
                int z8 = b9f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = b9f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        b9f.y(parcel, readInt4);
                    } else {
                        bundle = b9f.a(parcel, readInt4);
                    }
                }
                b9f.m(parcel, z8);
                cpd cpdVar = new cpd();
                cpdVar.a = str12;
                cpdVar.b = bundle;
                return cpdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return gm9.a(readString);
                } catch (fm9 e2) {
                    irb.c(e2);
                    return null;
                }
            case 6:
                int z9 = b9f.z(parcel);
                wod wodVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        wodVar = (wod) b9f.g(parcel, readInt5, wod.CREATOR);
                    } else if (c5 != 3) {
                        b9f.y(parcel, readInt5);
                    } else {
                        wodVar2 = (wod) b9f.g(parcel, readInt5, wod.CREATOR);
                    }
                }
                b9f.m(parcel, z9);
                return new lpd(wodVar, wodVar2);
            case 7:
                int z10 = b9f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        b9f.y(parcel, readInt6);
                    } else {
                        str11 = b9f.h(parcel, readInt6);
                    }
                }
                b9f.m(parcel, z10);
                return new rpd(str11);
            case 8:
                try {
                    return z3c.a(parcel.readString());
                } catch (a4c e3) {
                    irb.c(e3);
                    return null;
                }
            case 9:
                int z11 = b9f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = b9f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        b9f.y(parcel, readInt7);
                    } else {
                        str17 = b9f.h(parcel, readInt7);
                    }
                }
                b9f.m(parcel, z11);
                return new b4c(str10, str17);
            case 10:
                try {
                    return nz.a(parcel.readString());
                } catch (mz e4) {
                    irb.c(e4);
                    return null;
                }
            case 11:
                int z12 = b9f.z(parcel);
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
                            str9 = b9f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = b9f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = b9f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = b9f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = b9f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = b9f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = b9f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = b9f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = b9f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = b9f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = b9f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = b9f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = b9f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = b9f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = b9f.h(parcel, readInt8);
                            break;
                        default:
                            b9f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                b9f.m(parcel, z12);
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
                int z14 = b9f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = b9f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        b9f.y(parcel, readInt9);
                    } else {
                        str31 = b9f.h(parcel, readInt9);
                    }
                }
                b9f.m(parcel, z14);
                i84 i84Var = new i84();
                i84Var.a = str8;
                i84Var.b = str31;
                return i84Var;
            case 13:
                int z15 = b9f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        b9f.y(parcel, readInt10);
                    } else {
                        str7 = b9f.h(parcel, readInt10);
                    }
                }
                b9f.m(parcel, z15);
                return new ckd(str7);
            case 14:
                int z16 = b9f.z(parcel);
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
                            i4 = b9f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = b9f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = b9f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = b9f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) b9f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            bg0Var = (bg0) b9f.g(parcel, readInt11, bg0.CREATOR);
                            break;
                        case '\b':
                            eg0Var = (eg0) b9f.g(parcel, readInt11, eg0.CREATOR);
                            break;
                        case '\t':
                            fg0Var = (fg0) b9f.g(parcel, readInt11, fg0.CREATOR);
                            break;
                        case '\n':
                            hg0Var = (hg0) b9f.g(parcel, readInt11, hg0.CREATOR);
                            break;
                        case 11:
                            gg0Var = (gg0) b9f.g(parcel, readInt11, gg0.CREATOR);
                            break;
                        case '\f':
                            cg0Var = (cg0) b9f.g(parcel, readInt11, cg0.CREATOR);
                            continue;
                        case '\r':
                            yf0Var = (yf0) b9f.g(parcel, readInt11, yf0.CREATOR);
                            break;
                        case 14:
                            zf0Var = (zf0) b9f.g(parcel, readInt11, zf0.CREATOR);
                            break;
                        case 15:
                            ag0Var = (ag0) b9f.g(parcel, readInt11, ag0.CREATOR);
                            break;
                        case 16:
                            bArr2 = b9f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = b9f.n(parcel, readInt11);
                            break;
                        default:
                            b9f.y(parcel, readInt11);
                            break;
                    }
                    cg0Var = cg0Var2;
                }
                b9f.m(parcel, z16);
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
                int z18 = b9f.z(parcel);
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
                            str5 = b9f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = b9f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = b9f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = b9f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = b9f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = b9f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = b9f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = b9f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = b9f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = b9f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = b9f.h(parcel, readInt12);
                            break;
                        default:
                            b9f.y(parcel, readInt12);
                            break;
                    }
                }
                b9f.m(parcel, z18);
                fkd fkdVar = new fkd();
                fkdVar.a = str5;
                fkdVar.b = str33;
                fkdVar.c = str34;
                fkdVar.d = str35;
                fkdVar.e = str36;
                fkdVar.f = str37;
                fkdVar.h = str38;
                fkdVar.n = str39;
                fkdVar.r = str40;
                fkdVar.s = z4;
                fkdVar.w = str41;
                return fkdVar;
            case 16:
                int z19 = b9f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        b9f.y(parcel, readInt13);
                    } else {
                        str4 = b9f.h(parcel, readInt13);
                    }
                }
                b9f.m(parcel, z19);
                return new kkd(str4);
            case 17:
                return new p2e(parcel.readStrongBinder());
            case 18:
                int z20 = b9f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = b9f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = b9f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = b9f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        b9f.y(parcel, readInt14);
                    } else {
                        z21 = b9f.n(parcel, readInt14);
                    }
                }
                b9f.m(parcel, z20);
                return new vb4(str42, i6, j, z21);
            case 19:
                int z22 = b9f.z(parcel);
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
                            j2 = b9f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = b9f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = b9f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = b9f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = b9f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = b9f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = b9f.n(parcel, readInt15);
                            break;
                        default:
                            b9f.y(parcel, readInt15);
                            break;
                    }
                }
                b9f.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = b9f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        b9f.y(parcel, readInt16);
                    } else {
                        z3 = b9f.n(parcel, readInt16);
                    }
                }
                b9f.m(parcel, z26);
                return new slc(z3);
            case 21:
                try {
                    return tlc.a(parcel.readString());
                } catch (ord e5) {
                    irb.c(e5);
                    return null;
                }
            case 22:
                int z27 = b9f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        b9f.y(parcel, readInt17);
                    } else {
                        arrayList = b9f.l(parcel, readInt17, ymc.CREATOR);
                    }
                }
                b9f.m(parcel, z27);
                return new xmc(arrayList);
            case 23:
                int z28 = b9f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = b9f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        b9f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        b9f.y(parcel, readInt18);
                    } else {
                        b9f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                b9f.m(parcel, z28);
                return new ymc(i3, s, s2);
            case 24:
                int z29 = b9f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        wtdVar = (wtd) b9f.g(parcel, readInt19, wtd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = b9f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = b9f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        b9f.y(parcel, readInt19);
                    } else {
                        i8 = b9f.u(parcel, readInt19);
                    }
                }
                b9f.m(parcel, z29);
                return new dsd(wtdVar, i2, i7, i8);
            case 25:
                int z30 = b9f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = b9f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = b9f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        b9f.y(parcel, readInt20);
                    } else {
                        str45 = b9f.h(parcel, readInt20);
                    }
                }
                b9f.m(parcel, z30);
                return new wtd(str3, str44, str45);
            case 26:
                int z31 = b9f.z(parcel);
                boolean z32 = false;
                a63 a63Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = b9f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = b9f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = b9f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        b9f.y(parcel, readInt21);
                    } else {
                        a63Var = (a63) b9f.g(parcel, readInt21, a63.CREATOR);
                    }
                }
                b9f.m(parcel, z31);
                return new s86(z2, str2, z32, a63Var);
            case 27:
                int z33 = b9f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        b9f.y(parcel, readInt22);
                    } else {
                        i = b9f.u(parcel, readInt22);
                    }
                }
                b9f.m(parcel, z33);
                return new zud(i);
            case 28:
                int z34 = b9f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = b9f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = b9f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = b9f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = b9f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        b9f.y(parcel, readInt23);
                    } else {
                        str46 = b9f.h(parcel, readInt23);
                    }
                }
                b9f.m(parcel, z34);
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
                int z35 = b9f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                oz6 oz6Var = null;
                ArrayList arrayList2 = null;
                qwb qwbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                enc encVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = b9f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = b9f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = b9f.h(parcel, readInt24);
                            break;
                        case 5:
                            oz6Var = (oz6) b9f.g(parcel, readInt24, oz6.CREATOR);
                            break;
                        case 6:
                            j5 = b9f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = b9f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            qwbVar = (qwb) b9f.g(parcel, readInt24, qwb.CREATOR);
                            break;
                        case '\t':
                            str51 = b9f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = b9f.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = b9f.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = b9f.h(parcel, readInt24);
                            break;
                        case '\r':
                            encVar = (enc) b9f.g(parcel, readInt24, enc.CREATOR);
                            break;
                        case 14:
                            j6 = b9f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = b9f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = b9f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = b9f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = b9f.h(parcel, readInt24);
                            break;
                        default:
                            b9f.y(parcel, readInt24);
                            break;
                    }
                }
                b9f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, oz6Var, j5, arrayList2, qwbVar, str51, arrayList3, arrayList4, str52, encVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a63[i];
            case 1:
                return new c79[i];
            case 2:
                return new d79[i];
            case 3:
                return new wod[i];
            case 4:
                return new cpd[i];
            case 5:
                return new gm9[i];
            case 6:
                return new lpd[i];
            case 7:
                return new rpd[i];
            case 8:
                return new z3c[i];
            case 9:
                return new b4c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new i84[i];
            case 13:
                return new ckd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new fkd[i];
            case 16:
                return new kkd[i];
            case 17:
                return new p2e[i];
            case 18:
                return new vb4[i];
            case 19:
                return new da[i];
            case 20:
                return new slc[i];
            case 21:
                return new tlc[i];
            case 22:
                return new xmc[i];
            case 23:
                return new ymc[i];
            case 24:
                return new dsd[i];
            case 25:
                return new wtd[i];
            case 26:
                return new s86[i];
            case 27:
                return new zud[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
