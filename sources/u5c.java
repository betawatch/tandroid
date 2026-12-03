// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class u5c extends la {
    public final /* synthetic */ w5c d;

    public u5c(w5c w5cVar) {
        this.d = w5cVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // rc9
    public final int b() {
        return this.d.d.size();
    }

    @Override // rc9
    public final int d(int i) {
        return ((v5c) this.d.d.get(i)).a;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        String M0;
        w5c w5cVar = this.d;
        ArrayList arrayList = w5cVar.d;
        if (((v5c) arrayList.get(i)).a == 2) {
            w3c w3cVar = (w3c) od9Var.a;
            long j = w5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((v5c) arrayList.get(i)).c;
            af0 af0Var = w3cVar.b;
            jr4.q(af0Var, tL_forumTopic, false, false, null);
            if (af0Var != null && af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof ir4)) {
                ((ir4) af0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
            }
            w3cVar.c.setText(tL_forumTopic.title);
            TextView textView = w3cVar.d;
            yg7 s1 = yg7.s1(xgc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + eu7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? of6.a0("NotificationsMutedForHint", null, 2131747614, of6.c0(i2)) : of6.M0(2131747615, null);
            } else {
                M0 = of6.M0(2131747570, null);
            }
            textView.setText(M0);
            w3cVar.a = i == arrayList.size() - 1 || ((v5c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            pqb pqbVar = new pqb(viewGroup.getContext());
            pqbVar.o(R.drawable.msg_contact_add, of6.M0(2131747637, null), true);
            pqbVar.g(wtb.v6, wtb.u6);
            uub.h(wtb.d6, null, pqbVar);
            view = pqbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            w3c w3cVar = new w3c(context);
            af0 af0Var = new af0(context);
            w3cVar.b = af0Var;
            w3cVar.addView(af0Var, sye.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            w3cVar.c = textView;
            ig4.w(textView, wtb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            w3cVar.addView(textView, sye.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            w3cVar.d = textView2;
            uub.X(textView2, wtb.y6, null);
            textView2.setTextSize(1, 14.0f);
            w3cVar.addView(textView2, sye.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            uub.h(wtb.d6, null, w3cVar);
            view = w3cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    pqb pqbVar2 = new pqb(viewGroup.getContext());
                    pqbVar2.k(of6.M0(2131747629, null), false);
                    pqbVar2.g(-1, wtb.p7);
                    uub.h(wtb.d6, null, pqbVar2);
                    view = pqbVar2;
                }
                return my6.h(view2, view2, -1, -2);
            }
            view = new eia(viewGroup.getContext(), (cn9) null);
        }
        view2 = view;
        return my6.h(view2, view2, -1, -2);
    }
}
