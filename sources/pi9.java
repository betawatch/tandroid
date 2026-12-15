// default package

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pi9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public pi9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(pi9[] pi9VarArr) {
        if (pi9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[pi9VarArr.length];
        for (int i = 0; i < pi9VarArr.length; i++) {
            pi9 pi9Var = pi9VarArr[i];
            pi9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(pi9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(pi9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = pi9Var.c.iterator();
                while (it.hasNext()) {
                    q10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                td.t(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
