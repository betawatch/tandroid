// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
