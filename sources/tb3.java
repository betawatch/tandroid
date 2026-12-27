// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tb3 extends uyb implements v05 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tb3(Object obj, o13 o13Var, byte b) {
        super(1, o13Var);
        this.a = b;
        this.c = obj;
    }

    @Override // hi0
    public final o13 create(o13 o13Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new tb3((b1b) obj, o13Var, (byte) 0);
            default:
                return new tb3((gd3) obj, o13Var, (byte) 1);
        }
    }

    @Override // v05
    public final Object invoke(Object obj) {
        byte b = this.a;
        fce fceVar = fce.a;
        o13 o13Var = (o13) obj;
        switch (b) {
        }
        return ((tb3) create(o13Var)).invokeSuspend(fceVar);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        k23 k23Var = k23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                fce fceVar = fce.a;
                if (z) {
                    if (z) {
                        c4h.b(obj);
                        return fceVar;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c4h.b(obj);
                b1b b1bVar = (b1b) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) b1bVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = b1bVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    av3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) b1bVar.e.getValue()).getAll().isEmpty()) {
                    Context context = b1bVar.c;
                    String str = b1bVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        z0b.a(context, str);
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
                if (fceVar == k23Var) {
                    return k23Var;
                }
                return fceVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    c4h.b(obj);
                    this.b = true;
                    Object invoke = ((gd3) obj2).invoke(this);
                    return invoke == k23Var ? k23Var : invoke;
                }
                if (z2) {
                    c4h.b(obj);
                    return obj;
                }
                ujd.b("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
