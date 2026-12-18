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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class pzd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ pzd(byte b) {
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
        q4e q4eVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        szd szdVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = gkf.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = gkf.h(parcel, readInt);
                    } else if (c != 2) {
                        gkf.y(parcel, readInt);
                    } else {
                        str13 = gkf.h(parcel, readInt);
                    }
                }
                gkf.m(parcel, z5);
                return new d73(str, str13);
            case 1:
                try {
                    return ae9.a(parcel.readString());
                } catch (zd9 e) {
                    nhc.n(e);
                    return null;
                }
            case 2:
                int z6 = gkf.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = gkf.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = gkf.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = gkf.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        gkf.y(parcel, readInt2);
                    } else {
                        str16 = gkf.h(parcel, readInt2);
                    }
                }
                gkf.m(parcel, z6);
                return new be9(str14, bArr, str15, str16);
            case 3:
                int z7 = gkf.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = gkf.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = gkf.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        gkf.y(parcel, readInt3);
                    } else {
                        f3 = gkf.r(parcel, readInt3);
                    }
                }
                gkf.m(parcel, z7);
                return new szd(f, f2, f3);
            case 4:
                int z8 = gkf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = gkf.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        gkf.y(parcel, readInt4);
                    } else {
                        bundle = gkf.a(parcel, readInt4);
                    }
                }
                gkf.m(parcel, z8);
                yzd yzdVar = new yzd();
                yzdVar.a = str12;
                yzdVar.b = bundle;
                return yzdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return kt9.a(readString);
                } catch (jt9 e2) {
                    nhc.n(e2);
                    return null;
                }
            case 6:
                int z9 = gkf.z(parcel);
                szd szdVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        szdVar = (szd) gkf.g(parcel, readInt5, szd.CREATOR);
                    } else if (c5 != 3) {
                        gkf.y(parcel, readInt5);
                    } else {
                        szdVar2 = (szd) gkf.g(parcel, readInt5, szd.CREATOR);
                    }
                }
                gkf.m(parcel, z9);
                return new h0e(szdVar, szdVar2);
            case 7:
                int z10 = gkf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        gkf.y(parcel, readInt6);
                    } else {
                        str11 = gkf.h(parcel, readInt6);
                    }
                }
                gkf.m(parcel, z10);
                return new n0e(str11);
            case 8:
                try {
                    return scc.a(parcel.readString());
                } catch (tcc e3) {
                    nhc.n(e3);
                    return null;
                }
            case 9:
                int z11 = gkf.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = gkf.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        gkf.y(parcel, readInt7);
                    } else {
                        str17 = gkf.h(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z11);
                return new ucc(str10, str17);
            case 10:
                try {
                    return sz.a(parcel.readString());
                } catch (rz e4) {
                    nhc.n(e4);
                    return null;
                }
            case 11:
                int z12 = gkf.z(parcel);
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
                            str9 = gkf.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = gkf.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = gkf.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = gkf.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = gkf.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = gkf.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = gkf.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = gkf.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = gkf.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = gkf.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = gkf.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = gkf.h(parcel, readInt8);
                            break;
                        case 14:
                            z = gkf.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = gkf.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = gkf.h(parcel, readInt8);
                            break;
                        default:
                            gkf.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                gkf.m(parcel, z12);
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
                int z14 = gkf.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = gkf.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        gkf.y(parcel, readInt9);
                    } else {
                        str31 = gkf.h(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z14);
                ib4 ib4Var = new ib4();
                ib4Var.a = str8;
                ib4Var.b = str31;
                return ib4Var;
            case 13:
                int z15 = gkf.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        gkf.y(parcel, readInt10);
                    } else {
                        str7 = gkf.h(parcel, readInt10);
                    }
                }
                gkf.m(parcel, z15);
                return new dvd(str7);
            case 14:
                int z16 = gkf.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                mg0 mg0Var = null;
                pg0 pg0Var = null;
                qg0 qg0Var = null;
                sg0 sg0Var = null;
                rg0 rg0Var = null;
                ng0 ng0Var = null;
                byte[] bArr2 = null;
                kg0 kg0Var = null;
                jg0 jg0Var = null;
                lg0 lg0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    ng0 ng0Var2 = ng0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = gkf.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = gkf.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = gkf.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = gkf.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) gkf.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            mg0Var = (mg0) gkf.g(parcel, readInt11, mg0.CREATOR);
                            break;
                        case '\b':
                            pg0Var = (pg0) gkf.g(parcel, readInt11, pg0.CREATOR);
                            break;
                        case '\t':
                            qg0Var = (qg0) gkf.g(parcel, readInt11, qg0.CREATOR);
                            break;
                        case '\n':
                            sg0Var = (sg0) gkf.g(parcel, readInt11, sg0.CREATOR);
                            break;
                        case 11:
                            rg0Var = (rg0) gkf.g(parcel, readInt11, rg0.CREATOR);
                            break;
                        case '\f':
                            ng0Var = (ng0) gkf.g(parcel, readInt11, ng0.CREATOR);
                            continue;
                        case '\r':
                            jg0Var = (jg0) gkf.g(parcel, readInt11, jg0.CREATOR);
                            break;
                        case 14:
                            kg0Var = (kg0) gkf.g(parcel, readInt11, kg0.CREATOR);
                            break;
                        case 15:
                            lg0Var = (lg0) gkf.g(parcel, readInt11, lg0.CREATOR);
                            break;
                        case 16:
                            bArr2 = gkf.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = gkf.n(parcel, readInt11);
                            break;
                        default:
                            gkf.y(parcel, readInt11);
                            break;
                    }
                    ng0Var = ng0Var2;
                }
                gkf.m(parcel, z16);
                tg0 tg0Var = new tg0();
                tg0Var.a = i4;
                tg0Var.b = str6;
                tg0Var.I = bArr2;
                tg0Var.c = str32;
                tg0Var.d = i5;
                tg0Var.e = pointArr;
                tg0Var.J = z17;
                tg0Var.f = mg0Var;
                tg0Var.h = pg0Var;
                tg0Var.n = qg0Var;
                tg0Var.r = sg0Var;
                tg0Var.s = rg0Var;
                tg0Var.w = ng0Var;
                tg0Var.x = jg0Var;
                tg0Var.y = kg0Var;
                tg0Var.H = lg0Var;
                return tg0Var;
            case 15:
                int z18 = gkf.z(parcel);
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
                            str5 = gkf.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = gkf.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = gkf.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = gkf.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = gkf.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = gkf.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = gkf.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = gkf.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = gkf.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = gkf.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = gkf.h(parcel, readInt12);
                            break;
                        default:
                            gkf.y(parcel, readInt12);
                            break;
                    }
                }
                gkf.m(parcel, z18);
                gvd gvdVar = new gvd();
                gvdVar.a = str5;
                gvdVar.b = str33;
                gvdVar.c = str34;
                gvdVar.d = str35;
                gvdVar.e = str36;
                gvdVar.f = str37;
                gvdVar.h = str38;
                gvdVar.n = str39;
                gvdVar.r = str40;
                gvdVar.s = z4;
                gvdVar.w = str41;
                return gvdVar;
            case 16:
                int z19 = gkf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        gkf.y(parcel, readInt13);
                    } else {
                        str4 = gkf.h(parcel, readInt13);
                    }
                }
                gkf.m(parcel, z19);
                return new kvd(str4);
            case 17:
                return new ide(parcel.readStrongBinder());
            case 18:
                int z20 = gkf.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = gkf.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = gkf.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = gkf.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        gkf.y(parcel, readInt14);
                    } else {
                        z21 = gkf.n(parcel, readInt14);
                    }
                }
                gkf.m(parcel, z20);
                return new lf4(str42, i6, j, z21);
            case 19:
                int z22 = gkf.z(parcel);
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
                            j2 = gkf.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = gkf.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = gkf.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = gkf.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = gkf.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = gkf.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = gkf.n(parcel, readInt15);
                            break;
                        default:
                            gkf.y(parcel, readInt15);
                            break;
                    }
                }
                gkf.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = gkf.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        gkf.y(parcel, readInt16);
                    } else {
                        z3 = gkf.n(parcel, readInt16);
                    }
                }
                gkf.m(parcel, z26);
                return new uuc(z3);
            case 21:
                try {
                    return vuc.a(parcel.readString());
                } catch (j2e e5) {
                    nhc.n(e5);
                    return null;
                }
            case 22:
                int z27 = gkf.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        gkf.y(parcel, readInt17);
                    } else {
                        arrayList = gkf.l(parcel, readInt17, gwc.CREATOR);
                    }
                }
                gkf.m(parcel, z27);
                return new fwc(arrayList);
            case 23:
                int z28 = gkf.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = gkf.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        gkf.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        gkf.y(parcel, readInt18);
                    } else {
                        gkf.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                gkf.m(parcel, z28);
                return new gwc(i3, s, s2);
            case 24:
                int z29 = gkf.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        q4eVar = (q4e) gkf.g(parcel, readInt19, q4e.CREATOR);
                    } else if (c10 == 3) {
                        i2 = gkf.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = gkf.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        gkf.y(parcel, readInt19);
                    } else {
                        i8 = gkf.u(parcel, readInt19);
                    }
                }
                gkf.m(parcel, z29);
                return new x2e(q4eVar, i2, i7, i8);
            case 25:
                int z30 = gkf.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = gkf.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = gkf.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        gkf.y(parcel, readInt20);
                    } else {
                        str45 = gkf.h(parcel, readInt20);
                    }
                }
                gkf.m(parcel, z30);
                return new q4e(str3, str44, str45);
            case 26:
                int z31 = gkf.z(parcel);
                boolean z32 = false;
                d73 d73Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = gkf.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = gkf.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = gkf.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        gkf.y(parcel, readInt21);
                    } else {
                        d73Var = (d73) gkf.g(parcel, readInt21, d73.CREATOR);
                    }
                }
                gkf.m(parcel, z31);
                return new be6(z2, str2, z32, d73Var);
            case 27:
                int z33 = gkf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        gkf.y(parcel, readInt22);
                    } else {
                        i = gkf.u(parcel, readInt22);
                    }
                }
                gkf.m(parcel, z33);
                return new u5e(i);
            case 28:
                int z34 = gkf.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = gkf.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = gkf.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = gkf.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = gkf.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        gkf.y(parcel, readInt23);
                    } else {
                        str46 = gkf.h(parcel, readInt23);
                    }
                }
                gkf.m(parcel, z34);
                Pattern pattern = vf1.a;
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
                int z35 = gkf.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                n57 n57Var = null;
                ArrayList arrayList2 = null;
                c5c c5cVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                mwc mwcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = gkf.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = gkf.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = gkf.h(parcel, readInt24);
                            break;
                        case 5:
                            n57Var = (n57) gkf.g(parcel, readInt24, n57.CREATOR);
                            break;
                        case 6:
                            j5 = gkf.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = gkf.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            c5cVar = (c5c) gkf.g(parcel, readInt24, c5c.CREATOR);
                            break;
                        case '\t':
                            str51 = gkf.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = gkf.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = gkf.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = gkf.h(parcel, readInt24);
                            break;
                        case '\r':
                            mwcVar = (mwc) gkf.g(parcel, readInt24, mwc.CREATOR);
                            break;
                        case 14:
                            j6 = gkf.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = gkf.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = gkf.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = gkf.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = gkf.h(parcel, readInt24);
                            break;
                        default:
                            gkf.y(parcel, readInt24);
                            break;
                    }
                }
                gkf.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, n57Var, j5, arrayList2, c5cVar, str51, arrayList3, arrayList4, str52, mwcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new d73[i];
            case 1:
                return new ae9[i];
            case 2:
                return new be9[i];
            case 3:
                return new szd[i];
            case 4:
                return new yzd[i];
            case 5:
                return new kt9[i];
            case 6:
                return new h0e[i];
            case 7:
                return new n0e[i];
            case 8:
                return new scc[i];
            case 9:
                return new ucc[i];
            case 10:
                return new sz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new ib4[i];
            case 13:
                return new dvd[i];
            case 14:
                return new tg0[i];
            case 15:
                return new gvd[i];
            case 16:
                return new kvd[i];
            case 17:
                return new ide[i];
            case 18:
                return new lf4[i];
            case 19:
                return new da[i];
            case 20:
                return new uuc[i];
            case 21:
                return new vuc[i];
            case 22:
                return new fwc[i];
            case 23:
                return new gwc[i];
            case 24:
                return new x2e[i];
            case 25:
                return new q4e[i];
            case 26:
                return new be6[i];
            case 27:
                return new u5e[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
