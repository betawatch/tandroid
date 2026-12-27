// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a4e extends e {
    public y3e a;
    public oo9 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 23));
        this.simpleActionBar.setTitle(qo6.M0(2131747477, null));
        oo9 oo9Var = new oo9(context, null);
        this.b = oo9Var;
        oo9Var.z1();
        this.b.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.C = false;
        lh3Var.m = false;
        this.b.setItemAnimator(lh3Var);
        this.b.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.b;
        y3e y3eVar = new y3e(this);
        this.a = y3eVar;
        oo9Var2.setAdapter(y3eVar);
        this.b.setOnItemClickListener(new x3e(this));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(int i) {
        r58 r58Var = getNotificationsController().k0;
        r58Var.getClass();
        String p = c58.p(this.c, i, true);
        r58Var.b().edit().remove("notify2_" + p).remove("custom_" + p).remove("notifyuntil_" + p).remove("content_preview_" + p).remove("silent_" + p).remove("stories_" + p).apply();
        cvc cvcVar = new cvc();
        cvcVar.settings = new TLRPC.TL_inputPeerNotifySettings();
        TLRPC.TL_inputNotifyForumTopic tL_inputNotifyForumTopic = new TLRPC.TL_inputNotifyForumTopic();
        tL_inputNotifyForumTopic.peer = getMessagesController().n1(this.c);
        tL_inputNotifyForumTopic.top_msg_id = i;
        cvcVar.peer = tL_inputNotifyForumTopic;
        getConnectionsManager().sendRequest(cvcVar, new cj2((byte) 0));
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
        arrayList2.add(new z3e(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((TLRPC.TL_forumTopic) m.get(i)).id))) {
                    arrayList2.add(new z3e(2, (TLRPC.TL_forumTopic) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new z3e(3, null));
            arrayList2.add(new z3e(4, null));
        }
        arrayList2.add(new z3e(3, null));
        y3e y3eVar = this.a;
        if (y3eVar != null) {
            y3eVar.E(arrayList, arrayList2);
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
