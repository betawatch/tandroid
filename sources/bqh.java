// default package

import android.app.PendingIntent;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bqh implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ bqh(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        switch (this.a) {
            case 0:
                int z3 = r4h.z(parcel);
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        z4 = r4h.n(parcel, readInt);
                    } else if (c == 2) {
                        z5 = r4h.n(parcel, readInt);
                    } else if (c == 3) {
                        z6 = r4h.n(parcel, readInt);
                    } else if (c == 4) {
                        z7 = r4h.n(parcel, readInt);
                    } else if (c != 5) {
                        r4h.y(parcel, readInt);
                    } else {
                        z8 = r4h.n(parcel, readInt);
                    }
                }
                r4h.m(parcel, z3);
                return new zph(z4, z5, z6, z7, z8);
            case 1:
                int z9 = r4h.z(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (parcel.dataPosition() < z9) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        i = r4h.u(parcel, readInt2);
                    } else if (c2 == 3) {
                        i4 = r4h.u(parcel, readInt2);
                    } else if (c2 == 4) {
                        i5 = r4h.u(parcel, readInt2);
                    } else if (c2 == 5) {
                        j = r4h.w(parcel, readInt2);
                    } else if (c2 != 6) {
                        r4h.y(parcel, readInt2);
                    } else {
                        i6 = r4h.u(parcel, readInt2);
                    }
                }
                r4h.m(parcel, z9);
                ymh ymhVar = new ymh();
                ymhVar.a = i;
                ymhVar.b = i4;
                ymhVar.c = i5;
                ymhVar.d = j;
                ymhVar.e = i6;
                return ymhVar;
            case 2:
                int z10 = r4h.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i7 = 0;
                boolean z11 = false;
                String str4 = null;
                kxf kxfVar = null;
                while (parcel.dataPosition() < z10) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 1) {
                        j2 = r4h.w(parcel, readInt3);
                    } else if (c3 == 2) {
                        i7 = r4h.u(parcel, readInt3);
                    } else if (c3 == 3) {
                        z11 = r4h.n(parcel, readInt3);
                    } else if (c3 == 4) {
                        str4 = r4h.h(parcel, readInt3);
                    } else if (c3 != 5) {
                        r4h.y(parcel, readInt3);
                    } else {
                        kxfVar = (kxf) r4h.g(parcel, readInt3, kxf.CREATOR);
                    }
                }
                r4h.m(parcel, z10);
                return new ic6(j2, i7, z11, str4, kxfVar);
            case 3:
                int z12 = r4h.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z12) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 1) {
                        i3 = r4h.u(parcel, readInt4);
                    } else if (c4 == 2) {
                        str = r4h.h(parcel, readInt4);
                    } else if (c4 == 3) {
                        str5 = r4h.h(parcel, readInt4);
                    } else if (c4 != 4) {
                        r4h.y(parcel, readInt4);
                    } else {
                        commonWalletObject = (CommonWalletObject) r4h.g(parcel, readInt4, CommonWalletObject.CREATOR);
                    }
                }
                r4h.m(parcel, z12);
                return new o68(i3, str, str5, commonWalletObject);
            case 4:
                int z13 = r4h.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt5 = parcel.readInt();
                    if (((char) readInt5) != 1) {
                        r4h.y(parcel, readInt5);
                    } else {
                        r4h.n(parcel, readInt5);
                    }
                }
                r4h.m(parcel, z13);
                return new lph();
            case 5:
                int z14 = r4h.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        r4h.y(parcel, readInt6);
                    } else {
                        z2 = r4h.n(parcel, readInt6);
                    }
                }
                r4h.m(parcel, z14);
                return new mph(z2);
            case 6:
                int z15 = r4h.z(parcel);
                int i8 = 1000;
                long j3 = 0;
                int i9 = 1;
                int i10 = 1;
                lgf[] lgfVarArr = null;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i9 = r4h.u(parcel, readInt7);
                            break;
                        case 2:
                            i10 = r4h.u(parcel, readInt7);
                            break;
                        case 3:
                            j3 = r4h.w(parcel, readInt7);
                            break;
                        case 4:
                            i8 = r4h.u(parcel, readInt7);
                            break;
                        case 5:
                            lgfVarArr = (lgf[]) r4h.k(parcel, readInt7, lgf.CREATOR);
                            break;
                        case 6:
                            r4h.n(parcel, readInt7);
                            break;
                        default:
                            r4h.y(parcel, readInt7);
                            break;
                    }
                }
                r4h.m(parcel, z15);
                return new LocationAvailability(i8, i9, i10, j3, lgfVarArr);
            case 7:
                try {
                    return lb4.a(parcel.readInt());
                } catch (kb4 e) {
                    throw new IllegalArgumentException(e);
                }
            case 8:
                int z16 = r4h.z(parcel);
                long j4 = Long.MAX_VALUE;
                long j5 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                long j6 = 0;
                int i11 = 102;
                long j7 = 3600000;
                int i12 = Integer.MAX_VALUE;
                boolean z17 = false;
                int i13 = 0;
                int i14 = 0;
                boolean z18 = false;
                String str6 = null;
                kxf kxfVar2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z16) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i11 = r4h.u(parcel, readInt8);
                            break;
                        case 2:
                            j7 = r4h.w(parcel, readInt8);
                            break;
                        case 3:
                            j8 = r4h.w(parcel, readInt8);
                            break;
                        case 4:
                        default:
                            r4h.y(parcel, readInt8);
                            break;
                        case 5:
                            j4 = r4h.w(parcel, readInt8);
                            break;
                        case 6:
                            i12 = r4h.u(parcel, readInt8);
                            break;
                        case 7:
                            f = r4h.r(parcel, readInt8);
                            break;
                        case '\b':
                            j6 = r4h.w(parcel, readInt8);
                            break;
                        case '\t':
                            z17 = r4h.n(parcel, readInt8);
                            break;
                        case '\n':
                            j5 = r4h.w(parcel, readInt8);
                            break;
                        case 11:
                            j9 = r4h.w(parcel, readInt8);
                            break;
                        case '\f':
                            i13 = r4h.u(parcel, readInt8);
                            break;
                        case '\r':
                            i14 = r4h.u(parcel, readInt8);
                            break;
                        case 14:
                            str6 = r4h.h(parcel, readInt8);
                            break;
                        case 15:
                            z18 = r4h.n(parcel, readInt8);
                            break;
                        case 16:
                            workSource = (WorkSource) r4h.g(parcel, readInt8, WorkSource.CREATOR);
                            break;
                        case 17:
                            kxfVar2 = (kxf) r4h.g(parcel, readInt8, kxf.CREATOR);
                            break;
                    }
                }
                r4h.m(parcel, z16);
                return new LocationRequest(i11, j7, j8, j6, j4, j5, i12, f, z17, j9, i13, i14, str6, z18, workSource, kxfVar2);
            case 9:
                int z19 = r4h.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 2) {
                        str3 = r4h.h(parcel, readInt9);
                    } else if (c5 == 3) {
                        i2 = r4h.u(parcel, readInt9);
                    } else if (c5 != 4) {
                        r4h.y(parcel, readInt9);
                    } else {
                        str7 = r4h.h(parcel, readInt9);
                    }
                }
                r4h.m(parcel, z19);
                return new b28(str3, i2, str7);
            case 10:
                int z20 = r4h.z(parcel);
                int i15 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str8 = r4h.h(parcel, readInt10);
                            break;
                        case 2:
                            str9 = r4h.h(parcel, readInt10);
                            break;
                        case 3:
                            str10 = r4h.h(parcel, readInt10);
                            break;
                        case 4:
                            str11 = r4h.h(parcel, readInt10);
                            break;
                        case 5:
                            str12 = r4h.h(parcel, readInt10);
                            break;
                        case 6:
                            i15 = r4h.u(parcel, readInt10);
                            break;
                        case 7:
                            str13 = r4h.h(parcel, readInt10);
                            break;
                        default:
                            r4h.y(parcel, readInt10);
                            break;
                    }
                }
                r4h.m(parcel, z20);
                return new ip9(str8, str9, str10, str11, str12, i15, str13);
            case 11:
                int z21 = r4h.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        r4h.y(parcel, readInt11);
                    } else {
                        str2 = r4h.h(parcel, readInt11);
                    }
                }
                r4h.m(parcel, z21);
                return new aj4(str2);
            case 12:
                int z22 = r4h.z(parcel);
                List list = LocationResult.b;
                while (parcel.dataPosition() < z22) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        r4h.y(parcel, readInt12);
                    } else {
                        list = r4h.l(parcel, readInt12, Location.CREATOR);
                    }
                }
                r4h.m(parcel, z22);
                return new LocationResult(list);
            case 13:
                int z23 = r4h.z(parcel);
                int i16 = 0;
                boolean z24 = false;
                boolean z25 = false;
                String str14 = null;
                String str15 = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z23) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i16 = r4h.u(parcel, readInt13);
                            break;
                        case 2:
                            z24 = r4h.n(parcel, readInt13);
                            break;
                        case 3:
                            str14 = r4h.h(parcel, readInt13);
                            break;
                        case 4:
                            str15 = r4h.h(parcel, readInt13);
                            break;
                        case 5:
                            bArr = r4h.b(parcel, readInt13);
                            break;
                        case 6:
                            z25 = r4h.n(parcel, readInt13);
                            break;
                        default:
                            r4h.y(parcel, readInt13);
                            break;
                    }
                }
                r4h.m(parcel, z23);
                return new wlf(i16, z24, str14, str15, bArr, z25);
            case 14:
                int z26 = r4h.z(parcel);
                int i17 = -1;
                long j10 = 0;
                int i18 = 0;
                boolean z27 = false;
                int i19 = 0;
                asg asgVar = null;
                String str16 = null;
                cgg cggVar = null;
                String str17 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            asgVar = (asg) r4h.g(parcel, readInt14, asg.CREATOR);
                            break;
                        case 2:
                            j10 = r4h.w(parcel, readInt14);
                            break;
                        case 3:
                            i18 = r4h.u(parcel, readInt14);
                            break;
                        case 4:
                            str16 = r4h.h(parcel, readInt14);
                            break;
                        case 5:
                            cggVar = (cgg) r4h.g(parcel, readInt14, cgg.CREATOR);
                            break;
                        case 6:
                            z27 = r4h.n(parcel, readInt14);
                            break;
                        case 7:
                            i17 = r4h.u(parcel, readInt14);
                            break;
                        case '\b':
                            i19 = r4h.u(parcel, readInt14);
                            break;
                        case '\t':
                            str17 = r4h.h(parcel, readInt14);
                            break;
                        default:
                            r4h.y(parcel, readInt14);
                            break;
                    }
                }
                r4h.m(parcel, z26);
                return new rrh(asgVar, j10, i18, str16, cggVar, z27, i17, i19, str17);
            case 15:
                int z28 = r4h.z(parcel);
                boolean z29 = false;
                while (parcel.dataPosition() < z28) {
                    int readInt15 = parcel.readInt();
                    char c6 = (char) readInt15;
                    if (c6 == 1) {
                        arrayList = r4h.l(parcel, readInt15, LocationRequest.CREATOR);
                    } else if (c6 == 2) {
                        z = r4h.n(parcel, readInt15);
                    } else if (c6 != 3) {
                        r4h.y(parcel, readInt15);
                    } else {
                        z29 = r4h.n(parcel, readInt15);
                    }
                }
                r4h.m(parcel, z28);
                return new oq6(arrayList, z, z29);
            default:
                int z30 = r4h.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        r4h.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) r4h.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                r4h.m(parcel, z30);
                kh8 kh8Var = new kh8();
                kh8Var.a = pendingIntent;
                return kh8Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new zph[i];
            case 1:
                return new ymh[i];
            case 2:
                return new ic6[i];
            case 3:
                return new o68[i];
            case 4:
                return new lph[i];
            case 5:
                return new mph[i];
            case 6:
                return new LocationAvailability[i];
            case 7:
                return new lb4[i];
            case 8:
                return new LocationRequest[i];
            case 9:
                return new b28[i];
            case 10:
                return new ip9[i];
            case 11:
                return new aj4[i];
            case 12:
                return new LocationResult[i];
            case 13:
                return new wlf[i];
            case 14:
                return new rrh[i];
            case 15:
                return new oq6[i];
            default:
                return new kh8[i];
        }
    }
}
