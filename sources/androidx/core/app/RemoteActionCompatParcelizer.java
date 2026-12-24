package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(orc orcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        qrc qrcVar = remoteActionCompat.a;
        boolean z = true;
        if (orcVar.e(1)) {
            qrcVar = orcVar.h();
        }
        remoteActionCompat.a = (IconCompat) qrcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (orcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((prc) orcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (orcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((prc) orcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) orcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (orcVar.e(5)) {
            z2 = ((prc) orcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!orcVar.e(6)) {
            z = z3;
        } else if (((prc) orcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, orc orcVar) {
        orcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        orcVar.i(1);
        orcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        orcVar.i(2);
        Parcel parcel = ((prc) orcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        orcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        orcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        orcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        orcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
