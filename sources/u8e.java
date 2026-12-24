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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u8e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ u8e(byte b) {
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
        cse cseVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        n8e n8eVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        dg0 dg0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        urd urdVar = null;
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
                int z2 = tcf.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) tcf.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = tcf.a(parcel, readInt2);
                    } else if (c != 5) {
                        tcf.y(parcel, readInt2);
                    } else {
                        bArr = tcf.b(parcel, readInt2);
                    }
                }
                tcf.m(parcel, z2);
                return new n8e(uri, bundle, bArr);
            case 1:
                int z3 = tcf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = tcf.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        tcf.y(parcel, readInt3);
                    } else {
                        i20 = tcf.u(parcel, readInt3);
                    }
                }
                tcf.m(parcel, z3);
                return new g9e(i, i20);
            case 2:
                int z4 = tcf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = tcf.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        tcf.y(parcel, readInt4);
                    } else {
                        arrayList2 = tcf.l(parcel, readInt4, urd.CREATOR);
                    }
                }
                tcf.m(parcel, z4);
                return new r9e(i19, arrayList2);
            case 3:
                int z5 = tcf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = tcf.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        tcf.y(parcel, readInt5);
                    } else {
                        urdVar = (urd) tcf.g(parcel, readInt5, urd.CREATOR);
                    }
                }
                tcf.m(parcel, z5);
                return new cae(i18, urdVar);
            case 4:
                int z6 = tcf.z(parcel);
                u07 u07Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        u07Var = (u07) tcf.g(parcel, readInt6, u07.CREATOR);
                    } else if (c5 != 3) {
                        tcf.y(parcel, readInt6);
                    } else {
                        str7 = tcf.h(parcel, readInt6);
                    }
                }
                tcf.m(parcel, z6);
                Pattern pattern = af1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new nla(u07Var, jSONObject);
            case 5:
                int z7 = tcf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = tcf.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        tcf.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) tcf.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                tcf.m(parcel, z7);
                return new oae(i17, parcelFileDescriptor3);
            case 6:
                int z8 = tcf.z(parcel);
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
                            f = tcf.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = tcf.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = tcf.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = tcf.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = tcf.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = tcf.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = tcf.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = tcf.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = tcf.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = tcf.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = tcf.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = tcf.h(parcel, readInt8);
                            break;
                        default:
                            tcf.y(parcel, readInt8);
                            break;
                    }
                }
                tcf.m(parcel, z8);
                return new izb(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = tcf.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = tcf.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        tcf.y(parcel, readInt9);
                    } else {
                        str10 = tcf.h(parcel, readInt9);
                    }
                }
                tcf.m(parcel, z9);
                return new qqc(str6, str10);
            case 8:
                int z10 = tcf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = tcf.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        tcf.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) tcf.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                tcf.m(parcel, z10);
                return new abe(i16, parcelFileDescriptor2);
            case 9:
                int z11 = tcf.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = tcf.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = tcf.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        tcf.y(parcel, readInt11);
                    } else {
                        i31 = tcf.u(parcel, readInt11);
                    }
                }
                tcf.m(parcel, z11);
                return new tsc(i15, i30, i31);
            case 10:
                int z12 = tcf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = tcf.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        tcf.y(parcel, readInt12);
                    } else {
                        z13 = tcf.n(parcel, readInt12);
                    }
                }
                tcf.m(parcel, z12);
                return new mbe(i14, z13);
            case 11:
                int z14 = tcf.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = tcf.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = tcf.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        tcf.y(parcel, readInt13);
                    } else {
                        z16 = tcf.n(parcel, readInt13);
                    }
                }
                tcf.m(parcel, z14);
                return new xbe(i13, z15, z16);
            case 12:
                int z17 = tcf.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = tcf.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        tcf.y(parcel, readInt14);
                    } else {
                        z18 = tcf.n(parcel, readInt14);
                    }
                }
                tcf.m(parcel, z17);
                return new vce(i12, z18);
            case 13:
                int z19 = tcf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        tcf.y(parcel, readInt15);
                    } else {
                        z = tcf.n(parcel, readInt15);
                    }
                }
                tcf.m(parcel, z19);
                return new i60(z);
            case 14:
                int z20 = tcf.z(parcel);
                iae iaeVar = qae.b;
                wae waeVar = wae.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                g6e g6eVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = tcf.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = tcf.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = tcf.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = tcf.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = tcf.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = tcf.h(parcel, readInt16);
                            break;
                        case 7:
                            g6eVar = (g6e) tcf.g(parcel, readInt16, g6e.CREATOR);
                            break;
                        case '\b':
                            waeVar = tcf.l(parcel, readInt16, vb4.CREATOR);
                            break;
                        default:
                            tcf.y(parcel, readInt16);
                            break;
                    }
                }
                tcf.m(parcel, z20);
                return new g6e(i32, i33, str11, str12, str13, i34, waeVar, g6eVar);
            case 15:
                int z21 = tcf.z(parcel);
                long j = 0;
                ll5[] ll5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                ll5VarArr = (ll5[]) tcf.k(parcel, readInt, ll5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = tcf.u(parcel, readInt);
                            } else if (c13 != 5) {
                                tcf.y(parcel, readInt);
                            } else {
                                z22 = tcf.n(parcel, readInt);
                            }
                        }
                    }
                    tcf.m(parcel, z21);
                    return new k6e(j2, ll5VarArr, i35, z22);
                    j = tcf.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = tcf.z(parcel);
                String str14 = null;
                String str15 = null;
                eg0[] eg0VarArr = null;
                bg0[] bg0VarArr = null;
                String[] strArr = null;
                wf0[] wf0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            dg0Var = (dg0) tcf.g(parcel, readInt17, dg0.CREATOR);
                            break;
                        case 3:
                            str14 = tcf.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = tcf.h(parcel, readInt17);
                            break;
                        case 5:
                            eg0VarArr = (eg0[]) tcf.k(parcel, readInt17, eg0.CREATOR);
                            break;
                        case 6:
                            bg0VarArr = (bg0[]) tcf.k(parcel, readInt17, bg0.CREATOR);
                            break;
                        case 7:
                            strArr = tcf.i(parcel, readInt17);
                            break;
                        case '\b':
                            wf0VarArr = (wf0[]) tcf.k(parcel, readInt17, wf0.CREATOR);
                            break;
                        default:
                            tcf.y(parcel, readInt17);
                            break;
                    }
                }
                tcf.m(parcel, z23);
                zf0 zf0Var = new zf0();
                zf0Var.a = dg0Var;
                zf0Var.b = str14;
                zf0Var.c = str15;
                zf0Var.d = eg0VarArr;
                zf0Var.e = bg0VarArr;
                zf0Var.f = strArr;
                zf0Var.h = wf0VarArr;
                return zf0Var;
            case 17:
                int z24 = tcf.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = tcf.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = tcf.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = tcf.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = tcf.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = tcf.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = tcf.r(parcel, readInt18);
                            break;
                        default:
                            tcf.y(parcel, readInt18);
                            break;
                    }
                }
                tcf.m(parcel, z24);
                whe wheVar = new whe();
                wheVar.a = i11;
                wheVar.b = i36;
                wheVar.c = i37;
                wheVar.d = z25;
                wheVar.e = z26;
                wheVar.f = f2;
                return wheVar;
            case 18:
                int z27 = tcf.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = tcf.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = tcf.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = tcf.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = tcf.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        tcf.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) tcf.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                tcf.m(parcel, z27);
                le1 le1Var = new le1();
                le1Var.a = str5;
                le1Var.b = str17;
                le1Var.c = str16;
                le1Var.d = i38;
                le1Var.e = userAddress;
                return le1Var;
            case 19:
                int z28 = tcf.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                kv2 kv2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = tcf.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = tcf.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) tcf.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        tcf.y(parcel, readInt20);
                    } else {
                        kv2Var = (kv2) tcf.g(parcel, readInt20, kv2.CREATOR);
                    }
                }
                tcf.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, kv2Var);
            case 20:
                int z29 = tcf.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = tcf.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        tcf.y(parcel, readInt21);
                    } else {
                        str3 = tcf.h(parcel, readInt21);
                    }
                }
                tcf.m(parcel, z29);
                return new bde(i10, str3);
            case 21:
                int z30 = tcf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = tcf.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        tcf.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) tcf.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                tcf.m(parcel, z30);
                return new ode(i9, connectionConfiguration);
            case 22:
                int z31 = tcf.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = tcf.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        tcf.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) tcf.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                tcf.m(parcel, z31);
                return new xde(i8, connectionConfigurationArr);
            case 23:
                int z32 = tcf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = tcf.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        tcf.y(parcel, readInt24);
                    } else {
                        arrayList = tcf.l(parcel, readInt24, cse.CREATOR);
                    }
                }
                tcf.m(parcel, z32);
                return new iee(i7, arrayList);
            case 24:
                int z33 = tcf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = tcf.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        tcf.y(parcel, readInt25);
                    } else {
                        n8eVar = (n8e) tcf.g(parcel, readInt25, n8e.CREATOR);
                    }
                }
                tcf.m(parcel, z33);
                return new ree(i6, n8eVar);
            case 25:
                int z34 = tcf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = tcf.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        tcf.y(parcel, readInt26);
                    } else {
                        str2 = tcf.h(parcel, readInt26);
                    }
                }
                tcf.m(parcel, z34);
                return new afe(i5, str2);
            case 26:
                int z35 = tcf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = tcf.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        tcf.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) tcf.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                tcf.m(parcel, z35);
                return new kfe(i4, parcelFileDescriptor);
            case 27:
                int z36 = tcf.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = tcf.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        tcf.y(parcel, readInt28);
                    } else {
                        cseVar = (cse) tcf.g(parcel, readInt28, cse.CREATOR);
                    }
                }
                tcf.m(parcel, z36);
                return new tfe(i3, cseVar);
            case 28:
                int z37 = tcf.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = tcf.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        tcf.y(parcel, readInt29);
                    } else {
                        str = tcf.h(parcel, readInt29);
                    }
                }
                tcf.m(parcel, z37);
                return new ege(i2, str);
            default:
                int z38 = tcf.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) tcf.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        tcf.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) tcf.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                tcf.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n8e[i];
            case 1:
                return new g9e[i];
            case 2:
                return new r9e[i];
            case 3:
                return new cae[i];
            case 4:
                return new nla[i];
            case 5:
                return new oae[i];
            case 6:
                return new izb[i];
            case 7:
                return new qqc[i];
            case 8:
                return new abe[i];
            case 9:
                return new tsc[i];
            case 10:
                return new mbe[i];
            case 11:
                return new xbe[i];
            case 12:
                return new vce[i];
            case 13:
                return new i60[i];
            case 14:
                return new g6e[i];
            case 15:
                return new k6e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new whe[i];
            case 18:
                return new le1[i];
            case 19:
                return new Status[i];
            case 20:
                return new bde[i];
            case 21:
                return new ode[i];
            case 22:
                return new xde[i];
            case 23:
                return new iee[i];
            case 24:
                return new ree[i];
            case 25:
                return new afe[i];
            case 26:
                return new kfe[i];
            case 27:
                return new tfe[i];
            case 28:
                return new ege[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
