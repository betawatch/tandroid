package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(cjc cjcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ejc ejcVar = remoteActionCompat.a;
        boolean z = true;
        if (cjcVar.e(1)) {
            ejcVar = cjcVar.h();
        }
        remoteActionCompat.a = (IconCompat) ejcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (cjcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((djc) cjcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (cjcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((djc) cjcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) cjcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (cjcVar.e(5)) {
            z2 = ((djc) cjcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!cjcVar.e(6)) {
            z = z3;
        } else if (((djc) cjcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, cjc cjcVar) {
        cjcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        cjcVar.i(1);
        cjcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        cjcVar.i(2);
        Parcel parcel = ((djc) cjcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        cjcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        cjcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        cjcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        cjcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
