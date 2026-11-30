// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v3c extends la {
    public final /* synthetic */ x3c d;

    public v3c(x3c x3cVar) {
        this.d = x3cVar;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // xa9
    public final int b() {
        return this.d.d.size();
    }

    @Override // xa9
    public final int d(int i) {
        return ((w3c) this.d.d.get(i)).a;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        String M0;
        x3c x3cVar = this.d;
        ArrayList arrayList = x3cVar.d;
        if (((w3c) arrayList.get(i)).a == 2) {
            v1c v1cVar = (v1c) ub9Var.a;
            long j = x3cVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((w3c) arrayList.get(i)).c;
            de0 de0Var = v1cVar.b;
            up4.q(de0Var, tL_forumTopic, false, false, null);
            if (de0Var != null && de0Var.getImageReceiver() != null && (de0Var.getImageReceiver().t() instanceof tp4)) {
                ((tp4) de0Var.getImageReceiver().t()).a(xrb.w0(null, xrb.c9, false));
            }
            v1cVar.c.setText(tL_forumTopic.title);
            TextView textView = v1cVar.d;
            ef7 s1 = ef7.s1(wec.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.X3.getInt("notifyuntil_" + ls7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? xd6.a0("NotificationsMutedForHint", null, 2131747619, xd6.c0(i2)) : xd6.M0(2131747620, null);
            } else {
                M0 = xd6.M0(2131747575, null);
            }
            textView.setText(M0);
            v1cVar.a = i == arrayList.size() - 1 || ((w3c) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            pob pobVar = new pob(viewGroup.getContext());
            pobVar.o(R.drawable.msg_contact_add, xd6.M0(2131747642, null), true);
            pobVar.g(xrb.v6, xrb.u6);
            vsb.h(xrb.d6, null, pobVar);
            view = pobVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            v1c v1cVar = new v1c(context);
            de0 de0Var = new de0(context);
            v1cVar.b = de0Var;
            v1cVar.addView(de0Var, rwe.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            v1cVar.c = textView;
            se4.x(textView, xrb.G6, null, 1, 16.0f);
            textView.setMaxLines(1);
            v1cVar.addView(textView, rwe.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            v1cVar.d = textView2;
            vsb.X(textView2, xrb.y6, null);
            textView2.setTextSize(1, 14.0f);
            v1cVar.addView(textView2, rwe.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            vsb.h(xrb.d6, null, v1cVar);
            view = v1cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    pob pobVar2 = new pob(viewGroup.getContext());
                    pobVar2.k(xd6.M0(2131747634, null), false);
                    pobVar2.g(-1, xrb.p7);
                    vsb.h(xrb.d6, null, pobVar2);
                    view = pobVar2;
                }
                return uv6.h(view2, view2, -1, -2);
            }
            view = new kga(viewGroup.getContext(), (jl9) null);
        }
        view2 = view;
        return uv6.h(view2, view2, -1, -2);
    }
}
