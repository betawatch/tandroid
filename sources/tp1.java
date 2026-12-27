// default package

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp1 implements rx8, sp3 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tp1(qx1 qx1Var, boolean z, hh7 hh7Var, int i) {
        this.c = qx1Var;
        this.a = z;
        this.d = hh7Var;
        this.b = i;
    }

    @Override // sp3
    public final boolean I() {
        return false;
    }

    @Override // rx8
    public final void a(TLRPC.MessageMedia messageMedia) {
        int i;
        qx1 qx1Var = (qx1) this.c;
        hh7 hh7Var = (hh7) this.d;
        if (!this.a) {
            if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                TLRPC.MessageMedia messageMedia2 = hh7Var.k.media;
                if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                    ((TLRPC.TL_messageMediaToDo) messageMedia).completions = ((TLRPC.TL_messageMediaToDo) messageMedia2).completions;
                }
            }
            hh7Var.k.media = messageMedia;
            qx1Var.getSendMessagesHelper().s(hh7Var, null, null, null, null, null, null, null, false, false, null);
            return;
        }
        f2d f2dVar = new f2d();
        f2dVar.list = new ArrayList<>();
        f2dVar.peer = qx1Var.getMessagesController().n1(hh7.E0(hh7Var.k));
        f2dVar.msg_id = hh7Var.i1();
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
                i8c i8cVar = tL_messageMediaToDo.todo.list.get(i);
                if (i8cVar.id <= i3) {
                    i8cVar.id = i3 + 1;
                }
                f2dVar.list.add(i8cVar);
                i3 = Math.max(i3, i8cVar.id);
                i++;
            }
            TLRPC.MessageMedia messageMedia3 = hh7Var.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaToDo) {
                tL_messageMediaToDo.completions = ((TLRPC.TL_messageMediaToDo) messageMedia3).completions;
            }
        }
        hh7Var.k.media = messageMedia;
        qx1Var.getConnectionsManager().sendRequest(f2dVar, null);
    }

    @Override // sp3
    public final boolean s(yp3 yp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, h2e h2eVar) {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        String str = (String) this.d;
        String str2 = LaunchActivity.I1;
        long j = ((ls7) arrayList.get(0)).a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("scrollToTopOnResume", true);
        bundle.putBoolean("hasUrl", this.a);
        if (cm3.B(j)) {
            bundle.putInt("enc_id", (int) (4294967295L & j));
        } else if (cm3.D(j)) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        int i3 = this.b;
        if (!wp7.w1(i3).C(bundle, yp3Var, null, null)) {
            return true;
        }
        q28.f(i3).k(q28.s, new Object[0]);
        c57.e0(i3).V1(j, 0L, str, null, null, null, null, 0L, false, false, null);
        ww5 O = launchActivity.O();
        ((ActionBarLayout) O).U(new qx1(bundle), true, false);
        return true;
    }

    @Override // sp3
    public final boolean w(yp3 yp3Var) {
        return false;
    }

    public /* synthetic */ tp1(LaunchActivity launchActivity, boolean z, int i, String str) {
        this.c = launchActivity;
        this.a = z;
        this.b = i;
        this.d = str;
    }
}
