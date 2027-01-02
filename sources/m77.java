// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m77 extends gza {
    public final /* synthetic */ st w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m77(st stVar, Context context, int i, fh0 fh0Var, ave aveVar) {
        super(context, i, fh0Var, aveVar);
        this.w = stVar;
    }

    @Override // gza
    public final void c() {
        int i;
        int i2;
        int i3;
        o77 o77Var = (o77) this.w.e;
        if (this.r.c <= 0) {
            performClick();
            gh0 gh0Var = this.b;
            if (gh0Var.x0.K) {
                long selectedDate = gh0Var.getSelectedDate();
                hza hzaVar = this.r;
                if (this.s == 4) {
                    hzaVar.e = new roa(hzaVar.d, selectedDate);
                    g(false);
                    return;
                }
                if (hzaVar.g == null) {
                    return;
                }
                f();
                String str = this.r.g + "_" + selectedDate;
                el1 el1Var = (el1) o77Var.w.j(str);
                if (el1Var != null) {
                    this.r.e = el1Var;
                    g(false);
                    return;
                }
                vle vleVar = new vle();
                vleVar.token = this.r.g;
                if (selectedDate != 0) {
                    vleVar.x = selectedDate;
                    vleVar.flags |= 1;
                }
                py pyVar = new py();
                o77Var.x = pyVar;
                o77Var.f.getClass();
                pyVar.a = RecyclerView.U(this);
                gh0Var.x0.d(true, false);
                i = ((e) o77Var).currentAccount;
                int sendRequest = ConnectionsManager.getInstance(i).sendRequest(vleVar, new y95(this, str, pyVar, (byte) 18), null, null, 0, o77Var.a.stats_dc, 1, true);
                i2 = ((e) o77Var).currentAccount;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                i3 = ((e) o77Var).classGuid;
                connectionsManager.bindRequestToGuid(sendRequest, i3);
            }
        }
    }

    @Override // gza
    public final void f() {
        o77 o77Var = (o77) this.w.e;
        py pyVar = o77Var.x;
        if (pyVar != null) {
            pyVar.b = true;
        }
        int childCount = o77Var.f.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = o77Var.f.getChildAt(i);
            if (childAt instanceof gza) {
                ((gza) childAt).b.x0.d(false, true);
            }
        }
    }
}
