package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(nhe nheVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        phe pheVar = remoteActionCompat.a;
        boolean z = true;
        if (nheVar.e(1)) {
            pheVar = nheVar.h();
        }
        remoteActionCompat.a = (IconCompat) pheVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (nheVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ohe) nheVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (nheVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ohe) nheVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) nheVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (nheVar.e(5)) {
            z2 = ((ohe) nheVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!nheVar.e(6)) {
            z = z3;
        } else if (((ohe) nheVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, nhe nheVar) {
        nheVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        nheVar.i(1);
        nheVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        nheVar.i(2);
        Parcel parcel = ((ohe) nheVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        nheVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        nheVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        nheVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        nheVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
