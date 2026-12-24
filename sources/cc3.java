// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cc3 extends i0c implements c15 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc3(Object obj, x13 x13Var, byte b) {
        super(1, x13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // ki0
    public final x13 create(x13 x13Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new cc3((i2b) obj, x13Var, (byte) 0);
            default:
                return new cc3((pd3) obj, x13Var, (byte) 1);
        }
    }

    @Override // c15
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        x13 x13Var = (x13) obj;
        switch (b) {
        }
        return ((cc3) create(x13Var)).invokeSuspend(nucVar);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                nuc nucVar = nuc.a;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                        return nucVar;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                i2b i2bVar = (i2b) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) i2bVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = i2bVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    wo6.o("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) i2bVar.e.getValue()).getAll().isEmpty()) {
                    Context context = i2bVar.c;
                    String str = i2bVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        g2b.a(context, str);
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
                if (nucVar == t23Var) {
                    return t23Var;
                }
                return nucVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    jmf.b(obj);
                    this.b = true;
                    Object invoke = ((pd3) obj2).invoke(this);
                    return invoke == t23Var ? t23Var : invoke;
                }
                if (z2) {
                    jmf.b(obj);
                    return obj;
                }
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
