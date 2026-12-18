// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sic extends e {
    public qic a;
    public bn9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 23));
        this.simpleActionBar.setTitle(on6.M0(2131747518, null));
        bn9 bn9Var = new bn9(context, null);
        this.b = bn9Var;
        bn9Var.y1();
        this.b.setSectionsDrawBackground(true);
        pg3 pg3Var = new pg3();
        pg3Var.C = false;
        pg3Var.m = false;
        this.b.setItemAnimator(pg3Var);
        this.b.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.b;
        qic qicVar = new qic(this);
        this.a = qicVar;
        bn9Var2.setAdapter(qicVar);
        this.b.setOnItemClickListener(new pic(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    public final void g0(int i) {
        h48 h48Var = getNotificationsController().k0;
        h48Var.getClass();
        String p = t38.p(this.c, i, true);
        h48Var.b().edit().remove("notify2_" + p).remove("custom_" + p).remove("notifyuntil_" + p).remove("content_preview_" + p).remove("silent_" + p).remove("stories_" + p).apply();
        TL_account.updateNotifySettings updatenotifysettings = new TL_account.updateNotifySettings();
        updatenotifysettings.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().j1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        updatenotifysettings.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(updatenotifysettings, new hi2((byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (this.isPaused || this.a == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        arrayList2.add(new ric(1, null));
        ArrayList l = getMessagesController().m4.l(-this.c);
        int i = 0;
        if (l != null) {
            int i2 = 0;
            while (i < l.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) l.get(i)).id))) {
                    arrayList2.add(new ric(2, (TLRPC.TL_forumTopic) l.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new ric(3, null));
            arrayList2.add(new ric(4, null));
        }
        arrayList2.add(new ric(3, null));
        qic qicVar = this.a;
        if (qicVar != null) {
            qicVar.E(arrayList, arrayList2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        h0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
