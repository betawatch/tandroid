// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class d8c extends na {
    public final /* synthetic */ f8c d;

    public d8c(f8c f8cVar) {
        this.d = f8cVar;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // df9
    public final int b() {
        return this.d.d.size();
    }

    @Override // df9
    public final int d(int i) {
        return ((e8c) this.d.d.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        String M0;
        f8c f8cVar = this.d;
        ArrayList arrayList = f8cVar.d;
        if (((e8c) arrayList.get(i)).a == 2) {
            g6c g6cVar = (g6c) zf9Var.a;
            long j = f8cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((e8c) arrayList.get(i)).c;
            lf0 lf0Var = g6cVar.b;
            zr4.q(lf0Var, tL_forumTopic, false, false, null);
            if (lf0Var != null && lf0Var.getImageReceiver() != null && (lf0Var.getImageReceiver().t() instanceof yr4)) {
                ((yr4) lf0Var.getImageReceiver().t()).a(jwb.x0(null, jwb.c9, false));
            }
            g6cVar.c.setText(tL_forumTopic.title);
            TextView textView = g6cVar.d;
            li7 s1 = li7.s1(djc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + pw7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? jh6.a0("NotificationsMutedForHint", null, 2131747558, jh6.c0(i2)) : jh6.M0(2131747559, null);
            } else {
                M0 = jh6.M0(2131747514, null);
            }
            textView.setText(M0);
            g6cVar.a = i == arrayList.size() - 1 || ((e8c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            btb btbVar = new btb(viewGroup.getContext());
            btbVar.o(R.drawable.msg_contact_add, jh6.M0(2131747581, null), true);
            btbVar.g(jwb.v6, jwb.u6);
            hxb.h(jwb.d6, null, btbVar);
            view = btbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            g6c g6cVar = new g6c(context);
            lf0 lf0Var = new lf0(context);
            g6cVar.b = lf0Var;
            g6cVar.addView(lf0Var, b1f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            g6cVar.c = textView;
            ah4.w(textView, jwb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            g6cVar.addView(textView, b1f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            g6cVar.d = textView2;
            hxb.X(textView2, jwb.y6, null);
            textView2.setTextSize(1, 14.0f);
            g6cVar.addView(textView2, b1f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            hxb.h(jwb.d6, null, g6cVar);
            view = g6cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    btb btbVar2 = new btb(viewGroup.getContext());
                    btbVar2.k(jh6.M0(2131747573, null), false);
                    btbVar2.g(-1, jwb.p7);
                    hxb.h(jwb.d6, null, btbVar2);
                    view = btbVar2;
                }
                return xz6.h(view2, view2, -1, -2);
            }
            view = new mka(viewGroup.getContext(), (gp9) null);
        }
        view2 = view;
        return xz6.h(view2, view2, -1, -2);
    }
}
