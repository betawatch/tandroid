package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(goc gocVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ioc iocVar = remoteActionCompat.a;
        boolean z = true;
        if (gocVar.e(1)) {
            iocVar = gocVar.h();
        }
        remoteActionCompat.a = (IconCompat) iocVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (gocVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hoc) gocVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (gocVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hoc) gocVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) gocVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (gocVar.e(5)) {
            z2 = ((hoc) gocVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!gocVar.e(6)) {
            z = z3;
        } else if (((hoc) gocVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, goc gocVar) {
        gocVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        gocVar.i(1);
        gocVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        gocVar.i(2);
        Parcel parcel = ((hoc) gocVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        gocVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        gocVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        gocVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        gocVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
