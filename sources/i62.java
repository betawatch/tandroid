// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i62 implements b32 {
    public final /* synthetic */ xjf a;
    public final /* synthetic */ f51 b;
    public final /* synthetic */ e c;

    public i62(xjf xjfVar, f51 f51Var, e eVar) {
        this.a = xjfVar;
        this.b = f51Var;
        this.c = eVar;
    }

    @Override // b32
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // b32
    public final void h(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new rj8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // b32
    public final void i(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new sj8((t6a) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override // b32
    public final void Z() {
    }
}
