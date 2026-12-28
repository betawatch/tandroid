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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class urg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ urg(byte b) {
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
        cbh cbhVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        nrg nrgVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        tg0 tg0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        yag yagVar = null;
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
                int z2 = uwh.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) uwh.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = uwh.a(parcel, readInt2);
                    } else if (c != 5) {
                        uwh.y(parcel, readInt2);
                    } else {
                        bArr = uwh.b(parcel, readInt2);
                    }
                }
                uwh.m(parcel, z2);
                return new nrg(uri, bundle, bArr);
            case 1:
                int z3 = uwh.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = uwh.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        uwh.y(parcel, readInt3);
                    } else {
                        i20 = uwh.u(parcel, readInt3);
                    }
                }
                uwh.m(parcel, z3);
                return new gsg(i, i20);
            case 2:
                int z4 = uwh.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = uwh.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        uwh.y(parcel, readInt4);
                    } else {
                        arrayList2 = uwh.l(parcel, readInt4, yag.CREATOR);
                    }
                }
                uwh.m(parcel, z4);
                return new rsg(i19, arrayList2);
            case 3:
                int z5 = uwh.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = uwh.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        uwh.y(parcel, readInt5);
                    } else {
                        yagVar = (yag) uwh.g(parcel, readInt5, yag.CREATOR);
                    }
                }
                uwh.m(parcel, z5);
                return new ctg(i18, yagVar);
            case 4:
                int z6 = uwh.z(parcel);
                sz6 sz6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        sz6Var = (sz6) uwh.g(parcel, readInt6, sz6.CREATOR);
                    } else if (c5 != 3) {
                        uwh.y(parcel, readInt6);
                    } else {
                        str7 = uwh.h(parcel, readInt6);
                    }
                }
                uwh.m(parcel, z6);
                Pattern pattern = gf1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new nia(sz6Var, jSONObject);
            case 5:
                int z7 = uwh.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = uwh.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        uwh.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) uwh.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                uwh.m(parcel, z7);
                return new otg(i17, parcelFileDescriptor3);
            case 6:
                int z8 = uwh.z(parcel);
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
                            f = uwh.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = uwh.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = uwh.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = uwh.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = uwh.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = uwh.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = uwh.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = uwh.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = uwh.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = uwh.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = uwh.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = uwh.h(parcel, readInt8);
                            break;
                        default:
                            uwh.y(parcel, readInt8);
                            break;
                    }
                }
                uwh.m(parcel, z8);
                return new uhe(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = uwh.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = uwh.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        uwh.y(parcel, readInt9);
                    } else {
                        str10 = uwh.h(parcel, readInt9);
                    }
                }
                uwh.m(parcel, z9);
                return new r8f(str6, str10);
            case 8:
                int z10 = uwh.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = uwh.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        uwh.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) uwh.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                uwh.m(parcel, z10);
                return new aug(i16, parcelFileDescriptor2);
            case 9:
                int z11 = uwh.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = uwh.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = uwh.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        uwh.y(parcel, readInt11);
                    } else {
                        i31 = uwh.u(parcel, readInt11);
                    }
                }
                uwh.m(parcel, z11);
                return new fbf(i15, i30, i31);
            case 10:
                int z12 = uwh.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = uwh.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        uwh.y(parcel, readInt12);
                    } else {
                        z13 = uwh.n(parcel, readInt12);
                    }
                }
                uwh.m(parcel, z12);
                return new nug(i14, z13);
            case 11:
                int z14 = uwh.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = uwh.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = uwh.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        uwh.y(parcel, readInt13);
                    } else {
                        z16 = uwh.n(parcel, readInt13);
                    }
                }
                uwh.m(parcel, z14);
                return new yug(i13, z15, z16);
            case 12:
                int z17 = uwh.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = uwh.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        uwh.y(parcel, readInt14);
                    } else {
                        z18 = uwh.n(parcel, readInt14);
                    }
                }
                uwh.m(parcel, z17);
                return new wvg(i12, z18);
            case 13:
                int z19 = uwh.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        uwh.y(parcel, readInt15);
                    } else {
                        z = uwh.n(parcel, readInt15);
                    }
                }
                uwh.m(parcel, z19);
                return new b70(z);
            case 14:
                int z20 = uwh.z(parcel);
                itg itgVar = qtg.b;
                wtg wtgVar = wtg.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                gpg gpgVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = uwh.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = uwh.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = uwh.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = uwh.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = uwh.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = uwh.h(parcel, readInt16);
                            break;
                        case 7:
                            gpgVar = (gpg) uwh.g(parcel, readInt16, gpg.CREATOR);
                            break;
                        case '\b':
                            wtgVar = uwh.l(parcel, readInt16, sc4.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt16);
                            break;
                    }
                }
                uwh.m(parcel, z20);
                return new gpg(i32, i33, str11, str12, str13, i34, wtgVar, gpgVar);
            case 15:
                int z21 = uwh.z(parcel);
                long j = 0;
                cl5[] cl5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                cl5VarArr = (cl5[]) uwh.k(parcel, readInt, cl5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = uwh.u(parcel, readInt);
                            } else if (c13 != 5) {
                                uwh.y(parcel, readInt);
                            } else {
                                z22 = uwh.n(parcel, readInt);
                            }
                        }
                    }
                    uwh.m(parcel, z21);
                    return new kpg(j2, cl5VarArr, i35, z22);
                    j = uwh.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = uwh.z(parcel);
                String str14 = null;
                String str15 = null;
                ug0[] ug0VarArr = null;
                rg0[] rg0VarArr = null;
                String[] strArr = null;
                mg0[] mg0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            tg0Var = (tg0) uwh.g(parcel, readInt17, tg0.CREATOR);
                            break;
                        case 3:
                            str14 = uwh.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = uwh.h(parcel, readInt17);
                            break;
                        case 5:
                            ug0VarArr = (ug0[]) uwh.k(parcel, readInt17, ug0.CREATOR);
                            break;
                        case 6:
                            rg0VarArr = (rg0[]) uwh.k(parcel, readInt17, rg0.CREATOR);
                            break;
                        case 7:
                            strArr = uwh.i(parcel, readInt17);
                            break;
                        case '\b':
                            mg0VarArr = (mg0[]) uwh.k(parcel, readInt17, mg0.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt17);
                            break;
                    }
                }
                uwh.m(parcel, z23);
                pg0 pg0Var = new pg0();
                pg0Var.a = tg0Var;
                pg0Var.b = str14;
                pg0Var.c = str15;
                pg0Var.d = ug0VarArr;
                pg0Var.e = rg0VarArr;
                pg0Var.f = strArr;
                pg0Var.h = mg0VarArr;
                return pg0Var;
            case 17:
                int z24 = uwh.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = uwh.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = uwh.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = uwh.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = uwh.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = uwh.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = uwh.r(parcel, readInt18);
                            break;
                        default:
                            uwh.y(parcel, readInt18);
                            break;
                    }
                }
                uwh.m(parcel, z24);
                w0h w0hVar = new w0h();
                w0hVar.a = i11;
                w0hVar.b = i36;
                w0hVar.c = i37;
                w0hVar.d = z25;
                w0hVar.e = z26;
                w0hVar.f = f2;
                return w0hVar;
            case 18:
                int z27 = uwh.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = uwh.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = uwh.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = uwh.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = uwh.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        uwh.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) uwh.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                uwh.m(parcel, z27);
                re1 re1Var = new re1();
                re1Var.a = str5;
                re1Var.b = str17;
                re1Var.c = str16;
                re1Var.d = i38;
                re1Var.e = userAddress;
                return re1Var;
            case 19:
                int z28 = uwh.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                vu2 vu2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = uwh.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = uwh.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) uwh.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        uwh.y(parcel, readInt20);
                    } else {
                        vu2Var = (vu2) uwh.g(parcel, readInt20, vu2.CREATOR);
                    }
                }
                uwh.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, vu2Var);
            case 20:
                int z29 = uwh.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = uwh.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        uwh.y(parcel, readInt21);
                    } else {
                        str3 = uwh.h(parcel, readInt21);
                    }
                }
                uwh.m(parcel, z29);
                return new cwg(i10, str3);
            case 21:
                int z30 = uwh.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = uwh.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        uwh.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) uwh.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                uwh.m(parcel, z30);
                return new pwg(i9, connectionConfiguration);
            case 22:
                int z31 = uwh.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = uwh.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        uwh.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) uwh.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                uwh.m(parcel, z31);
                return new ywg(i8, connectionConfigurationArr);
            case 23:
                int z32 = uwh.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = uwh.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        uwh.y(parcel, readInt24);
                    } else {
                        arrayList = uwh.l(parcel, readInt24, cbh.CREATOR);
                    }
                }
                uwh.m(parcel, z32);
                return new jxg(i7, arrayList);
            case 24:
                int z33 = uwh.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = uwh.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        uwh.y(parcel, readInt25);
                    } else {
                        nrgVar = (nrg) uwh.g(parcel, readInt25, nrg.CREATOR);
                    }
                }
                uwh.m(parcel, z33);
                return new sxg(i6, nrgVar);
            case 25:
                int z34 = uwh.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = uwh.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        uwh.y(parcel, readInt26);
                    } else {
                        str2 = uwh.h(parcel, readInt26);
                    }
                }
                uwh.m(parcel, z34);
                return new byg(i5, str2);
            case 26:
                int z35 = uwh.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = uwh.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        uwh.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) uwh.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                uwh.m(parcel, z35);
                return new lyg(i4, parcelFileDescriptor);
            case 27:
                int z36 = uwh.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = uwh.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        uwh.y(parcel, readInt28);
                    } else {
                        cbhVar = (cbh) uwh.g(parcel, readInt28, cbh.CREATOR);
                    }
                }
                uwh.m(parcel, z36);
                return new uyg(i3, cbhVar);
            case 28:
                int z37 = uwh.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = uwh.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        uwh.y(parcel, readInt29);
                    } else {
                        str = uwh.h(parcel, readInt29);
                    }
                }
                uwh.m(parcel, z37);
                return new ezg(i2, str);
            default:
                int z38 = uwh.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) uwh.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        uwh.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) uwh.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                uwh.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new nrg[i];
            case 1:
                return new gsg[i];
            case 2:
                return new rsg[i];
            case 3:
                return new ctg[i];
            case 4:
                return new nia[i];
            case 5:
                return new otg[i];
            case 6:
                return new uhe[i];
            case 7:
                return new r8f[i];
            case 8:
                return new aug[i];
            case 9:
                return new fbf[i];
            case 10:
                return new nug[i];
            case 11:
                return new yug[i];
            case 12:
                return new wvg[i];
            case 13:
                return new b70[i];
            case 14:
                return new gpg[i];
            case 15:
                return new kpg[i];
            case 16:
                return new pg0[i];
            case 17:
                return new w0h[i];
            case 18:
                return new re1[i];
            case 19:
                return new Status[i];
            case 20:
                return new cwg[i];
            case 21:
                return new pwg[i];
            case 22:
                return new ywg[i];
            case 23:
                return new jxg[i];
            case 24:
                return new sxg[i];
            case 25:
                return new byg[i];
            case 26:
                return new lyg[i];
            case 27:
                return new uyg[i];
            case 28:
                return new ezg[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
