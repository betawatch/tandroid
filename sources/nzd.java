// default package

import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class nzd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ nzd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        float f = 0.0f;
        double d = 0.0d;
        long j = 0;
        int i = 0;
        LatLng latLng = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        ArrayList arrayList = null;
        String str8 = null;
        PointF[] pointFArr = null;
        String str9 = null;
        switch (this.a) {
            case 0:
                int z = ucf.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        ucf.y(parcel, readInt);
                    } else {
                        i = ucf.u(parcel, readInt);
                    }
                }
                ucf.m(parcel, z);
                return new hzd(i);
            case 1:
                int z2 = ucf.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = ucf.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = ucf.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = ucf.n(parcel, readInt2);
                    } else if (c != 5) {
                        ucf.y(parcel, readInt2);
                    } else {
                        z4 = ucf.n(parcel, readInt2);
                    }
                }
                ucf.m(parcel, z2);
                return new s07(j2, j3, z3, z4);
            case 2:
                int z5 = ucf.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) ucf.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = ucf.q(parcel, readInt3);
                            break;
                        case 4:
                            f = ucf.r(parcel, readInt3);
                            break;
                        case 5:
                            i = ucf.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = ucf.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = ucf.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = ucf.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = ucf.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = ucf.l(parcel, readInt3, ac8.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt3);
                            break;
                    }
                }
                ucf.m(parcel, z5);
                jk2 jk2Var = new jk2();
                jk2Var.a = latLng;
                jk2Var.b = d;
                jk2Var.c = f;
                jk2Var.d = i;
                jk2Var.e = i2;
                jk2Var.f = f2;
                jk2Var.h = z6;
                jk2Var.n = z7;
                jk2Var.r = arrayList2;
                return jk2Var;
            case 3:
                int z8 = ucf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = ucf.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = ucf.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        ucf.y(parcel, readInt4);
                    } else {
                        i = ucf.u(parcel, readInt4);
                    }
                }
                ucf.m(parcel, z8);
                return new ll5(i, str9, bArr);
            case 4:
                int z9 = ucf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) ucf.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        ucf.y(parcel, readInt5);
                    } else {
                        i = ucf.u(parcel, readInt5);
                    }
                }
                ucf.m(parcel, z9);
                return new znd(pointFArr, i);
            case 5:
                int z10 = ucf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                n4c n4cVar = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    String str19 = str12;
                    switch ((char) readInt6) {
                        case 2:
                            str8 = ucf.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = ucf.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = ucf.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = ucf.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = ucf.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = ucf.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = ucf.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = ucf.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = ucf.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = ucf.l(parcel, readInt6, i7d.CREATOR);
                            break;
                        case '\f':
                            n4cVar = (n4c) ucf.g(parcel, readInt6, n4c.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = ucf.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = ucf.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = ucf.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = ucf.l(parcel, readInt6, b66.CREATOR);
                            break;
                        case 17:
                            z11 = ucf.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = ucf.l(parcel, readInt6, snc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = ucf.l(parcel, readInt6, zxb.CREATOR);
                            break;
                        case 20:
                            arrayList9 = ucf.l(parcel, readInt6, snc.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                ucf.m(parcel, z10);
                CommonWalletObject commonWalletObject = new CommonWalletObject();
                commonWalletObject.a = str8;
                commonWalletObject.b = str13;
                commonWalletObject.c = str14;
                commonWalletObject.d = str15;
                commonWalletObject.e = str16;
                commonWalletObject.f = str17;
                commonWalletObject.h = str11;
                commonWalletObject.n = str10;
                commonWalletObject.r = i;
                commonWalletObject.s = arrayList3;
                commonWalletObject.w = n4cVar;
                commonWalletObject.x = arrayList4;
                commonWalletObject.y = str12;
                commonWalletObject.E = str18;
                commonWalletObject.F = arrayList6;
                commonWalletObject.G = z11;
                commonWalletObject.H = arrayList7;
                commonWalletObject.I = arrayList8;
                commonWalletObject.J = arrayList9;
                return commonWalletObject;
            case 6:
                int z12 = ucf.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = ucf.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = ucf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = ucf.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        ucf.y(parcel, readInt7);
                    } else {
                        z13 = ucf.n(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z12);
                return new ls2(i, i3, i4, z13);
            case 7:
                int z14 = ucf.z(parcel);
                jqc jqcVar = null;
                aie aieVar = null;
                i60 i60Var = null;
                nve nveVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        jqcVar = (jqc) ucf.g(parcel, readInt8, jqc.CREATOR);
                    } else if (c5 == 2) {
                        aieVar = (aie) ucf.g(parcel, readInt8, aie.CREATOR);
                    } else if (c5 == 3) {
                        i60Var = (i60) ucf.g(parcel, readInt8, i60.CREATOR);
                    } else if (c5 == 4) {
                        nveVar = (nve) ucf.g(parcel, readInt8, nve.CREATOR);
                    } else if (c5 != 5) {
                        ucf.y(parcel, readInt8);
                    } else {
                        str20 = ucf.h(parcel, readInt8);
                    }
                }
                ucf.m(parcel, z14);
                return new h60(jqcVar, aieVar, i60Var, nveVar, str20);
            case 8:
                int z15 = ucf.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = ucf.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = ucf.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = ucf.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = ucf.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        ucf.y(parcel, readInt9);
                    } else {
                        j6 = ucf.w(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = ucf.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                n17 n17Var = null;
                Boolean bool = null;
                long[] jArr = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 2:
                            mediaInfo = (MediaInfo) ucf.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            n17Var = (n17) ucf.g(parcel, readInt10, n17.CREATOR);
                            break;
                        case 4:
                            bool = ucf.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = ucf.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = ucf.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = ucf.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = ucf.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = ucf.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = ucf.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = ucf.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = ucf.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = ucf.w(parcel, readInt10);
                            break;
                        default:
                            ucf.y(parcel, readInt10);
                            break;
                    }
                }
                ucf.m(parcel, z16);
                Pattern pattern = af1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new u07(mediaInfo, n17Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new u07(mediaInfo, n17Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = ucf.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        ucf.y(parcel, readInt11);
                    } else {
                        i = ucf.u(parcel, readInt11);
                    }
                }
                ucf.m(parcel, z17);
                return new i1e(i);
            case 11:
                int z18 = ucf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = ucf.l(parcel, readInt12, wbd.CREATOR);
                    } else if (c7 == 3) {
                        bundle = ucf.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        ucf.y(parcel, readInt12);
                    } else {
                        i = ucf.u(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z18);
                return new w07(arrayList, bundle, i);
            case 12:
                int z19 = ucf.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = ucf.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = ucf.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = ucf.l(parcel, readInt13, w07.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = ucf.l(parcel, readInt13, wbd.CREATOR);
                    } else if (c8 != 6) {
                        ucf.y(parcel, readInt13);
                    } else {
                        d = ucf.q(parcel, readInt13);
                    }
                }
                ucf.m(parcel, z19);
                m17 m17Var = new m17();
                m17Var.a = i;
                m17Var.b = str7;
                m17Var.c = arrayList10;
                m17Var.d = arrayList11;
                m17Var.e = d;
                return m17Var;
            case 13:
                int z20 = ucf.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = ucf.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = ucf.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = ucf.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = ucf.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        ucf.y(parcel, readInt14);
                    } else {
                        z24 = ucf.n(parcel, readInt14);
                    }
                }
                ucf.m(parcel, z20);
                return new x1e(i5, z21, z22, z23, z24);
            case 14:
                int z25 = ucf.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                m17 m17Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = ucf.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = ucf.h(parcel, readInt15);
                            break;
                        case 4:
                            i = ucf.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = ucf.h(parcel, readInt15);
                            break;
                        case 6:
                            m17Var2 = (m17) ucf.g(parcel, readInt15, m17.CREATOR);
                            break;
                        case 7:
                            i6 = ucf.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = ucf.l(parcel, readInt15, o17.CREATOR);
                            break;
                        case '\t':
                            i7 = ucf.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = ucf.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = ucf.n(parcel, readInt15);
                            break;
                        default:
                            ucf.y(parcel, readInt15);
                            break;
                    }
                }
                ucf.m(parcel, z25);
                n17 n17Var2 = new n17();
                n17Var2.a = str6;
                n17Var2.b = str28;
                n17Var2.c = i;
                n17Var2.d = str29;
                n17Var2.e = m17Var2;
                n17Var2.f = i6;
                n17Var2.h = arrayList12;
                n17Var2.n = i7;
                n17Var2.r = j;
                n17Var2.s = z26;
                return n17Var2;
            case 15:
                int z27 = ucf.z(parcel);
                double d3 = 0.0d;
                double d4 = 0.0d;
                double d5 = 0.0d;
                int i8 = 0;
                boolean z28 = false;
                MediaInfo mediaInfo2 = null;
                long[] jArr2 = null;
                String str30 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            mediaInfo2 = (MediaInfo) ucf.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = ucf.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = ucf.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = ucf.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = ucf.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = ucf.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = ucf.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = ucf.h(parcel, readInt16);
                            break;
                        default:
                            ucf.y(parcel, readInt16);
                            break;
                    }
                }
                ucf.m(parcel, z27);
                return new o17(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = ucf.z(parcel);
                double d6 = 0.0d;
                double d7 = 0.0d;
                long j9 = 0;
                long j10 = 0;
                long j11 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                boolean z30 = false;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z31 = false;
                MediaInfo mediaInfo3 = null;
                long[] jArr3 = null;
                String str31 = null;
                ArrayList arrayList13 = null;
                ea eaVar = null;
                tsc tscVar = null;
                s07 s07Var = null;
                n17 n17Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) ucf.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = ucf.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = ucf.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = ucf.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = ucf.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = ucf.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = ucf.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = ucf.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = ucf.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = ucf.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = ucf.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = ucf.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = ucf.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = ucf.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = ucf.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = ucf.l(parcel, readInt17, o17.CREATOR);
                            break;
                        case 18:
                            z31 = ucf.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) ucf.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            tscVar = (tsc) ucf.g(parcel, readInt17, tsc.CREATOR);
                            break;
                        case 21:
                            s07Var = (s07) ucf.g(parcel, readInt17, s07.CREATOR);
                            break;
                        case 22:
                            n17Var3 = (n17) ucf.g(parcel, readInt17, n17.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt17);
                            break;
                    }
                }
                ucf.m(parcel, z29);
                return new t77(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, tscVar, s07Var, n17Var3);
            case 17:
                int z32 = ucf.z(parcel);
                long j12 = 0;
                int i15 = 0;
                int i16 = 0;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                ArrayList arrayList14 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            j12 = ucf.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = ucf.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = ucf.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = ucf.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = ucf.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = ucf.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = ucf.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = ucf.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = ucf.h(parcel, readInt18);
                            break;
                        default:
                            ucf.y(parcel, readInt18);
                            break;
                    }
                }
                ucf.m(parcel, z32);
                Pattern pattern2 = af1.a;
                if (str32 != null) {
                    try {
                        jSONObject2 = new JSONObject(str32);
                    } catch (JSONException unused2) {
                    }
                    return new MediaTrack(j12, i15, str33, str34, str35, str36, i16, arrayList14, jSONObject2);
                }
                jSONObject2 = null;
                return new MediaTrack(j12, i15, str33, str34, str35, str36, i16, arrayList14, jSONObject2);
            case 18:
                int z33 = ucf.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = ucf.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = ucf.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        ucf.y(parcel, readInt19);
                    } else {
                        j13 = ucf.w(parcel, readInt19);
                    }
                }
                ucf.m(parcel, z33);
                return new yzd(j13, j14, z34);
            case 19:
                int z35 = ucf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        ucf.y(parcel, readInt20);
                    } else {
                        str5 = ucf.h(parcel, readInt20);
                    }
                }
                ucf.m(parcel, z35);
                j84 j84Var = new j84();
                j84Var.a = str5;
                return j84Var;
            case 20:
                int z36 = ucf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                boolean z37 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            i = ucf.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = ucf.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = ucf.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = ucf.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = ucf.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = ucf.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = ucf.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = ucf.h(parcel, readInt21);
                            break;
                        default:
                            ucf.y(parcel, readInt21);
                            break;
                    }
                }
                ucf.m(parcel, z36);
                xf0 xf0Var = new xf0();
                xf0Var.a = i;
                xf0Var.b = i17;
                xf0Var.c = i18;
                xf0Var.d = i19;
                xf0Var.e = i20;
                xf0Var.f = i21;
                xf0Var.h = z37;
                xf0Var.n = str4;
                return xf0Var;
            case 21:
                int z38 = ucf.z(parcel);
                float f3 = Float.MAX_VALUE;
                float f4 = Float.MAX_VALUE;
                float f5 = Float.MAX_VALUE;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = -1.0f;
                int i22 = 0;
                int i23 = 0;
                LandmarkParcel[] landmarkParcelArr = null;
                znd[] zndVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = ucf.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = ucf.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = ucf.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = ucf.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = ucf.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = ucf.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = ucf.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = ucf.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) ucf.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = ucf.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = ucf.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = ucf.r(parcel, readInt22);
                            break;
                        case '\r':
                            zndVarArr = (znd[]) ucf.k(parcel, readInt22, znd.CREATOR);
                            break;
                        case 14:
                            f5 = ucf.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = ucf.r(parcel, readInt22);
                            break;
                        default:
                            ucf.y(parcel, readInt22);
                            break;
                    }
                }
                ucf.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, zndVarArr, f13);
            case 22:
                int z39 = ucf.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = ucf.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        ucf.y(parcel, readInt23);
                    } else {
                        str37 = ucf.h(parcel, readInt23);
                    }
                }
                ucf.m(parcel, z39);
                a66 a66Var = new a66();
                a66Var.a = str3;
                a66Var.b = str37;
                return a66Var;
            case 23:
                int z40 = ucf.z(parcel);
                int i24 = 0;
                int i25 = 0;
                boolean z41 = false;
                boolean z42 = false;
                boolean z43 = false;
                int i26 = 0;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                ArrayList arrayList15 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str38 = ucf.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = ucf.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = ucf.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = ucf.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = ucf.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = ucf.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = ucf.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = ucf.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = ucf.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = ucf.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = ucf.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = ucf.j(parcel, readInt24);
                            break;
                        default:
                            ucf.y(parcel, readInt24);
                            break;
                    }
                }
                ucf.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = ucf.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                qud qudVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = ucf.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = ucf.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = ucf.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = ucf.h(parcel, readInt25);
                            break;
                        case 5:
                            qudVar = (qud) ucf.g(parcel, readInt25, qud.CREATOR);
                            break;
                        case 6:
                            str47 = ucf.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = ucf.a(parcel, readInt25);
                            break;
                        default:
                            ucf.y(parcel, readInt25);
                            break;
                    }
                }
                ucf.m(parcel, z44);
                return new l0e(str43, str44, str45, str46, qudVar, str47, bundle2);
            case 25:
                int z45 = ucf.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = ucf.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        ucf.y(parcel, readInt26);
                    } else {
                        str2 = ucf.h(parcel, readInt26);
                    }
                }
                ucf.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = ucf.z(parcel);
                oe4 oe4Var = null;
                awf awfVar = null;
                uoc uocVar = null;
                y0g y0gVar = null;
                sod sodVar = null;
                epd epdVar = null;
                jyf jyfVar = null;
                xpd xpdVar = null;
                n75 n75Var = null;
                brd brdVar = null;
                ntd ntdVar = null;
                iqd iqdVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            oe4Var = (oe4) ucf.g(parcel, readInt27, oe4.CREATOR);
                            break;
                        case 3:
                            awfVar = (awf) ucf.g(parcel, readInt27, awf.CREATOR);
                            break;
                        case 4:
                            uocVar = (uoc) ucf.g(parcel, readInt27, uoc.CREATOR);
                            break;
                        case 5:
                            y0gVar = (y0g) ucf.g(parcel, readInt27, y0g.CREATOR);
                            break;
                        case 6:
                            sodVar = (sod) ucf.g(parcel, readInt27, sod.CREATOR);
                            break;
                        case 7:
                            epdVar = (epd) ucf.g(parcel, readInt27, epd.CREATOR);
                            break;
                        case '\b':
                            jyfVar = (jyf) ucf.g(parcel, readInt27, jyf.CREATOR);
                            break;
                        case '\t':
                            xpdVar = (xpd) ucf.g(parcel, readInt27, xpd.CREATOR);
                            break;
                        case '\n':
                            n75Var = (n75) ucf.g(parcel, readInt27, n75.CREATOR);
                            break;
                        case 11:
                            brdVar = (brd) ucf.g(parcel, readInt27, brd.CREATOR);
                            break;
                        case '\f':
                            ntdVar = (ntd) ucf.g(parcel, readInt27, ntd.CREATOR);
                            break;
                        case '\r':
                            iqdVar = (iqd) ucf.g(parcel, readInt27, iqd.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt27);
                            break;
                    }
                }
                ucf.m(parcel, z46);
                return new g60(oe4Var, awfVar, uocVar, y0gVar, sodVar, epdVar, jyfVar, xpdVar, n75Var, brdVar, ntdVar, iqdVar);
            case 27:
                int z47 = ucf.z(parcel);
                String str48 = null;
                String str49 = null;
                ArrayList arrayList16 = null;
                String str50 = null;
                Uri uri = null;
                String str51 = null;
                String str52 = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 2:
                            str48 = ucf.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = ucf.h(parcel, readInt28);
                            break;
                        case 4:
                            ucf.l(parcel, readInt28, wbd.CREATOR);
                            break;
                        case 5:
                            arrayList16 = ucf.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = ucf.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) ucf.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = ucf.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = ucf.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = ucf.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = ucf.o(parcel, readInt28);
                            break;
                        default:
                            ucf.y(parcel, readInt28);
                            break;
                    }
                }
                ucf.m(parcel, z47);
                return new vs(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = ucf.z(parcel);
                long j15 = Long.MAX_VALUE;
                boolean z49 = false;
                boolean z50 = false;
                boolean z51 = false;
                boolean z52 = false;
                LocationRequest locationRequest = null;
                ArrayList arrayList17 = null;
                String str53 = null;
                String str54 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt29 = parcel.readInt();
                    char c13 = (char) readInt29;
                    if (c13 == 1) {
                        locationRequest = (LocationRequest) ucf.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = ucf.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = ucf.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = ucf.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = ucf.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = ucf.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = ucf.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = ucf.w(parcel, readInt29);
                                break;
                            default:
                                ucf.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = ucf.l(parcel, readInt29, pl2.CREATOR);
                    }
                }
                ucf.m(parcel, z48);
                return new n7e(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = ucf.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = ucf.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        ucf.y(parcel, readInt30);
                    } else {
                        str55 = ucf.h(parcel, readInt30);
                    }
                }
                ucf.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hzd[i];
            case 1:
                return new s07[i];
            case 2:
                return new jk2[i];
            case 3:
                return new ll5[i];
            case 4:
                return new znd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ls2[i];
            case 7:
                return new h60[i];
            case 8:
                return new ea[i];
            case 9:
                return new u07[i];
            case 10:
                return new i1e[i];
            case 11:
                return new w07[i];
            case 12:
                return new m17[i];
            case 13:
                return new x1e[i];
            case 14:
                return new n17[i];
            case 15:
                return new o17[i];
            case 16:
                return new t77[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new yzd[i];
            case 19:
                return new j84[i];
            case 20:
                return new xf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new a66[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new l0e[i];
            case 25:
                return new Scope[i];
            case 26:
                return new g60[i];
            case 27:
                return new vs[i];
            case 28:
                return new n7e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
