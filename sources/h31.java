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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h31 implements Parcelable.Creator {
    public static final h31 b = new h31(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ h31(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        mq2 mq2Var = null;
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
                Bundle readBundle = parcel.readBundle(h31.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new i31(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return io.d;
                }
                int z = t2f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        mq2Var = (mq2) t2f.g(parcel, readInt, mq2.CREATOR);
                    } else if (c != 2) {
                        t2f.y(parcel, readInt);
                    } else {
                        r1 = t2f.n(parcel, readInt);
                    }
                }
                t2f.m(parcel, z);
                return new io(mq2Var, r1);
            case 2:
                return new q9(parcel);
            case 3:
                dq dqVar = new dq(parcel);
                dqVar.a = parcel.readByte() != 0;
                return dqVar;
            case 4:
                return new ld0(parcel);
            case 5:
                return new md0(parcel);
            case 6:
                int z2 = t2f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        t2f.y(parcel, readInt2);
                    } else {
                        r1 = t2f.n(parcel, readInt2);
                    }
                }
                t2f.m(parcel, z2);
                return new zi2(r1);
            case 7:
                int z3 = t2f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    t2f.y(parcel, parcel.readInt());
                }
                t2f.m(parcel, z3);
                return new cj2();
            case 8:
                int z4 = t2f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        t2f.y(parcel, readInt3);
                    } else {
                        r1 = t2f.n(parcel, readInt3);
                    }
                }
                t2f.m(parcel, z4);
                return new dj2(r1);
            case 9:
                int z5 = t2f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        t2f.y(parcel, readInt4);
                    } else {
                        r1 = t2f.n(parcel, readInt4);
                    }
                }
                t2f.m(parcel, z5);
                return new jj2(r1);
            case 10:
                int z6 = t2f.z(parcel);
                m13 m13Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) t2f.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        t2f.y(parcel, readInt5);
                    } else {
                        m13Var = (m13) t2f.g(parcel, readInt5, m13.CREATOR);
                    }
                }
                t2f.m(parcel, z6);
                return new h13(pendingIntent, m13Var);
            case 11:
                int z7 = t2f.z(parcel);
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
                            str2 = t2f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = t2f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = t2f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = t2f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = t2f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) t2f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            t2f.y(parcel, readInt6);
                            break;
                    }
                }
                t2f.m(parcel, z7);
                return new k13(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = t2f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = t2f.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        t2f.y(parcel, readInt7);
                    } else {
                        bundle8 = t2f.a(parcel, readInt7);
                    }
                }
                t2f.m(parcel, z8);
                return new m13(str, bundle8);
            case 13:
                int z9 = t2f.z(parcel);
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
                            str5 = t2f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = t2f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = t2f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = t2f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = t2f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = t2f.h(parcel, readInt8);
                            break;
                        default:
                            t2f.y(parcel, readInt8);
                            break;
                    }
                }
                t2f.m(parcel, z9);
                return new t23(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = t2f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        t2f.y(parcel, readInt9);
                    } else {
                        bundle5 = t2f.a(parcel, readInt9);
                    }
                }
                t2f.m(parcel, z10);
                return new p33(bundle5);
            case 15:
                return new ur3(parcel);
            case 16:
                return new tr3(parcel);
            case 17:
                int z11 = t2f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        t2f.y(parcel, readInt10);
                    } else {
                        bundle4 = t2f.a(parcel, readInt10);
                    }
                }
                t2f.m(parcel, z11);
                return new y74(bundle4);
            case 18:
                ir4 ir4Var = new ir4();
                ir4Var.a = parcel.readString();
                ir4Var.b = parcel.readInt();
                return ir4Var;
            case 19:
                or4 or4Var = new or4();
                or4Var.e = null;
                or4Var.f = new ArrayList();
                or4Var.h = new ArrayList();
                or4Var.a = parcel.createStringArrayList();
                or4Var.b = parcel.createStringArrayList();
                or4Var.c = (ld0[]) parcel.createTypedArray(ld0.CREATOR);
                or4Var.d = parcel.readInt();
                or4Var.e = parcel.readString();
                or4Var.f = parcel.createStringArrayList();
                or4Var.h = parcel.createTypedArrayList(md0.CREATOR);
                or4Var.n = parcel.createTypedArrayList(ir4.CREATOR);
                return or4Var;
            case 20:
                return new yr4(parcel);
            case 21:
                int z12 = t2f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = t2f.l(parcel, readInt11, t23.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = t2f.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = t2f.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        t2f.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) t2f.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                t2f.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = t2f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        t2f.y(parcel, readInt12);
                    } else {
                        bundle3 = t2f.a(parcel, readInt12);
                    }
                }
                t2f.m(parcel, z13);
                return new fr5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new pt5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                d76 d76Var = new d76();
                d76Var.a = parcel.readInt();
                d76Var.b = parcel.readInt();
                d76Var.c = parcel.readInt() == 1;
                return d76Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new h31(25);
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
                Bundle o = egc.o(mediaDescription.getExtras());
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
                        xjd.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                tu6 tu6Var = new tu6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                tu6Var.s = mediaDescription;
                return tu6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new wv6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new i31[i];
            case 1:
                return new io[i];
            case 2:
                return new q9[i];
            case 3:
                return new dq[i];
            case 4:
                return new ld0[i];
            case 5:
                return new md0[i];
            case 6:
                return new zi2[i];
            case 7:
                return new cj2[i];
            case 8:
                return new dj2[i];
            case 9:
                return new jj2[i];
            case 10:
                return new h13[i];
            case 11:
                return new k13[i];
            case 12:
                return new m13[i];
            case 13:
                return new t23[i];
            case 14:
                return new p33[i];
            case 15:
                return new ur3[i];
            case 16:
                return new tr3[i];
            case 17:
                return new y74[i];
            case 18:
                return new ir4[i];
            case 19:
                return new or4[i];
            case 20:
                return new yr4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new fr5[i];
            case 23:
                return new pt5[i];
            case 24:
                return new d76[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new tu6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new wv6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
