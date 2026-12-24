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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class hie implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ hie(byte b) {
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
        o1f o1fVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        aie aieVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ph0 ph0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        k1e k1eVar = null;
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
                int z2 = tmf.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) tmf.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = tmf.a(parcel, readInt2);
                    } else if (c != 5) {
                        tmf.y(parcel, readInt2);
                    } else {
                        bArr = tmf.b(parcel, readInt2);
                    }
                }
                tmf.m(parcel, z2);
                return new aie(uri, bundle, bArr);
            case 1:
                int z3 = tmf.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = tmf.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        tmf.y(parcel, readInt3);
                    } else {
                        i20 = tmf.u(parcel, readInt3);
                    }
                }
                tmf.m(parcel, z3);
                return new tie(i, i20);
            case 2:
                int z4 = tmf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = tmf.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        tmf.y(parcel, readInt4);
                    } else {
                        arrayList2 = tmf.l(parcel, readInt4, k1e.CREATOR);
                    }
                }
                tmf.m(parcel, z4);
                return new eje(i19, arrayList2);
            case 3:
                int z5 = tmf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = tmf.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        tmf.y(parcel, readInt5);
                    } else {
                        k1eVar = (k1e) tmf.g(parcel, readInt5, k1e.CREATOR);
                    }
                }
                tmf.m(parcel, z5);
                return new pje(i18, k1eVar);
            case 4:
                int z6 = tmf.z(parcel);
                x67 x67Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        x67Var = (x67) tmf.g(parcel, readInt6, x67.CREATOR);
                    } else if (c5 != 3) {
                        tmf.y(parcel, readInt6);
                    } else {
                        str7 = tmf.h(parcel, readInt6);
                    }
                }
                tmf.m(parcel, z6);
                Pattern pattern = vg1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new dta(x67Var, jSONObject);
            case 5:
                int z7 = tmf.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = tmf.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        tmf.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) tmf.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                tmf.m(parcel, z7);
                return new bke(i17, parcelFileDescriptor3);
            case 6:
                int z8 = tmf.z(parcel);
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
                            f = tmf.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = tmf.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = tmf.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = tmf.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = tmf.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = tmf.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = tmf.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = tmf.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = tmf.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = tmf.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = tmf.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = tmf.h(parcel, readInt8);
                            break;
                        default:
                            tmf.y(parcel, readInt8);
                            break;
                    }
                }
                tmf.m(parcel, z8);
                return new e7c(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = tmf.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = tmf.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        tmf.y(parcel, readInt9);
                    } else {
                        str10 = tmf.h(parcel, readInt9);
                    }
                }
                tmf.m(parcel, z9);
                return new yyc(str6, str10);
            case 8:
                int z10 = tmf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = tmf.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        tmf.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) tmf.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                tmf.m(parcel, z10);
                return new nke(i16, parcelFileDescriptor2);
            case 9:
                int z11 = tmf.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = tmf.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = tmf.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        tmf.y(parcel, readInt11);
                    } else {
                        i31 = tmf.u(parcel, readInt11);
                    }
                }
                tmf.m(parcel, z11);
                return new p1d(i15, i30, i31);
            case 10:
                int z12 = tmf.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = tmf.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        tmf.y(parcel, readInt12);
                    } else {
                        z13 = tmf.n(parcel, readInt12);
                    }
                }
                tmf.m(parcel, z12);
                return new ale(i14, z13);
            case 11:
                int z14 = tmf.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = tmf.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = tmf.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        tmf.y(parcel, readInt13);
                    } else {
                        z16 = tmf.n(parcel, readInt13);
                    }
                }
                tmf.m(parcel, z14);
                return new lle(i13, z15, z16);
            case 12:
                int z17 = tmf.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = tmf.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        tmf.y(parcel, readInt14);
                    } else {
                        z18 = tmf.n(parcel, readInt14);
                    }
                }
                tmf.m(parcel, z17);
                return new jme(i12, z18);
            case 13:
                int z19 = tmf.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        tmf.y(parcel, readInt15);
                    } else {
                        z = tmf.n(parcel, readInt15);
                    }
                }
                tmf.m(parcel, z19);
                return new t70(z);
            case 14:
                int z20 = tmf.z(parcel);
                vje vjeVar = dke.b;
                jke jkeVar = jke.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                tfe tfeVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = tmf.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = tmf.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = tmf.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = tmf.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = tmf.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = tmf.h(parcel, readInt16);
                            break;
                        case 7:
                            tfeVar = (tfe) tmf.g(parcel, readInt16, tfe.CREATOR);
                            break;
                        case '\b':
                            jkeVar = tmf.l(parcel, readInt16, pg4.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt16);
                            break;
                    }
                }
                tmf.m(parcel, z20);
                return new tfe(i32, i33, str11, str12, str13, i34, jkeVar, tfeVar);
            case 15:
                int z21 = tmf.z(parcel);
                long j = 0;
                zq5[] zq5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                zq5VarArr = (zq5[]) tmf.k(parcel, readInt, zq5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = tmf.u(parcel, readInt);
                            } else if (c13 != 5) {
                                tmf.y(parcel, readInt);
                            } else {
                                z22 = tmf.n(parcel, readInt);
                            }
                        }
                    }
                    tmf.m(parcel, z21);
                    return new xfe(j2, zq5VarArr, i35, z22);
                    j = tmf.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = tmf.z(parcel);
                String str14 = null;
                String str15 = null;
                qh0[] qh0VarArr = null;
                nh0[] nh0VarArr = null;
                String[] strArr = null;
                ih0[] ih0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            ph0Var = (ph0) tmf.g(parcel, readInt17, ph0.CREATOR);
                            break;
                        case 3:
                            str14 = tmf.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = tmf.h(parcel, readInt17);
                            break;
                        case 5:
                            qh0VarArr = (qh0[]) tmf.k(parcel, readInt17, qh0.CREATOR);
                            break;
                        case 6:
                            nh0VarArr = (nh0[]) tmf.k(parcel, readInt17, nh0.CREATOR);
                            break;
                        case 7:
                            strArr = tmf.i(parcel, readInt17);
                            break;
                        case '\b':
                            ih0VarArr = (ih0[]) tmf.k(parcel, readInt17, ih0.CREATOR);
                            break;
                        default:
                            tmf.y(parcel, readInt17);
                            break;
                    }
                }
                tmf.m(parcel, z23);
                lh0 lh0Var = new lh0();
                lh0Var.a = ph0Var;
                lh0Var.b = str14;
                lh0Var.c = str15;
                lh0Var.d = qh0VarArr;
                lh0Var.e = nh0VarArr;
                lh0Var.f = strArr;
                lh0Var.h = ih0VarArr;
                return lh0Var;
            case 17:
                int z24 = tmf.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = tmf.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = tmf.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = tmf.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = tmf.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = tmf.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = tmf.r(parcel, readInt18);
                            break;
                        default:
                            tmf.y(parcel, readInt18);
                            break;
                    }
                }
                tmf.m(parcel, z24);
                ire ireVar = new ire();
                ireVar.a = i11;
                ireVar.b = i36;
                ireVar.c = i37;
                ireVar.d = z25;
                ireVar.e = z26;
                ireVar.f = f2;
                return ireVar;
            case 18:
                int z27 = tmf.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = tmf.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = tmf.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = tmf.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = tmf.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        tmf.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) tmf.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                tmf.m(parcel, z27);
                gg1 gg1Var = new gg1();
                gg1Var.a = str5;
                gg1Var.b = str17;
                gg1Var.c = str16;
                gg1Var.d = i38;
                gg1Var.e = userAddress;
                return gg1Var;
            case 19:
                int z28 = tmf.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                vx2 vx2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = tmf.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = tmf.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) tmf.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        tmf.y(parcel, readInt20);
                    } else {
                        vx2Var = (vx2) tmf.g(parcel, readInt20, vx2.CREATOR);
                    }
                }
                tmf.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, vx2Var);
            case 20:
                int z29 = tmf.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = tmf.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        tmf.y(parcel, readInt21);
                    } else {
                        str3 = tmf.h(parcel, readInt21);
                    }
                }
                tmf.m(parcel, z29);
                return new pme(i10, str3);
            case 21:
                int z30 = tmf.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = tmf.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        tmf.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) tmf.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                tmf.m(parcel, z30);
                return new bne(i9, connectionConfiguration);
            case 22:
                int z31 = tmf.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = tmf.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        tmf.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) tmf.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                tmf.m(parcel, z31);
                return new kne(i8, connectionConfigurationArr);
            case 23:
                int z32 = tmf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = tmf.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        tmf.y(parcel, readInt24);
                    } else {
                        arrayList = tmf.l(parcel, readInt24, o1f.CREATOR);
                    }
                }
                tmf.m(parcel, z32);
                return new vne(i7, arrayList);
            case 24:
                int z33 = tmf.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = tmf.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        tmf.y(parcel, readInt25);
                    } else {
                        aieVar = (aie) tmf.g(parcel, readInt25, aie.CREATOR);
                    }
                }
                tmf.m(parcel, z33);
                return new eoe(i6, aieVar);
            case 25:
                int z34 = tmf.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = tmf.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        tmf.y(parcel, readInt26);
                    } else {
                        str2 = tmf.h(parcel, readInt26);
                    }
                }
                tmf.m(parcel, z34);
                return new noe(i5, str2);
            case 26:
                int z35 = tmf.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = tmf.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        tmf.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) tmf.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                tmf.m(parcel, z35);
                return new xoe(i4, parcelFileDescriptor);
            case 27:
                int z36 = tmf.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = tmf.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        tmf.y(parcel, readInt28);
                    } else {
                        o1fVar = (o1f) tmf.g(parcel, readInt28, o1f.CREATOR);
                    }
                }
                tmf.m(parcel, z36);
                return new gpe(i3, o1fVar);
            case 28:
                int z37 = tmf.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = tmf.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        tmf.y(parcel, readInt29);
                    } else {
                        str = tmf.h(parcel, readInt29);
                    }
                }
                tmf.m(parcel, z37);
                return new qpe(i2, str);
            default:
                int z38 = tmf.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) tmf.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        tmf.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) tmf.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                tmf.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new aie[i];
            case 1:
                return new tie[i];
            case 2:
                return new eje[i];
            case 3:
                return new pje[i];
            case 4:
                return new dta[i];
            case 5:
                return new bke[i];
            case 6:
                return new e7c[i];
            case 7:
                return new yyc[i];
            case 8:
                return new nke[i];
            case 9:
                return new p1d[i];
            case 10:
                return new ale[i];
            case 11:
                return new lle[i];
            case 12:
                return new jme[i];
            case 13:
                return new t70[i];
            case 14:
                return new tfe[i];
            case 15:
                return new xfe[i];
            case 16:
                return new lh0[i];
            case 17:
                return new ire[i];
            case 18:
                return new gg1[i];
            case 19:
                return new Status[i];
            case 20:
                return new pme[i];
            case 21:
                return new bne[i];
            case 22:
                return new kne[i];
            case 23:
                return new vne[i];
            case 24:
                return new eoe[i];
            case 25:
                return new noe[i];
            case 26:
                return new xoe[i];
            case 27:
                return new gpe[i];
            case 28:
                return new qpe[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
