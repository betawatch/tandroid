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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class l3g implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ l3g(byte b) {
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
        vu2 vu2Var = null;
        v5g v5gVar = null;
        ArrayList arrayList2 = null;
        Uri uri = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        Intent intent = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                int z5 = uwh.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = uwh.u(parcel, readInt);
                    } else if (c != 2) {
                        uwh.y(parcel, readInt);
                    } else {
                        arrayList = uwh.l(parcel, readInt, qm7.CREATOR);
                    }
                }
                uwh.m(parcel, z5);
                return new hfe(i, arrayList);
            case 1:
                int z6 = uwh.z(parcel);
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        uwh.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) uwh.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                uwh.m(parcel, z6);
                return new kn7(pendingIntent2);
            case 2:
                int z7 = uwh.z(parcel);
                int i8 = 0;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i7 = uwh.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i8 = uwh.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        uwh.y(parcel, readInt3);
                    } else {
                        intent = (Intent) uwh.g(parcel, readInt3, Intent.CREATOR);
                    }
                }
                uwh.m(parcel, z7);
                return new k3g(i7, i8, intent);
            case 3:
                int z8 = uwh.z(parcel);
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
                            str3 = uwh.h(parcel, readInt4);
                            break;
                        case 3:
                            str4 = uwh.h(parcel, readInt4);
                            break;
                        case 4:
                            str5 = uwh.h(parcel, readInt4);
                            break;
                        case 5:
                            str6 = uwh.h(parcel, readInt4);
                            break;
                        case 6:
                            uri2 = (Uri) uwh.g(parcel, readInt4, Uri.CREATOR);
                            break;
                        case 7:
                            str7 = uwh.h(parcel, readInt4);
                            break;
                        case '\b':
                            j = uwh.w(parcel, readInt4);
                            break;
                        case '\t':
                            str8 = uwh.h(parcel, readInt4);
                            break;
                        case '\n':
                            arrayList5 = uwh.l(parcel, readInt4, Scope.CREATOR);
                            break;
                        case 11:
                            str9 = uwh.h(parcel, readInt4);
                            break;
                        case '\f':
                            str10 = uwh.h(parcel, readInt4);
                            break;
                        default:
                            uwh.y(parcel, readInt4);
                            break;
                    }
                }
                uwh.m(parcel, z8);
                return new GoogleSignInAccount(str3, str4, str5, str6, uri2, str7, j, str8, arrayList5, str9, str10);
            case 4:
                int z9 = uwh.z(parcel);
                long j2 = 0;
                int i9 = 0;
                int i10 = 0;
                boolean z10 = false;
                String str11 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 1) {
                        i9 = uwh.u(parcel, readInt5);
                    } else if (c3 == 2) {
                        str11 = uwh.h(parcel, readInt5);
                    } else if (c3 == 3) {
                        j2 = uwh.w(parcel, readInt5);
                    } else if (c3 == 4) {
                        i10 = uwh.u(parcel, readInt5);
                    } else if (c3 != 5) {
                        uwh.y(parcel, readInt5);
                    } else {
                        z10 = uwh.n(parcel, readInt5);
                    }
                }
                uwh.m(parcel, z9);
                return new x3g(i9, i10, j2, str11, z10);
            case 5:
                int z11 = uwh.z(parcel);
                boolean z12 = false;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        i6 = uwh.u(parcel, readInt6);
                    } else if (c4 != 2) {
                        uwh.y(parcel, readInt6);
                    } else {
                        z12 = uwh.n(parcel, readInt6);
                    }
                }
                uwh.m(parcel, z11);
                return new ln7(i6, z12);
            case 6:
                int z13 = uwh.z(parcel);
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        arrayList4 = uwh.l(parcel, readInt7, sc4.CREATOR);
                    } else if (c5 == 2) {
                        z4 = uwh.n(parcel, readInt7);
                    } else if (c5 == 3) {
                        str12 = uwh.h(parcel, readInt7);
                    } else if (c5 != 4) {
                        uwh.y(parcel, readInt7);
                    } else {
                        str13 = uwh.h(parcel, readInt7);
                    }
                }
                uwh.m(parcel, z13);
                return new rp(arrayList4, z4, str12, str13);
            case 7:
                int z14 = uwh.z(parcel);
                int i11 = 0;
                int i12 = 0;
                String[] strArr = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 1) {
                        strArr = uwh.i(parcel, readInt8);
                    } else if (c6 == 2) {
                        cursorWindowArr = (CursorWindow[]) uwh.k(parcel, readInt8, CursorWindow.CREATOR);
                    } else if (c6 == 3) {
                        i12 = uwh.u(parcel, readInt8);
                    } else if (c6 == 4) {
                        bundle = uwh.a(parcel, readInt8);
                    } else if (c6 != 1000) {
                        uwh.y(parcel, readInt8);
                    } else {
                        i11 = uwh.u(parcel, readInt8);
                    }
                }
                uwh.m(parcel, z14);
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
                int z15 = uwh.z(parcel);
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
                            i16 = uwh.u(parcel, readInt9);
                            break;
                        case 2:
                            arrayList6 = uwh.l(parcel, readInt9, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) uwh.g(parcel, readInt9, Account.CREATOR);
                            break;
                        case 4:
                            z16 = uwh.n(parcel, readInt9);
                            break;
                        case 5:
                            z17 = uwh.n(parcel, readInt9);
                            break;
                        case 6:
                            z18 = uwh.n(parcel, readInt9);
                            break;
                        case 7:
                            str14 = uwh.h(parcel, readInt9);
                            break;
                        case '\b':
                            str15 = uwh.h(parcel, readInt9);
                            break;
                        case '\t':
                            arrayList3 = uwh.l(parcel, readInt9, q85.CREATOR);
                            break;
                        case '\n':
                            str16 = uwh.h(parcel, readInt9);
                            break;
                        default:
                            uwh.y(parcel, readInt9);
                            break;
                    }
                }
                uwh.m(parcel, z15);
                return new GoogleSignInOptions(i16, arrayList6, account2, z16, z17, z18, str14, str15, GoogleSignInOptions.d(arrayList3), str16);
            case 9:
                int z19 = uwh.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt10 = parcel.readInt();
                    char c7 = (char) readInt10;
                    if (c7 == 1) {
                        i5 = uwh.u(parcel, readInt10);
                    } else if (c7 == 2) {
                        uri = (Uri) uwh.g(parcel, readInt10, Uri.CREATOR);
                    } else if (c7 == 3) {
                        i17 = uwh.u(parcel, readInt10);
                    } else if (c7 != 4) {
                        uwh.y(parcel, readInt10);
                    } else {
                        i18 = uwh.u(parcel, readInt10);
                    }
                }
                uwh.m(parcel, z19);
                return new avf(i5, uri, i17, i18);
            case 10:
                int z20 = uwh.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt11 = parcel.readInt();
                    char c8 = (char) readInt11;
                    if (c8 == 1) {
                        arrayList2 = uwh.j(parcel, readInt11);
                    } else if (c8 != 2) {
                        uwh.y(parcel, readInt11);
                    } else {
                        str17 = uwh.h(parcel, readInt11);
                    }
                }
                uwh.m(parcel, z20);
                return new e5g(str17, arrayList2);
            case 11:
                int z21 = uwh.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 1) {
                        i4 = uwh.u(parcel, readInt12);
                    } else if (c9 != 2) {
                        uwh.y(parcel, readInt12);
                    } else {
                        v5gVar = (v5g) uwh.g(parcel, readInt12, v5g.CREATOR);
                    }
                }
                uwh.m(parcel, z21);
                return new g5g(i4, v5gVar);
            case 12:
                int z22 = uwh.z(parcel);
                x5g x5gVar = null;
                while (parcel.dataPosition() < z22) {
                    int readInt13 = parcel.readInt();
                    char c10 = (char) readInt13;
                    if (c10 == 1) {
                        i3 = uwh.u(parcel, readInt13);
                    } else if (c10 == 2) {
                        vu2Var = (vu2) uwh.g(parcel, readInt13, vu2.CREATOR);
                    } else if (c10 != 3) {
                        uwh.y(parcel, readInt13);
                    } else {
                        x5gVar = (x5g) uwh.g(parcel, readInt13, x5g.CREATOR);
                    }
                }
                uwh.m(parcel, z22);
                return new m5g(i3, vu2Var, x5gVar);
            case 13:
                int z23 = uwh.z(parcel);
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
                            i20 = uwh.u(parcel, readInt14);
                            break;
                        case 2:
                            i21 = uwh.u(parcel, readInt14);
                            break;
                        case 3:
                            i22 = uwh.u(parcel, readInt14);
                            break;
                        case 4:
                            j3 = uwh.w(parcel, readInt14);
                            break;
                        case 5:
                            j4 = uwh.w(parcel, readInt14);
                            break;
                        case 6:
                            str18 = uwh.h(parcel, readInt14);
                            break;
                        case 7:
                            str19 = uwh.h(parcel, readInt14);
                            break;
                        case '\b':
                            i23 = uwh.u(parcel, readInt14);
                            break;
                        case '\t':
                            i19 = uwh.u(parcel, readInt14);
                            break;
                        default:
                            uwh.y(parcel, readInt14);
                            break;
                    }
                }
                uwh.m(parcel, z23);
                return new qm7(i20, i21, i22, j3, j4, str18, str19, i23, i19);
            case 14:
                int z24 = uwh.z(parcel);
                int i24 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 1) {
                        i2 = uwh.u(parcel, readInt15);
                    } else if (c11 == 2) {
                        account = (Account) uwh.g(parcel, readInt15, Account.CREATOR);
                    } else if (c11 == 3) {
                        i24 = uwh.u(parcel, readInt15);
                    } else if (c11 != 4) {
                        uwh.y(parcel, readInt15);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) uwh.g(parcel, readInt15, GoogleSignInAccount.CREATOR);
                    }
                }
                uwh.m(parcel, z24);
                return new v5g(i2, account, i24, googleSignInAccount2);
            case 15:
                int z25 = uwh.z(parcel);
                int i25 = 0;
                boolean z26 = false;
                boolean z27 = false;
                IBinder iBinder = null;
                vu2 vu2Var2 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 1) {
                        i25 = uwh.u(parcel, readInt16);
                    } else if (c12 == 2) {
                        iBinder = uwh.t(parcel, readInt16);
                    } else if (c12 == 3) {
                        vu2Var2 = (vu2) uwh.g(parcel, readInt16, vu2.CREATOR);
                    } else if (c12 == 4) {
                        z26 = uwh.n(parcel, readInt16);
                    } else if (c12 != 5) {
                        uwh.y(parcel, readInt16);
                    } else {
                        z27 = uwh.n(parcel, readInt16);
                    }
                }
                uwh.m(parcel, z25);
                return new x5g(i25, iBinder, vu2Var2, z26, z27);
            case 16:
                int z28 = uwh.z(parcel);
                String str20 = "";
                String str21 = "";
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 4) {
                        str20 = uwh.h(parcel, readInt17);
                    } else if (c13 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) uwh.g(parcel, readInt17, GoogleSignInAccount.CREATOR);
                    } else if (c13 != '\b') {
                        uwh.y(parcel, readInt17);
                    } else {
                        str21 = uwh.h(parcel, readInt17);
                    }
                }
                uwh.m(parcel, z28);
                return new SignInAccount(str20, googleSignInAccount, str21);
            case 17:
                int z29 = uwh.z(parcel);
                boolean z30 = false;
                int i26 = 0;
                boolean z31 = false;
                gj0 gj0Var = null;
                dj0 dj0Var = null;
                String str22 = null;
                fj0 fj0Var = null;
                ej0 ej0Var = null;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 1:
                            gj0Var = (gj0) uwh.g(parcel, readInt18, gj0.CREATOR);
                            break;
                        case 2:
                            dj0Var = (dj0) uwh.g(parcel, readInt18, dj0.CREATOR);
                            break;
                        case 3:
                            str22 = uwh.h(parcel, readInt18);
                            break;
                        case 4:
                            z30 = uwh.n(parcel, readInt18);
                            break;
                        case 5:
                            i26 = uwh.u(parcel, readInt18);
                            break;
                        case 6:
                            fj0Var = (fj0) uwh.g(parcel, readInt18, fj0.CREATOR);
                            break;
                        case 7:
                            ej0Var = (ej0) uwh.g(parcel, readInt18, ej0.CREATOR);
                            break;
                        case '\b':
                            z31 = uwh.n(parcel, readInt18);
                            break;
                        default:
                            uwh.y(parcel, readInt18);
                            break;
                    }
                }
                uwh.m(parcel, z29);
                return new hj0(gj0Var, dj0Var, str22, z30, i26, fj0Var, ej0Var, z31);
            case 18:
                int z32 = uwh.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        uwh.y(parcel, readInt19);
                    } else {
                        pendingIntent = (PendingIntent) uwh.g(parcel, readInt19, PendingIntent.CREATOR);
                    }
                }
                uwh.m(parcel, z32);
                return new ij0(pendingIntent);
            case 19:
                int z33 = uwh.z(parcel);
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
                            z34 = uwh.n(parcel, readInt20);
                            break;
                        case 2:
                            str23 = uwh.h(parcel, readInt20);
                            break;
                        case 3:
                            str24 = uwh.h(parcel, readInt20);
                            break;
                        case 4:
                            z35 = uwh.n(parcel, readInt20);
                            break;
                        case 5:
                            str25 = uwh.h(parcel, readInt20);
                            break;
                        case 6:
                            arrayList7 = uwh.j(parcel, readInt20);
                            break;
                        case 7:
                            z36 = uwh.n(parcel, readInt20);
                            break;
                        default:
                            uwh.y(parcel, readInt20);
                            break;
                    }
                }
                uwh.m(parcel, z33);
                return new dj0(z34, str23, str24, z35, str25, arrayList7, z36);
            case 20:
                int z37 = uwh.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt21 = parcel.readInt();
                    char c14 = (char) readInt21;
                    if (c14 == 1) {
                        z3 = uwh.n(parcel, readInt21);
                    } else if (c14 != 2) {
                        uwh.y(parcel, readInt21);
                    } else {
                        str2 = uwh.h(parcel, readInt21);
                    }
                }
                uwh.m(parcel, z37);
                return new ej0(str2, z3);
            case 21:
                int z38 = uwh.z(parcel);
                String str26 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    char c15 = (char) readInt22;
                    if (c15 == 1) {
                        z2 = uwh.n(parcel, readInt22);
                    } else if (c15 == 2) {
                        bArr = uwh.b(parcel, readInt22);
                    } else if (c15 != 3) {
                        uwh.y(parcel, readInt22);
                    } else {
                        str26 = uwh.h(parcel, readInt22);
                    }
                }
                uwh.m(parcel, z38);
                return new fj0(z2, bArr, str26);
            case 22:
                int z39 = uwh.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        uwh.y(parcel, readInt23);
                    } else {
                        z = uwh.n(parcel, readInt23);
                    }
                }
                uwh.m(parcel, z39);
                return new gj0(z);
            case 23:
                int z40 = uwh.z(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    char c16 = (char) readInt24;
                    if (c16 == 2) {
                        str = uwh.h(parcel, readInt24);
                    } else if (c16 != 5) {
                        uwh.y(parcel, readInt24);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) uwh.g(parcel, readInt24, GoogleSignInOptions.CREATOR);
                    }
                }
                uwh.m(parcel, z40);
                return new SignInConfiguration(str, googleSignInOptions);
            case 24:
                int z41 = uwh.z(parcel);
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                Uri uri3 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                i69 i69Var = null;
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str27 = uwh.h(parcel, readInt25);
                            break;
                        case 2:
                            str28 = uwh.h(parcel, readInt25);
                            break;
                        case 3:
                            str29 = uwh.h(parcel, readInt25);
                            break;
                        case 4:
                            str30 = uwh.h(parcel, readInt25);
                            break;
                        case 5:
                            uri3 = (Uri) uwh.g(parcel, readInt25, Uri.CREATOR);
                            break;
                        case 6:
                            str31 = uwh.h(parcel, readInt25);
                            break;
                        case 7:
                            str32 = uwh.h(parcel, readInt25);
                            break;
                        case '\b':
                            str33 = uwh.h(parcel, readInt25);
                            break;
                        case '\t':
                            i69Var = (i69) uwh.g(parcel, readInt25, i69.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt25);
                            break;
                    }
                }
                uwh.m(parcel, z41);
                return new osa(str27, str28, str29, str30, uri3, str31, str32, str33, i69Var);
            case 25:
                try {
                    return Transport.a(parcel.readString());
                } catch (j0f e) {
                    wte.l(e);
                    return null;
                }
            case 26:
                try {
                    return b00.a(parcel.readString());
                } catch (a00 e2) {
                    wte.l(e2);
                    return null;
                }
            case 27:
                int z42 = uwh.z(parcel);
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
                r8f r8fVar = null;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    switch ((char) readInt26) {
                        case 2:
                            str34 = uwh.h(parcel, readInt26);
                            break;
                        case 3:
                            str35 = uwh.h(parcel, readInt26);
                            break;
                        case 4:
                            j5 = uwh.w(parcel, readInt26);
                            break;
                        case 5:
                            str36 = uwh.h(parcel, readInt26);
                            break;
                        case 6:
                            str37 = uwh.h(parcel, readInt26);
                            break;
                        case 7:
                            str38 = uwh.h(parcel, readInt26);
                            break;
                        case '\b':
                            str39 = uwh.h(parcel, readInt26);
                            break;
                        case '\t':
                            str40 = uwh.h(parcel, readInt26);
                            break;
                        case '\n':
                            str41 = uwh.h(parcel, readInt26);
                            break;
                        case 11:
                            j6 = uwh.w(parcel, readInt26);
                            break;
                        case '\f':
                            str42 = uwh.h(parcel, readInt26);
                            break;
                        case '\r':
                            r8fVar = (r8f) uwh.g(parcel, readInt26, r8f.CREATOR);
                            break;
                        default:
                            uwh.y(parcel, readInt26);
                            break;
                    }
                }
                uwh.m(parcel, z42);
                return new aa(str34, str35, j5, str36, str37, str38, str39, str40, str41, j6, str42, r8fVar);
            case 28:
                int z43 = uwh.z(parcel);
                boolean z44 = false;
                boolean z45 = false;
                String str43 = null;
                String str44 = null;
                IBinder iBinder2 = null;
                ex7 ex7Var = null;
                while (parcel.dataPosition() < z43) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            str43 = uwh.h(parcel, readInt27);
                            break;
                        case 3:
                            str44 = uwh.h(parcel, readInt27);
                            break;
                        case 4:
                            iBinder2 = uwh.t(parcel, readInt27);
                            break;
                        case 5:
                            ex7Var = (ex7) uwh.g(parcel, readInt27, ex7.CREATOR);
                            break;
                        case 6:
                            z44 = uwh.n(parcel, readInt27);
                            break;
                        case 7:
                            z45 = uwh.n(parcel, readInt27);
                            break;
                        default:
                            uwh.y(parcel, readInt27);
                            break;
                    }
                }
                uwh.m(parcel, z43);
                return new ze1(str43, str44, iBinder2, ex7Var, z44, z45);
            default:
                int z46 = uwh.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z46) {
                    int readInt28 = parcel.readInt();
                    char c17 = (char) readInt28;
                    if (c17 == 2) {
                        latLng = (LatLng) uwh.g(parcel, readInt28, LatLng.CREATOR);
                    } else if (c17 == 3) {
                        f = uwh.r(parcel, readInt28);
                    } else if (c17 == 4) {
                        f2 = uwh.r(parcel, readInt28);
                    } else if (c17 != 5) {
                        uwh.y(parcel, readInt28);
                    } else {
                        f3 = uwh.r(parcel, readInt28);
                    }
                }
                uwh.m(parcel, z46);
                return new CameraPosition(latLng, f, f2, f3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new hfe[i];
            case 1:
                return new kn7[i];
            case 2:
                return new k3g[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new x3g[i];
            case 5:
                return new ln7[i];
            case 6:
                return new rp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new avf[i];
            case 10:
                return new e5g[i];
            case 11:
                return new g5g[i];
            case 12:
                return new m5g[i];
            case 13:
                return new qm7[i];
            case 14:
                return new v5g[i];
            case 15:
                return new x5g[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new hj0[i];
            case 18:
                return new ij0[i];
            case 19:
                return new dj0[i];
            case 20:
                return new ej0[i];
            case 21:
                return new fj0[i];
            case 22:
                return new gj0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new osa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new b00[i];
            case 27:
                return new aa[i];
            case 28:
                return new ze1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
