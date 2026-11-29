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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lhd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ lhd(byte b) {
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
        omd omdVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        ohd ohdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = k1f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = k1f.h(parcel, readInt);
                    } else if (c != 2) {
                        k1f.y(parcel, readInt);
                    } else {
                        str13 = k1f.h(parcel, readInt);
                    }
                }
                k1f.m(parcel, z5);
                return new m43(str, str13);
            case 1:
                try {
                    return p09.a(parcel.readString());
                } catch (o09 e) {
                    okb.i(e);
                    return null;
                }
            case 2:
                int z6 = k1f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = k1f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = k1f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = k1f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        k1f.y(parcel, readInt2);
                    } else {
                        str16 = k1f.h(parcel, readInt2);
                    }
                }
                k1f.m(parcel, z6);
                return new q09(str14, bArr, str15, str16);
            case 3:
                int z7 = k1f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = k1f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = k1f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        k1f.y(parcel, readInt3);
                    } else {
                        f3 = k1f.r(parcel, readInt3);
                    }
                }
                k1f.m(parcel, z7);
                return new ohd(f, f2, f3);
            case 4:
                int z8 = k1f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = k1f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        k1f.y(parcel, readInt4);
                    } else {
                        bundle = k1f.a(parcel, readInt4);
                    }
                }
                k1f.m(parcel, z8);
                uhd uhdVar = new uhd();
                uhdVar.a = str12;
                uhdVar.b = bundle;
                return uhdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return jg9.a(readString);
                } catch (ig9 e2) {
                    okb.i(e2);
                    return null;
                }
            case 6:
                int z9 = k1f.z(parcel);
                ohd ohdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        ohdVar = (ohd) k1f.g(parcel, readInt5, ohd.CREATOR);
                    } else if (c5 != 3) {
                        k1f.y(parcel, readInt5);
                    } else {
                        ohdVar2 = (ohd) k1f.g(parcel, readInt5, ohd.CREATOR);
                    }
                }
                k1f.m(parcel, z9);
                return new did(ohdVar, ohdVar2);
            case 7:
                int z10 = k1f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        k1f.y(parcel, readInt6);
                    } else {
                        str11 = k1f.h(parcel, readInt6);
                    }
                }
                k1f.m(parcel, z10);
                return new jid(str11);
            case 8:
                try {
                    return zwb.a(parcel.readString());
                } catch (axb e3) {
                    okb.i(e3);
                    return null;
                }
            case 9:
                int z11 = k1f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = k1f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        k1f.y(parcel, readInt7);
                    } else {
                        str17 = k1f.h(parcel, readInt7);
                    }
                }
                k1f.m(parcel, z11);
                return new bxb(str10, str17);
            case 10:
                try {
                    return dz.a(parcel.readString());
                } catch (cz e4) {
                    okb.i(e4);
                    return null;
                }
            case 11:
                int z12 = k1f.z(parcel);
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
                            str9 = k1f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = k1f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = k1f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = k1f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = k1f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = k1f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = k1f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = k1f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = k1f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = k1f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = k1f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = k1f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = k1f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = k1f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = k1f.h(parcel, readInt8);
                            break;
                        default:
                            k1f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                k1f.m(parcel, z12);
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
                int z14 = k1f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = k1f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        k1f.y(parcel, readInt9);
                    } else {
                        str31 = k1f.h(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z14);
                q64 q64Var = new q64();
                q64Var.a = str8;
                q64Var.b = str31;
                return q64Var;
            case 13:
                int z15 = k1f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        k1f.y(parcel, readInt10);
                    } else {
                        str7 = k1f.h(parcel, readInt10);
                    }
                }
                k1f.m(parcel, z15);
                return new ucd(str7);
            case 14:
                int z16 = k1f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                sf0 sf0Var = null;
                vf0 vf0Var = null;
                wf0 wf0Var = null;
                yf0 yf0Var = null;
                xf0 xf0Var = null;
                tf0 tf0Var = null;
                byte[] bArr2 = null;
                qf0 qf0Var = null;
                pf0 pf0Var = null;
                rf0 rf0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    tf0 tf0Var2 = tf0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = k1f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = k1f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = k1f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = k1f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) k1f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            sf0Var = (sf0) k1f.g(parcel, readInt11, sf0.CREATOR);
                            break;
                        case '\b':
                            vf0Var = (vf0) k1f.g(parcel, readInt11, vf0.CREATOR);
                            break;
                        case '\t':
                            wf0Var = (wf0) k1f.g(parcel, readInt11, wf0.CREATOR);
                            break;
                        case '\n':
                            yf0Var = (yf0) k1f.g(parcel, readInt11, yf0.CREATOR);
                            break;
                        case 11:
                            xf0Var = (xf0) k1f.g(parcel, readInt11, xf0.CREATOR);
                            break;
                        case '\f':
                            tf0Var = (tf0) k1f.g(parcel, readInt11, tf0.CREATOR);
                            continue;
                        case '\r':
                            pf0Var = (pf0) k1f.g(parcel, readInt11, pf0.CREATOR);
                            break;
                        case 14:
                            qf0Var = (qf0) k1f.g(parcel, readInt11, qf0.CREATOR);
                            break;
                        case 15:
                            rf0Var = (rf0) k1f.g(parcel, readInt11, rf0.CREATOR);
                            break;
                        case 16:
                            bArr2 = k1f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = k1f.n(parcel, readInt11);
                            break;
                        default:
                            k1f.y(parcel, readInt11);
                            break;
                    }
                    tf0Var = tf0Var2;
                }
                k1f.m(parcel, z16);
                zf0 zf0Var = new zf0();
                zf0Var.a = i4;
                zf0Var.b = str6;
                zf0Var.F = bArr2;
                zf0Var.c = str32;
                zf0Var.d = i5;
                zf0Var.e = pointArr;
                zf0Var.G = z17;
                zf0Var.f = sf0Var;
                zf0Var.h = vf0Var;
                zf0Var.n = wf0Var;
                zf0Var.r = yf0Var;
                zf0Var.s = xf0Var;
                zf0Var.w = tf0Var;
                zf0Var.x = pf0Var;
                zf0Var.y = qf0Var;
                zf0Var.E = rf0Var;
                return zf0Var;
            case 15:
                int z18 = k1f.z(parcel);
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
                            str5 = k1f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = k1f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = k1f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = k1f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = k1f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = k1f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = k1f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = k1f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = k1f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = k1f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = k1f.h(parcel, readInt12);
                            break;
                        default:
                            k1f.y(parcel, readInt12);
                            break;
                    }
                }
                k1f.m(parcel, z18);
                xcd xcdVar = new xcd();
                xcdVar.a = str5;
                xcdVar.b = str33;
                xcdVar.c = str34;
                xcdVar.d = str35;
                xcdVar.e = str36;
                xcdVar.f = str37;
                xcdVar.h = str38;
                xcdVar.n = str39;
                xcdVar.r = str40;
                xcdVar.s = z4;
                xcdVar.w = str41;
                return xcdVar;
            case 16:
                int z19 = k1f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        k1f.y(parcel, readInt13);
                    } else {
                        str4 = k1f.h(parcel, readInt13);
                    }
                }
                k1f.m(parcel, z19);
                return new cdd(str4);
            case 17:
                return new ivd(parcel.readStrongBinder());
            case 18:
                int z20 = k1f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = k1f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = k1f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = k1f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        k1f.y(parcel, readInt14);
                    } else {
                        z21 = k1f.n(parcel, readInt14);
                    }
                }
                k1f.m(parcel, z20);
                return new da4(str42, i6, j, z21);
            case 19:
                int z22 = k1f.z(parcel);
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
                            j2 = k1f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = k1f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = k1f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = k1f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = k1f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = k1f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = k1f.n(parcel, readInt15);
                            break;
                        default:
                            k1f.y(parcel, readInt15);
                            break;
                    }
                }
                k1f.m(parcel, z22);
                return new aa(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = k1f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        k1f.y(parcel, readInt16);
                    } else {
                        z3 = k1f.n(parcel, readInt16);
                    }
                }
                k1f.m(parcel, z26);
                return new vec(z3);
            case 21:
                try {
                    return wec.a(parcel.readString());
                } catch (gkd e5) {
                    okb.i(e5);
                    return null;
                }
            case 22:
                int z27 = k1f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        k1f.y(parcel, readInt17);
                    } else {
                        arrayList = k1f.l(parcel, readInt17, zfc.CREATOR);
                    }
                }
                k1f.m(parcel, z27);
                return new yfc(arrayList);
            case 23:
                int z28 = k1f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = k1f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        k1f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        k1f.y(parcel, readInt18);
                    } else {
                        k1f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                k1f.m(parcel, z28);
                return new zfc(i3, s, s2);
            case 24:
                int z29 = k1f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        omdVar = (omd) k1f.g(parcel, readInt19, omd.CREATOR);
                    } else if (c10 == 3) {
                        i2 = k1f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = k1f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        k1f.y(parcel, readInt19);
                    } else {
                        i8 = k1f.u(parcel, readInt19);
                    }
                }
                k1f.m(parcel, z29);
                return new vkd(omdVar, i2, i7, i8);
            case 25:
                int z30 = k1f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = k1f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = k1f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        k1f.y(parcel, readInt20);
                    } else {
                        str45 = k1f.h(parcel, readInt20);
                    }
                }
                k1f.m(parcel, z30);
                return new omd(str3, str44, str45);
            case 26:
                int z31 = k1f.z(parcel);
                boolean z32 = false;
                m43 m43Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = k1f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = k1f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = k1f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        k1f.y(parcel, readInt21);
                    } else {
                        m43Var = (m43) k1f.g(parcel, readInt21, m43.CREATOR);
                    }
                }
                k1f.m(parcel, z31);
                return new c46(z2, str2, z32, m43Var);
            case 27:
                int z33 = k1f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        k1f.y(parcel, readInt22);
                    } else {
                        i = k1f.u(parcel, readInt22);
                    }
                }
                k1f.m(parcel, z33);
                return new snd(i);
            case 28:
                int z34 = k1f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = k1f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = k1f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = k1f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = k1f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        k1f.y(parcel, readInt23);
                    } else {
                        str46 = k1f.h(parcel, readInt23);
                    }
                }
                k1f.m(parcel, z34);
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
                int z35 = k1f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                kv6 kv6Var = null;
                ArrayList arrayList2 = null;
                upb upbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                fgc fgcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = k1f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = k1f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = k1f.h(parcel, readInt24);
                            break;
                        case 5:
                            kv6Var = (kv6) k1f.g(parcel, readInt24, kv6.CREATOR);
                            break;
                        case 6:
                            j5 = k1f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = k1f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            upbVar = (upb) k1f.g(parcel, readInt24, upb.CREATOR);
                            break;
                        case '\t':
                            str51 = k1f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = k1f.l(parcel, readInt24, aa.CREATOR);
                            break;
                        case 11:
                            arrayList4 = k1f.l(parcel, readInt24, z9.CREATOR);
                            break;
                        case '\f':
                            str52 = k1f.h(parcel, readInt24);
                            break;
                        case '\r':
                            fgcVar = (fgc) k1f.g(parcel, readInt24, fgc.CREATOR);
                            break;
                        case 14:
                            j6 = k1f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = k1f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = k1f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = k1f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = k1f.h(parcel, readInt24);
                            break;
                        default:
                            k1f.y(parcel, readInt24);
                            break;
                    }
                }
                k1f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, kv6Var, j5, arrayList2, upbVar, str51, arrayList3, arrayList4, str52, fgcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new m43[i];
            case 1:
                return new p09[i];
            case 2:
                return new q09[i];
            case 3:
                return new ohd[i];
            case 4:
                return new uhd[i];
            case 5:
                return new jg9[i];
            case 6:
                return new did[i];
            case 7:
                return new jid[i];
            case 8:
                return new zwb[i];
            case 9:
                return new bxb[i];
            case 10:
                return new dz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new q64[i];
            case 13:
                return new ucd[i];
            case 14:
                return new zf0[i];
            case 15:
                return new xcd[i];
            case 16:
                return new cdd[i];
            case 17:
                return new ivd[i];
            case 18:
                return new da4[i];
            case 19:
                return new aa[i];
            case 20:
                return new vec[i];
            case 21:
                return new wec[i];
            case 22:
                return new yfc[i];
            case 23:
                return new zfc[i];
            case 24:
                return new vkd[i];
            case 25:
                return new omd[i];
            case 26:
                return new c46[i];
            case 27:
                return new snd[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
