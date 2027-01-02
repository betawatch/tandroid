// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class f63 extends sdb implements ns4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f63(Object obj, iw2 iw2Var, byte b) {
        super(1, iw2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hh0
    public final iw2 create(iw2 iw2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new f63((gha) obj, iw2Var, (byte) 0);
            default:
                return new f63((s73) obj, iw2Var, (byte) 1);
        }
    }

    @Override // ns4
    public final Object invoke(Object obj) {
        byte b = this.a;
        egf egfVar = egf.a;
        iw2 iw2Var = (iw2) obj;
        switch (b) {
        }
        return ((f63) create(iw2Var)).invokeSuspend(egfVar);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        dx2 dx2Var = dx2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                egf egfVar = egf.a;
                if (z) {
                    if (z) {
                        d8i.b(obj);
                        return egfVar;
                    }
                    fce.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d8i.b(obj);
                gha ghaVar = (gha) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) ghaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = ghaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    ld6.o("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) ghaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = ghaVar.c;
                    String str = ghaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        eha.a(context, str);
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
                if (egfVar == dx2Var) {
                    return dx2Var;
                }
                return egfVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    d8i.b(obj);
                    this.b = true;
                    Object invoke = ((s73) obj2).invoke(this);
                    return invoke == dx2Var ? dx2Var : invoke;
                }
                if (z2) {
                    d8i.b(obj);
                    return obj;
                }
                fce.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
