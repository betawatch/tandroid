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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qtg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ qtg(byte b) {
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
                int z = z8i.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        z8i.y(parcel, readInt);
                    } else {
                        i = z8i.u(parcel, readInt);
                    }
                }
                z8i.m(parcel, z);
                return new ktg(i);
            case 1:
                int z2 = z8i.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = z8i.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = z8i.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = z8i.n(parcel, readInt2);
                    } else if (c != 5) {
                        z8i.y(parcel, readInt2);
                    } else {
                        z4 = z8i.n(parcel, readInt2);
                    }
                }
                z8i.m(parcel, z2);
                return new su6(j2, j3, z3, z4);
            case 2:
                int z5 = z8i.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) z8i.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = z8i.q(parcel, readInt3);
                            break;
                        case 4:
                            f = z8i.r(parcel, readInt3);
                            break;
                        case 5:
                            i = z8i.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = z8i.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = z8i.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = z8i.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = z8i.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = z8i.l(parcel, readInt3, y48.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt3);
                            break;
                    }
                }
                z8i.m(parcel, z5);
                mh2 mh2Var = new mh2();
                mh2Var.a = latLng;
                mh2Var.b = d;
                mh2Var.c = f;
                mh2Var.d = i;
                mh2Var.e = i2;
                mh2Var.f = f2;
                mh2Var.h = z6;
                mh2Var.n = z7;
                mh2Var.r = arrayList2;
                return mh2Var;
            case 3:
                int z8 = z8i.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = z8i.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = z8i.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        z8i.y(parcel, readInt4);
                    } else {
                        i = z8i.u(parcel, readInt4);
                    }
                }
                z8i.m(parcel, z8);
                return new gg5(i, str9, bArr);
            case 4:
                int z9 = z8i.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) z8i.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        z8i.y(parcel, readInt5);
                    } else {
                        i = z8i.u(parcel, readInt5);
                    }
                }
                z8i.m(parcel, z9);
                return new kig(pointFArr, i);
            case 5:
                int z10 = z8i.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                rye ryeVar = null;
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
                            str8 = z8i.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = z8i.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = z8i.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = z8i.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = z8i.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = z8i.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = z8i.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = z8i.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = z8i.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = z8i.l(parcel, readInt6, g2g.CREATOR);
                            break;
                        case '\f':
                            ryeVar = (rye) z8i.g(parcel, readInt6, rye.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = z8i.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = z8i.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = z8i.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = z8i.l(parcel, readInt6, j06.CREATOR);
                            break;
                        case 17:
                            z11 = z8i.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = z8i.l(parcel, readInt6, shf.CREATOR);
                            break;
                        case 19:
                            arrayList8 = z8i.l(parcel, readInt6, pse.CREATOR);
                            break;
                        case 20:
                            arrayList9 = z8i.l(parcel, readInt6, shf.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                z8i.m(parcel, z10);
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
                commonWalletObject.w = ryeVar;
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
                int z12 = z8i.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = z8i.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = z8i.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = z8i.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        z8i.y(parcel, readInt7);
                    } else {
                        z13 = z8i.n(parcel, readInt7);
                    }
                }
                z8i.m(parcel, z12);
                return new np2(i, i3, i4, z13);
            case 7:
                int z14 = z8i.z(parcel);
                ekf ekfVar = null;
                bch bchVar = null;
                v60 v60Var = null;
                nph nphVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        ekfVar = (ekf) z8i.g(parcel, readInt8, ekf.CREATOR);
                    } else if (c5 == 2) {
                        bchVar = (bch) z8i.g(parcel, readInt8, bch.CREATOR);
                    } else if (c5 == 3) {
                        v60Var = (v60) z8i.g(parcel, readInt8, v60.CREATOR);
                    } else if (c5 == 4) {
                        nphVar = (nph) z8i.g(parcel, readInt8, nph.CREATOR);
                    } else if (c5 != 5) {
                        z8i.y(parcel, readInt8);
                    } else {
                        str20 = z8i.h(parcel, readInt8);
                    }
                }
                z8i.m(parcel, z14);
                return new u60(ekfVar, bchVar, v60Var, nphVar, str20);
            case 8:
                int z15 = z8i.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = z8i.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = z8i.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = z8i.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = z8i.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        z8i.y(parcel, readInt9);
                    } else {
                        j6 = z8i.w(parcel, readInt9);
                    }
                }
                z8i.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = z8i.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                mv6 mv6Var = null;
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
                            mediaInfo = (MediaInfo) z8i.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            mv6Var = (mv6) z8i.g(parcel, readInt10, mv6.CREATOR);
                            break;
                        case 4:
                            bool = z8i.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = z8i.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = z8i.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = z8i.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = z8i.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = z8i.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = z8i.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = z8i.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = z8i.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = z8i.w(parcel, readInt10);
                            break;
                        default:
                            z8i.y(parcel, readInt10);
                            break;
                    }
                }
                z8i.m(parcel, z16);
                Pattern pattern = me1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new uu6(mediaInfo, mv6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new uu6(mediaInfo, mv6Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = z8i.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        z8i.y(parcel, readInt11);
                    } else {
                        i = z8i.u(parcel, readInt11);
                    }
                }
                z8i.m(parcel, z17);
                return new kvg(i);
            case 11:
                int z18 = z8i.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = z8i.l(parcel, readInt12, l6g.CREATOR);
                    } else if (c7 == 3) {
                        bundle = z8i.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        z8i.y(parcel, readInt12);
                    } else {
                        i = z8i.u(parcel, readInt12);
                    }
                }
                z8i.m(parcel, z18);
                return new wu6(arrayList, bundle, i);
            case 12:
                int z19 = z8i.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = z8i.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = z8i.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = z8i.l(parcel, readInt13, wu6.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = z8i.l(parcel, readInt13, l6g.CREATOR);
                    } else if (c8 != 6) {
                        z8i.y(parcel, readInt13);
                    } else {
                        d = z8i.q(parcel, readInt13);
                    }
                }
                z8i.m(parcel, z19);
                lv6 lv6Var = new lv6();
                lv6Var.a = i;
                lv6Var.b = str7;
                lv6Var.c = arrayList10;
                lv6Var.d = arrayList11;
                lv6Var.e = d;
                return lv6Var;
            case 13:
                int z20 = z8i.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = z8i.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = z8i.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = z8i.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = z8i.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        z8i.y(parcel, readInt14);
                    } else {
                        z24 = z8i.n(parcel, readInt14);
                    }
                }
                z8i.m(parcel, z20);
                return new zvg(i5, z21, z22, z23, z24);
            case 14:
                int z25 = z8i.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                lv6 lv6Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = z8i.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = z8i.h(parcel, readInt15);
                            break;
                        case 4:
                            i = z8i.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = z8i.h(parcel, readInt15);
                            break;
                        case 6:
                            lv6Var2 = (lv6) z8i.g(parcel, readInt15, lv6.CREATOR);
                            break;
                        case 7:
                            i6 = z8i.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = z8i.l(parcel, readInt15, nv6.CREATOR);
                            break;
                        case '\t':
                            i7 = z8i.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = z8i.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = z8i.n(parcel, readInt15);
                            break;
                        default:
                            z8i.y(parcel, readInt15);
                            break;
                    }
                }
                z8i.m(parcel, z25);
                mv6 mv6Var2 = new mv6();
                mv6Var2.a = str6;
                mv6Var2.b = str28;
                mv6Var2.c = i;
                mv6Var2.d = str29;
                mv6Var2.e = lv6Var2;
                mv6Var2.f = i6;
                mv6Var2.h = arrayList12;
                mv6Var2.n = i7;
                mv6Var2.r = j;
                mv6Var2.s = z26;
                return mv6Var2;
            case 15:
                int z27 = z8i.z(parcel);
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
                            mediaInfo2 = (MediaInfo) z8i.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = z8i.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = z8i.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = z8i.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = z8i.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = z8i.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = z8i.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = z8i.h(parcel, readInt16);
                            break;
                        default:
                            z8i.y(parcel, readInt16);
                            break;
                    }
                }
                z8i.m(parcel, z27);
                return new nv6(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = z8i.z(parcel);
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
                enf enfVar = null;
                su6 su6Var = null;
                mv6 mv6Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) z8i.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = z8i.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = z8i.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = z8i.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = z8i.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = z8i.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = z8i.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = z8i.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = z8i.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = z8i.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = z8i.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = z8i.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = z8i.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = z8i.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = z8i.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = z8i.l(parcel, readInt17, nv6.CREATOR);
                            break;
                        case 18:
                            z31 = z8i.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) z8i.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            enfVar = (enf) z8i.g(parcel, readInt17, enf.CREATOR);
                            break;
                        case 21:
                            su6Var = (su6) z8i.g(parcel, readInt17, su6.CREATOR);
                            break;
                        case 22:
                            mv6Var3 = (mv6) z8i.g(parcel, readInt17, mv6.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt17);
                            break;
                    }
                }
                z8i.m(parcel, z29);
                return new q17(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, enfVar, su6Var, mv6Var3);
            case 17:
                int z32 = z8i.z(parcel);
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
                            j12 = z8i.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = z8i.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = z8i.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = z8i.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = z8i.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = z8i.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = z8i.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = z8i.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = z8i.h(parcel, readInt18);
                            break;
                        default:
                            z8i.y(parcel, readInt18);
                            break;
                    }
                }
                z8i.m(parcel, z32);
                Pattern pattern2 = me1.a;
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
                int z33 = z8i.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = z8i.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = z8i.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        z8i.y(parcel, readInt19);
                    } else {
                        j13 = z8i.w(parcel, readInt19);
                    }
                }
                z8i.m(parcel, z33);
                return new bug(j13, j14, z34);
            case 19:
                int z35 = z8i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        z8i.y(parcel, readInt20);
                    } else {
                        str5 = z8i.h(parcel, readInt20);
                    }
                }
                z8i.m(parcel, z35);
                b54 b54Var = new b54();
                b54Var.a = str5;
                return b54Var;
            case 20:
                int z36 = z8i.z(parcel);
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
                            i = z8i.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = z8i.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = z8i.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = z8i.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = z8i.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = z8i.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = z8i.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = z8i.h(parcel, readInt21);
                            break;
                        default:
                            z8i.y(parcel, readInt21);
                            break;
                    }
                }
                z8i.m(parcel, z36);
                gg0 gg0Var = new gg0();
                gg0Var.a = i;
                gg0Var.b = i17;
                gg0Var.c = i18;
                gg0Var.d = i19;
                gg0Var.e = i20;
                gg0Var.f = i21;
                gg0Var.h = z37;
                gg0Var.n = str4;
                return gg0Var;
            case 21:
                int z38 = z8i.z(parcel);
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
                kig[] kigVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = z8i.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = z8i.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = z8i.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = z8i.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = z8i.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = z8i.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = z8i.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = z8i.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) z8i.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = z8i.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = z8i.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = z8i.r(parcel, readInt22);
                            break;
                        case '\r':
                            kigVarArr = (kig[]) z8i.k(parcel, readInt22, kig.CREATOR);
                            break;
                        case 14:
                            f5 = z8i.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = z8i.r(parcel, readInt22);
                            break;
                        default:
                            z8i.y(parcel, readInt22);
                            break;
                    }
                }
                z8i.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, kigVarArr, f13);
            case 22:
                int z39 = z8i.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = z8i.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        z8i.y(parcel, readInt23);
                    } else {
                        str37 = z8i.h(parcel, readInt23);
                    }
                }
                z8i.m(parcel, z39);
                i06 i06Var = new i06();
                i06Var.a = str3;
                i06Var.b = str37;
                return i06Var;
            case 23:
                int z40 = z8i.z(parcel);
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
                            str38 = z8i.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = z8i.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = z8i.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = z8i.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = z8i.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = z8i.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = z8i.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = z8i.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = z8i.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = z8i.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = z8i.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = z8i.j(parcel, readInt24);
                            break;
                        default:
                            z8i.y(parcel, readInt24);
                            break;
                    }
                }
                z8i.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = z8i.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                xog xogVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = z8i.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = z8i.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = z8i.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = z8i.h(parcel, readInt25);
                            break;
                        case 5:
                            xogVar = (xog) z8i.g(parcel, readInt25, xog.CREATOR);
                            break;
                        case 6:
                            str47 = z8i.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = z8i.a(parcel, readInt25);
                            break;
                        default:
                            z8i.y(parcel, readInt25);
                            break;
                    }
                }
                z8i.m(parcel, z44);
                return new nug(str43, str44, str45, str46, xogVar, str47, bundle2);
            case 25:
                int z45 = z8i.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = z8i.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        z8i.y(parcel, readInt26);
                    } else {
                        str2 = z8i.h(parcel, readInt26);
                    }
                }
                z8i.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = z8i.z(parcel);
                nb4 nb4Var = null;
                wpi wpiVar = null;
                qif qifVar = null;
                uui uuiVar = null;
                cjg cjgVar = null;
                njg njgVar = null;
                fsi fsiVar = null;
                ekg ekgVar = null;
                d45 d45Var = null;
                ilg ilgVar = null;
                ung ungVar = null;
                pkg pkgVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            nb4Var = (nb4) z8i.g(parcel, readInt27, nb4.CREATOR);
                            break;
                        case 3:
                            wpiVar = (wpi) z8i.g(parcel, readInt27, wpi.CREATOR);
                            break;
                        case 4:
                            qifVar = (qif) z8i.g(parcel, readInt27, qif.CREATOR);
                            break;
                        case 5:
                            uuiVar = (uui) z8i.g(parcel, readInt27, uui.CREATOR);
                            break;
                        case 6:
                            cjgVar = (cjg) z8i.g(parcel, readInt27, cjg.CREATOR);
                            break;
                        case 7:
                            njgVar = (njg) z8i.g(parcel, readInt27, njg.CREATOR);
                            break;
                        case '\b':
                            fsiVar = (fsi) z8i.g(parcel, readInt27, fsi.CREATOR);
                            break;
                        case '\t':
                            ekgVar = (ekg) z8i.g(parcel, readInt27, ekg.CREATOR);
                            break;
                        case '\n':
                            d45Var = (d45) z8i.g(parcel, readInt27, d45.CREATOR);
                            break;
                        case 11:
                            ilgVar = (ilg) z8i.g(parcel, readInt27, ilg.CREATOR);
                            break;
                        case '\f':
                            ungVar = (ung) z8i.g(parcel, readInt27, ung.CREATOR);
                            break;
                        case '\r':
                            pkgVar = (pkg) z8i.g(parcel, readInt27, pkg.CREATOR);
                            break;
                        default:
                            z8i.y(parcel, readInt27);
                            break;
                    }
                }
                z8i.m(parcel, z46);
                return new t60(nb4Var, wpiVar, qifVar, uuiVar, cjgVar, njgVar, fsiVar, ekgVar, d45Var, ilgVar, ungVar, pkgVar);
            case 27:
                int z47 = z8i.z(parcel);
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
                            str48 = z8i.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = z8i.h(parcel, readInt28);
                            break;
                        case 4:
                            z8i.l(parcel, readInt28, l6g.CREATOR);
                            break;
                        case 5:
                            arrayList16 = z8i.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = z8i.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) z8i.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = z8i.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = z8i.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = z8i.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = z8i.o(parcel, readInt28);
                            break;
                        default:
                            z8i.y(parcel, readInt28);
                            break;
                    }
                }
                z8i.m(parcel, z47);
                return new kt(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = z8i.z(parcel);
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
                        locationRequest = (LocationRequest) z8i.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = z8i.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = z8i.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = z8i.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = z8i.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = z8i.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = z8i.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = z8i.w(parcel, readInt29);
                                break;
                            default:
                                z8i.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = z8i.l(parcel, readInt29, qi2.CREATOR);
                    }
                }
                z8i.m(parcel, z48);
                return new p1h(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = z8i.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = z8i.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        z8i.y(parcel, readInt30);
                    } else {
                        str55 = z8i.h(parcel, readInt30);
                    }
                }
                z8i.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ktg[i];
            case 1:
                return new su6[i];
            case 2:
                return new mh2[i];
            case 3:
                return new gg5[i];
            case 4:
                return new kig[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new np2[i];
            case 7:
                return new u60[i];
            case 8:
                return new ea[i];
            case 9:
                return new uu6[i];
            case 10:
                return new kvg[i];
            case 11:
                return new wu6[i];
            case 12:
                return new lv6[i];
            case 13:
                return new zvg[i];
            case 14:
                return new mv6[i];
            case 15:
                return new nv6[i];
            case 16:
                return new q17[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new bug[i];
            case 19:
                return new b54[i];
            case 20:
                return new gg0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new i06[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new nug[i];
            case 25:
                return new Scope[i];
            case 26:
                return new t60[i];
            case 27:
                return new kt[i];
            case 28:
                return new p1h[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
