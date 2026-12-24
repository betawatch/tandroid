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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class psd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ psd(byte b) {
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
        txd txdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        ssd ssdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = ucf.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = ucf.h(parcel, readInt);
                    } else if (c != 2) {
                        ucf.y(parcel, readInt);
                    } else {
                        str13 = ucf.h(parcel, readInt);
                    }
                }
                ucf.m(parcel, z5);
                return new v53(str, str13);
            case 1:
                try {
                    return c99.a(parcel.readString());
                } catch (b99 e) {
                    cub.c(e);
                    return null;
                }
            case 2:
                int z6 = ucf.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = ucf.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = ucf.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = ucf.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        ucf.y(parcel, readInt2);
                    } else {
                        str16 = ucf.h(parcel, readInt2);
                    }
                }
                ucf.m(parcel, z6);
                return new d99(str14, bArr, str15, str16);
            case 3:
                int z7 = ucf.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = ucf.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = ucf.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        ucf.y(parcel, readInt3);
                    } else {
                        f3 = ucf.r(parcel, readInt3);
                    }
                }
                ucf.m(parcel, z7);
                return new ssd(f, f2, f3);
            case 4:
                int z8 = ucf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = ucf.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        ucf.y(parcel, readInt4);
                    } else {
                        bundle = ucf.a(parcel, readInt4);
                    }
                }
                ucf.m(parcel, z8);
                ysd ysdVar = new ysd();
                ysdVar.a = str12;
                ysdVar.b = bundle;
                return ysdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return jo9.a(readString);
                } catch (io9 e2) {
                    cub.c(e2);
                    return null;
                }
            case 6:
                int z9 = ucf.z(parcel);
                ssd ssdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        ssdVar = (ssd) ucf.g(parcel, readInt5, ssd.CREATOR);
                    } else if (c5 != 3) {
                        ucf.y(parcel, readInt5);
                    } else {
                        ssdVar2 = (ssd) ucf.g(parcel, readInt5, ssd.CREATOR);
                    }
                }
                ucf.m(parcel, z9);
                return new htd(ssdVar, ssdVar2);
            case 7:
                int z10 = ucf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        ucf.y(parcel, readInt6);
                    } else {
                        str11 = ucf.h(parcel, readInt6);
                    }
                }
                ucf.m(parcel, z10);
                return new ntd(str11);
            case 8:
                try {
                    return a7c.a(parcel.readString());
                } catch (b7c e3) {
                    cub.c(e3);
                    return null;
                }
            case 9:
                int z11 = ucf.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = ucf.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        ucf.y(parcel, readInt7);
                    } else {
                        str17 = ucf.h(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z11);
                return new c7c(str10, str17);
            case 10:
                try {
                    return nz.a(parcel.readString());
                } catch (mz e4) {
                    cub.c(e4);
                    return null;
                }
            case 11:
                int z12 = ucf.z(parcel);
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
                            str9 = ucf.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = ucf.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = ucf.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = ucf.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = ucf.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = ucf.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = ucf.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = ucf.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = ucf.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = ucf.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = ucf.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = ucf.h(parcel, readInt8);
                            break;
                        case 14:
                            z = ucf.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = ucf.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = ucf.h(parcel, readInt8);
                            break;
                        default:
                            ucf.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                ucf.m(parcel, z12);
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
                int z14 = ucf.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = ucf.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        ucf.y(parcel, readInt9);
                    } else {
                        str31 = ucf.h(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z14);
                i84 i84Var = new i84();
                i84Var.a = str8;
                i84Var.b = str31;
                return i84Var;
            case 13:
                int z15 = ucf.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        ucf.y(parcel, readInt10);
                    } else {
                        str7 = ucf.h(parcel, readInt10);
                    }
                }
                ucf.m(parcel, z15);
                return new xnd(str7);
            case 14:
                int z16 = ucf.z(parcel);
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
                            i4 = ucf.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = ucf.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = ucf.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = ucf.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) ucf.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            bg0Var = (bg0) ucf.g(parcel, readInt11, bg0.CREATOR);
                            break;
                        case '\b':
                            eg0Var = (eg0) ucf.g(parcel, readInt11, eg0.CREATOR);
                            break;
                        case '\t':
                            fg0Var = (fg0) ucf.g(parcel, readInt11, fg0.CREATOR);
                            break;
                        case '\n':
                            hg0Var = (hg0) ucf.g(parcel, readInt11, hg0.CREATOR);
                            break;
                        case 11:
                            gg0Var = (gg0) ucf.g(parcel, readInt11, gg0.CREATOR);
                            break;
                        case '\f':
                            cg0Var = (cg0) ucf.g(parcel, readInt11, cg0.CREATOR);
                            continue;
                        case '\r':
                            yf0Var = (yf0) ucf.g(parcel, readInt11, yf0.CREATOR);
                            break;
                        case 14:
                            zf0Var = (zf0) ucf.g(parcel, readInt11, zf0.CREATOR);
                            break;
                        case 15:
                            ag0Var = (ag0) ucf.g(parcel, readInt11, ag0.CREATOR);
                            break;
                        case 16:
                            bArr2 = ucf.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = ucf.n(parcel, readInt11);
                            break;
                        default:
                            ucf.y(parcel, readInt11);
                            break;
                    }
                    cg0Var = cg0Var2;
                }
                ucf.m(parcel, z16);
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
                int z18 = ucf.z(parcel);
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
                            str5 = ucf.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = ucf.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = ucf.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = ucf.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = ucf.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = ucf.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = ucf.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = ucf.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = ucf.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = ucf.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = ucf.h(parcel, readInt12);
                            break;
                        default:
                            ucf.y(parcel, readInt12);
                            break;
                    }
                }
                ucf.m(parcel, z18);
                aod aodVar = new aod();
                aodVar.a = str5;
                aodVar.b = str33;
                aodVar.c = str34;
                aodVar.d = str35;
                aodVar.e = str36;
                aodVar.f = str37;
                aodVar.h = str38;
                aodVar.n = str39;
                aodVar.r = str40;
                aodVar.s = z4;
                aodVar.w = str41;
                return aodVar;
            case 16:
                int z19 = ucf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        ucf.y(parcel, readInt13);
                    } else {
                        str4 = ucf.h(parcel, readInt13);
                    }
                }
                ucf.m(parcel, z19);
                return new fod(str4);
            case 17:
                return new m6e(parcel.readStrongBinder());
            case 18:
                int z20 = ucf.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = ucf.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = ucf.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = ucf.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        ucf.y(parcel, readInt14);
                    } else {
                        z21 = ucf.n(parcel, readInt14);
                    }
                }
                ucf.m(parcel, z20);
                return new vb4(str42, i6, j, z21);
            case 19:
                int z22 = ucf.z(parcel);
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
                            j2 = ucf.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = ucf.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = ucf.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = ucf.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = ucf.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = ucf.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = ucf.n(parcel, readInt15);
                            break;
                        default:
                            ucf.y(parcel, readInt15);
                            break;
                    }
                }
                ucf.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = ucf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        ucf.y(parcel, readInt16);
                    } else {
                        z3 = ucf.n(parcel, readInt16);
                    }
                }
                ucf.m(parcel, z26);
                return new uoc(z3);
            case 21:
                try {
                    return voc.a(parcel.readString());
                } catch (kvd e5) {
                    cub.c(e5);
                    return null;
                }
            case 22:
                int z27 = ucf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        ucf.y(parcel, readInt17);
                    } else {
                        arrayList = ucf.l(parcel, readInt17, kqc.CREATOR);
                    }
                }
                ucf.m(parcel, z27);
                return new jqc(arrayList);
            case 23:
                int z28 = ucf.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = ucf.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        ucf.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        ucf.y(parcel, readInt18);
                    } else {
                        ucf.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                ucf.m(parcel, z28);
                return new kqc(i3, s, s2);
            case 24:
                int z29 = ucf.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        txdVar = (txd) ucf.g(parcel, readInt19, txd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = ucf.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = ucf.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        ucf.y(parcel, readInt19);
                    } else {
                        i8 = ucf.u(parcel, readInt19);
                    }
                }
                ucf.m(parcel, z29);
                return new awd(txdVar, i2, i7, i8);
            case 25:
                int z30 = ucf.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = ucf.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = ucf.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        ucf.y(parcel, readInt20);
                    } else {
                        str45 = ucf.h(parcel, readInt20);
                    }
                }
                ucf.m(parcel, z30);
                return new txd(str3, str44, str45);
            case 26:
                int z31 = ucf.z(parcel);
                boolean z32 = false;
                v53 v53Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = ucf.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = ucf.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = ucf.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        ucf.y(parcel, readInt21);
                    } else {
                        v53Var = (v53) ucf.g(parcel, readInt21, v53.CREATOR);
                    }
                }
                ucf.m(parcel, z31);
                return new j96(z2, str2, z32, v53Var);
            case 27:
                int z33 = ucf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        ucf.y(parcel, readInt22);
                    } else {
                        i = ucf.u(parcel, readInt22);
                    }
                }
                ucf.m(parcel, z33);
                return new xyd(i);
            case 28:
                int z34 = ucf.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = ucf.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = ucf.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = ucf.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = ucf.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        ucf.y(parcel, readInt23);
                    } else {
                        str46 = ucf.h(parcel, readInt23);
                    }
                }
                ucf.m(parcel, z34);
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
                int z35 = ucf.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                w07 w07Var = null;
                ArrayList arrayList2 = null;
                izb izbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                qqc qqcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = ucf.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = ucf.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = ucf.h(parcel, readInt24);
                            break;
                        case 5:
                            w07Var = (w07) ucf.g(parcel, readInt24, w07.CREATOR);
                            break;
                        case 6:
                            j5 = ucf.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = ucf.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            izbVar = (izb) ucf.g(parcel, readInt24, izb.CREATOR);
                            break;
                        case '\t':
                            str51 = ucf.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = ucf.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = ucf.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = ucf.h(parcel, readInt24);
                            break;
                        case '\r':
                            qqcVar = (qqc) ucf.g(parcel, readInt24, qqc.CREATOR);
                            break;
                        case 14:
                            j6 = ucf.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = ucf.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = ucf.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = ucf.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = ucf.h(parcel, readInt24);
                            break;
                        default:
                            ucf.y(parcel, readInt24);
                            break;
                    }
                }
                ucf.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, w07Var, j5, arrayList2, izbVar, str51, arrayList3, arrayList4, str52, qqcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new v53[i];
            case 1:
                return new c99[i];
            case 2:
                return new d99[i];
            case 3:
                return new ssd[i];
            case 4:
                return new ysd[i];
            case 5:
                return new jo9[i];
            case 6:
                return new htd[i];
            case 7:
                return new ntd[i];
            case 8:
                return new a7c[i];
            case 9:
                return new c7c[i];
            case 10:
                return new nz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new i84[i];
            case 13:
                return new xnd[i];
            case 14:
                return new ig0[i];
            case 15:
                return new aod[i];
            case 16:
                return new fod[i];
            case 17:
                return new m6e[i];
            case 18:
                return new vb4[i];
            case 19:
                return new da[i];
            case 20:
                return new uoc[i];
            case 21:
                return new voc[i];
            case 22:
                return new jqc[i];
            case 23:
                return new kqc[i];
            case 24:
                return new awd[i];
            case 25:
                return new txd[i];
            case 26:
                return new j96[i];
            case 27:
                return new xyd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
