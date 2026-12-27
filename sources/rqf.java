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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rqf implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rqf(byte b) {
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
                int z = r4h.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        r4h.y(parcel, readInt);
                    } else {
                        i = r4h.u(parcel, readInt);
                    }
                }
                r4h.m(parcel, z);
                return new lqf(i);
            case 1:
                int z2 = r4h.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = r4h.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = r4h.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = r4h.n(parcel, readInt2);
                    } else if (c != 5) {
                        r4h.y(parcel, readInt2);
                    } else {
                        z4 = r4h.n(parcel, readInt2);
                    }
                }
                r4h.m(parcel, z2);
                return new a67(j2, j3, z3, z4);
            case 2:
                int z5 = r4h.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) r4h.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = r4h.q(parcel, readInt3);
                            break;
                        case 4:
                            f = r4h.r(parcel, readInt3);
                            break;
                        case 5:
                            i = r4h.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = r4h.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = r4h.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = r4h.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = r4h.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = r4h.l(parcel, readInt3, jh8.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt3);
                            break;
                    }
                }
                r4h.m(parcel, z5);
                gm2 gm2Var = new gm2();
                gm2Var.a = latLng;
                gm2Var.b = d;
                gm2Var.c = f;
                gm2Var.d = i;
                gm2Var.e = i2;
                gm2Var.f = f2;
                gm2Var.h = z6;
                gm2Var.n = z7;
                gm2Var.r = arrayList2;
                return gm2Var;
            case 3:
                int z8 = r4h.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = r4h.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = r4h.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        r4h.y(parcel, readInt4);
                    } else {
                        i = r4h.u(parcel, readInt4);
                    }
                }
                r4h.m(parcel, z8);
                return new oq5(i, str9, bArr);
            case 4:
                int z9 = r4h.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) r4h.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        r4h.y(parcel, readInt5);
                    } else {
                        i = r4h.u(parcel, readInt5);
                    }
                }
                r4h.m(parcel, z9);
                return new lff(pointFArr, i);
            case 5:
                int z10 = r4h.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                bud budVar = null;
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
                            str8 = r4h.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = r4h.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = r4h.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = r4h.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = r4h.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = r4h.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = r4h.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = r4h.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = r4h.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = r4h.l(parcel, readInt6, sye.CREATOR);
                            break;
                        case '\f':
                            budVar = (bud) r4h.g(parcel, readInt6, bud.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = r4h.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = r4h.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = r4h.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = r4h.l(parcel, readInt6, sb6.CREATOR);
                            break;
                        case 17:
                            z11 = r4h.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = r4h.l(parcel, readInt6, tde.CREATOR);
                            break;
                        case 19:
                            arrayList8 = r4h.l(parcel, readInt6, rnd.CREATOR);
                            break;
                        case 20:
                            arrayList9 = r4h.l(parcel, readInt6, tde.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                r4h.m(parcel, z10);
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
                commonWalletObject.w = budVar;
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
                int z12 = r4h.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = r4h.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = r4h.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = r4h.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        r4h.y(parcel, readInt7);
                    } else {
                        z13 = r4h.n(parcel, readInt7);
                    }
                }
                r4h.m(parcel, z12);
                return new mu2(i, i3, i4, z13);
            case 7:
                int z14 = r4h.z(parcel);
                lge lgeVar = null;
                e9g e9gVar = null;
                r70 r70Var = null;
                qmg qmgVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        lgeVar = (lge) r4h.g(parcel, readInt8, lge.CREATOR);
                    } else if (c5 == 2) {
                        e9gVar = (e9g) r4h.g(parcel, readInt8, e9g.CREATOR);
                    } else if (c5 == 3) {
                        r70Var = (r70) r4h.g(parcel, readInt8, r70.CREATOR);
                    } else if (c5 == 4) {
                        qmgVar = (qmg) r4h.g(parcel, readInt8, qmg.CREATOR);
                    } else if (c5 != 5) {
                        r4h.y(parcel, readInt8);
                    } else {
                        str20 = r4h.h(parcel, readInt8);
                    }
                }
                r4h.m(parcel, z14);
                return new q70(lgeVar, e9gVar, r70Var, qmgVar, str20);
            case 8:
                int z15 = r4h.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = r4h.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = r4h.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = r4h.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = r4h.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        r4h.y(parcel, readInt9);
                    } else {
                        j6 = r4h.w(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = r4h.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                t67 t67Var = null;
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
                            mediaInfo = (MediaInfo) r4h.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            t67Var = (t67) r4h.g(parcel, readInt10, t67.CREATOR);
                            break;
                        case 4:
                            bool = r4h.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = r4h.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = r4h.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = r4h.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = r4h.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = r4h.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = r4h.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = r4h.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = r4h.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = r4h.w(parcel, readInt10);
                            break;
                        default:
                            r4h.y(parcel, readInt10);
                            break;
                    }
                }
                r4h.m(parcel, z16);
                Pattern pattern = og1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new c67(mediaInfo, t67Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new c67(mediaInfo, t67Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = r4h.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        r4h.y(parcel, readInt11);
                    } else {
                        i = r4h.u(parcel, readInt11);
                    }
                }
                r4h.m(parcel, z17);
                return new lsf(i);
            case 11:
                int z18 = r4h.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = r4h.l(parcel, readInt12, c3f.CREATOR);
                    } else if (c7 == 3) {
                        bundle = r4h.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        r4h.y(parcel, readInt12);
                    } else {
                        i = r4h.u(parcel, readInt12);
                    }
                }
                r4h.m(parcel, z18);
                return new e67(arrayList, bundle, i);
            case 12:
                int z19 = r4h.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = r4h.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = r4h.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = r4h.l(parcel, readInt13, e67.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = r4h.l(parcel, readInt13, c3f.CREATOR);
                    } else if (c8 != 6) {
                        r4h.y(parcel, readInt13);
                    } else {
                        d = r4h.q(parcel, readInt13);
                    }
                }
                r4h.m(parcel, z19);
                s67 s67Var = new s67();
                s67Var.a = i;
                s67Var.b = str7;
                s67Var.c = arrayList10;
                s67Var.d = arrayList11;
                s67Var.e = d;
                return s67Var;
            case 13:
                int z20 = r4h.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = r4h.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = r4h.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = r4h.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = r4h.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        r4h.y(parcel, readInt14);
                    } else {
                        z24 = r4h.n(parcel, readInt14);
                    }
                }
                r4h.m(parcel, z20);
                return new btf(i5, z21, z22, z23, z24);
            case 14:
                int z25 = r4h.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                s67 s67Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = r4h.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = r4h.h(parcel, readInt15);
                            break;
                        case 4:
                            i = r4h.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = r4h.h(parcel, readInt15);
                            break;
                        case 6:
                            s67Var2 = (s67) r4h.g(parcel, readInt15, s67.CREATOR);
                            break;
                        case 7:
                            i6 = r4h.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = r4h.l(parcel, readInt15, u67.CREATOR);
                            break;
                        case '\t':
                            i7 = r4h.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = r4h.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = r4h.n(parcel, readInt15);
                            break;
                        default:
                            r4h.y(parcel, readInt15);
                            break;
                    }
                }
                r4h.m(parcel, z25);
                t67 t67Var2 = new t67();
                t67Var2.a = str6;
                t67Var2.b = str28;
                t67Var2.c = i;
                t67Var2.d = str29;
                t67Var2.e = s67Var2;
                t67Var2.f = i6;
                t67Var2.h = arrayList12;
                t67Var2.n = i7;
                t67Var2.r = j;
                t67Var2.s = z26;
                return t67Var2;
            case 15:
                int z27 = r4h.z(parcel);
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
                            mediaInfo2 = (MediaInfo) r4h.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = r4h.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = r4h.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = r4h.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = r4h.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = r4h.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = r4h.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = r4h.h(parcel, readInt16);
                            break;
                        default:
                            r4h.y(parcel, readInt16);
                            break;
                    }
                }
                r4h.m(parcel, z27);
                return new u67(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = r4h.z(parcel);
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
                fje fjeVar = null;
                a67 a67Var = null;
                t67 t67Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) r4h.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = r4h.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = r4h.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = r4h.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = r4h.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = r4h.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = r4h.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = r4h.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = r4h.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = r4h.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = r4h.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = r4h.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = r4h.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = r4h.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = r4h.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = r4h.l(parcel, readInt17, u67.CREATOR);
                            break;
                        case 18:
                            z31 = r4h.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) r4h.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            fjeVar = (fje) r4h.g(parcel, readInt17, fje.CREATOR);
                            break;
                        case 21:
                            a67Var = (a67) r4h.g(parcel, readInt17, a67.CREATOR);
                            break;
                        case 22:
                            t67Var3 = (t67) r4h.g(parcel, readInt17, t67.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt17);
                            break;
                    }
                }
                r4h.m(parcel, z29);
                return new xc7(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, fjeVar, a67Var, t67Var3);
            case 17:
                int z32 = r4h.z(parcel);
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
                            j12 = r4h.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = r4h.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = r4h.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = r4h.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = r4h.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = r4h.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = r4h.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = r4h.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = r4h.h(parcel, readInt18);
                            break;
                        default:
                            r4h.y(parcel, readInt18);
                            break;
                    }
                }
                r4h.m(parcel, z32);
                Pattern pattern2 = og1.a;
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
                int z33 = r4h.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = r4h.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = r4h.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        r4h.y(parcel, readInt19);
                    } else {
                        j13 = r4h.w(parcel, readInt19);
                    }
                }
                r4h.m(parcel, z33);
                return new crf(j13, j14, z34);
            case 19:
                int z35 = r4h.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        r4h.y(parcel, readInt20);
                    } else {
                        str5 = r4h.h(parcel, readInt20);
                    }
                }
                r4h.m(parcel, z35);
                hc4 hc4Var = new hc4();
                hc4Var.a = str5;
                return hc4Var;
            case 20:
                int z36 = r4h.z(parcel);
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
                            i = r4h.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = r4h.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = r4h.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = r4h.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = r4h.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = r4h.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = r4h.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = r4h.h(parcel, readInt21);
                            break;
                        default:
                            r4h.y(parcel, readInt21);
                            break;
                    }
                }
                r4h.m(parcel, z36);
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
                int z38 = r4h.z(parcel);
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
                lff[] lffVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = r4h.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = r4h.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = r4h.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = r4h.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = r4h.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = r4h.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = r4h.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = r4h.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) r4h.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = r4h.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = r4h.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = r4h.r(parcel, readInt22);
                            break;
                        case '\r':
                            lffVarArr = (lff[]) r4h.k(parcel, readInt22, lff.CREATOR);
                            break;
                        case 14:
                            f5 = r4h.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = r4h.r(parcel, readInt22);
                            break;
                        default:
                            r4h.y(parcel, readInt22);
                            break;
                    }
                }
                r4h.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, lffVarArr, f13);
            case 22:
                int z39 = r4h.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = r4h.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        r4h.y(parcel, readInt23);
                    } else {
                        str37 = r4h.h(parcel, readInt23);
                    }
                }
                r4h.m(parcel, z39);
                rb6 rb6Var = new rb6();
                rb6Var.a = str3;
                rb6Var.b = str37;
                return rb6Var;
            case 23:
                int z40 = r4h.z(parcel);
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
                            str38 = r4h.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = r4h.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = r4h.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = r4h.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = r4h.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = r4h.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = r4h.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = r4h.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = r4h.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = r4h.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = r4h.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = r4h.j(parcel, readInt24);
                            break;
                        default:
                            r4h.y(parcel, readInt24);
                            break;
                    }
                }
                r4h.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = r4h.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                wlf wlfVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = r4h.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = r4h.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = r4h.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = r4h.h(parcel, readInt25);
                            break;
                        case 5:
                            wlfVar = (wlf) r4h.g(parcel, readInt25, wlf.CREATOR);
                            break;
                        case 6:
                            str47 = r4h.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = r4h.a(parcel, readInt25);
                            break;
                        default:
                            r4h.y(parcel, readInt25);
                            break;
                    }
                }
                r4h.m(parcel, z44);
                return new orf(str43, str44, str45, str46, wlfVar, str47, bundle2);
            case 25:
                int z45 = r4h.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = r4h.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        r4h.y(parcel, readInt26);
                    } else {
                        str2 = r4h.h(parcel, readInt26);
                    }
                }
                r4h.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = r4h.z(parcel);
                aj4 aj4Var = null;
                bnh bnhVar = null;
                vee veeVar = null;
                ash ashVar = null;
                dgf dgfVar = null;
                ogf ogfVar = null;
                lph lphVar = null;
                fhf fhfVar = null;
                vc5 vc5Var = null;
                jif jifVar = null;
                tkf tkfVar = null;
                qhf qhfVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            aj4Var = (aj4) r4h.g(parcel, readInt27, aj4.CREATOR);
                            break;
                        case 3:
                            bnhVar = (bnh) r4h.g(parcel, readInt27, bnh.CREATOR);
                            break;
                        case 4:
                            veeVar = (vee) r4h.g(parcel, readInt27, vee.CREATOR);
                            break;
                        case 5:
                            ashVar = (ash) r4h.g(parcel, readInt27, ash.CREATOR);
                            break;
                        case 6:
                            dgfVar = (dgf) r4h.g(parcel, readInt27, dgf.CREATOR);
                            break;
                        case 7:
                            ogfVar = (ogf) r4h.g(parcel, readInt27, ogf.CREATOR);
                            break;
                        case '\b':
                            lphVar = (lph) r4h.g(parcel, readInt27, lph.CREATOR);
                            break;
                        case '\t':
                            fhfVar = (fhf) r4h.g(parcel, readInt27, fhf.CREATOR);
                            break;
                        case '\n':
                            vc5Var = (vc5) r4h.g(parcel, readInt27, vc5.CREATOR);
                            break;
                        case 11:
                            jifVar = (jif) r4h.g(parcel, readInt27, jif.CREATOR);
                            break;
                        case '\f':
                            tkfVar = (tkf) r4h.g(parcel, readInt27, tkf.CREATOR);
                            break;
                        case '\r':
                            qhfVar = (qhf) r4h.g(parcel, readInt27, qhf.CREATOR);
                            break;
                        default:
                            r4h.y(parcel, readInt27);
                            break;
                    }
                }
                r4h.m(parcel, z46);
                return new p70(aj4Var, bnhVar, veeVar, ashVar, dgfVar, ogfVar, lphVar, fhfVar, vc5Var, jifVar, tkfVar, qhfVar);
            case 27:
                int z47 = r4h.z(parcel);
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
                            str48 = r4h.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = r4h.h(parcel, readInt28);
                            break;
                        case 4:
                            r4h.l(parcel, readInt28, c3f.CREATOR);
                            break;
                        case 5:
                            arrayList16 = r4h.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = r4h.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) r4h.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = r4h.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = r4h.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = r4h.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = r4h.o(parcel, readInt28);
                            break;
                        default:
                            r4h.y(parcel, readInt28);
                            break;
                    }
                }
                r4h.m(parcel, z47);
                return new vt(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = r4h.z(parcel);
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
                        locationRequest = (LocationRequest) r4h.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = r4h.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = r4h.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = r4h.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = r4h.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = r4h.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = r4h.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = r4h.w(parcel, readInt29);
                                break;
                            default:
                                r4h.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = r4h.l(parcel, readInt29, mn2.CREATOR);
                    }
                }
                r4h.m(parcel, z48);
                return new ryf(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = r4h.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = r4h.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        r4h.y(parcel, readInt30);
                    } else {
                        str55 = r4h.h(parcel, readInt30);
                    }
                }
                r4h.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lqf[i];
            case 1:
                return new a67[i];
            case 2:
                return new gm2[i];
            case 3:
                return new oq5[i];
            case 4:
                return new lff[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new mu2[i];
            case 7:
                return new q70[i];
            case 8:
                return new ea[i];
            case 9:
                return new c67[i];
            case 10:
                return new lsf[i];
            case 11:
                return new e67[i];
            case 12:
                return new s67[i];
            case 13:
                return new btf[i];
            case 14:
                return new t67[i];
            case 15:
                return new u67[i];
            case 16:
                return new xc7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new crf[i];
            case 19:
                return new hc4[i];
            case 20:
                return new gh0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new rb6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new orf[i];
            case 25:
                return new Scope[i];
            case 26:
                return new p70[i];
            case 27:
                return new vt[i];
            case 28:
                return new ryf[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
