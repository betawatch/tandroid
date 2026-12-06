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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class a27 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ a27(byte b) {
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
        lp5 lp5Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new c27(parcel);
            case 1:
                return new MediaSessionCompat$QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new d27(token, null);
            case 3:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 4:
                sp7 sp7Var = new sp7(parcel);
                sp7Var.a = parcel.readInt();
                return sp7Var;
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
                int z2 = t6f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        t6f.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) t6f.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                t6f.m(parcel, z2);
                return new ed8(pendingIntent);
            case 8:
                int z3 = t6f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        t6f.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) t6f.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                t6f.m(parcel, z3);
                return new fd8(pendingIntent2);
            case 9:
                return new mm8(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new lm8(parcel);
            case 12:
                return new w99(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case 14:
                int z4 = t6f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    t6f.y(parcel, parcel.readInt());
                }
                t6f.m(parcel, z4);
                return new uf9();
            case 15:
                int z5 = t6f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    t6f.y(parcel, parcel.readInt());
                }
                t6f.m(parcel, z5);
                return new vf9();
            case 16:
                int z6 = t6f.z(parcel);
                while (parcel.dataPosition() < z6) {
                    t6f.y(parcel, parcel.readInt());
                }
                t6f.m(parcel, z6);
                return new gg9();
            case 17:
                int z7 = t6f.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        t6f.y(parcel, readInt3);
                    } else {
                        bundle = t6f.a(parcel, readInt3);
                    }
                }
                t6f.m(parcel, z7);
                return new wg9(bundle);
            case 18:
                ol9 ol9Var = new ol9();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = nl9.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(lp5.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof lp5)) {
                        kp5 kp5Var = new kp5();
                        kp5Var.a = readStrongBinder;
                        lp5Var = kp5Var;
                    } else {
                        lp5Var = (lp5) queryLocalInterface;
                    }
                }
                ol9Var.a = lp5Var;
                return ol9Var;
            case 19:
                int z8 = t6f.z(parcel);
                while (parcel.dataPosition() < z8) {
                    t6f.y(parcel, parcel.readInt());
                }
                t6f.m(parcel, z8);
                return new nsa();
            case 20:
                return new kkb(parcel);
            case 21:
                int z9 = t6f.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        t6f.y(parcel, readInt4);
                    } else {
                        str3 = t6f.h(parcel, readInt4);
                    }
                }
                t6f.m(parcel, z9);
                return new add(str3);
            case 22:
                int z10 = t6f.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = t6f.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = t6f.h(parcel, readInt5);
                    } else if (c != 3) {
                        t6f.y(parcel, readInt5);
                    } else {
                        i6 = t6f.u(parcel, readInt5);
                    }
                }
                t6f.m(parcel, z10);
                return new edd(i, i6, str4);
            case 23:
                int z11 = t6f.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = t6f.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = t6f.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        t6f.y(parcel, readInt6);
                    } else {
                        i7 = t6f.u(parcel, readInt6);
                    }
                }
                t6f.m(parcel, z11);
                return new slc(i4, i7, str5);
            case 24:
                int z12 = t6f.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        t6f.y(parcel, readInt7);
                    } else {
                        arrayList2 = t6f.l(parcel, readInt7, edd.CREATOR);
                    }
                }
                t6f.m(parcel, z12);
                return new idd(arrayList2);
            case 25:
                int z13 = t6f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        t6f.y(parcel, readInt8);
                    } else {
                        str2 = t6f.h(parcel, readInt8);
                    }
                }
                t6f.m(parcel, z13);
                return new mdd(str2);
            case 26:
                int z14 = t6f.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        t6f.y(parcel, readInt9);
                    } else {
                        arrayList = t6f.e(parcel, readInt9);
                    }
                }
                t6f.m(parcel, z14);
                return new rdd(arrayList);
            case 27:
                int z15 = t6f.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = t6f.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = t6f.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        t6f.y(parcel, readInt10);
                    } else {
                        bundle2 = t6f.a(parcel, readInt10);
                    }
                }
                t6f.m(parcel, z15);
                return new d55(i3, i8, bundle2);
            case 28:
                int z16 = t6f.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = t6f.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        t6f.y(parcel, readInt11);
                    } else {
                        str = t6f.h(parcel, readInt11);
                    }
                }
                t6f.m(parcel, z16);
                return new zk2(i2, str);
            default:
                int z17 = t6f.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = t6f.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        t6f.y(parcel, readInt12);
                    } else {
                        i9 = t6f.u(parcel, readInt12);
                    }
                }
                t6f.m(parcel, z17);
                return new rl7(i9, z);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new c27[i];
            case 1:
                return new MediaSessionCompat$QueueItem[i];
            case 2:
                return new d27[i];
            case 3:
                return new MediaSessionCompat$Token[i];
            case 4:
                return new sp7[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new ed8[i];
            case 8:
                return new fd8[i];
            case 9:
                return new mm8[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new lm8[i];
            case 12:
                return new w99[i];
            case 13:
                return new RatingCompat[i];
            case 14:
                return new uf9[i];
            case 15:
                return new vf9[i];
            case 16:
                return new gg9[i];
            case 17:
                return new wg9[i];
            case 18:
                return new ol9[i];
            case 19:
                return new nsa[i];
            case 20:
                return new kkb[i];
            case 21:
                return new add[i];
            case 22:
                return new edd[i];
            case 23:
                return new slc[i];
            case 24:
                return new idd[i];
            case 25:
                return new mdd[i];
            case 26:
                return new rdd[i];
            case 27:
                return new d55[i];
            case 28:
                return new zk2[i];
            default:
                return new rl7[i];
        }
    }
}
