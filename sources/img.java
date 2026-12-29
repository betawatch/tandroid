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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class img implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ img(byte b) {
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
                int z = m0i.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        m0i.y(parcel, readInt);
                    } else {
                        i = m0i.u(parcel, readInt);
                    }
                }
                m0i.m(parcel, z);
                return new cmg(i);
            case 1:
                int z2 = m0i.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = m0i.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = m0i.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = m0i.n(parcel, readInt2);
                    } else if (c != 5) {
                        m0i.y(parcel, readInt2);
                    } else {
                        z4 = m0i.n(parcel, readInt2);
                    }
                }
                m0i.m(parcel, z2);
                return new x07(j2, j3, z3, z4);
            case 2:
                int z5 = m0i.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) m0i.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = m0i.q(parcel, readInt3);
                            break;
                        case 4:
                            f = m0i.r(parcel, readInt3);
                            break;
                        case 5:
                            i = m0i.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = m0i.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = m0i.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = m0i.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = m0i.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = m0i.l(parcel, readInt3, dc8.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt3);
                            break;
                    }
                }
                m0i.m(parcel, z5);
                uj2 uj2Var = new uj2();
                uj2Var.a = latLng;
                uj2Var.b = d;
                uj2Var.c = f;
                uj2Var.d = i;
                uj2Var.e = i2;
                uj2Var.f = f2;
                uj2Var.h = z6;
                uj2Var.n = z7;
                uj2Var.r = arrayList2;
                return uj2Var;
            case 3:
                int z8 = m0i.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = m0i.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = m0i.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        m0i.y(parcel, readInt4);
                    } else {
                        i = m0i.u(parcel, readInt4);
                    }
                }
                m0i.m(parcel, z8);
                return new el5(i, str9, bArr);
            case 4:
                int z9 = m0i.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) m0i.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        m0i.y(parcel, readInt5);
                    } else {
                        i = m0i.u(parcel, readInt5);
                    }
                }
                m0i.m(parcel, z9);
                return new abg(pointFArr, i);
            case 5:
                int z10 = m0i.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                rpe rpeVar = null;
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
                            str8 = m0i.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = m0i.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = m0i.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = m0i.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = m0i.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = m0i.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = m0i.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = m0i.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = m0i.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = m0i.l(parcel, readInt6, muf.CREATOR);
                            break;
                        case '\f':
                            rpeVar = (rpe) m0i.g(parcel, readInt6, rpe.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = m0i.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = m0i.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = m0i.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = m0i.l(parcel, readInt6, x56.CREATOR);
                            break;
                        case 17:
                            z11 = m0i.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = m0i.l(parcel, readInt6, n9f.CREATOR);
                            break;
                        case 19:
                            arrayList8 = m0i.l(parcel, readInt6, ije.CREATOR);
                            break;
                        case 20:
                            arrayList9 = m0i.l(parcel, readInt6, n9f.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                m0i.m(parcel, z10);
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
                commonWalletObject.w = rpeVar;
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
                int z12 = m0i.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = m0i.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = m0i.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = m0i.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        m0i.y(parcel, readInt7);
                    } else {
                        z13 = m0i.n(parcel, readInt7);
                    }
                }
                m0i.m(parcel, z12);
                return new zr2(i, i3, i4, z13);
            case 7:
                int z14 = m0i.z(parcel);
                bcf bcfVar = null;
                u4h u4hVar = null;
                b70 b70Var = null;
                gih gihVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        bcfVar = (bcf) m0i.g(parcel, readInt8, bcf.CREATOR);
                    } else if (c5 == 2) {
                        u4hVar = (u4h) m0i.g(parcel, readInt8, u4h.CREATOR);
                    } else if (c5 == 3) {
                        b70Var = (b70) m0i.g(parcel, readInt8, b70.CREATOR);
                    } else if (c5 == 4) {
                        gihVar = (gih) m0i.g(parcel, readInt8, gih.CREATOR);
                    } else if (c5 != 5) {
                        m0i.y(parcel, readInt8);
                    } else {
                        str20 = m0i.h(parcel, readInt8);
                    }
                }
                m0i.m(parcel, z14);
                return new a70(bcfVar, u4hVar, b70Var, gihVar, str20);
            case 8:
                int z15 = m0i.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = m0i.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = m0i.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = m0i.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = m0i.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        m0i.y(parcel, readInt9);
                    } else {
                        j6 = m0i.w(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z15);
                return new ca(j4, j5, str21, str22, j6);
            case 9:
                int z16 = m0i.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                r17 r17Var = null;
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
                            mediaInfo = (MediaInfo) m0i.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            r17Var = (r17) m0i.g(parcel, readInt10, r17.CREATOR);
                            break;
                        case 4:
                            bool = m0i.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = m0i.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = m0i.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = m0i.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = m0i.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = m0i.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = m0i.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = m0i.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = m0i.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = m0i.w(parcel, readInt10);
                            break;
                        default:
                            m0i.y(parcel, readInt10);
                            break;
                    }
                }
                m0i.m(parcel, z16);
                Pattern pattern = hf1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new z07(mediaInfo, r17Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new z07(mediaInfo, r17Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = m0i.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        m0i.y(parcel, readInt11);
                    } else {
                        i = m0i.u(parcel, readInt11);
                    }
                }
                m0i.m(parcel, z17);
                return new cog(i);
            case 11:
                int z18 = m0i.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = m0i.l(parcel, readInt12, xyf.CREATOR);
                    } else if (c7 == 3) {
                        bundle = m0i.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        m0i.y(parcel, readInt12);
                    } else {
                        i = m0i.u(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z18);
                return new b17(arrayList, bundle, i);
            case 12:
                int z19 = m0i.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = m0i.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = m0i.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = m0i.l(parcel, readInt13, b17.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = m0i.l(parcel, readInt13, xyf.CREATOR);
                    } else if (c8 != 6) {
                        m0i.y(parcel, readInt13);
                    } else {
                        d = m0i.q(parcel, readInt13);
                    }
                }
                m0i.m(parcel, z19);
                q17 q17Var = new q17();
                q17Var.a = i;
                q17Var.b = str7;
                q17Var.c = arrayList10;
                q17Var.d = arrayList11;
                q17Var.e = d;
                return q17Var;
            case 13:
                int z20 = m0i.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = m0i.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = m0i.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = m0i.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = m0i.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        m0i.y(parcel, readInt14);
                    } else {
                        z24 = m0i.n(parcel, readInt14);
                    }
                }
                m0i.m(parcel, z20);
                return new rog(i5, z21, z22, z23, z24);
            case 14:
                int z25 = m0i.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                q17 q17Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = m0i.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = m0i.h(parcel, readInt15);
                            break;
                        case 4:
                            i = m0i.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = m0i.h(parcel, readInt15);
                            break;
                        case 6:
                            q17Var2 = (q17) m0i.g(parcel, readInt15, q17.CREATOR);
                            break;
                        case 7:
                            i6 = m0i.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = m0i.l(parcel, readInt15, s17.CREATOR);
                            break;
                        case '\t':
                            i7 = m0i.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = m0i.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = m0i.n(parcel, readInt15);
                            break;
                        default:
                            m0i.y(parcel, readInt15);
                            break;
                    }
                }
                m0i.m(parcel, z25);
                r17 r17Var2 = new r17();
                r17Var2.a = str6;
                r17Var2.b = str28;
                r17Var2.c = i;
                r17Var2.d = str29;
                r17Var2.e = q17Var2;
                r17Var2.f = i6;
                r17Var2.h = arrayList12;
                r17Var2.n = i7;
                r17Var2.r = j;
                r17Var2.s = z26;
                return r17Var2;
            case 15:
                int z27 = m0i.z(parcel);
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
                            mediaInfo2 = (MediaInfo) m0i.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = m0i.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = m0i.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = m0i.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = m0i.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = m0i.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = m0i.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = m0i.h(parcel, readInt16);
                            break;
                        default:
                            m0i.y(parcel, readInt16);
                            break;
                    }
                }
                m0i.m(parcel, z27);
                return new s17(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = m0i.z(parcel);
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
                bff bffVar = null;
                x07 x07Var = null;
                r17 r17Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) m0i.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = m0i.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = m0i.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = m0i.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = m0i.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = m0i.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = m0i.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = m0i.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = m0i.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = m0i.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = m0i.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = m0i.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = m0i.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = m0i.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = m0i.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = m0i.l(parcel, readInt17, s17.CREATOR);
                            break;
                        case 18:
                            z31 = m0i.n(parcel, readInt17);
                            break;
                        case 19:
                            caVar = (ca) m0i.g(parcel, readInt17, ca.CREATOR);
                            break;
                        case 20:
                            bffVar = (bff) m0i.g(parcel, readInt17, bff.CREATOR);
                            break;
                        case 21:
                            x07Var = (x07) m0i.g(parcel, readInt17, x07.CREATOR);
                            break;
                        case 22:
                            r17Var3 = (r17) m0i.g(parcel, readInt17, r17.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt17);
                            break;
                    }
                }
                m0i.m(parcel, z29);
                return new v77(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, caVar, bffVar, x07Var, r17Var3);
            case 17:
                int z32 = m0i.z(parcel);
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
                            j12 = m0i.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = m0i.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = m0i.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = m0i.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = m0i.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = m0i.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = m0i.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = m0i.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = m0i.h(parcel, readInt18);
                            break;
                        default:
                            m0i.y(parcel, readInt18);
                            break;
                    }
                }
                m0i.m(parcel, z32);
                Pattern pattern2 = hf1.a;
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
                int z33 = m0i.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = m0i.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = m0i.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        m0i.y(parcel, readInt19);
                    } else {
                        j13 = m0i.w(parcel, readInt19);
                    }
                }
                m0i.m(parcel, z33);
                return new tmg(j13, j14, z34);
            case 19:
                int z35 = m0i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        m0i.y(parcel, readInt20);
                    } else {
                        str5 = m0i.h(parcel, readInt20);
                    }
                }
                m0i.m(parcel, z35);
                u84 u84Var = new u84();
                u84Var.a = str5;
                return u84Var;
            case 20:
                int z36 = m0i.z(parcel);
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
                            i = m0i.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = m0i.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = m0i.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = m0i.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = m0i.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = m0i.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = m0i.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = m0i.h(parcel, readInt21);
                            break;
                        default:
                            m0i.y(parcel, readInt21);
                            break;
                    }
                }
                m0i.m(parcel, z36);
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
                int z38 = m0i.z(parcel);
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
                abg[] abgVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = m0i.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = m0i.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = m0i.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = m0i.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = m0i.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = m0i.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = m0i.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = m0i.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) m0i.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = m0i.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = m0i.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = m0i.r(parcel, readInt22);
                            break;
                        case '\r':
                            abgVarArr = (abg[]) m0i.k(parcel, readInt22, abg.CREATOR);
                            break;
                        case 14:
                            f5 = m0i.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = m0i.r(parcel, readInt22);
                            break;
                        default:
                            m0i.y(parcel, readInt22);
                            break;
                    }
                }
                m0i.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, abgVarArr, f13);
            case 22:
                int z39 = m0i.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = m0i.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        m0i.y(parcel, readInt23);
                    } else {
                        str37 = m0i.h(parcel, readInt23);
                    }
                }
                m0i.m(parcel, z39);
                w56 w56Var = new w56();
                w56Var.a = str3;
                w56Var.b = str37;
                return w56Var;
            case 23:
                int z40 = m0i.z(parcel);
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
                            str38 = m0i.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = m0i.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = m0i.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = m0i.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = m0i.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = m0i.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = m0i.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = m0i.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = m0i.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = m0i.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = m0i.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = m0i.j(parcel, readInt24);
                            break;
                        default:
                            m0i.y(parcel, readInt24);
                            break;
                    }
                }
                m0i.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = m0i.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                nhg nhgVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = m0i.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = m0i.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = m0i.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = m0i.h(parcel, readInt25);
                            break;
                        case 5:
                            nhgVar = (nhg) m0i.g(parcel, readInt25, nhg.CREATOR);
                            break;
                        case 6:
                            str47 = m0i.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = m0i.a(parcel, readInt25);
                            break;
                        default:
                            m0i.y(parcel, readInt25);
                            break;
                    }
                }
                m0i.m(parcel, z44);
                return new fng(str43, str44, str45, str46, nhgVar, str47, bundle2);
            case 25:
                int z45 = m0i.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = m0i.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        m0i.y(parcel, readInt26);
                    } else {
                        str2 = m0i.h(parcel, readInt26);
                    }
                }
                m0i.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = m0i.z(parcel);
                jf4 jf4Var = null;
                sii siiVar = null;
                oaf oafVar = null;
                qni qniVar = null;
                tbg tbgVar = null;
                ecg ecgVar = null;
                bli bliVar = null;
                vcg vcgVar = null;
                u85 u85Var = null;
                zdg zdgVar = null;
                kgg kggVar = null;
                gdg gdgVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            jf4Var = (jf4) m0i.g(parcel, readInt27, jf4.CREATOR);
                            break;
                        case 3:
                            siiVar = (sii) m0i.g(parcel, readInt27, sii.CREATOR);
                            break;
                        case 4:
                            oafVar = (oaf) m0i.g(parcel, readInt27, oaf.CREATOR);
                            break;
                        case 5:
                            qniVar = (qni) m0i.g(parcel, readInt27, qni.CREATOR);
                            break;
                        case 6:
                            tbgVar = (tbg) m0i.g(parcel, readInt27, tbg.CREATOR);
                            break;
                        case 7:
                            ecgVar = (ecg) m0i.g(parcel, readInt27, ecg.CREATOR);
                            break;
                        case '\b':
                            bliVar = (bli) m0i.g(parcel, readInt27, bli.CREATOR);
                            break;
                        case '\t':
                            vcgVar = (vcg) m0i.g(parcel, readInt27, vcg.CREATOR);
                            break;
                        case '\n':
                            u85Var = (u85) m0i.g(parcel, readInt27, u85.CREATOR);
                            break;
                        case 11:
                            zdgVar = (zdg) m0i.g(parcel, readInt27, zdg.CREATOR);
                            break;
                        case '\f':
                            kggVar = (kgg) m0i.g(parcel, readInt27, kgg.CREATOR);
                            break;
                        case '\r':
                            gdgVar = (gdg) m0i.g(parcel, readInt27, gdg.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt27);
                            break;
                    }
                }
                m0i.m(parcel, z46);
                return new z60(jf4Var, siiVar, oafVar, qniVar, tbgVar, ecgVar, bliVar, vcgVar, u85Var, zdgVar, kggVar, gdgVar);
            case 27:
                int z47 = m0i.z(parcel);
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
                            str48 = m0i.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = m0i.h(parcel, readInt28);
                            break;
                        case 4:
                            m0i.l(parcel, readInt28, xyf.CREATOR);
                            break;
                        case 5:
                            arrayList16 = m0i.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = m0i.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) m0i.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = m0i.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = m0i.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = m0i.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = m0i.o(parcel, readInt28);
                            break;
                        default:
                            m0i.y(parcel, readInt28);
                            break;
                    }
                }
                m0i.m(parcel, z47);
                return new ht(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = m0i.z(parcel);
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
                        locationRequest = (LocationRequest) m0i.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = m0i.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = m0i.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = m0i.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = m0i.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = m0i.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = m0i.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = m0i.w(parcel, readInt29);
                                break;
                            default:
                                m0i.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = m0i.l(parcel, readInt29, yk2.CREATOR);
                    }
                }
                m0i.m(parcel, z48);
                return new iug(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = m0i.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = m0i.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        m0i.y(parcel, readInt30);
                    } else {
                        str55 = m0i.h(parcel, readInt30);
                    }
                }
                m0i.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new cmg[i];
            case 1:
                return new x07[i];
            case 2:
                return new uj2[i];
            case 3:
                return new el5[i];
            case 4:
                return new abg[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new zr2[i];
            case 7:
                return new a70[i];
            case 8:
                return new ca[i];
            case 9:
                return new z07[i];
            case 10:
                return new cog[i];
            case 11:
                return new b17[i];
            case 12:
                return new q17[i];
            case 13:
                return new rog[i];
            case 14:
                return new r17[i];
            case 15:
                return new s17[i];
            case 16:
                return new v77[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new tmg[i];
            case 19:
                return new u84[i];
            case 20:
                return new ng0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new w56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new fng[i];
            case 25:
                return new Scope[i];
            case 26:
                return new z60[i];
            case 27:
                return new ht[i];
            case 28:
                return new iug[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
