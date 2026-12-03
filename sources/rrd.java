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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rrd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rrd(byte b) {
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
                int z = u4f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        u4f.y(parcel, readInt);
                    } else {
                        i = u4f.u(parcel, readInt);
                    }
                }
                u4f.m(parcel, z);
                return new lrd(i);
            case 1:
                int z2 = u4f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = u4f.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = u4f.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = u4f.n(parcel, readInt2);
                    } else if (c != 5) {
                        u4f.y(parcel, readInt2);
                    } else {
                        z4 = u4f.n(parcel, readInt2);
                    }
                }
                u4f.m(parcel, z2);
                return new ex6(j2, j3, z3, z4);
            case 2:
                int z5 = u4f.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) u4f.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = u4f.q(parcel, readInt3);
                            break;
                        case 4:
                            f = u4f.r(parcel, readInt3);
                            break;
                        case 5:
                            i = u4f.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = u4f.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = u4f.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = u4f.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = u4f.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = u4f.l(parcel, readInt3, r68.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt3);
                            break;
                    }
                }
                u4f.m(parcel, z5);
                oj2 oj2Var = new oj2();
                oj2Var.a = latLng;
                oj2Var.b = d;
                oj2Var.c = f;
                oj2Var.d = i;
                oj2Var.e = i2;
                oj2Var.f = f2;
                oj2Var.h = z6;
                oj2Var.n = z7;
                oj2Var.r = arrayList2;
                return oj2Var;
            case 3:
                int z8 = u4f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = u4f.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = u4f.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        u4f.y(parcel, readInt4);
                    } else {
                        i = u4f.u(parcel, readInt4);
                    }
                }
                u4f.m(parcel, z8);
                return new hi5(i, str9, bArr);
            case 4:
                int z9 = u4f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) u4f.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        u4f.y(parcel, readInt5);
                    } else {
                        i = u4f.u(parcel, readInt5);
                    }
                }
                u4f.m(parcel, z9);
                return new egd(pointFArr, i);
            case 5:
                int z10 = u4f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                lxb lxbVar = null;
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
                            str8 = u4f.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = u4f.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = u4f.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = u4f.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = u4f.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = u4f.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = u4f.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = u4f.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = u4f.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = u4f.l(parcel, readInt6, nzc.CREATOR);
                            break;
                        case '\f':
                            lxbVar = (lxb) u4f.g(parcel, readInt6, lxb.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = u4f.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = u4f.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = u4f.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = u4f.l(parcel, readInt6, v26.CREATOR);
                            break;
                        case 17:
                            z11 = u4f.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = u4f.l(parcel, readInt6, qgc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = u4f.l(parcel, readInt6, irb.CREATOR);
                            break;
                        case 20:
                            arrayList9 = u4f.l(parcel, readInt6, qgc.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                u4f.m(parcel, z10);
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
                commonWalletObject.w = lxbVar;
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
                int z12 = u4f.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = u4f.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = u4f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = u4f.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        u4f.y(parcel, readInt7);
                    } else {
                        z13 = u4f.n(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z12);
                return new sr2(i, i3, i4, z13);
            case 7:
                int z14 = u4f.z(parcel);
                wic wicVar = null;
                eae eaeVar = null;
                w50 w50Var = null;
                sne sneVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        wicVar = (wic) u4f.g(parcel, readInt8, wic.CREATOR);
                    } else if (c5 == 2) {
                        eaeVar = (eae) u4f.g(parcel, readInt8, eae.CREATOR);
                    } else if (c5 == 3) {
                        w50Var = (w50) u4f.g(parcel, readInt8, w50.CREATOR);
                    } else if (c5 == 4) {
                        sneVar = (sne) u4f.g(parcel, readInt8, sne.CREATOR);
                    } else if (c5 != 5) {
                        u4f.y(parcel, readInt8);
                    } else {
                        str20 = u4f.h(parcel, readInt8);
                    }
                }
                u4f.m(parcel, z14);
                return new v50(wicVar, eaeVar, w50Var, sneVar, str20);
            case 8:
                int z15 = u4f.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = u4f.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = u4f.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = u4f.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = u4f.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        u4f.y(parcel, readInt9);
                    } else {
                        j6 = u4f.w(parcel, readInt9);
                    }
                }
                u4f.m(parcel, z15);
                return new ba(j4, j5, str21, str22, j6);
            case 9:
                int z16 = u4f.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                zx6 zx6Var = null;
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
                            mediaInfo = (MediaInfo) u4f.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            zx6Var = (zx6) u4f.g(parcel, readInt10, zx6.CREATOR);
                            break;
                        case 4:
                            bool = u4f.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = u4f.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = u4f.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = u4f.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = u4f.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = u4f.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = u4f.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = u4f.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = u4f.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = u4f.w(parcel, readInt10);
                            break;
                        default:
                            u4f.y(parcel, readInt10);
                            break;
                    }
                }
                u4f.m(parcel, z16);
                Pattern pattern = qe1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new gx6(mediaInfo, zx6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new gx6(mediaInfo, zx6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = u4f.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        u4f.y(parcel, readInt11);
                    } else {
                        i = u4f.u(parcel, readInt11);
                    }
                }
                u4f.m(parcel, z17);
                return new ltd(i);
            case 11:
                int z18 = u4f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = u4f.l(parcel, readInt12, b4d.CREATOR);
                    } else if (c7 == 3) {
                        bundle = u4f.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        u4f.y(parcel, readInt12);
                    } else {
                        i = u4f.u(parcel, readInt12);
                    }
                }
                u4f.m(parcel, z18);
                return new ix6(arrayList, bundle, i);
            case 12:
                int z19 = u4f.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = u4f.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = u4f.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = u4f.l(parcel, readInt13, ix6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = u4f.l(parcel, readInt13, b4d.CREATOR);
                    } else if (c8 != 6) {
                        u4f.y(parcel, readInt13);
                    } else {
                        d = u4f.q(parcel, readInt13);
                    }
                }
                u4f.m(parcel, z19);
                yx6 yx6Var = new yx6();
                yx6Var.a = i;
                yx6Var.b = str7;
                yx6Var.c = arrayList10;
                yx6Var.d = arrayList11;
                yx6Var.e = d;
                return yx6Var;
            case 13:
                int z20 = u4f.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = u4f.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = u4f.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = u4f.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = u4f.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        u4f.y(parcel, readInt14);
                    } else {
                        z24 = u4f.n(parcel, readInt14);
                    }
                }
                u4f.m(parcel, z20);
                return new aud(i5, z21, z22, z23, z24);
            case 14:
                int z25 = u4f.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                yx6 yx6Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = u4f.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = u4f.h(parcel, readInt15);
                            break;
                        case 4:
                            i = u4f.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = u4f.h(parcel, readInt15);
                            break;
                        case 6:
                            yx6Var2 = (yx6) u4f.g(parcel, readInt15, yx6.CREATOR);
                            break;
                        case 7:
                            i6 = u4f.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = u4f.l(parcel, readInt15, ay6.CREATOR);
                            break;
                        case '\t':
                            i7 = u4f.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = u4f.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = u4f.n(parcel, readInt15);
                            break;
                        default:
                            u4f.y(parcel, readInt15);
                            break;
                    }
                }
                u4f.m(parcel, z25);
                zx6 zx6Var2 = new zx6();
                zx6Var2.a = str6;
                zx6Var2.b = str28;
                zx6Var2.c = i;
                zx6Var2.d = str29;
                zx6Var2.e = yx6Var2;
                zx6Var2.f = i6;
                zx6Var2.h = arrayList12;
                zx6Var2.n = i7;
                zx6Var2.r = j;
                zx6Var2.s = z26;
                return zx6Var2;
            case 15:
                int z27 = u4f.z(parcel);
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
                            mediaInfo2 = (MediaInfo) u4f.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = u4f.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = u4f.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = u4f.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = u4f.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = u4f.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = u4f.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = u4f.h(parcel, readInt16);
                            break;
                        default:
                            u4f.y(parcel, readInt16);
                            break;
                    }
                }
                u4f.m(parcel, z27);
                return new ay6(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = u4f.z(parcel);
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
                ba baVar = null;
                clc clcVar = null;
                ex6 ex6Var = null;
                zx6 zx6Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) u4f.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = u4f.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = u4f.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = u4f.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = u4f.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = u4f.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = u4f.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = u4f.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = u4f.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = u4f.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = u4f.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = u4f.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = u4f.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = u4f.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = u4f.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = u4f.l(parcel, readInt17, ay6.CREATOR);
                            break;
                        case 18:
                            z31 = u4f.n(parcel, readInt17);
                            break;
                        case 19:
                            baVar = (ba) u4f.g(parcel, readInt17, ba.CREATOR);
                            break;
                        case 20:
                            clcVar = (clc) u4f.g(parcel, readInt17, clc.CREATOR);
                            break;
                        case 21:
                            ex6Var = (ex6) u4f.g(parcel, readInt17, ex6.CREATOR);
                            break;
                        case 22:
                            zx6Var3 = (zx6) u4f.g(parcel, readInt17, zx6.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt17);
                            break;
                    }
                }
                u4f.m(parcel, z29);
                return new f47(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, baVar, clcVar, ex6Var, zx6Var3);
            case 17:
                int z32 = u4f.z(parcel);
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
                            j12 = u4f.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = u4f.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = u4f.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = u4f.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = u4f.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = u4f.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = u4f.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = u4f.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = u4f.h(parcel, readInt18);
                            break;
                        default:
                            u4f.y(parcel, readInt18);
                            break;
                    }
                }
                u4f.m(parcel, z32);
                Pattern pattern2 = qe1.a;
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
                int z33 = u4f.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = u4f.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = u4f.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        u4f.y(parcel, readInt19);
                    } else {
                        j13 = u4f.w(parcel, readInt19);
                    }
                }
                u4f.m(parcel, z33);
                return new csd(j13, j14, z34);
            case 19:
                int z35 = u4f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        u4f.y(parcel, readInt20);
                    } else {
                        str5 = u4f.h(parcel, readInt20);
                    }
                }
                u4f.m(parcel, z35);
                o74 o74Var = new o74();
                o74Var.a = str5;
                return o74Var;
            case 20:
                int z36 = u4f.z(parcel);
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
                            i = u4f.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = u4f.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = u4f.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = u4f.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = u4f.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = u4f.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = u4f.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = u4f.h(parcel, readInt21);
                            break;
                        default:
                            u4f.y(parcel, readInt21);
                            break;
                    }
                }
                u4f.m(parcel, z36);
                lf0 lf0Var = new lf0();
                lf0Var.a = i;
                lf0Var.b = i17;
                lf0Var.c = i18;
                lf0Var.d = i19;
                lf0Var.e = i20;
                lf0Var.f = i21;
                lf0Var.h = z37;
                lf0Var.n = str4;
                return lf0Var;
            case 21:
                int z38 = u4f.z(parcel);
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
                egd[] egdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = u4f.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = u4f.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = u4f.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = u4f.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = u4f.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = u4f.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = u4f.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = u4f.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) u4f.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = u4f.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = u4f.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = u4f.r(parcel, readInt22);
                            break;
                        case '\r':
                            egdVarArr = (egd[]) u4f.k(parcel, readInt22, egd.CREATOR);
                            break;
                        case 14:
                            f5 = u4f.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = u4f.r(parcel, readInt22);
                            break;
                        default:
                            u4f.y(parcel, readInt22);
                            break;
                    }
                }
                u4f.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, egdVarArr, f13);
            case 22:
                int z39 = u4f.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = u4f.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        u4f.y(parcel, readInt23);
                    } else {
                        str37 = u4f.h(parcel, readInt23);
                    }
                }
                u4f.m(parcel, z39);
                u26 u26Var = new u26();
                u26Var.a = str3;
                u26Var.b = str37;
                return u26Var;
            case 23:
                int z40 = u4f.z(parcel);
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
                            str38 = u4f.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = u4f.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = u4f.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = u4f.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = u4f.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = u4f.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = u4f.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = u4f.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = u4f.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = u4f.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = u4f.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = u4f.j(parcel, readInt24);
                            break;
                        default:
                            u4f.y(parcel, readInt24);
                            break;
                    }
                }
                u4f.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = u4f.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                vmd vmdVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = u4f.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = u4f.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = u4f.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = u4f.h(parcel, readInt25);
                            break;
                        case 5:
                            vmdVar = (vmd) u4f.g(parcel, readInt25, vmd.CREATOR);
                            break;
                        case 6:
                            str47 = u4f.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = u4f.a(parcel, readInt25);
                            break;
                        default:
                            u4f.y(parcel, readInt25);
                            break;
                    }
                }
                u4f.m(parcel, z44);
                return new osd(str43, str44, str45, str46, vmdVar, str47, bundle2);
            case 25:
                int z45 = u4f.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = u4f.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        u4f.y(parcel, readInt26);
                    } else {
                        str2 = u4f.h(parcel, readInt26);
                    }
                }
                u4f.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = u4f.z(parcel);
                jd4 jd4Var = null;
                fof fofVar = null;
                thc thcVar = null;
                dtf dtfVar = null;
                xgd xgdVar = null;
                jhd jhdVar = null;
                oqf oqfVar = null;
                cid cidVar = null;
                q45 q45Var = null;
                gjd gjdVar = null;
                sld sldVar = null;
                nid nidVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            jd4Var = (jd4) u4f.g(parcel, readInt27, jd4.CREATOR);
                            break;
                        case 3:
                            fofVar = (fof) u4f.g(parcel, readInt27, fof.CREATOR);
                            break;
                        case 4:
                            thcVar = (thc) u4f.g(parcel, readInt27, thc.CREATOR);
                            break;
                        case 5:
                            dtfVar = (dtf) u4f.g(parcel, readInt27, dtf.CREATOR);
                            break;
                        case 6:
                            xgdVar = (xgd) u4f.g(parcel, readInt27, xgd.CREATOR);
                            break;
                        case 7:
                            jhdVar = (jhd) u4f.g(parcel, readInt27, jhd.CREATOR);
                            break;
                        case '\b':
                            oqfVar = (oqf) u4f.g(parcel, readInt27, oqf.CREATOR);
                            break;
                        case '\t':
                            cidVar = (cid) u4f.g(parcel, readInt27, cid.CREATOR);
                            break;
                        case '\n':
                            q45Var = (q45) u4f.g(parcel, readInt27, q45.CREATOR);
                            break;
                        case 11:
                            gjdVar = (gjd) u4f.g(parcel, readInt27, gjd.CREATOR);
                            break;
                        case '\f':
                            sldVar = (sld) u4f.g(parcel, readInt27, sld.CREATOR);
                            break;
                        case '\r':
                            nidVar = (nid) u4f.g(parcel, readInt27, nid.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt27);
                            break;
                    }
                }
                u4f.m(parcel, z46);
                return new u50(jd4Var, fofVar, thcVar, dtfVar, xgdVar, jhdVar, oqfVar, cidVar, q45Var, gjdVar, sldVar, nidVar);
            case 27:
                int z47 = u4f.z(parcel);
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
                            str48 = u4f.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = u4f.h(parcel, readInt28);
                            break;
                        case 4:
                            u4f.l(parcel, readInt28, b4d.CREATOR);
                            break;
                        case 5:
                            arrayList16 = u4f.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = u4f.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) u4f.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = u4f.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = u4f.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = u4f.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = u4f.o(parcel, readInt28);
                            break;
                        default:
                            u4f.y(parcel, readInt28);
                            break;
                    }
                }
                u4f.m(parcel, z47);
                return new is(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = u4f.z(parcel);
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
                        locationRequest = (LocationRequest) u4f.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = u4f.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = u4f.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = u4f.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = u4f.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = u4f.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = u4f.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = u4f.w(parcel, readInt29);
                                break;
                            default:
                                u4f.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = u4f.l(parcel, readInt29, uk2.CREATOR);
                    }
                }
                u4f.m(parcel, z48);
                return new szd(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = u4f.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = u4f.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        u4f.y(parcel, readInt30);
                    } else {
                        str55 = u4f.h(parcel, readInt30);
                    }
                }
                u4f.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lrd[i];
            case 1:
                return new ex6[i];
            case 2:
                return new oj2[i];
            case 3:
                return new hi5[i];
            case 4:
                return new egd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new sr2[i];
            case 7:
                return new v50[i];
            case 8:
                return new ba[i];
            case 9:
                return new gx6[i];
            case 10:
                return new ltd[i];
            case 11:
                return new ix6[i];
            case 12:
                return new yx6[i];
            case 13:
                return new aud[i];
            case 14:
                return new zx6[i];
            case 15:
                return new ay6[i];
            case 16:
                return new f47[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new csd[i];
            case 19:
                return new o74[i];
            case 20:
                return new lf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new u26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new osd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new u50[i];
            case 27:
                return new is[i];
            case 28:
                return new szd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
