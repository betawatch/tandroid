package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(kxc kxcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        mxc mxcVar = remoteActionCompat.a;
        boolean z = true;
        if (kxcVar.e(1)) {
            mxcVar = kxcVar.h();
        }
        remoteActionCompat.a = (IconCompat) mxcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (kxcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((lxc) kxcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (kxcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((lxc) kxcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) kxcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (kxcVar.e(5)) {
            z2 = ((lxc) kxcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!kxcVar.e(6)) {
            z = z3;
        } else if (((lxc) kxcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, kxc kxcVar) {
        kxcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        kxcVar.i(1);
        kxcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        kxcVar.i(2);
        Parcel parcel = ((lxc) kxcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        kxcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        kxcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        kxcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        kxcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
