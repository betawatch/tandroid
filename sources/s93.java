// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class s93 extends dqb implements tv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s93(Object obj, qz2 qz2Var, byte b) {
        super(1, qz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new s93((zsa) obj, qz2Var, (byte) 0);
            default:
                return new s93((fb3) obj, qz2Var, (byte) 1);
        }
    }

    @Override // tv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
        }
        return ((s93) create(qz2Var)).invokeSuspend(ojcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                ojc ojcVar = ojc.a;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                        return ojcVar;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                zsa zsaVar = (zsa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) zsaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = zsaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    wu3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) zsaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = zsaVar.c;
                    String str = zsaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        xsa.a(context, str);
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
                if (ojcVar == m03Var) {
                    return m03Var;
                }
                return ojcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    c9f.b(obj);
                    this.b = true;
                    Object invoke = ((fb3) obj2).invoke(this);
                    return invoke == m03Var ? m03Var : invoke;
                }
                if (z2) {
                    c9f.b(obj);
                    return obj;
                }
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
