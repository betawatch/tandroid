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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iod implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ iod(byte b) {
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
                int z = k1f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        k1f.y(parcel, readInt);
                    } else {
                        i = k1f.u(parcel, readInt);
                    }
                }
                k1f.m(parcel, z);
                return new cod(i);
            case 1:
                int z2 = k1f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = k1f.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = k1f.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = k1f.n(parcel, readInt2);
                    } else if (c != 5) {
                        k1f.y(parcel, readInt2);
                    } else {
                        z4 = k1f.n(parcel, readInt2);
                    }
                }
                k1f.m(parcel, z2);
                return new gv6(j2, j3, z3, z4);
            case 2:
                int z5 = k1f.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) k1f.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = k1f.q(parcel, readInt3);
                            break;
                        case 4:
                            f = k1f.r(parcel, readInt3);
                            break;
                        case 5:
                            i = k1f.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = k1f.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = k1f.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = k1f.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = k1f.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = k1f.l(parcel, readInt3, a48.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt3);
                            break;
                    }
                }
                k1f.m(parcel, z5);
                gj2 gj2Var = new gj2();
                gj2Var.a = latLng;
                gj2Var.b = d;
                gj2Var.c = f;
                gj2Var.d = i;
                gj2Var.e = i2;
                gj2Var.f = f2;
                gj2Var.h = z6;
                gj2Var.n = z7;
                gj2Var.r = arrayList2;
                return gj2Var;
            case 3:
                int z8 = k1f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = k1f.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = k1f.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        k1f.y(parcel, readInt4);
                    } else {
                        i = k1f.u(parcel, readInt4);
                    }
                }
                k1f.m(parcel, z8);
                return new hg5(i, str9, bArr);
            case 4:
                int z9 = k1f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) k1f.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        k1f.y(parcel, readInt5);
                    } else {
                        i = k1f.u(parcel, readInt5);
                    }
                }
                k1f.m(parcel, z9);
                return new wcd(pointFArr, i);
            case 5:
                int z10 = k1f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                rub rubVar = null;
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
                            str8 = k1f.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = k1f.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = k1f.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = k1f.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = k1f.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = k1f.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = k1f.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = k1f.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = k1f.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = k1f.l(parcel, readInt6, nwc.CREATOR);
                            break;
                        case '\f':
                            rubVar = (rub) k1f.g(parcel, readInt6, rub.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = k1f.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = k1f.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = k1f.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = k1f.l(parcel, readInt6, w06.CREATOR);
                            break;
                        case 17:
                            z11 = k1f.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = k1f.l(parcel, readInt6, tdc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = k1f.l(parcel, readInt6, mob.CREATOR);
                            break;
                        case 20:
                            arrayList9 = k1f.l(parcel, readInt6, tdc.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                k1f.m(parcel, z10);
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
                commonWalletObject.w = rubVar;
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
                int z12 = k1f.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = k1f.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = k1f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = k1f.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        k1f.y(parcel, readInt7);
                    } else {
                        z13 = k1f.n(parcel, readInt7);
                    }
                }
                k1f.m(parcel, z12);
                return new ir2(i, i3, i4, z13);
            case 7:
                int z14 = k1f.z(parcel);
                yfc yfcVar = null;
                x6e x6eVar = null;
                z50 z50Var = null;
                lke lkeVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        yfcVar = (yfc) k1f.g(parcel, readInt8, yfc.CREATOR);
                    } else if (c5 == 2) {
                        x6eVar = (x6e) k1f.g(parcel, readInt8, x6e.CREATOR);
                    } else if (c5 == 3) {
                        z50Var = (z50) k1f.g(parcel, readInt8, z50.CREATOR);
                    } else if (c5 == 4) {
                        lkeVar = (lke) k1f.g(parcel, readInt8, lke.CREATOR);
                    } else if (c5 != 5) {
                        k1f.y(parcel, readInt8);
                    } else {
                        str20 = k1f.h(parcel, readInt8);
                    }
                }
                k1f.m(parcel, z14);
                return new y50(yfcVar, x6eVar, z50Var, lkeVar, str20);
            case 8:
                int z15 = k1f.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = k1f.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = k1f.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = k1f.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = k1f.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        k1f.y(parcel, readInt9);
                    } else {
                        j6 = k1f.w(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z15);
                return new ba(j4, j5, str21, str22, j6);
            case 9:
                int z16 = k1f.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                bw6 bw6Var = null;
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
                            mediaInfo = (MediaInfo) k1f.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            bw6Var = (bw6) k1f.g(parcel, readInt10, bw6.CREATOR);
                            break;
                        case 4:
                            bool = k1f.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = k1f.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = k1f.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = k1f.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = k1f.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = k1f.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = k1f.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = k1f.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = k1f.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = k1f.w(parcel, readInt10);
                            break;
                        default:
                            k1f.y(parcel, readInt10);
                            break;
                    }
                }
                k1f.m(parcel, z16);
                Pattern pattern = re1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new iv6(mediaInfo, bw6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new iv6(mediaInfo, bw6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = k1f.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        k1f.y(parcel, readInt11);
                    } else {
                        i = k1f.u(parcel, readInt11);
                    }
                }
                k1f.m(parcel, z17);
                return new cqd(i);
            case 11:
                int z18 = k1f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = k1f.l(parcel, readInt12, s0d.CREATOR);
                    } else if (c7 == 3) {
                        bundle = k1f.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        k1f.y(parcel, readInt12);
                    } else {
                        i = k1f.u(parcel, readInt12);
                    }
                }
                k1f.m(parcel, z18);
                return new kv6(arrayList, bundle, i);
            case 12:
                int z19 = k1f.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = k1f.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = k1f.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = k1f.l(parcel, readInt13, kv6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = k1f.l(parcel, readInt13, s0d.CREATOR);
                    } else if (c8 != 6) {
                        k1f.y(parcel, readInt13);
                    } else {
                        d = k1f.q(parcel, readInt13);
                    }
                }
                k1f.m(parcel, z19);
                aw6 aw6Var = new aw6();
                aw6Var.a = i;
                aw6Var.b = str7;
                aw6Var.c = arrayList10;
                aw6Var.d = arrayList11;
                aw6Var.e = d;
                return aw6Var;
            case 13:
                int z20 = k1f.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = k1f.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = k1f.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = k1f.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = k1f.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        k1f.y(parcel, readInt14);
                    } else {
                        z24 = k1f.n(parcel, readInt14);
                    }
                }
                k1f.m(parcel, z20);
                return new rqd(i5, z21, z22, z23, z24);
            case 14:
                int z25 = k1f.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                aw6 aw6Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = k1f.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = k1f.h(parcel, readInt15);
                            break;
                        case 4:
                            i = k1f.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = k1f.h(parcel, readInt15);
                            break;
                        case 6:
                            aw6Var2 = (aw6) k1f.g(parcel, readInt15, aw6.CREATOR);
                            break;
                        case 7:
                            i6 = k1f.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = k1f.l(parcel, readInt15, cw6.CREATOR);
                            break;
                        case '\t':
                            i7 = k1f.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = k1f.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = k1f.n(parcel, readInt15);
                            break;
                        default:
                            k1f.y(parcel, readInt15);
                            break;
                    }
                }
                k1f.m(parcel, z25);
                bw6 bw6Var2 = new bw6();
                bw6Var2.a = str6;
                bw6Var2.b = str28;
                bw6Var2.c = i;
                bw6Var2.d = str29;
                bw6Var2.e = aw6Var2;
                bw6Var2.f = i6;
                bw6Var2.h = arrayList12;
                bw6Var2.n = i7;
                bw6Var2.r = j;
                bw6Var2.s = z26;
                return bw6Var2;
            case 15:
                int z27 = k1f.z(parcel);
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
                            mediaInfo2 = (MediaInfo) k1f.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = k1f.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = k1f.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = k1f.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = k1f.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = k1f.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = k1f.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = k1f.h(parcel, readInt16);
                            break;
                        default:
                            k1f.y(parcel, readInt16);
                            break;
                    }
                }
                k1f.m(parcel, z27);
                return new cw6(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = k1f.z(parcel);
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
                dic dicVar = null;
                gv6 gv6Var = null;
                bw6 bw6Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) k1f.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = k1f.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = k1f.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = k1f.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = k1f.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = k1f.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = k1f.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = k1f.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = k1f.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = k1f.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = k1f.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = k1f.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = k1f.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = k1f.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = k1f.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = k1f.l(parcel, readInt17, cw6.CREATOR);
                            break;
                        case 18:
                            z31 = k1f.n(parcel, readInt17);
                            break;
                        case 19:
                            baVar = (ba) k1f.g(parcel, readInt17, ba.CREATOR);
                            break;
                        case 20:
                            dicVar = (dic) k1f.g(parcel, readInt17, dic.CREATOR);
                            break;
                        case 21:
                            gv6Var = (gv6) k1f.g(parcel, readInt17, gv6.CREATOR);
                            break;
                        case 22:
                            bw6Var3 = (bw6) k1f.g(parcel, readInt17, bw6.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt17);
                            break;
                    }
                }
                k1f.m(parcel, z29);
                return new g27(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, baVar, dicVar, gv6Var, bw6Var3);
            case 17:
                int z32 = k1f.z(parcel);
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
                            j12 = k1f.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = k1f.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = k1f.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = k1f.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = k1f.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = k1f.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = k1f.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = k1f.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = k1f.h(parcel, readInt18);
                            break;
                        default:
                            k1f.y(parcel, readInt18);
                            break;
                    }
                }
                k1f.m(parcel, z32);
                Pattern pattern2 = re1.a;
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
                int z33 = k1f.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = k1f.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = k1f.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        k1f.y(parcel, readInt19);
                    } else {
                        j13 = k1f.w(parcel, readInt19);
                    }
                }
                k1f.m(parcel, z33);
                return new tod(j13, j14, z34);
            case 19:
                int z35 = k1f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        k1f.y(parcel, readInt20);
                    } else {
                        str5 = k1f.h(parcel, readInt20);
                    }
                }
                k1f.m(parcel, z35);
                r64 r64Var = new r64();
                r64Var.a = str5;
                return r64Var;
            case 20:
                int z36 = k1f.z(parcel);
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
                            i = k1f.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = k1f.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = k1f.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = k1f.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = k1f.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = k1f.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = k1f.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = k1f.h(parcel, readInt21);
                            break;
                        default:
                            k1f.y(parcel, readInt21);
                            break;
                    }
                }
                k1f.m(parcel, z36);
                of0 of0Var = new of0();
                of0Var.a = i;
                of0Var.b = i17;
                of0Var.c = i18;
                of0Var.d = i19;
                of0Var.e = i20;
                of0Var.f = i21;
                of0Var.h = z37;
                of0Var.n = str4;
                return of0Var;
            case 21:
                int z38 = k1f.z(parcel);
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
                wcd[] wcdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = k1f.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = k1f.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = k1f.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = k1f.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = k1f.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = k1f.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = k1f.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = k1f.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) k1f.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = k1f.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = k1f.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = k1f.r(parcel, readInt22);
                            break;
                        case '\r':
                            wcdVarArr = (wcd[]) k1f.k(parcel, readInt22, wcd.CREATOR);
                            break;
                        case 14:
                            f5 = k1f.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = k1f.r(parcel, readInt22);
                            break;
                        default:
                            k1f.y(parcel, readInt22);
                            break;
                    }
                }
                k1f.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, wcdVarArr, f13);
            case 22:
                int z39 = k1f.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = k1f.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        k1f.y(parcel, readInt23);
                    } else {
                        str37 = k1f.h(parcel, readInt23);
                    }
                }
                k1f.m(parcel, z39);
                v06 v06Var = new v06();
                v06Var.a = str3;
                v06Var.b = str37;
                return v06Var;
            case 23:
                int z40 = k1f.z(parcel);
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
                            str38 = k1f.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = k1f.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = k1f.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = k1f.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = k1f.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = k1f.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = k1f.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = k1f.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = k1f.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = k1f.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = k1f.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = k1f.j(parcel, readInt24);
                            break;
                        default:
                            k1f.y(parcel, readInt24);
                            break;
                    }
                }
                k1f.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = k1f.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                mjd mjdVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = k1f.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = k1f.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = k1f.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = k1f.h(parcel, readInt25);
                            break;
                        case 5:
                            mjdVar = (mjd) k1f.g(parcel, readInt25, mjd.CREATOR);
                            break;
                        case 6:
                            str47 = k1f.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = k1f.a(parcel, readInt25);
                            break;
                        default:
                            k1f.y(parcel, readInt25);
                            break;
                    }
                }
                k1f.m(parcel, z44);
                return new fpd(str43, str44, str45, str46, mjdVar, str47, bundle2);
            case 25:
                int z45 = k1f.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = k1f.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        k1f.y(parcel, readInt26);
                    } else {
                        str2 = k1f.h(parcel, readInt26);
                    }
                }
                k1f.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = k1f.z(parcel);
                ub4 ub4Var = null;
                xkf xkfVar = null;
                vec vecVar = null;
                vpf vpfVar = null;
                pdd pddVar = null;
                bed bedVar = null;
                gnf gnfVar = null;
                ued uedVar = null;
                z25 z25Var = null;
                yfd yfdVar = null;
                jid jidVar = null;
                ffd ffdVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            ub4Var = (ub4) k1f.g(parcel, readInt27, ub4.CREATOR);
                            break;
                        case 3:
                            xkfVar = (xkf) k1f.g(parcel, readInt27, xkf.CREATOR);
                            break;
                        case 4:
                            vecVar = (vec) k1f.g(parcel, readInt27, vec.CREATOR);
                            break;
                        case 5:
                            vpfVar = (vpf) k1f.g(parcel, readInt27, vpf.CREATOR);
                            break;
                        case 6:
                            pddVar = (pdd) k1f.g(parcel, readInt27, pdd.CREATOR);
                            break;
                        case 7:
                            bedVar = (bed) k1f.g(parcel, readInt27, bed.CREATOR);
                            break;
                        case '\b':
                            gnfVar = (gnf) k1f.g(parcel, readInt27, gnf.CREATOR);
                            break;
                        case '\t':
                            uedVar = (ued) k1f.g(parcel, readInt27, ued.CREATOR);
                            break;
                        case '\n':
                            z25Var = (z25) k1f.g(parcel, readInt27, z25.CREATOR);
                            break;
                        case 11:
                            yfdVar = (yfd) k1f.g(parcel, readInt27, yfd.CREATOR);
                            break;
                        case '\f':
                            jidVar = (jid) k1f.g(parcel, readInt27, jid.CREATOR);
                            break;
                        case '\r':
                            ffdVar = (ffd) k1f.g(parcel, readInt27, ffd.CREATOR);
                            break;
                        default:
                            k1f.y(parcel, readInt27);
                            break;
                    }
                }
                k1f.m(parcel, z46);
                return new x50(ub4Var, xkfVar, vecVar, vpfVar, pddVar, bedVar, gnfVar, uedVar, z25Var, yfdVar, jidVar, ffdVar);
            case 27:
                int z47 = k1f.z(parcel);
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
                            str48 = k1f.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = k1f.h(parcel, readInt28);
                            break;
                        case 4:
                            k1f.l(parcel, readInt28, s0d.CREATOR);
                            break;
                        case 5:
                            arrayList16 = k1f.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = k1f.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) k1f.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = k1f.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = k1f.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = k1f.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = k1f.o(parcel, readInt28);
                            break;
                        default:
                            k1f.y(parcel, readInt28);
                            break;
                    }
                }
                k1f.m(parcel, z47);
                return new ws(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = k1f.z(parcel);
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
                        locationRequest = (LocationRequest) k1f.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = k1f.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = k1f.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = k1f.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = k1f.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = k1f.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = k1f.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = k1f.w(parcel, readInt29);
                                break;
                            default:
                                k1f.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = k1f.l(parcel, readInt29, mk2.CREATOR);
                    }
                }
                k1f.m(parcel, z48);
                return new kwd(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = k1f.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = k1f.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        k1f.y(parcel, readInt30);
                    } else {
                        str55 = k1f.h(parcel, readInt30);
                    }
                }
                k1f.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cod[i];
            case 1:
                return new gv6[i];
            case 2:
                return new gj2[i];
            case 3:
                return new hg5[i];
            case 4:
                return new wcd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ir2[i];
            case 7:
                return new y50[i];
            case 8:
                return new ba[i];
            case 9:
                return new iv6[i];
            case 10:
                return new cqd[i];
            case 11:
                return new kv6[i];
            case 12:
                return new aw6[i];
            case 13:
                return new rqd[i];
            case 14:
                return new bw6[i];
            case 15:
                return new cw6[i];
            case 16:
                return new g27[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new tod[i];
            case 19:
                return new r64[i];
            case 20:
                return new of0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new v06[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new fpd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new x50[i];
            case 27:
                return new ws[i];
            case 28:
                return new kwd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
