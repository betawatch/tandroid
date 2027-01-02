// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class q6f extends e {
    public d83 a;
    public a89 b;
    public long c;
    public ArrayList d;
    public HashSet e;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 3));
        this.simpleActionBar.setTitle(md6.M0(2131747444, null));
        a89 a89Var = new a89(context, null);
        this.b = a89Var;
        a89Var.z1();
        this.b.setSectionsDrawBackground(true);
        wb3 wb3Var = new wb3();
        wb3Var.C = false;
        wb3Var.m = false;
        this.b.setItemAnimator(wb3Var);
        this.b.setLayoutManager(new h66());
        a89 a89Var2 = this.b;
        d83 d83Var = new d83(this, (byte) 9);
        this.a = d83Var;
        a89Var2.setAdapter(d83Var);
        this.b.setOnItemClickListener(new kf1(this, (byte) 4));
        frameLayout.addView(this.b);
        return this.fragmentView;
    }

    public final void e0(int i) {
        c50 c50Var = getNotificationsController().k0;
        c50Var.getClass();
        String r = is7.r(this.c, i, true);
        c50Var.d().edit().remove("notify2_" + r).remove("custom_" + r).remove("notifyuntil_" + r).remove("content_preview_" + r).remove("silent_" + r).remove("stories_" + r).apply();
        jzd jzdVar = new jzd();
        jzdVar.settings = new s2c();
        h2c h2cVar = new h2c();
        h2cVar.peer = getMessagesController().n1(this.c);
        h2cVar.top_msg_id = i;
        jzdVar.peer = h2cVar;
        getConnectionsManager().sendRequest(jzdVar, new gf1((byte) 2));
    }

    public final void g0() {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        if (this.isPaused || this.a == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        }
        arrayList2.clear();
        arrayList2.add(new p6f(1, null));
        ArrayList m = getMessagesController().m4.m(-this.c);
        int i = 0;
        if (m != null) {
            int i2 = 0;
            while (i < m.size()) {
                if (this.e.contains(Integer.valueOf(((xvb) m.get(i)).id))) {
                    arrayList2.add(new p6f(2, (xvb) m.get(i)));
                    i2 = 1;
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            arrayList2.add(new p6f(3, null));
            arrayList2.add(new p6f(4, null));
        }
        arrayList2.add(new p6f(3, null));
        d83 d83Var = this.a;
        if (d83Var != null) {
            d83Var.E(arrayList, arrayList2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.c = this.arguments.getLong("dialog_id");
        g0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
