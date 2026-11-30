// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements gl8, ak3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cn1(cv1 cv1Var, boolean z, a77 a77Var, int i) {
        this.c = cv1Var;
        this.a = z;
        this.d = a77Var;
        this.b = i;
    }

    @Override // ak3
    public final boolean E() {
        return false;
    }

    @Override // gl8
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        cv1 cv1Var = (cv1) this.c;
        a77 a77Var = (a77) this.d;
        if (!this.a) {
            if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.MessageMedia messageMedia2 = a77Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            a77Var.k.media = messageMedia;
            cv1Var.getSendMessagesHelper().s(a77Var, null, null, null, null, null, null, null, false, false, null);
            return;
        }
        TLRPC.TL_messages_appendTodoList tL_messages_appendTodoList = new TLRPC.TL_messages_appendTodoList();
        tL_messages_appendTodoList.peer = cv1Var.getMessagesController().j1(a77.B0(a77Var.k));
        tL_messages_appendTodoList.msg_id = a77Var.e1();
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
            TLRPC.MessageMedia messageMedia3 = a77Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        a77Var.k.media = messageMedia;
        cv1Var.getConnectionsManager().sendRequest(tL_messages_appendTodoList, null);
    }

    @Override // ak3
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.C1;
        long j = ((th7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (ig3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (ig3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!ef7.s1(i3).C(bundle, gk3Var, null, null)) {
            return true;
        }
        lq7.f(i3).k(lq7.s, new Object[0]);
        qu6.d0(i3).U1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        zm5 N = launchActivity.N();
        ((ActionBarLayout) N).U(new cv1(bundle), true, false);
        return true;
    }

    @Override // ak3
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    public /* synthetic */ cn1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
