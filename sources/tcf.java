// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tcf extends p89 {
    public final /* synthetic */ byte a = 1;
    public int b;
    public final /* synthetic */ Object c;

    public tcf(qo0 qo0Var, int i) {
        this.c = qo0Var;
        this.b = i;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        l2g l2gVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (l2gVar = ((szf) ((qo0) this.c).c).r0) != null) {
                    l2gVar.a();
                    break;
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wcf wcfVar = (wcf) obj;
                ddf ddfVar = wcfVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > pm.M(96.0f)) {
                    View findFocus = ddfVar.findFocus();
                    if (findFocus == null) {
                        findFocus = ddfVar;
                    }
                    pm.x1(findFocus);
                }
                if (i2 != 0 && ddfVar.c()) {
                    wcfVar.n1 = ddfVar.getContentTopOffset();
                    wcfVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                szf szfVar = (szf) ((qo0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new eyf(szfVar, (byte) 9));
                    break;
                } else {
                    szfVar.S0();
                    break;
                }
        }
    }

    public tcf(wcf wcfVar) {
        this.c = wcfVar;
    }
}
