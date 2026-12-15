// default package

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class n37 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ n37(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        jr5 jr5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new p37(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new q37(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                jr7 jr7Var = new jr7(parcel);
                jr7Var.a = parcel.readInt();
                return jr7Var;
            case 5:
                return new ParcelImpl(parcel);
            case 6:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.a = parcel.readInt();
                parcelableVolumeInfo.c = parcel.readInt();
                parcelableVolumeInfo.d = parcel.readInt();
                parcelableVolumeInfo.e = parcel.readInt();
                parcelableVolumeInfo.b = parcel.readInt();
                return parcelableVolumeInfo;
            case 7:
                int z2 = b9f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        b9f.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) b9f.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                b9f.m(parcel, z2);
                return new cf8(pendingIntent);
            case 8:
                int z3 = b9f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        b9f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) b9f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                b9f.m(parcel, z3);
                return new df8(pendingIntent2);
            case 9:
                return new jo8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new io8(parcel);
            case 12:
                return new tb9(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = b9f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    b9f.y(parcel, parcel.readInt());
                }
                b9f.m(parcel, z4);
                return new rh9();
            case 15:
                int z5 = b9f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    b9f.y(parcel, parcel.readInt());
                }
                b9f.m(parcel, z5);
                return new sh9();
            case 16:
                int z6 = b9f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    b9f.y(parcel, parcel.readInt());
                }
                b9f.m(parcel, z6);
                return new di9();
            case 17:
                int z7 = b9f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        b9f.y(parcel, readInt3);
                    } else {
                        bundle = b9f.a(parcel, readInt3);
                    }
                }
                b9f.m(parcel, z7);
                return new si9(bundle);
            case 18:
                en9 en9Var = new en9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = dn9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(jr5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof jr5)) {
                        ir5 ir5Var = new ir5();
                        ir5Var.a = readStrongBinder;
                        jr5Var = ir5Var;
                    } else {
                        jr5Var = (jr5) queryLocalInterface;
                    }
                }
                en9Var.a = jr5Var;
                return en9Var;
            case 19:
                int z8 = b9f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    b9f.y(parcel, parcel.readInt());
                }
                b9f.m(parcel, z8);
                return new lua();
            case 20:
                return new nmb(parcel);
            case 21:
                int z9 = b9f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        b9f.y(parcel, readInt4);
                    } else {
                        str3 = b9f.h(parcel, readInt4);
                    }
                }
                b9f.m(parcel, z9);
                return new efd(str3);
            case 22:
                int z10 = b9f.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = b9f.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = b9f.h(parcel, readInt5);
                    } else if (c != 3) {
                        b9f.y(parcel, readInt5);
                    } else {
                        i6 = b9f.u(parcel, readInt5);
                    }
                }
                b9f.m(parcel, z10);
                return new ifd(i, i6, str4);
            case 23:
                int z11 = b9f.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = b9f.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = b9f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        b9f.y(parcel, readInt6);
                    } else {
                        i7 = b9f.u(parcel, readInt6);
                    }
                }
                b9f.m(parcel, z11);
                return new wnc(i4, i7, str5);
            case 24:
                int z12 = b9f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        b9f.y(parcel, readInt7);
                    } else {
                        arrayList2 = b9f.l(parcel, readInt7, ifd.CREATOR);
                    }
                }
                b9f.m(parcel, z12);
                return new mfd(arrayList2);
            case 25:
                int z13 = b9f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        b9f.y(parcel, readInt8);
                    } else {
                        str2 = b9f.h(parcel, readInt8);
                    }
                }
                b9f.m(parcel, z13);
                return new qfd(str2);
            case 26:
                int z14 = b9f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        b9f.y(parcel, readInt9);
                    } else {
                        arrayList = b9f.e(parcel, readInt9);
                    }
                }
                b9f.m(parcel, z14);
                return new vfd(arrayList);
            case 27:
                int z15 = b9f.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = b9f.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = b9f.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        b9f.y(parcel, readInt10);
                    } else {
                        bundle2 = b9f.a(parcel, readInt10);
                    }
                }
                b9f.m(parcel, z15);
                return new x65(i3, i8, bundle2);
            case 28:
                int z16 = b9f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = b9f.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        b9f.y(parcel, readInt11);
                    } else {
                        str = b9f.h(parcel, readInt11);
                    }
                }
                b9f.m(parcel, z16);
                return new pl2(i2, str);
            default:
                int z17 = b9f.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = b9f.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        b9f.y(parcel, readInt12);
                    } else {
                        i9 = b9f.u(parcel, readInt12);
                    }
                }
                b9f.m(parcel, z17);
                return new hn7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new p37[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new q37[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new jr7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new cf8[i];
            case 8:
                return new df8[i];
            case 9:
                return new jo8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new io8[i];
            case 12:
                return new tb9[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new rh9[i];
            case 15:
                return new sh9[i];
            case 16:
                return new di9[i];
            case 17:
                return new si9[i];
            case 18:
                return new en9[i];
            case 19:
                return new lua[i];
            case 20:
                return new nmb[i];
            case 21:
                return new efd[i];
            case 22:
                return new ifd[i];
            case 23:
                return new wnc[i];
            case 24:
                return new mfd[i];
            case 25:
                return new qfd[i];
            case 26:
                return new vfd[i];
            case 27:
                return new x65[i];
            case 28:
                return new pl2[i];
            default:
                return new hn7[i];
        }
    }
}
