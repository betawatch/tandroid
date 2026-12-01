package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(fjc fjcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        hjc hjcVar = remoteActionCompat.a;
        boolean z = true;
        if (fjcVar.e(1)) {
            hjcVar = fjcVar.h();
        }
        remoteActionCompat.a = (IconCompat) hjcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (fjcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((gjc) fjcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (fjcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((gjc) fjcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) fjcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (fjcVar.e(5)) {
            z2 = ((gjc) fjcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!fjcVar.e(6)) {
            z = z3;
        } else if (((gjc) fjcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, fjc fjcVar) {
        fjcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        fjcVar.i(1);
        fjcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        fjcVar.i(2);
        Parcel parcel = ((gjc) fjcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        fjcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        fjcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        fjcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        fjcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
