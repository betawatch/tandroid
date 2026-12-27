package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(cje cjeVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        eje ejeVar = remoteActionCompat.a;
        boolean z = true;
        if (cjeVar.e(1)) {
            ejeVar = cjeVar.h();
        }
        remoteActionCompat.a = (IconCompat) ejeVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (cjeVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((dje) cjeVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (cjeVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((dje) cjeVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) cjeVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (cjeVar.e(5)) {
            z2 = ((dje) cjeVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!cjeVar.e(6)) {
            z = z3;
        } else if (((dje) cjeVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, cje cjeVar) {
        cjeVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        cjeVar.i(1);
        cjeVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        cjeVar.i(2);
        Parcel parcel = ((dje) cjeVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        cjeVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        cjeVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        cjeVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        cjeVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
