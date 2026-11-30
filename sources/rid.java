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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rid implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rid(byte b) {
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
        und undVar = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        uid uidVar = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = t2f.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = t2f.h(parcel, readInt);
                    } else if (c != 2) {
                        t2f.y(parcel, readInt);
                    } else {
                        str13 = t2f.h(parcel, readInt);
                    }
                }
                t2f.m(parcel, z5);
                return new q33(str, str13);
            case 1:
                try {
                    return q19.a(parcel.readString());
                } catch (p19 e) {
                    llb.h(e);
                    return null;
                }
            case 2:
                int z6 = t2f.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = t2f.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = t2f.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = t2f.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        t2f.y(parcel, readInt2);
                    } else {
                        str16 = t2f.h(parcel, readInt2);
                    }
                }
                t2f.m(parcel, z6);
                return new r19(str14, bArr, str15, str16);
            case 3:
                int z7 = t2f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = t2f.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = t2f.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        t2f.y(parcel, readInt3);
                    } else {
                        f3 = t2f.r(parcel, readInt3);
                    }
                }
                t2f.m(parcel, z7);
                return new uid(f, f2, f3);
            case 4:
                int z8 = t2f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = t2f.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        t2f.y(parcel, readInt4);
                    } else {
                        bundle = t2f.a(parcel, readInt4);
                    }
                }
                t2f.m(parcel, z8);
                ajd ajdVar = new ajd();
                ajdVar.a = str12;
                ajdVar.b = bundle;
                return ajdVar;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return gh9.a(readString);
                } catch (fh9 e2) {
                    llb.h(e2);
                    return null;
                }
            case 6:
                int z9 = t2f.z(parcel);
                uid uidVar2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        uidVar = (uid) t2f.g(parcel, readInt5, uid.CREATOR);
                    } else if (c5 != 3) {
                        t2f.y(parcel, readInt5);
                    } else {
                        uidVar2 = (uid) t2f.g(parcel, readInt5, uid.CREATOR);
                    }
                }
                t2f.m(parcel, z9);
                return new jjd(uidVar, uidVar2);
            case 7:
                int z10 = t2f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        t2f.y(parcel, readInt6);
                    } else {
                        str11 = t2f.h(parcel, readInt6);
                    }
                }
                t2f.m(parcel, z10);
                return new pjd(str11);
            case 8:
                try {
                    return wxb.a(parcel.readString());
                } catch (xxb e3) {
                    llb.h(e3);
                    return null;
                }
            case 9:
                int z11 = t2f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = t2f.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        t2f.y(parcel, readInt7);
                    } else {
                        str17 = t2f.h(parcel, readInt7);
                    }
                }
                t2f.m(parcel, z11);
                return new yxb(str10, str17);
            case 10:
                try {
                    return dy.a(parcel.readString());
                } catch (cy e4) {
                    llb.h(e4);
                    return null;
                }
            case 11:
                int z12 = t2f.z(parcel);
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
                            str9 = t2f.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = t2f.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = t2f.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = t2f.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = t2f.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = t2f.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = t2f.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = t2f.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = t2f.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = t2f.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = t2f.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = t2f.h(parcel, readInt8);
                            break;
                        case 14:
                            z = t2f.n(parcel, readInt8);
                            continue;
                        case 15:
                            str29 = t2f.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = t2f.h(parcel, readInt8);
                            break;
                        default:
                            t2f.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                t2f.m(parcel, z12);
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
                int z14 = t2f.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = t2f.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        t2f.y(parcel, readInt9);
                    } else {
                        str31 = t2f.h(parcel, readInt9);
                    }
                }
                t2f.m(parcel, z14);
                x54 x54Var = new x54();
                x54Var.a = str8;
                x54Var.b = str31;
                return x54Var;
            case 13:
                int z15 = t2f.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        t2f.y(parcel, readInt10);
                    } else {
                        str7 = t2f.h(parcel, readInt10);
                    }
                }
                t2f.m(parcel, z15);
                return new aed(str7);
            case 14:
                int z16 = t2f.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                se0 se0Var = null;
                ve0 ve0Var = null;
                we0 we0Var = null;
                ye0 ye0Var = null;
                xe0 xe0Var = null;
                te0 te0Var = null;
                byte[] bArr2 = null;
                qe0 qe0Var = null;
                pe0 pe0Var = null;
                re0 re0Var = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    te0 te0Var2 = te0Var;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = t2f.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = t2f.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = t2f.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = t2f.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) t2f.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            se0Var = (se0) t2f.g(parcel, readInt11, se0.CREATOR);
                            break;
                        case '\b':
                            ve0Var = (ve0) t2f.g(parcel, readInt11, ve0.CREATOR);
                            break;
                        case '\t':
                            we0Var = (we0) t2f.g(parcel, readInt11, we0.CREATOR);
                            break;
                        case '\n':
                            ye0Var = (ye0) t2f.g(parcel, readInt11, ye0.CREATOR);
                            break;
                        case 11:
                            xe0Var = (xe0) t2f.g(parcel, readInt11, xe0.CREATOR);
                            break;
                        case '\f':
                            te0Var = (te0) t2f.g(parcel, readInt11, te0.CREATOR);
                            continue;
                        case '\r':
                            pe0Var = (pe0) t2f.g(parcel, readInt11, pe0.CREATOR);
                            break;
                        case 14:
                            qe0Var = (qe0) t2f.g(parcel, readInt11, qe0.CREATOR);
                            break;
                        case 15:
                            re0Var = (re0) t2f.g(parcel, readInt11, re0.CREATOR);
                            break;
                        case 16:
                            bArr2 = t2f.b(parcel, readInt11);
                            break;
                        case 17:
                            z17 = t2f.n(parcel, readInt11);
                            break;
                        default:
                            t2f.y(parcel, readInt11);
                            break;
                    }
                    te0Var = te0Var2;
                }
                t2f.m(parcel, z16);
                ze0 ze0Var = new ze0();
                ze0Var.a = i4;
                ze0Var.b = str6;
                ze0Var.F = bArr2;
                ze0Var.c = str32;
                ze0Var.d = i5;
                ze0Var.e = pointArr;
                ze0Var.G = z17;
                ze0Var.f = se0Var;
                ze0Var.h = ve0Var;
                ze0Var.n = we0Var;
                ze0Var.r = ye0Var;
                ze0Var.s = xe0Var;
                ze0Var.w = te0Var;
                ze0Var.x = pe0Var;
                ze0Var.y = qe0Var;
                ze0Var.E = re0Var;
                return ze0Var;
            case 15:
                int z18 = t2f.z(parcel);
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
                            str5 = t2f.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = t2f.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = t2f.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = t2f.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = t2f.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = t2f.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = t2f.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = t2f.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = t2f.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = t2f.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = t2f.h(parcel, readInt12);
                            break;
                        default:
                            t2f.y(parcel, readInt12);
                            break;
                    }
                }
                t2f.m(parcel, z18);
                ded dedVar = new ded();
                dedVar.a = str5;
                dedVar.b = str33;
                dedVar.c = str34;
                dedVar.d = str35;
                dedVar.e = str36;
                dedVar.f = str37;
                dedVar.h = str38;
                dedVar.n = str39;
                dedVar.r = str40;
                dedVar.s = z4;
                dedVar.w = str41;
                return dedVar;
            case 16:
                int z19 = t2f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        t2f.y(parcel, readInt13);
                    } else {
                        str4 = t2f.h(parcel, readInt13);
                    }
                }
                t2f.m(parcel, z19);
                return new ied(str4);
            case 17:
                return new owd(parcel.readStrongBinder());
            case 18:
                int z20 = t2f.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = t2f.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = t2f.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = t2f.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        t2f.y(parcel, readInt14);
                    } else {
                        z21 = t2f.n(parcel, readInt14);
                    }
                }
                t2f.m(parcel, z20);
                return new l94(str42, i6, j, z21);
            case 19:
                int z22 = t2f.z(parcel);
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
                            j2 = t2f.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = t2f.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = t2f.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = t2f.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = t2f.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = t2f.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = t2f.n(parcel, readInt15);
                            break;
                        default:
                            t2f.y(parcel, readInt15);
                            break;
                    }
                }
                t2f.m(parcel, z22);
                return new aa(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = t2f.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        t2f.y(parcel, readInt16);
                    } else {
                        z3 = t2f.n(parcel, readInt16);
                    }
                }
                t2f.m(parcel, z26);
                return new rfc(z3);
            case 21:
                try {
                    return sfc.a(parcel.readString());
                } catch (mld e5) {
                    llb.h(e5);
                    return null;
                }
            case 22:
                int z27 = t2f.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        t2f.y(parcel, readInt17);
                    } else {
                        arrayList = t2f.l(parcel, readInt17, vgc.CREATOR);
                    }
                }
                t2f.m(parcel, z27);
                return new ugc(arrayList);
            case 23:
                int z28 = t2f.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = t2f.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        t2f.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        t2f.y(parcel, readInt18);
                    } else {
                        t2f.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                t2f.m(parcel, z28);
                return new vgc(i3, s, s2);
            case 24:
                int z29 = t2f.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        undVar = (und) t2f.g(parcel, readInt19, und.CREATOR);
                    } else if (c10 == 3) {
                        i2 = t2f.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = t2f.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        t2f.y(parcel, readInt19);
                    } else {
                        i8 = t2f.u(parcel, readInt19);
                    }
                }
                t2f.m(parcel, z29);
                return new bmd(undVar, i2, i7, i8);
            case 25:
                int z30 = t2f.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = t2f.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = t2f.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        t2f.y(parcel, readInt20);
                    } else {
                        str45 = t2f.h(parcel, readInt20);
                    }
                }
                t2f.m(parcel, z30);
                return new und(str3, str44, str45);
            case 26:
                int z31 = t2f.z(parcel);
                boolean z32 = false;
                q33 q33Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = t2f.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = t2f.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = t2f.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        t2f.y(parcel, readInt21);
                    } else {
                        q33Var = (q33) t2f.g(parcel, readInt21, q33.CREATOR);
                    }
                }
                t2f.m(parcel, z31);
                return new k46(z2, str2, z32, q33Var);
            case 27:
                int z33 = t2f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        t2f.y(parcel, readInt22);
                    } else {
                        i = t2f.u(parcel, readInt22);
                    }
                }
                t2f.m(parcel, z33);
                return new yod(i);
            case 28:
                int z34 = t2f.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = t2f.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = t2f.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = t2f.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = t2f.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        t2f.y(parcel, readInt23);
                    } else {
                        str46 = t2f.h(parcel, readInt23);
                    }
                }
                t2f.m(parcel, z34);
                Pattern pattern = sd1.a;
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
                int z35 = t2f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                sv6 sv6Var = null;
                ArrayList arrayList2 = null;
                rqb rqbVar = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                bhc bhcVar = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = t2f.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = t2f.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = t2f.h(parcel, readInt24);
                            break;
                        case 5:
                            sv6Var = (sv6) t2f.g(parcel, readInt24, sv6.CREATOR);
                            break;
                        case 6:
                            j5 = t2f.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = t2f.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            rqbVar = (rqb) t2f.g(parcel, readInt24, rqb.CREATOR);
                            break;
                        case '\t':
                            str51 = t2f.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = t2f.l(parcel, readInt24, aa.CREATOR);
                            break;
                        case 11:
                            arrayList4 = t2f.l(parcel, readInt24, z9.CREATOR);
                            break;
                        case '\f':
                            str52 = t2f.h(parcel, readInt24);
                            break;
                        case '\r':
                            bhcVar = (bhc) t2f.g(parcel, readInt24, bhc.CREATOR);
                            break;
                        case 14:
                            j6 = t2f.w(parcel, readInt24);
                            break;
                        case 15:
                            str53 = t2f.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = t2f.h(parcel, readInt24);
                            break;
                        case 17:
                            str55 = t2f.h(parcel, readInt24);
                            break;
                        case 18:
                            str56 = t2f.h(parcel, readInt24);
                            break;
                        default:
                            t2f.y(parcel, readInt24);
                            break;
                    }
                }
                t2f.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, sv6Var, j5, arrayList2, rqbVar, str51, arrayList3, arrayList4, str52, bhcVar, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new q33[i];
            case 1:
                return new q19[i];
            case 2:
                return new r19[i];
            case 3:
                return new uid[i];
            case 4:
                return new ajd[i];
            case 5:
                return new gh9[i];
            case 6:
                return new jjd[i];
            case 7:
                return new pjd[i];
            case 8:
                return new wxb[i];
            case 9:
                return new yxb[i];
            case 10:
                return new dy[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new x54[i];
            case 13:
                return new aed[i];
            case 14:
                return new ze0[i];
            case 15:
                return new ded[i];
            case 16:
                return new ied[i];
            case 17:
                return new owd[i];
            case 18:
                return new l94[i];
            case 19:
                return new aa[i];
            case 20:
                return new rfc[i];
            case 21:
                return new sfc[i];
            case 22:
                return new ugc[i];
            case 23:
                return new vgc[i];
            case 24:
                return new bmd[i];
            case 25:
                return new und[i];
            case 26:
                return new k46[i];
            case 27:
                return new yod[i];
            case 28:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
