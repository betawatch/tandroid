// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp8 implements wv4, q79, le5 {
    public final /* synthetic */ up8 a;

    public /* synthetic */ tp8(up8 up8Var) {
        this.a = up8Var;
    }

    @Override // le5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.g0();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        up8 up8Var = this.a;
        if (i < up8Var.r || i >= up8Var.s) {
            return false;
        }
        if (!up8Var.H) {
            throw null;
        }
        up8Var.e0(Long.valueOf(up8Var.getMessagesController().C0.keyAt(i - up8Var.r)), view);
        return true;
    }

    @Override // wv4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(eve.q1(0.12f, eve.v0(null, eve.j7, false)));
        }
        return null;
    }
}
