// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class p7c extends na {
    public final /* synthetic */ r7c d;

    public p7c(r7c r7cVar) {
        this.d = r7cVar;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // ie9
    public final int b() {
        return this.d.d.size();
    }

    @Override // ie9
    public final int d(int i) {
        return ((q7c) this.d.d.get(i)).a;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String M0;
        r7c r7cVar = this.d;
        ArrayList arrayList = r7cVar.d;
        if (((q7c) arrayList.get(i)).a == 2) {
            s5c s5cVar = (s5c) ef9Var.a;
            long j = r7cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((q7c) arrayList.get(i)).c;
            gf0 gf0Var = s5cVar.b;
            vr4.q(gf0Var, tL_forumTopic, false, false, null);
            if (gf0Var != null && gf0Var.getImageReceiver() != null && (gf0Var.getImageReceiver().t() instanceof ur4)) {
                ((ur4) gf0Var.getImageReceiver().t()).a(svb.x0(null, svb.c9, false));
            }
            s5cVar.c.setText(tL_forumTopic.title);
            TextView textView = s5cVar.d;
            qh7 s1 = qh7.s1(uic.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + xv7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? fg6.a0("NotificationsMutedForHint", null, 2131747575, fg6.c0(i2)) : fg6.M0(2131747576, null);
            } else {
                M0 = fg6.M0(2131747531, null);
            }
            textView.setText(M0);
            s5cVar.a = i == arrayList.size() - 1 || ((q7c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            ksb ksbVar = new ksb(viewGroup.getContext());
            ksbVar.o(R.drawable.msg_contact_add, fg6.M0(2131747598, null), true);
            ksbVar.g(svb.v6, svb.u6);
            qwb.h(svb.d6, null, ksbVar);
            view = ksbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            s5c s5cVar = new s5c(context);
            gf0 gf0Var = new gf0(context);
            s5cVar.b = gf0Var;
            s5cVar.addView(gf0Var, n0f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            s5cVar.c = textView;
            xg4.w(textView, svb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            s5cVar.addView(textView, n0f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            s5cVar.d = textView2;
            qwb.X(textView2, svb.y6, null);
            textView2.setTextSize(1, 14.0f);
            s5cVar.addView(textView2, n0f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            qwb.h(svb.d6, null, s5cVar);
            view = s5cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    ksb ksbVar2 = new ksb(viewGroup.getContext());
                    ksbVar2.k(fg6.M0(2131747590, null), false);
                    ksbVar2.g(-1, svb.p7);
                    qwb.h(svb.d6, null, ksbVar2);
                    view = ksbVar2;
                }
                return ez6.h(view2, view2, -1, -2);
            }
            view = new xja(viewGroup.getContext(), (to9) null);
        }
        view2 = view;
        return ez6.h(view2, view2, -1, -2);
    }
}
