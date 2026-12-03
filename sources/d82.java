// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class d82 implements s42 {
    public final /* synthetic */ qic a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ e c;

    public d82(d51 d51Var, qic qicVar, e eVar) {
        this.a = qicVar;
        this.b = d51Var;
        this.c = eVar;
    }

    @Override // s42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new im8((String) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // s42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new jm8((cda) arrayList.get(0)));
        }
        this.b.W(true);
    }

    @Override // s42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // s42
    public final void T() {
    }
}
