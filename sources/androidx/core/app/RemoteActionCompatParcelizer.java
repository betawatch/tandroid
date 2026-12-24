package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(wzc wzcVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        yzc yzcVar = remoteActionCompat.a;
        boolean z = true;
        if (wzcVar.e(1)) {
            yzcVar = wzcVar.h();
        }
        remoteActionCompat.a = (IconCompat) yzcVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (wzcVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((xzc) wzcVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (wzcVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((xzc) wzcVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) wzcVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (wzcVar.e(5)) {
            z2 = ((xzc) wzcVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!wzcVar.e(6)) {
            z = z3;
        } else if (((xzc) wzcVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, wzc wzcVar) {
        wzcVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        wzcVar.i(1);
        wzcVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        wzcVar.i(2);
        Parcel parcel = ((xzc) wzcVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        wzcVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        wzcVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        wzcVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        wzcVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
