// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kjc extends oa {
    public final /* synthetic */ mjc d;

    public kjc(mjc mjcVar) {
        this.d = mjcVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // zn9
    public final int b() {
        return this.d.d.size();
    }

    @Override // zn9
    public final int d(int i) {
        return ((ljc) this.d.d.get(i)).a;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        String M0;
        mjc mjcVar = this.d;
        ArrayList arrayList = mjcVar.d;
        if (((ljc) arrayList.get(i)).a == 2) {
            nhc nhcVar = (nhc) vo9Var.a;
            long j = mjcVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((ljc) arrayList.get(i)).c;
            yg0 yg0Var = nhcVar.b;
            nx4.p(yg0Var, tL_forumTopic, false, false, null);
            if (yg0Var != null && yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof mx4)) {
                ((mx4) yg0Var.getImageReceiver().s()).a(d7c.v0(null, d7c.W8, false));
            }
            nhcVar.c.setText(tL_forumTopic.title);
            TextView textView = nhcVar.d;
            cq7 w1 = cq7.w1(yuc.w0);
            long j2 = tL_forumTopic.id;
            if (w1.getMessagesController().t2(j, j2, null)) {
                int i2 = w1.c4.getInt("notifyuntil_" + t48.p(j, j2, false), 0);
                M0 = i2 >= w1.getConnectionsManager().getCurrentTime() ? uo6.a0("NotificationsMutedForHint", null, 2131747465, uo6.c0(i2)) : uo6.M0(2131747466, null);
            } else {
                M0 = uo6.M0(2131747421, null);
            }
            textView.setText(M0);
            nhcVar.a = i == arrayList.size() - 1 || ((ljc) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            w3c w3cVar = new w3c(viewGroup.getContext());
            w3cVar.o(R.drawable.msg_contact_add, uo6.M0(2131747488, null), true);
            w3cVar.g(d7c.p6, d7c.o6);
            f8c.h(d7c.X5, null, w3cVar);
            view = w3cVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            nhc nhcVar = new nhc(context);
            yg0 yg0Var = new yg0(context);
            nhcVar.b = yg0Var;
            nhcVar.addView(yg0Var, eff.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            nhcVar.c = textView;
            pl4.w(textView, d7c.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            nhcVar.addView(textView, eff.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            nhcVar.d = textView2;
            f8c.X(textView2, d7c.s6, null);
            textView2.setTextSize(1, 14.0f);
            nhcVar.addView(textView2, eff.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            f8c.h(d7c.X5, null, nhcVar);
            view = nhcVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    w3c w3cVar2 = new w3c(viewGroup.getContext());
                    w3cVar2.k(uo6.M0(2131747480, null), false);
                    w3cVar2.g(-1, d7c.j7);
                    f8c.h(d7c.X5, null, w3cVar2);
                    view = w3cVar2;
                }
                return jz6.h(view2, view2, -1, -2);
            }
            view = new qua(viewGroup.getContext(), (hd9) null);
        }
        view2 = view;
        return jz6.h(view2, view2, -1, -2);
    }
}
