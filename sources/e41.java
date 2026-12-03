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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class e41 implements Parcelable.Creator {
    public static final e41 b = new e41(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ e41(byte b2) {
        this.a = b2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        Bundle bundle;
        sr2 sr2Var = null;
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
                Bundle readBundle = parcel.readBundle(e41.class.getClassLoader());
                Objects.requireNonNull(readBundle);
                return new f41(readBundle);
            case 1:
                int dataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(dataPosition - 4);
                    return uo.d;
                }
                int z = u4f.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        sr2Var = (sr2) u4f.g(parcel, readInt, sr2.CREATOR);
                    } else if (c != 2) {
                        u4f.y(parcel, readInt);
                    } else {
                        r1 = u4f.n(parcel, readInt);
                    }
                }
                u4f.m(parcel, z);
                return new uo(sr2Var, r1);
            case 2:
                return new q9(parcel);
            case 3:
                pq pqVar = new pq(parcel);
                pqVar.a = parcel.readByte() != 0;
                return pqVar;
            case 4:
                return new ie0(parcel);
            case 5:
                return new je0(parcel);
            case 6:
                int z2 = u4f.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        u4f.y(parcel, readInt2);
                    } else {
                        r1 = u4f.n(parcel, readInt2);
                    }
                }
                u4f.m(parcel, z2);
                return new fk2(r1);
            case 7:
                int z3 = u4f.z(parcel);
                while (parcel.dataPosition() < z3) {
                    u4f.y(parcel, parcel.readInt());
                }
                u4f.m(parcel, z3);
                return new ik2();
            case 8:
                int z4 = u4f.z(parcel);
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 1) {
                        u4f.y(parcel, readInt3);
                    } else {
                        r1 = u4f.n(parcel, readInt3);
                    }
                }
                u4f.m(parcel, z4);
                return new jk2(r1);
            case 9:
                int z5 = u4f.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        u4f.y(parcel, readInt4);
                    } else {
                        r1 = u4f.n(parcel, readInt4);
                    }
                }
                u4f.m(parcel, z5);
                return new pk2(r1);
            case 10:
                int z6 = u4f.z(parcel);
                z23 z23Var = null;
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c2 = (char) readInt5;
                    if (c2 == 1) {
                        pendingIntent = (PendingIntent) u4f.g(parcel, readInt5, PendingIntent.CREATOR);
                    } else if (c2 != 2) {
                        u4f.y(parcel, readInt5);
                    } else {
                        z23Var = (z23) u4f.g(parcel, readInt5, z23.CREATOR);
                    }
                }
                u4f.m(parcel, z6);
                return new t23(pendingIntent, z23Var);
            case 11:
                int z7 = u4f.z(parcel);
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
                            str2 = u4f.h(parcel, readInt6);
                            break;
                        case 2:
                            bundle6 = u4f.a(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = u4f.a(parcel, readInt6);
                            break;
                        case 4:
                            str3 = u4f.h(parcel, readInt6);
                            break;
                        case 5:
                            str4 = u4f.h(parcel, readInt6);
                            break;
                        case 6:
                            resultReceiver = (ResultReceiver) u4f.g(parcel, readInt6, ResultReceiver.CREATOR);
                            break;
                        default:
                            u4f.y(parcel, readInt6);
                            break;
                    }
                }
                u4f.m(parcel, z7);
                return new x23(str2, bundle6, bundle7, str3, str4, resultReceiver);
            case 12:
                int z8 = u4f.z(parcel);
                Bundle bundle8 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c3 = (char) readInt7;
                    if (c3 == 1) {
                        str = u4f.h(parcel, readInt7);
                    } else if (c3 != 2) {
                        u4f.y(parcel, readInt7);
                    } else {
                        bundle8 = u4f.a(parcel, readInt7);
                    }
                }
                u4f.m(parcel, z8);
                return new z23(str, bundle8);
            case 13:
                int z9 = u4f.z(parcel);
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
                            str5 = u4f.h(parcel, readInt8);
                            break;
                        case 2:
                            bundle9 = u4f.a(parcel, readInt8);
                            break;
                        case 3:
                            bundle10 = u4f.a(parcel, readInt8);
                            break;
                        case 4:
                            str8 = u4f.h(parcel, readInt8);
                            break;
                        case 5:
                            str6 = u4f.h(parcel, readInt8);
                            break;
                        case 6:
                            str7 = u4f.h(parcel, readInt8);
                            break;
                        default:
                            u4f.y(parcel, readInt8);
                            break;
                    }
                }
                u4f.m(parcel, z9);
                return new g43(str5, bundle9, bundle10, str8, str6, str7);
            case 14:
                int z10 = u4f.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        u4f.y(parcel, readInt9);
                    } else {
                        bundle5 = u4f.a(parcel, readInt9);
                    }
                }
                u4f.m(parcel, z10);
                return new d53(bundle5);
            case 15:
                return new it3(parcel);
            case 16:
                return new ht3(parcel);
            case 17:
                int z11 = u4f.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 1) {
                        u4f.y(parcel, readInt10);
                    } else {
                        bundle4 = u4f.a(parcel, readInt10);
                    }
                }
                u4f.m(parcel, z11);
                return new o94(bundle4);
            case 18:
                xs4 xs4Var = new xs4();
                xs4Var.a = parcel.readString();
                xs4Var.b = parcel.readInt();
                return xs4Var;
            case 19:
                dt4 dt4Var = new dt4();
                dt4Var.e = null;
                dt4Var.f = new ArrayList();
                dt4Var.h = new ArrayList();
                dt4Var.a = parcel.createStringArrayList();
                dt4Var.b = parcel.createStringArrayList();
                dt4Var.c = (ie0[]) parcel.createTypedArray(ie0.CREATOR);
                dt4Var.d = parcel.readInt();
                dt4Var.e = parcel.readString();
                dt4Var.f = parcel.createStringArrayList();
                dt4Var.h = parcel.createTypedArrayList(je0.CREATOR);
                dt4Var.n = parcel.createTypedArrayList(xs4.CREATOR);
                return dt4Var;
            case 20:
                return new nt4(parcel);
            case 21:
                int z12 = u4f.z(parcel);
                Bundle bundle11 = null;
                String str9 = null;
                ResultReceiver resultReceiver2 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        arrayList = u4f.l(parcel, readInt11, g43.CREATOR);
                    } else if (c4 == 2) {
                        bundle11 = u4f.a(parcel, readInt11);
                    } else if (c4 == 3) {
                        str9 = u4f.h(parcel, readInt11);
                    } else if (c4 != 4) {
                        u4f.y(parcel, readInt11);
                    } else {
                        resultReceiver2 = (ResultReceiver) u4f.g(parcel, readInt11, ResultReceiver.CREATOR);
                    }
                }
                u4f.m(parcel, z12);
                return new GetCredentialRequest(arrayList, bundle11, str9, resultReceiver2);
            case 22:
                int z13 = u4f.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        u4f.y(parcel, readInt12);
                    } else {
                        bundle3 = u4f.a(parcel, readInt12);
                    }
                }
                u4f.m(parcel, z13);
                return new vs5(bundle3);
            case 23:
                parcel.getClass();
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                readParcelable.getClass();
                return new gv5((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 24:
                t86 t86Var = new t86();
                t86Var.a = parcel.readInt();
                t86Var.b = parcel.readInt();
                t86Var.c = parcel.readInt() == 1;
                return t86Var;
            case 25:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new e41(25);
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
                Bundle o = gic.o(mediaDescription.getExtras());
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
                        amd.g("MediaDescriptionCompat", "Failed to parse extras", e);
                        bundle = null;
                    }
                } else {
                    bundle = o;
                }
                if (uri == null) {
                    uri = mediaDescription.getMediaUri();
                }
                jw6 jw6Var = new jw6(mediaId, title, subtitle, description, iconBitmap, iconUri, bundle, uri);
                jw6Var.s = mediaDescription;
                return jw6Var;
            case 27:
                return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
            case 28:
                return new lx6(parcel);
            default:
                return new MediaMetadataCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new f41[i];
            case 1:
                return new uo[i];
            case 2:
                return new q9[i];
            case 3:
                return new pq[i];
            case 4:
                return new ie0[i];
            case 5:
                return new je0[i];
            case 6:
                return new fk2[i];
            case 7:
                return new ik2[i];
            case 8:
                return new jk2[i];
            case 9:
                return new pk2[i];
            case 10:
                return new t23[i];
            case 11:
                return new x23[i];
            case 12:
                return new z23[i];
            case 13:
                return new g43[i];
            case 14:
                return new d53[i];
            case 15:
                return new it3[i];
            case 16:
                return new ht3[i];
            case 17:
                return new o94[i];
            case 18:
                return new xs4[i];
            case 19:
                return new dt4[i];
            case 20:
                return new nt4[i];
            case 21:
                return new GetCredentialRequest[i];
            case 22:
                return new vs5[i];
            case 23:
                return new gv5[i];
            case 24:
                return new t86[i];
            case 25:
                return new MediaBrowserCompat$MediaItem[i];
            case 26:
                return new jw6[i];
            case 27:
                return new MediaDescriptionCompat[i];
            case 28:
                return new lx6[i];
            default:
                return new MediaMetadataCompat[i];
        }
    }
}
