// default package

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.wearable.ConnectionConfiguration;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n1g implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ n1g(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v67, types: [java.util.ArrayList] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int readInt;
        Uri uri = null;
        LatLng latLng = null;
        String str = null;
        ukg ukgVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        g1g g1gVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        mh0 mh0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        rkf rkfVar = null;
        ArrayList arrayList2 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z = false;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        switch (this.a) {
            case 0:
                int z2 = e6h.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) e6h.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = e6h.a(parcel, readInt2);
                    } else if (c != 5) {
                        e6h.y(parcel, readInt2);
                    } else {
                        bArr = e6h.b(parcel, readInt2);
                    }
                }
                e6h.m(parcel, z2);
                return new g1g(uri, bundle, bArr);
            case 1:
                int z3 = e6h.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = e6h.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        e6h.y(parcel, readInt3);
                    } else {
                        i20 = e6h.u(parcel, readInt3);
                    }
                }
                e6h.m(parcel, z3);
                return new z1g(i, i20);
            case 2:
                int z4 = e6h.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = e6h.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        e6h.y(parcel, readInt4);
                    } else {
                        arrayList2 = e6h.l(parcel, readInt4, rkf.CREATOR);
                    }
                }
                e6h.m(parcel, z4);
                return new k2g(i19, arrayList2);
            case 3:
                int z5 = e6h.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = e6h.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        e6h.y(parcel, readInt5);
                    } else {
                        rkfVar = (rkf) e6h.g(parcel, readInt5, rkf.CREATOR);
                    }
                }
                e6h.m(parcel, z5);
                return new v2g(i18, rkfVar);
            case 4:
                int z6 = e6h.z(parcel);
                q67 q67Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        q67Var = (q67) e6h.g(parcel, readInt6, q67.CREATOR);
                    } else if (c5 != 3) {
                        e6h.y(parcel, readInt6);
                    } else {
                        str7 = e6h.h(parcel, readInt6);
                    }
                }
                e6h.m(parcel, z6);
                Pattern pattern = pg1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new vsa(q67Var, jSONObject);
            case 5:
                int z7 = e6h.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = e6h.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        e6h.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) e6h.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                e6h.m(parcel, z7);
                return new h3g(i17, parcelFileDescriptor3);
            case 6:
                int z8 = e6h.z(parcel);
                float f = 0.0f;
                String str8 = null;
                String str9 = null;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < z8) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 2:
                            f = e6h.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = e6h.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = e6h.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = e6h.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = e6h.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = e6h.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = e6h.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = e6h.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = e6h.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = e6h.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = e6h.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = e6h.h(parcel, readInt8);
                            break;
                        default:
                            e6h.y(parcel, readInt8);
                            break;
                    }
                }
                e6h.m(parcel, z8);
                return new iqd(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = e6h.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = e6h.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        e6h.y(parcel, readInt9);
                    } else {
                        str10 = e6h.h(parcel, readInt9);
                    }
                }
                e6h.m(parcel, z9);
                return new eie(str6, str10);
            case 8:
                int z10 = e6h.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = e6h.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        e6h.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) e6h.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                e6h.m(parcel, z10);
                return new t3g(i16, parcelFileDescriptor2);
            case 9:
                int z11 = e6h.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = e6h.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = e6h.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        e6h.y(parcel, readInt11);
                    } else {
                        i31 = e6h.u(parcel, readInt11);
                    }
                }
                e6h.m(parcel, z11);
                return new uke(i15, i30, i31);
            case 10:
                int z12 = e6h.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = e6h.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        e6h.y(parcel, readInt12);
                    } else {
                        z13 = e6h.n(parcel, readInt12);
                    }
                }
                e6h.m(parcel, z12);
                return new g4g(i14, z13);
            case 11:
                int z14 = e6h.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = e6h.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = e6h.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        e6h.y(parcel, readInt13);
                    } else {
                        z16 = e6h.n(parcel, readInt13);
                    }
                }
                e6h.m(parcel, z14);
                return new r4g(i13, z15, z16);
            case 12:
                int z17 = e6h.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = e6h.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        e6h.y(parcel, readInt14);
                    } else {
                        z18 = e6h.n(parcel, readInt14);
                    }
                }
                e6h.m(parcel, z17);
                return new p5g(i12, z18);
            case 13:
                int z19 = e6h.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        e6h.y(parcel, readInt15);
                    } else {
                        z = e6h.n(parcel, readInt15);
                    }
                }
                e6h.m(parcel, z19);
                return new r70(z);
            case 14:
                int z20 = e6h.z(parcel);
                b3g b3gVar = j3g.b;
                p3g p3gVar = p3g.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                zyf zyfVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = e6h.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = e6h.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = e6h.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = e6h.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = e6h.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = e6h.h(parcel, readInt16);
                            break;
                        case 7:
                            zyfVar = (zyf) e6h.g(parcel, readInt16, zyf.CREATOR);
                            break;
                        case '\b':
                            p3gVar = e6h.l(parcel, readInt16, ig4.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt16);
                            break;
                    }
                }
                e6h.m(parcel, z20);
                return new zyf(i32, i33, str11, str12, str13, i34, p3gVar, zyfVar);
            case 15:
                int z21 = e6h.z(parcel);
                long j = 0;
                qq5[] qq5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                qq5VarArr = (qq5[]) e6h.k(parcel, readInt, qq5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = e6h.u(parcel, readInt);
                            } else if (c13 != 5) {
                                e6h.y(parcel, readInt);
                            } else {
                                z22 = e6h.n(parcel, readInt);
                            }
                        }
                    }
                    e6h.m(parcel, z21);
                    return new dzf(j2, qq5VarArr, i35, z22);
                    j = e6h.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = e6h.z(parcel);
                String str14 = null;
                String str15 = null;
                nh0[] nh0VarArr = null;
                kh0[] kh0VarArr = null;
                String[] strArr = null;
                fh0[] fh0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mh0Var = (mh0) e6h.g(parcel, readInt17, mh0.CREATOR);
                            break;
                        case 3:
                            str14 = e6h.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = e6h.h(parcel, readInt17);
                            break;
                        case 5:
                            nh0VarArr = (nh0[]) e6h.k(parcel, readInt17, nh0.CREATOR);
                            break;
                        case 6:
                            kh0VarArr = (kh0[]) e6h.k(parcel, readInt17, kh0.CREATOR);
                            break;
                        case 7:
                            strArr = e6h.i(parcel, readInt17);
                            break;
                        case '\b':
                            fh0VarArr = (fh0[]) e6h.k(parcel, readInt17, fh0.CREATOR);
                            break;
                        default:
                            e6h.y(parcel, readInt17);
                            break;
                    }
                }
                e6h.m(parcel, z23);
                ih0 ih0Var = new ih0();
                ih0Var.a = mh0Var;
                ih0Var.b = str14;
                ih0Var.c = str15;
                ih0Var.d = nh0VarArr;
                ih0Var.e = kh0VarArr;
                ih0Var.f = strArr;
                ih0Var.h = fh0VarArr;
                return ih0Var;
            case 17:
                int z24 = e6h.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = e6h.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = e6h.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = e6h.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = e6h.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = e6h.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = e6h.r(parcel, readInt18);
                            break;
                        default:
                            e6h.y(parcel, readInt18);
                            break;
                    }
                }
                e6h.m(parcel, z24);
                oag oagVar = new oag();
                oagVar.a = i11;
                oagVar.b = i36;
                oagVar.c = i37;
                oagVar.d = z25;
                oagVar.e = z26;
                oagVar.f = f2;
                return oagVar;
            case 18:
                int z27 = e6h.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = e6h.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = e6h.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = e6h.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = e6h.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        e6h.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) e6h.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                e6h.m(parcel, z27);
                ag1 ag1Var = new ag1();
                ag1Var.a = str5;
                ag1Var.b = str17;
                ag1Var.c = str16;
                ag1Var.d = i38;
                ag1Var.e = userAddress;
                return ag1Var;
            case 19:
                int z28 = e6h.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                nx2 nx2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = e6h.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = e6h.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) e6h.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        e6h.y(parcel, readInt20);
                    } else {
                        nx2Var = (nx2) e6h.g(parcel, readInt20, nx2.CREATOR);
                    }
                }
                e6h.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, nx2Var);
            case 20:
                int z29 = e6h.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = e6h.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        e6h.y(parcel, readInt21);
                    } else {
                        str3 = e6h.h(parcel, readInt21);
                    }
                }
                e6h.m(parcel, z29);
                return new v5g(i10, str3);
            case 21:
                int z30 = e6h.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = e6h.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        e6h.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) e6h.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                e6h.m(parcel, z30);
                return new h6g(i9, connectionConfiguration);
            case 22:
                int z31 = e6h.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = e6h.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        e6h.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) e6h.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                e6h.m(parcel, z31);
                return new q6g(i8, connectionConfigurationArr);
            case 23:
                int z32 = e6h.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = e6h.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        e6h.y(parcel, readInt24);
                    } else {
                        arrayList = e6h.l(parcel, readInt24, ukg.CREATOR);
                    }
                }
                e6h.m(parcel, z32);
                return new b7g(i7, arrayList);
            case 24:
                int z33 = e6h.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = e6h.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        e6h.y(parcel, readInt25);
                    } else {
                        g1gVar = (g1g) e6h.g(parcel, readInt25, g1g.CREATOR);
                    }
                }
                e6h.m(parcel, z33);
                return new k7g(i6, g1gVar);
            case 25:
                int z34 = e6h.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = e6h.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        e6h.y(parcel, readInt26);
                    } else {
                        str2 = e6h.h(parcel, readInt26);
                    }
                }
                e6h.m(parcel, z34);
                return new t7g(i5, str2);
            case 26:
                int z35 = e6h.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = e6h.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        e6h.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) e6h.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                e6h.m(parcel, z35);
                return new d8g(i4, parcelFileDescriptor);
            case 27:
                int z36 = e6h.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = e6h.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        e6h.y(parcel, readInt28);
                    } else {
                        ukgVar = (ukg) e6h.g(parcel, readInt28, ukg.CREATOR);
                    }
                }
                e6h.m(parcel, z36);
                return new m8g(i3, ukgVar);
            case 28:
                int z37 = e6h.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = e6h.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        e6h.y(parcel, readInt29);
                    } else {
                        str = e6h.h(parcel, readInt29);
                    }
                }
                e6h.m(parcel, z37);
                return new w8g(i2, str);
            default:
                int z38 = e6h.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) e6h.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        e6h.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) e6h.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                e6h.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new g1g[i];
            case 1:
                return new z1g[i];
            case 2:
                return new k2g[i];
            case 3:
                return new v2g[i];
            case 4:
                return new vsa[i];
            case 5:
                return new h3g[i];
            case 6:
                return new iqd[i];
            case 7:
                return new eie[i];
            case 8:
                return new t3g[i];
            case 9:
                return new uke[i];
            case 10:
                return new g4g[i];
            case 11:
                return new r4g[i];
            case 12:
                return new p5g[i];
            case 13:
                return new r70[i];
            case 14:
                return new zyf[i];
            case 15:
                return new dzf[i];
            case 16:
                return new ih0[i];
            case 17:
                return new oag[i];
            case 18:
                return new ag1[i];
            case 19:
                return new Status[i];
            case 20:
                return new v5g[i];
            case 21:
                return new h6g[i];
            case 22:
                return new q6g[i];
            case 23:
                return new b7g[i];
            case 24:
                return new k7g[i];
            case 25:
                return new t7g[i];
            case 26:
                return new d8g[i];
            case 27:
                return new m8g[i];
            case 28:
                return new w8g[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
