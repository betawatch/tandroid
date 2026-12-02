package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(zjc zjcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        bkc bkcVar = remoteActionCompat.a;
        boolean z = true;
        if (zjcVar.e(1)) {
            bkcVar = zjcVar.h();
        }
        remoteActionCompat.a = (IconCompat) bkcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (zjcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((akc) zjcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (zjcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((akc) zjcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) zjcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (zjcVar.e(5)) {
            z2 = ((akc) zjcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!zjcVar.e(6)) {
            z = z3;
        } else if (((akc) zjcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, zjc zjcVar) {
        zjcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        zjcVar.i(1);
        zjcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        zjcVar.i(2);
        Parcel parcel = ((akc) zjcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        zjcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        zjcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        zjcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        zjcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
