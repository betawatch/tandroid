// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c5c extends ka {
    public final /* synthetic */ e5c d;

    public c5c(e5c e5cVar) {
        this.d = e5cVar;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // cc9
    public final int b() {
        return this.d.d.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((d5c) this.d.d.get(i)).a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String M0;
        e5c e5cVar = this.d;
        ArrayList arrayList = e5cVar.d;
        if (((d5c) arrayList.get(i)).a == 2) {
            e3c e3cVar = (e3c) zc9Var.a;
            long j = e5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((d5c) arrayList.get(i)).c;
            ne0 ne0Var = e3cVar.b;
            qq4.q(ne0Var, tL_forumTopic, false, false, null);
            if (ne0Var != null && ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof pq4)) {
                ((pq4) ne0Var.getImageReceiver().t()).a(etb.w0(null, etb.c9, false));
            }
            e3cVar.c.setText(tL_forumTopic.title);
            TextView textView = e3cVar.d;
            fg7 s1 = fg7.s1(dgc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + pt7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? ue6.a0("NotificationsMutedForHint", null, 2131747614, ue6.c0(i2)) : ue6.M0(2131747615, null);
            } else {
                M0 = ue6.M0(2131747570, null);
            }
            textView.setText(M0);
            e3cVar.a = i == arrayList.size() - 1 || ((d5c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            xpb xpbVar = new xpb(viewGroup.getContext());
            xpbVar.o(R.drawable.msg_contact_add, ue6.M0(2131747637, null), true);
            xpbVar.g(etb.v6, etb.u6);
            cub.h(etb.d6, null, xpbVar);
            view = xpbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            e3c e3cVar = new e3c(context);
            ne0 ne0Var = new ne0(context);
            e3cVar.b = ne0Var;
            e3cVar.addView(ne0Var, vxe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            e3cVar.c = textView;
            nf4.x(textView, etb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            e3cVar.addView(textView, vxe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            e3cVar.d = textView2;
            cub.X(textView2, etb.y6, null);
            textView2.setTextSize(1, 14.0f);
            e3cVar.addView(textView2, vxe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            cub.h(etb.d6, null, e3cVar);
            view = e3cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    xpb xpbVar2 = new xpb(viewGroup.getContext());
                    xpbVar2.k(ue6.M0(2131747629, null), false);
                    xpbVar2.g(-1, etb.p7);
                    cub.h(etb.d6, null, xpbVar2);
                    view = xpbVar2;
                }
                return rw6.h(view2, view2, -1, -2);
            }
            view = new pha(viewGroup.getContext(), (nm9) null);
        }
        view2 = view;
        return rw6.h(view2, view2, -1, -2);
    }
}
