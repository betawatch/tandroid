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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class exd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ exd(byte b) {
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
        nge ngeVar = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        xwd xwdVar = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ue0 ue0Var = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r5 = null;
        JSONObject jSONObject = null;
        fgd fgdVar = null;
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
                int z2 = y0f.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        uri = (Uri) y0f.g(parcel, readInt2, Uri.CREATOR);
                    } else if (c == 4) {
                        bundle = y0f.a(parcel, readInt2);
                    } else if (c != 5) {
                        y0f.y(parcel, readInt2);
                    } else {
                        bArr = y0f.b(parcel, readInt2);
                    }
                }
                y0f.m(parcel, z2);
                return new xwd(uri, bundle, bArr);
            case 1:
                int z3 = y0f.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        i = y0f.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        y0f.y(parcel, readInt3);
                    } else {
                        i20 = y0f.u(parcel, readInt3);
                    }
                }
                y0f.m(parcel, z3);
                return new qxd(i, i20);
            case 2:
                int z4 = y0f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i19 = y0f.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        y0f.y(parcel, readInt4);
                    } else {
                        arrayList2 = y0f.l(parcel, readInt4, fgd.CREATOR);
                    }
                }
                y0f.m(parcel, z4);
                return new byd(i19, arrayList2);
            case 3:
                int z5 = y0f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = y0f.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        y0f.y(parcel, readInt5);
                    } else {
                        fgdVar = (fgd) y0f.g(parcel, readInt5, fgd.CREATOR);
                    }
                }
                y0f.m(parcel, z5);
                return new myd(i18, fgdVar);
            case 4:
                int z6 = y0f.z(parcel);
                ou6 ou6Var = null;
                String str7 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        ou6Var = (ou6) y0f.g(parcel, readInt6, ou6.CREATOR);
                    } else if (c5 != 3) {
                        y0f.y(parcel, readInt6);
                    } else {
                        str7 = y0f.h(parcel, readInt6);
                    }
                }
                y0f.m(parcel, z6);
                Pattern pattern = sd1.a;
                if (str7 != null) {
                    try {
                        jSONObject = new JSONObject(str7);
                    } catch (JSONException unused) {
                    }
                }
                return new uca(ou6Var, jSONObject);
            case 5:
                int z7 = y0f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        i17 = y0f.u(parcel, readInt7);
                    } else if (c6 != 3) {
                        y0f.y(parcel, readInt7);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) y0f.g(parcel, readInt7, ParcelFileDescriptor.CREATOR);
                    }
                }
                y0f.m(parcel, z7);
                return new yyd(i17, parcelFileDescriptor3);
            case 6:
                int z8 = y0f.z(parcel);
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
                            f = y0f.r(parcel, readInt8);
                            break;
                        case 3:
                            i21 = y0f.u(parcel, readInt8);
                            break;
                        case 4:
                            i22 = y0f.u(parcel, readInt8);
                            break;
                        case 5:
                            i23 = y0f.u(parcel, readInt8);
                            break;
                        case 6:
                            i24 = y0f.u(parcel, readInt8);
                            break;
                        case 7:
                            i25 = y0f.u(parcel, readInt8);
                            break;
                        case '\b':
                            i26 = y0f.u(parcel, readInt8);
                            break;
                        case '\t':
                            i27 = y0f.u(parcel, readInt8);
                            break;
                        case '\n':
                            str8 = y0f.h(parcel, readInt8);
                            break;
                        case 11:
                            i28 = y0f.u(parcel, readInt8);
                            break;
                        case '\f':
                            i29 = y0f.u(parcel, readInt8);
                            break;
                        case '\r':
                            str9 = y0f.h(parcel, readInt8);
                            break;
                        default:
                            y0f.y(parcel, readInt8);
                            break;
                    }
                }
                y0f.m(parcel, z8);
                return new jpb(f, i21, i22, i23, i24, i25, i26, i27, str8, i28, i29, str9);
            case 7:
                int z9 = y0f.z(parcel);
                String str10 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 2) {
                        str6 = y0f.h(parcel, readInt9);
                    } else if (c7 != 3) {
                        y0f.y(parcel, readInt9);
                    } else {
                        str10 = y0f.h(parcel, readInt9);
                    }
                }
                y0f.m(parcel, z9);
                return new ufc(str6, str10);
            case 8:
                int z10 = y0f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        i16 = y0f.u(parcel, readInt10);
                    } else if (c8 != 3) {
                        y0f.y(parcel, readInt10);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) y0f.g(parcel, readInt10, ParcelFileDescriptor.CREATOR);
                    }
                }
                y0f.m(parcel, z10);
                return new jzd(i16, parcelFileDescriptor2);
            case 9:
                int z11 = y0f.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = y0f.u(parcel, readInt11);
                    } else if (c9 == 3) {
                        i30 = y0f.u(parcel, readInt11);
                    } else if (c9 != 4) {
                        y0f.y(parcel, readInt11);
                    } else {
                        i31 = y0f.u(parcel, readInt11);
                    }
                }
                y0f.m(parcel, z11);
                return new shc(i15, i30, i31);
            case 10:
                int z12 = y0f.z(parcel);
                boolean z13 = false;
                while (parcel.dataPosition() < z12) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = y0f.u(parcel, readInt12);
                    } else if (c10 != 3) {
                        y0f.y(parcel, readInt12);
                    } else {
                        z13 = y0f.n(parcel, readInt12);
                    }
                }
                y0f.m(parcel, z12);
                return new wzd(i14, z13);
            case 11:
                int z14 = y0f.z(parcel);
                boolean z15 = false;
                boolean z16 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = y0f.u(parcel, readInt13);
                    } else if (c11 == 3) {
                        z15 = y0f.n(parcel, readInt13);
                    } else if (c11 != 4) {
                        y0f.y(parcel, readInt13);
                    } else {
                        z16 = y0f.n(parcel, readInt13);
                    }
                }
                y0f.m(parcel, z14);
                return new h0e(i13, z15, z16);
            case 12:
                int z17 = y0f.z(parcel);
                boolean z18 = false;
                while (parcel.dataPosition() < z17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = y0f.u(parcel, readInt14);
                    } else if (c12 != 3) {
                        y0f.y(parcel, readInt14);
                    } else {
                        z18 = y0f.n(parcel, readInt14);
                    }
                }
                y0f.m(parcel, z17);
                return new f1e(i12, z18);
            case 13:
                int z19 = y0f.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        y0f.y(parcel, readInt15);
                    } else {
                        z = y0f.n(parcel, readInt15);
                    }
                }
                y0f.m(parcel, z19);
                return new z40(z);
            case 14:
                int z20 = y0f.z(parcel);
                syd sydVar = azd.b;
                fzd fzdVar = fzd.e;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                pud pudVar = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z20) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i32 = y0f.u(parcel, readInt16);
                            break;
                        case 2:
                            i33 = y0f.u(parcel, readInt16);
                            break;
                        case 3:
                            str11 = y0f.h(parcel, readInt16);
                            break;
                        case 4:
                            str12 = y0f.h(parcel, readInt16);
                            break;
                        case 5:
                            i34 = y0f.u(parcel, readInt16);
                            break;
                        case 6:
                            str13 = y0f.h(parcel, readInt16);
                            break;
                        case 7:
                            pudVar = (pud) y0f.g(parcel, readInt16, pud.CREATOR);
                            break;
                        case '\b':
                            fzdVar = y0f.l(parcel, readInt16, j94.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt16);
                            break;
                    }
                }
                y0f.m(parcel, z20);
                return new pud(i32, i33, str11, str12, str13, i34, fzdVar, pudVar);
            case 15:
                int z21 = y0f.z(parcel);
                long j = 0;
                mf5[] mf5VarArr = null;
                int i35 = 0;
                boolean z22 = false;
                while (true) {
                    long j2 = j;
                    while (parcel.dataPosition() < z21) {
                        readInt = parcel.readInt();
                        char c13 = (char) readInt;
                        if (c13 != 2) {
                            if (c13 == 3) {
                                mf5VarArr = (mf5[]) y0f.k(parcel, readInt, mf5.CREATOR);
                            } else if (c13 == 4) {
                                i35 = y0f.u(parcel, readInt);
                            } else if (c13 != 5) {
                                y0f.y(parcel, readInt);
                            } else {
                                z22 = y0f.n(parcel, readInt);
                            }
                        }
                    }
                    y0f.m(parcel, z21);
                    return new tud(j2, mf5VarArr, i35, z22);
                    j = y0f.w(parcel, readInt);
                    break;
                }
                break;
            case 16:
                int z23 = y0f.z(parcel);
                String str14 = null;
                String str15 = null;
                ve0[] ve0VarArr = null;
                se0[] se0VarArr = null;
                String[] strArr = null;
                ne0[] ne0VarArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            ue0Var = (ue0) y0f.g(parcel, readInt17, ue0.CREATOR);
                            break;
                        case 3:
                            str14 = y0f.h(parcel, readInt17);
                            break;
                        case 4:
                            str15 = y0f.h(parcel, readInt17);
                            break;
                        case 5:
                            ve0VarArr = (ve0[]) y0f.k(parcel, readInt17, ve0.CREATOR);
                            break;
                        case 6:
                            se0VarArr = (se0[]) y0f.k(parcel, readInt17, se0.CREATOR);
                            break;
                        case 7:
                            strArr = y0f.i(parcel, readInt17);
                            break;
                        case '\b':
                            ne0VarArr = (ne0[]) y0f.k(parcel, readInt17, ne0.CREATOR);
                            break;
                        default:
                            y0f.y(parcel, readInt17);
                            break;
                    }
                }
                y0f.m(parcel, z23);
                qe0 qe0Var = new qe0();
                qe0Var.a = ue0Var;
                qe0Var.b = str14;
                qe0Var.c = str15;
                qe0Var.d = ve0VarArr;
                qe0Var.e = se0VarArr;
                qe0Var.f = strArr;
                qe0Var.h = ne0VarArr;
                return qe0Var;
            case 17:
                int z24 = y0f.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z25 = false;
                boolean z26 = false;
                while (parcel.dataPosition() < z24) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            i11 = y0f.u(parcel, readInt18);
                            break;
                        case 3:
                            i36 = y0f.u(parcel, readInt18);
                            break;
                        case 4:
                            i37 = y0f.u(parcel, readInt18);
                            break;
                        case 5:
                            z25 = y0f.n(parcel, readInt18);
                            break;
                        case 6:
                            z26 = y0f.n(parcel, readInt18);
                            break;
                        case 7:
                            f2 = y0f.r(parcel, readInt18);
                            break;
                        default:
                            y0f.y(parcel, readInt18);
                            break;
                    }
                }
                y0f.m(parcel, z24);
                f6e f6eVar = new f6e();
                f6eVar.a = i11;
                f6eVar.b = i36;
                f6eVar.c = i37;
                f6eVar.d = z25;
                f6eVar.e = z26;
                f6eVar.f = f2;
                return f6eVar;
            case 18:
                int z27 = y0f.z(parcel);
                String str16 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str17 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt19 = parcel.readInt();
                    char c14 = (char) readInt19;
                    if (c14 == 1) {
                        str5 = y0f.h(parcel, readInt19);
                    } else if (c14 == 2) {
                        str17 = y0f.h(parcel, readInt19);
                    } else if (c14 == 3) {
                        str16 = y0f.h(parcel, readInt19);
                    } else if (c14 == 4) {
                        i38 = y0f.u(parcel, readInt19);
                    } else if (c14 != 5) {
                        y0f.y(parcel, readInt19);
                    } else {
                        userAddress = (UserAddress) y0f.g(parcel, readInt19, UserAddress.CREATOR);
                    }
                }
                y0f.m(parcel, z27);
                dd1 dd1Var = new dd1();
                dd1Var.a = str5;
                dd1Var.b = str17;
                dd1Var.c = str16;
                dd1Var.d = i38;
                dd1Var.e = userAddress;
                return dd1Var;
            case 19:
                int z28 = y0f.z(parcel);
                PendingIntent pendingIntent = null;
                int i39 = 0;
                ft2 ft2Var = null;
                while (parcel.dataPosition() < z28) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        i39 = y0f.u(parcel, readInt20);
                    } else if (c15 == 2) {
                        str4 = y0f.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        pendingIntent = (PendingIntent) y0f.g(parcel, readInt20, PendingIntent.CREATOR);
                    } else if (c15 != 4) {
                        y0f.y(parcel, readInt20);
                    } else {
                        ft2Var = (ft2) y0f.g(parcel, readInt20, ft2.CREATOR);
                    }
                }
                y0f.m(parcel, z28);
                return new Status(i39, str4, pendingIntent, ft2Var);
            case 20:
                int z29 = y0f.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c16 = (char) readInt21;
                    if (c16 == 2) {
                        i10 = y0f.u(parcel, readInt21);
                    } else if (c16 != 3) {
                        y0f.y(parcel, readInt21);
                    } else {
                        str3 = y0f.h(parcel, readInt21);
                    }
                }
                y0f.m(parcel, z29);
                return new l1e(i10, str3);
            case 21:
                int z30 = y0f.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c17 = (char) readInt22;
                    if (c17 == 2) {
                        i9 = y0f.u(parcel, readInt22);
                    } else if (c17 != 3) {
                        y0f.y(parcel, readInt22);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) y0f.g(parcel, readInt22, ConnectionConfiguration.CREATOR);
                    }
                }
                y0f.m(parcel, z30);
                return new y1e(i9, connectionConfiguration);
            case 22:
                int z31 = y0f.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c18 = (char) readInt23;
                    if (c18 == 2) {
                        i8 = y0f.u(parcel, readInt23);
                    } else if (c18 != 3) {
                        y0f.y(parcel, readInt23);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) y0f.k(parcel, readInt23, ConnectionConfiguration.CREATOR);
                    }
                }
                y0f.m(parcel, z31);
                return new h2e(i8, connectionConfigurationArr);
            case 23:
                int z32 = y0f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c19 = (char) readInt24;
                    if (c19 == 2) {
                        i7 = y0f.u(parcel, readInt24);
                    } else if (c19 != 3) {
                        y0f.y(parcel, readInt24);
                    } else {
                        arrayList = y0f.l(parcel, readInt24, nge.CREATOR);
                    }
                }
                y0f.m(parcel, z32);
                return new s2e(i7, arrayList);
            case 24:
                int z33 = y0f.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c20 = (char) readInt25;
                    if (c20 == 2) {
                        i6 = y0f.u(parcel, readInt25);
                    } else if (c20 != 3) {
                        y0f.y(parcel, readInt25);
                    } else {
                        xwdVar = (xwd) y0f.g(parcel, readInt25, xwd.CREATOR);
                    }
                }
                y0f.m(parcel, z33);
                return new b3e(i6, xwdVar);
            case 25:
                int z34 = y0f.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c21 = (char) readInt26;
                    if (c21 == 2) {
                        i5 = y0f.u(parcel, readInt26);
                    } else if (c21 != 3) {
                        y0f.y(parcel, readInt26);
                    } else {
                        str2 = y0f.h(parcel, readInt26);
                    }
                }
                y0f.m(parcel, z34);
                return new k3e(i5, str2);
            case 26:
                int z35 = y0f.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c22 = (char) readInt27;
                    if (c22 == 2) {
                        i4 = y0f.u(parcel, readInt27);
                    } else if (c22 != 3) {
                        y0f.y(parcel, readInt27);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) y0f.g(parcel, readInt27, ParcelFileDescriptor.CREATOR);
                    }
                }
                y0f.m(parcel, z35);
                return new u3e(i4, parcelFileDescriptor);
            case 27:
                int z36 = y0f.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c23 = (char) readInt28;
                    if (c23 == 2) {
                        i3 = y0f.u(parcel, readInt28);
                    } else if (c23 != 3) {
                        y0f.y(parcel, readInt28);
                    } else {
                        ngeVar = (nge) y0f.g(parcel, readInt28, nge.CREATOR);
                    }
                }
                y0f.m(parcel, z36);
                return new d4e(i3, ngeVar);
            case 28:
                int z37 = y0f.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c24 = (char) readInt29;
                    if (c24 == 2) {
                        i2 = y0f.u(parcel, readInt29);
                    } else if (c24 != 3) {
                        y0f.y(parcel, readInt29);
                    } else {
                        str = y0f.h(parcel, readInt29);
                    }
                }
                y0f.m(parcel, z37);
                return new n4e(i2, str);
            default:
                int z38 = y0f.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c25 = (char) readInt30;
                    if (c25 == 2) {
                        latLng = (LatLng) y0f.g(parcel, readInt30, LatLng.CREATOR);
                    } else if (c25 != 3) {
                        y0f.y(parcel, readInt30);
                    } else {
                        latLng2 = (LatLng) y0f.g(parcel, readInt30, LatLng.CREATOR);
                    }
                }
                y0f.m(parcel, z38);
                return new LatLngBounds(latLng, latLng2);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xwd[i];
            case 1:
                return new qxd[i];
            case 2:
                return new byd[i];
            case 3:
                return new myd[i];
            case 4:
                return new uca[i];
            case 5:
                return new yyd[i];
            case 6:
                return new jpb[i];
            case 7:
                return new ufc[i];
            case 8:
                return new jzd[i];
            case 9:
                return new shc[i];
            case 10:
                return new wzd[i];
            case 11:
                return new h0e[i];
            case 12:
                return new f1e[i];
            case 13:
                return new z40[i];
            case 14:
                return new pud[i];
            case 15:
                return new tud[i];
            case 16:
                return new qe0[i];
            case 17:
                return new f6e[i];
            case 18:
                return new dd1[i];
            case 19:
                return new Status[i];
            case 20:
                return new l1e[i];
            case 21:
                return new y1e[i];
            case 22:
                return new h2e[i];
            case 23:
                return new s2e[i];
            case 24:
                return new b3e[i];
            case 25:
                return new k3e[i];
            case 26:
                return new u3e[i];
            case 27:
                return new d4e[i];
            case 28:
                return new n4e[i];
            default:
                return new LatLngBounds[i];
        }
    }
}
