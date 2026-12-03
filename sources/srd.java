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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class srd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ srd(byte b) {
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
                int z = v4f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        v4f.y(parcel, readInt);
                    } else {
                        i = v4f.u(parcel, readInt);
                    }
                }
                v4f.m(parcel, z);
                return new mrd(i);
            case 1:
                int z2 = v4f.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = v4f.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = v4f.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = v4f.n(parcel, readInt2);
                    } else if (c != 5) {
                        v4f.y(parcel, readInt2);
                    } else {
                        z4 = v4f.n(parcel, readInt2);
                    }
                }
                v4f.m(parcel, z2);
                return new fx6(j2, j3, z3, z4);
            case 2:
                int z5 = v4f.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) v4f.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = v4f.q(parcel, readInt3);
                            break;
                        case 4:
                            f = v4f.r(parcel, readInt3);
                            break;
                        case 5:
                            i = v4f.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = v4f.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = v4f.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = v4f.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = v4f.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = v4f.l(parcel, readInt3, s68.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt3);
                            break;
                    }
                }
                v4f.m(parcel, z5);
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
                int z8 = v4f.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = v4f.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = v4f.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        v4f.y(parcel, readInt4);
                    } else {
                        i = v4f.u(parcel, readInt4);
                    }
                }
                v4f.m(parcel, z8);
                return new ii5(i, str9, bArr);
            case 4:
                int z9 = v4f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) v4f.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        v4f.y(parcel, readInt5);
                    } else {
                        i = v4f.u(parcel, readInt5);
                    }
                }
                v4f.m(parcel, z9);
                return new fgd(pointFArr, i);
            case 5:
                int z10 = v4f.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                mxb mxbVar = null;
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
                            str8 = v4f.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = v4f.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = v4f.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = v4f.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = v4f.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = v4f.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = v4f.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = v4f.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = v4f.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = v4f.l(parcel, readInt6, ozc.CREATOR);
                            break;
                        case '\f':
                            mxbVar = (mxb) v4f.g(parcel, readInt6, mxb.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = v4f.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = v4f.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = v4f.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = v4f.l(parcel, readInt6, w26.CREATOR);
                            break;
                        case 17:
                            z11 = v4f.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = v4f.l(parcel, readInt6, rgc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = v4f.l(parcel, readInt6, jrb.CREATOR);
                            break;
                        case 20:
                            arrayList9 = v4f.l(parcel, readInt6, rgc.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                v4f.m(parcel, z10);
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
                commonWalletObject.w = mxbVar;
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
                int z12 = v4f.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = v4f.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = v4f.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = v4f.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        v4f.y(parcel, readInt7);
                    } else {
                        z13 = v4f.n(parcel, readInt7);
                    }
                }
                v4f.m(parcel, z12);
                return new sr2(i, i3, i4, z13);
            case 7:
                int z14 = v4f.z(parcel);
                xic xicVar = null;
                fae faeVar = null;
                w50 w50Var = null;
                tne tneVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        xicVar = (xic) v4f.g(parcel, readInt8, xic.CREATOR);
                    } else if (c5 == 2) {
                        faeVar = (fae) v4f.g(parcel, readInt8, fae.CREATOR);
                    } else if (c5 == 3) {
                        w50Var = (w50) v4f.g(parcel, readInt8, w50.CREATOR);
                    } else if (c5 == 4) {
                        tneVar = (tne) v4f.g(parcel, readInt8, tne.CREATOR);
                    } else if (c5 != 5) {
                        v4f.y(parcel, readInt8);
                    } else {
                        str20 = v4f.h(parcel, readInt8);
                    }
                }
                v4f.m(parcel, z14);
                return new v50(xicVar, faeVar, w50Var, tneVar, str20);
            case 8:
                int z15 = v4f.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = v4f.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = v4f.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = v4f.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = v4f.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        v4f.y(parcel, readInt9);
                    } else {
                        j6 = v4f.w(parcel, readInt9);
                    }
                }
                v4f.m(parcel, z15);
                return new ba(j4, j5, str21, str22, j6);
            case 9:
                int z16 = v4f.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                ay6 ay6Var = null;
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
                            mediaInfo = (MediaInfo) v4f.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            ay6Var = (ay6) v4f.g(parcel, readInt10, ay6.CREATOR);
                            break;
                        case 4:
                            bool = v4f.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = v4f.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = v4f.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = v4f.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = v4f.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = v4f.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = v4f.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = v4f.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = v4f.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = v4f.w(parcel, readInt10);
                            break;
                        default:
                            v4f.y(parcel, readInt10);
                            break;
                    }
                }
                v4f.m(parcel, z16);
                Pattern pattern = qe1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new hx6(mediaInfo, ay6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new hx6(mediaInfo, ay6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = v4f.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        v4f.y(parcel, readInt11);
                    } else {
                        i = v4f.u(parcel, readInt11);
                    }
                }
                v4f.m(parcel, z17);
                return new mtd(i);
            case 11:
                int z18 = v4f.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = v4f.l(parcel, readInt12, c4d.CREATOR);
                    } else if (c7 == 3) {
                        bundle = v4f.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        v4f.y(parcel, readInt12);
                    } else {
                        i = v4f.u(parcel, readInt12);
                    }
                }
                v4f.m(parcel, z18);
                return new jx6(arrayList, bundle, i);
            case 12:
                int z19 = v4f.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = v4f.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = v4f.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = v4f.l(parcel, readInt13, jx6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = v4f.l(parcel, readInt13, c4d.CREATOR);
                    } else if (c8 != 6) {
                        v4f.y(parcel, readInt13);
                    } else {
                        d = v4f.q(parcel, readInt13);
                    }
                }
                v4f.m(parcel, z19);
                zx6 zx6Var = new zx6();
                zx6Var.a = i;
                zx6Var.b = str7;
                zx6Var.c = arrayList10;
                zx6Var.d = arrayList11;
                zx6Var.e = d;
                return zx6Var;
            case 13:
                int z20 = v4f.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = v4f.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = v4f.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = v4f.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = v4f.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        v4f.y(parcel, readInt14);
                    } else {
                        z24 = v4f.n(parcel, readInt14);
                    }
                }
                v4f.m(parcel, z20);
                return new bud(i5, z21, z22, z23, z24);
            case 14:
                int z25 = v4f.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                zx6 zx6Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = v4f.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = v4f.h(parcel, readInt15);
                            break;
                        case 4:
                            i = v4f.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = v4f.h(parcel, readInt15);
                            break;
                        case 6:
                            zx6Var2 = (zx6) v4f.g(parcel, readInt15, zx6.CREATOR);
                            break;
                        case 7:
                            i6 = v4f.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = v4f.l(parcel, readInt15, by6.CREATOR);
                            break;
                        case '\t':
                            i7 = v4f.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = v4f.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = v4f.n(parcel, readInt15);
                            break;
                        default:
                            v4f.y(parcel, readInt15);
                            break;
                    }
                }
                v4f.m(parcel, z25);
                ay6 ay6Var2 = new ay6();
                ay6Var2.a = str6;
                ay6Var2.b = str28;
                ay6Var2.c = i;
                ay6Var2.d = str29;
                ay6Var2.e = zx6Var2;
                ay6Var2.f = i6;
                ay6Var2.h = arrayList12;
                ay6Var2.n = i7;
                ay6Var2.r = j;
                ay6Var2.s = z26;
                return ay6Var2;
            case 15:
                int z27 = v4f.z(parcel);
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
                            mediaInfo2 = (MediaInfo) v4f.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = v4f.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = v4f.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = v4f.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = v4f.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = v4f.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = v4f.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = v4f.h(parcel, readInt16);
                            break;
                        default:
                            v4f.y(parcel, readInt16);
                            break;
                    }
                }
                v4f.m(parcel, z27);
                return new by6(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = v4f.z(parcel);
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
                dlc dlcVar = null;
                fx6 fx6Var = null;
                ay6 ay6Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) v4f.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = v4f.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = v4f.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = v4f.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = v4f.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = v4f.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = v4f.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = v4f.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = v4f.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = v4f.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = v4f.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = v4f.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = v4f.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = v4f.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = v4f.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = v4f.l(parcel, readInt17, by6.CREATOR);
                            break;
                        case 18:
                            z31 = v4f.n(parcel, readInt17);
                            break;
                        case 19:
                            baVar = (ba) v4f.g(parcel, readInt17, ba.CREATOR);
                            break;
                        case 20:
                            dlcVar = (dlc) v4f.g(parcel, readInt17, dlc.CREATOR);
                            break;
                        case 21:
                            fx6Var = (fx6) v4f.g(parcel, readInt17, fx6.CREATOR);
                            break;
                        case 22:
                            ay6Var3 = (ay6) v4f.g(parcel, readInt17, ay6.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt17);
                            break;
                    }
                }
                v4f.m(parcel, z29);
                return new g47(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, baVar, dlcVar, fx6Var, ay6Var3);
            case 17:
                int z32 = v4f.z(parcel);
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
                            j12 = v4f.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = v4f.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = v4f.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = v4f.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = v4f.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = v4f.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = v4f.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = v4f.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = v4f.h(parcel, readInt18);
                            break;
                        default:
                            v4f.y(parcel, readInt18);
                            break;
                    }
                }
                v4f.m(parcel, z32);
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
                int z33 = v4f.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = v4f.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = v4f.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        v4f.y(parcel, readInt19);
                    } else {
                        j13 = v4f.w(parcel, readInt19);
                    }
                }
                v4f.m(parcel, z33);
                return new dsd(j13, j14, z34);
            case 19:
                int z35 = v4f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        v4f.y(parcel, readInt20);
                    } else {
                        str5 = v4f.h(parcel, readInt20);
                    }
                }
                v4f.m(parcel, z35);
                o74 o74Var = new o74();
                o74Var.a = str5;
                return o74Var;
            case 20:
                int z36 = v4f.z(parcel);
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
                            i = v4f.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = v4f.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = v4f.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = v4f.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = v4f.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = v4f.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = v4f.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = v4f.h(parcel, readInt21);
                            break;
                        default:
                            v4f.y(parcel, readInt21);
                            break;
                    }
                }
                v4f.m(parcel, z36);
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
                int z38 = v4f.z(parcel);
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
                fgd[] fgdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = v4f.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = v4f.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = v4f.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = v4f.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = v4f.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = v4f.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = v4f.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = v4f.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) v4f.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = v4f.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = v4f.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = v4f.r(parcel, readInt22);
                            break;
                        case '\r':
                            fgdVarArr = (fgd[]) v4f.k(parcel, readInt22, fgd.CREATOR);
                            break;
                        case 14:
                            f5 = v4f.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = v4f.r(parcel, readInt22);
                            break;
                        default:
                            v4f.y(parcel, readInt22);
                            break;
                    }
                }
                v4f.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, fgdVarArr, f13);
            case 22:
                int z39 = v4f.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = v4f.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        v4f.y(parcel, readInt23);
                    } else {
                        str37 = v4f.h(parcel, readInt23);
                    }
                }
                v4f.m(parcel, z39);
                v26 v26Var = new v26();
                v26Var.a = str3;
                v26Var.b = str37;
                return v26Var;
            case 23:
                int z40 = v4f.z(parcel);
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
                            str38 = v4f.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = v4f.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = v4f.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = v4f.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = v4f.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = v4f.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = v4f.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = v4f.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = v4f.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = v4f.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = v4f.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = v4f.j(parcel, readInt24);
                            break;
                        default:
                            v4f.y(parcel, readInt24);
                            break;
                    }
                }
                v4f.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = v4f.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                wmd wmdVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = v4f.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = v4f.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = v4f.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = v4f.h(parcel, readInt25);
                            break;
                        case 5:
                            wmdVar = (wmd) v4f.g(parcel, readInt25, wmd.CREATOR);
                            break;
                        case 6:
                            str47 = v4f.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = v4f.a(parcel, readInt25);
                            break;
                        default:
                            v4f.y(parcel, readInt25);
                            break;
                    }
                }
                v4f.m(parcel, z44);
                return new psd(str43, str44, str45, str46, wmdVar, str47, bundle2);
            case 25:
                int z45 = v4f.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = v4f.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        v4f.y(parcel, readInt26);
                    } else {
                        str2 = v4f.h(parcel, readInt26);
                    }
                }
                v4f.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = v4f.z(parcel);
                kd4 kd4Var = null;
                gof gofVar = null;
                uhc uhcVar = null;
                etf etfVar = null;
                ygd ygdVar = null;
                khd khdVar = null;
                pqf pqfVar = null;
                did didVar = null;
                r45 r45Var = null;
                hjd hjdVar = null;
                tld tldVar = null;
                oid oidVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            kd4Var = (kd4) v4f.g(parcel, readInt27, kd4.CREATOR);
                            break;
                        case 3:
                            gofVar = (gof) v4f.g(parcel, readInt27, gof.CREATOR);
                            break;
                        case 4:
                            uhcVar = (uhc) v4f.g(parcel, readInt27, uhc.CREATOR);
                            break;
                        case 5:
                            etfVar = (etf) v4f.g(parcel, readInt27, etf.CREATOR);
                            break;
                        case 6:
                            ygdVar = (ygd) v4f.g(parcel, readInt27, ygd.CREATOR);
                            break;
                        case 7:
                            khdVar = (khd) v4f.g(parcel, readInt27, khd.CREATOR);
                            break;
                        case '\b':
                            pqfVar = (pqf) v4f.g(parcel, readInt27, pqf.CREATOR);
                            break;
                        case '\t':
                            didVar = (did) v4f.g(parcel, readInt27, did.CREATOR);
                            break;
                        case '\n':
                            r45Var = (r45) v4f.g(parcel, readInt27, r45.CREATOR);
                            break;
                        case 11:
                            hjdVar = (hjd) v4f.g(parcel, readInt27, hjd.CREATOR);
                            break;
                        case '\f':
                            tldVar = (tld) v4f.g(parcel, readInt27, tld.CREATOR);
                            break;
                        case '\r':
                            oidVar = (oid) v4f.g(parcel, readInt27, oid.CREATOR);
                            break;
                        default:
                            v4f.y(parcel, readInt27);
                            break;
                    }
                }
                v4f.m(parcel, z46);
                return new u50(kd4Var, gofVar, uhcVar, etfVar, ygdVar, khdVar, pqfVar, didVar, r45Var, hjdVar, tldVar, oidVar);
            case 27:
                int z47 = v4f.z(parcel);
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
                            str48 = v4f.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = v4f.h(parcel, readInt28);
                            break;
                        case 4:
                            v4f.l(parcel, readInt28, c4d.CREATOR);
                            break;
                        case 5:
                            arrayList16 = v4f.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = v4f.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) v4f.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = v4f.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = v4f.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = v4f.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = v4f.o(parcel, readInt28);
                            break;
                        default:
                            v4f.y(parcel, readInt28);
                            break;
                    }
                }
                v4f.m(parcel, z47);
                return new is(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = v4f.z(parcel);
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
                        locationRequest = (LocationRequest) v4f.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = v4f.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = v4f.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = v4f.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = v4f.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = v4f.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = v4f.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = v4f.w(parcel, readInt29);
                                break;
                            default:
                                v4f.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = v4f.l(parcel, readInt29, uk2.CREATOR);
                    }
                }
                v4f.m(parcel, z48);
                return new tzd(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = v4f.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = v4f.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        v4f.y(parcel, readInt30);
                    } else {
                        str55 = v4f.h(parcel, readInt30);
                    }
                }
                v4f.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new mrd[i];
            case 1:
                return new fx6[i];
            case 2:
                return new oj2[i];
            case 3:
                return new ii5[i];
            case 4:
                return new fgd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new sr2[i];
            case 7:
                return new v50[i];
            case 8:
                return new ba[i];
            case 9:
                return new hx6[i];
            case 10:
                return new mtd[i];
            case 11:
                return new jx6[i];
            case 12:
                return new zx6[i];
            case 13:
                return new bud[i];
            case 14:
                return new ay6[i];
            case 15:
                return new by6[i];
            case 16:
                return new g47[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new dsd[i];
            case 19:
                return new o74[i];
            case 20:
                return new lf0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new v26[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new psd[i];
            case 25:
                return new Scope[i];
            case 26:
                return new u50[i];
            case 27:
                return new is[i];
            case 28:
                return new tzd[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
