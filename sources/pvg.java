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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pvg implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ pvg(byte b) {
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
        weh wehVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        ivg ivgVar = null;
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
        seg segVar = null;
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
                int z2 = m0i.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) m0i.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = m0i.a(parcel, readInt2);
                    } else if (c != 5) {
                        m0i.y(parcel, readInt2);
                    } else {
                        bArr = m0i.b(parcel, readInt2);
                    }
                }
                m0i.m(parcel, z2);
                return new ivg(uri, bundle, bArr);
            case 1:
                int z3 = m0i.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = m0i.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        m0i.y(parcel, readInt3);
                    } else {
                        i20 = m0i.u(parcel, readInt3);
                    }
                }
                m0i.m(parcel, z3);
                return new bwg(i, i20);
            case 2:
                int z4 = m0i.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = m0i.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        m0i.y(parcel, readInt4);
                    } else {
                        arrayList2 = m0i.l(parcel, readInt4, seg.CREATOR);
                    }
                }
                m0i.m(parcel, z4);
                return new mwg(i19, arrayList2);
            case 3:
                int z5 = m0i.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = m0i.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        m0i.y(parcel, readInt5);
                    } else {
                        segVar = (seg) m0i.g(parcel, readInt5, seg.CREATOR);
                    }
                }
                m0i.m(parcel, z5);
                return new xwg(i18, segVar);
            case 4:
                int z6 = m0i.z(parcel);
                z07 z07Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        z07Var = (z07) m0i.g(parcel, readInt6, z07.CREATOR);
                    } else if (c5 != 3) {
                        m0i.y(parcel, readInt6);
                    } else {
                        str7 = m0i.h(parcel, readInt6);
                    }
                }
                m0i.m(parcel, z6);
                Pattern pattern = hf1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new hka(z07Var, jSONObject);
            case 5:
                int z7 = m0i.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = m0i.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        m0i.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) m0i.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                m0i.m(parcel, z7);
                return new jxg(i17, parcelFileDescriptor3);
            case 6:
                int z8 = m0i.z(parcel);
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
                            f = m0i.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = m0i.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = m0i.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = m0i.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = m0i.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = m0i.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = m0i.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = m0i.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = m0i.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = m0i.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = m0i.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = m0i.h(parcel, readInt8);
                            break;
                        default:
                            m0i.y(parcel, readInt8);
                            break;
                    }
                }
                m0i.m(parcel, z8);
                return new qke(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = m0i.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = m0i.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        m0i.y(parcel, readInt9);
                    } else {
                        str10 = m0i.h(parcel, readInt9);
                    }
                }
                m0i.m(parcel, z9);
                return new icf(str6, str10);
            case 8:
                int z10 = m0i.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = m0i.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        m0i.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) m0i.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                m0i.m(parcel, z10);
                return new vxg(i16, parcelFileDescriptor2);
            case 9:
                int z11 = m0i.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = m0i.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = m0i.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        m0i.y(parcel, readInt11);
                    } else {
                        i31 = m0i.u(parcel, readInt11);
                    }
                }
                m0i.m(parcel, z11);
                return new bff(i15, i30, i31);
            case 10:
                int z12 = m0i.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = m0i.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        m0i.y(parcel, readInt12);
                    } else {
                        z13 = m0i.n(parcel, readInt12);
                    }
                }
                m0i.m(parcel, z12);
                return new iyg(i14, z13);
            case 11:
                int z14 = m0i.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = m0i.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = m0i.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        m0i.y(parcel, readInt13);
                    } else {
                        z16 = m0i.n(parcel, readInt13);
                    }
                }
                m0i.m(parcel, z14);
                return new tyg(i13, z15, z16);
            case 12:
                int z17 = m0i.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = m0i.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        m0i.y(parcel, readInt14);
                    } else {
                        z18 = m0i.n(parcel, readInt14);
                    }
                }
                m0i.m(parcel, z17);
                return new qzg(i12, z18);
            case 13:
                int z19 = m0i.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        m0i.y(parcel, readInt15);
                    } else {
                        z = m0i.n(parcel, readInt15);
                    }
                }
                m0i.m(parcel, z19);
                return new b70(z);
            case 14:
                int z20 = m0i.z(parcel);
                dxg dxgVar = lxg.b;
                rxg rxgVar = rxg.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                atg atgVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = m0i.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = m0i.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = m0i.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = m0i.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = m0i.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = m0i.h(parcel, readInt16);
                            break;
                        case 7:
                            atgVar = (atg) m0i.g(parcel, readInt16, atg.CREATOR);
                            break;
                        case '\b':
                            rxgVar = m0i.l(parcel, readInt16, tc4.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt16);
                            break;
                    }
                }
                m0i.m(parcel, z20);
                return new atg(i32, i33, str11, str12, str13, i34, rxgVar, atgVar);
            case 15:
                int z21 = m0i.z(parcel);
                long j = 0;
                el5[] el5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                el5VarArr = (el5[]) m0i.k(parcel, readInt, el5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = m0i.u(parcel, readInt);
                            } else if (c13 != 5) {
                                m0i.y(parcel, readInt);
                            } else {
                                z22 = m0i.n(parcel, readInt);
                            }
                        }
                    }
                    m0i.m(parcel, z21);
                    return new etg(j2, el5VarArr, i35, z22);
                    j = m0i.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = m0i.z(parcel);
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
                            tg0Var = (tg0) m0i.g(parcel, readInt17, tg0.CREATOR);
                            break;
                        case 3:
                            str14 = m0i.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = m0i.h(parcel, readInt17);
                            break;
                        case 5:
                            ug0VarArr = (ug0[]) m0i.k(parcel, readInt17, ug0.CREATOR);
                            break;
                        case 6:
                            rg0VarArr = (rg0[]) m0i.k(parcel, readInt17, rg0.CREATOR);
                            break;
                        case 7:
                            strArr = m0i.i(parcel, readInt17);
                            break;
                        case '\b':
                            mg0VarArr = (mg0[]) m0i.k(parcel, readInt17, mg0.CREATOR);
                            break;
                        default:
                            m0i.y(parcel, readInt17);
                            break;
                    }
                }
                m0i.m(parcel, z23);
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
                int z24 = m0i.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = m0i.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = m0i.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = m0i.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = m0i.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = m0i.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = m0i.r(parcel, readInt18);
                            break;
                        default:
                            m0i.y(parcel, readInt18);
                            break;
                    }
                }
                m0i.m(parcel, z24);
                q4h q4hVar = new q4h();
                q4hVar.a = i11;
                q4hVar.b = i36;
                q4hVar.c = i37;
                q4hVar.d = z25;
                q4hVar.e = z26;
                q4hVar.f = f2;
                return q4hVar;
            case 18:
                int z27 = m0i.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = m0i.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = m0i.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = m0i.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = m0i.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        m0i.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) m0i.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                m0i.m(parcel, z27);
                se1 se1Var = new se1();
                se1Var.a = str5;
                se1Var.b = str17;
                se1Var.c = str16;
                se1Var.d = i38;
                se1Var.e = userAddress;
                return se1Var;
            case 19:
                int z28 = m0i.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                wu2 wu2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = m0i.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = m0i.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) m0i.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        m0i.y(parcel, readInt20);
                    } else {
                        wu2Var = (wu2) m0i.g(parcel, readInt20, wu2.CREATOR);
                    }
                }
                m0i.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, wu2Var);
            case 20:
                int z29 = m0i.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = m0i.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        m0i.y(parcel, readInt21);
                    } else {
                        str3 = m0i.h(parcel, readInt21);
                    }
                }
                m0i.m(parcel, z29);
                return new wzg(i10, str3);
            case 21:
                int z30 = m0i.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = m0i.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        m0i.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) m0i.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                m0i.m(parcel, z30);
                return new j0h(i9, connectionConfiguration);
            case 22:
                int z31 = m0i.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = m0i.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        m0i.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) m0i.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                m0i.m(parcel, z31);
                return new s0h(i8, connectionConfigurationArr);
            case 23:
                int z32 = m0i.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = m0i.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        m0i.y(parcel, readInt24);
                    } else {
                        arrayList = m0i.l(parcel, readInt24, weh.CREATOR);
                    }
                }
                m0i.m(parcel, z32);
                return new d1h(i7, arrayList);
            case 24:
                int z33 = m0i.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = m0i.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        m0i.y(parcel, readInt25);
                    } else {
                        ivgVar = (ivg) m0i.g(parcel, readInt25, ivg.CREATOR);
                    }
                }
                m0i.m(parcel, z33);
                return new m1h(i6, ivgVar);
            case 25:
                int z34 = m0i.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = m0i.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        m0i.y(parcel, readInt26);
                    } else {
                        str2 = m0i.h(parcel, readInt26);
                    }
                }
                m0i.m(parcel, z34);
                return new v1h(i5, str2);
            case 26:
                int z35 = m0i.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = m0i.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        m0i.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) m0i.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                m0i.m(parcel, z35);
                return new f2h(i4, parcelFileDescriptor);
            case 27:
                int z36 = m0i.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = m0i.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        m0i.y(parcel, readInt28);
                    } else {
                        wehVar = (weh) m0i.g(parcel, readInt28, weh.CREATOR);
                    }
                }
                m0i.m(parcel, z36);
                return new o2h(i3, wehVar);
            case 28:
                int z37 = m0i.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = m0i.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        m0i.y(parcel, readInt29);
                    } else {
                        str = m0i.h(parcel, readInt29);
                    }
                }
                m0i.m(parcel, z37);
                return new y2h(i2, str);
            default:
                int z38 = m0i.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) m0i.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        m0i.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) m0i.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                m0i.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ivg[i];
            case 1:
                return new bwg[i];
            case 2:
                return new mwg[i];
            case 3:
                return new xwg[i];
            case 4:
                return new hka[i];
            case 5:
                return new jxg[i];
            case 6:
                return new qke[i];
            case 7:
                return new icf[i];
            case 8:
                return new vxg[i];
            case 9:
                return new bff[i];
            case 10:
                return new iyg[i];
            case 11:
                return new tyg[i];
            case 12:
                return new qzg[i];
            case 13:
                return new b70[i];
            case 14:
                return new atg[i];
            case 15:
                return new etg[i];
            case 16:
                return new pg0[i];
            case 17:
                return new q4h[i];
            case 18:
                return new se1[i];
            case 19:
                return new Status[i];
            case 20:
                return new wzg[i];
            case 21:
                return new j0h[i];
            case 22:
                return new s0h[i];
            case 23:
                return new d1h[i];
            case 24:
                return new m1h[i];
            case 25:
                return new v1h[i];
            case 26:
                return new f2h[i];
            case 27:
                return new o2h[i];
            case 28:
                return new y2h[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
