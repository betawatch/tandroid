package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(jlf jlfVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        llf llfVar = remoteActionCompat.a;
        boolean z = true;
        if (jlfVar.e(1)) {
            llfVar = jlfVar.h();
        }
        remoteActionCompat.a = (IconCompat) llfVar;
        CharSequence charSequence = remoteActionCompat.b;
        if (jlfVar.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((klf) jlfVar).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (jlfVar.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((klf) jlfVar).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) jlfVar.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (jlfVar.e(5)) {
            z2 = ((klf) jlfVar).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!jlfVar.e(6)) {
            z = z3;
        } else if (((klf) jlfVar).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, jlf jlfVar) {
        jlfVar.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        jlfVar.i(1);
        jlfVar.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        jlfVar.i(2);
        Parcel parcel = ((klf) jlfVar).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        jlfVar.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        jlfVar.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        jlfVar.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        jlfVar.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
