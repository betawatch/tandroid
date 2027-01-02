// default package

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class na9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public na9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(na9[] na9VarArr) {
        if (na9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[na9VarArr.length];
        for (int i = 0; i < na9VarArr.length; i++) {
            na9 na9Var = na9VarArr[i];
            na9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(na9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(na9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = na9Var.c.iterator();
                while (it.hasNext()) {
                    e20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                re.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
