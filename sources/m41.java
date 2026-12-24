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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class m41 implements Parcelable.Creator {
    public static final m41 b = new m41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ m41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        ls2 ls2Var = null;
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
                Bundle readBundle = parcel.readBundle(m41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new n41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return ip.d;
                }
                int z = ucf.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        ls2Var = (ls2) ucf.g(parcel, readInt, ls2.CREATOR);
                    } else if (c != 2) {
                        ucf.y(parcel, readInt);
                    } else {
                        r1 = ucf.n(parcel, readInt);
                    }
                }
                ucf.m(parcel, z);
                return new ip(ls2Var, r1);
            case 2:
                return new t9(parcel);
            case 3:
                dr drVar = new dr(parcel);
                drVar.a = parcel.readByte() != 0;
                return drVar;
            case 4:
                return new ue0(parcel);
            case 5:
                return new ve0(parcel);
            case 6:
                int z2 = ucf.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        ucf.y(parcel, readInt2);
                    } else {
                        r1 = ucf.n(parcel, readInt2);
                    }
                }
                ucf.m(parcel, z2);
                return new al2(r1);
            case 7:
                int z3 = ucf.z(parcel);
                while (parcel.dataPosition() < z3) {
                    ucf.y(parcel, parcel.readInt());
                }
                ucf.m(parcel, z3);
                return new dl2();
            case 8:
                int z4 = ucf.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        ucf.y(parcel, readInt3);
                    } else {
                        r1 = ucf.n(parcel, readInt3);
                    }
                }
                ucf.m(parcel, z4);
                return new el2(r1);
            case 9:
                int z5 = ucf.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        ucf.y(parcel, readInt4);
                    } else {
                        r1 = ucf.n(parcel, readInt4);
                    }
                }
                ucf.m(parcel, z5);
                return new kl2(r1);
            case 10:
                int z6 = ucf.z(parcel);
                r33 r33Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) ucf.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        ucf.y(parcel, readInt5);
                    } else {
                        r33Var = (r33) ucf.g(parcel, readInt5, r33.CREATOR);
                    }
                }
                ucf.m(parcel, z6);
                return new m33(pendingIntent, r33Var);
            case 11:
                int z7 = ucf.z(parcel);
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
                            str2 = ucf.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = ucf.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = ucf.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = ucf.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = ucf.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) ucf.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            ucf.y(parcel, readInt6);
                            break;
                    }
                }
                ucf.m(parcel, z7);
                return new p33(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = ucf.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = ucf.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        ucf.y(parcel, readInt7);
                    } else {
                        bundle8 = ucf.a(parcel, readInt7);
                    }
                }
                ucf.m(parcel, z8);
                return new r33(str, bundle8);
            case 13:
                int z9 = ucf.z(parcel);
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
                            str5 = ucf.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = ucf.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = ucf.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = ucf.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = ucf.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = ucf.h(parcel, readInt8);
                            break;
                        default:
                            ucf.y(parcel, readInt8);
                            break;
                    }
                }
                ucf.m(parcel, z9);
                return new y43(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = ucf.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        ucf.y(parcel, readInt9);
                    } else {
                        bundle5 = ucf.a(parcel, readInt9);
                    }
                }
                ucf.m(parcel, z10);
                return new u53(bundle5);
            case 15:
                return new iu3(parcel);
            case 16:
                return new hu3(parcel);
            case 17:
                int z11 = ucf.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        ucf.y(parcel, readInt10);
                    } else {
                        bundle4 = ucf.a(parcel, readInt10);
                    }
                }
                ucf.m(parcel, z11);
                return new ja4(bundle4);
            case 18:
                du4 du4Var = new du4();
                du4Var.a = parcel.readString();
                du4Var.b = parcel.readInt();
                return du4Var;
            case 19:
                ju4 ju4Var = new ju4();
                ju4Var.e = null;
                ju4Var.f = new ArrayList();
                ju4Var.h = new ArrayList();
                ju4Var.a = parcel.createStringArrayList();
                ju4Var.b = parcel.createStringArrayList();
                ju4Var.c = (ue0[]) parcel.createTypedArray(ue0.CREATOR);
                ju4Var.d = parcel.readInt();
                ju4Var.e = parcel.readString();
                ju4Var.f = parcel.createStringArrayList();
                ju4Var.h = parcel.createTypedArrayList(ve0.CREATOR);
                ju4Var.n = parcel.createTypedArrayList(du4.CREATOR);
                return ju4Var;
            case 20:
                return new tu4(parcel);
            case 21:
                int z12 = ucf.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = ucf.l(parcel, readInt11, y43.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = ucf.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = ucf.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        ucf.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) ucf.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                ucf.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = ucf.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        ucf.y(parcel, readInt12);
                    } else {
                        bundle3 = ucf.a(parcel, readInt12);
                    }
                }
                ucf.m(parcel, z13);
                return new yv5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new jy5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                bc6 bc6Var = new bc6();
                bc6Var.a = parcel.readInt();
                bc6Var.b = parcel.readInt();
                bc6Var.c = parcel.readInt() == 1;
                return bc6Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new m41(25);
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
                Bundle o = spc.o(mediaDescription.getExtras());
                if (o != null) {
                    try {
                        Bundle bundle12 = new Bundle(o);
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
                        rtd.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                xz6 xz6Var = new xz6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                xz6Var.s = mediaDescription;
                return xz6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new z07(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new n41[i];
            case 1:
                return new ip[i];
            case 2:
                return new t9[i];
            case 3:
                return new dr[i];
            case 4:
                return new ue0[i];
            case 5:
                return new ve0[i];
            case 6:
                return new al2[i];
            case 7:
                return new dl2[i];
            case 8:
                return new el2[i];
            case 9:
                return new kl2[i];
            case 10:
                return new m33[i];
            case 11:
                return new p33[i];
            case 12:
                return new r33[i];
            case 13:
                return new y43[i];
            case 14:
                return new u53[i];
            case 15:
                return new iu3[i];
            case 16:
                return new hu3[i];
            case 17:
                return new ja4[i];
            case 18:
                return new du4[i];
            case 19:
                return new ju4[i];
            case 20:
                return new tu4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new yv5[i];
            case 23:
                return new jy5[i];
            case 24:
                return new bc6[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new xz6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new z07[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
