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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rfe implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ rfe(byte b) {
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
        aze azeVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        kfe kfeVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        og0 og0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        wyd wydVar = null;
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
                int z2 = gkf.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) gkf.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = gkf.a(parcel, readInt2);
                    } else if (c != 5) {
                        gkf.y(parcel, readInt2);
                    } else {
                        bArr = gkf.b(parcel, readInt2);
                    }
                }
                gkf.m(parcel, z2);
                return new kfe(uri, bundle, bArr);
            case 1:
                int z3 = gkf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = gkf.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        gkf.y(parcel, readInt3);
                    } else {
                        i20 = gkf.u(parcel, readInt3);
                    }
                }
                gkf.m(parcel, z3);
                return new dge(i, i20);
            case 2:
                int z4 = gkf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = gkf.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        gkf.y(parcel, readInt4);
                    } else {
                        arrayList2 = gkf.l(parcel, readInt4, wyd.CREATOR);
                    }
                }
                gkf.m(parcel, z4);
                return new oge(i19, arrayList2);
            case 3:
                int z5 = gkf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = gkf.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        gkf.y(parcel, readInt5);
                    } else {
                        wydVar = (wyd) gkf.g(parcel, readInt5, wyd.CREATOR);
                    }
                }
                gkf.m(parcel, z5);
                return new zge(i18, wydVar);
            case 4:
                int z6 = gkf.z(parcel);
                l57 l57Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        l57Var = (l57) gkf.g(parcel, readInt6, l57.CREATOR);
                    } else if (c5 != 3) {
                        gkf.y(parcel, readInt6);
                    } else {
                        str7 = gkf.h(parcel, readInt6);
                    }
                }
                gkf.m(parcel, z6);
                Pattern pattern = vf1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new mra(l57Var, jSONObject);
            case 5:
                int z7 = gkf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = gkf.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        gkf.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) gkf.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                gkf.m(parcel, z7);
                return new lhe(i17, parcelFileDescriptor3);
            case 6:
                int z8 = gkf.z(parcel);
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
                            f = gkf.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = gkf.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = gkf.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = gkf.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = gkf.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = gkf.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = gkf.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = gkf.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = gkf.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = gkf.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = gkf.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = gkf.h(parcel, readInt8);
                            break;
                        default:
                            gkf.y(parcel, readInt8);
                            break;
                    }
                }
                gkf.m(parcel, z8);
                return new c5c(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = gkf.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = gkf.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        gkf.y(parcel, readInt9);
                    } else {
                        str10 = gkf.h(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z9);
                return new mwc(str6, str10);
            case 8:
                int z10 = gkf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = gkf.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        gkf.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) gkf.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                gkf.m(parcel, z10);
                return new xhe(i16, parcelFileDescriptor2);
            case 9:
                int z11 = gkf.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = gkf.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = gkf.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        gkf.y(parcel, readInt11);
                    } else {
                        i31 = gkf.u(parcel, readInt11);
                    }
                }
                gkf.m(parcel, z11);
                return new ezc(i15, i30, i31);
            case 10:
                int z12 = gkf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = gkf.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        gkf.y(parcel, readInt12);
                    } else {
                        z13 = gkf.n(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z12);
                return new kie(i14, z13);
            case 11:
                int z14 = gkf.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = gkf.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = gkf.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        gkf.y(parcel, readInt13);
                    } else {
                        z16 = gkf.n(parcel, readInt13);
                    }
                }
                gkf.m(parcel, z14);
                return new vie(i13, z15, z16);
            case 12:
                int z17 = gkf.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = gkf.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        gkf.y(parcel, readInt14);
                    } else {
                        z18 = gkf.n(parcel, readInt14);
                    }
                }
                gkf.m(parcel, z17);
                return new tje(i12, z18);
            case 13:
                int z19 = gkf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        gkf.y(parcel, readInt15);
                    } else {
                        z = gkf.n(parcel, readInt15);
                    }
                }
                gkf.m(parcel, z19);
                return new t60(z);
            case 14:
                int z20 = gkf.z(parcel);
                fhe fheVar = nhe.b;
                the theVar = the.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                cde cdeVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = gkf.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = gkf.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = gkf.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = gkf.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = gkf.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = gkf.h(parcel, readInt16);
                            break;
                        case 7:
                            cdeVar = (cde) gkf.g(parcel, readInt16, cde.CREATOR);
                            break;
                        case '\b':
                            theVar = gkf.l(parcel, readInt16, lf4.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt16);
                            break;
                    }
                }
                gkf.m(parcel, z20);
                return new cde(i32, i33, str11, str12, str13, i34, theVar, cdeVar);
            case 15:
                int z21 = gkf.z(parcel);
                long j = 0;
                sp5[] sp5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                sp5VarArr = (sp5[]) gkf.k(parcel, readInt, sp5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = gkf.u(parcel, readInt);
                            } else if (c13 != 5) {
                                gkf.y(parcel, readInt);
                            } else {
                                z22 = gkf.n(parcel, readInt);
                            }
                        }
                    }
                    gkf.m(parcel, z21);
                    return new gde(j2, sp5VarArr, i35, z22);
                    j = gkf.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = gkf.z(parcel);
                String str14 = null;
                String str15 = null;
                pg0[] pg0VarArr = null;
                mg0[] mg0VarArr = null;
                String[] strArr = null;
                hg0[] hg0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            og0Var = (og0) gkf.g(parcel, readInt17, og0.CREATOR);
                            break;
                        case 3:
                            str14 = gkf.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = gkf.h(parcel, readInt17);
                            break;
                        case 5:
                            pg0VarArr = (pg0[]) gkf.k(parcel, readInt17, pg0.CREATOR);
                            break;
                        case 6:
                            mg0VarArr = (mg0[]) gkf.k(parcel, readInt17, mg0.CREATOR);
                            break;
                        case 7:
                            strArr = gkf.i(parcel, readInt17);
                            break;
                        case '\b':
                            hg0VarArr = (hg0[]) gkf.k(parcel, readInt17, hg0.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt17);
                            break;
                    }
                }
                gkf.m(parcel, z23);
                kg0 kg0Var = new kg0();
                kg0Var.a = og0Var;
                kg0Var.b = str14;
                kg0Var.c = str15;
                kg0Var.d = pg0VarArr;
                kg0Var.e = mg0VarArr;
                kg0Var.f = strArr;
                kg0Var.h = hg0VarArr;
                return kg0Var;
            case 17:
                int z24 = gkf.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = gkf.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = gkf.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = gkf.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = gkf.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = gkf.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = gkf.r(parcel, readInt18);
                            break;
                        default:
                            gkf.y(parcel, readInt18);
                            break;
                    }
                }
                gkf.m(parcel, z24);
                toe toeVar = new toe();
                toeVar.a = i11;
                toeVar.b = i36;
                toeVar.c = i37;
                toeVar.d = z25;
                toeVar.e = z26;
                toeVar.f = f2;
                return toeVar;
            case 18:
                int z27 = gkf.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = gkf.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = gkf.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = gkf.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = gkf.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        gkf.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) gkf.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                gkf.m(parcel, z27);
                gf1 gf1Var = new gf1();
                gf1Var.a = str5;
                gf1Var.b = str17;
                gf1Var.c = str16;
                gf1Var.d = i38;
                gf1Var.e = userAddress;
                return gf1Var;
            case 19:
                int z28 = gkf.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                sw2 sw2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = gkf.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = gkf.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) gkf.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        gkf.y(parcel, readInt20);
                    } else {
                        sw2Var = (sw2) gkf.g(parcel, readInt20, sw2.CREATOR);
                    }
                }
                gkf.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, sw2Var);
            case 20:
                int z29 = gkf.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = gkf.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        gkf.y(parcel, readInt21);
                    } else {
                        str3 = gkf.h(parcel, readInt21);
                    }
                }
                gkf.m(parcel, z29);
                return new zje(i10, str3);
            case 21:
                int z30 = gkf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = gkf.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        gkf.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) gkf.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                gkf.m(parcel, z30);
                return new lke(i9, connectionConfiguration);
            case 22:
                int z31 = gkf.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = gkf.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        gkf.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) gkf.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                gkf.m(parcel, z31);
                return new vke(i8, connectionConfigurationArr);
            case 23:
                int z32 = gkf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = gkf.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        gkf.y(parcel, readInt24);
                    } else {
                        arrayList = gkf.l(parcel, readInt24, aze.CREATOR);
                    }
                }
                gkf.m(parcel, z32);
                return new gle(i7, arrayList);
            case 24:
                int z33 = gkf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = gkf.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        gkf.y(parcel, readInt25);
                    } else {
                        kfeVar = (kfe) gkf.g(parcel, readInt25, kfe.CREATOR);
                    }
                }
                gkf.m(parcel, z33);
                return new ple(i6, kfeVar);
            case 25:
                int z34 = gkf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = gkf.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        gkf.y(parcel, readInt26);
                    } else {
                        str2 = gkf.h(parcel, readInt26);
                    }
                }
                gkf.m(parcel, z34);
                return new yle(i5, str2);
            case 26:
                int z35 = gkf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = gkf.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        gkf.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) gkf.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                gkf.m(parcel, z35);
                return new ime(i4, parcelFileDescriptor);
            case 27:
                int z36 = gkf.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = gkf.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        gkf.y(parcel, readInt28);
                    } else {
                        azeVar = (aze) gkf.g(parcel, readInt28, aze.CREATOR);
                    }
                }
                gkf.m(parcel, z36);
                return new rme(i3, azeVar);
            case 28:
                int z37 = gkf.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = gkf.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        gkf.y(parcel, readInt29);
                    } else {
                        str = gkf.h(parcel, readInt29);
                    }
                }
                gkf.m(parcel, z37);
                return new bne(i2, str);
            default:
                int z38 = gkf.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) gkf.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        gkf.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) gkf.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                gkf.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new kfe[i];
            case 1:
                return new dge[i];
            case 2:
                return new oge[i];
            case 3:
                return new zge[i];
            case 4:
                return new mra[i];
            case 5:
                return new lhe[i];
            case 6:
                return new c5c[i];
            case 7:
                return new mwc[i];
            case 8:
                return new xhe[i];
            case 9:
                return new ezc[i];
            case 10:
                return new kie[i];
            case 11:
                return new vie[i];
            case 12:
                return new tje[i];
            case 13:
                return new t60[i];
            case 14:
                return new cde[i];
            case 15:
                return new gde[i];
            case 16:
                return new kg0[i];
            case 17:
                return new toe[i];
            case 18:
                return new gf1[i];
            case 19:
                return new Status[i];
            case 20:
                return new zje[i];
            case 21:
                return new lke[i];
            case 22:
                return new vke[i];
            case 23:
                return new gle[i];
            case 24:
                return new ple[i];
            case 25:
                return new yle[i];
            case 26:
                return new ime[i];
            case 27:
                return new rme[i];
            case 28:
                return new bne[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
