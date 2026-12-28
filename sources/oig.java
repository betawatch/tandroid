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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class oig implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ oig(byte b) {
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
                int z = uwh.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        uwh.y(parcel, readInt);
                    } else {
                        i = uwh.u(parcel, readInt);
                    }
                }
                uwh.m(parcel, z);
                return new iig(i);
            case 1:
                int z2 = uwh.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = uwh.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = uwh.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = uwh.n(parcel, readInt2);
                    } else if (c != 5) {
                        uwh.y(parcel, readInt2);
                    } else {
                        z4 = uwh.n(parcel, readInt2);
                    }
                }
                uwh.m(parcel, z2);
                return new qz6(j2, j3, z3, z4);
            case 2:
                int z5 = uwh.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) uwh.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = uwh.q(parcel, readInt3);
                            break;
                        case 4:
                            f = uwh.r(parcel, readInt3);
                            break;
                        case 5:
                            i = uwh.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = uwh.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = uwh.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = uwh.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = uwh.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = uwh.l(parcel, readInt3, la8.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt3);
                            break;
                    }
                }
                uwh.m(parcel, z5);
                tj2 tj2Var = new tj2();
                tj2Var.a = latLng;
                tj2Var.b = d;
                tj2Var.c = f;
                tj2Var.d = i;
                tj2Var.e = i2;
                tj2Var.f = f2;
                tj2Var.h = z6;
                tj2Var.n = z7;
                tj2Var.r = arrayList2;
                return tj2Var;
            case 3:
                int z8 = uwh.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = uwh.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = uwh.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        uwh.y(parcel, readInt4);
                    } else {
                        i = uwh.u(parcel, readInt4);
                    }
                }
                uwh.m(parcel, z8);
                return new cl5(i, str9, bArr);
            case 4:
                int z9 = uwh.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) uwh.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        uwh.y(parcel, readInt5);
                    } else {
                        i = uwh.u(parcel, readInt5);
                    }
                }
                uwh.m(parcel, z9);
                return new g7g(pointFArr, i);
            case 5:
                int z10 = uwh.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                qme qmeVar = null;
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
                            str8 = uwh.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = uwh.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = uwh.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = uwh.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = uwh.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = uwh.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = uwh.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = uwh.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = uwh.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = uwh.l(parcel, readInt6, tqf.CREATOR);
                            break;
                        case '\f':
                            qmeVar = (qme) uwh.g(parcel, readInt6, qme.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = uwh.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = uwh.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = uwh.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = uwh.l(parcel, readInt6, w56.CREATOR);
                            break;
                        case 17:
                            z11 = uwh.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = uwh.l(parcel, readInt6, v5f.CREATOR);
                            break;
                        case 19:
                            arrayList8 = uwh.l(parcel, readInt6, mge.CREATOR);
                            break;
                        case 20:
                            arrayList9 = uwh.l(parcel, readInt6, v5f.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                uwh.m(parcel, z10);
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
                commonWalletObject.w = qmeVar;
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
                int z12 = uwh.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = uwh.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = uwh.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = uwh.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        uwh.y(parcel, readInt7);
                    } else {
                        z13 = uwh.n(parcel, readInt7);
                    }
                }
                uwh.m(parcel, z12);
                return new yr2(i, i3, i4, z13);
            case 7:
                int z14 = uwh.z(parcel);
                k8f k8fVar = null;
                a1h a1hVar = null;
                b70 b70Var = null;
                meh mehVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        k8fVar = (k8f) uwh.g(parcel, readInt8, k8f.CREATOR);
                    } else if (c5 == 2) {
                        a1hVar = (a1h) uwh.g(parcel, readInt8, a1h.CREATOR);
                    } else if (c5 == 3) {
                        b70Var = (b70) uwh.g(parcel, readInt8, b70.CREATOR);
                    } else if (c5 == 4) {
                        mehVar = (meh) uwh.g(parcel, readInt8, meh.CREATOR);
                    } else if (c5 != 5) {
                        uwh.y(parcel, readInt8);
                    } else {
                        str20 = uwh.h(parcel, readInt8);
                    }
                }
                uwh.m(parcel, z14);
                return new a70(k8fVar, a1hVar, b70Var, mehVar, str20);
            case 8:
                int z15 = uwh.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = uwh.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = uwh.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = uwh.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = uwh.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        uwh.y(parcel, readInt9);
                    } else {
                        j6 = uwh.w(parcel, readInt9);
                    }
                }
                uwh.m(parcel, z15);
                return new ca(j4, j5, str21, str22, j6);
            case 9:
                int z16 = uwh.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                k07 k07Var = null;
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
                            mediaInfo = (MediaInfo) uwh.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            k07Var = (k07) uwh.g(parcel, readInt10, k07.CREATOR);
                            break;
                        case 4:
                            bool = uwh.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = uwh.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = uwh.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = uwh.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = uwh.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = uwh.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = uwh.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = uwh.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = uwh.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = uwh.w(parcel, readInt10);
                            break;
                        default:
                            uwh.y(parcel, readInt10);
                            break;
                    }
                }
                uwh.m(parcel, z16);
                Pattern pattern = gf1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new sz6(mediaInfo, k07Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new sz6(mediaInfo, k07Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = uwh.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        uwh.y(parcel, readInt11);
                    } else {
                        i = uwh.u(parcel, readInt11);
                    }
                }
                uwh.m(parcel, z17);
                return new ikg(i);
            case 11:
                int z18 = uwh.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = uwh.l(parcel, readInt12, avf.CREATOR);
                    } else if (c7 == 3) {
                        bundle = uwh.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        uwh.y(parcel, readInt12);
                    } else {
                        i = uwh.u(parcel, readInt12);
                    }
                }
                uwh.m(parcel, z18);
                return new uz6(arrayList, bundle, i);
            case 12:
                int z19 = uwh.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = uwh.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = uwh.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = uwh.l(parcel, readInt13, uz6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = uwh.l(parcel, readInt13, avf.CREATOR);
                    } else if (c8 != 6) {
                        uwh.y(parcel, readInt13);
                    } else {
                        d = uwh.q(parcel, readInt13);
                    }
                }
                uwh.m(parcel, z19);
                j07 j07Var = new j07();
                j07Var.a = i;
                j07Var.b = str7;
                j07Var.c = arrayList10;
                j07Var.d = arrayList11;
                j07Var.e = d;
                return j07Var;
            case 13:
                int z20 = uwh.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = uwh.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = uwh.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = uwh.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = uwh.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        uwh.y(parcel, readInt14);
                    } else {
                        z24 = uwh.n(parcel, readInt14);
                    }
                }
                uwh.m(parcel, z20);
                return new xkg(i5, z21, z22, z23, z24);
            case 14:
                int z25 = uwh.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                j07 j07Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = uwh.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = uwh.h(parcel, readInt15);
                            break;
                        case 4:
                            i = uwh.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = uwh.h(parcel, readInt15);
                            break;
                        case 6:
                            j07Var2 = (j07) uwh.g(parcel, readInt15, j07.CREATOR);
                            break;
                        case 7:
                            i6 = uwh.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = uwh.l(parcel, readInt15, l07.CREATOR);
                            break;
                        case '\t':
                            i7 = uwh.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = uwh.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = uwh.n(parcel, readInt15);
                            break;
                        default:
                            uwh.y(parcel, readInt15);
                            break;
                    }
                }
                uwh.m(parcel, z25);
                k07 k07Var2 = new k07();
                k07Var2.a = str6;
                k07Var2.b = str28;
                k07Var2.c = i;
                k07Var2.d = str29;
                k07Var2.e = j07Var2;
                k07Var2.f = i6;
                k07Var2.h = arrayList12;
                k07Var2.n = i7;
                k07Var2.r = j;
                k07Var2.s = z26;
                return k07Var2;
            case 15:
                int z27 = uwh.z(parcel);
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
                            mediaInfo2 = (MediaInfo) uwh.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = uwh.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = uwh.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = uwh.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = uwh.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = uwh.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = uwh.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = uwh.h(parcel, readInt16);
                            break;
                        default:
                            uwh.y(parcel, readInt16);
                            break;
                    }
                }
                uwh.m(parcel, z27);
                return new l07(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = uwh.z(parcel);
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
                ca caVar = null;
                fbf fbfVar = null;
                qz6 qz6Var = null;
                k07 k07Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) uwh.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = uwh.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = uwh.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = uwh.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = uwh.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = uwh.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = uwh.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = uwh.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = uwh.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = uwh.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = uwh.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = uwh.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = uwh.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = uwh.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = uwh.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = uwh.l(parcel, readInt17, l07.CREATOR);
                            break;
                        case 18:
                            z31 = uwh.n(parcel, readInt17);
                            break;
                        case 19:
                            caVar = (ca) uwh.g(parcel, readInt17, ca.CREATOR);
                            break;
                        case 20:
                            fbfVar = (fbf) uwh.g(parcel, readInt17, fbf.CREATOR);
                            break;
                        case 21:
                            qz6Var = (qz6) uwh.g(parcel, readInt17, qz6.CREATOR);
                            break;
                        case 22:
                            k07Var3 = (k07) uwh.g(parcel, readInt17, k07.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt17);
                            break;
                    }
                }
                uwh.m(parcel, z29);
                return new o67(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, caVar, fbfVar, qz6Var, k07Var3);
            case 17:
                int z32 = uwh.z(parcel);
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
                            j12 = uwh.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = uwh.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = uwh.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = uwh.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = uwh.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = uwh.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = uwh.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = uwh.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = uwh.h(parcel, readInt18);
                            break;
                        default:
                            uwh.y(parcel, readInt18);
                            break;
                    }
                }
                uwh.m(parcel, z32);
                Pattern pattern2 = gf1.a;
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
                int z33 = uwh.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = uwh.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = uwh.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        uwh.y(parcel, readInt19);
                    } else {
                        j13 = uwh.w(parcel, readInt19);
                    }
                }
                uwh.m(parcel, z33);
                return new zig(j13, j14, z34);
            case 19:
                int z35 = uwh.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        uwh.y(parcel, readInt20);
                    } else {
                        str5 = uwh.h(parcel, readInt20);
                    }
                }
                uwh.m(parcel, z35);
                t84 t84Var = new t84();
                t84Var.a = str5;
                return t84Var;
            case 20:
                int z36 = uwh.z(parcel);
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
                            i = uwh.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = uwh.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = uwh.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = uwh.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = uwh.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = uwh.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = uwh.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = uwh.h(parcel, readInt21);
                            break;
                        default:
                            uwh.y(parcel, readInt21);
                            break;
                    }
                }
                uwh.m(parcel, z36);
                ng0 ng0Var = new ng0();
                ng0Var.a = i;
                ng0Var.b = i17;
                ng0Var.c = i18;
                ng0Var.d = i19;
                ng0Var.e = i20;
                ng0Var.f = i21;
                ng0Var.h = z37;
                ng0Var.n = str4;
                return ng0Var;
            case 21:
                int z38 = uwh.z(parcel);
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
                g7g[] g7gVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = uwh.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = uwh.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = uwh.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = uwh.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = uwh.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = uwh.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = uwh.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = uwh.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) uwh.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = uwh.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = uwh.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = uwh.r(parcel, readInt22);
                            break;
                        case '\r':
                            g7gVarArr = (g7g[]) uwh.k(parcel, readInt22, g7g.CREATOR);
                            break;
                        case 14:
                            f5 = uwh.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = uwh.r(parcel, readInt22);
                            break;
                        default:
                            uwh.y(parcel, readInt22);
                            break;
                    }
                }
                uwh.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, g7gVarArr, f13);
            case 22:
                int z39 = uwh.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = uwh.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        uwh.y(parcel, readInt23);
                    } else {
                        str37 = uwh.h(parcel, readInt23);
                    }
                }
                uwh.m(parcel, z39);
                v56 v56Var = new v56();
                v56Var.a = str3;
                v56Var.b = str37;
                return v56Var;
            case 23:
                int z40 = uwh.z(parcel);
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
                            str38 = uwh.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = uwh.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = uwh.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = uwh.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = uwh.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = uwh.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = uwh.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = uwh.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = uwh.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = uwh.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = uwh.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = uwh.j(parcel, readInt24);
                            break;
                        default:
                            uwh.y(parcel, readInt24);
                            break;
                    }
                }
                uwh.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = uwh.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                tdg tdgVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = uwh.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = uwh.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = uwh.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = uwh.h(parcel, readInt25);
                            break;
                        case 5:
                            tdgVar = (tdg) uwh.g(parcel, readInt25, tdg.CREATOR);
                            break;
                        case 6:
                            str47 = uwh.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = uwh.a(parcel, readInt25);
                            break;
                        default:
                            uwh.y(parcel, readInt25);
                            break;
                    }
                }
                uwh.m(parcel, z44);
                return new ljg(str43, str44, str45, str46, tdgVar, str47, bundle2);
            case 25:
                int z45 = uwh.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = uwh.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        uwh.y(parcel, readInt26);
                    } else {
                        str2 = uwh.h(parcel, readInt26);
                    }
                }
                uwh.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = uwh.z(parcel);
                if4 if4Var = null;
                yei yeiVar = null;
                v6f v6fVar = null;
                wji wjiVar = null;
                z7g z7gVar = null;
                k8g k8gVar = null;
                hhi hhiVar = null;
                b9g b9gVar = null;
                t85 t85Var = null;
                fag fagVar = null;
                qcg qcgVar = null;
                m9g m9gVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            if4Var = (if4) uwh.g(parcel, readInt27, if4.CREATOR);
                            break;
                        case 3:
                            yeiVar = (yei) uwh.g(parcel, readInt27, yei.CREATOR);
                            break;
                        case 4:
                            v6fVar = (v6f) uwh.g(parcel, readInt27, v6f.CREATOR);
                            break;
                        case 5:
                            wjiVar = (wji) uwh.g(parcel, readInt27, wji.CREATOR);
                            break;
                        case 6:
                            z7gVar = (z7g) uwh.g(parcel, readInt27, z7g.CREATOR);
                            break;
                        case 7:
                            k8gVar = (k8g) uwh.g(parcel, readInt27, k8g.CREATOR);
                            break;
                        case '\b':
                            hhiVar = (hhi) uwh.g(parcel, readInt27, hhi.CREATOR);
                            break;
                        case '\t':
                            b9gVar = (b9g) uwh.g(parcel, readInt27, b9g.CREATOR);
                            break;
                        case '\n':
                            t85Var = (t85) uwh.g(parcel, readInt27, t85.CREATOR);
                            break;
                        case 11:
                            fagVar = (fag) uwh.g(parcel, readInt27, fag.CREATOR);
                            break;
                        case '\f':
                            qcgVar = (qcg) uwh.g(parcel, readInt27, qcg.CREATOR);
                            break;
                        case '\r':
                            m9gVar = (m9g) uwh.g(parcel, readInt27, m9g.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt27);
                            break;
                    }
                }
                uwh.m(parcel, z46);
                return new z60(if4Var, yeiVar, v6fVar, wjiVar, z7gVar, k8gVar, hhiVar, b9gVar, t85Var, fagVar, qcgVar, m9gVar);
            case 27:
                int z47 = uwh.z(parcel);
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
                            str48 = uwh.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = uwh.h(parcel, readInt28);
                            break;
                        case 4:
                            uwh.l(parcel, readInt28, avf.CREATOR);
                            break;
                        case 5:
                            arrayList16 = uwh.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = uwh.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) uwh.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = uwh.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = uwh.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = uwh.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = uwh.o(parcel, readInt28);
                            break;
                        default:
                            uwh.y(parcel, readInt28);
                            break;
                    }
                }
                uwh.m(parcel, z47);
                return new ht(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = uwh.z(parcel);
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
                        locationRequest = (LocationRequest) uwh.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = uwh.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = uwh.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = uwh.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = uwh.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = uwh.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = uwh.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = uwh.w(parcel, readInt29);
                                break;
                            default:
                                uwh.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = uwh.l(parcel, readInt29, xk2.CREATOR);
                    }
                }
                uwh.m(parcel, z48);
                return new nqg(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = uwh.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = uwh.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        uwh.y(parcel, readInt30);
                    } else {
                        str55 = uwh.h(parcel, readInt30);
                    }
                }
                uwh.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new iig[i];
            case 1:
                return new qz6[i];
            case 2:
                return new tj2[i];
            case 3:
                return new cl5[i];
            case 4:
                return new g7g[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new yr2[i];
            case 7:
                return new a70[i];
            case 8:
                return new ca[i];
            case 9:
                return new sz6[i];
            case 10:
                return new ikg[i];
            case 11:
                return new uz6[i];
            case 12:
                return new j07[i];
            case 13:
                return new xkg[i];
            case 14:
                return new k07[i];
            case 15:
                return new l07[i];
            case 16:
                return new o67[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new zig[i];
            case 19:
                return new t84[i];
            case 20:
                return new ng0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new v56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new ljg[i];
            case 25:
                return new Scope[i];
            case 26:
                return new z60[i];
            case 27:
                return new ht[i];
            case 28:
                return new nqg[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
