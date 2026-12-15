package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(loc locVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        noc nocVar = remoteActionCompat.a;
        boolean z = true;
        if (locVar.e(1)) {
            nocVar = locVar.h();
        }
        remoteActionCompat.a = (IconCompat) nocVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (locVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((moc) locVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (locVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((moc) locVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) locVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (locVar.e(5)) {
            z2 = ((moc) locVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!locVar.e(6)) {
            z = z3;
        } else if (((moc) locVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, loc locVar) {
        locVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        locVar.i(1);
        locVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        locVar.i(2);
        Parcel parcel = ((moc) locVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        locVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        locVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        locVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        locVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
