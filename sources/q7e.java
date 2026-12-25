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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class q7e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ q7e(byte b) {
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
                int z = llf.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        llf.y(parcel, readInt);
                    } else {
                        i = llf.u(parcel, readInt);
                    }
                }
                llf.m(parcel, z);
                return new k7e(i);
            case 1:
                int z2 = llf.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = llf.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = llf.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = llf.n(parcel, readInt2);
                    } else if (c != 5) {
                        llf.y(parcel, readInt2);
                    } else {
                        z4 = llf.n(parcel, readInt2);
                    }
                }
                llf.m(parcel, z2);
                return new g67(j2, j3, z3, z4);
            case 2:
                int z5 = llf.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) llf.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = llf.q(parcel, readInt3);
                            break;
                        case 4:
                            f = llf.r(parcel, readInt3);
                            break;
                        case 5:
                            i = llf.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = llf.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = llf.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = llf.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = llf.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = llf.l(parcel, readInt3, oh8.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt3);
                            break;
                    }
                }
                llf.m(parcel, z5);
                nm2 nm2Var = new nm2();
                nm2Var.a = latLng;
                nm2Var.b = d;
                nm2Var.c = f;
                nm2Var.d = i;
                nm2Var.e = i2;
                nm2Var.f = f2;
                nm2Var.h = z6;
                nm2Var.n = z7;
                nm2Var.r = arrayList2;
                return nm2Var;
            case 3:
                int z8 = llf.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str9 = llf.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = llf.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        llf.y(parcel, readInt4);
                    } else {
                        i = llf.u(parcel, readInt4);
                    }
                }
                llf.m(parcel, z8);
                return new vq5(i, str9, bArr);
            case 4:
                int z9 = llf.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) llf.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        llf.y(parcel, readInt5);
                    } else {
                        i = llf.u(parcel, readInt5);
                    }
                }
                llf.m(parcel, z9);
                return new kwd(pointFArr, i);
            case 5:
                int z10 = llf.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                zac zacVar = null;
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
                            str8 = llf.h(parcel, readInt6);
                            break;
                        case 3:
                            str13 = llf.h(parcel, readInt6);
                            break;
                        case 4:
                            str14 = llf.h(parcel, readInt6);
                            break;
                        case 5:
                            str15 = llf.h(parcel, readInt6);
                            break;
                        case 6:
                            str16 = llf.h(parcel, readInt6);
                            break;
                        case 7:
                            str17 = llf.h(parcel, readInt6);
                            break;
                        case '\b':
                            str11 = llf.h(parcel, readInt6);
                            break;
                        case '\t':
                            str10 = llf.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = llf.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = llf.l(parcel, readInt6, qfd.CREATOR);
                            break;
                        case '\f':
                            zacVar = (zac) llf.g(parcel, readInt6, zac.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = llf.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case 14:
                            str12 = llf.h(parcel, readInt6);
                            continue;
                        case 15:
                            str18 = llf.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = llf.l(parcel, readInt6, zb6.CREATOR);
                            break;
                        case 17:
                            z11 = llf.n(parcel, readInt6);
                            break;
                        case 18:
                            arrayList7 = llf.l(parcel, readInt6, ruc.CREATOR);
                            break;
                        case 19:
                            arrayList8 = llf.l(parcel, readInt6, p4c.CREATOR);
                            break;
                        case 20:
                            arrayList9 = llf.l(parcel, readInt6, ruc.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt6);
                            break;
                    }
                    str12 = str19;
                }
                llf.m(parcel, z10);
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
                commonWalletObject.w = zacVar;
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
                int z12 = llf.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = llf.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = llf.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = llf.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        llf.y(parcel, readInt7);
                    } else {
                        z13 = llf.n(parcel, readInt7);
                    }
                }
                llf.m(parcel, z12);
                return new tu2(i, i3, i4, z13);
            case 7:
                int z14 = llf.z(parcel);
                jxc jxcVar = null;
                dqe dqeVar = null;
                t70 t70Var = null;
                q3f q3fVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        jxcVar = (jxc) llf.g(parcel, readInt8, jxc.CREATOR);
                    } else if (c5 == 2) {
                        dqeVar = (dqe) llf.g(parcel, readInt8, dqe.CREATOR);
                    } else if (c5 == 3) {
                        t70Var = (t70) llf.g(parcel, readInt8, t70.CREATOR);
                    } else if (c5 == 4) {
                        q3fVar = (q3f) llf.g(parcel, readInt8, q3f.CREATOR);
                    } else if (c5 != 5) {
                        llf.y(parcel, readInt8);
                    } else {
                        str20 = llf.h(parcel, readInt8);
                    }
                }
                llf.m(parcel, z14);
                return new s70(jxcVar, dqeVar, t70Var, q3fVar, str20);
            case 8:
                int z15 = llf.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str21 = null;
                String str22 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = llf.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = llf.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str21 = llf.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str22 = llf.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        llf.y(parcel, readInt9);
                    } else {
                        j6 = llf.w(parcel, readInt9);
                    }
                }
                llf.m(parcel, z15);
                return new ea(j4, j5, str21, str22, j6);
            case 9:
                int z16 = llf.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str23 = null;
                MediaInfo mediaInfo = null;
                z67 z67Var = null;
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
                            mediaInfo = (MediaInfo) llf.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            z67Var = (z67) llf.g(parcel, readInt10, z67.CREATOR);
                            break;
                        case 4:
                            bool = llf.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = llf.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = llf.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = llf.f(parcel, readInt10);
                            break;
                        case '\b':
                            str23 = llf.h(parcel, readInt10);
                            break;
                        case '\t':
                            str24 = llf.h(parcel, readInt10);
                            break;
                        case '\n':
                            str25 = llf.h(parcel, readInt10);
                            break;
                        case 11:
                            str26 = llf.h(parcel, readInt10);
                            break;
                        case '\f':
                            str27 = llf.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = llf.w(parcel, readInt10);
                            break;
                        default:
                            llf.y(parcel, readInt10);
                            break;
                    }
                }
                llf.m(parcel, z16);
                Pattern pattern = tg1.a;
                if (str23 != null) {
                    try {
                        jSONObject = new JSONObject(str23);
                    } catch (JSONException unused) {
                    }
                    return new i67(mediaInfo, z67Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
                }
                jSONObject = null;
                return new i67(mediaInfo, z67Var, bool, j7, d2, jArr, jSONObject, str24, str25, str26, str27, j8);
            case 10:
                int z17 = llf.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        llf.y(parcel, readInt11);
                    } else {
                        i = llf.u(parcel, readInt11);
                    }
                }
                llf.m(parcel, z17);
                return new k9e(i);
            case 11:
                int z18 = llf.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = llf.l(parcel, readInt12, ckd.CREATOR);
                    } else if (c7 == 3) {
                        bundle = llf.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        llf.y(parcel, readInt12);
                    } else {
                        i = llf.u(parcel, readInt12);
                    }
                }
                llf.m(parcel, z18);
                return new k67(arrayList, bundle, i);
            case 12:
                int z19 = llf.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = llf.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str7 = llf.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = llf.l(parcel, readInt13, k67.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = llf.l(parcel, readInt13, ckd.CREATOR);
                    } else if (c8 != 6) {
                        llf.y(parcel, readInt13);
                    } else {
                        d = llf.q(parcel, readInt13);
                    }
                }
                llf.m(parcel, z19);
                y67 y67Var = new y67();
                y67Var.a = i;
                y67Var.b = str7;
                y67Var.c = arrayList10;
                y67Var.d = arrayList11;
                y67Var.e = d;
                return y67Var;
            case 13:
                int z20 = llf.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = llf.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = llf.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = llf.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = llf.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        llf.y(parcel, readInt14);
                    } else {
                        z24 = llf.n(parcel, readInt14);
                    }
                }
                llf.m(parcel, z20);
                return new aae(i5, z21, z22, z23, z24);
            case 14:
                int z25 = llf.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str28 = null;
                String str29 = null;
                y67 y67Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str6 = llf.h(parcel, readInt15);
                            break;
                        case 3:
                            str28 = llf.h(parcel, readInt15);
                            break;
                        case 4:
                            i = llf.u(parcel, readInt15);
                            break;
                        case 5:
                            str29 = llf.h(parcel, readInt15);
                            break;
                        case 6:
                            y67Var2 = (y67) llf.g(parcel, readInt15, y67.CREATOR);
                            break;
                        case 7:
                            i6 = llf.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = llf.l(parcel, readInt15, a77.CREATOR);
                            break;
                        case '\t':
                            i7 = llf.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = llf.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = llf.n(parcel, readInt15);
                            break;
                        default:
                            llf.y(parcel, readInt15);
                            break;
                    }
                }
                llf.m(parcel, z25);
                z67 z67Var2 = new z67();
                z67Var2.a = str6;
                z67Var2.b = str28;
                z67Var2.c = i;
                z67Var2.d = str29;
                z67Var2.e = y67Var2;
                z67Var2.f = i6;
                z67Var2.h = arrayList12;
                z67Var2.n = i7;
                z67Var2.r = j;
                z67Var2.s = z26;
                return z67Var2;
            case 15:
                int z27 = llf.z(parcel);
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
                            mediaInfo2 = (MediaInfo) llf.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = llf.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = llf.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = llf.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = llf.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = llf.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = llf.f(parcel, readInt16);
                            break;
                        case '\t':
                            str30 = llf.h(parcel, readInt16);
                            break;
                        default:
                            llf.y(parcel, readInt16);
                            break;
                    }
                }
                llf.m(parcel, z27);
                return new a77(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str30);
            case 16:
                int z29 = llf.z(parcel);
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
                d0d d0dVar = null;
                g67 g67Var = null;
                z67 z67Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) llf.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = llf.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = llf.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = llf.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = llf.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = llf.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = llf.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = llf.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = llf.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = llf.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = llf.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = llf.u(parcel, readInt17);
                            break;
                        case 14:
                            i13 = llf.u(parcel, readInt17);
                            break;
                        case 15:
                            str31 = llf.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = llf.u(parcel, readInt17);
                            break;
                        case 17:
                            arrayList13 = llf.l(parcel, readInt17, a77.CREATOR);
                            break;
                        case 18:
                            z31 = llf.n(parcel, readInt17);
                            break;
                        case 19:
                            eaVar = (ea) llf.g(parcel, readInt17, ea.CREATOR);
                            break;
                        case 20:
                            d0dVar = (d0d) llf.g(parcel, readInt17, d0d.CREATOR);
                            break;
                        case 21:
                            g67Var = (g67) llf.g(parcel, readInt17, g67.CREATOR);
                            break;
                        case 22:
                            z67Var3 = (z67) llf.g(parcel, readInt17, z67.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt17);
                            break;
                    }
                }
                llf.m(parcel, z29);
                return new ed7(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str31, i14, arrayList13, z31, eaVar, d0dVar, g67Var, z67Var3);
            case 17:
                int z32 = llf.z(parcel);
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
                            j12 = llf.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = llf.u(parcel, readInt18);
                            break;
                        case 4:
                            str33 = llf.h(parcel, readInt18);
                            break;
                        case 5:
                            str34 = llf.h(parcel, readInt18);
                            break;
                        case 6:
                            str35 = llf.h(parcel, readInt18);
                            break;
                        case 7:
                            str36 = llf.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = llf.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = llf.j(parcel, readInt18);
                            break;
                        case '\n':
                            str32 = llf.h(parcel, readInt18);
                            break;
                        default:
                            llf.y(parcel, readInt18);
                            break;
                    }
                }
                llf.m(parcel, z32);
                Pattern pattern2 = tg1.a;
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
                int z33 = llf.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = llf.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = llf.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        llf.y(parcel, readInt19);
                    } else {
                        j13 = llf.w(parcel, readInt19);
                    }
                }
                llf.m(parcel, z33);
                return new b8e(j13, j14, z34);
            case 19:
                int z35 = llf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        llf.y(parcel, readInt20);
                    } else {
                        str5 = llf.h(parcel, readInt20);
                    }
                }
                llf.m(parcel, z35);
                nc4 nc4Var = new nc4();
                nc4Var.a = str5;
                return nc4Var;
            case 20:
                int z36 = llf.z(parcel);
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
                            i = llf.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = llf.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = llf.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = llf.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = llf.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = llf.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = llf.n(parcel, readInt21);
                            break;
                        case '\t':
                            str4 = llf.h(parcel, readInt21);
                            break;
                        default:
                            llf.y(parcel, readInt21);
                            break;
                    }
                }
                llf.m(parcel, z36);
                jh0 jh0Var = new jh0();
                jh0Var.a = i;
                jh0Var.b = i17;
                jh0Var.c = i18;
                jh0Var.d = i19;
                jh0Var.e = i20;
                jh0Var.f = i21;
                jh0Var.h = z37;
                jh0Var.n = str4;
                return jh0Var;
            case 21:
                int z38 = llf.z(parcel);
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
                kwd[] kwdVarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = llf.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = llf.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = llf.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = llf.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = llf.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = llf.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = llf.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = llf.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) llf.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = llf.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = llf.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = llf.r(parcel, readInt22);
                            break;
                        case '\r':
                            kwdVarArr = (kwd[]) llf.k(parcel, readInt22, kwd.CREATOR);
                            break;
                        case 14:
                            f5 = llf.r(parcel, readInt22);
                            break;
                        case 15:
                            f13 = llf.r(parcel, readInt22);
                            break;
                        default:
                            llf.y(parcel, readInt22);
                            break;
                    }
                }
                llf.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, kwdVarArr, f13);
            case 22:
                int z39 = llf.z(parcel);
                String str37 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str3 = llf.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        llf.y(parcel, readInt23);
                    } else {
                        str37 = llf.h(parcel, readInt23);
                    }
                }
                llf.m(parcel, z39);
                yb6 yb6Var = new yb6();
                yb6Var.a = str3;
                yb6Var.b = str37;
                return yb6Var;
            case 23:
                int z40 = llf.z(parcel);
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
                            str38 = llf.h(parcel, readInt24);
                            break;
                        case 3:
                            str39 = llf.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = llf.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = llf.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = llf.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = llf.n(parcel, readInt24);
                            break;
                        case '\b':
                            str40 = llf.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = llf.n(parcel, readInt24);
                            break;
                        case '\n':
                            str41 = llf.h(parcel, readInt24);
                            break;
                        case 11:
                            str42 = llf.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = llf.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = llf.j(parcel, readInt24);
                            break;
                        default:
                            llf.y(parcel, readInt24);
                            break;
                    }
                }
                llf.m(parcel, z40);
                return new ConnectionConfiguration(str38, str39, i24, i25, z41, z42, str40, z43, str41, str42, i26, arrayList15);
            case 24:
                int z44 = llf.z(parcel);
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                v2e v2eVar = null;
                String str47 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str43 = llf.h(parcel, readInt25);
                            break;
                        case 2:
                            str44 = llf.h(parcel, readInt25);
                            break;
                        case 3:
                            str45 = llf.h(parcel, readInt25);
                            break;
                        case 4:
                            str46 = llf.h(parcel, readInt25);
                            break;
                        case 5:
                            v2eVar = (v2e) llf.g(parcel, readInt25, v2e.CREATOR);
                            break;
                        case 6:
                            str47 = llf.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = llf.a(parcel, readInt25);
                            break;
                        default:
                            llf.y(parcel, readInt25);
                            break;
                    }
                }
                llf.m(parcel, z44);
                return new n8e(str43, str44, str45, str46, v2eVar, str47, bundle2);
            case 25:
                int z45 = llf.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = llf.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        llf.y(parcel, readInt26);
                    } else {
                        str2 = llf.h(parcel, readInt26);
                    }
                }
                llf.m(parcel, z45);
                return new Scope(i, str2);
            case 26:
                int z46 = llf.z(parcel);
                gj4 gj4Var = null;
                b4g b4gVar = null;
                tvc tvcVar = null;
                z8g z8gVar = null;
                cxd cxdVar = null;
                nxd nxdVar = null;
                k6g k6gVar = null;
                eyd eydVar = null;
                zc5 zc5Var = null;
                izd izdVar = null;
                s1e s1eVar = null;
                pyd pydVar = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            gj4Var = (gj4) llf.g(parcel, readInt27, gj4.CREATOR);
                            break;
                        case 3:
                            b4gVar = (b4g) llf.g(parcel, readInt27, b4g.CREATOR);
                            break;
                        case 4:
                            tvcVar = (tvc) llf.g(parcel, readInt27, tvc.CREATOR);
                            break;
                        case 5:
                            z8gVar = (z8g) llf.g(parcel, readInt27, z8g.CREATOR);
                            break;
                        case 6:
                            cxdVar = (cxd) llf.g(parcel, readInt27, cxd.CREATOR);
                            break;
                        case 7:
                            nxdVar = (nxd) llf.g(parcel, readInt27, nxd.CREATOR);
                            break;
                        case '\b':
                            k6gVar = (k6g) llf.g(parcel, readInt27, k6g.CREATOR);
                            break;
                        case '\t':
                            eydVar = (eyd) llf.g(parcel, readInt27, eyd.CREATOR);
                            break;
                        case '\n':
                            zc5Var = (zc5) llf.g(parcel, readInt27, zc5.CREATOR);
                            break;
                        case 11:
                            izdVar = (izd) llf.g(parcel, readInt27, izd.CREATOR);
                            break;
                        case '\f':
                            s1eVar = (s1e) llf.g(parcel, readInt27, s1e.CREATOR);
                            break;
                        case '\r':
                            pydVar = (pyd) llf.g(parcel, readInt27, pyd.CREATOR);
                            break;
                        default:
                            llf.y(parcel, readInt27);
                            break;
                    }
                }
                llf.m(parcel, z46);
                return new r70(gj4Var, b4gVar, tvcVar, z8gVar, cxdVar, nxdVar, k6gVar, eydVar, zc5Var, izdVar, s1eVar, pydVar);
            case 27:
                int z47 = llf.z(parcel);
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
                            str48 = llf.h(parcel, readInt28);
                            break;
                        case 3:
                            str49 = llf.h(parcel, readInt28);
                            break;
                        case 4:
                            llf.l(parcel, readInt28, ckd.CREATOR);
                            break;
                        case 5:
                            arrayList16 = llf.j(parcel, readInt28);
                            break;
                        case 6:
                            str50 = llf.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) llf.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str51 = llf.h(parcel, readInt28);
                            break;
                        case '\t':
                            str52 = llf.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = llf.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = llf.o(parcel, readInt28);
                            break;
                        default:
                            llf.y(parcel, readInt28);
                            break;
                    }
                }
                llf.m(parcel, z47);
                return new xt(str48, str49, arrayList16, str50, uri, str51, str52, bool2, bool3);
            case 28:
                int z48 = llf.z(parcel);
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
                        locationRequest = (LocationRequest) llf.g(parcel, readInt29, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z49 = llf.n(parcel, readInt29);
                                break;
                            case '\t':
                                z50 = llf.n(parcel, readInt29);
                                break;
                            case '\n':
                                str53 = llf.h(parcel, readInt29);
                                break;
                            case 11:
                                z51 = llf.n(parcel, readInt29);
                                break;
                            case '\f':
                                z52 = llf.n(parcel, readInt29);
                                break;
                            case '\r':
                                str54 = llf.h(parcel, readInt29);
                                break;
                            case 14:
                                j15 = llf.w(parcel, readInt29);
                                break;
                            default:
                                llf.y(parcel, readInt29);
                                break;
                        }
                    } else {
                        arrayList17 = llf.l(parcel, readInt29, tn2.CREATOR);
                    }
                }
                llf.m(parcel, z48);
                return new rfe(locationRequest, arrayList17, z49, z50, str53, z51, z52, str54, j15);
            default:
                int z53 = llf.z(parcel);
                String str55 = null;
                while (parcel.dataPosition() < z53) {
                    int readInt30 = parcel.readInt();
                    char c14 = (char) readInt30;
                    if (c14 == 2) {
                        str = llf.h(parcel, readInt30);
                    } else if (c14 != 3) {
                        llf.y(parcel, readInt30);
                    } else {
                        str55 = llf.h(parcel, readInt30);
                    }
                }
                llf.m(parcel, z53);
                return new DataItemAssetParcelable(str, str55);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new k7e[i];
            case 1:
                return new g67[i];
            case 2:
                return new nm2[i];
            case 3:
                return new vq5[i];
            case 4:
                return new kwd[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new tu2[i];
            case 7:
                return new s70[i];
            case 8:
                return new ea[i];
            case 9:
                return new i67[i];
            case 10:
                return new k9e[i];
            case 11:
                return new k67[i];
            case 12:
                return new y67[i];
            case 13:
                return new aae[i];
            case 14:
                return new z67[i];
            case 15:
                return new a77[i];
            case 16:
                return new ed7[i];
            case 17:
                return new MediaTrack[i];
            case 18:
                return new b8e[i];
            case 19:
                return new nc4[i];
            case 20:
                return new jh0[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new yb6[i];
            case 23:
                return new ConnectionConfiguration[i];
            case 24:
                return new n8e[i];
            case 25:
                return new Scope[i];
            case 26:
                return new r70[i];
            case 27:
                return new xt[i];
            case 28:
                return new rfe[i];
            default:
                return new DataItemAssetParcelable[i];
        }
    }
}
