// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dac extends oa {
    public final /* synthetic */ fac d;

    public dac(fac facVar) {
        this.d = facVar;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // ig9
    public final int b() {
        return this.d.d.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((eac) this.d.d.get(i)).a;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        String M0;
        fac facVar = this.d;
        ArrayList arrayList = facVar.d;
        if (((eac) arrayList.get(i)).a == 2) {
            g8c g8cVar = (g8c) eh9Var.a;
            long j = facVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((eac) arrayList.get(i)).c;
            mf0 mf0Var = g8cVar.b;
            os4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof ns4)) {
                ((ns4) mf0Var.getImageReceiver().t()).a(cyb.v0(null, cyb.W8, false));
            }
            g8cVar.c.setText(tL_forumTopic.title);
            TextView textView = g8cVar.d;
            lj7 s1 = lj7.s1(dlc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + px7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? hi6.a0("NotificationsMutedForHint", null, 2131747542, hi6.c0(i2)) : hi6.M0(2131747543, null);
            } else {
                M0 = hi6.M0(2131747498, null);
            }
            textView.setText(M0);
            g8cVar.a = i == arrayList.size() - 1 || ((eac) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            wub wubVar = new wub(viewGroup.getContext());
            wubVar.o(R.drawable.msg_contact_add, hi6.M0(2131747565, null), true);
            wubVar.g(cyb.p6, cyb.o6);
            ezb.h(cyb.X5, null, wubVar);
            view = wubVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            g8c g8cVar = new g8c(context);
            mf0 mf0Var = new mf0(context);
            g8cVar.b = mf0Var;
            g8cVar.addView(mf0Var, h3f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            g8cVar.c = textView;
            zu2.s(textView, cyb.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            g8cVar.addView(textView, h3f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            g8cVar.d = textView2;
            ezb.X(textView2, cyb.s6, null);
            textView2.setTextSize(1, 14.0f);
            g8cVar.addView(textView2, h3f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            ezb.h(cyb.X5, null, g8cVar);
            view = g8cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    wub wubVar2 = new wub(viewGroup.getContext());
                    wubVar2.k(hi6.M0(2131747557, null), false);
                    wubVar2.g(-1, cyb.j7);
                    ezb.h(cyb.X5, null, wubVar2);
                    view = wubVar2;
                }
                return d37.h(view2, view2, -1, -2);
            }
            view = new zla(viewGroup.getContext(), (ps9) null);
        }
        view2 = view;
        return d37.h(view2, view2, -1, -2);
    }
}
