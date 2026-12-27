// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n2e extends e {
    public l2e a;
    public pn9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 22));
        this.simpleActionBar.setTitle(oo6.M0(2131747477, null));
        pn9 pn9Var = new pn9(context, null);
        this.b = pn9Var;
        pn9Var.z1();
        this.b.setSectionsDrawBackground(true);
        kh3 kh3Var = new kh3();
        kh3Var.C = false;
        kh3Var.m = false;
        this.b.setItemAnimator(kh3Var);
        this.b.setLayoutManager(new vh6());
        pn9 pn9Var2 = this.b;
        l2e l2eVar = new l2e(this);
        this.a = l2eVar;
        pn9Var2.setAdapter(l2eVar);
        this.b.setOnItemClickListener(new k2e(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        d58 d58Var = getNotificationsController().k0;
        d58Var.getClass();
        String p = o48.p(this.c, i, true);
        d58Var.b().edit().remove("notify2_" + p).remove("custom_" + p).remove("notifyuntil_" + p).remove("content_preview_" + p).remove("silent_" + p).remove("stories_" + p).apply();
        utc utcVar = new utc();
        utcVar.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().n1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        utcVar.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(utcVar, new bj2((byte) 0));
    }

    public final void i0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (this.isPaused || this.a == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        arrayList2.add(new m2e(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new m2e(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new m2e(3, null));
            arrayList2.add(new m2e(4, null));
        }
        arrayList2.add(new m2e(3, null));
        l2e l2eVar = this.a;
        if (l2eVar != null) {
            l2eVar.E(arrayList, arrayList2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        i0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
