package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(pgc pgcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        rgc rgcVar = remoteActionCompat.a;
        boolean z = true;
        if (pgcVar.e(1)) {
            rgcVar = pgcVar.h();
        }
        remoteActionCompat.a = (IconCompat) rgcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (pgcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qgc) pgcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (pgcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qgc) pgcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) pgcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (pgcVar.e(5)) {
            z2 = ((qgc) pgcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!pgcVar.e(6)) {
            z = z3;
        } else if (((qgc) pgcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, pgc pgcVar) {
        pgcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        pgcVar.i(1);
        pgcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        pgcVar.i(2);
        Parcel parcel = ((qgc) pgcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        pgcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        pgcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        pgcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        pgcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
