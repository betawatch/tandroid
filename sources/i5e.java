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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i5e implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ i5e(byte b) {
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
        qoe qoeVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        b5e b5eVar = null;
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
        iod iodVar = null;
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
                int z2 = l9f.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) l9f.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = l9f.a(parcel, readInt2);
                    } else if (c != 5) {
                        l9f.y(parcel, readInt2);
                    } else {
                        bArr = l9f.b(parcel, readInt2);
                    }
                }
                l9f.m(parcel, z2);
                return new b5e(uri, bundle, bArr);
            case 1:
                int z3 = l9f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = l9f.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        l9f.y(parcel, readInt3);
                    } else {
                        i20 = l9f.u(parcel, readInt3);
                    }
                }
                l9f.m(parcel, z3);
                return new u5e(i, i20);
            case 2:
                int z4 = l9f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = l9f.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        l9f.y(parcel, readInt4);
                    } else {
                        arrayList2 = l9f.l(parcel, readInt4, iod.CREATOR);
                    }
                }
                l9f.m(parcel, z4);
                return new f6e(i19, arrayList2);
            case 3:
                int z5 = l9f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = l9f.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        l9f.y(parcel, readInt5);
                    } else {
                        iodVar = (iod) l9f.g(parcel, readInt5, iod.CREATOR);
                    }
                }
                l9f.m(parcel, z5);
                return new q6e(i18, iodVar);
            case 4:
                int z6 = l9f.z(parcel);
                pz6 pz6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        pz6Var = (pz6) l9f.g(parcel, readInt6, pz6.CREATOR);
                    } else if (c5 != 3) {
                        l9f.y(parcel, readInt6);
                    } else {
                        str7 = l9f.h(parcel, readInt6);
                    }
                }
                l9f.m(parcel, z6);
                Pattern pattern = ef1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new nja(pz6Var, jSONObject);
            case 5:
                int z7 = l9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = l9f.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        l9f.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) l9f.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                l9f.m(parcel, z7);
                return new c7e(i17, parcelFileDescriptor3);
            case 6:
                int z8 = l9f.z(parcel);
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
                            f = l9f.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = l9f.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = l9f.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = l9f.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = l9f.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = l9f.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = l9f.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = l9f.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = l9f.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = l9f.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = l9f.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = l9f.h(parcel, readInt8);
                            break;
                        default:
                            l9f.y(parcel, readInt8);
                            break;
                    }
                }
                l9f.m(parcel, z8);
                return new xwb(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = l9f.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = l9f.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        l9f.y(parcel, readInt9);
                    } else {
                        str10 = l9f.h(parcel, readInt9);
                    }
                }
                l9f.m(parcel, z9);
                return new lnc(str6, str10);
            case 8:
                int z10 = l9f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = l9f.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        l9f.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) l9f.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                l9f.m(parcel, z10);
                return new o7e(i16, parcelFileDescriptor2);
            case 9:
                int z11 = l9f.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = l9f.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = l9f.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        l9f.y(parcel, readInt11);
                    } else {
                        i31 = l9f.u(parcel, readInt11);
                    }
                }
                l9f.m(parcel, z11);
                return new kpc(i15, i30, i31);
            case 10:
                int z12 = l9f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = l9f.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        l9f.y(parcel, readInt12);
                    } else {
                        z13 = l9f.n(parcel, readInt12);
                    }
                }
                l9f.m(parcel, z12);
                return new a8e(i14, z13);
            case 11:
                int z14 = l9f.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = l9f.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = l9f.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        l9f.y(parcel, readInt13);
                    } else {
                        z16 = l9f.n(parcel, readInt13);
                    }
                }
                l9f.m(parcel, z14);
                return new l8e(i13, z15, z16);
            case 12:
                int z17 = l9f.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = l9f.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        l9f.y(parcel, readInt14);
                    } else {
                        z18 = l9f.n(parcel, readInt14);
                    }
                }
                l9f.m(parcel, z17);
                return new j9e(i12, z18);
            case 13:
                int z19 = l9f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        l9f.y(parcel, readInt15);
                    } else {
                        z = l9f.n(parcel, readInt15);
                    }
                }
                l9f.m(parcel, z19);
                return new i60(z);
            case 14:
                int z20 = l9f.z(parcel);
                w6e w6eVar = e7e.b;
                k7e k7eVar = k7e.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                t2e t2eVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = l9f.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = l9f.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = l9f.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = l9f.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = l9f.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = l9f.h(parcel, readInt16);
                            break;
                        case 7:
                            t2eVar = (t2e) l9f.g(parcel, readInt16, t2e.CREATOR);
                            break;
                        case '\b':
                            k7eVar = l9f.l(parcel, readInt16, xb4.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt16);
                            break;
                    }
                }
                l9f.m(parcel, z20);
                return new t2e(i32, i33, str11, str12, str13, i34, k7eVar, t2eVar);
            case 15:
                int z21 = l9f.z(parcel);
                long j = 0;
                xk5[] xk5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                xk5VarArr = (xk5[]) l9f.k(parcel, readInt, xk5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = l9f.u(parcel, readInt);
                            } else if (c13 != 5) {
                                l9f.y(parcel, readInt);
                            } else {
                                z22 = l9f.n(parcel, readInt);
                            }
                        }
                    }
                    l9f.m(parcel, z21);
                    return new x2e(j2, xk5VarArr, i35, z22);
                    j = l9f.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = l9f.z(parcel);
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
                            dg0Var = (dg0) l9f.g(parcel, readInt17, dg0.CREATOR);
                            break;
                        case 3:
                            str14 = l9f.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = l9f.h(parcel, readInt17);
                            break;
                        case 5:
                            eg0VarArr = (eg0[]) l9f.k(parcel, readInt17, eg0.CREATOR);
                            break;
                        case 6:
                            bg0VarArr = (bg0[]) l9f.k(parcel, readInt17, bg0.CREATOR);
                            break;
                        case 7:
                            strArr = l9f.i(parcel, readInt17);
                            break;
                        case '\b':
                            wf0VarArr = (wf0[]) l9f.k(parcel, readInt17, wf0.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt17);
                            break;
                    }
                }
                l9f.m(parcel, z23);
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
                int z24 = l9f.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = l9f.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = l9f.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = l9f.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = l9f.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = l9f.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = l9f.r(parcel, readInt18);
                            break;
                        default:
                            l9f.y(parcel, readInt18);
                            break;
                    }
                }
                l9f.m(parcel, z24);
                jee jeeVar = new jee();
                jeeVar.a = i11;
                jeeVar.b = i36;
                jeeVar.c = i37;
                jeeVar.d = z25;
                jeeVar.e = z26;
                jeeVar.f = f2;
                return jeeVar;
            case 18:
                int z27 = l9f.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = l9f.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = l9f.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = l9f.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = l9f.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        l9f.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) l9f.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                l9f.m(parcel, z27);
                pe1 pe1Var = new pe1();
                pe1Var.a = str5;
                pe1Var.b = str17;
                pe1Var.c = str16;
                pe1Var.d = i38;
                pe1Var.e = userAddress;
                return pe1Var;
            case 19:
                int z28 = l9f.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                mv2 mv2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = l9f.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = l9f.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) l9f.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        l9f.y(parcel, readInt20);
                    } else {
                        mv2Var = (mv2) l9f.g(parcel, readInt20, mv2.CREATOR);
                    }
                }
                l9f.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, mv2Var);
            case 20:
                int z29 = l9f.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = l9f.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        l9f.y(parcel, readInt21);
                    } else {
                        str3 = l9f.h(parcel, readInt21);
                    }
                }
                l9f.m(parcel, z29);
                return new p9e(i10, str3);
            case 21:
                int z30 = l9f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = l9f.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        l9f.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) l9f.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                l9f.m(parcel, z30);
                return new cae(i9, connectionConfiguration);
            case 22:
                int z31 = l9f.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = l9f.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        l9f.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) l9f.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                l9f.m(parcel, z31);
                return new lae(i8, connectionConfigurationArr);
            case 23:
                int z32 = l9f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = l9f.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        l9f.y(parcel, readInt24);
                    } else {
                        arrayList = l9f.l(parcel, readInt24, qoe.CREATOR);
                    }
                }
                l9f.m(parcel, z32);
                return new wae(i7, arrayList);
            case 24:
                int z33 = l9f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = l9f.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        l9f.y(parcel, readInt25);
                    } else {
                        b5eVar = (b5e) l9f.g(parcel, readInt25, b5e.CREATOR);
                    }
                }
                l9f.m(parcel, z33);
                return new fbe(i6, b5eVar);
            case 25:
                int z34 = l9f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = l9f.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        l9f.y(parcel, readInt26);
                    } else {
                        str2 = l9f.h(parcel, readInt26);
                    }
                }
                l9f.m(parcel, z34);
                return new obe(i5, str2);
            case 26:
                int z35 = l9f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = l9f.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        l9f.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) l9f.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                l9f.m(parcel, z35);
                return new ybe(i4, parcelFileDescriptor);
            case 27:
                int z36 = l9f.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = l9f.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        l9f.y(parcel, readInt28);
                    } else {
                        qoeVar = (qoe) l9f.g(parcel, readInt28, qoe.CREATOR);
                    }
                }
                l9f.m(parcel, z36);
                return new hce(i3, qoeVar);
            case 28:
                int z37 = l9f.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = l9f.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        l9f.y(parcel, readInt29);
                    } else {
                        str = l9f.h(parcel, readInt29);
                    }
                }
                l9f.m(parcel, z37);
                return new rce(i2, str);
            default:
                int z38 = l9f.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) l9f.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        l9f.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) l9f.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                l9f.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new b5e[i];
            case 1:
                return new u5e[i];
            case 2:
                return new f6e[i];
            case 3:
                return new q6e[i];
            case 4:
                return new nja[i];
            case 5:
                return new c7e[i];
            case 6:
                return new xwb[i];
            case 7:
                return new lnc[i];
            case 8:
                return new o7e[i];
            case 9:
                return new kpc[i];
            case 10:
                return new a8e[i];
            case 11:
                return new l8e[i];
            case 12:
                return new j9e[i];
            case 13:
                return new i60[i];
            case 14:
                return new t2e[i];
            case 15:
                return new x2e[i];
            case 16:
                return new zf0[i];
            case 17:
                return new jee[i];
            case 18:
                return new pe1[i];
            case 19:
                return new Status[i];
            case 20:
                return new p9e[i];
            case 21:
                return new cae[i];
            case 22:
                return new lae[i];
            case 23:
                return new wae[i];
            case 24:
                return new fbe[i];
            case 25:
                return new obe[i];
            case 26:
                return new ybe[i];
            case 27:
                return new hce[i];
            case 28:
                return new rce[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
