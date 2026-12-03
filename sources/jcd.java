// default package

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jcd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jcd(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        int i7 = 0;
        ArrayList arrayList = null;
        LatLng latLng = null;
        String str = null;
        byte[] bArr = null;
        String str2 = null;
        PendingIntent pendingIntent = null;
        GoogleSignInAccount googleSignInAccount = null;
        Account account = null;
        su2 su2Var = null;
        red redVar = null;
        ArrayList arrayList2 = null;
        Uri uri = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        Intent intent = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                int z5 = u4f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = u4f.u(parcel, readInt);
                    } else if (c != 2) {
                        u4f.y(parcel, readInt);
                    } else {
                        arrayList = u4f.l(parcel, readInt, hk7.CREATOR);
                    }
                }
                u4f.m(parcel, z5);
                return new gqb(i, arrayList);
            case 1:
                int z6 = u4f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        u4f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) u4f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                u4f.m(parcel, z6);
                return new bl7(pendingIntent2);
            case 2:
                int z7 = u4f.z(parcel);
                int i8 = 0;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i7 = u4f.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i8 = u4f.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        u4f.y(parcel, readInt3);
                    } else {
                        intent = (Intent) u4f.g(parcel, readInt3, Intent.CREATOR);
                    }
                }
                u4f.m(parcel, z7);
                return new icd(i7, i8, intent);
            case 3:
                int z8 = u4f.z(parcel);
                long j = 0;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                Uri uri2 = null;
                String str7 = null;
                String str8 = null;
                ArrayList arrayList5 = null;
                String str9 = null;
                String str10 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            str3 = u4f.h(parcel, readInt4);
                            break;
                        case 3:
                            str4 = u4f.h(parcel, readInt4);
                            break;
                        case 4:
                            str5 = u4f.h(parcel, readInt4);
                            break;
                        case 5:
                            str6 = u4f.h(parcel, readInt4);
                            break;
                        case 6:
                            uri2 = (Uri) u4f.g(parcel, readInt4, Uri.CREATOR);
                            break;
                        case 7:
                            str7 = u4f.h(parcel, readInt4);
                            break;
                        case '\b':
                            j = u4f.w(parcel, readInt4);
                            break;
                        case '\t':
                            str8 = u4f.h(parcel, readInt4);
                            break;
                        case '\n':
                            arrayList5 = u4f.l(parcel, readInt4, Scope.CREATOR);
                            break;
                        case 11:
                            str9 = u4f.h(parcel, readInt4);
                            break;
                        case '\f':
                            str10 = u4f.h(parcel, readInt4);
                            break;
                        default:
                            u4f.y(parcel, readInt4);
                            break;
                    }
                }
                u4f.m(parcel, z8);
                return new GoogleSignInAccount(str3, str4, str5, str6, uri2, str7, j, str8, arrayList5, str9, str10);
            case 4:
                int z9 = u4f.z(parcel);
                long j2 = 0;
                int i9 = 0;
                int i10 = 0;
                boolean z10 = false;
                String str11 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 1) {
                        i9 = u4f.u(parcel, readInt5);
                    } else if (c3 == 2) {
                        str11 = u4f.h(parcel, readInt5);
                    } else if (c3 == 3) {
                        j2 = u4f.w(parcel, readInt5);
                    } else if (c3 == 4) {
                        i10 = u4f.u(parcel, readInt5);
                    } else if (c3 != 5) {
                        u4f.y(parcel, readInt5);
                    } else {
                        z10 = u4f.n(parcel, readInt5);
                    }
                }
                u4f.m(parcel, z9);
                return new vcd(i9, i10, j2, str11, z10);
            case 5:
                int z11 = u4f.z(parcel);
                boolean z12 = false;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        i6 = u4f.u(parcel, readInt6);
                    } else if (c4 != 2) {
                        u4f.y(parcel, readInt6);
                    } else {
                        z12 = u4f.n(parcel, readInt6);
                    }
                }
                u4f.m(parcel, z11);
                return new cl7(i6, z12);
            case 6:
                int z13 = u4f.z(parcel);
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        arrayList4 = u4f.l(parcel, readInt7, bb4.CREATOR);
                    } else if (c5 == 2) {
                        z4 = u4f.n(parcel, readInt7);
                    } else if (c5 == 3) {
                        str12 = u4f.h(parcel, readInt7);
                    } else if (c5 != 4) {
                        u4f.y(parcel, readInt7);
                    } else {
                        str13 = u4f.h(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z13);
                return new so(arrayList4, z4, str12, str13);
            case 7:
                int z14 = u4f.z(parcel);
                int i11 = 0;
                int i12 = 0;
                String[] strArr = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 1) {
                        strArr = u4f.i(parcel, readInt8);
                    } else if (c6 == 2) {
                        cursorWindowArr = (CursorWindow[]) u4f.k(parcel, readInt8, CursorWindow.CREATOR);
                    } else if (c6 == 3) {
                        i12 = u4f.u(parcel, readInt8);
                    } else if (c6 == 4) {
                        bundle = u4f.a(parcel, readInt8);
                    } else if (c6 != 1000) {
                        u4f.y(parcel, readInt8);
                    } else {
                        i11 = u4f.u(parcel, readInt8);
                    }
                }
                u4f.m(parcel, z14);
                DataHolder dataHolder = new DataHolder(i11, strArr, cursorWindowArr, i12, bundle);
                dataHolder.c = new Bundle();
                int i13 = 0;
                while (true) {
                    String[] strArr2 = dataHolder.b;
                    if (i13 >= strArr2.length) {
                        CursorWindow[] cursorWindowArr2 = dataHolder.d;
                        dataHolder.h = new int[cursorWindowArr2.length];
                        int i14 = 0;
                        for (int i15 = 0; i15 < cursorWindowArr2.length; i15++) {
                            dataHolder.h[i15] = i14;
                            i14 += cursorWindowArr2[i15].getNumRows() - (i14 - cursorWindowArr2[i15].getStartPosition());
                        }
                        dataHolder.n = i14;
                        return dataHolder;
                    }
                    dataHolder.c.putInt(strArr2[i13], i13);
                    i13++;
                }
            case 8:
                int z15 = u4f.z(parcel);
                int i16 = 0;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                ArrayList arrayList6 = null;
                Account account2 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            i16 = u4f.u(parcel, readInt9);
                            break;
                        case 2:
                            arrayList6 = u4f.l(parcel, readInt9, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) u4f.g(parcel, readInt9, Account.CREATOR);
                            break;
                        case 4:
                            z16 = u4f.n(parcel, readInt9);
                            break;
                        case 5:
                            z17 = u4f.n(parcel, readInt9);
                            break;
                        case 6:
                            z18 = u4f.n(parcel, readInt9);
                            break;
                        case 7:
                            str14 = u4f.h(parcel, readInt9);
                            break;
                        case '\b':
                            str15 = u4f.h(parcel, readInt9);
                            break;
                        case '\t':
                            arrayList3 = u4f.l(parcel, readInt9, p45.CREATOR);
                            break;
                        case '\n':
                            str16 = u4f.h(parcel, readInt9);
                            break;
                        default:
                            u4f.y(parcel, readInt9);
                            break;
                    }
                }
                u4f.m(parcel, z15);
                return new GoogleSignInOptions(i16, arrayList6, account2, z16, z17, z18, str14, str15, GoogleSignInOptions.c(arrayList3), str16);
            case 9:
                int z19 = u4f.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt10 = parcel.readInt();
                    char c7 = (char) readInt10;
                    if (c7 == 1) {
                        i5 = u4f.u(parcel, readInt10);
                    } else if (c7 == 2) {
                        uri = (Uri) u4f.g(parcel, readInt10, Uri.CREATOR);
                    } else if (c7 == 3) {
                        i17 = u4f.u(parcel, readInt10);
                    } else if (c7 != 4) {
                        u4f.y(parcel, readInt10);
                    } else {
                        i18 = u4f.u(parcel, readInt10);
                    }
                }
                u4f.m(parcel, z19);
                return new c4d(i5, uri, i17, i18);
            case 10:
                int z20 = u4f.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt11 = parcel.readInt();
                    char c8 = (char) readInt11;
                    if (c8 == 1) {
                        arrayList2 = u4f.j(parcel, readInt11);
                    } else if (c8 != 2) {
                        u4f.y(parcel, readInt11);
                    } else {
                        str17 = u4f.h(parcel, readInt11);
                    }
                }
                u4f.m(parcel, z20);
                return new ced(str17, arrayList2);
            case 11:
                int z21 = u4f.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 1) {
                        i4 = u4f.u(parcel, readInt12);
                    } else if (c9 != 2) {
                        u4f.y(parcel, readInt12);
                    } else {
                        redVar = (red) u4f.g(parcel, readInt12, red.CREATOR);
                    }
                }
                u4f.m(parcel, z21);
                return new eed(i4, redVar);
            case 12:
                int z22 = u4f.z(parcel);
                ted tedVar = null;
                while (parcel.dataPosition() < z22) {
                    int readInt13 = parcel.readInt();
                    char c10 = (char) readInt13;
                    if (c10 == 1) {
                        i3 = u4f.u(parcel, readInt13);
                    } else if (c10 == 2) {
                        su2Var = (su2) u4f.g(parcel, readInt13, su2.CREATOR);
                    } else if (c10 != 3) {
                        u4f.y(parcel, readInt13);
                    } else {
                        tedVar = (ted) u4f.g(parcel, readInt13, ted.CREATOR);
                    }
                }
                u4f.m(parcel, z22);
                return new ked(i3, su2Var, tedVar);
            case 13:
                int z23 = u4f.z(parcel);
                long j3 = 0;
                long j4 = 0;
                int i19 = -1;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            i20 = u4f.u(parcel, readInt14);
                            break;
                        case 2:
                            i21 = u4f.u(parcel, readInt14);
                            break;
                        case 3:
                            i22 = u4f.u(parcel, readInt14);
                            break;
                        case 4:
                            j3 = u4f.w(parcel, readInt14);
                            break;
                        case 5:
                            j4 = u4f.w(parcel, readInt14);
                            break;
                        case 6:
                            str18 = u4f.h(parcel, readInt14);
                            break;
                        case 7:
                            str19 = u4f.h(parcel, readInt14);
                            break;
                        case '\b':
                            i23 = u4f.u(parcel, readInt14);
                            break;
                        case '\t':
                            i19 = u4f.u(parcel, readInt14);
                            break;
                        default:
                            u4f.y(parcel, readInt14);
                            break;
                    }
                }
                u4f.m(parcel, z23);
                return new hk7(i20, i21, i22, j3, j4, str18, str19, i23, i19);
            case 14:
                int z24 = u4f.z(parcel);
                int i24 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 1) {
                        i2 = u4f.u(parcel, readInt15);
                    } else if (c11 == 2) {
                        account = (Account) u4f.g(parcel, readInt15, Account.CREATOR);
                    } else if (c11 == 3) {
                        i24 = u4f.u(parcel, readInt15);
                    } else if (c11 != 4) {
                        u4f.y(parcel, readInt15);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) u4f.g(parcel, readInt15, GoogleSignInAccount.CREATOR);
                    }
                }
                u4f.m(parcel, z24);
                return new red(i2, account, i24, googleSignInAccount2);
            case 15:
                int z25 = u4f.z(parcel);
                int i25 = 0;
                boolean z26 = false;
                boolean z27 = false;
                IBinder iBinder = null;
                su2 su2Var2 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 1) {
                        i25 = u4f.u(parcel, readInt16);
                    } else if (c12 == 2) {
                        iBinder = u4f.t(parcel, readInt16);
                    } else if (c12 == 3) {
                        su2Var2 = (su2) u4f.g(parcel, readInt16, su2.CREATOR);
                    } else if (c12 == 4) {
                        z26 = u4f.n(parcel, readInt16);
                    } else if (c12 != 5) {
                        u4f.y(parcel, readInt16);
                    } else {
                        z27 = u4f.n(parcel, readInt16);
                    }
                }
                u4f.m(parcel, z25);
                return new ted(i25, iBinder, su2Var2, z26, z27);
            case 16:
                int z28 = u4f.z(parcel);
                String str20 = "";
                String str21 = "";
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 4) {
                        str20 = u4f.h(parcel, readInt17);
                    } else if (c13 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) u4f.g(parcel, readInt17, GoogleSignInAccount.CREATOR);
                    } else if (c13 != '\b') {
                        u4f.y(parcel, readInt17);
                    } else {
                        str21 = u4f.h(parcel, readInt17);
                    }
                }
                u4f.m(parcel, z28);
                return new SignInAccount(str20, googleSignInAccount, str21);
            case 17:
                int z29 = u4f.z(parcel);
                boolean z30 = false;
                int i26 = 0;
                boolean z31 = false;
                fi0 fi0Var = null;
                ci0 ci0Var = null;
                String str22 = null;
                ei0 ei0Var = null;
                di0 di0Var = null;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 1:
                            fi0Var = (fi0) u4f.g(parcel, readInt18, fi0.CREATOR);
                            break;
                        case 2:
                            ci0Var = (ci0) u4f.g(parcel, readInt18, ci0.CREATOR);
                            break;
                        case 3:
                            str22 = u4f.h(parcel, readInt18);
                            break;
                        case 4:
                            z30 = u4f.n(parcel, readInt18);
                            break;
                        case 5:
                            i26 = u4f.u(parcel, readInt18);
                            break;
                        case 6:
                            ei0Var = (ei0) u4f.g(parcel, readInt18, ei0.CREATOR);
                            break;
                        case 7:
                            di0Var = (di0) u4f.g(parcel, readInt18, di0.CREATOR);
                            break;
                        case '\b':
                            z31 = u4f.n(parcel, readInt18);
                            break;
                        default:
                            u4f.y(parcel, readInt18);
                            break;
                    }
                }
                u4f.m(parcel, z29);
                return new gi0(fi0Var, ci0Var, str22, z30, i26, ei0Var, di0Var, z31);
            case 18:
                int z32 = u4f.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        u4f.y(parcel, readInt19);
                    } else {
                        pendingIntent = (PendingIntent) u4f.g(parcel, readInt19, PendingIntent.CREATOR);
                    }
                }
                u4f.m(parcel, z32);
                return new hi0(pendingIntent);
            case 19:
                int z33 = u4f.z(parcel);
                boolean z34 = false;
                boolean z35 = false;
                boolean z36 = false;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z33) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 1:
                            z34 = u4f.n(parcel, readInt20);
                            break;
                        case 2:
                            str23 = u4f.h(parcel, readInt20);
                            break;
                        case 3:
                            str24 = u4f.h(parcel, readInt20);
                            break;
                        case 4:
                            z35 = u4f.n(parcel, readInt20);
                            break;
                        case 5:
                            str25 = u4f.h(parcel, readInt20);
                            break;
                        case 6:
                            arrayList7 = u4f.j(parcel, readInt20);
                            break;
                        case 7:
                            z36 = u4f.n(parcel, readInt20);
                            break;
                        default:
                            u4f.y(parcel, readInt20);
                            break;
                    }
                }
                u4f.m(parcel, z33);
                return new ci0(z34, str23, str24, z35, str25, arrayList7, z36);
            case 20:
                int z37 = u4f.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt21 = parcel.readInt();
                    char c14 = (char) readInt21;
                    if (c14 == 1) {
                        z3 = u4f.n(parcel, readInt21);
                    } else if (c14 != 2) {
                        u4f.y(parcel, readInt21);
                    } else {
                        str2 = u4f.h(parcel, readInt21);
                    }
                }
                u4f.m(parcel, z37);
                return new di0(str2, z3);
            case 21:
                int z38 = u4f.z(parcel);
                String str26 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    char c15 = (char) readInt22;
                    if (c15 == 1) {
                        z2 = u4f.n(parcel, readInt22);
                    } else if (c15 == 2) {
                        bArr = u4f.b(parcel, readInt22);
                    } else if (c15 != 3) {
                        u4f.y(parcel, readInt22);
                    } else {
                        str26 = u4f.h(parcel, readInt22);
                    }
                }
                u4f.m(parcel, z38);
                return new ei0(z2, bArr, str26);
            case 22:
                int z39 = u4f.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        u4f.y(parcel, readInt23);
                    } else {
                        z = u4f.n(parcel, readInt23);
                    }
                }
                u4f.m(parcel, z39);
                return new fi0(z);
            case 23:
                int z40 = u4f.z(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    char c16 = (char) readInt24;
                    if (c16 == 2) {
                        str = u4f.h(parcel, readInt24);
                    } else if (c16 != 5) {
                        u4f.y(parcel, readInt24);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) u4f.g(parcel, readInt24, GoogleSignInOptions.CREATOR);
                    }
                }
                u4f.m(parcel, z40);
                return new SignInConfiguration(str, googleSignInOptions);
            case 24:
                int z41 = u4f.z(parcel);
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                Uri uri3 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                e39 e39Var = null;
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str27 = u4f.h(parcel, readInt25);
                            break;
                        case 2:
                            str28 = u4f.h(parcel, readInt25);
                            break;
                        case 3:
                            str29 = u4f.h(parcel, readInt25);
                            break;
                        case 4:
                            str30 = u4f.h(parcel, readInt25);
                            break;
                        case 5:
                            uri3 = (Uri) u4f.g(parcel, readInt25, Uri.CREATOR);
                            break;
                        case 6:
                            str31 = u4f.h(parcel, readInt25);
                            break;
                        case 7:
                            str32 = u4f.h(parcel, readInt25);
                            break;
                        case '\b':
                            str33 = u4f.h(parcel, readInt25);
                            break;
                        case '\t':
                            e39Var = (e39) u4f.g(parcel, readInt25, e39.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt25);
                            break;
                    }
                }
                u4f.m(parcel, z41);
                return new pqa(str27, str28, str29, str30, uri3, str31, str32, str33, e39Var);
            case 25:
                try {
                    return Transport.a(parcel.readString());
                } catch (abc e) {
                    knb.h(e);
                    return null;
                }
            case 26:
                try {
                    return bz.a(parcel.readString());
                } catch (az e2) {
                    knb.h(e2);
                    return null;
                }
            case 27:
                int z42 = u4f.z(parcel);
                long j5 = 0;
                long j6 = 0;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                ejc ejcVar = null;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    switch ((char) readInt26) {
                        case 2:
                            str34 = u4f.h(parcel, readInt26);
                            break;
                        case 3:
                            str35 = u4f.h(parcel, readInt26);
                            break;
                        case 4:
                            j5 = u4f.w(parcel, readInt26);
                            break;
                        case 5:
                            str36 = u4f.h(parcel, readInt26);
                            break;
                        case 6:
                            str37 = u4f.h(parcel, readInt26);
                            break;
                        case 7:
                            str38 = u4f.h(parcel, readInt26);
                            break;
                        case '\b':
                            str39 = u4f.h(parcel, readInt26);
                            break;
                        case '\t':
                            str40 = u4f.h(parcel, readInt26);
                            break;
                        case '\n':
                            str41 = u4f.h(parcel, readInt26);
                            break;
                        case 11:
                            j6 = u4f.w(parcel, readInt26);
                            break;
                        case '\f':
                            str42 = u4f.h(parcel, readInt26);
                            break;
                        case '\r':
                            ejcVar = (ejc) u4f.g(parcel, readInt26, ejc.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt26);
                            break;
                    }
                }
                u4f.m(parcel, z42);
                return new z9(str34, str35, j5, str36, str37, str38, str39, str40, str41, j6, str42, ejcVar);
            case 28:
                int z43 = u4f.z(parcel);
                boolean z44 = false;
                boolean z45 = false;
                String str43 = null;
                String str44 = null;
                IBinder iBinder2 = null;
                kt7 kt7Var = null;
                while (parcel.dataPosition() < z43) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            str43 = u4f.h(parcel, readInt27);
                            break;
                        case 3:
                            str44 = u4f.h(parcel, readInt27);
                            break;
                        case 4:
                            iBinder2 = u4f.t(parcel, readInt27);
                            break;
                        case 5:
                            kt7Var = (kt7) u4f.g(parcel, readInt27, kt7.CREATOR);
                            break;
                        case 6:
                            z44 = u4f.n(parcel, readInt27);
                            break;
                        case 7:
                            z45 = u4f.n(parcel, readInt27);
                            break;
                        default:
                            u4f.y(parcel, readInt27);
                            break;
                    }
                }
                u4f.m(parcel, z43);
                return new ke1(str43, str44, iBinder2, kt7Var, z44, z45);
            default:
                int z46 = u4f.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z46) {
                    int readInt28 = parcel.readInt();
                    char c17 = (char) readInt28;
                    if (c17 == 2) {
                        latLng = (LatLng) u4f.g(parcel, readInt28, LatLng.CREATOR);
                    } else if (c17 == 3) {
                        f = u4f.r(parcel, readInt28);
                    } else if (c17 == 4) {
                        f2 = u4f.r(parcel, readInt28);
                    } else if (c17 != 5) {
                        u4f.y(parcel, readInt28);
                    } else {
                        f3 = u4f.r(parcel, readInt28);
                    }
                }
                u4f.m(parcel, z46);
                return new CameraPosition(latLng, f, f2, f3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new gqb[i];
            case 1:
                return new bl7[i];
            case 2:
                return new icd[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new vcd[i];
            case 5:
                return new cl7[i];
            case 6:
                return new so[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new c4d[i];
            case 10:
                return new ced[i];
            case 11:
                return new eed[i];
            case 12:
                return new ked[i];
            case 13:
                return new hk7[i];
            case 14:
                return new red[i];
            case 15:
                return new ted[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new gi0[i];
            case 18:
                return new hi0[i];
            case 19:
                return new ci0[i];
            case 20:
                return new di0[i];
            case 21:
                return new ei0[i];
            case 22:
                return new fi0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new pqa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new bz[i];
            case 27:
                return new z9[i];
            case 28:
                return new ke1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
