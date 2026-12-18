// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qic extends oa {
    public final /* synthetic */ sic d;

    public qic(sic sicVar) {
        this.d = sicVar;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // gn9
    public final int b() {
        return this.d.d.size();
    }

    @Override // gn9
    public final int d(int i) {
        return ((ric) this.d.d.get(i)).a;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        String M0;
        sic sicVar = this.d;
        ArrayList arrayList = sicVar.d;
        if (((ric) arrayList.get(i)).a == 2) {
            rgc rgcVar = (rgc) co9Var.a;
            long j = sicVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((ric) arrayList.get(i)).c;
            xf0 xf0Var = rgcVar.b;
            lw4.p(xf0Var, tL_forumTopic, false, false, null);
            if (xf0Var != null && xf0Var.getImageReceiver() != null && (xf0Var.getImageReceiver().s() instanceof kw4)) {
                ((kw4) xf0Var.getImageReceiver().s()).a(j6c.v0(null, j6c.W8, false));
            }
            rgcVar.c.setText(tL_forumTopic.title);
            TextView textView = rgcVar.d;
            ep7 s1 = ep7.s1(ztc.w0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.c4.getInt("notifyuntil_" + t38.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? on6.a0("NotificationsMutedForHint", null, 2131747506, on6.c0(i2)) : on6.M0(2131747507, null);
            } else {
                M0 = on6.M0(2131747462, null);
            }
            textView.setText(M0);
            rgcVar.a = i == arrayList.size() - 1 || ((ric) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            b3c b3cVar = new b3c(viewGroup.getContext());
            b3cVar.o(R.drawable.msg_contact_add, on6.M0(2131747529, null), true);
            b3cVar.g(j6c.p6, j6c.o6);
            m7c.h(j6c.X5, null, b3cVar);
            view = b3cVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            rgc rgcVar = new rgc(context);
            xf0 xf0Var = new xf0(context);
            rgcVar.b = xf0Var;
            rgcVar.addView(xf0Var, zdf.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            rgcVar.c = textView;
            nk4.w(textView, j6c.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            rgcVar.addView(textView, zdf.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            rgcVar.d = textView2;
            m7c.X(textView2, j6c.s6, null);
            textView2.setTextSize(1, 14.0f);
            rgcVar.addView(textView2, zdf.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            m7c.h(j6c.X5, null, rgcVar);
            view = rgcVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    b3c b3cVar2 = new b3c(viewGroup.getContext());
                    b3cVar2.k(on6.M0(2131747521, null), false);
                    b3cVar2.g(-1, j6c.j7);
                    m7c.h(j6c.X5, null, b3cVar2);
                    view = b3cVar2;
                }
                return ny6.g(view2, view2, -1, -2);
            }
            view = new aua(viewGroup.getContext(), (le9) null);
        }
        view2 = view;
        return ny6.g(view2, view2, -1, -2);
    }
}
