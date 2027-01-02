package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ilf ilfVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        klf klfVar = remoteActionCompat.a;
        boolean z = true;
        if (ilfVar.e(1)) {
            klfVar = ilfVar.h();
        }
        remoteActionCompat.a = (IconCompat) klfVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (ilfVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((jlf) ilfVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (ilfVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((jlf) ilfVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) ilfVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (ilfVar.e(5)) {
            z2 = ((jlf) ilfVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!ilfVar.e(6)) {
            z = z3;
        } else if (((jlf) ilfVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ilf ilfVar) {
        ilfVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        ilfVar.i(1);
        ilfVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        ilfVar.i(2);
        Parcel parcel = ((jlf) ilfVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        ilfVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        ilfVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        ilfVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        ilfVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
