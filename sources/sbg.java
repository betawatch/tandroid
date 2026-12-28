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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sbg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ sbg(byte b) {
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
        tgg tggVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        vbg vbgVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = uwh.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = uwh.h(parcel, readInt);
                    } else if (c != 2) {
                        uwh.y(parcel, readInt);
                    } else {
                        str13 = uwh.h(parcel, readInt);
                    }
                }
                uwh.m(parcel, z5);
                return new c53(str, str13);
            case 1:
                try {
                    return p69.a(parcel.readString());
                } catch (o69 e) {
                    wte.l(e);
                    return null;
                }
            case 2:
                int z6 = uwh.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = uwh.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = uwh.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = uwh.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        uwh.y(parcel, readInt2);
                    } else {
                        str16 = uwh.h(parcel, readInt2);
                    }
                }
                uwh.m(parcel, z6);
                return new q69(str14, bArr, str15, str16);
            case 3:
                int z7 = uwh.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = uwh.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = uwh.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        uwh.y(parcel, readInt3);
                    } else {
                        f3 = uwh.r(parcel, readInt3);
                    }
                }
                uwh.m(parcel, z7);
                return new vbg(f, f2, f3);
            case 4:
                int z8 = uwh.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = uwh.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        uwh.y(parcel, readInt4);
                    } else {
                        bundle = uwh.a(parcel, readInt4);
                    }
                }
                uwh.m(parcel, z8);
                bcg bcgVar = new bcg();
                bcgVar.a = str12;
                bcgVar.b = bundle;
                return bcgVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return ql9.a(readString);
                } catch (pl9 e2) {
                    wte.l(e2);
                    return null;
                }
            case 6:
                int z9 = uwh.z(parcel);
                vbg vbgVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        vbgVar = (vbg) uwh.g(parcel, readInt5, vbg.CREATOR);
                    } else if (c5 != 3) {
                        uwh.y(parcel, readInt5);
                    } else {
                        vbgVar2 = (vbg) uwh.g(parcel, readInt5, vbg.CREATOR);
                    }
                }
                uwh.m(parcel, z9);
                return new kcg(vbgVar, vbgVar2);
            case 7:
                int z10 = uwh.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        uwh.y(parcel, readInt6);
                    } else {
                        str11 = uwh.h(parcel, readInt6);
                    }
                }
                uwh.m(parcel, z10);
                return new qcg(str11);
            case 8:
                try {
                    return cpe.a(parcel.readString());
                } catch (dpe e3) {
                    wte.l(e3);
                    return null;
                }
            case 9:
                int z11 = uwh.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = uwh.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        uwh.y(parcel, readInt7);
                    } else {
                        str17 = uwh.h(parcel, readInt7);
                    }
                }
                uwh.m(parcel, z11);
                return new epe(str10, str17);
            case 10:
                try {
                    return d00.a(parcel.readString());
                } catch (c00 e4) {
                    wte.l(e4);
                    return null;
                }
            case 11:
                int z12 = uwh.z(parcel);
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
                            str9 = uwh.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = uwh.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = uwh.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = uwh.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = uwh.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = uwh.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = uwh.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = uwh.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = uwh.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = uwh.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = uwh.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = uwh.h(parcel, readInt8);
                            break;
                        case 14:
                            z = uwh.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = uwh.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = uwh.h(parcel, readInt8);
                            break;
                        default:
                            uwh.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                uwh.m(parcel, z12);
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
                int z14 = uwh.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = uwh.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        uwh.y(parcel, readInt9);
                    } else {
                        str31 = uwh.h(parcel, readInt9);
                    }
                }
                uwh.m(parcel, z14);
                s84 s84Var = new s84();
                s84Var.a = str8;
                s84Var.b = str31;
                return s84Var;
            case 13:
                int z15 = uwh.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        uwh.y(parcel, readInt10);
                    } else {
                        str7 = uwh.h(parcel, readInt10);
                    }
                }
                uwh.m(parcel, z15);
                return new e7g(str7);
            case 14:
                int z16 = uwh.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                rg0 rg0Var = null;
                ug0 ug0Var = null;
                vg0 vg0Var = null;
                xg0 xg0Var = null;
                wg0 wg0Var = null;
                sg0 sg0Var = null;
                byte[] bArr2 = null;
                pg0 pg0Var = null;
                og0 og0Var = null;
                qg0 qg0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    sg0 sg0Var2 = sg0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = uwh.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = uwh.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = uwh.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = uwh.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) uwh.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            rg0Var = (rg0) uwh.g(parcel, readInt11, rg0.CREATOR);
                            break;
                        case '\b':
                            ug0Var = (ug0) uwh.g(parcel, readInt11, ug0.CREATOR);
                            break;
                        case '\t':
                            vg0Var = (vg0) uwh.g(parcel, readInt11, vg0.CREATOR);
                            break;
                        case '\n':
                            xg0Var = (xg0) uwh.g(parcel, readInt11, xg0.CREATOR);
                            break;
                        case 11:
                            wg0Var = (wg0) uwh.g(parcel, readInt11, wg0.CREATOR);
                            break;
                        case '\f':
                            sg0Var = (sg0) uwh.g(parcel, readInt11, sg0.CREATOR);
                            continue;
                        case '\r':
                            og0Var = (og0) uwh.g(parcel, readInt11, og0.CREATOR);
                            break;
                        case 14:
                            pg0Var = (pg0) uwh.g(parcel, readInt11, pg0.CREATOR);
                            break;
                        case 15:
                            qg0Var = (qg0) uwh.g(parcel, readInt11, qg0.CREATOR);
                            break;
                        case 16:
                            bArr2 = uwh.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = uwh.n(parcel, readInt11);
                            break;
                        default:
                            uwh.y(parcel, readInt11);
                            break;
                    }
                    sg0Var = sg0Var2;
                }
                uwh.m(parcel, z16);
                yg0 yg0Var = new yg0();
                yg0Var.a = i4;
                yg0Var.b = str6;
                yg0Var.I = bArr2;
                yg0Var.c = str32;
                yg0Var.d = i5;
                yg0Var.e = pointArr;
                yg0Var.J = z17;
                yg0Var.f = rg0Var;
                yg0Var.h = ug0Var;
                yg0Var.n = vg0Var;
                yg0Var.r = xg0Var;
                yg0Var.s = wg0Var;
                yg0Var.w = sg0Var;
                yg0Var.x = og0Var;
                yg0Var.y = pg0Var;
                yg0Var.H = qg0Var;
                return yg0Var;
            case 15:
                int z18 = uwh.z(parcel);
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
                            str5 = uwh.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = uwh.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = uwh.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = uwh.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = uwh.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = uwh.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = uwh.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = uwh.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = uwh.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = uwh.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = uwh.h(parcel, readInt12);
                            break;
                        default:
                            uwh.y(parcel, readInt12);
                            break;
                    }
                }
                uwh.m(parcel, z18);
                h7g h7gVar = new h7g();
                h7gVar.a = str5;
                h7gVar.b = str33;
                h7gVar.c = str34;
                h7gVar.d = str35;
                h7gVar.e = str36;
                h7gVar.f = str37;
                h7gVar.h = str38;
                h7gVar.n = str39;
                h7gVar.r = str40;
                h7gVar.s = z4;
                h7gVar.w = str41;
                return h7gVar;
            case 16:
                int z19 = uwh.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        uwh.y(parcel, readInt13);
                    } else {
                        str4 = uwh.h(parcel, readInt13);
                    }
                }
                uwh.m(parcel, z19);
                return new l7g(str4);
            case 17:
                return new mpg(parcel.readStrongBinder());
            case 18:
                int z20 = uwh.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = uwh.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = uwh.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = uwh.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        uwh.y(parcel, readInt14);
                    } else {
                        z21 = uwh.n(parcel, readInt14);
                    }
                }
                uwh.m(parcel, z20);
                return new sc4(str42, i6, j, z21);
            case 19:
                int z22 = uwh.z(parcel);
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
                            j2 = uwh.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = uwh.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = uwh.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = uwh.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = uwh.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = uwh.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = uwh.n(parcel, readInt15);
                            break;
                        default:
                            uwh.y(parcel, readInt15);
                            break;
                    }
                }
                uwh.m(parcel, z22);
                return new ba(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = uwh.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        uwh.y(parcel, readInt16);
                    } else {
                        z3 = uwh.n(parcel, readInt16);
                    }
                }
                uwh.m(parcel, z26);
                return new v6f(z3);
            case 21:
                try {
                    return w6f.a(parcel.readString());
                } catch (meg e5) {
                    wte.l(e5);
                    return null;
                }
            case 22:
                int z27 = uwh.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        uwh.y(parcel, readInt17);
                    } else {
                        arrayList = uwh.l(parcel, readInt17, l8f.CREATOR);
                    }
                }
                uwh.m(parcel, z27);
                return new k8f(arrayList);
            case 23:
                int z28 = uwh.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = uwh.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        uwh.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        uwh.y(parcel, readInt18);
                    } else {
                        uwh.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                uwh.m(parcel, z28);
                return new l8f(i3, s, s2);
            case 24:
                int z29 = uwh.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        tggVar = (tgg) uwh.g(parcel, readInt19, tgg.CREATOR);
                    } else if (c10 == 3) {
                        i2 = uwh.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = uwh.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        uwh.y(parcel, readInt19);
                    } else {
                        i8 = uwh.u(parcel, readInt19);
                    }
                }
                uwh.m(parcel, z29);
                return new zeg(tggVar, i2, i7, i8);
            case 25:
                int z30 = uwh.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = uwh.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = uwh.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        uwh.y(parcel, readInt20);
                    } else {
                        str45 = uwh.h(parcel, readInt20);
                    }
                }
                uwh.m(parcel, z30);
                return new tgg(str3, str44, str45);
            case 26:
                int z31 = uwh.z(parcel);
                boolean z32 = false;
                c53 c53Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = uwh.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = uwh.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = uwh.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        uwh.y(parcel, readInt21);
                    } else {
                        c53Var = (c53) uwh.g(parcel, readInt21, c53.CREATOR);
                    }
                }
                uwh.m(parcel, z31);
                return new a96(z2, str2, z32, c53Var);
            case 27:
                int z33 = uwh.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        uwh.y(parcel, readInt22);
                    } else {
                        i = uwh.u(parcel, readInt22);
                    }
                }
                uwh.m(parcel, z33);
                return new yhg(i);
            case 28:
                int z34 = uwh.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = uwh.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = uwh.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = uwh.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = uwh.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        uwh.y(parcel, readInt23);
                    } else {
                        str46 = uwh.h(parcel, readInt23);
                    }
                }
                uwh.m(parcel, z34);
                Pattern pattern = gf1.a;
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
                int z35 = uwh.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                uz6 uz6Var = null;
                ArrayList arrayList2 = null;
                uhe uheVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                r8f r8fVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = uwh.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = uwh.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = uwh.h(parcel, readInt24);
                            break;
                        case 5:
                            uz6Var = (uz6) uwh.g(parcel, readInt24, uz6.CREATOR);
                            break;
                        case 6:
                            j5 = uwh.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = uwh.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            uheVar = (uhe) uwh.g(parcel, readInt24, uhe.CREATOR);
                            break;
                        case '\t':
                            str51 = uwh.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = uwh.l(parcel, readInt24, ba.CREATOR);
                            break;
                        case 11:
                            arrayList4 = uwh.l(parcel, readInt24, aa.CREATOR);
                            break;
                        case '\f':
                            str52 = uwh.h(parcel, readInt24);
                            break;
                        case '\r':
                            r8fVar = (r8f) uwh.g(parcel, readInt24, r8f.CREATOR);
                            break;
                        case 14:
                            j6 = uwh.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = uwh.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = uwh.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = uwh.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = uwh.h(parcel, readInt24);
                            break;
                        default:
                            uwh.y(parcel, readInt24);
                            break;
                    }
                }
                uwh.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, uz6Var, j5, arrayList2, uheVar, str51, arrayList3, arrayList4, str52, r8fVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new c53[i];
            case 1:
                return new p69[i];
            case 2:
                return new q69[i];
            case 3:
                return new vbg[i];
            case 4:
                return new bcg[i];
            case 5:
                return new ql9[i];
            case 6:
                return new kcg[i];
            case 7:
                return new qcg[i];
            case 8:
                return new cpe[i];
            case 9:
                return new epe[i];
            case 10:
                return new d00[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new s84[i];
            case 13:
                return new e7g[i];
            case 14:
                return new yg0[i];
            case 15:
                return new h7g[i];
            case 16:
                return new l7g[i];
            case 17:
                return new mpg[i];
            case 18:
                return new sc4[i];
            case 19:
                return new ba[i];
            case 20:
                return new v6f[i];
            case 21:
                return new w6f[i];
            case 22:
                return new k8f[i];
            case 23:
                return new l8f[i];
            case 24:
                return new zeg[i];
            case 25:
                return new tgg[i];
            case 26:
                return new a96[i];
            case 27:
                return new yhg[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
