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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fkd implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ fkd(byte b) {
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
        kv2 kv2Var = null;
        nmd nmdVar = null;
        ArrayList arrayList2 = null;
        Uri uri = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        Intent intent = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                int z5 = tcf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = tcf.u(parcel, readInt);
                    } else if (c != 2) {
                        tcf.y(parcel, readInt);
                    } else {
                        arrayList = tcf.l(parcel, readInt, wn7.CREATOR);
                    }
                }
                tcf.m(parcel, z5);
                return new wwb(i, arrayList);
            case 1:
                int z6 = tcf.z(parcel);
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        tcf.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) tcf.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                tcf.m(parcel, z6);
                return new qo7(pendingIntent2);
            case 2:
                int z7 = tcf.z(parcel);
                int i8 = 0;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i7 = tcf.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i8 = tcf.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        tcf.y(parcel, readInt3);
                    } else {
                        intent = (Intent) tcf.g(parcel, readInt3, Intent.CREATOR);
                    }
                }
                tcf.m(parcel, z7);
                return new ekd(i7, i8, intent);
            case 3:
                int z8 = tcf.z(parcel);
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
                            str3 = tcf.h(parcel, readInt4);
                            break;
                        case 3:
                            str4 = tcf.h(parcel, readInt4);
                            break;
                        case 4:
                            str5 = tcf.h(parcel, readInt4);
                            break;
                        case 5:
                            str6 = tcf.h(parcel, readInt4);
                            break;
                        case 6:
                            uri2 = (Uri) tcf.g(parcel, readInt4, Uri.CREATOR);
                            break;
                        case 7:
                            str7 = tcf.h(parcel, readInt4);
                            break;
                        case '\b':
                            j = tcf.w(parcel, readInt4);
                            break;
                        case '\t':
                            str8 = tcf.h(parcel, readInt4);
                            break;
                        case '\n':
                            arrayList5 = tcf.l(parcel, readInt4, Scope.CREATOR);
                            break;
                        case 11:
                            str9 = tcf.h(parcel, readInt4);
                            break;
                        case '\f':
                            str10 = tcf.h(parcel, readInt4);
                            break;
                        default:
                            tcf.y(parcel, readInt4);
                            break;
                    }
                }
                tcf.m(parcel, z8);
                return new GoogleSignInAccount(str3, str4, str5, str6, uri2, str7, j, str8, arrayList5, str9, str10);
            case 4:
                int z9 = tcf.z(parcel);
                long j2 = 0;
                int i9 = 0;
                int i10 = 0;
                boolean z10 = false;
                String str11 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 1) {
                        i9 = tcf.u(parcel, readInt5);
                    } else if (c3 == 2) {
                        str11 = tcf.h(parcel, readInt5);
                    } else if (c3 == 3) {
                        j2 = tcf.w(parcel, readInt5);
                    } else if (c3 == 4) {
                        i10 = tcf.u(parcel, readInt5);
                    } else if (c3 != 5) {
                        tcf.y(parcel, readInt5);
                    } else {
                        z10 = tcf.n(parcel, readInt5);
                    }
                }
                tcf.m(parcel, z9);
                return new rkd(i9, i10, j2, str11, z10);
            case 5:
                int z11 = tcf.z(parcel);
                boolean z12 = false;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        i6 = tcf.u(parcel, readInt6);
                    } else if (c4 != 2) {
                        tcf.y(parcel, readInt6);
                    } else {
                        z12 = tcf.n(parcel, readInt6);
                    }
                }
                tcf.m(parcel, z11);
                return new ro7(i6, z12);
            case 6:
                int z13 = tcf.z(parcel);
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        arrayList4 = tcf.l(parcel, readInt7, vb4.CREATOR);
                    } else if (c5 == 2) {
                        z4 = tcf.n(parcel, readInt7);
                    } else if (c5 == 3) {
                        str12 = tcf.h(parcel, readInt7);
                    } else if (c5 != 4) {
                        tcf.y(parcel, readInt7);
                    } else {
                        str13 = tcf.h(parcel, readInt7);
                    }
                }
                tcf.m(parcel, z13);
                return new fp(arrayList4, z4, str12, str13);
            case 7:
                int z14 = tcf.z(parcel);
                int i11 = 0;
                int i12 = 0;
                String[] strArr = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 1) {
                        strArr = tcf.i(parcel, readInt8);
                    } else if (c6 == 2) {
                        cursorWindowArr = (CursorWindow[]) tcf.k(parcel, readInt8, CursorWindow.CREATOR);
                    } else if (c6 == 3) {
                        i12 = tcf.u(parcel, readInt8);
                    } else if (c6 == 4) {
                        bundle = tcf.a(parcel, readInt8);
                    } else if (c6 != 1000) {
                        tcf.y(parcel, readInt8);
                    } else {
                        i11 = tcf.u(parcel, readInt8);
                    }
                }
                tcf.m(parcel, z14);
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
                int z15 = tcf.z(parcel);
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
                            i16 = tcf.u(parcel, readInt9);
                            break;
                        case 2:
                            arrayList6 = tcf.l(parcel, readInt9, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) tcf.g(parcel, readInt9, Account.CREATOR);
                            break;
                        case 4:
                            z16 = tcf.n(parcel, readInt9);
                            break;
                        case 5:
                            z17 = tcf.n(parcel, readInt9);
                            break;
                        case 6:
                            z18 = tcf.n(parcel, readInt9);
                            break;
                        case 7:
                            str14 = tcf.h(parcel, readInt9);
                            break;
                        case '\b':
                            str15 = tcf.h(parcel, readInt9);
                            break;
                        case '\t':
                            arrayList3 = tcf.l(parcel, readInt9, k75.CREATOR);
                            break;
                        case '\n':
                            str16 = tcf.h(parcel, readInt9);
                            break;
                        default:
                            tcf.y(parcel, readInt9);
                            break;
                    }
                }
                tcf.m(parcel, z15);
                return new GoogleSignInOptions(i16, arrayList6, account2, z16, z17, z18, str14, str15, GoogleSignInOptions.d(arrayList3), str16);
            case 9:
                int z19 = tcf.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt10 = parcel.readInt();
                    char c7 = (char) readInt10;
                    if (c7 == 1) {
                        i5 = tcf.u(parcel, readInt10);
                    } else if (c7 == 2) {
                        uri = (Uri) tcf.g(parcel, readInt10, Uri.CREATOR);
                    } else if (c7 == 3) {
                        i17 = tcf.u(parcel, readInt10);
                    } else if (c7 != 4) {
                        tcf.y(parcel, readInt10);
                    } else {
                        i18 = tcf.u(parcel, readInt10);
                    }
                }
                tcf.m(parcel, z19);
                return new wbd(i5, uri, i17, i18);
            case 10:
                int z20 = tcf.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt11 = parcel.readInt();
                    char c8 = (char) readInt11;
                    if (c8 == 1) {
                        arrayList2 = tcf.j(parcel, readInt11);
                    } else if (c8 != 2) {
                        tcf.y(parcel, readInt11);
                    } else {
                        str17 = tcf.h(parcel, readInt11);
                    }
                }
                tcf.m(parcel, z20);
                return new yld(str17, arrayList2);
            case 11:
                int z21 = tcf.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 1) {
                        i4 = tcf.u(parcel, readInt12);
                    } else if (c9 != 2) {
                        tcf.y(parcel, readInt12);
                    } else {
                        nmdVar = (nmd) tcf.g(parcel, readInt12, nmd.CREATOR);
                    }
                }
                tcf.m(parcel, z21);
                return new amd(i4, nmdVar);
            case 12:
                int z22 = tcf.z(parcel);
                pmd pmdVar = null;
                while (parcel.dataPosition() < z22) {
                    int readInt13 = parcel.readInt();
                    char c10 = (char) readInt13;
                    if (c10 == 1) {
                        i3 = tcf.u(parcel, readInt13);
                    } else if (c10 == 2) {
                        kv2Var = (kv2) tcf.g(parcel, readInt13, kv2.CREATOR);
                    } else if (c10 != 3) {
                        tcf.y(parcel, readInt13);
                    } else {
                        pmdVar = (pmd) tcf.g(parcel, readInt13, pmd.CREATOR);
                    }
                }
                tcf.m(parcel, z22);
                return new gmd(i3, kv2Var, pmdVar);
            case 13:
                int z23 = tcf.z(parcel);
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
                            i20 = tcf.u(parcel, readInt14);
                            break;
                        case 2:
                            i21 = tcf.u(parcel, readInt14);
                            break;
                        case 3:
                            i22 = tcf.u(parcel, readInt14);
                            break;
                        case 4:
                            j3 = tcf.w(parcel, readInt14);
                            break;
                        case 5:
                            j4 = tcf.w(parcel, readInt14);
                            break;
                        case 6:
                            str18 = tcf.h(parcel, readInt14);
                            break;
                        case 7:
                            str19 = tcf.h(parcel, readInt14);
                            break;
                        case '\b':
                            i23 = tcf.u(parcel, readInt14);
                            break;
                        case '\t':
                            i19 = tcf.u(parcel, readInt14);
                            break;
                        default:
                            tcf.y(parcel, readInt14);
                            break;
                    }
                }
                tcf.m(parcel, z23);
                return new wn7(i20, i21, i22, j3, j4, str18, str19, i23, i19);
            case 14:
                int z24 = tcf.z(parcel);
                int i24 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 1) {
                        i2 = tcf.u(parcel, readInt15);
                    } else if (c11 == 2) {
                        account = (Account) tcf.g(parcel, readInt15, Account.CREATOR);
                    } else if (c11 == 3) {
                        i24 = tcf.u(parcel, readInt15);
                    } else if (c11 != 4) {
                        tcf.y(parcel, readInt15);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) tcf.g(parcel, readInt15, GoogleSignInAccount.CREATOR);
                    }
                }
                tcf.m(parcel, z24);
                return new nmd(i2, account, i24, googleSignInAccount2);
            case 15:
                int z25 = tcf.z(parcel);
                int i25 = 0;
                boolean z26 = false;
                boolean z27 = false;
                IBinder iBinder = null;
                kv2 kv2Var2 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 1) {
                        i25 = tcf.u(parcel, readInt16);
                    } else if (c12 == 2) {
                        iBinder = tcf.t(parcel, readInt16);
                    } else if (c12 == 3) {
                        kv2Var2 = (kv2) tcf.g(parcel, readInt16, kv2.CREATOR);
                    } else if (c12 == 4) {
                        z26 = tcf.n(parcel, readInt16);
                    } else if (c12 != 5) {
                        tcf.y(parcel, readInt16);
                    } else {
                        z27 = tcf.n(parcel, readInt16);
                    }
                }
                tcf.m(parcel, z25);
                return new pmd(i25, iBinder, kv2Var2, z26, z27);
            case 16:
                int z28 = tcf.z(parcel);
                String str20 = "";
                String str21 = "";
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 4) {
                        str20 = tcf.h(parcel, readInt17);
                    } else if (c13 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) tcf.g(parcel, readInt17, GoogleSignInAccount.CREATOR);
                    } else if (c13 != '\b') {
                        tcf.y(parcel, readInt17);
                    } else {
                        str21 = tcf.h(parcel, readInt17);
                    }
                }
                tcf.m(parcel, z28);
                return new SignInAccount(str20, googleSignInAccount, str21);
            case 17:
                int z29 = tcf.z(parcel);
                boolean z30 = false;
                int i26 = 0;
                boolean z31 = false;
                qi0 qi0Var = null;
                ni0 ni0Var = null;
                String str22 = null;
                pi0 pi0Var = null;
                oi0 oi0Var = null;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 1:
                            qi0Var = (qi0) tcf.g(parcel, readInt18, qi0.CREATOR);
                            break;
                        case 2:
                            ni0Var = (ni0) tcf.g(parcel, readInt18, ni0.CREATOR);
                            break;
                        case 3:
                            str22 = tcf.h(parcel, readInt18);
                            break;
                        case 4:
                            z30 = tcf.n(parcel, readInt18);
                            break;
                        case 5:
                            i26 = tcf.u(parcel, readInt18);
                            break;
                        case 6:
                            pi0Var = (pi0) tcf.g(parcel, readInt18, pi0.CREATOR);
                            break;
                        case 7:
                            oi0Var = (oi0) tcf.g(parcel, readInt18, oi0.CREATOR);
                            break;
                        case '\b':
                            z31 = tcf.n(parcel, readInt18);
                            break;
                        default:
                            tcf.y(parcel, readInt18);
                            break;
                    }
                }
                tcf.m(parcel, z29);
                return new ri0(qi0Var, ni0Var, str22, z30, i26, pi0Var, oi0Var, z31);
            case 18:
                int z32 = tcf.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        tcf.y(parcel, readInt19);
                    } else {
                        pendingIntent = (PendingIntent) tcf.g(parcel, readInt19, PendingIntent.CREATOR);
                    }
                }
                tcf.m(parcel, z32);
                return new si0(pendingIntent);
            case 19:
                int z33 = tcf.z(parcel);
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
                            z34 = tcf.n(parcel, readInt20);
                            break;
                        case 2:
                            str23 = tcf.h(parcel, readInt20);
                            break;
                        case 3:
                            str24 = tcf.h(parcel, readInt20);
                            break;
                        case 4:
                            z35 = tcf.n(parcel, readInt20);
                            break;
                        case 5:
                            str25 = tcf.h(parcel, readInt20);
                            break;
                        case 6:
                            arrayList7 = tcf.j(parcel, readInt20);
                            break;
                        case 7:
                            z36 = tcf.n(parcel, readInt20);
                            break;
                        default:
                            tcf.y(parcel, readInt20);
                            break;
                    }
                }
                tcf.m(parcel, z33);
                return new ni0(z34, str23, str24, z35, str25, arrayList7, z36);
            case 20:
                int z37 = tcf.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt21 = parcel.readInt();
                    char c14 = (char) readInt21;
                    if (c14 == 1) {
                        z3 = tcf.n(parcel, readInt21);
                    } else if (c14 != 2) {
                        tcf.y(parcel, readInt21);
                    } else {
                        str2 = tcf.h(parcel, readInt21);
                    }
                }
                tcf.m(parcel, z37);
                return new oi0(str2, z3);
            case 21:
                int z38 = tcf.z(parcel);
                String str26 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    char c15 = (char) readInt22;
                    if (c15 == 1) {
                        z2 = tcf.n(parcel, readInt22);
                    } else if (c15 == 2) {
                        bArr = tcf.b(parcel, readInt22);
                    } else if (c15 != 3) {
                        tcf.y(parcel, readInt22);
                    } else {
                        str26 = tcf.h(parcel, readInt22);
                    }
                }
                tcf.m(parcel, z38);
                return new pi0(z2, bArr, str26);
            case 22:
                int z39 = tcf.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        tcf.y(parcel, readInt23);
                    } else {
                        z = tcf.n(parcel, readInt23);
                    }
                }
                tcf.m(parcel, z39);
                return new qi0(z);
            case 23:
                int z40 = tcf.z(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    char c16 = (char) readInt24;
                    if (c16 == 2) {
                        str = tcf.h(parcel, readInt24);
                    } else if (c16 != 5) {
                        tcf.y(parcel, readInt24);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) tcf.g(parcel, readInt24, GoogleSignInOptions.CREATOR);
                    }
                }
                tcf.m(parcel, z40);
                return new SignInConfiguration(str, googleSignInOptions);
            case 24:
                int z41 = tcf.z(parcel);
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                Uri uri3 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                v89 v89Var = null;
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str27 = tcf.h(parcel, readInt25);
                            break;
                        case 2:
                            str28 = tcf.h(parcel, readInt25);
                            break;
                        case 3:
                            str29 = tcf.h(parcel, readInt25);
                            break;
                        case 4:
                            str30 = tcf.h(parcel, readInt25);
                            break;
                        case 5:
                            uri3 = (Uri) tcf.g(parcel, readInt25, Uri.CREATOR);
                            break;
                        case 6:
                            str31 = tcf.h(parcel, readInt25);
                            break;
                        case 7:
                            str32 = tcf.h(parcel, readInt25);
                            break;
                        case '\b':
                            str33 = tcf.h(parcel, readInt25);
                            break;
                        case '\t':
                            v89Var = (v89) tcf.g(parcel, readInt25, v89.CREATOR);
                            break;
                        default:
                            tcf.y(parcel, readInt25);
                            break;
                    }
                }
                tcf.m(parcel, z41);
                return new dwa(str27, str28, str29, str30, uri3, str31, str32, str33, v89Var);
            case 25:
                try {
                    return Transport.a(parcel.readString());
                } catch (bic e) {
                    cub.c(e);
                    return null;
                }
            case 26:
                try {
                    return lz.a(parcel.readString());
                } catch (kz e2) {
                    cub.c(e2);
                    return null;
                }
            case 27:
                int z42 = tcf.z(parcel);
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
                qqc qqcVar = null;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    switch ((char) readInt26) {
                        case 2:
                            str34 = tcf.h(parcel, readInt26);
                            break;
                        case 3:
                            str35 = tcf.h(parcel, readInt26);
                            break;
                        case 4:
                            j5 = tcf.w(parcel, readInt26);
                            break;
                        case 5:
                            str36 = tcf.h(parcel, readInt26);
                            break;
                        case 6:
                            str37 = tcf.h(parcel, readInt26);
                            break;
                        case 7:
                            str38 = tcf.h(parcel, readInt26);
                            break;
                        case '\b':
                            str39 = tcf.h(parcel, readInt26);
                            break;
                        case '\t':
                            str40 = tcf.h(parcel, readInt26);
                            break;
                        case '\n':
                            str41 = tcf.h(parcel, readInt26);
                            break;
                        case 11:
                            j6 = tcf.w(parcel, readInt26);
                            break;
                        case '\f':
                            str42 = tcf.h(parcel, readInt26);
                            break;
                        case '\r':
                            qqcVar = (qqc) tcf.g(parcel, readInt26, qqc.CREATOR);
                            break;
                        default:
                            tcf.y(parcel, readInt26);
                            break;
                    }
                }
                tcf.m(parcel, z42);
                return new ca(str34, str35, j5, str36, str37, str38, str39, str40, str41, j6, str42, qqcVar);
            case 28:
                int z43 = tcf.z(parcel);
                boolean z44 = false;
                boolean z45 = false;
                String str43 = null;
                String str44 = null;
                IBinder iBinder2 = null;
                dy7 dy7Var = null;
                while (parcel.dataPosition() < z43) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            str43 = tcf.h(parcel, readInt27);
                            break;
                        case 3:
                            str44 = tcf.h(parcel, readInt27);
                            break;
                        case 4:
                            iBinder2 = tcf.t(parcel, readInt27);
                            break;
                        case 5:
                            dy7Var = (dy7) tcf.g(parcel, readInt27, dy7.CREATOR);
                            break;
                        case 6:
                            z44 = tcf.n(parcel, readInt27);
                            break;
                        case 7:
                            z45 = tcf.n(parcel, readInt27);
                            break;
                        default:
                            tcf.y(parcel, readInt27);
                            break;
                    }
                }
                tcf.m(parcel, z43);
                return new te1(str43, str44, iBinder2, dy7Var, z44, z45);
            default:
                int z46 = tcf.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z46) {
                    int readInt28 = parcel.readInt();
                    char c17 = (char) readInt28;
                    if (c17 == 2) {
                        latLng = (LatLng) tcf.g(parcel, readInt28, LatLng.CREATOR);
                    } else if (c17 == 3) {
                        f = tcf.r(parcel, readInt28);
                    } else if (c17 == 4) {
                        f2 = tcf.r(parcel, readInt28);
                    } else if (c17 != 5) {
                        tcf.y(parcel, readInt28);
                    } else {
                        f3 = tcf.r(parcel, readInt28);
                    }
                }
                tcf.m(parcel, z46);
                return new CameraPosition(latLng, f, f2, f3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new wwb[i];
            case 1:
                return new qo7[i];
            case 2:
                return new ekd[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new rkd[i];
            case 5:
                return new ro7[i];
            case 6:
                return new fp[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
            case 9:
                return new wbd[i];
            case 10:
                return new yld[i];
            case 11:
                return new amd[i];
            case 12:
                return new gmd[i];
            case 13:
                return new wn7[i];
            case 14:
                return new nmd[i];
            case 15:
                return new pmd[i];
            case 16:
                return new SignInAccount[i];
            case 17:
                return new ri0[i];
            case 18:
                return new si0[i];
            case 19:
                return new ni0[i];
            case 20:
                return new oi0[i];
            case 21:
                return new pi0[i];
            case 22:
                return new qi0[i];
            case 23:
                return new SignInConfiguration[i];
            case 24:
                return new dwa[i];
            case 25:
                return new Transport[i];
            case 26:
                return new lz[i];
            case 27:
                return new ca[i];
            case 28:
                return new te1[i];
            default:
                return new CameraPosition[i];
        }
    }
}
