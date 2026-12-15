package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(znc zncVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        boc bocVar = remoteActionCompat.a;
        boolean z = true;
        if (zncVar.e(1)) {
            bocVar = zncVar.h();
        }
        remoteActionCompat.a = (IconCompat) bocVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (zncVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((aoc) zncVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (zncVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((aoc) zncVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) zncVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (zncVar.e(5)) {
            z2 = ((aoc) zncVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!zncVar.e(6)) {
            z = z3;
        } else if (((aoc) zncVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, znc zncVar) {
        zncVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        zncVar.i(1);
        zncVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        zncVar.i(2);
        Parcel parcel = ((aoc) zncVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        zncVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        zncVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        zncVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        zncVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
