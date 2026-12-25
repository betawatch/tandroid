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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u0e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ u0e(byte b) {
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
        w5e w5eVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        x0e x0eVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = llf.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = llf.h(parcel, readInt);
                    } else if (c != 2) {
                        llf.y(parcel, readInt);
                    } else {
                        str13 = llf.h(parcel, readInt);
                    }
                }
                llf.m(parcel, z5);
                return new f83(str, str13);
            case 1:
                try {
                    return te9.a(parcel.readString());
                } catch (se9 e) {
                    qac.k(e);
                    return null;
                }
            case 2:
                int z6 = llf.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = llf.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = llf.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = llf.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        llf.y(parcel, readInt2);
                    } else {
                        str16 = llf.h(parcel, readInt2);
                    }
                }
                llf.m(parcel, z6);
                return new ue9(str14, bArr, str15, str16);
            case 3:
                int z7 = llf.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = llf.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = llf.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        llf.y(parcel, readInt3);
                    } else {
                        f3 = llf.r(parcel, readInt3);
                    }
                }
                llf.m(parcel, z7);
                return new x0e(f, f2, f3);
            case 4:
                int z8 = llf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = llf.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        llf.y(parcel, readInt4);
                    } else {
                        bundle = llf.a(parcel, readInt4);
                    }
                }
                llf.m(parcel, z8);
                d1e d1eVar = new d1e();
                d1eVar.a = str12;
                d1eVar.b = bundle;
                return d1eVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return bu9.a(readString);
                } catch (au9 e2) {
                    qac.k(e2);
                    return null;
                }
            case 6:
                int z9 = llf.z(parcel);
                x0e x0eVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        x0eVar = (x0e) llf.g(parcel, readInt5, x0e.CREATOR);
                    } else if (c5 != 3) {
                        llf.y(parcel, readInt5);
                    } else {
                        x0eVar2 = (x0e) llf.g(parcel, readInt5, x0e.CREATOR);
                    }
                }
                llf.m(parcel, z9);
                return new m1e(x0eVar, x0eVar2);
            case 7:
                int z10 = llf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        llf.y(parcel, readInt6);
                    } else {
                        str11 = llf.h(parcel, readInt6);
                    }
                }
                llf.m(parcel, z10);
                return new s1e(str11);
            case 8:
                try {
                    return odc.a(parcel.readString());
                } catch (pdc e3) {
                    qac.k(e3);
                    return null;
                }
            case 9:
                int z11 = llf.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = llf.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        llf.y(parcel, readInt7);
                    } else {
                        str17 = llf.h(parcel, readInt7);
                    }
                }
                llf.m(parcel, z11);
                return new qdc(str10, str17);
            case 10:
                try {
                    return u00.a(parcel.readString());
                } catch (t00 e4) {
                    qac.k(e4);
                    return null;
                }
            case 11:
                int z12 = llf.z(parcel);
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
                            str9 = llf.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = llf.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = llf.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = llf.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = llf.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = llf.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = llf.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = llf.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = llf.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = llf.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = llf.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = llf.h(parcel, readInt8);
                            break;
                        case 14:
                            z = llf.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = llf.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = llf.h(parcel, readInt8);
                            break;
                        default:
                            llf.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                llf.m(parcel, z12);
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
                int z14 = llf.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = llf.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        llf.y(parcel, readInt9);
                    } else {
                        str31 = llf.h(parcel, readInt9);
                    }
                }
                llf.m(parcel, z14);
                mc4 mc4Var = new mc4();
                mc4Var.a = str8;
                mc4Var.b = str31;
                return mc4Var;
            case 13:
                int z15 = llf.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        llf.y(parcel, readInt10);
                    } else {
                        str7 = llf.h(parcel, readInt10);
                    }
                }
                llf.m(parcel, z15);
                return new iwd(str7);
            case 14:
                int z16 = llf.z(parcel);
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
                            i4 = llf.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = llf.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = llf.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = llf.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) llf.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            nh0Var = (nh0) llf.g(parcel, readInt11, nh0.CREATOR);
                            break;
                        case '\b':
                            qh0Var = (qh0) llf.g(parcel, readInt11, qh0.CREATOR);
                            break;
                        case '\t':
                            rh0Var = (rh0) llf.g(parcel, readInt11, rh0.CREATOR);
                            break;
                        case '\n':
                            th0Var = (th0) llf.g(parcel, readInt11, th0.CREATOR);
                            break;
                        case 11:
                            sh0Var = (sh0) llf.g(parcel, readInt11, sh0.CREATOR);
                            break;
                        case '\f':
                            oh0Var = (oh0) llf.g(parcel, readInt11, oh0.CREATOR);
                            continue;
                        case '\r':
                            kh0Var = (kh0) llf.g(parcel, readInt11, kh0.CREATOR);
                            break;
                        case 14:
                            lh0Var = (lh0) llf.g(parcel, readInt11, lh0.CREATOR);
                            break;
                        case 15:
                            mh0Var = (mh0) llf.g(parcel, readInt11, mh0.CREATOR);
                            break;
                        case 16:
                            bArr2 = llf.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = llf.n(parcel, readInt11);
                            break;
                        default:
                            llf.y(parcel, readInt11);
                            break;
                    }
                    oh0Var = oh0Var2;
                }
                llf.m(parcel, z16);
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
                int z18 = llf.z(parcel);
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
                            str5 = llf.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = llf.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = llf.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = llf.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = llf.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = llf.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = llf.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = llf.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = llf.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = llf.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = llf.h(parcel, readInt12);
                            break;
                        default:
                            llf.y(parcel, readInt12);
                            break;
                    }
                }
                llf.m(parcel, z18);
                lwd lwdVar = new lwd();
                lwdVar.a = str5;
                lwdVar.b = str33;
                lwdVar.c = str34;
                lwdVar.d = str35;
                lwdVar.e = str36;
                lwdVar.f = str37;
                lwdVar.h = str38;
                lwdVar.n = str39;
                lwdVar.r = str40;
                lwdVar.s = z4;
                lwdVar.w = str41;
                return lwdVar;
            case 16:
                int z19 = llf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        llf.y(parcel, readInt13);
                    } else {
                        str4 = llf.h(parcel, readInt13);
                    }
                }
                llf.m(parcel, z19);
                return new pwd(str4);
            case 17:
                return new qee(parcel.readStrongBinder());
            case 18:
                int z20 = llf.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = llf.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = llf.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = llf.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        llf.y(parcel, readInt14);
                    } else {
                        z21 = llf.n(parcel, readInt14);
                    }
                }
                llf.m(parcel, z20);
                return new ng4(str42, i6, j, z21);
            case 19:
                int z22 = llf.z(parcel);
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
                            j2 = llf.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = llf.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = llf.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = llf.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = llf.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = llf.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = llf.n(parcel, readInt15);
                            break;
                        default:
                            llf.y(parcel, readInt15);
                            break;
                    }
                }
                llf.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = llf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        llf.y(parcel, readInt16);
                    } else {
                        z3 = llf.n(parcel, readInt16);
                    }
                }
                llf.m(parcel, z26);
                return new tvc(z3);
            case 21:
                try {
                    return uvc.a(parcel.readString());
                } catch (o3e e5) {
                    qac.k(e5);
                    return null;
                }
            case 22:
                int z27 = llf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        llf.y(parcel, readInt17);
                    } else {
                        arrayList = llf.l(parcel, readInt17, kxc.CREATOR);
                    }
                }
                llf.m(parcel, z27);
                return new jxc(arrayList);
            case 23:
                int z28 = llf.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = llf.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        llf.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        llf.y(parcel, readInt18);
                    } else {
                        llf.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                llf.m(parcel, z28);
                return new kxc(i3, s, s2);
            case 24:
                int z29 = llf.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        w5eVar = (w5e) llf.g(parcel, readInt19, w5e.CREATOR);
                    } else if (c10 == 3) {
                        i2 = llf.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = llf.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        llf.y(parcel, readInt19);
                    } else {
                        i8 = llf.u(parcel, readInt19);
                    }
                }
                llf.m(parcel, z29);
                return new d4e(w5eVar, i2, i7, i8);
            case 25:
                int z30 = llf.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = llf.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = llf.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        llf.y(parcel, readInt20);
                    } else {
                        str45 = llf.h(parcel, readInt20);
                    }
                }
                llf.m(parcel, z30);
                return new w5e(str3, str44, str45);
            case 26:
                int z31 = llf.z(parcel);
                boolean z32 = false;
                f83 f83Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = llf.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = llf.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = llf.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        llf.y(parcel, readInt21);
                    } else {
                        f83Var = (f83) llf.g(parcel, readInt21, f83.CREATOR);
                    }
                }
                llf.m(parcel, z31);
                return new hf6(z2, str2, z32, f83Var);
            case 27:
                int z33 = llf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        llf.y(parcel, readInt22);
                    } else {
                        i = llf.u(parcel, readInt22);
                    }
                }
                llf.m(parcel, z33);
                return new a7e(i);
            case 28:
                int z34 = llf.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = llf.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = llf.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = llf.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = llf.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        llf.y(parcel, readInt23);
                    } else {
                        str46 = llf.h(parcel, readInt23);
                    }
                }
                llf.m(parcel, z34);
                Pattern pattern = tg1.a;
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
                int z35 = llf.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                k67 k67Var = null;
                ArrayList arrayList2 = null;
                x5c x5cVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                qxc qxcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = llf.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = llf.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = llf.h(parcel, readInt24);
                            break;
                        case 5:
                            k67Var = (k67) llf.g(parcel, readInt24, k67.CREATOR);
                            break;
                        case 6:
                            j5 = llf.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = llf.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            x5cVar = (x5c) llf.g(parcel, readInt24, x5c.CREATOR);
                            break;
                        case '\t':
                            str51 = llf.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = llf.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = llf.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = llf.h(parcel, readInt24);
                            break;
                        case '\r':
                            qxcVar = (qxc) llf.g(parcel, readInt24, qxc.CREATOR);
                            break;
                        case 14:
                            j6 = llf.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = llf.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = llf.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = llf.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = llf.h(parcel, readInt24);
                            break;
                        default:
                            llf.y(parcel, readInt24);
                            break;
                    }
                }
                llf.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, k67Var, j5, arrayList2, x5cVar, str51, arrayList3, arrayList4, str52, qxcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f83[i];
            case 1:
                return new te9[i];
            case 2:
                return new ue9[i];
            case 3:
                return new x0e[i];
            case 4:
                return new d1e[i];
            case 5:
                return new bu9[i];
            case 6:
                return new m1e[i];
            case 7:
                return new s1e[i];
            case 8:
                return new odc[i];
            case 9:
                return new qdc[i];
            case 10:
                return new u00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new mc4[i];
            case 13:
                return new iwd[i];
            case 14:
                return new uh0[i];
            case 15:
                return new lwd[i];
            case 16:
                return new pwd[i];
            case 17:
                return new qee[i];
            case 18:
                return new ng4[i];
            case 19:
                return new da[i];
            case 20:
                return new tvc[i];
            case 21:
                return new uvc[i];
            case 22:
                return new jxc[i];
            case 23:
                return new kxc[i];
            case 24:
                return new d4e[i];
            case 25:
                return new w5e[i];
            case 26:
                return new hf6[i];
            case 27:
                return new a7e[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
