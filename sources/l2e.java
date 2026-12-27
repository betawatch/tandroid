// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l2e extends oa {
    public final /* synthetic */ n2e d;

    public l2e(n2e n2eVar) {
        this.d = n2eVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // un9
    public final int b() {
        return this.d.d.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((m2e) this.d.d.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String M0;
        n2e n2eVar = this.d;
        ArrayList arrayList = n2eVar.d;
        if (((m2e) arrayList.get(i)).a == 2) {
            o0e o0eVar = (o0e) qo9Var.a;
            long j = n2eVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((m2e) arrayList.get(i)).c;
            vg0 vg0Var = o0eVar.b;
            ix4.p(vg0Var, tL_forumTopic, false, false, null);
            if (vg0Var != null && vg0Var.getImageReceiver() != null && (vg0Var.getImageReceiver().s() instanceof hx4)) {
                ((hx4) vg0Var.getImageReceiver().s()).a(fqd.v0(null, fqd.W8, false));
            }
            o0eVar.c.setText(tL_forumTopic.title);
            TextView textView = o0eVar.d;
            wp7 w1 = wp7.w1(aee.w0);
            long j2 = tL_forumTopic.id;
            if (w1.getMessagesController().t2(j, j2, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + o48.p(j, j2, false), 0);
                M0 = i2 >= w1.getConnectionsManager().getCurrentTime() ? oo6.a0("NotificationsMutedForHint", null, 2131747465, oo6.c0(i2)) : oo6.M0(2131747466, null);
            } else {
                M0 = oo6.M0(2131747421, null);
            }
            textView.setText(M0);
            o0eVar.a = i == arrayList.size() - 1 || ((m2e) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            ymd ymdVar = new ymd(viewGroup.getContext());
            ymdVar.o(R.drawable.msg_contact_add, oo6.M0(2131747488, null), true);
            ymdVar.g(fqd.p6, fqd.o6);
            hrd.h(fqd.X5, null, ymdVar);
            view = ymdVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            o0e o0eVar = new o0e(context);
            vg0 vg0Var = new vg0(context);
            o0eVar.b = vg0Var;
            o0eVar.addView(vg0Var, hyg.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            o0eVar.c = textView;
            jl4.w(textView, fqd.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            o0eVar.addView(textView, hyg.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            o0eVar.d = textView2;
            hrd.X(textView2, fqd.s6, null);
            textView2.setTextSize(1, 14.0f);
            o0eVar.addView(textView2, hyg.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            hrd.h(fqd.X5, null, o0eVar);
            view = o0eVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    ymd ymdVar2 = new ymd(viewGroup.getContext());
                    ymdVar2.k(oo6.M0(2131747480, null), false);
                    ymdVar2.g(-1, fqd.j7);
                    hrd.h(fqd.X5, null, ymdVar2);
                    view = ymdVar2;
                }
                return cz6.h(view2, view2, -1, -2);
            }
            view = new iua(viewGroup.getContext(), (dd9) null);
        }
        view2 = view;
        return cz6.h(view2, view2, -1, -2);
    }
}
