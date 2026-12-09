package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(pmc pmcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        rmc rmcVar = remoteActionCompat.a;
        boolean z = true;
        if (pmcVar.e(1)) {
            rmcVar = pmcVar.h();
        }
        remoteActionCompat.a = (IconCompat) rmcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (pmcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qmc) pmcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (pmcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((qmc) pmcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) pmcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (pmcVar.e(5)) {
            z2 = ((qmc) pmcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!pmcVar.e(6)) {
            z = z3;
        } else if (((qmc) pmcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, pmc pmcVar) {
        pmcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        pmcVar.i(1);
        pmcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        pmcVar.i(2);
        Parcel parcel = ((qmc) pmcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        pmcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        pmcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        pmcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        pmcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
