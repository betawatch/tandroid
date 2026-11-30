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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qy6 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ qy6(byte b) {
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
        bm5 bm5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new sy6(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new ty6(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                jm7 jm7Var = new jm7(parcel);
                jm7Var.a = parcel.readInt();
                return jm7Var;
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
                int z2 = y0f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        y0f.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) y0f.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                y0f.m(parcel, z2);
                return new n88(pendingIntent);
            case 8:
                int z3 = y0f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        y0f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) y0f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                y0f.m(parcel, z3);
                return new o88(pendingIntent2);
            case 9:
                return new uh8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new th8(parcel);
            case 12:
                return new c59(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = y0f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    y0f.y(parcel, parcel.readInt());
                }
                y0f.m(parcel, z4);
                return new db9();
            case 15:
                int z5 = y0f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    y0f.y(parcel, parcel.readInt());
                }
                y0f.m(parcel, z5);
                return new eb9();
            case 16:
                int z6 = y0f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    y0f.y(parcel, parcel.readInt());
                }
                y0f.m(parcel, z6);
                return new pb9();
            case 17:
                int z7 = y0f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        y0f.y(parcel, readInt3);
                    } else {
                        bundle = y0f.a(parcel, readInt3);
                    }
                }
                y0f.m(parcel, z7);
                return new ec9(bundle);
            case 18:
                wg9 wg9Var = new wg9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = vg9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(bm5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof bm5)) {
                        am5 am5Var = new am5();
                        am5Var.a = readStrongBinder;
                        bm5Var = am5Var;
                    } else {
                        bm5Var = (bm5) queryLocalInterface;
                    }
                }
                wg9Var.a = bm5Var;
                return wg9Var;
            case 19:
                int z8 = y0f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    y0f.y(parcel, parcel.readInt());
                }
                y0f.m(parcel, z8);
                return new pna();
            case 20:
                return new jfb(parcel);
            case 21:
                int z9 = y0f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        y0f.y(parcel, readInt4);
                    } else {
                        str3 = y0f.h(parcel, readInt4);
                    }
                }
                y0f.m(parcel, z9);
                return new l7d(str3);
            case 22:
                int z10 = y0f.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = y0f.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = y0f.h(parcel, readInt5);
                    } else if (c != 3) {
                        y0f.y(parcel, readInt5);
                    } else {
                        i6 = y0f.u(parcel, readInt5);
                    }
                }
                y0f.m(parcel, z10);
                return new p7d(i, i6, str4);
            case 23:
                int z11 = y0f.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = y0f.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = y0f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        y0f.y(parcel, readInt6);
                    } else {
                        i7 = y0f.u(parcel, readInt6);
                    }
                }
                y0f.m(parcel, z11);
                return new mgc(i4, i7, str5);
            case 24:
                int z12 = y0f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        y0f.y(parcel, readInt7);
                    } else {
                        arrayList2 = y0f.l(parcel, readInt7, p7d.CREATOR);
                    }
                }
                y0f.m(parcel, z12);
                return new t7d(arrayList2);
            case 25:
                int z13 = y0f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        y0f.y(parcel, readInt8);
                    } else {
                        str2 = y0f.h(parcel, readInt8);
                    }
                }
                y0f.m(parcel, z13);
                return new x7d(str2);
            case 26:
                int z14 = y0f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        y0f.y(parcel, readInt9);
                    } else {
                        arrayList = y0f.e(parcel, readInt9);
                    }
                }
                y0f.m(parcel, z14);
                return new c8d(arrayList);
            case 27:
                int z15 = y0f.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = y0f.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = y0f.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        y0f.y(parcel, readInt10);
                    } else {
                        bundle2 = y0f.a(parcel, readInt10);
                    }
                }
                y0f.m(parcel, z15);
                return new b25(i3, i8, bundle2);
            case 28:
                int z16 = y0f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = y0f.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        y0f.y(parcel, readInt11);
                    } else {
                        str = y0f.h(parcel, readInt11);
                    }
                }
                y0f.m(parcel, z16);
                return new nj2(i2, str);
            default:
                int z17 = y0f.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = y0f.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        y0f.y(parcel, readInt12);
                    } else {
                        i9 = y0f.u(parcel, readInt12);
                    }
                }
                y0f.m(parcel, z17);
                return new di7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sy6[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new ty6[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new jm7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new n88[i];
            case 8:
                return new o88[i];
            case 9:
                return new uh8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new th8[i];
            case 12:
                return new c59[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new db9[i];
            case 15:
                return new eb9[i];
            case 16:
                return new pb9[i];
            case 17:
                return new ec9[i];
            case 18:
                return new wg9[i];
            case 19:
                return new pna[i];
            case 20:
                return new jfb[i];
            case 21:
                return new l7d[i];
            case 22:
                return new p7d[i];
            case 23:
                return new mgc[i];
            case 24:
                return new t7d[i];
            case 25:
                return new x7d[i];
            case 26:
                return new c8d[i];
            case 27:
                return new b25[i];
            case 28:
                return new nj2[i];
            default:
                return new di7[i];
        }
    }
}
