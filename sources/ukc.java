// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ukc extends oa {
    public final /* synthetic */ wkc d;

    public ukc(wkc wkcVar) {
        this.d = wkcVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // zo9
    public final int b() {
        return this.d.d.size();
    }

    @Override // zo9
    public final int d(int i) {
        return ((vkc) this.d.d.get(i)).a;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        String M0;
        wkc wkcVar = this.d;
        ArrayList arrayList = wkcVar.d;
        if (((vkc) arrayList.get(i)).a == 2) {
            xic xicVar = (xic) vp9Var.a;
            long j = wkcVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((vkc) arrayList.get(i)).c;
            yg0 yg0Var = xicVar.b;
            px4.p(yg0Var, tL_forumTopic, false, false, null);
            if (yg0Var != null && yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof ox4)) {
                ((ox4) yg0Var.getImageReceiver().s()).a(l8c.v0(null, l8c.W8, false));
            }
            xicVar.c.setText(tL_forumTopic.title);
            TextView textView = xicVar.d;
            pq7 v1 = pq7.v1(hwc.w0);
            long j2 = tL_forumTopic.id;
            if (v1.getMessagesController().s2(j, j2, null)) {
                int i2 = v1.c4.getInt("notifyuntil_" + h58.p(j, j2, false), 0);
                M0 = i2 >= v1.getConnectionsManager().getCurrentTime() ? xo6.a0("NotificationsMutedForHint", null, 2131747462, xo6.c0(i2)) : xo6.M0(2131747463, null);
            } else {
                M0 = xo6.M0(2131747418, null);
            }
            textView.setText(M0);
            xicVar.a = i == arrayList.size() - 1 || ((vkc) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            c5c c5cVar = new c5c(viewGroup.getContext());
            c5cVar.o(R.drawable.msg_contact_add, xo6.M0(2131747485, null), true);
            c5cVar.g(l8c.p6, l8c.o6);
            n9c.h(l8c.X5, null, c5cVar);
            view = c5cVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            xic xicVar = new xic(context);
            yg0 yg0Var = new yg0(context);
            xicVar.b = yg0Var;
            xicVar.addView(yg0Var, mgf.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            xicVar.c = textView;
            rl4.w(textView, l8c.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            xicVar.addView(textView, mgf.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            xicVar.d = textView2;
            n9c.X(textView2, l8c.s6, null);
            textView2.setTextSize(1, 14.0f);
            xicVar.addView(textView2, mgf.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            n9c.h(l8c.X5, null, xicVar);
            view = xicVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    c5c c5cVar2 = new c5c(viewGroup.getContext());
                    c5cVar2.k(xo6.M0(2131747477, null), false);
                    c5cVar2.g(-1, l8c.j7);
                    n9c.h(l8c.X5, null, c5cVar2);
                    view = c5cVar2;
                }
                return yz6.g(view2, view2, -1, -2);
            }
            view = new qva(viewGroup.getContext(), (dg9) null);
        }
        view2 = view;
        return yz6.g(view2, view2, -1, -2);
    }
}
