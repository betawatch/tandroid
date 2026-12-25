package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(lyc lycVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        nyc nycVar = remoteActionCompat.a;
        boolean z = true;
        if (lycVar.e(1)) {
            nycVar = lycVar.h();
        }
        remoteActionCompat.a = (IconCompat) nycVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (lycVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((myc) lycVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (lycVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((myc) lycVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) lycVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (lycVar.e(5)) {
            z2 = ((myc) lycVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!lycVar.e(6)) {
            z = z3;
        } else if (((myc) lycVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, lyc lycVar) {
        lycVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        lycVar.i(1);
        lycVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        lycVar.i(2);
        Parcel parcel = ((myc) lycVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        lycVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        lycVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        lycVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        lycVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
