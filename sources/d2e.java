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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d2e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ d2e(byte b) {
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
        f7e f7eVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        g2e g2eVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = tmf.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = tmf.h(parcel, readInt);
                    } else if (c != 2) {
                        tmf.y(parcel, readInt);
                    } else {
                        str13 = tmf.h(parcel, readInt);
                    }
                }
                tmf.m(parcel, z5);
                return new h83(str, str13);
            case 1:
                try {
                    return sf9.a(parcel.readString());
                } catch (rf9 e) {
                    w5c.m(e);
                    return null;
                }
            case 2:
                int z6 = tmf.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = tmf.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = tmf.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = tmf.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        tmf.y(parcel, readInt2);
                    } else {
                        str16 = tmf.h(parcel, readInt2);
                    }
                }
                tmf.m(parcel, z6);
                return new tf9(str14, bArr, str15, str16);
            case 3:
                int z7 = tmf.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = tmf.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = tmf.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        tmf.y(parcel, readInt3);
                    } else {
                        f3 = tmf.r(parcel, readInt3);
                    }
                }
                tmf.m(parcel, z7);
                return new g2e(f, f2, f3);
            case 4:
                int z8 = tmf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = tmf.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        tmf.y(parcel, readInt4);
                    } else {
                        bundle = tmf.a(parcel, readInt4);
                    }
                }
                tmf.m(parcel, z8);
                m2e m2eVar = new m2e();
                m2eVar.a = str12;
                m2eVar.b = bundle;
                return m2eVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return bv9.a(readString);
                } catch (av9 e2) {
                    w5c.m(e2);
                    return null;
                }
            case 6:
                int z9 = tmf.z(parcel);
                g2e g2eVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        g2eVar = (g2e) tmf.g(parcel, readInt5, g2e.CREATOR);
                    } else if (c5 != 3) {
                        tmf.y(parcel, readInt5);
                    } else {
                        g2eVar2 = (g2e) tmf.g(parcel, readInt5, g2e.CREATOR);
                    }
                }
                tmf.m(parcel, z9);
                return new v2e(g2eVar, g2eVar2);
            case 7:
                int z10 = tmf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        tmf.y(parcel, readInt6);
                    } else {
                        str11 = tmf.h(parcel, readInt6);
                    }
                }
                tmf.m(parcel, z10);
                return new b3e(str11);
            case 8:
                try {
                    return yec.a(parcel.readString());
                } catch (zec e3) {
                    w5c.m(e3);
                    return null;
                }
            case 9:
                int z11 = tmf.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = tmf.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        tmf.y(parcel, readInt7);
                    } else {
                        str17 = tmf.h(parcel, readInt7);
                    }
                }
                tmf.m(parcel, z11);
                return new afc(str10, str17);
            case 10:
                try {
                    return u00.a(parcel.readString());
                } catch (t00 e4) {
                    w5c.m(e4);
                    return null;
                }
            case 11:
                int z12 = tmf.z(parcel);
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
                            str9 = tmf.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = tmf.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = tmf.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = tmf.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = tmf.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = tmf.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = tmf.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = tmf.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = tmf.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = tmf.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = tmf.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = tmf.h(parcel, readInt8);
                            break;
                        case 14:
                            z = tmf.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = tmf.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = tmf.h(parcel, readInt8);
                            break;
                        default:
                            tmf.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                tmf.m(parcel, z12);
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
                userAddress.H = str29;
                userAddress.I = str30;
                return userAddress;
            case 12:
                int z14 = tmf.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = tmf.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        tmf.y(parcel, readInt9);
                    } else {
                        str31 = tmf.h(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z14);
                oc4 oc4Var = new oc4();
                oc4Var.a = str8;
                oc4Var.b = str31;
                return oc4Var;
            case 13:
                int z15 = tmf.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        tmf.y(parcel, readInt10);
                    } else {
                        str7 = tmf.h(parcel, readInt10);
                    }
                }
                tmf.m(parcel, z15);
                return new rxd(str7);
            case 14:
                int z16 = tmf.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                nh0 nh0Var = null;
                qh0 qh0Var = null;
                rh0 rh0Var = null;
                th0 th0Var = null;
                sh0 sh0Var = null;
                oh0 oh0Var = null;
                byte[] bArr2 = null;
                lh0 lh0Var = null;
                kh0 kh0Var = null;
                mh0 mh0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    oh0 oh0Var2 = oh0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = tmf.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = tmf.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = tmf.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = tmf.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) tmf.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            nh0Var = (nh0) tmf.g(parcel, readInt11, nh0.CREATOR);
                            break;
                        case '\b':
                            qh0Var = (qh0) tmf.g(parcel, readInt11, qh0.CREATOR);
                            break;
                        case '\t':
                            rh0Var = (rh0) tmf.g(parcel, readInt11, rh0.CREATOR);
                            break;
                        case '\n':
                            th0Var = (th0) tmf.g(parcel, readInt11, th0.CREATOR);
                            break;
                        case 11:
                            sh0Var = (sh0) tmf.g(parcel, readInt11, sh0.CREATOR);
                            break;
                        case '\f':
                            oh0Var = (oh0) tmf.g(parcel, readInt11, oh0.CREATOR);
                            continue;
                        case '\r':
                            kh0Var = (kh0) tmf.g(parcel, readInt11, kh0.CREATOR);
                            break;
                        case 14:
                            lh0Var = (lh0) tmf.g(parcel, readInt11, lh0.CREATOR);
                            break;
                        case 15:
                            mh0Var = (mh0) tmf.g(parcel, readInt11, mh0.CREATOR);
                            break;
                        case 16:
                            bArr2 = tmf.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = tmf.n(parcel, readInt11);
                            break;
                        default:
                            tmf.y(parcel, readInt11);
                            break;
                    }
                    oh0Var = oh0Var2;
                }
                tmf.m(parcel, z16);
                uh0 uh0Var = new uh0();
                uh0Var.a = i4;
                uh0Var.b = str6;
                uh0Var.I = bArr2;
                uh0Var.c = str32;
                uh0Var.d = i5;
                uh0Var.e = pointArr;
                uh0Var.J = z17;
                uh0Var.f = nh0Var;
                uh0Var.h = qh0Var;
                uh0Var.n = rh0Var;
                uh0Var.r = th0Var;
                uh0Var.s = sh0Var;
                uh0Var.w = oh0Var;
                uh0Var.x = kh0Var;
                uh0Var.y = lh0Var;
                uh0Var.H = mh0Var;
                return uh0Var;
            case 15:
                int z18 = tmf.z(parcel);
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
                            str5 = tmf.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = tmf.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = tmf.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = tmf.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = tmf.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = tmf.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = tmf.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = tmf.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = tmf.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = tmf.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = tmf.h(parcel, readInt12);
                            break;
                        default:
                            tmf.y(parcel, readInt12);
                            break;
                    }
                }
                tmf.m(parcel, z18);
                uxd uxdVar = new uxd();
                uxdVar.a = str5;
                uxdVar.b = str33;
                uxdVar.c = str34;
                uxdVar.d = str35;
                uxdVar.e = str36;
                uxdVar.f = str37;
                uxdVar.h = str38;
                uxdVar.n = str39;
                uxdVar.r = str40;
                uxdVar.s = z4;
                uxdVar.w = str41;
                return uxdVar;
            case 16:
                int z19 = tmf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        tmf.y(parcel, readInt13);
                    } else {
                        str4 = tmf.h(parcel, readInt13);
                    }
                }
                tmf.m(parcel, z19);
                return new yxd(str4);
            case 17:
                return new zfe(parcel.readStrongBinder());
            case 18:
                int z20 = tmf.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = tmf.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = tmf.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = tmf.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        tmf.y(parcel, readInt14);
                    } else {
                        z21 = tmf.n(parcel, readInt14);
                    }
                }
                tmf.m(parcel, z20);
                return new pg4(str42, i6, j, z21);
            case 19:
                int z22 = tmf.z(parcel);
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
                            j2 = tmf.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = tmf.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = tmf.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = tmf.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = tmf.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = tmf.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = tmf.n(parcel, readInt15);
                            break;
                        default:
                            tmf.y(parcel, readInt15);
                            break;
                    }
                }
                tmf.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = tmf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        tmf.y(parcel, readInt16);
                    } else {
                        z3 = tmf.n(parcel, readInt16);
                    }
                }
                tmf.m(parcel, z26);
                return new cxc(z3);
            case 21:
                try {
                    return dxc.a(parcel.readString());
                } catch (x4e e5) {
                    w5c.m(e5);
                    return null;
                }
            case 22:
                int z27 = tmf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        tmf.y(parcel, readInt17);
                    } else {
                        arrayList = tmf.l(parcel, readInt17, syc.CREATOR);
                    }
                }
                tmf.m(parcel, z27);
                return new ryc(arrayList);
            case 23:
                int z28 = tmf.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = tmf.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        tmf.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        tmf.y(parcel, readInt18);
                    } else {
                        tmf.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                tmf.m(parcel, z28);
                return new syc(i3, s, s2);
            case 24:
                int z29 = tmf.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        f7eVar = (f7e) tmf.g(parcel, readInt19, f7e.CREATOR);
                    } else if (c10 == 3) {
                        i2 = tmf.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = tmf.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        tmf.y(parcel, readInt19);
                    } else {
                        i8 = tmf.u(parcel, readInt19);
                    }
                }
                tmf.m(parcel, z29);
                return new m5e(f7eVar, i2, i7, i8);
            case 25:
                int z30 = tmf.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = tmf.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = tmf.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        tmf.y(parcel, readInt20);
                    } else {
                        str45 = tmf.h(parcel, readInt20);
                    }
                }
                tmf.m(parcel, z30);
                return new f7e(str3, str44, str45);
            case 26:
                int z31 = tmf.z(parcel);
                boolean z32 = false;
                h83 h83Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = tmf.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = tmf.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = tmf.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        tmf.y(parcel, readInt21);
                    } else {
                        h83Var = (h83) tmf.g(parcel, readInt21, h83.CREATOR);
                    }
                }
                tmf.m(parcel, z31);
                return new kf6(z2, str2, z32, h83Var);
            case 27:
                int z33 = tmf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        tmf.y(parcel, readInt22);
                    } else {
                        i = tmf.u(parcel, readInt22);
                    }
                }
                tmf.m(parcel, z33);
                return new j8e(i);
            case 28:
                int z34 = tmf.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = tmf.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = tmf.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = tmf.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = tmf.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        tmf.y(parcel, readInt23);
                    } else {
                        str46 = tmf.h(parcel, readInt23);
                    }
                }
                tmf.m(parcel, z34);
                Pattern pattern = vg1.a;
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
                int z35 = tmf.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                z67 z67Var = null;
                ArrayList arrayList2 = null;
                e7c e7cVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                yyc yycVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = tmf.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = tmf.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = tmf.h(parcel, readInt24);
                            break;
                        case 5:
                            z67Var = (z67) tmf.g(parcel, readInt24, z67.CREATOR);
                            break;
                        case 6:
                            j5 = tmf.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = tmf.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            e7cVar = (e7c) tmf.g(parcel, readInt24, e7c.CREATOR);
                            break;
                        case '\t':
                            str51 = tmf.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = tmf.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = tmf.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = tmf.h(parcel, readInt24);
                            break;
                        case '\r':
                            yycVar = (yyc) tmf.g(parcel, readInt24, yyc.CREATOR);
                            break;
                        case 14:
                            j6 = tmf.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = tmf.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = tmf.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = tmf.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = tmf.h(parcel, readInt24);
                            break;
                        default:
                            tmf.y(parcel, readInt24);
                            break;
                    }
                }
                tmf.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, z67Var, j5, arrayList2, e7cVar, str51, arrayList3, arrayList4, str52, yycVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h83[i];
            case 1:
                return new sf9[i];
            case 2:
                return new tf9[i];
            case 3:
                return new g2e[i];
            case 4:
                return new m2e[i];
            case 5:
                return new bv9[i];
            case 6:
                return new v2e[i];
            case 7:
                return new b3e[i];
            case 8:
                return new yec[i];
            case 9:
                return new afc[i];
            case 10:
                return new u00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new oc4[i];
            case 13:
                return new rxd[i];
            case 14:
                return new uh0[i];
            case 15:
                return new uxd[i];
            case 16:
                return new yxd[i];
            case 17:
                return new zfe[i];
            case 18:
                return new pg4[i];
            case 19:
                return new da[i];
            case 20:
                return new cxc[i];
            case 21:
                return new dxc[i];
            case 22:
                return new ryc[i];
            case 23:
                return new syc[i];
            case 24:
                return new m5e[i];
            case 25:
                return new f7e[i];
            case 26:
                return new kf6[i];
            case 27:
                return new j8e[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
