package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ahc ahcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        chc chcVar = remoteActionCompat.a;
        boolean z = true;
        if (ahcVar.e(1)) {
            chcVar = ahcVar.h();
        }
        remoteActionCompat.a = (IconCompat) chcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (ahcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((bhc) ahcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (ahcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((bhc) ahcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) ahcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (ahcVar.e(5)) {
            z2 = ((bhc) ahcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!ahcVar.e(6)) {
            z = z3;
        } else if (((bhc) ahcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ahc ahcVar) {
        ahcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        ahcVar.i(1);
        ahcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        ahcVar.i(2);
        Parcel parcel = ((bhc) ahcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        ahcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        ahcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        ahcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        ahcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
