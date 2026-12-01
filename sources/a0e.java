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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class a0e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ a0e(byte b) {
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
        jje jjeVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        tzd tzdVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ef0 ef0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        bjd bjdVar = null;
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
                int z2 = x3f.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) x3f.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = x3f.a(parcel, readInt2);
                    } else if (c != 5) {
                        x3f.y(parcel, readInt2);
                    } else {
                        bArr = x3f.b(parcel, readInt2);
                    }
                }
                x3f.m(parcel, z2);
                return new tzd(uri, bundle, bArr);
            case 1:
                int z3 = x3f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = x3f.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        x3f.y(parcel, readInt3);
                    } else {
                        i20 = x3f.u(parcel, readInt3);
                    }
                }
                x3f.m(parcel, z3);
                return new m0e(i, i20);
            case 2:
                int z4 = x3f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = x3f.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        x3f.y(parcel, readInt4);
                    } else {
                        arrayList2 = x3f.l(parcel, readInt4, bjd.CREATOR);
                    }
                }
                x3f.m(parcel, z4);
                return new x0e(i19, arrayList2);
            case 3:
                int z5 = x3f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = x3f.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        x3f.y(parcel, readInt5);
                    } else {
                        bjdVar = (bjd) x3f.g(parcel, readInt5, bjd.CREATOR);
                    }
                }
                x3f.m(parcel, z5);
                return new i1e(i18, bjdVar);
            case 4:
                int z6 = x3f.z(parcel);
                nw6 nw6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        nw6Var = (nw6) x3f.g(parcel, readInt6, nw6.CREATOR);
                    } else if (c5 != 3) {
                        x3f.y(parcel, readInt6);
                    } else {
                        str7 = x3f.h(parcel, readInt6);
                    }
                }
                x3f.m(parcel, z6);
                Pattern pattern = ee1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new ffa(nw6Var, jSONObject);
            case 5:
                int z7 = x3f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = x3f.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        x3f.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) x3f.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                x3f.m(parcel, z7);
                return new u1e(i17, parcelFileDescriptor3);
            case 6:
                int z8 = x3f.z(parcel);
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
                            f = x3f.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = x3f.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = x3f.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = x3f.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = x3f.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = x3f.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = x3f.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = x3f.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = x3f.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = x3f.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = x3f.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = x3f.h(parcel, readInt8);
                            break;
                        default:
                            x3f.y(parcel, readInt8);
                            break;
                    }
                }
                x3f.m(parcel, z8);
                return new yrb(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = x3f.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = x3f.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        x3f.y(parcel, readInt9);
                    } else {
                        str10 = x3f.h(parcel, readInt9);
                    }
                }
                x3f.m(parcel, z9);
                return new jic(str6, str10);
            case 8:
                int z10 = x3f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = x3f.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        x3f.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) x3f.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                x3f.m(parcel, z10);
                return new g2e(i16, parcelFileDescriptor2);
            case 9:
                int z11 = x3f.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = x3f.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = x3f.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        x3f.y(parcel, readInt11);
                    } else {
                        i31 = x3f.u(parcel, readInt11);
                    }
                }
                x3f.m(parcel, z11);
                return new ikc(i15, i30, i31);
            case 10:
                int z12 = x3f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = x3f.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        x3f.y(parcel, readInt12);
                    } else {
                        z13 = x3f.n(parcel, readInt12);
                    }
                }
                x3f.m(parcel, z12);
                return new s2e(i14, z13);
            case 11:
                int z14 = x3f.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = x3f.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = x3f.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        x3f.y(parcel, readInt13);
                    } else {
                        z16 = x3f.n(parcel, readInt13);
                    }
                }
                x3f.m(parcel, z14);
                return new d3e(i13, z15, z16);
            case 12:
                int z17 = x3f.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = x3f.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        x3f.y(parcel, readInt14);
                    } else {
                        z18 = x3f.n(parcel, readInt14);
                    }
                }
                x3f.m(parcel, z17);
                return new c4e(i12, z18);
            case 13:
                int z19 = x3f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        x3f.y(parcel, readInt15);
                    } else {
                        z = x3f.n(parcel, readInt15);
                    }
                }
                x3f.m(parcel, z19);
                return new j50(z);
            case 14:
                int z20 = x3f.z(parcel);
                o1e o1eVar = w1e.b;
                c2e c2eVar = c2e.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                lxd lxdVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = x3f.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = x3f.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = x3f.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = x3f.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = x3f.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = x3f.h(parcel, readInt16);
                            break;
                        case 7:
                            lxdVar = (lxd) x3f.g(parcel, readInt16, lxd.CREATOR);
                            break;
                        case '\b':
                            c2eVar = x3f.l(parcel, readInt16, ga4.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt16);
                            break;
                    }
                }
                x3f.m(parcel, z20);
                return new lxd(i32, i33, str11, str12, str13, i34, c2eVar, lxdVar);
            case 15:
                int z21 = x3f.z(parcel);
                long j = 0;
                nh5[] nh5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                nh5VarArr = (nh5[]) x3f.k(parcel, readInt, nh5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = x3f.u(parcel, readInt);
                            } else if (c13 != 5) {
                                x3f.y(parcel, readInt);
                            } else {
                                z22 = x3f.n(parcel, readInt);
                            }
                        }
                    }
                    x3f.m(parcel, z21);
                    return new qxd(j2, nh5VarArr, i35, z22);
                    j = x3f.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = x3f.z(parcel);
                String str14 = null;
                String str15 = null;
                ff0[] ff0VarArr = null;
                cf0[] cf0VarArr = null;
                String[] strArr = null;
                xe0[] xe0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            ef0Var = (ef0) x3f.g(parcel, readInt17, ef0.CREATOR);
                            break;
                        case 3:
                            str14 = x3f.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = x3f.h(parcel, readInt17);
                            break;
                        case 5:
                            ff0VarArr = (ff0[]) x3f.k(parcel, readInt17, ff0.CREATOR);
                            break;
                        case 6:
                            cf0VarArr = (cf0[]) x3f.k(parcel, readInt17, cf0.CREATOR);
                            break;
                        case 7:
                            strArr = x3f.i(parcel, readInt17);
                            break;
                        case '\b':
                            xe0VarArr = (xe0[]) x3f.k(parcel, readInt17, xe0.CREATOR);
                            break;
                        default:
                            x3f.y(parcel, readInt17);
                            break;
                    }
                }
                x3f.m(parcel, z23);
                af0 af0Var = new af0();
                af0Var.a = ef0Var;
                af0Var.b = str14;
                af0Var.c = str15;
                af0Var.d = ff0VarArr;
                af0Var.e = cf0VarArr;
                af0Var.f = strArr;
                af0Var.h = xe0VarArr;
                return af0Var;
            case 17:
                int z24 = x3f.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = x3f.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = x3f.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = x3f.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = x3f.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = x3f.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = x3f.r(parcel, readInt18);
                            break;
                        default:
                            x3f.y(parcel, readInt18);
                            break;
                    }
                }
                x3f.m(parcel, z24);
                c9e c9eVar = new c9e();
                c9eVar.a = i11;
                c9eVar.b = i36;
                c9eVar.c = i37;
                c9eVar.d = z25;
                c9eVar.e = z26;
                c9eVar.f = f2;
                return c9eVar;
            case 18:
                int z27 = x3f.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = x3f.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = x3f.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = x3f.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = x3f.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        x3f.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) x3f.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                x3f.m(parcel, z27);
                pd1 pd1Var = new pd1();
                pd1Var.a = str5;
                pd1Var.b = str17;
                pd1Var.c = str16;
                pd1Var.d = i38;
                pd1Var.e = userAddress;
                return pd1Var;
            case 19:
                int z28 = x3f.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                zt2 zt2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = x3f.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = x3f.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) x3f.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        x3f.y(parcel, readInt20);
                    } else {
                        zt2Var = (zt2) x3f.g(parcel, readInt20, zt2.CREATOR);
                    }
                }
                x3f.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, zt2Var);
            case 20:
                int z29 = x3f.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = x3f.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        x3f.y(parcel, readInt21);
                    } else {
                        str3 = x3f.h(parcel, readInt21);
                    }
                }
                x3f.m(parcel, z29);
                return new i4e(i10, str3);
            case 21:
                int z30 = x3f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = x3f.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        x3f.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) x3f.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                x3f.m(parcel, z30);
                return new v4e(i9, connectionConfiguration);
            case 22:
                int z31 = x3f.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = x3f.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        x3f.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) x3f.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                x3f.m(parcel, z31);
                return new e5e(i8, connectionConfigurationArr);
            case 23:
                int z32 = x3f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = x3f.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        x3f.y(parcel, readInt24);
                    } else {
                        arrayList = x3f.l(parcel, readInt24, jje.CREATOR);
                    }
                }
                x3f.m(parcel, z32);
                return new p5e(i7, arrayList);
            case 24:
                int z33 = x3f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = x3f.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        x3f.y(parcel, readInt25);
                    } else {
                        tzdVar = (tzd) x3f.g(parcel, readInt25, tzd.CREATOR);
                    }
                }
                x3f.m(parcel, z33);
                return new y5e(i6, tzdVar);
            case 25:
                int z34 = x3f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = x3f.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        x3f.y(parcel, readInt26);
                    } else {
                        str2 = x3f.h(parcel, readInt26);
                    }
                }
                x3f.m(parcel, z34);
                return new h6e(i5, str2);
            case 26:
                int z35 = x3f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = x3f.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        x3f.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) x3f.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                x3f.m(parcel, z35);
                return new r6e(i4, parcelFileDescriptor);
            case 27:
                int z36 = x3f.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = x3f.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        x3f.y(parcel, readInt28);
                    } else {
                        jjeVar = (jje) x3f.g(parcel, readInt28, jje.CREATOR);
                    }
                }
                x3f.m(parcel, z36);
                return new a7e(i3, jjeVar);
            case 28:
                int z37 = x3f.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = x3f.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        x3f.y(parcel, readInt29);
                    } else {
                        str = x3f.h(parcel, readInt29);
                    }
                }
                x3f.m(parcel, z37);
                return new k7e(i2, str);
            default:
                int z38 = x3f.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) x3f.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        x3f.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) x3f.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                x3f.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new tzd[i];
            case 1:
                return new m0e[i];
            case 2:
                return new x0e[i];
            case 3:
                return new i1e[i];
            case 4:
                return new ffa[i];
            case 5:
                return new u1e[i];
            case 6:
                return new yrb[i];
            case 7:
                return new jic[i];
            case 8:
                return new g2e[i];
            case 9:
                return new ikc[i];
            case 10:
                return new s2e[i];
            case 11:
                return new d3e[i];
            case 12:
                return new c4e[i];
            case 13:
                return new j50[i];
            case 14:
                return new lxd[i];
            case 15:
                return new qxd[i];
            case 16:
                return new af0[i];
            case 17:
                return new c9e[i];
            case 18:
                return new pd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new i4e[i];
            case 21:
                return new v4e[i];
            case 22:
                return new e5e[i];
            case 23:
                return new p5e[i];
            case 24:
                return new y5e[i];
            case 25:
                return new h6e[i];
            case 26:
                return new r6e[i];
            case 27:
                return new a7e[i];
            case 28:
                return new k7e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
