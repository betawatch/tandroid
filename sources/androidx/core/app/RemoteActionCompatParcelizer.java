package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ioc iocVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        koc kocVar = remoteActionCompat.a;
        boolean z = true;
        if (iocVar.e(1)) {
            kocVar = iocVar.h();
        }
        remoteActionCompat.a = (IconCompat) kocVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (iocVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((joc) iocVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (iocVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((joc) iocVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) iocVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (iocVar.e(5)) {
            z2 = ((joc) iocVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!iocVar.e(6)) {
            z = z3;
        } else if (((joc) iocVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ioc iocVar) {
        iocVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        iocVar.i(1);
        iocVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        iocVar.i(2);
        Parcel parcel = ((joc) iocVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        iocVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        iocVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        iocVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        iocVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
