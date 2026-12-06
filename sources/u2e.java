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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class u2e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ u2e(byte b) {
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
        cme cmeVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        n2e n2eVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        xf0 xf0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        uld uldVar = null;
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
                int z2 = t6f.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) t6f.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = t6f.a(parcel, readInt2);
                    } else if (c != 5) {
                        t6f.y(parcel, readInt2);
                    } else {
                        bArr = t6f.b(parcel, readInt2);
                    }
                }
                t6f.m(parcel, z2);
                return new n2e(uri, bundle, bArr);
            case 1:
                int z3 = t6f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = t6f.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        t6f.y(parcel, readInt3);
                    } else {
                        i20 = t6f.u(parcel, readInt3);
                    }
                }
                t6f.m(parcel, z3);
                return new g3e(i, i20);
            case 2:
                int z4 = t6f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = t6f.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        t6f.y(parcel, readInt4);
                    } else {
                        arrayList2 = t6f.l(parcel, readInt4, uld.CREATOR);
                    }
                }
                t6f.m(parcel, z4);
                return new r3e(i19, arrayList2);
            case 3:
                int z5 = t6f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = t6f.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        t6f.y(parcel, readInt5);
                    } else {
                        uldVar = (uld) t6f.g(parcel, readInt5, uld.CREATOR);
                    }
                }
                t6f.m(parcel, z5);
                return new c4e(i18, uldVar);
            case 4:
                int z6 = t6f.z(parcel);
                yx6 yx6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        yx6Var = (yx6) t6f.g(parcel, readInt6, yx6.CREATOR);
                    } else if (c5 != 3) {
                        t6f.y(parcel, readInt6);
                    } else {
                        str7 = t6f.h(parcel, readInt6);
                    }
                }
                t6f.m(parcel, z6);
                Pattern pattern = we1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new mha(yx6Var, jSONObject);
            case 5:
                int z7 = t6f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = t6f.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        t6f.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) t6f.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                t6f.m(parcel, z7);
                return new o4e(i17, parcelFileDescriptor3);
            case 6:
                int z8 = t6f.z(parcel);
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
                            f = t6f.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = t6f.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = t6f.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = t6f.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = t6f.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = t6f.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = t6f.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = t6f.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = t6f.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = t6f.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = t6f.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = t6f.h(parcel, readInt8);
                            break;
                        default:
                            t6f.y(parcel, readInt8);
                            break;
                    }
                }
                t6f.m(parcel, z8);
                return new lub(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = t6f.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = t6f.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        t6f.y(parcel, readInt9);
                    } else {
                        str10 = t6f.h(parcel, readInt9);
                    }
                }
                t6f.m(parcel, z9);
                return new alc(str6, str10);
            case 8:
                int z10 = t6f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = t6f.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        t6f.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) t6f.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                t6f.m(parcel, z10);
                return new a5e(i16, parcelFileDescriptor2);
            case 9:
                int z11 = t6f.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = t6f.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = t6f.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        t6f.y(parcel, readInt11);
                    } else {
                        i31 = t6f.u(parcel, readInt11);
                    }
                }
                t6f.m(parcel, z11);
                return new ymc(i15, i30, i31);
            case 10:
                int z12 = t6f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = t6f.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        t6f.y(parcel, readInt12);
                    } else {
                        z13 = t6f.n(parcel, readInt12);
                    }
                }
                t6f.m(parcel, z12);
                return new m5e(i14, z13);
            case 11:
                int z14 = t6f.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = t6f.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = t6f.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        t6f.y(parcel, readInt13);
                    } else {
                        z16 = t6f.n(parcel, readInt13);
                    }
                }
                t6f.m(parcel, z14);
                return new x5e(i13, z15, z16);
            case 12:
                int z17 = t6f.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = t6f.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        t6f.y(parcel, readInt14);
                    } else {
                        z18 = t6f.n(parcel, readInt14);
                    }
                }
                t6f.m(parcel, z17);
                return new v6e(i12, z18);
            case 13:
                int z19 = t6f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        t6f.y(parcel, readInt15);
                    } else {
                        z = t6f.n(parcel, readInt15);
                    }
                }
                t6f.m(parcel, z19);
                return new c60(z);
            case 14:
                int z20 = t6f.z(parcel);
                i4e i4eVar = q4e.b;
                w4e w4eVar = w4e.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                e0e e0eVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = t6f.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = t6f.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = t6f.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = t6f.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = t6f.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = t6f.h(parcel, readInt16);
                            break;
                        case 7:
                            e0eVar = (e0e) t6f.g(parcel, readInt16, e0e.CREATOR);
                            break;
                        case '\b':
                            w4eVar = t6f.l(parcel, readInt16, eb4.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt16);
                            break;
                    }
                }
                t6f.m(parcel, z20);
                return new e0e(i32, i33, str11, str12, str13, i34, w4eVar, e0eVar);
            case 15:
                int z21 = t6f.z(parcel);
                long j = 0;
                xi5[] xi5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                xi5VarArr = (xi5[]) t6f.k(parcel, readInt, xi5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = t6f.u(parcel, readInt);
                            } else if (c13 != 5) {
                                t6f.y(parcel, readInt);
                            } else {
                                z22 = t6f.n(parcel, readInt);
                            }
                        }
                    }
                    t6f.m(parcel, z21);
                    return new j0e(j2, xi5VarArr, i35, z22);
                    j = t6f.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = t6f.z(parcel);
                String str14 = null;
                String str15 = null;
                yf0[] yf0VarArr = null;
                vf0[] vf0VarArr = null;
                String[] strArr = null;
                qf0[] qf0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            xf0Var = (xf0) t6f.g(parcel, readInt17, xf0.CREATOR);
                            break;
                        case 3:
                            str14 = t6f.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = t6f.h(parcel, readInt17);
                            break;
                        case 5:
                            yf0VarArr = (yf0[]) t6f.k(parcel, readInt17, yf0.CREATOR);
                            break;
                        case 6:
                            vf0VarArr = (vf0[]) t6f.k(parcel, readInt17, vf0.CREATOR);
                            break;
                        case 7:
                            strArr = t6f.i(parcel, readInt17);
                            break;
                        case '\b':
                            qf0VarArr = (qf0[]) t6f.k(parcel, readInt17, qf0.CREATOR);
                            break;
                        default:
                            t6f.y(parcel, readInt17);
                            break;
                    }
                }
                t6f.m(parcel, z23);
                tf0 tf0Var = new tf0();
                tf0Var.a = xf0Var;
                tf0Var.b = str14;
                tf0Var.c = str15;
                tf0Var.d = yf0VarArr;
                tf0Var.e = vf0VarArr;
                tf0Var.f = strArr;
                tf0Var.h = qf0VarArr;
                return tf0Var;
            case 17:
                int z24 = t6f.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = t6f.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = t6f.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = t6f.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = t6f.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = t6f.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = t6f.r(parcel, readInt18);
                            break;
                        default:
                            t6f.y(parcel, readInt18);
                            break;
                    }
                }
                t6f.m(parcel, z24);
                vbe vbeVar = new vbe();
                vbeVar.a = i11;
                vbeVar.b = i36;
                vbeVar.c = i37;
                vbeVar.d = z25;
                vbeVar.e = z26;
                vbeVar.f = f2;
                return vbeVar;
            case 18:
                int z27 = t6f.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = t6f.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = t6f.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = t6f.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = t6f.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        t6f.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) t6f.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                t6f.m(parcel, z27);
                he1 he1Var = new he1();
                he1Var.a = str5;
                he1Var.b = str17;
                he1Var.c = str16;
                he1Var.d = i38;
                he1Var.e = userAddress;
                return he1Var;
            case 19:
                int z28 = t6f.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                wu2 wu2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = t6f.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = t6f.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) t6f.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        t6f.y(parcel, readInt20);
                    } else {
                        wu2Var = (wu2) t6f.g(parcel, readInt20, wu2.CREATOR);
                    }
                }
                t6f.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, wu2Var);
            case 20:
                int z29 = t6f.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = t6f.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        t6f.y(parcel, readInt21);
                    } else {
                        str3 = t6f.h(parcel, readInt21);
                    }
                }
                t6f.m(parcel, z29);
                return new b7e(i10, str3);
            case 21:
                int z30 = t6f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = t6f.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        t6f.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) t6f.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                t6f.m(parcel, z30);
                return new o7e(i9, connectionConfiguration);
            case 22:
                int z31 = t6f.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = t6f.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        t6f.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) t6f.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                t6f.m(parcel, z31);
                return new x7e(i8, connectionConfigurationArr);
            case 23:
                int z32 = t6f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = t6f.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        t6f.y(parcel, readInt24);
                    } else {
                        arrayList = t6f.l(parcel, readInt24, cme.CREATOR);
                    }
                }
                t6f.m(parcel, z32);
                return new i8e(i7, arrayList);
            case 24:
                int z33 = t6f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = t6f.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        t6f.y(parcel, readInt25);
                    } else {
                        n2eVar = (n2e) t6f.g(parcel, readInt25, n2e.CREATOR);
                    }
                }
                t6f.m(parcel, z33);
                return new r8e(i6, n2eVar);
            case 25:
                int z34 = t6f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = t6f.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        t6f.y(parcel, readInt26);
                    } else {
                        str2 = t6f.h(parcel, readInt26);
                    }
                }
                t6f.m(parcel, z34);
                return new a9e(i5, str2);
            case 26:
                int z35 = t6f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = t6f.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        t6f.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) t6f.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                t6f.m(parcel, z35);
                return new k9e(i4, parcelFileDescriptor);
            case 27:
                int z36 = t6f.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = t6f.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        t6f.y(parcel, readInt28);
                    } else {
                        cmeVar = (cme) t6f.g(parcel, readInt28, cme.CREATOR);
                    }
                }
                t6f.m(parcel, z36);
                return new t9e(i3, cmeVar);
            case 28:
                int z37 = t6f.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = t6f.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        t6f.y(parcel, readInt29);
                    } else {
                        str = t6f.h(parcel, readInt29);
                    }
                }
                t6f.m(parcel, z37);
                return new dae(i2, str);
            default:
                int z38 = t6f.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) t6f.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        t6f.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) t6f.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                t6f.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n2e[i];
            case 1:
                return new g3e[i];
            case 2:
                return new r3e[i];
            case 3:
                return new c4e[i];
            case 4:
                return new mha[i];
            case 5:
                return new o4e[i];
            case 6:
                return new lub[i];
            case 7:
                return new alc[i];
            case 8:
                return new a5e[i];
            case 9:
                return new ymc[i];
            case 10:
                return new m5e[i];
            case 11:
                return new x5e[i];
            case 12:
                return new v6e[i];
            case 13:
                return new c60[i];
            case 14:
                return new e0e[i];
            case 15:
                return new j0e[i];
            case 16:
                return new tf0[i];
            case 17:
                return new vbe[i];
            case 18:
                return new he1[i];
            case 19:
                return new Status[i];
            case 20:
                return new b7e[i];
            case 21:
                return new o7e[i];
            case 22:
                return new x7e[i];
            case 23:
                return new i8e[i];
            case 24:
                return new r8e[i];
            case 25:
                return new a9e[i];
            case 26:
                return new k9e[i];
            case 27:
                return new t9e[i];
            case 28:
                return new dae[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
