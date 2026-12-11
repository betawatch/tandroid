package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(gmc gmcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        imc imcVar = remoteActionCompat.a;
        boolean z = true;
        if (gmcVar.e(1)) {
            imcVar = gmcVar.h();
        }
        remoteActionCompat.a = (IconCompat) imcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (gmcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hmc) gmcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (gmcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((hmc) gmcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) gmcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (gmcVar.e(5)) {
            z2 = ((hmc) gmcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!gmcVar.e(6)) {
            z = z3;
        } else if (((hmc) gmcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, gmc gmcVar) {
        gmcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        gmcVar.i(1);
        gmcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        gmcVar.i(2);
        Parcel parcel = ((hmc) gmcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        gmcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        gmcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        gmcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        gmcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
