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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d3h implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ d3h(byte b) {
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
        kmh kmhVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        w2h w2hVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ng0 ng0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        img imgVar = null;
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
                int z2 = n8i.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) n8i.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = n8i.a(parcel, readInt2);
                    } else if (c != 5) {
                        n8i.y(parcel, readInt2);
                    } else {
                        bArr = n8i.b(parcel, readInt2);
                    }
                }
                n8i.m(parcel, z2);
                return new w2h(uri, bundle, bArr);
            case 1:
                int z3 = n8i.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = n8i.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        n8i.y(parcel, readInt3);
                    } else {
                        i20 = n8i.u(parcel, readInt3);
                    }
                }
                n8i.m(parcel, z3);
                return new p3h(i, i20);
            case 2:
                int z4 = n8i.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = n8i.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        n8i.y(parcel, readInt4);
                    } else {
                        arrayList2 = n8i.l(parcel, readInt4, img.CREATOR);
                    }
                }
                n8i.m(parcel, z4);
                return new a4h(i19, arrayList2);
            case 3:
                int z5 = n8i.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = n8i.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        n8i.y(parcel, readInt5);
                    } else {
                        imgVar = (img) n8i.g(parcel, readInt5, img.CREATOR);
                    }
                }
                n8i.m(parcel, z5);
                return new l4h(i18, imgVar);
            case 4:
                int z6 = n8i.z(parcel);
                bx6 bx6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        bx6Var = (bx6) n8i.g(parcel, readInt6, bx6.CREATOR);
                    } else if (c5 != 3) {
                        n8i.y(parcel, readInt6);
                    } else {
                        str7 = n8i.h(parcel, readInt6);
                    }
                }
                n8i.m(parcel, z6);
                Pattern pattern = se1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new zda(bx6Var, jSONObject);
            case 5:
                int z7 = n8i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = n8i.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        n8i.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) n8i.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                n8i.m(parcel, z7);
                return new x4h(i17, parcelFileDescriptor3);
            case 6:
                int z8 = n8i.z(parcel);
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
                            f = n8i.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = n8i.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = n8i.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = n8i.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = n8i.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = n8i.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = n8i.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = n8i.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = n8i.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = n8i.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = n8i.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = n8i.h(parcel, readInt8);
                            break;
                        default:
                            n8i.y(parcel, readInt8);
                            break;
                    }
                }
                n8i.m(parcel, z8);
                return new ste(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = n8i.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = n8i.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        n8i.y(parcel, readInt9);
                    } else {
                        str10 = n8i.h(parcel, readInt9);
                    }
                }
                n8i.m(parcel, z9);
                return new mkf(str6, str10);
            case 8:
                int z10 = n8i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = n8i.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        n8i.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) n8i.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                n8i.m(parcel, z10);
                return new j5h(i16, parcelFileDescriptor2);
            case 9:
                int z11 = n8i.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = n8i.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = n8i.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        n8i.y(parcel, readInt11);
                    } else {
                        i31 = n8i.u(parcel, readInt11);
                    }
                }
                n8i.m(parcel, z11);
                return new enf(i15, i30, i31);
            case 10:
                int z12 = n8i.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = n8i.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        n8i.y(parcel, readInt12);
                    } else {
                        z13 = n8i.n(parcel, readInt12);
                    }
                }
                n8i.m(parcel, z12);
                return new w5h(i14, z13);
            case 11:
                int z14 = n8i.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = n8i.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = n8i.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        n8i.y(parcel, readInt13);
                    } else {
                        z16 = n8i.n(parcel, readInt13);
                    }
                }
                n8i.m(parcel, z14);
                return new h6h(i13, z15, z16);
            case 12:
                int z17 = n8i.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = n8i.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        n8i.y(parcel, readInt14);
                    } else {
                        z18 = n8i.n(parcel, readInt14);
                    }
                }
                n8i.m(parcel, z17);
                return new e7h(i12, z18);
            case 13:
                int z19 = n8i.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        n8i.y(parcel, readInt15);
                    } else {
                        z = n8i.n(parcel, readInt15);
                    }
                }
                n8i.m(parcel, z19);
                return new w60(z);
            case 14:
                int z20 = n8i.z(parcel);
                r4h r4hVar = z4h.b;
                f5h f5hVar = f5h.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                o0h o0hVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = n8i.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = n8i.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = n8i.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = n8i.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = n8i.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = n8i.h(parcel, readInt16);
                            break;
                        case 7:
                            o0hVar = (o0h) n8i.g(parcel, readInt16, o0h.CREATOR);
                            break;
                        case '\b':
                            f5hVar = n8i.l(parcel, readInt16, sa4.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt16);
                            break;
                    }
                }
                n8i.m(parcel, z20);
                return new o0h(i32, i33, str11, str12, str13, i34, f5hVar, o0hVar);
            case 15:
                int z21 = n8i.z(parcel);
                long j = 0;
                ci5[] ci5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                ci5VarArr = (ci5[]) n8i.k(parcel, readInt, ci5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = n8i.u(parcel, readInt);
                            } else if (c13 != 5) {
                                n8i.y(parcel, readInt);
                            } else {
                                z22 = n8i.n(parcel, readInt);
                            }
                        }
                    }
                    n8i.m(parcel, z21);
                    return new s0h(j2, ci5VarArr, i35, z22);
                    j = n8i.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = n8i.z(parcel);
                String str14 = null;
                String str15 = null;
                og0[] og0VarArr = null;
                lg0[] lg0VarArr = null;
                String[] strArr = null;
                gg0[] gg0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            ng0Var = (ng0) n8i.g(parcel, readInt17, ng0.CREATOR);
                            break;
                        case 3:
                            str14 = n8i.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = n8i.h(parcel, readInt17);
                            break;
                        case 5:
                            og0VarArr = (og0[]) n8i.k(parcel, readInt17, og0.CREATOR);
                            break;
                        case 6:
                            lg0VarArr = (lg0[]) n8i.k(parcel, readInt17, lg0.CREATOR);
                            break;
                        case 7:
                            strArr = n8i.i(parcel, readInt17);
                            break;
                        case '\b':
                            gg0VarArr = (gg0[]) n8i.k(parcel, readInt17, gg0.CREATOR);
                            break;
                        default:
                            n8i.y(parcel, readInt17);
                            break;
                    }
                }
                n8i.m(parcel, z23);
                jg0 jg0Var = new jg0();
                jg0Var.a = ng0Var;
                jg0Var.b = str14;
                jg0Var.c = str15;
                jg0Var.d = og0VarArr;
                jg0Var.e = lg0VarArr;
                jg0Var.f = strArr;
                jg0Var.h = gg0VarArr;
                return jg0Var;
            case 17:
                int z24 = n8i.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = n8i.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = n8i.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = n8i.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = n8i.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = n8i.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = n8i.r(parcel, readInt18);
                            break;
                        default:
                            n8i.y(parcel, readInt18);
                            break;
                    }
                }
                n8i.m(parcel, z24);
                ech echVar = new ech();
                echVar.a = i11;
                echVar.b = i36;
                echVar.c = i37;
                echVar.d = z25;
                echVar.e = z26;
                echVar.f = f2;
                return echVar;
            case 18:
                int z27 = n8i.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = n8i.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = n8i.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = n8i.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = n8i.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        n8i.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) n8i.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                n8i.m(parcel, z27);
                de1 de1Var = new de1();
                de1Var.a = str5;
                de1Var.b = str17;
                de1Var.c = str16;
                de1Var.d = i38;
                de1Var.e = userAddress;
                return de1Var;
            case 19:
                int z28 = n8i.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                gt2 gt2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = n8i.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = n8i.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) n8i.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        n8i.y(parcel, readInt20);
                    } else {
                        gt2Var = (gt2) n8i.g(parcel, readInt20, gt2.CREATOR);
                    }
                }
                n8i.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, gt2Var);
            case 20:
                int z29 = n8i.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = n8i.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        n8i.y(parcel, readInt21);
                    } else {
                        str3 = n8i.h(parcel, readInt21);
                    }
                }
                n8i.m(parcel, z29);
                return new k7h(i10, str3);
            case 21:
                int z30 = n8i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = n8i.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        n8i.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) n8i.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                n8i.m(parcel, z30);
                return new x7h(i9, connectionConfiguration);
            case 22:
                int z31 = n8i.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = n8i.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        n8i.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) n8i.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                n8i.m(parcel, z31);
                return new g8h(i8, connectionConfigurationArr);
            case 23:
                int z32 = n8i.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = n8i.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        n8i.y(parcel, readInt24);
                    } else {
                        arrayList = n8i.l(parcel, readInt24, kmh.CREATOR);
                    }
                }
                n8i.m(parcel, z32);
                return new r8h(i7, arrayList);
            case 24:
                int z33 = n8i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = n8i.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        n8i.y(parcel, readInt25);
                    } else {
                        w2hVar = (w2h) n8i.g(parcel, readInt25, w2h.CREATOR);
                    }
                }
                n8i.m(parcel, z33);
                return new a9h(i6, w2hVar);
            case 25:
                int z34 = n8i.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = n8i.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        n8i.y(parcel, readInt26);
                    } else {
                        str2 = n8i.h(parcel, readInt26);
                    }
                }
                n8i.m(parcel, z34);
                return new j9h(i5, str2);
            case 26:
                int z35 = n8i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = n8i.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        n8i.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) n8i.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                n8i.m(parcel, z35);
                return new t9h(i4, parcelFileDescriptor);
            case 27:
                int z36 = n8i.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = n8i.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        n8i.y(parcel, readInt28);
                    } else {
                        kmhVar = (kmh) n8i.g(parcel, readInt28, kmh.CREATOR);
                    }
                }
                n8i.m(parcel, z36);
                return new cah(i3, kmhVar);
            case 28:
                int z37 = n8i.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = n8i.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        n8i.y(parcel, readInt29);
                    } else {
                        str = n8i.h(parcel, readInt29);
                    }
                }
                n8i.m(parcel, z37);
                return new mah(i2, str);
            default:
                int z38 = n8i.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) n8i.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        n8i.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) n8i.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                n8i.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w2h[i];
            case 1:
                return new p3h[i];
            case 2:
                return new a4h[i];
            case 3:
                return new l4h[i];
            case 4:
                return new zda[i];
            case 5:
                return new x4h[i];
            case 6:
                return new ste[i];
            case 7:
                return new mkf[i];
            case 8:
                return new j5h[i];
            case 9:
                return new enf[i];
            case 10:
                return new w5h[i];
            case 11:
                return new h6h[i];
            case 12:
                return new e7h[i];
            case 13:
                return new w60[i];
            case 14:
                return new o0h[i];
            case 15:
                return new s0h[i];
            case 16:
                return new jg0[i];
            case 17:
                return new ech[i];
            case 18:
                return new de1[i];
            case 19:
                return new Status[i];
            case 20:
                return new k7h[i];
            case 21:
                return new x7h[i];
            case 22:
                return new g8h[i];
            case 23:
                return new r8h[i];
            case 24:
                return new a9h[i];
            case 25:
                return new j9h[i];
            case 26:
                return new t9h[i];
            case 27:
                return new cah[i];
            case 28:
                return new mah[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
