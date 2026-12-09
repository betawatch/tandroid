// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class g93 extends lob implements fv4 {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g93(Object obj, gz2 gz2Var, byte b) {
        super(1, gz2Var);
        this.a = b;
        this.c = obj;
    }

    @Override // yg0
    public final gz2 create(gz2 gz2Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                return new g93((tra) obj, gz2Var, (byte) 0);
            default:
                return new g93((ta3) obj, gz2Var, (byte) 1);
        }
    }

    @Override // fv4
    public final Object invoke(Object obj) {
        byte b = this.a;
        whc whcVar = whc.a;
        gz2 gz2Var = (gz2) obj;
        switch (b) {
        }
        return ((g93) create(gz2Var)).invokeSuspend(whcVar);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                whc whcVar = whc.a;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                        return whcVar;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                tra traVar = (tra) obj2;
                this.b = true;
                SharedPreferences.Editor edit = ((SharedPreferences) traVar.e.getValue()).edit();
                LinkedHashSet linkedHashSet = traVar.f;
                if (linkedHashSet == null) {
                    edit.clear();
                } else {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        edit.remove((String) it.next());
                    }
                }
                if (!edit.commit()) {
                    hu3.d("Unable to delete migrated keys from SharedPreferences.");
                    return null;
                }
                if (((SharedPreferences) traVar.e.getValue()).getAll().isEmpty()) {
                    Context context = traVar.c;
                    String str = traVar.d;
                    if (Build.VERSION.SDK_INT >= 24) {
                        rra.a(context, str);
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
                if (whcVar == c03Var) {
                    return c03Var;
                }
                return whcVar;
            default:
                boolean z2 = this.b;
                if (!z2) {
                    f7f.b(obj);
                    this.b = true;
                    Object invoke = ((ta3) obj2).invoke(this);
                    return invoke == c03Var ? c03Var : invoke;
                }
                if (z2) {
                    f7f.b(obj);
                    return obj;
                }
                bqb.d("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
