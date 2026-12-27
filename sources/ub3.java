// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ub3 extends b0c implements w05 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub3(Object obj, p13 p13Var, byte b) {
        super(1, p13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hi0
    public final p13 create(p13 p13Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new ub3((a2b) obj, p13Var, (byte) 0);
            default:
                return new ub3((hd3) obj, p13Var, (byte) 1);
        }
    }

    @Override // w05
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        p13 p13Var = (p13) obj;
        switch (b) {
        }
        return ((ub3) create(p13Var)).invokeSuspend(rdeVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                rde rdeVar = rde.a;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                        return rdeVar;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                a2b a2bVar = (a2b) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) a2bVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = a2bVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    po6.o("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) a2bVar.e.getValue()).getAll().isEmpty()) {
                    Context context = a2bVar.c;
                    String str = a2bVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        y1b.a(context, str);
                    } else {
                        File file = new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str.concat(".xml"));
                        File file2 = new File(file.getPath() + ".bak");
                        file.delete();
                        file2.delete();
                    }
                }
                if (linkedHashSet != null) {
                    linkedHashSet.clear();
                }
                if (rdeVar == l23Var) {
                    return l23Var;
                }
                return rdeVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    q5h.b(obj);
                    this.b = true;
                    Object invoke = ((hd3) obj2).invoke(this);
                    return invoke == l23Var ? l23Var : invoke;
                }
                if (z2) {
                    q5h.b(obj);
                    return obj;
                }
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
