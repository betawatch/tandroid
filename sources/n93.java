// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class n93 extends lsb implements aw4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n93(Object obj, nz2 nz2Var, byte b) {
        super(1, nz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final nz2 create(nz2 nz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new n93((sua) obj, nz2Var, (byte) 0);
            default:
                return new n93((ab3) obj, nz2Var, (byte) 1);
        }
    }

    @Override // aw4
    public final Object invoke(Object obj) {
        byte b = this.a;
        emc emcVar = emc.a;
        nz2 nz2Var = (nz2) obj;
        switch (b) {
        }
        return ((n93) create(nz2Var)).invokeSuspend(emcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                emc emcVar = emc.a;
                if (z) {
                    if (z) {
                        jcf.b(obj);
                        return emcVar;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                sua suaVar = (sua) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) suaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = suaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    vi6.l("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) suaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = suaVar.c;
                    String str = suaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        qua.a(context, str);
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
                if (emcVar == j03Var) {
                    return j03Var;
                }
                return emcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    jcf.b(obj);
                    this.b = true;
                    Object invoke = ((ab3) obj2).invoke(this);
                    return invoke == j03Var ? j03Var : invoke;
                }
                if (z2) {
                    jcf.b(obj);
                    return obj;
                }
                cub.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
