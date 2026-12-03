// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo1 implements an8, ll3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bo1(bw1 bw1Var, boolean z, s87 s87Var, int i) {
        this.c = bw1Var;
        this.a = z;
        this.d = s87Var;
        this.b = i;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // an8
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        bw1 bw1Var = (bw1) this.c;
        s87 s87Var = (s87) this.d;
        if (!this.a) {
            if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.MessageMedia messageMedia2 = s87Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            s87Var.k.media = messageMedia;
            bw1Var.getSendMessagesHelper().s(s87Var, null, null, null, null, null, null, null, false, false, null);
            return;
        }
        TLRPC.TL_messages_appendTodoList tL_messages_appendTodoList = new TLRPC.TL_messages_appendTodoList();
        tL_messages_appendTodoList.peer = bw1Var.getMessagesController().j1(s87.B0(s87Var.k));
        tL_messages_appendTodoList.msg_id = s87Var.e1();
        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
            TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                i = this.b;
                if (i2 >= i) {
                    break;
                }
                i3 = Math.max(i3, tL_messageMediaToDo.todo.list.get(i2).id);
                i2++;
            }
            while (i < tL_messageMediaToDo.todo.list.size()) {
                TLRPC.TodoItem todoItem = tL_messageMediaToDo.todo.list.get(i);
                if (todoItem.id <= i3) {
                    todoItem.id = i3 + 1;
                }
                tL_messages_appendTodoList.list.add(todoItem);
                i3 = Math.max(i3, todoItem.id);
                i++;
            }
            TLRPC.MessageMedia messageMedia3 = s87Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        s87Var.k.media = messageMedia;
        bw1Var.getConnectionsManager().sendRequest(tL_messages_appendTodoList, null);
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.C1;
        long j = ((nj7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (uh3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (uh3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!yg7.s1(i3).C(bundle, rl3Var, null, null)) {
            return true;
        }
        ds7.f(i3).k(ds7.s, new Object[0]);
        gw6.d0(i3).U1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        qo5 N = launchActivity.N();
        ((ActionBarLayout) N).U(new bw1(bundle), true, false);
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }

    public /* synthetic */ bo1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
