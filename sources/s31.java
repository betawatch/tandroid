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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class s31 implements Parcelable.Creator {
    public static final s31 b = new s31(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ s31(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        fr2 fr2Var = null;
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
                Bundle readBundle = parcel.readBundle(s31.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new t31(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return ho.d;
                }
                int z = w3f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        fr2Var = (fr2) w3f.g(parcel, readInt, fr2.CREATOR);
                    } else if (c != 2) {
                        w3f.y(parcel, readInt);
                    } else {
                        r1 = w3f.n(parcel, readInt);
                    }
                }
                w3f.m(parcel, z);
                return new ho(fr2Var, r1);
            case 2:
                return new q9(parcel);
            case 3:
                cq cqVar = new cq(parcel);
                cqVar.a = parcel.readByte() != 0;
                return cqVar;
            case 4:
                return new vd0(parcel);
            case 5:
                return new wd0(parcel);
            case 6:
                int z2 = w3f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        w3f.y(parcel, readInt2);
                    } else {
                        r1 = w3f.n(parcel, readInt2);
                    }
                }
                w3f.m(parcel, z2);
                return new sj2(r1);
            case 7:
                int z3 = w3f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    w3f.y(parcel, parcel.readInt());
                }
                w3f.m(parcel, z3);
                return new vj2();
            case 8:
                int z4 = w3f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        w3f.y(parcel, readInt3);
                    } else {
                        r1 = w3f.n(parcel, readInt3);
                    }
                }
                w3f.m(parcel, z4);
                return new wj2(r1);
            case 9:
                int z5 = w3f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        w3f.y(parcel, readInt4);
                    } else {
                        r1 = w3f.n(parcel, readInt4);
                    }
                }
                w3f.m(parcel, z5);
                return new ck2(r1);
            case 10:
                int z6 = w3f.z(parcel);
                g23 g23Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) w3f.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        w3f.y(parcel, readInt5);
                    } else {
                        g23Var = (g23) w3f.g(parcel, readInt5, g23.CREATOR);
                    }
                }
                w3f.m(parcel, z6);
                return new a23(pendingIntent, g23Var);
            case 11:
                int z7 = w3f.z(parcel);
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
                            str2 = w3f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = w3f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = w3f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = w3f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = w3f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) w3f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            w3f.y(parcel, readInt6);
                            break;
                    }
                }
                w3f.m(parcel, z7);
                return new e23(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = w3f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = w3f.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        w3f.y(parcel, readInt7);
                    } else {
                        bundle8 = w3f.a(parcel, readInt7);
                    }
                }
                w3f.m(parcel, z8);
                return new g23(str, bundle8);
            case 13:
                int z9 = w3f.z(parcel);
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
                            str5 = w3f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = w3f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = w3f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = w3f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = w3f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = w3f.h(parcel, readInt8);
                            break;
                        default:
                            w3f.y(parcel, readInt8);
                            break;
                    }
                }
                w3f.m(parcel, z9);
                return new n33(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = w3f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        w3f.y(parcel, readInt9);
                    } else {
                        bundle5 = w3f.a(parcel, readInt9);
                    }
                }
                w3f.m(parcel, z10);
                return new k43(bundle5);
            case 15:
                return new ps3(parcel);
            case 16:
                return new os3(parcel);
            case 17:
                int z11 = w3f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        w3f.y(parcel, readInt10);
                    } else {
                        bundle4 = w3f.a(parcel, readInt10);
                    }
                }
                w3f.m(parcel, z11);
                return new u84(bundle4);
            case 18:
                fs4 fs4Var = new fs4();
                fs4Var.a = parcel.readString();
                fs4Var.b = parcel.readInt();
                return fs4Var;
            case 19:
                ls4 ls4Var = new ls4();
                ls4Var.e = null;
                ls4Var.f = new ArrayList();
                ls4Var.h = new ArrayList();
                ls4Var.a = parcel.createStringArrayList();
                ls4Var.b = parcel.createStringArrayList();
                ls4Var.c = (vd0[]) parcel.createTypedArray(vd0.CREATOR);
                ls4Var.d = parcel.readInt();
                ls4Var.e = parcel.readString();
                ls4Var.f = parcel.createStringArrayList();
                ls4Var.h = parcel.createTypedArrayList(wd0.CREATOR);
                ls4Var.n = parcel.createTypedArrayList(fs4.CREATOR);
                return ls4Var;
            case 20:
                return new vs4(parcel);
            case 21:
                int z12 = w3f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = w3f.l(parcel, readInt11, n33.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = w3f.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = w3f.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        w3f.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) w3f.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                w3f.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = w3f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        w3f.y(parcel, readInt12);
                    } else {
                        bundle3 = w3f.a(parcel, readInt12);
                    }
                }
                w3f.m(parcel, z13);
                return new cs5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new nu5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                a86 a86Var = new a86();
                a86Var.a = parcel.readInt();
                a86Var.b = parcel.readInt();
                a86Var.c = parcel.readInt() == 1;
                return a86Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new s31(25);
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
                Bundle o = jhc.o(mediaDescription.getExtras());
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
                        ald.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                rv6 rv6Var = new rv6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                rv6Var.s = mediaDescription;
                return rv6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new uw6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new t31[i];
            case 1:
                return new ho[i];
            case 2:
                return new q9[i];
            case 3:
                return new cq[i];
            case 4:
                return new vd0[i];
            case 5:
                return new wd0[i];
            case 6:
                return new sj2[i];
            case 7:
                return new vj2[i];
            case 8:
                return new wj2[i];
            case 9:
                return new ck2[i];
            case 10:
                return new a23[i];
            case 11:
                return new e23[i];
            case 12:
                return new g23[i];
            case 13:
                return new n33[i];
            case 14:
                return new k43[i];
            case 15:
                return new ps3[i];
            case 16:
                return new os3[i];
            case 17:
                return new u84[i];
            case 18:
                return new fs4[i];
            case 19:
                return new ls4[i];
            case 20:
                return new vs4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new cs5[i];
            case 23:
                return new nu5[i];
            case 24:
                return new a86[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new rv6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new uw6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
