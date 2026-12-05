package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(olc olcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        qlc qlcVar = remoteActionCompat.a;
        boolean z = true;
        if (olcVar.e(1)) {
            qlcVar = olcVar.h();
        }
        remoteActionCompat.a = (IconCompat) qlcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (olcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((plc) olcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (olcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((plc) olcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) olcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (olcVar.e(5)) {
            z2 = ((plc) olcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!olcVar.e(6)) {
            z = z3;
        } else if (((plc) olcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, olc olcVar) {
        olcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        olcVar.i(1);
        olcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        olcVar.i(2);
        Parcel parcel = ((plc) olcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        olcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        olcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        olcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        olcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
