// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bye extends ma {
    public final /* synthetic */ dye d;

    public bye(dye dyeVar) {
        this.d = dyeVar;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // gh9
    public final int b() {
        return this.d.d.size();
    }

    @Override // gh9
    public final int d(int i) {
        return ((cye) this.d.d.get(i)).a;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        String M0;
        dye dyeVar = this.d;
        ArrayList arrayList = dyeVar.d;
        if (((cye) arrayList.get(i)).a == 2) {
            dwe dweVar = (dwe) ci9Var.a;
            long j = dyeVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((cye) arrayList.get(i)).c;
            cg0 cg0Var = dweVar.b;
            lt4.p(cg0Var, tL_forumTopic, false, false, null);
            if (cg0Var != null && cg0Var.getImageReceiver() != null && (cg0Var.getImageReceiver().s() instanceof kt4)) {
                ((kt4) cg0Var.getImageReceiver().s()).a(yle.v0(null, yle.W8, false));
            }
            dweVar.c.setText(tL_forumTopic.title);
            TextView textView = dweVar.d;
            mk7 w1 = mk7.w1(t9f.w0);
            long j2 = tL_forumTopic.id;
            if (w1.getMessagesController().t2(j, j2, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + dz7.p(j, j2, false), 0);
                M0 = i2 >= w1.getConnectionsManager().getCurrentTime() ? fj6.a0("NotificationsMutedForHint", null, 2131747432, fj6.c0(i2)) : fj6.M0(2131747433, null);
            } else {
                M0 = fj6.M0(2131747388, null);
            }
            textView.setText(M0);
            dweVar.a = i == arrayList.size() - 1 || ((cye) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            pie pieVar = new pie(viewGroup.getContext());
            pieVar.o(R.drawable.msg_contact_add, fj6.M0(2131747455, null), true);
            pieVar.g(yle.p6, yle.o6);
            ane.h(yle.X5, null, pieVar);
            view = pieVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            dwe dweVar = new dwe(context);
            cg0 cg0Var = new cg0(context);
            dweVar.b = cg0Var;
            dweVar.addView(cg0Var, euh.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            dweVar.c = textView;
            sh4.w(textView, yle.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            dweVar.addView(textView, euh.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            dweVar.d = textView2;
            ane.X(textView2, yle.s6, null);
            textView2.setTextSize(1, 14.0f);
            dweVar.addView(textView2, euh.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            ane.h(yle.X5, null, dweVar);
            view = dweVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    pie pieVar2 = new pie(viewGroup.getContext());
                    pieVar2.k(fj6.M0(2131747447, null), false);
                    pieVar2.g(-1, yle.j7);
                    ane.h(yle.X5, null, pieVar2);
                    view = pieVar2;
                }
                return zt6.i(view2, view2, -1, -2);
            }
            view = new tma(viewGroup.getContext(), (y69) null);
        }
        view2 = view;
        return zt6.i(view2, view2, -1, -2);
    }
}
