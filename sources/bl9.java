// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bl9 extends e implements m28 {
    public pn9 a;
    public xk9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public e4f h;
    public zk9 n;

    public bl9() {
        super(null);
        this.d = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(oo6.M0(2131745951, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        pn9 pn9Var = new pn9(context, null);
        this.a = pn9Var;
        pn9Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((kh3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new vh6());
        pn9 pn9Var2 = this.a;
        xk9 xk9Var = new xk9(this, context);
        this.b = xk9Var;
        pn9Var2.setAdapter(xk9Var);
        this.a.setOnItemClickListener(new if9(this, (byte) 3));
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        p0();
        return frameLayout;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == q28.e5) {
                this.b.f();
            } else if (i == q28.o5) {
                p0();
                this.b.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o5h.a(new k30(this, (byte) 16), fqd.X5, fqd.A6, fqd.t6, fqd.c6, fqd.U6, fqd.v6, fqd.j7, fqd.Z5, fqd.a6, fqd.I6, fqd.J6, fqd.K6, fqd.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void o0(View view) {
        int i;
        int i2;
        if (view instanceof pd0) {
            pd0 pd0Var = (pd0) view;
            if (pd0Var.n && !getUserConfig().p()) {
                showDialog(new w09((e) this, 4, true));
                return;
            } else {
                c57.e0(this.currentAccount).e2(pd0Var.f.reaction);
                this.a.getAdapter().m(0, this.a.getAdapter().b());
                return;
            }
        }
        if (view instanceof al9) {
            al9 al9Var = (al9) view;
            if (this.n == null) {
                gia[] giaVarArr = new gia[1];
                nn nnVar = al9Var.a;
                if (nnVar != null) {
                    nnVar.f();
                    al9Var.b();
                    Rect rect = an.Q;
                    rect.set(nnVar.getBounds());
                    i2 = (-(al9Var.getHeight() - rect.centerY())) - an.M(16.0f);
                    float M = an.M(324.0f);
                    i = rect.centerX() - ((an.q.x - an.M(12.0f)) - ((int) Math.min(M, r4.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                yk9 yk9Var = new yk9(this, this, getParentActivity(), Integer.valueOf(i), al9Var, giaVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        yk9Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    kl9 kl9Var = new kl9();
                    kl9Var.f = ((TLRPC.TL_availableReaction) arrayList.get(i3)).reaction;
                    arrayList2.add(kl9Var);
                }
                yk9Var.setRecentReactions(arrayList2);
                yk9Var.setSaveState(3);
                yk9Var.x(nnVar, al9Var);
                zk9 zk9Var = new zk9(this, yk9Var);
                this.n = zk9Var;
                giaVarArr[0] = zk9Var;
                zk9Var.showAsDropDown(al9Var, 0, i2, 53);
                giaVarArr[0].a();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e4f e4fVar = this.h;
        if (e4fVar != null) {
            e4fVar.a();
            this.h = null;
        }
        q28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        e4f e4fVar2 = new e4f(notificationCenter, this);
        e4fVar2.b(q28.e5);
        e4fVar2.b(q28.o5);
        this.h = e4fVar2;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e4f e4fVar = this.h;
        if (e4fVar != null) {
            e4fVar.a();
            this.h = null;
        }
    }

    public final void p0() {
        this.f = 2;
        this.c = true;
        if (!aee.h(this.currentAccount).p()) {
            this.e = -1;
            this.d = this.f;
        } else {
            this.d = -1;
            int i = this.f;
            this.f = i + 1;
            this.e = i;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
