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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k6e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ k6e(byte b) {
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
                int z = gkf.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        gkf.y(parcel, readInt);
                    } else {
                        i = gkf.u(parcel, readInt);
                    }
                }
                gkf.m(parcel, z);
                return new e6e(i);
            case 1:
                int z2 = gkf.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = gkf.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = gkf.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = gkf.n(parcel, readInt2);
                    } else if (c != 5) {
                        gkf.y(parcel, readInt2);
                    } else {
                        z4 = gkf.n(parcel, readInt2);
                    }
                }
                gkf.m(parcel, z2);
                return new j57(j2, j3, z3, z4);
            case 2:
                int z5 = gkf.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) gkf.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = gkf.q(parcel, readInt3);
                            break;
                        case 4:
                            f = gkf.r(parcel, readInt3);
                            break;
                        case 5:
                            i = gkf.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = gkf.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = gkf.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = gkf.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = gkf.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = gkf.l(parcel, readInt3, ch8.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt3);
                            break;
                    }
                }
                gkf.m(parcel, z5);
                ml2 ml2Var = new ml2();
                ml2Var.a = latLng;
                ml2Var.b = d;
                ml2Var.c = f;
                ml2Var.d = i;
                ml2Var.e = i2;
                ml2Var.f = f2;
                ml2Var.h = z6;
                ml2Var.n = z7;
                ml2Var.r = arrayList2;
                return ml2Var;
            case 3:
                int z8 = gkf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = gkf.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = gkf.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        gkf.y(parcel, readInt4);
                    } else {
                        i = gkf.u(parcel, readInt4);
                    }
                }
                gkf.m(parcel, z8);
                return new sp5(i, str9, bArr);
            case 4:
                int z9 = gkf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) gkf.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        gkf.y(parcel, readInt5);
                    } else {
                        i = gkf.u(parcel, readInt5);
                    }
                }
                gkf.m(parcel, z9);
                return new fvd(pointFArr, i);
            case 5:
                int z10 = gkf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                iac iacVar = null;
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
                            str8 = gkf.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = gkf.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = gkf.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = gkf.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = gkf.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = gkf.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = gkf.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = gkf.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = gkf.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = gkf.l(parcel, readInt6, ked.CREATOR);
                            break;
                        case '\f':
                            iacVar = (iac) gkf.g(parcel, readInt6, iac.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = gkf.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = gkf.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = gkf.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = gkf.l(parcel, readInt6, ua6.CREATOR);
                            break;
                        case 17:
                            z11 = gkf.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = gkf.l(parcel, readInt6, stc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = gkf.l(parcel, readInt6, u3c.CREATOR);
                            break;
                        case 20:
                            arrayList9 = gkf.l(parcel, readInt6, stc.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                gkf.m(parcel, z10);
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
                commonWalletObject.w = iacVar;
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
                int z12 = gkf.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = gkf.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = gkf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = gkf.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        gkf.y(parcel, readInt7);
                    } else {
                        z13 = gkf.n(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z12);
                return new st2(i, i3, i4, z13);
            case 7:
                int z14 = gkf.z(parcel);
                fwc fwcVar = null;
                xoe xoeVar = null;
                t60 t60Var = null;
                m2f m2fVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        fwcVar = (fwc) gkf.g(parcel, readInt8, fwc.CREATOR);
                    } else if (c5 == 2) {
                        xoeVar = (xoe) gkf.g(parcel, readInt8, xoe.CREATOR);
                    } else if (c5 == 3) {
                        t60Var = (t60) gkf.g(parcel, readInt8, t60.CREATOR);
                    } else if (c5 == 4) {
                        m2fVar = (m2f) gkf.g(parcel, readInt8, m2f.CREATOR);
                    } else if (c5 != 5) {
                        gkf.y(parcel, readInt8);
                    } else {
                        str20 = gkf.h(parcel, readInt8);
                    }
                }
                gkf.m(parcel, z14);
                return new s60(fwcVar, xoeVar, t60Var, m2fVar, str20);
            case 8:
                int z15 = gkf.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = gkf.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = gkf.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = gkf.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = gkf.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        gkf.y(parcel, readInt9);
                    } else {
                        j6 = gkf.w(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = gkf.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                c67 c67Var = null;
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
                            mediaInfo = (MediaInfo) gkf.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            c67Var = (c67) gkf.g(parcel, readInt10, c67.CREATOR);
                            break;
                        case 4:
                            bool = gkf.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = gkf.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = gkf.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = gkf.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = gkf.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = gkf.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = gkf.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = gkf.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = gkf.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = gkf.w(parcel, readInt10);
                            break;
                        default:
                            gkf.y(parcel, readInt10);
                            break;
                    }
                }
                gkf.m(parcel, z16);
                Pattern pattern = vf1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new l57(mediaInfo, c67Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new l57(mediaInfo, c67Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = gkf.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        gkf.y(parcel, readInt11);
                    } else {
                        i = gkf.u(parcel, readInt11);
                    }
                }
                gkf.m(parcel, z17);
                return new e8e(i);
            case 11:
                int z18 = gkf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = gkf.l(parcel, readInt12, wid.CREATOR);
                    } else if (c7 == 3) {
                        bundle = gkf.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        gkf.y(parcel, readInt12);
                    } else {
                        i = gkf.u(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z18);
                return new n57(arrayList, bundle, i);
            case 12:
                int z19 = gkf.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = gkf.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = gkf.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = gkf.l(parcel, readInt13, n57.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = gkf.l(parcel, readInt13, wid.CREATOR);
                    } else if (c8 != 6) {
                        gkf.y(parcel, readInt13);
                    } else {
                        d = gkf.q(parcel, readInt13);
                    }
                }
                gkf.m(parcel, z19);
                b67 b67Var = new b67();
                b67Var.a = i;
                b67Var.b = str7;
                b67Var.c = arrayList10;
                b67Var.d = arrayList11;
                b67Var.e = d;
                return b67Var;
            case 13:
                int z20 = gkf.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = gkf.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = gkf.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = gkf.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = gkf.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        gkf.y(parcel, readInt14);
                    } else {
                        z24 = gkf.n(parcel, readInt14);
                    }
                }
                gkf.m(parcel, z20);
                return new t8e(i5, z21, z22, z23, z24);
            case 14:
                int z25 = gkf.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                b67 b67Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = gkf.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = gkf.h(parcel, readInt15);
                            break;
                        case 4:
                            i = gkf.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = gkf.h(parcel, readInt15);
                            break;
                        case 6:
                            b67Var2 = (b67) gkf.g(parcel, readInt15, b67.CREATOR);
                            break;
                        case 7:
                            i6 = gkf.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = gkf.l(parcel, readInt15, d67.CREATOR);
                            break;
                        case '\t':
                            i7 = gkf.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = gkf.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = gkf.n(parcel, readInt15);
                            break;
                        default:
                            gkf.y(parcel, readInt15);
                            break;
                    }
                }
                gkf.m(parcel, z25);
                c67 c67Var2 = new c67();
                c67Var2.a = str6;
                c67Var2.b = str28;
                c67Var2.c = i;
                c67Var2.d = str29;
                c67Var2.e = b67Var2;
                c67Var2.f = i6;
                c67Var2.h = arrayList12;
                c67Var2.n = i7;
                c67Var2.r = j;
                c67Var2.s = z26;
                return c67Var2;
            case 15:
                int z27 = gkf.z(parcel);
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
                            mediaInfo2 = (MediaInfo) gkf.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = gkf.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = gkf.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = gkf.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = gkf.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = gkf.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = gkf.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = gkf.h(parcel, readInt16);
                            break;
                        default:
                            gkf.y(parcel, readInt16);
                            break;
                    }
                }
                gkf.m(parcel, z27);
                return new d67(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = gkf.z(parcel);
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
                ezc ezcVar = null;
                j57 j57Var = null;
                c67 c67Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) gkf.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = gkf.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = gkf.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = gkf.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = gkf.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = gkf.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = gkf.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = gkf.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = gkf.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = gkf.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = gkf.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = gkf.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = gkf.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = gkf.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = gkf.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = gkf.l(parcel, readInt17, d67.CREATOR);
                            break;
                        case 18:
                            z31 = gkf.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) gkf.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            ezcVar = (ezc) gkf.g(parcel, readInt17, ezc.CREATOR);
                            break;
                        case 21:
                            j57Var = (j57) gkf.g(parcel, readInt17, j57.CREATOR);
                            break;
                        case 22:
                            c67Var3 = (c67) gkf.g(parcel, readInt17, c67.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt17);
                            break;
                    }
                }
                gkf.m(parcel, z29);
                return new gc7(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, ezcVar, j57Var, c67Var3);
            case 17:
                int z32 = gkf.z(parcel);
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
                            j12 = gkf.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = gkf.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = gkf.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = gkf.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = gkf.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = gkf.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = gkf.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = gkf.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = gkf.h(parcel, readInt18);
                            break;
                        default:
                            gkf.y(parcel, readInt18);
                            break;
                    }
                }
                gkf.m(parcel, z32);
                Pattern pattern2 = vf1.a;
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
                int z33 = gkf.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = gkf.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = gkf.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        gkf.y(parcel, readInt19);
                    } else {
                        j13 = gkf.w(parcel, readInt19);
                    }
                }
                gkf.m(parcel, z33);
                return new v6e(j13, j14, z34);
            case 19:
                int z35 = gkf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        gkf.y(parcel, readInt20);
                    } else {
                        str5 = gkf.h(parcel, readInt20);
                    }
                }
                gkf.m(parcel, z35);
                jb4 jb4Var = new jb4();
                jb4Var.a = str5;
                return jb4Var;
            case 20:
                int z36 = gkf.z(parcel);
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
                            i = gkf.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = gkf.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = gkf.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = gkf.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = gkf.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = gkf.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = gkf.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = gkf.h(parcel, readInt21);
                            break;
                        default:
                            gkf.y(parcel, readInt21);
                            break;
                    }
                }
                gkf.m(parcel, z36);
                ig0 ig0Var = new ig0();
                ig0Var.a = i;
                ig0Var.b = i17;
                ig0Var.c = i18;
                ig0Var.d = i19;
                ig0Var.e = i20;
                ig0Var.f = i21;
                ig0Var.h = z37;
                ig0Var.n = str4;
                return ig0Var;
            case 21:
                int z38 = gkf.z(parcel);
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
                fvd[] fvdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = gkf.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = gkf.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = gkf.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = gkf.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = gkf.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = gkf.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = gkf.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = gkf.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) gkf.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = gkf.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = gkf.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = gkf.r(parcel, readInt22);
                            break;
                        case '\r':
                            fvdVarArr = (fvd[]) gkf.k(parcel, readInt22, fvd.CREATOR);
                            break;
                        case 14:
                            f5 = gkf.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = gkf.r(parcel, readInt22);
                            break;
                        default:
                            gkf.y(parcel, readInt22);
                            break;
                    }
                }
                gkf.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, fvdVarArr, f13);
            case 22:
                int z39 = gkf.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = gkf.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        gkf.y(parcel, readInt23);
                    } else {
                        str37 = gkf.h(parcel, readInt23);
                    }
                }
                gkf.m(parcel, z39);
                ta6 ta6Var = new ta6();
                ta6Var.a = str3;
                ta6Var.b = str37;
                return ta6Var;
            case 23:
                int z40 = gkf.z(parcel);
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
                            str38 = gkf.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = gkf.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = gkf.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = gkf.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = gkf.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = gkf.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = gkf.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = gkf.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = gkf.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = gkf.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = gkf.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = gkf.j(parcel, readInt24);
                            break;
                        default:
                            gkf.y(parcel, readInt24);
                            break;
                    }
                }
                gkf.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = gkf.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                q1e q1eVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = gkf.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = gkf.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = gkf.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = gkf.h(parcel, readInt25);
                            break;
                        case 5:
                            q1eVar = (q1e) gkf.g(parcel, readInt25, q1e.CREATOR);
                            break;
                        case 6:
                            str47 = gkf.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = gkf.a(parcel, readInt25);
                            break;
                        default:
                            gkf.y(parcel, readInt25);
                            break;
                    }
                }
                gkf.m(parcel, z44);
                return new h7e(str43, str44, str45, str46, q1eVar, str47, bundle2);
            case 25:
                int z45 = gkf.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = gkf.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        gkf.y(parcel, readInt26);
                    } else {
                        str2 = gkf.h(parcel, readInt26);
                    }
                }
                gkf.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = gkf.z(parcel);
                ei4 ei4Var = null;
                y2g y2gVar = null;
                uuc uucVar = null;
                w7g w7gVar = null;
                xvd xvdVar = null;
                iwd iwdVar = null;
                h5g h5gVar = null;
                zwd zwdVar = null;
                tb5 tb5Var = null;
                dyd dydVar = null;
                n0e n0eVar = null;
                kxd kxdVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            ei4Var = (ei4) gkf.g(parcel, readInt27, ei4.CREATOR);
                            break;
                        case 3:
                            y2gVar = (y2g) gkf.g(parcel, readInt27, y2g.CREATOR);
                            break;
                        case 4:
                            uucVar = (uuc) gkf.g(parcel, readInt27, uuc.CREATOR);
                            break;
                        case 5:
                            w7gVar = (w7g) gkf.g(parcel, readInt27, w7g.CREATOR);
                            break;
                        case 6:
                            xvdVar = (xvd) gkf.g(parcel, readInt27, xvd.CREATOR);
                            break;
                        case 7:
                            iwdVar = (iwd) gkf.g(parcel, readInt27, iwd.CREATOR);
                            break;
                        case '\b':
                            h5gVar = (h5g) gkf.g(parcel, readInt27, h5g.CREATOR);
                            break;
                        case '\t':
                            zwdVar = (zwd) gkf.g(parcel, readInt27, zwd.CREATOR);
                            break;
                        case '\n':
                            tb5Var = (tb5) gkf.g(parcel, readInt27, tb5.CREATOR);
                            break;
                        case 11:
                            dydVar = (dyd) gkf.g(parcel, readInt27, dyd.CREATOR);
                            break;
                        case '\f':
                            n0eVar = (n0e) gkf.g(parcel, readInt27, n0e.CREATOR);
                            break;
                        case '\r':
                            kxdVar = (kxd) gkf.g(parcel, readInt27, kxd.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt27);
                            break;
                    }
                }
                gkf.m(parcel, z46);
                return new r60(ei4Var, y2gVar, uucVar, w7gVar, xvdVar, iwdVar, h5gVar, zwdVar, tb5Var, dydVar, n0eVar, kxdVar);
            case 27:
                int z47 = gkf.z(parcel);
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
                            str48 = gkf.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = gkf.h(parcel, readInt28);
                            break;
                        case 4:
                            gkf.l(parcel, readInt28, wid.CREATOR);
                            break;
                        case 5:
                            arrayList16 = gkf.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = gkf.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) gkf.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = gkf.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = gkf.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = gkf.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = gkf.o(parcel, readInt28);
                            break;
                        default:
                            gkf.y(parcel, readInt28);
                            break;
                    }
                }
                gkf.m(parcel, z47);
                return new ws(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = gkf.z(parcel);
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
                        locationRequest = (LocationRequest) gkf.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = gkf.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = gkf.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = gkf.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = gkf.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = gkf.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = gkf.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = gkf.w(parcel, readInt29);
                                break;
                            default:
                                gkf.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = gkf.l(parcel, readInt29, sm2.CREATOR);
                    }
                }
                gkf.m(parcel, z48);
                return new kee(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = gkf.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = gkf.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        gkf.y(parcel, readInt30);
                    } else {
                        str55 = gkf.h(parcel, readInt30);
                    }
                }
                gkf.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new e6e[i];
            case 1:
                return new j57[i];
            case 2:
                return new ml2[i];
            case 3:
                return new sp5[i];
            case 4:
                return new fvd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new st2[i];
            case 7:
                return new s60[i];
            case 8:
                return new ea[i];
            case 9:
                return new l57[i];
            case 10:
                return new e8e[i];
            case 11:
                return new n57[i];
            case 12:
                return new b67[i];
            case 13:
                return new t8e[i];
            case 14:
                return new c67[i];
            case 15:
                return new d67[i];
            case 16:
                return new gc7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new v6e[i];
            case 19:
                return new jb4[i];
            case 20:
                return new ig0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new ta6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new h7e[i];
            case 25:
                return new Scope[i];
            case 26:
                return new r60[i];
            case 27:
                return new ws[i];
            case 28:
                return new kee[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
