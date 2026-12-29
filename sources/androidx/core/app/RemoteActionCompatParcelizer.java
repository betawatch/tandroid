package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(gdf gdfVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        idf idfVar = remoteActionCompat.a;
        boolean z = true;
        if (gdfVar.e(1)) {
            idfVar = gdfVar.h();
        }
        remoteActionCompat.a = (IconCompat) idfVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (gdfVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hdf) gdfVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (gdfVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hdf) gdfVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) gdfVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (gdfVar.e(5)) {
            z2 = ((hdf) gdfVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!gdfVar.e(6)) {
            z = z3;
        } else if (((hdf) gdfVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, gdf gdfVar) {
        gdfVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        gdfVar.i(1);
        gdfVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        gdfVar.i(2);
        Parcel parcel = ((hdf) gdfVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        gdfVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        gdfVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        gdfVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        gdfVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
