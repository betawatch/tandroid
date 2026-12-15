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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bwd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ bwd(byte b) {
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
                int z = n9f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        n9f.y(parcel, readInt);
                    } else {
                        i = n9f.u(parcel, readInt);
                    }
                }
                n9f.m(parcel, z);
                return new vvd(i);
            case 1:
                int z2 = n9f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = n9f.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = n9f.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = n9f.n(parcel, readInt2);
                    } else if (c != 5) {
                        n9f.y(parcel, readInt2);
                    } else {
                        z4 = n9f.n(parcel, readInt2);
                    }
                }
                n9f.m(parcel, z2);
                return new oz6(j2, j3, z3, z4);
            case 2:
                int z5 = n9f.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) n9f.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = n9f.q(parcel, readInt3);
                            break;
                        case 4:
                            f = n9f.r(parcel, readInt3);
                            break;
                        case 5:
                            i = n9f.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = n9f.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = n9f.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = n9f.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = n9f.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = n9f.l(parcel, readInt3, ja8.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt3);
                            break;
                    }
                }
                n9f.m(parcel, z5);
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
                int z8 = n9f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = n9f.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = n9f.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        n9f.y(parcel, readInt4);
                    } else {
                        i = n9f.u(parcel, readInt4);
                    }
                }
                n9f.m(parcel, z8);
                return new yk5(i, str9, bArr);
            case 4:
                int z9 = n9f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) n9f.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        n9f.y(parcel, readInt5);
                    } else {
                        i = n9f.u(parcel, readInt5);
                    }
                }
                n9f.m(parcel, z9);
                return new pkd(pointFArr, i);
            case 5:
                int z10 = n9f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                y1c y1cVar = null;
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
                            str8 = n9f.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = n9f.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = n9f.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = n9f.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = n9f.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = n9f.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = n9f.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = n9f.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = n9f.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = n9f.l(parcel, readInt6, a4d.CREATOR);
                            break;
                        case '\f':
                            y1cVar = (y1c) n9f.g(parcel, readInt6, y1c.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = n9f.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = n9f.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = n9f.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = n9f.l(parcel, readInt6, n56.CREATOR);
                            break;
                        case 17:
                            z11 = n9f.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = n9f.l(parcel, readInt6, ykc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = n9f.l(parcel, readInt6, rvb.CREATOR);
                            break;
                        case 20:
                            arrayList9 = n9f.l(parcel, readInt6, ykc.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                n9f.m(parcel, z10);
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
                commonWalletObject.w = y1cVar;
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
                int z12 = n9f.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = n9f.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = n9f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = n9f.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        n9f.y(parcel, readInt7);
                    } else {
                        z13 = n9f.n(parcel, readInt7);
                    }
                }
                n9f.m(parcel, z12);
                return new ns2(i, i3, i4, z13);
            case 7:
                int z14 = n9f.z(parcel);
                gnc gncVar = null;
                pee peeVar = null;
                i60 i60Var = null;
                dse dseVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        gncVar = (gnc) n9f.g(parcel, readInt8, gnc.CREATOR);
                    } else if (c5 == 2) {
                        peeVar = (pee) n9f.g(parcel, readInt8, pee.CREATOR);
                    } else if (c5 == 3) {
                        i60Var = (i60) n9f.g(parcel, readInt8, i60.CREATOR);
                    } else if (c5 == 4) {
                        dseVar = (dse) n9f.g(parcel, readInt8, dse.CREATOR);
                    } else if (c5 != 5) {
                        n9f.y(parcel, readInt8);
                    } else {
                        str20 = n9f.h(parcel, readInt8);
                    }
                }
                n9f.m(parcel, z14);
                return new h60(gncVar, peeVar, i60Var, dseVar, str20);
            case 8:
                int z15 = n9f.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = n9f.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = n9f.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = n9f.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = n9f.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        n9f.y(parcel, readInt9);
                    } else {
                        j6 = n9f.w(parcel, readInt9);
                    }
                }
                n9f.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = n9f.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                j07 j07Var = null;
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
                            mediaInfo = (MediaInfo) n9f.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j07Var = (j07) n9f.g(parcel, readInt10, j07.CREATOR);
                            break;
                        case 4:
                            bool = n9f.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = n9f.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = n9f.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = n9f.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = n9f.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = n9f.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = n9f.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = n9f.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = n9f.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = n9f.w(parcel, readInt10);
                            break;
                        default:
                            n9f.y(parcel, readInt10);
                            break;
                    }
                }
                n9f.m(parcel, z16);
                Pattern pattern = ef1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new qz6(mediaInfo, j07Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new qz6(mediaInfo, j07Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = n9f.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        n9f.y(parcel, readInt11);
                    } else {
                        i = n9f.u(parcel, readInt11);
                    }
                }
                n9f.m(parcel, z17);
                return new vxd(i);
            case 11:
                int z18 = n9f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = n9f.l(parcel, readInt12, o8d.CREATOR);
                    } else if (c7 == 3) {
                        bundle = n9f.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        n9f.y(parcel, readInt12);
                    } else {
                        i = n9f.u(parcel, readInt12);
                    }
                }
                n9f.m(parcel, z18);
                return new sz6(arrayList, bundle, i);
            case 12:
                int z19 = n9f.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = n9f.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = n9f.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = n9f.l(parcel, readInt13, sz6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = n9f.l(parcel, readInt13, o8d.CREATOR);
                    } else if (c8 != 6) {
                        n9f.y(parcel, readInt13);
                    } else {
                        d = n9f.q(parcel, readInt13);
                    }
                }
                n9f.m(parcel, z19);
                i07 i07Var = new i07();
                i07Var.a = i;
                i07Var.b = str7;
                i07Var.c = arrayList10;
                i07Var.d = arrayList11;
                i07Var.e = d;
                return i07Var;
            case 13:
                int z20 = n9f.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = n9f.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = n9f.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = n9f.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = n9f.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        n9f.y(parcel, readInt14);
                    } else {
                        z24 = n9f.n(parcel, readInt14);
                    }
                }
                n9f.m(parcel, z20);
                return new lyd(i5, z21, z22, z23, z24);
            case 14:
                int z25 = n9f.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                i07 i07Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = n9f.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = n9f.h(parcel, readInt15);
                            break;
                        case 4:
                            i = n9f.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = n9f.h(parcel, readInt15);
                            break;
                        case 6:
                            i07Var2 = (i07) n9f.g(parcel, readInt15, i07.CREATOR);
                            break;
                        case 7:
                            i6 = n9f.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = n9f.l(parcel, readInt15, k07.CREATOR);
                            break;
                        case '\t':
                            i7 = n9f.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = n9f.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = n9f.n(parcel, readInt15);
                            break;
                        default:
                            n9f.y(parcel, readInt15);
                            break;
                    }
                }
                n9f.m(parcel, z25);
                j07 j07Var2 = new j07();
                j07Var2.a = str6;
                j07Var2.b = str28;
                j07Var2.c = i;
                j07Var2.d = str29;
                j07Var2.e = i07Var2;
                j07Var2.f = i6;
                j07Var2.h = arrayList12;
                j07Var2.n = i7;
                j07Var2.r = j;
                j07Var2.s = z26;
                return j07Var2;
            case 15:
                int z27 = n9f.z(parcel);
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
                            mediaInfo2 = (MediaInfo) n9f.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = n9f.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = n9f.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = n9f.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = n9f.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = n9f.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = n9f.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = n9f.h(parcel, readInt16);
                            break;
                        default:
                            n9f.y(parcel, readInt16);
                            break;
                    }
                }
                n9f.m(parcel, z27);
                return new k07(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = n9f.z(parcel);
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
                mpc mpcVar = null;
                oz6 oz6Var = null;
                j07 j07Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) n9f.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = n9f.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = n9f.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = n9f.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = n9f.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = n9f.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = n9f.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = n9f.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = n9f.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = n9f.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = n9f.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = n9f.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = n9f.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = n9f.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = n9f.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = n9f.l(parcel, readInt17, k07.CREATOR);
                            break;
                        case 18:
                            z31 = n9f.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) n9f.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            mpcVar = (mpc) n9f.g(parcel, readInt17, mpc.CREATOR);
                            break;
                        case 21:
                            oz6Var = (oz6) n9f.g(parcel, readInt17, oz6.CREATOR);
                            break;
                        case 22:
                            j07Var3 = (j07) n9f.g(parcel, readInt17, j07.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt17);
                            break;
                    }
                }
                n9f.m(parcel, z29);
                return new o67(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, mpcVar, oz6Var, j07Var3);
            case 17:
                int z32 = n9f.z(parcel);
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
                            j12 = n9f.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = n9f.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = n9f.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = n9f.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = n9f.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = n9f.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = n9f.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = n9f.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = n9f.h(parcel, readInt18);
                            break;
                        default:
                            n9f.y(parcel, readInt18);
                            break;
                    }
                }
                n9f.m(parcel, z32);
                Pattern pattern2 = ef1.a;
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
                int z33 = n9f.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = n9f.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = n9f.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        n9f.y(parcel, readInt19);
                    } else {
                        j13 = n9f.w(parcel, readInt19);
                    }
                }
                n9f.m(parcel, z33);
                return new mwd(j13, j14, z34);
            case 19:
                int z35 = n9f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        n9f.y(parcel, readInt20);
                    } else {
                        str5 = n9f.h(parcel, readInt20);
                    }
                }
                n9f.m(parcel, z35);
                m84 m84Var = new m84();
                m84Var.a = str5;
                return m84Var;
            case 20:
                int z36 = n9f.z(parcel);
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
                            i = n9f.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = n9f.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = n9f.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = n9f.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = n9f.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = n9f.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = n9f.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = n9f.h(parcel, readInt21);
                            break;
                        default:
                            n9f.y(parcel, readInt21);
                            break;
                    }
                }
                n9f.m(parcel, z36);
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
                int z38 = n9f.z(parcel);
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
                pkd[] pkdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = n9f.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = n9f.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = n9f.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = n9f.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = n9f.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = n9f.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = n9f.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = n9f.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) n9f.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = n9f.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = n9f.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = n9f.r(parcel, readInt22);
                            break;
                        case '\r':
                            pkdVarArr = (pkd[]) n9f.k(parcel, readInt22, pkd.CREATOR);
                            break;
                        case 14:
                            f5 = n9f.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = n9f.r(parcel, readInt22);
                            break;
                        default:
                            n9f.y(parcel, readInt22);
                            break;
                    }
                }
                n9f.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, pkdVarArr, f13);
            case 22:
                int z39 = n9f.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = n9f.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        n9f.y(parcel, readInt23);
                    } else {
                        str37 = n9f.h(parcel, readInt23);
                    }
                }
                n9f.m(parcel, z39);
                m56 m56Var = new m56();
                m56Var.a = str3;
                m56Var.b = str37;
                return m56Var;
            case 23:
                int z40 = n9f.z(parcel);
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
                            str38 = n9f.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = n9f.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = n9f.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = n9f.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = n9f.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = n9f.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = n9f.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = n9f.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = n9f.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = n9f.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = n9f.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = n9f.j(parcel, readInt24);
                            break;
                        default:
                            n9f.y(parcel, readInt24);
                            break;
                    }
                }
                n9f.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = n9f.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                grd grdVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = n9f.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = n9f.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = n9f.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = n9f.h(parcel, readInt25);
                            break;
                        case 5:
                            grdVar = (grd) n9f.g(parcel, readInt25, grd.CREATOR);
                            break;
                        case 6:
                            str47 = n9f.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = n9f.a(parcel, readInt25);
                            break;
                        default:
                            n9f.y(parcel, readInt25);
                            break;
                    }
                }
                n9f.m(parcel, z44);
                return new ywd(str43, str44, str45, str46, grdVar, str47, bundle2);
            case 25:
                int z45 = n9f.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = n9f.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        n9f.y(parcel, readInt26);
                    } else {
                        str2 = n9f.h(parcel, readInt26);
                    }
                }
                n9f.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = n9f.z(parcel);
                re4 re4Var = null;
                qsf qsfVar = null;
                bmc bmcVar = null;
                oxf oxfVar = null;
                ild ildVar = null;
                uld uldVar = null;
                zuf zufVar = null;
                nmd nmdVar = null;
                d75 d75Var = null;
                rnd rndVar = null;
                dqd dqdVar = null;
                ymd ymdVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            re4Var = (re4) n9f.g(parcel, readInt27, re4.CREATOR);
                            break;
                        case 3:
                            qsfVar = (qsf) n9f.g(parcel, readInt27, qsf.CREATOR);
                            break;
                        case 4:
                            bmcVar = (bmc) n9f.g(parcel, readInt27, bmc.CREATOR);
                            break;
                        case 5:
                            oxfVar = (oxf) n9f.g(parcel, readInt27, oxf.CREATOR);
                            break;
                        case 6:
                            ildVar = (ild) n9f.g(parcel, readInt27, ild.CREATOR);
                            break;
                        case 7:
                            uldVar = (uld) n9f.g(parcel, readInt27, uld.CREATOR);
                            break;
                        case '\b':
                            zufVar = (zuf) n9f.g(parcel, readInt27, zuf.CREATOR);
                            break;
                        case '\t':
                            nmdVar = (nmd) n9f.g(parcel, readInt27, nmd.CREATOR);
                            break;
                        case '\n':
                            d75Var = (d75) n9f.g(parcel, readInt27, d75.CREATOR);
                            break;
                        case 11:
                            rndVar = (rnd) n9f.g(parcel, readInt27, rnd.CREATOR);
                            break;
                        case '\f':
                            dqdVar = (dqd) n9f.g(parcel, readInt27, dqd.CREATOR);
                            break;
                        case '\r':
                            ymdVar = (ymd) n9f.g(parcel, readInt27, ymd.CREATOR);
                            break;
                        default:
                            n9f.y(parcel, readInt27);
                            break;
                    }
                }
                n9f.m(parcel, z46);
                return new g60(re4Var, qsfVar, bmcVar, oxfVar, ildVar, uldVar, zufVar, nmdVar, d75Var, rndVar, dqdVar, ymdVar);
            case 27:
                int z47 = n9f.z(parcel);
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
                            str48 = n9f.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = n9f.h(parcel, readInt28);
                            break;
                        case 4:
                            n9f.l(parcel, readInt28, o8d.CREATOR);
                            break;
                        case 5:
                            arrayList16 = n9f.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = n9f.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) n9f.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = n9f.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = n9f.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = n9f.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = n9f.o(parcel, readInt28);
                            break;
                        default:
                            n9f.y(parcel, readInt28);
                            break;
                    }
                }
                n9f.m(parcel, z47);
                return new vs(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = n9f.z(parcel);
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
                        locationRequest = (LocationRequest) n9f.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = n9f.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = n9f.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = n9f.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = n9f.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = n9f.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = n9f.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = n9f.w(parcel, readInt29);
                                break;
                            default:
                                n9f.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = n9f.l(parcel, readInt29, pl2.CREATOR);
                    }
                }
                n9f.m(parcel, z48);
                return new d4e(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = n9f.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = n9f.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        n9f.y(parcel, readInt30);
                    } else {
                        str55 = n9f.h(parcel, readInt30);
                    }
                }
                n9f.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new vvd[i];
            case 1:
                return new oz6[i];
            case 2:
                return new jk2[i];
            case 3:
                return new yk5[i];
            case 4:
                return new pkd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new ns2[i];
            case 7:
                return new h60[i];
            case 8:
                return new ea[i];
            case 9:
                return new qz6[i];
            case 10:
                return new vxd[i];
            case 11:
                return new sz6[i];
            case 12:
                return new i07[i];
            case 13:
                return new lyd[i];
            case 14:
                return new j07[i];
            case 15:
                return new k07[i];
            case 16:
                return new o67[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new mwd[i];
            case 19:
                return new m84[i];
            case 20:
                return new xf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new m56[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new ywd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new g60[i];
            case 27:
                return new vs[i];
            case 28:
                return new d4e[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
