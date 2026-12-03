package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(yjc yjcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        akc akcVar = remoteActionCompat.a;
        boolean z = true;
        if (yjcVar.e(1)) {
            akcVar = yjcVar.h();
        }
        remoteActionCompat.a = (IconCompat) akcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (yjcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((zjc) yjcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (yjcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((zjc) yjcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) yjcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (yjcVar.e(5)) {
            z2 = ((zjc) yjcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!yjcVar.e(6)) {
            z = z3;
        } else if (((zjc) yjcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, yjc yjcVar) {
        yjcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        yjcVar.i(1);
        yjcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        yjcVar.i(2);
        Parcel parcel = ((zjc) yjcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        yjcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        yjcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        yjcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        yjcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
