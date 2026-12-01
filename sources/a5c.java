// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class a5c extends ka {
    public final /* synthetic */ c5c d;

    public a5c(c5c c5cVar) {
        this.d = c5cVar;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // bc9
    public final int b() {
        return this.d.d.size();
    }

    @Override // bc9
    public final int d(int i) {
        return ((b5c) this.d.d.get(i)).a;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        String M0;
        c5c c5cVar = this.d;
        ArrayList arrayList = c5cVar.d;
        if (((b5c) arrayList.get(i)).a == 2) {
            c3c c3cVar = (c3c) yc9Var.a;
            long j = c5cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((b5c) arrayList.get(i)).c;
            ne0 ne0Var = c3cVar.b;
            rq4.q(ne0Var, tL_forumTopic, false, false, null);
            if (ne0Var != null && ne0Var.getImageReceiver() != null && (ne0Var.getImageReceiver().t() instanceof qq4)) {
                ((qq4) ne0Var.getImageReceiver().t()).a(ctb.w0(null, ctb.c9, false));
            }
            c3cVar.c.setText(tL_forumTopic.title);
            TextView textView = c3cVar.d;
            fg7 s1 = fg7.s1(bgc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + ot7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? ve6.a0("NotificationsMutedForHint", null, 2131747619, ve6.c0(i2)) : ve6.M0(2131747620, null);
            } else {
                M0 = ve6.M0(2131747575, null);
            }
            textView.setText(M0);
            c3cVar.a = i == arrayList.size() - 1 || ((b5c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            vpb vpbVar = new vpb(viewGroup.getContext());
            vpbVar.o(R.drawable.msg_contact_add, ve6.M0(2131747642, null), true);
            vpbVar.g(ctb.v6, ctb.u6);
            aub.h(ctb.d6, null, vpbVar);
            view = vpbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            c3c c3cVar = new c3c(context);
            ne0 ne0Var = new ne0(context);
            c3cVar.b = ne0Var;
            c3cVar.addView(ne0Var, uxe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            c3cVar.c = textView;
            of4.x(textView, ctb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            c3cVar.addView(textView, uxe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            c3cVar.d = textView2;
            aub.X(textView2, ctb.y6, null);
            textView2.setTextSize(1, 14.0f);
            c3cVar.addView(textView2, uxe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            aub.h(ctb.d6, null, c3cVar);
            view = c3cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    vpb vpbVar2 = new vpb(viewGroup.getContext());
                    vpbVar2.k(ve6.M0(2131747634, null), false);
                    vpbVar2.g(-1, ctb.p7);
                    aub.h(ctb.d6, null, vpbVar2);
                    view = vpbVar2;
                }
                return sw6.h(view2, view2, -1, -2);
            }
            view = new oha(viewGroup.getContext(), (mm9) null);
        }
        view2 = view;
        return sw6.h(view2, view2, -1, -2);
    }
}
