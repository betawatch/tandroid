// default package

import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g51 implements Parcelable.Creator {
    public static final g51 b = new g51(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ g51(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        st2 st2Var = null;
        r2 = null;
        Bundle bundle2 = null;
        Uri uri = null;
        Bundle bundle3 = null;
        ArrayList arrayList = null;
        Bundle bundle4 = null;
        Bundle bundle5 = null;
        String str = null;
        PendingIntent pendingIntent = null;
        switch (this.a) {
            case 0:
                Bundle readBundle = parcel.readBundle(g51.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new h51(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return jp.d;
                }
                int z = gkf.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        st2Var = (st2) gkf.g(parcel, readInt, st2.CREATOR);
                    } else if (c != 2) {
                        gkf.y(parcel, readInt);
                    } else {
                        r1 = gkf.n(parcel, readInt);
                    }
                }
                gkf.m(parcel, z);
                return new jp(st2Var, r1);
            case 2:
                return new t9(parcel);
            case 3:
                er erVar = new er(parcel);
                erVar.a = parcel.readByte() != 0;
                return erVar;
            case 4:
                return new ff0(parcel);
            case 5:
                return new gf0(parcel);
            case 6:
                int z2 = gkf.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        gkf.y(parcel, readInt2);
                    } else {
                        r1 = gkf.n(parcel, readInt2);
                    }
                }
                gkf.m(parcel, z2);
                return new dm2(r1);
            case 7:
                int z3 = gkf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    gkf.y(parcel, parcel.readInt());
                }
                gkf.m(parcel, z3);
                return new gm2();
            case 8:
                int z4 = gkf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        gkf.y(parcel, readInt3);
                    } else {
                        r1 = gkf.n(parcel, readInt3);
                    }
                }
                gkf.m(parcel, z4);
                return new hm2(r1);
            case 9:
                int z5 = gkf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        gkf.y(parcel, readInt4);
                    } else {
                        r1 = gkf.n(parcel, readInt4);
                    }
                }
                gkf.m(parcel, z5);
                return new nm2(r1);
            case 10:
                int z6 = gkf.z(parcel);
                z43 z43Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) gkf.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        gkf.y(parcel, readInt5);
                    } else {
                        z43Var = (z43) gkf.g(parcel, readInt5, z43.CREATOR);
                    }
                }
                gkf.m(parcel, z6);
                return new u43(pendingIntent, z43Var);
            case 11:
                int z7 = gkf.z(parcel);
                String str2 = null;
                Bundle bundle6 = null;
                Bundle bundle7 = null;
                String str3 = null;
                String str4 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z7) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str2 = gkf.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = gkf.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = gkf.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = gkf.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = gkf.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) gkf.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            gkf.y(parcel, readInt6);
                            break;
                    }
                }
                gkf.m(parcel, z7);
                return new x43(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = gkf.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = gkf.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        gkf.y(parcel, readInt7);
                    } else {
                        bundle8 = gkf.a(parcel, readInt7);
                    }
                }
                gkf.m(parcel, z8);
                return new z43(str, bundle8);
            case 13:
                int z9 = gkf.z(parcel);
                String str5 = "";
                String str6 = str5;
                String str7 = str6;
                Bundle bundle9 = null;
                Bundle bundle10 = null;
                String str8 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            str5 = gkf.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = gkf.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = gkf.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = gkf.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = gkf.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = gkf.h(parcel, readInt8);
                            break;
                        default:
                            gkf.y(parcel, readInt8);
                            break;
                    }
                }
                gkf.m(parcel, z9);
                return new g63(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = gkf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        gkf.y(parcel, readInt9);
                    } else {
                        bundle5 = gkf.a(parcel, readInt9);
                    }
                }
                gkf.m(parcel, z10);
                return new c73(bundle5);
            case 15:
                return new vw3(parcel);
            case 16:
                return new uw3(parcel);
            case 17:
                int z11 = gkf.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        gkf.y(parcel, readInt10);
                    } else {
                        bundle4 = gkf.a(parcel, readInt10);
                    }
                }
                gkf.m(parcel, z11);
                return new sd4(bundle4);
            case 18:
                zx4 zx4Var = new zx4();
                zx4Var.a = parcel.readString();
                zx4Var.b = parcel.readInt();
                return zx4Var;
            case 19:
                fy4 fy4Var = new fy4();
                fy4Var.e = null;
                fy4Var.f = new ArrayList();
                fy4Var.h = new ArrayList();
                fy4Var.a = parcel.createStringArrayList();
                fy4Var.b = parcel.createStringArrayList();
                fy4Var.c = (ff0[]) parcel.createTypedArray(ff0.CREATOR);
                fy4Var.d = parcel.readInt();
                fy4Var.e = parcel.readString();
                fy4Var.f = parcel.createStringArrayList();
                fy4Var.h = parcel.createTypedArrayList(gf0.CREATOR);
                fy4Var.n = parcel.createTypedArrayList(zx4.CREATOR);
                return fy4Var;
            case 20:
                return new py4(parcel);
            case 21:
                int z12 = gkf.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = gkf.l(parcel, readInt11, g63.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = gkf.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = gkf.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        gkf.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) gkf.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                gkf.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = gkf.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        gkf.y(parcel, readInt12);
                    } else {
                        bundle3 = gkf.a(parcel, readInt12);
                    }
                }
                gkf.m(parcel, z13);
                return new h06(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new b36((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                tg6 tg6Var = new tg6();
                tg6Var.a = parcel.readInt();
                tg6Var.b = parcel.readInt();
                tg6Var.c = parcel.readInt() == 1;
                return tg6Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new g51(25);
                    public final int a;
                    public final MediaDescriptionCompat b;

                    {
                        this.a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i) {
                        parcel2.writeInt(this.a);
                        this.b.writeToParcel(parcel2, i);
                    }
                };
            case 26:
                MediaDescription mediaDescription = (MediaDescription) MediaDescription.CREATOR.createFromParcel(parcel);
                String mediaId = mediaDescription.getMediaId();
                CharSequence title = mediaDescription.getTitle();
                CharSequence subtitle = mediaDescription.getSubtitle();
                CharSequence description = mediaDescription.getDescription();
                Bitmap iconBitmap = mediaDescription.getIconBitmap();
                Uri iconUri = mediaDescription.getIconUri();
                Bundle p = ovc.p(mediaDescription.getExtras());
                if (p != null) {
                    try {
                        Bundle bundle12 = new Bundle(p);
                        Uri uri2 = (Uri) bundle12.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri2 != null) {
                            if (!bundle12.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundle12.size() != 2) {
                                bundle12.remove("android.support.v4.media.description.MEDIA_URI");
                                bundle12.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            }
                            bundle = bundle2;
                            uri = uri2;
                        }
                        bundle2 = bundle12;
                        bundle = bundle2;
                        uri = uri2;
                    } catch (RuntimeException e) {
                        v0e.h("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = p;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                o47 o47Var = new o47(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                o47Var.s = mediaDescription;
                return o47Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new p57(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new h51[i];
            case 1:
                return new jp[i];
            case 2:
                return new t9[i];
            case 3:
                return new er[i];
            case 4:
                return new ff0[i];
            case 5:
                return new gf0[i];
            case 6:
                return new dm2[i];
            case 7:
                return new gm2[i];
            case 8:
                return new hm2[i];
            case 9:
                return new nm2[i];
            case 10:
                return new u43[i];
            case 11:
                return new x43[i];
            case 12:
                return new z43[i];
            case 13:
                return new g63[i];
            case 14:
                return new c73[i];
            case 15:
                return new vw3[i];
            case 16:
                return new uw3[i];
            case 17:
                return new sd4[i];
            case 18:
                return new zx4[i];
            case 19:
                return new fy4[i];
            case 20:
                return new py4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new h06[i];
            case 23:
                return new b36[i];
            case 24:
                return new tg6[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new o47[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new p57[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
