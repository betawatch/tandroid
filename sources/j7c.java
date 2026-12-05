// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j7c extends la {
    public final /* synthetic */ l7c d;

    public j7c(l7c l7cVar) {
        this.d = l7cVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // yd9
    public final int b() {
        return this.d.d.size();
    }

    @Override // yd9
    public final int d(int i) {
        return ((k7c) this.d.d.get(i)).a;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        String M0;
        l7c l7cVar = this.d;
        ArrayList arrayList = l7cVar.d;
        if (((k7c) arrayList.get(i)).a == 2) {
            l5c l5cVar = (l5c) ue9Var.a;
            long j = l7cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((k7c) arrayList.get(i)).c;
            bf0 bf0Var = l5cVar.b;
            tr4.q(bf0Var, tL_forumTopic, false, false, null);
            if (bf0Var != null && bf0Var.getImageReceiver() != null && (bf0Var.getImageReceiver().t() instanceof sr4)) {
                ((sr4) bf0Var.getImageReceiver().t()).a(lvb.w0(null, lvb.c9, false));
            }
            l5cVar.c.setText(tL_forumTopic.title);
            TextView textView = l5cVar.d;
            kh7 s1 = kh7.s1(nic.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + qv7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? ag6.a0("NotificationsMutedForHint", null, 2131747574, ag6.c0(i2)) : ag6.M0(2131747575, null);
            } else {
                M0 = ag6.M0(2131747530, null);
            }
            textView.setText(M0);
            l5cVar.a = i == arrayList.size() - 1 || ((k7c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            dsb dsbVar = new dsb(viewGroup.getContext());
            dsbVar.o(R.drawable.msg_contact_add, ag6.M0(2131747597, null), true);
            dsbVar.g(lvb.v6, lvb.u6);
            jwb.h(lvb.d6, null, dsbVar);
            view = dsbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            l5c l5cVar = new l5c(context);
            bf0 bf0Var = new bf0(context);
            l5cVar.b = bf0Var;
            l5cVar.addView(bf0Var, j0f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            l5cVar.c = textView;
            tg4.x(textView, lvb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            l5cVar.addView(textView, j0f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            l5cVar.d = textView2;
            jwb.X(textView2, lvb.y6, null);
            textView2.setTextSize(1, 14.0f);
            l5cVar.addView(textView2, j0f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            jwb.h(lvb.d6, null, l5cVar);
            view = l5cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    dsb dsbVar2 = new dsb(viewGroup.getContext());
                    dsbVar2.k(ag6.M0(2131747589, null), false);
                    dsbVar2.g(-1, lvb.p7);
                    jwb.h(lvb.d6, null, dsbVar2);
                    view = dsbVar2;
                }
                return wx6.h(view2, view2, -1, -2);
            }
            view = new mja(viewGroup.getContext(), (io9) null);
        }
        view2 = view;
        return wx6.h(view2, view2, -1, -2);
    }
}
