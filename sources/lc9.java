// default package

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lc9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public lc9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(lc9[] lc9VarArr) {
        if (lc9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[lc9VarArr.length];
        for (int i = 0; i < lc9VarArr.length; i++) {
            lc9 lc9Var = lc9VarArr[i];
            lc9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(lc9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(lc9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = lc9Var.c.iterator();
                while (it.hasNext()) {
                    i10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                rs.s(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
