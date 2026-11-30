// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o2c extends ka {
    public final /* synthetic */ q2c d;

    public o2c(q2c q2cVar) {
        this.d = q2cVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // r99
    public final int b() {
        return this.d.d.size();
    }

    @Override // r99
    public final int d(int i) {
        return ((p2c) this.d.d.get(i)).a;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String M0;
        q2c q2cVar = this.d;
        ArrayList arrayList = q2cVar.d;
        if (((p2c) arrayList.get(i)).a == 2) {
            o0c o0cVar = (o0c) na9Var.a;
            long j = q2cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((p2c) arrayList.get(i)).c;
            de0 de0Var = o0cVar.b;
            pp4.q(de0Var, tL_forumTopic, false, false, null);
            if (de0Var != null && de0Var.getImageReceiver() != null && (de0Var.getImageReceiver().t() instanceof op4)) {
                ((op4) de0Var.getImageReceiver().t()).a(pqb.w0(null, pqb.c9, false));
            }
            o0cVar.c.setText(tL_forumTopic.title);
            TextView textView = o0cVar.d;
            ce7 s1 = ce7.s1(pdc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + dr7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? sc6.a0("NotificationsMutedForHint", null, 2131747619, sc6.c0(i2)) : sc6.M0(2131747620, null);
            } else {
                M0 = sc6.M0(2131747575, null);
            }
            textView.setText(M0);
            o0cVar.a = i == arrayList.size() - 1 || ((p2c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            hnb hnbVar = new hnb(viewGroup.getContext());
            hnbVar.o(R.drawable.msg_contact_add, sc6.M0(2131747642, null), true);
            hnbVar.g(pqb.v6, pqb.u6);
            nrb.h(pqb.d6, null, hnbVar);
            view = hnbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            o0c o0cVar = new o0c(context);
            de0 de0Var = new de0(context);
            o0cVar.b = de0Var;
            o0cVar.addView(de0Var, que.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            o0cVar.c = textView;
            me4.w(textView, pqb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            o0cVar.addView(textView, que.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            o0cVar.d = textView2;
            nrb.X(textView2, pqb.y6, null);
            textView2.setTextSize(1, 14.0f);
            o0cVar.addView(textView2, que.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            nrb.h(pqb.d6, null, o0cVar);
            view = o0cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    hnb hnbVar2 = new hnb(viewGroup.getContext());
                    hnbVar2.k(sc6.M0(2131747634, null), false);
                    hnbVar2.g(-1, pqb.p7);
                    nrb.h(pqb.d6, null, hnbVar2);
                    view = hnbVar2;
                }
                return uv6.h(view2, view2, -1, -2);
            }
            view = new efa(viewGroup.getContext(), (ck9) null);
        }
        view2 = view;
        return uv6.h(view2, view2, -1, -2);
    }
}
