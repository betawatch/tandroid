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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class jz6 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ jz6(byte b) {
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
        wm5 wm5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new lz6(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new mz6(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                en7 en7Var = new en7(parcel);
                en7Var.a = parcel.readInt();
                return en7Var;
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
                int z2 = k1f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        k1f.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) k1f.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                k1f.m(parcel, z2);
                return new y88(pendingIntent);
            case 8:
                int z3 = k1f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        k1f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) k1f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                k1f.m(parcel, z3);
                return new z88(pendingIntent2);
            case 9:
                return new di8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new ci8(parcel);
            case 12:
                return new j59(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = k1f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z4);
                return new nb9();
            case 15:
                int z5 = k1f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z5);
                return new ob9();
            case 16:
                int z6 = k1f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z6);
                return new zb9();
            case 17:
                int z7 = k1f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        k1f.y(parcel, readInt3);
                    } else {
                        bundle = k1f.a(parcel, readInt3);
                    }
                }
                k1f.m(parcel, z7);
                return new oc9(bundle);
            case 18:
                gh9 gh9Var = new gh9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = fh9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(wm5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof wm5)) {
                        vm5 vm5Var = new vm5();
                        vm5Var.a = readStrongBinder;
                        wm5Var = vm5Var;
                    } else {
                        wm5Var = (wm5) queryLocalInterface;
                    }
                }
                gh9Var.a = wm5Var;
                return gh9Var;
            case 19:
                int z8 = k1f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    k1f.y(parcel, parcel.readInt());
                }
                k1f.m(parcel, z8);
                return new yna();
            case 20:
                return new sfb(parcel);
            case 21:
                int z9 = k1f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        k1f.y(parcel, readInt4);
                    } else {
                        str3 = k1f.h(parcel, readInt4);
                    }
                }
                k1f.m(parcel, z9);
                return new x7d(str3);
            case 22:
                int z10 = k1f.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = k1f.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = k1f.h(parcel, readInt5);
                    } else if (c != 3) {
                        k1f.y(parcel, readInt5);
                    } else {
                        i6 = k1f.u(parcel, readInt5);
                    }
                }
                k1f.m(parcel, z10);
                return new b8d(i, i6, str4);
            case 23:
                int z11 = k1f.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = k1f.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = k1f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        k1f.y(parcel, readInt6);
                    } else {
                        i7 = k1f.u(parcel, readInt6);
                    }
                }
                k1f.m(parcel, z11);
                return new xgc(i4, i7, str5);
            case 24:
                int z12 = k1f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        k1f.y(parcel, readInt7);
                    } else {
                        arrayList2 = k1f.l(parcel, readInt7, b8d.CREATOR);
                    }
                }
                k1f.m(parcel, z12);
                return new f8d(arrayList2);
            case 25:
                int z13 = k1f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        k1f.y(parcel, readInt8);
                    } else {
                        str2 = k1f.h(parcel, readInt8);
                    }
                }
                k1f.m(parcel, z13);
                return new j8d(str2);
            case 26:
                int z14 = k1f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        k1f.y(parcel, readInt9);
                    } else {
                        arrayList = k1f.e(parcel, readInt9);
                    }
                }
                k1f.m(parcel, z14);
                return new o8d(arrayList);
            case 27:
                int z15 = k1f.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = k1f.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = k1f.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        k1f.y(parcel, readInt10);
                    } else {
                        bundle2 = k1f.a(parcel, readInt10);
                    }
                }
                k1f.m(parcel, z15);
                return new w25(i3, i8, bundle2);
            case 28:
                int z16 = k1f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = k1f.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        k1f.y(parcel, readInt11);
                    } else {
                        str = k1f.h(parcel, readInt11);
                    }
                }
                k1f.m(parcel, z16);
                return new mk2(i2, str);
            default:
                int z17 = k1f.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = k1f.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        k1f.y(parcel, readInt12);
                    } else {
                        i9 = k1f.u(parcel, readInt12);
                    }
                }
                k1f.m(parcel, z17);
                return new zi7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new lz6[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new mz6[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new en7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new y88[i];
            case 8:
                return new z88[i];
            case 9:
                return new di8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new ci8[i];
            case 12:
                return new j59[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new nb9[i];
            case 15:
                return new ob9[i];
            case 16:
                return new zb9[i];
            case 17:
                return new oc9[i];
            case 18:
                return new gh9[i];
            case 19:
                return new yna[i];
            case 20:
                return new sfb[i];
            case 21:
                return new x7d[i];
            case 22:
                return new b8d[i];
            case 23:
                return new xgc[i];
            case 24:
                return new f8d[i];
            case 25:
                return new j8d[i];
            case 26:
                return new o8d[i];
            case 27:
                return new w25[i];
            case 28:
                return new mk2[i];
            default:
                return new zi7[i];
        }
    }
}
