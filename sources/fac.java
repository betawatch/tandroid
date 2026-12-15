// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fac extends oa {
    public final /* synthetic */ hac d;

    public fac(hac hacVar) {
        this.d = hacVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 1 || i == 2 || i == 4;
    }

    @Override // jg9
    public final int b() {
        return this.d.d.size();
    }

    @Override // jg9
    public final int d(int i) {
        return ((gac) this.d.d.get(i)).a;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String M0;
        hac hacVar = this.d;
        ArrayList arrayList = hacVar.d;
        if (((gac) arrayList.get(i)).a == 2) {
            i8c i8cVar = (i8c) fh9Var.a;
            long j = hacVar.c;
            TLRPC.TL_forumTopic tL_forumTopic = ((gac) arrayList.get(i)).c;
            mf0 mf0Var = i8cVar.b;
            ps4.p(mf0Var, tL_forumTopic, false, false, null);
            if (mf0Var != null && mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().t() instanceof os4)) {
                ((os4) mf0Var.getImageReceiver().t()).a(eyb.v0(null, eyb.W8, false));
            }
            i8cVar.c.setText(tL_forumTopic.title);
            TextView textView = i8cVar.d;
            mj7 s1 = mj7.s1(glc.t0);
            long j2 = tL_forumTopic.id;
            if (s1.getMessagesController().p2(j, j2, null)) {
                int i2 = s1.Z3.getInt("notifyuntil_" + qx7.p(j, j2, false), 0);
                M0 = i2 >= s1.getConnectionsManager().getCurrentTime() ? ii6.a0("NotificationsMutedForHint", null, 2131747542, ii6.c0(i2)) : ii6.M0(2131747543, null);
            } else {
                M0 = ii6.M0(2131747498, null);
            }
            textView.setText(M0);
            i8cVar.a = i == arrayList.size() - 1 || ((gac) arrayList.get(i + 1)).a == 2;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2 = null;
        if (i == 1) {
            yub yubVar = new yub(viewGroup.getContext());
            yubVar.o(R.drawable.msg_contact_add, ii6.M0(2131747565, null), true);
            yubVar.g(eyb.p6, eyb.o6);
            gzb.h(eyb.X5, null, yubVar);
            view = yubVar;
        } else if (i == 2) {
            Context context = viewGroup.getContext();
            i8c i8cVar = new i8c(context);
            mf0 mf0Var = new mf0(context);
            i8cVar.b = mf0Var;
            i8cVar.addView(mf0Var, j3f.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            i8cVar.c = textView;
            zu2.s(textView, eyb.A6, null, 1, 16.0f);
            textView.setMaxLines(1);
            i8cVar.addView(textView, j3f.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
            TextView textView2 = new TextView(context);
            i8cVar.d = textView2;
            gzb.X(textView2, eyb.s6, null);
            textView2.setTextSize(1, 14.0f);
            i8cVar.addView(textView2, j3f.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
            gzb.h(eyb.X5, null, i8cVar);
            view = i8cVar;
        } else {
            if (i != 3) {
                if (i == 4) {
                    yub yubVar2 = new yub(viewGroup.getContext());
                    yubVar2.k(ii6.M0(2131747557, null), false);
                    yubVar2.g(-1, eyb.j7);
                    gzb.h(eyb.X5, null, yubVar2);
                    view = yubVar2;
                }
                return e37.h(view2, view2, -1, -2);
            }
            view = new ama(viewGroup.getContext(), (qs9) null);
        }
        view2 = view;
        return e37.h(view2, view2, -1, -2);
    }
}
