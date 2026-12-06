// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b93 extends pnb implements av4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b93(Object obj, bz2 bz2Var, byte b) {
        super(1, bz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // tg0
    public final bz2 create(bz2 bz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new b93((xqa) obj, bz2Var, (byte) 0);
            default:
                return new b93((oa3) obj, bz2Var, (byte) 1);
        }
    }

    @Override // av4
    public final Object invoke(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        bz2 bz2Var = (bz2) obj;
        switch (b) {
        }
        return ((b93) create(bz2Var)).invokeSuspend(chcVar);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                chc chcVar = chc.a;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                        return chcVar;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                xqa xqaVar = (xqa) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) xqaVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = xqaVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    du3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) xqaVar.e.getValue()).getAll().isEmpty()) {
                    Context context = xqaVar.c;
                    String str = xqaVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        vqa.a(context, str);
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
                if (chcVar == xz2Var) {
                    return xz2Var;
                }
                return chcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    i6f.b(obj);
                    this.b = true;
                    Object invoke = ((oa3) obj2).invoke(this);
                    return invoke == xz2Var ? xz2Var : invoke;
                }
                if (z2) {
                    i6f.b(obj);
                    return obj;
                }
                fpb.c("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
