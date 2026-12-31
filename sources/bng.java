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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bng implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ bng(byte b) {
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
        dsg dsgVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        eng engVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = n8i.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = n8i.h(parcel, readInt);
                    } else if (c != 2) {
                        n8i.y(parcel, readInt);
                    } else {
                        str13 = n8i.h(parcel, readInt);
                    }
                }
                n8i.m(parcel, z5);
                return new o33(str, str13);
            case 1:
                try {
                    return z29.a(parcel.readString());
                } catch (y29 e) {
                    une.c(e);
                    return null;
                }
            case 2:
                int z6 = n8i.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = n8i.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = n8i.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = n8i.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        n8i.y(parcel, readInt2);
                    } else {
                        str16 = n8i.h(parcel, readInt2);
                    }
                }
                n8i.m(parcel, z6);
                return new a39(str14, bArr, str15, str16);
            case 3:
                int z7 = n8i.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = n8i.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = n8i.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        n8i.y(parcel, readInt3);
                    } else {
                        f3 = n8i.r(parcel, readInt3);
                    }
                }
                n8i.m(parcel, z7);
                return new eng(f, f2, f3);
            case 4:
                int z8 = n8i.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = n8i.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        n8i.y(parcel, readInt4);
                    } else {
                        bundle = n8i.a(parcel, readInt4);
                    }
                }
                n8i.m(parcel, z8);
                kng kngVar = new kng();
                kngVar.a = str12;
                kngVar.b = bundle;
                return kngVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return wh9.a(readString);
                } catch (vh9 e2) {
                    une.c(e2);
                    return null;
                }
            case 6:
                int z9 = n8i.z(parcel);
                eng engVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        engVar = (eng) n8i.g(parcel, readInt5, eng.CREATOR);
                    } else if (c5 != 3) {
                        n8i.y(parcel, readInt5);
                    } else {
                        engVar2 = (eng) n8i.g(parcel, readInt5, eng.CREATOR);
                    }
                }
                n8i.m(parcel, z9);
                return new tng(engVar, engVar2);
            case 7:
                int z10 = n8i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        n8i.y(parcel, readInt6);
                    } else {
                        str11 = n8i.h(parcel, readInt6);
                    }
                }
                n8i.m(parcel, z10);
                return new zng(str11);
            case 8:
                try {
                    return z0f.a(parcel.readString());
                } catch (a1f e3) {
                    une.c(e3);
                    return null;
                }
            case 9:
                int z11 = n8i.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = n8i.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        n8i.y(parcel, readInt7);
                    } else {
                        str17 = n8i.h(parcel, readInt7);
                    }
                }
                n8i.m(parcel, z11);
                return new b1f(str10, str17);
            case 10:
                try {
                    return zz.a(parcel.readString());
                } catch (yz e4) {
                    une.c(e4);
                    return null;
                }
            case 11:
                int z12 = n8i.z(parcel);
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
                            str9 = n8i.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = n8i.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = n8i.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = n8i.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = n8i.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = n8i.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = n8i.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = n8i.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = n8i.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = n8i.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = n8i.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = n8i.h(parcel, readInt8);
                            break;
                        case 14:
                            z = n8i.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = n8i.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = n8i.h(parcel, readInt8);
                            break;
                        default:
                            n8i.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                n8i.m(parcel, z12);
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
                int z14 = n8i.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = n8i.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        n8i.y(parcel, readInt9);
                    } else {
                        str31 = n8i.h(parcel, readInt9);
                    }
                }
                n8i.m(parcel, z14);
                s64 s64Var = new s64();
                s64Var.a = str8;
                s64Var.b = str31;
                return s64Var;
            case 13:
                int z15 = n8i.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        n8i.y(parcel, readInt10);
                    } else {
                        str7 = n8i.h(parcel, readInt10);
                    }
                }
                n8i.m(parcel, z15);
                return new oig(str7);
            case 14:
                int z16 = n8i.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                lg0 lg0Var = null;
                og0 og0Var = null;
                pg0 pg0Var = null;
                rg0 rg0Var = null;
                qg0 qg0Var = null;
                mg0 mg0Var = null;
                byte[] bArr2 = null;
                jg0 jg0Var = null;
                ig0 ig0Var = null;
                kg0 kg0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    mg0 mg0Var2 = mg0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = n8i.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = n8i.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = n8i.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = n8i.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) n8i.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            lg0Var = (lg0) n8i.g(parcel, readInt11, lg0.CREATOR);
                            break;
                        case '\b':
                            og0Var = (og0) n8i.g(parcel, readInt11, og0.CREATOR);
                            break;
                        case '\t':
                            pg0Var = (pg0) n8i.g(parcel, readInt11, pg0.CREATOR);
                            break;
                        case '\n':
                            rg0Var = (rg0) n8i.g(parcel, readInt11, rg0.CREATOR);
                            break;
                        case 11:
                            qg0Var = (qg0) n8i.g(parcel, readInt11, qg0.CREATOR);
                            break;
                        case '\f':
                            mg0Var = (mg0) n8i.g(parcel, readInt11, mg0.CREATOR);
                            continue;
                        case '\r':
                            ig0Var = (ig0) n8i.g(parcel, readInt11, ig0.CREATOR);
                            break;
                        case 14:
                            jg0Var = (jg0) n8i.g(parcel, readInt11, jg0.CREATOR);
                            break;
                        case 15:
                            kg0Var = (kg0) n8i.g(parcel, readInt11, kg0.CREATOR);
                            break;
                        case 16:
                            bArr2 = n8i.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = n8i.n(parcel, readInt11);
                            break;
                        default:
                            n8i.y(parcel, readInt11);
                            break;
                    }
                    mg0Var = mg0Var2;
                }
                n8i.m(parcel, z16);
                sg0 sg0Var = new sg0();
                sg0Var.a = i4;
                sg0Var.b = str6;
                sg0Var.I = bArr2;
                sg0Var.c = str32;
                sg0Var.d = i5;
                sg0Var.e = pointArr;
                sg0Var.J = z17;
                sg0Var.f = lg0Var;
                sg0Var.h = og0Var;
                sg0Var.n = pg0Var;
                sg0Var.r = rg0Var;
                sg0Var.s = qg0Var;
                sg0Var.w = mg0Var;
                sg0Var.x = ig0Var;
                sg0Var.y = jg0Var;
                sg0Var.H = kg0Var;
                return sg0Var;
            case 15:
                int z18 = n8i.z(parcel);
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
                            str5 = n8i.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = n8i.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = n8i.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = n8i.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = n8i.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = n8i.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = n8i.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = n8i.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = n8i.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = n8i.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = n8i.h(parcel, readInt12);
                            break;
                        default:
                            n8i.y(parcel, readInt12);
                            break;
                    }
                }
                n8i.m(parcel, z18);
                rig rigVar = new rig();
                rigVar.a = str5;
                rigVar.b = str33;
                rigVar.c = str34;
                rigVar.d = str35;
                rigVar.e = str36;
                rigVar.f = str37;
                rigVar.h = str38;
                rigVar.n = str39;
                rigVar.r = str40;
                rigVar.s = z4;
                rigVar.w = str41;
                return rigVar;
            case 16:
                int z19 = n8i.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        n8i.y(parcel, readInt13);
                    } else {
                        str4 = n8i.h(parcel, readInt13);
                    }
                }
                n8i.m(parcel, z19);
                return new vig(str4);
            case 17:
                return new u0h(parcel.readStrongBinder());
            case 18:
                int z20 = n8i.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = n8i.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = n8i.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = n8i.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        n8i.y(parcel, readInt14);
                    } else {
                        z21 = n8i.n(parcel, readInt14);
                    }
                }
                n8i.m(parcel, z20);
                return new sa4(str42, i6, j, z21);
            case 19:
                int z22 = n8i.z(parcel);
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
                            j2 = n8i.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = n8i.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = n8i.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = n8i.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = n8i.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = n8i.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = n8i.n(parcel, readInt15);
                            break;
                        default:
                            n8i.y(parcel, readInt15);
                            break;
                    }
                }
                n8i.m(parcel, z22);
                return new da(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = n8i.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        n8i.y(parcel, readInt16);
                    } else {
                        z3 = n8i.n(parcel, readInt16);
                    }
                }
                n8i.m(parcel, z26);
                return new rif(z3);
            case 21:
                try {
                    return sif.a(parcel.readString());
                } catch (wpg e5) {
                    une.c(e5);
                    return null;
                }
            case 22:
                int z27 = n8i.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        n8i.y(parcel, readInt17);
                    } else {
                        arrayList = n8i.l(parcel, readInt17, gkf.CREATOR);
                    }
                }
                n8i.m(parcel, z27);
                return new fkf(arrayList);
            case 23:
                int z28 = n8i.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = n8i.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        n8i.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        n8i.y(parcel, readInt18);
                    } else {
                        n8i.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                n8i.m(parcel, z28);
                return new gkf(i3, s, s2);
            case 24:
                int z29 = n8i.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        dsgVar = (dsg) n8i.g(parcel, readInt19, dsg.CREATOR);
                    } else if (c10 == 3) {
                        i2 = n8i.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = n8i.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        n8i.y(parcel, readInt19);
                    } else {
                        i8 = n8i.u(parcel, readInt19);
                    }
                }
                n8i.m(parcel, z29);
                return new jqg(dsgVar, i2, i7, i8);
            case 25:
                int z30 = n8i.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = n8i.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = n8i.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        n8i.y(parcel, readInt20);
                    } else {
                        str45 = n8i.h(parcel, readInt20);
                    }
                }
                n8i.m(parcel, z30);
                return new dsg(str3, str44, str45);
            case 26:
                int z31 = n8i.z(parcel);
                boolean z32 = false;
                o33 o33Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = n8i.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = n8i.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = n8i.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        n8i.y(parcel, readInt21);
                    } else {
                        o33Var = (o33) n8i.g(parcel, readInt21, o33.CREATOR);
                    }
                }
                n8i.m(parcel, z31);
                return new t56(z2, str2, z32, o33Var);
            case 27:
                int z33 = n8i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        n8i.y(parcel, readInt22);
                    } else {
                        i = n8i.u(parcel, readInt22);
                    }
                }
                n8i.m(parcel, z33);
                return new htg(i);
            case 28:
                int z34 = n8i.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = n8i.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = n8i.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = n8i.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = n8i.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        n8i.y(parcel, readInt23);
                    } else {
                        str46 = n8i.h(parcel, readInt23);
                    }
                }
                n8i.m(parcel, z34);
                Pattern pattern = se1.a;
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
                int z35 = n8i.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                dx6 dx6Var = null;
                ArrayList arrayList2 = null;
                ste steVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                mkf mkfVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = n8i.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = n8i.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = n8i.h(parcel, readInt24);
                            break;
                        case 5:
                            dx6Var = (dx6) n8i.g(parcel, readInt24, dx6.CREATOR);
                            break;
                        case 6:
                            j5 = n8i.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = n8i.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            steVar = (ste) n8i.g(parcel, readInt24, ste.CREATOR);
                            break;
                        case '\t':
                            str51 = n8i.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = n8i.l(parcel, readInt24, da.CREATOR);
                            break;
                        case 11:
                            arrayList4 = n8i.l(parcel, readInt24, ca.CREATOR);
                            break;
                        case '\f':
                            str52 = n8i.h(parcel, readInt24);
                            break;
                        case '\r':
                            mkfVar = (mkf) n8i.g(parcel, readInt24, mkf.CREATOR);
                            break;
                        case 14:
                            j6 = n8i.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = n8i.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = n8i.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = n8i.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = n8i.h(parcel, readInt24);
                            break;
                        default:
                            n8i.y(parcel, readInt24);
                            break;
                    }
                }
                n8i.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, dx6Var, j5, arrayList2, steVar, str51, arrayList3, arrayList4, str52, mkfVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new o33[i];
            case 1:
                return new z29[i];
            case 2:
                return new a39[i];
            case 3:
                return new eng[i];
            case 4:
                return new kng[i];
            case 5:
                return new wh9[i];
            case 6:
                return new tng[i];
            case 7:
                return new zng[i];
            case 8:
                return new z0f[i];
            case 9:
                return new b1f[i];
            case 10:
                return new zz[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new s64[i];
            case 13:
                return new oig[i];
            case 14:
                return new sg0[i];
            case 15:
                return new rig[i];
            case 16:
                return new vig[i];
            case 17:
                return new u0h[i];
            case 18:
                return new sa4[i];
            case 19:
                return new da[i];
            case 20:
                return new rif[i];
            case 21:
                return new sif[i];
            case 22:
                return new fkf[i];
            case 23:
                return new gkf[i];
            case 24:
                return new jqg[i];
            case 25:
                return new dsg[i];
            case 26:
                return new t56[i];
            case 27:
                return new htg[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
