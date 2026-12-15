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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p41 implements Parcelable.Creator {
    public static final p41 b = new p41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ p41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        ns2 ns2Var = null;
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
                Bundle readBundle = parcel.readBundle(p41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new q41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return ip.d;
                }
                int z = l9f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        ns2Var = (ns2) l9f.g(parcel, readInt, ns2.CREATOR);
                    } else if (c != 2) {
                        l9f.y(parcel, readInt);
                    } else {
                        r1 = l9f.n(parcel, readInt);
                    }
                }
                l9f.m(parcel, z);
                return new ip(ns2Var, r1);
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
                int z2 = l9f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        l9f.y(parcel, readInt2);
                    } else {
                        r1 = l9f.n(parcel, readInt2);
                    }
                }
                l9f.m(parcel, z2);
                return new al2(r1);
            case 7:
                int z3 = l9f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    l9f.y(parcel, parcel.readInt());
                }
                l9f.m(parcel, z3);
                return new dl2();
            case 8:
                int z4 = l9f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        l9f.y(parcel, readInt3);
                    } else {
                        r1 = l9f.n(parcel, readInt3);
                    }
                }
                l9f.m(parcel, z4);
                return new el2(r1);
            case 9:
                int z5 = l9f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        l9f.y(parcel, readInt4);
                    } else {
                        r1 = l9f.n(parcel, readInt4);
                    }
                }
                l9f.m(parcel, z5);
                return new kl2(r1);
            case 10:
                int z6 = l9f.z(parcel);
                v33 v33Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) l9f.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        l9f.y(parcel, readInt5);
                    } else {
                        v33Var = (v33) l9f.g(parcel, readInt5, v33.CREATOR);
                    }
                }
                l9f.m(parcel, z6);
                return new p33(pendingIntent, v33Var);
            case 11:
                int z7 = l9f.z(parcel);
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
                            str2 = l9f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = l9f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = l9f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = l9f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = l9f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) l9f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            l9f.y(parcel, readInt6);
                            break;
                    }
                }
                l9f.m(parcel, z7);
                return new t33(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = l9f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = l9f.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        l9f.y(parcel, readInt7);
                    } else {
                        bundle8 = l9f.a(parcel, readInt7);
                    }
                }
                l9f.m(parcel, z8);
                return new v33(str, bundle8);
            case 13:
                int z9 = l9f.z(parcel);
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
                            str5 = l9f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = l9f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = l9f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = l9f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = l9f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = l9f.h(parcel, readInt8);
                            break;
                        default:
                            l9f.y(parcel, readInt8);
                            break;
                    }
                }
                l9f.m(parcel, z9);
                return new c53(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = l9f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        l9f.y(parcel, readInt9);
                    } else {
                        bundle5 = l9f.a(parcel, readInt9);
                    }
                }
                l9f.m(parcel, z10);
                return new z53(bundle5);
            case 15:
                return new gu3(parcel);
            case 16:
                return new fu3(parcel);
            case 17:
                int z11 = l9f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        l9f.y(parcel, readInt10);
                    } else {
                        bundle4 = l9f.a(parcel, readInt10);
                    }
                }
                l9f.m(parcel, z11);
                return new la4(bundle4);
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
                int z12 = l9f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = l9f.l(parcel, readInt11, c53.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = l9f.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = l9f.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        l9f.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) l9f.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                l9f.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = l9f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        l9f.y(parcel, readInt12);
                    } else {
                        bundle3 = l9f.a(parcel, readInt12);
                    }
                }
                l9f.m(parcel, z13);
                return new lv5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new vx5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                mb6 mb6Var = new mb6();
                mb6Var.a = parcel.readInt();
                mb6Var.b = parcel.readInt();
                mb6Var.c = parcel.readInt() == 1;
                return mb6Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new p41(25);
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
                Bundle o = nmc.o(mediaDescription.getExtras());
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
                        jqd.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                sy6 sy6Var = new sy6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                sy6Var.s = mediaDescription;
                return sy6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new uz6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new q41[i];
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
                return new p33[i];
            case 11:
                return new t33[i];
            case 12:
                return new v33[i];
            case 13:
                return new c53[i];
            case 14:
                return new z53[i];
            case 15:
                return new gu3[i];
            case 16:
                return new fu3[i];
            case 17:
                return new la4[i];
            case 18:
                return new du4[i];
            case 19:
                return new ju4[i];
            case 20:
                return new tu4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new lv5[i];
            case 23:
                return new vx5[i];
            case 24:
                return new mb6[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new sy6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new uz6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
