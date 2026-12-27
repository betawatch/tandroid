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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gsf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ gsf(byte b) {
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
                int z = e6h.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        e6h.y(parcel, readInt);
                    } else {
                        i = e6h.u(parcel, readInt);
                    }
                }
                e6h.m(parcel, z);
                return new asf(i);
            case 1:
                int z2 = e6h.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = e6h.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = e6h.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = e6h.n(parcel, readInt2);
                    } else if (c != 5) {
                        e6h.y(parcel, readInt2);
                    } else {
                        z4 = e6h.n(parcel, readInt2);
                    }
                }
                e6h.m(parcel, z2);
                return new o67(j2, j3, z3, z4);
            case 2:
                int z5 = e6h.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) e6h.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = e6h.q(parcel, readInt3);
                            break;
                        case 4:
                            f = e6h.r(parcel, readInt3);
                            break;
                        case 5:
                            i = e6h.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = e6h.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = e6h.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = e6h.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = e6h.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = e6h.l(parcel, readInt3, ji8.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt3);
                            break;
                    }
                }
                e6h.m(parcel, z5);
                hm2 hm2Var = new hm2();
                hm2Var.a = latLng;
                hm2Var.b = d;
                hm2Var.c = f;
                hm2Var.d = i;
                hm2Var.e = i2;
                hm2Var.f = f2;
                hm2Var.h = z6;
                hm2Var.n = z7;
                hm2Var.r = arrayList2;
                return hm2Var;
            case 3:
                int z8 = e6h.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = e6h.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = e6h.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        e6h.y(parcel, readInt4);
                    } else {
                        i = e6h.u(parcel, readInt4);
                    }
                }
                e6h.m(parcel, z8);
                return new qq5(i, str9, bArr);
            case 4:
                int z9 = e6h.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) e6h.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        e6h.y(parcel, readInt5);
                    } else {
                        i = e6h.u(parcel, readInt5);
                    }
                }
                e6h.m(parcel, z9);
                return new ahf(pointFArr, i);
            case 5:
                int z10 = e6h.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                ovd ovdVar = null;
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
                            str8 = e6h.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = e6h.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = e6h.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = e6h.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = e6h.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = e6h.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = e6h.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = e6h.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = e6h.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = e6h.l(parcel, readInt6, g0f.CREATOR);
                            break;
                        case '\f':
                            ovdVar = (ovd) e6h.g(parcel, readInt6, ovd.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = e6h.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = e6h.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = e6h.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = e6h.l(parcel, readInt6, ub6.CREATOR);
                            break;
                        case 17:
                            z11 = e6h.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = e6h.l(parcel, readInt6, ffe.CREATOR);
                            break;
                        case 19:
                            arrayList8 = e6h.l(parcel, readInt6, apd.CREATOR);
                            break;
                        case 20:
                            arrayList9 = e6h.l(parcel, readInt6, ffe.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                e6h.m(parcel, z10);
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
                commonWalletObject.w = ovdVar;
                commonWalletObject.x = arrayList4;
                commonWalletObject.y = str12;
                commonWalletObject.H = str18;
                commonWalletObject.I = arrayList6;
                commonWalletObject.J = z11;
                commonWalletObject.K = arrayList7;
                commonWalletObject.L = arrayList8;
                commonWalletObject.M = arrayList9;
                return commonWalletObject;
            case 6:
                int z12 = e6h.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = e6h.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = e6h.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = e6h.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        e6h.y(parcel, readInt7);
                    } else {
                        z13 = e6h.n(parcel, readInt7);
                    }
                }
                e6h.m(parcel, z12);
                return new nu2(i, i3, i4, z13);
            case 7:
                int z14 = e6h.z(parcel);
                xhe xheVar = null;
                sag sagVar = null;
                r70 r70Var = null;
                fog fogVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        xheVar = (xhe) e6h.g(parcel, readInt8, xhe.CREATOR);
                    } else if (c5 == 2) {
                        sagVar = (sag) e6h.g(parcel, readInt8, sag.CREATOR);
                    } else if (c5 == 3) {
                        r70Var = (r70) e6h.g(parcel, readInt8, r70.CREATOR);
                    } else if (c5 == 4) {
                        fogVar = (fog) e6h.g(parcel, readInt8, fog.CREATOR);
                    } else if (c5 != 5) {
                        e6h.y(parcel, readInt8);
                    } else {
                        str20 = e6h.h(parcel, readInt8);
                    }
                }
                e6h.m(parcel, z14);
                return new q70(xheVar, sagVar, r70Var, fogVar, str20);
            case 8:
                int z15 = e6h.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = e6h.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = e6h.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = e6h.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = e6h.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        e6h.y(parcel, readInt9);
                    } else {
                        j6 = e6h.w(parcel, readInt9);
                    }
                }
                e6h.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = e6h.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                h77 h77Var = null;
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
                            mediaInfo = (MediaInfo) e6h.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            h77Var = (h77) e6h.g(parcel, readInt10, h77.CREATOR);
                            break;
                        case 4:
                            bool = e6h.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = e6h.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = e6h.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = e6h.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = e6h.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = e6h.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = e6h.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = e6h.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = e6h.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = e6h.w(parcel, readInt10);
                            break;
                        default:
                            e6h.y(parcel, readInt10);
                            break;
                    }
                }
                e6h.m(parcel, z16);
                Pattern pattern = pg1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new q67(mediaInfo, h77Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new q67(mediaInfo, h77Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = e6h.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        e6h.y(parcel, readInt11);
                    } else {
                        i = e6h.u(parcel, readInt11);
                    }
                }
                e6h.m(parcel, z17);
                return new auf(i);
            case 11:
                int z18 = e6h.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = e6h.l(parcel, readInt12, s4f.CREATOR);
                    } else if (c7 == 3) {
                        bundle = e6h.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        e6h.y(parcel, readInt12);
                    } else {
                        i = e6h.u(parcel, readInt12);
                    }
                }
                e6h.m(parcel, z18);
                return new s67(arrayList, bundle, i);
            case 12:
                int z19 = e6h.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = e6h.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = e6h.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = e6h.l(parcel, readInt13, s67.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = e6h.l(parcel, readInt13, s4f.CREATOR);
                    } else if (c8 != 6) {
                        e6h.y(parcel, readInt13);
                    } else {
                        d = e6h.q(parcel, readInt13);
                    }
                }
                e6h.m(parcel, z19);
                g77 g77Var = new g77();
                g77Var.a = i;
                g77Var.b = str7;
                g77Var.c = arrayList10;
                g77Var.d = arrayList11;
                g77Var.e = d;
                return g77Var;
            case 13:
                int z20 = e6h.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = e6h.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = e6h.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = e6h.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = e6h.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        e6h.y(parcel, readInt14);
                    } else {
                        z24 = e6h.n(parcel, readInt14);
                    }
                }
                e6h.m(parcel, z20);
                return new quf(i5, z21, z22, z23, z24);
            case 14:
                int z25 = e6h.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                g77 g77Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = e6h.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = e6h.h(parcel, readInt15);
                            break;
                        case 4:
                            i = e6h.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = e6h.h(parcel, readInt15);
                            break;
                        case 6:
                            g77Var2 = (g77) e6h.g(parcel, readInt15, g77.CREATOR);
                            break;
                        case 7:
                            i6 = e6h.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = e6h.l(parcel, readInt15, i77.CREATOR);
                            break;
                        case '\t':
                            i7 = e6h.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = e6h.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = e6h.n(parcel, readInt15);
                            break;
                        default:
                            e6h.y(parcel, readInt15);
                            break;
                    }
                }
                e6h.m(parcel, z25);
                h77 h77Var2 = new h77();
                h77Var2.a = str6;
                h77Var2.b = str28;
                h77Var2.c = i;
                h77Var2.d = str29;
                h77Var2.e = g77Var2;
                h77Var2.f = i6;
                h77Var2.h = arrayList12;
                h77Var2.n = i7;
                h77Var2.r = j;
                h77Var2.s = z26;
                return h77Var2;
            case 15:
                int z27 = e6h.z(parcel);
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
                            mediaInfo2 = (MediaInfo) e6h.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = e6h.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = e6h.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = e6h.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = e6h.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = e6h.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = e6h.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = e6h.h(parcel, readInt16);
                            break;
                        default:
                            e6h.y(parcel, readInt16);
                            break;
                    }
                }
                e6h.m(parcel, z27);
                return new i77(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = e6h.z(parcel);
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
                uke ukeVar = null;
                o67 o67Var = null;
                h77 h77Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) e6h.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = e6h.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = e6h.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = e6h.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = e6h.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = e6h.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = e6h.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = e6h.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = e6h.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = e6h.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = e6h.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = e6h.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = e6h.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = e6h.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = e6h.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = e6h.l(parcel, readInt17, i77.CREATOR);
                            break;
                        case 18:
                            z31 = e6h.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) e6h.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            ukeVar = (uke) e6h.g(parcel, readInt17, uke.CREATOR);
                            break;
                        case 21:
                            o67Var = (o67) e6h.g(parcel, readInt17, o67.CREATOR);
                            break;
                        case 22:
                            h77Var3 = (h77) e6h.g(parcel, readInt17, h77.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt17);
                            break;
                    }
                }
                e6h.m(parcel, z29);
                return new ld7(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, ukeVar, o67Var, h77Var3);
            case 17:
                int z32 = e6h.z(parcel);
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
                            j12 = e6h.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = e6h.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = e6h.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = e6h.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = e6h.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = e6h.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = e6h.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = e6h.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = e6h.h(parcel, readInt18);
                            break;
                        default:
                            e6h.y(parcel, readInt18);
                            break;
                    }
                }
                e6h.m(parcel, z32);
                Pattern pattern2 = pg1.a;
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
                int z33 = e6h.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = e6h.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = e6h.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        e6h.y(parcel, readInt19);
                    } else {
                        j13 = e6h.w(parcel, readInt19);
                    }
                }
                e6h.m(parcel, z33);
                return new rsf(j13, j14, z34);
            case 19:
                int z35 = e6h.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        e6h.y(parcel, readInt20);
                    } else {
                        str5 = e6h.h(parcel, readInt20);
                    }
                }
                e6h.m(parcel, z35);
                ic4 ic4Var = new ic4();
                ic4Var.a = str5;
                return ic4Var;
            case 20:
                int z36 = e6h.z(parcel);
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
                            i = e6h.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = e6h.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = e6h.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = e6h.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = e6h.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = e6h.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = e6h.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = e6h.h(parcel, readInt21);
                            break;
                        default:
                            e6h.y(parcel, readInt21);
                            break;
                    }
                }
                e6h.m(parcel, z36);
                gh0 gh0Var = new gh0();
                gh0Var.a = i;
                gh0Var.b = i17;
                gh0Var.c = i18;
                gh0Var.d = i19;
                gh0Var.e = i20;
                gh0Var.f = i21;
                gh0Var.h = z37;
                gh0Var.n = str4;
                return gh0Var;
            case 21:
                int z38 = e6h.z(parcel);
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
                ahf[] ahfVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = e6h.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = e6h.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = e6h.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = e6h.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = e6h.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = e6h.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = e6h.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = e6h.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) e6h.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = e6h.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = e6h.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = e6h.r(parcel, readInt22);
                            break;
                        case '\r':
                            ahfVarArr = (ahf[]) e6h.k(parcel, readInt22, ahf.CREATOR);
                            break;
                        case 14:
                            f5 = e6h.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = e6h.r(parcel, readInt22);
                            break;
                        default:
                            e6h.y(parcel, readInt22);
                            break;
                    }
                }
                e6h.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, ahfVarArr, f13);
            case 22:
                int z39 = e6h.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = e6h.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        e6h.y(parcel, readInt23);
                    } else {
                        str37 = e6h.h(parcel, readInt23);
                    }
                }
                e6h.m(parcel, z39);
                tb6 tb6Var = new tb6();
                tb6Var.a = str3;
                tb6Var.b = str37;
                return tb6Var;
            case 23:
                int z40 = e6h.z(parcel);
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
                            str38 = e6h.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = e6h.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = e6h.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = e6h.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = e6h.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = e6h.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = e6h.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = e6h.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = e6h.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = e6h.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = e6h.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = e6h.j(parcel, readInt24);
                            break;
                        default:
                            e6h.y(parcel, readInt24);
                            break;
                    }
                }
                e6h.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = e6h.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                lnf lnfVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = e6h.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = e6h.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = e6h.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = e6h.h(parcel, readInt25);
                            break;
                        case 5:
                            lnfVar = (lnf) e6h.g(parcel, readInt25, lnf.CREATOR);
                            break;
                        case 6:
                            str47 = e6h.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = e6h.a(parcel, readInt25);
                            break;
                        default:
                            e6h.y(parcel, readInt25);
                            break;
                    }
                }
                e6h.m(parcel, z44);
                return new dtf(str43, str44, str45, str46, lnfVar, str47, bundle2);
            case 25:
                int z45 = e6h.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = e6h.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        e6h.y(parcel, readInt26);
                    } else {
                        str2 = e6h.h(parcel, readInt26);
                    }
                }
                e6h.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = e6h.z(parcel);
                bj4 bj4Var = null;
                qoh qohVar = null;
                hge hgeVar = null;
                pth pthVar = null;
                shf shfVar = null;
                dif difVar = null;
                arh arhVar = null;
                uif uifVar = null;
                wc5 wc5Var = null;
                yjf yjfVar = null;
                imf imfVar = null;
                fjf fjfVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            bj4Var = (bj4) e6h.g(parcel, readInt27, bj4.CREATOR);
                            break;
                        case 3:
                            qohVar = (qoh) e6h.g(parcel, readInt27, qoh.CREATOR);
                            break;
                        case 4:
                            hgeVar = (hge) e6h.g(parcel, readInt27, hge.CREATOR);
                            break;
                        case 5:
                            pthVar = (pth) e6h.g(parcel, readInt27, pth.CREATOR);
                            break;
                        case 6:
                            shfVar = (shf) e6h.g(parcel, readInt27, shf.CREATOR);
                            break;
                        case 7:
                            difVar = (dif) e6h.g(parcel, readInt27, dif.CREATOR);
                            break;
                        case '\b':
                            arhVar = (arh) e6h.g(parcel, readInt27, arh.CREATOR);
                            break;
                        case '\t':
                            uifVar = (uif) e6h.g(parcel, readInt27, uif.CREATOR);
                            break;
                        case '\n':
                            wc5Var = (wc5) e6h.g(parcel, readInt27, wc5.CREATOR);
                            break;
                        case 11:
                            yjfVar = (yjf) e6h.g(parcel, readInt27, yjf.CREATOR);
                            break;
                        case '\f':
                            imfVar = (imf) e6h.g(parcel, readInt27, imf.CREATOR);
                            break;
                        case '\r':
                            fjfVar = (fjf) e6h.g(parcel, readInt27, fjf.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt27);
                            break;
                    }
                }
                e6h.m(parcel, z46);
                return new p70(bj4Var, qohVar, hgeVar, pthVar, shfVar, difVar, arhVar, uifVar, wc5Var, yjfVar, imfVar, fjfVar);
            case 27:
                int z47 = e6h.z(parcel);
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
                            str48 = e6h.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = e6h.h(parcel, readInt28);
                            break;
                        case 4:
                            e6h.l(parcel, readInt28, s4f.CREATOR);
                            break;
                        case 5:
                            arrayList16 = e6h.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = e6h.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) e6h.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = e6h.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = e6h.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = e6h.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = e6h.o(parcel, readInt28);
                            break;
                        default:
                            e6h.y(parcel, readInt28);
                            break;
                    }
                }
                e6h.m(parcel, z47);
                return new vt(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = e6h.z(parcel);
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
                        locationRequest = (LocationRequest) e6h.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = e6h.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = e6h.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = e6h.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = e6h.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = e6h.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = e6h.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = e6h.w(parcel, readInt29);
                                break;
                            default:
                                e6h.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = e6h.l(parcel, readInt29, nn2.CREATOR);
                    }
                }
                e6h.m(parcel, z48);
                return new g0g(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = e6h.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = e6h.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        e6h.y(parcel, readInt30);
                    } else {
                        str55 = e6h.h(parcel, readInt30);
                    }
                }
                e6h.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new asf[i];
            case 1:
                return new o67[i];
            case 2:
                return new hm2[i];
            case 3:
                return new qq5[i];
            case 4:
                return new ahf[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new nu2[i];
            case 7:
                return new q70[i];
            case 8:
                return new ea[i];
            case 9:
                return new q67[i];
            case 10:
                return new auf[i];
            case 11:
                return new s67[i];
            case 12:
                return new g77[i];
            case 13:
                return new quf[i];
            case 14:
                return new h77[i];
            case 15:
                return new i77[i];
            case 16:
                return new ld7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new rsf[i];
            case 19:
                return new ic4[i];
            case 20:
                return new gh0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new tb6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new dtf[i];
            case 25:
                return new Scope[i];
            case 26:
                return new p70[i];
            case 27:
                return new vt[i];
            case 28:
                return new g0g[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
