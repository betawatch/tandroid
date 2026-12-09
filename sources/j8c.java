// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j8c extends oa {
    public final /* synthetic */ l8c d;

    public j8c(l8c l8cVar) {
        this.d = l8cVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // mf9
    public final int b() {
        return this.d.d.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((k8c) this.d.d.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        String M0;
        l8c l8cVar = this.d;
        ArrayList arrayList = l8cVar.d;
        if (((k8c) arrayList.get(i)).a == 2) {
            m6c m6cVar = (m6c) ig9Var.a;
            long j = l8cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((k8c) arrayList.get(i)).c;
            lf0 lf0Var = m6cVar.b;
            bs4.q(lf0Var, tL_forumTopic, false, false, null);
            if (lf0Var != null && lf0Var.getImageReceiver() != null && (lf0Var.getImageReceiver().t() instanceof as4)) {
                ((as4) lf0Var.getImageReceiver().t()).a(nwb.x0(null, nwb.c9, false));
            }
            m6cVar.c.setText(tL_forumTopic.title);
            TextView textView = m6cVar.d;
            xi7 s1 = xi7.s1(njc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + cx7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? kh6.a0("NotificationsMutedForHint", null, 2131747566, kh6.c0(i2)) : kh6.M0(2131747567, null);
            } else {
                M0 = kh6.M0(2131747522, null);
            }
            textView.setText(M0);
            m6cVar.a = i == arrayList.size() - 1 || ((k8c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            gtb gtbVar = new gtb(viewGroup.getContext());
            gtbVar.o(R.drawable.msg_contact_add, kh6.M0(2131747589, null), true);
            gtbVar.g(nwb.v6, nwb.u6);
            lxb.h(nwb.d6, null, gtbVar);
            view = gtbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            m6c m6cVar = new m6c(context);
            lf0 lf0Var = new lf0(context);
            m6cVar.b = lf0Var;
            m6cVar.addView(lf0Var, k1f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            m6cVar.c = textView;
            bh4.w(textView, nwb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            m6cVar.addView(textView, k1f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            m6cVar.d = textView2;
            lxb.X(textView2, nwb.y6, null);
            textView2.setTextSize(1, 14.0f);
            m6cVar.addView(textView2, k1f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            lxb.h(nwb.d6, null, m6cVar);
            view = m6cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    gtb gtbVar2 = new gtb(viewGroup.getContext());
                    gtbVar2.k(kh6.M0(2131747581, null), false);
                    gtbVar2.g(-1, nwb.p7);
                    lxb.h(nwb.d6, null, gtbVar2);
                    view = gtbVar2;
                }
                return j07.h(view2, view2, -1, -2);
            }
            view = new ska(viewGroup.getContext(), (op9) null);
        }
        view2 = view;
        return j07.h(view2, view2, -1, -2);
    }
}
