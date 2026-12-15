// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hac extends oa {
    public final /* synthetic */ jac d;

    public hac(jac jacVar) {
        this.d = jacVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // lg9
    public final int b() {
        return this.d.d.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((iac) this.d.d.get(i)).a;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String M0;
        jac jacVar = this.d;
        ArrayList arrayList = jacVar.d;
        if (((iac) arrayList.get(i)).a == 2) {
            k8c k8cVar = (k8c) hh9Var.a;
            long j = jacVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((iac) arrayList.get(i)).c;
            mf0 mf0Var = k8cVar.b;
            ps4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof os4)) {
                ((os4) mf0Var.getImageReceiver().t()).a(gyb.v0(null, gyb.W8, false));
            }
            k8cVar.c.setText(tL_forumTopic.title);
            TextView textView = k8cVar.d;
            oj7 s1 = oj7.s1(ilc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + sx7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? ki6.a0("NotificationsMutedForHint", null, 2131747542, ki6.c0(i2)) : ki6.M0(2131747543, null);
            } else {
                M0 = ki6.M0(2131747498, null);
            }
            textView.setText(M0);
            k8cVar.a = i == arrayList.size() - 1 || ((iac) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            avb avbVar = new avb(viewGroup.getContext());
            avbVar.o(R.drawable.msg_contact_add, ki6.M0(2131747565, null), true);
            avbVar.g(gyb.p6, gyb.o6);
            izb.h(gyb.X5, null, avbVar);
            view = avbVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            k8c k8cVar = new k8c(context);
            mf0 mf0Var = new mf0(context);
            k8cVar.b = mf0Var;
            k8cVar.addView(mf0Var, l3f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            k8cVar.c = textView;
            zu2.s(textView, gyb.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            k8cVar.addView(textView, l3f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            k8cVar.d = textView2;
            izb.X(textView2, gyb.s6, null);
            textView2.setTextSize(1, 14.0f);
            k8cVar.addView(textView2, l3f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            izb.h(gyb.X5, null, k8cVar);
            view = k8cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    avb avbVar2 = new avb(viewGroup.getContext());
                    avbVar2.k(ki6.M0(2131747557, null), false);
                    avbVar2.g(-1, gyb.j7);
                    izb.h(gyb.X5, null, avbVar2);
                    view = avbVar2;
                }
                return g37.h(view2, view2, -1, -2);
            }
            view = new cma(viewGroup.getContext(), (ss9) null);
        }
        view2 = view;
        return g37.h(view2, view2, -1, -2);
    }
}
