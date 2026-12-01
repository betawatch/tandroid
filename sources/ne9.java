// default package

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ne9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public ne9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(ne9[] ne9VarArr) {
        if (ne9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[ne9VarArr.length];
        for (int i = 0; i < ne9VarArr.length; i++) {
            ne9 ne9Var = ne9VarArr[i];
            ne9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(ne9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(ne9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = ne9Var.c.iterator();
                while (it.hasNext()) {
                    t00.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                qr.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
