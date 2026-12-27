// default package

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eq9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public eq9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(eq9[] eq9VarArr) {
        if (eq9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[eq9VarArr.length];
        for (int i = 0; i < eq9VarArr.length; i++) {
            eq9 eq9Var = eq9VarArr[i];
            eq9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(eq9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(eq9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = eq9Var.c.iterator();
                while (it.hasNext()) {
                    z20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                te.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
