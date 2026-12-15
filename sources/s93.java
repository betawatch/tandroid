// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class s93 extends zpb implements sv4 {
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
                return new s93((ysa) obj, qz2Var, (byte) 0);
            default:
                return new s93((fb3) obj, qz2Var, (byte) 1);
        }
    }

    @Override // sv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        qz2 qz2Var = (qz2) obj;
        switch (b) {
        }
        return ((s93) create(qz2Var)).invokeSuspend(mjcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                mjc mjcVar = mjc.a;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                        return mjcVar;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                ysa ysaVar = (ysa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) ysaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = ysaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    vu3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) ysaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = ysaVar.c;
                    String str = ysaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        wsa.a(context, str);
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
                if (mjcVar == m03Var) {
                    return m03Var;
                }
                return mjcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    a9f.b(obj);
                    this.b = true;
                    Object invoke = ((fb3) obj2).invoke(this);
                    return invoke == m03Var ? m03Var : invoke;
                }
                if (z2) {
                    a9f.b(obj);
                    return obj;
                }
                prb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
