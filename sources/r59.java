// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r59 extends e implements fq7 {
    public a89 a;
    public st b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public f8a h;
    public p59 n;

    public r59() {
        super(null);
        this.d = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(md6.M0(2131745918, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.z1();
        this.a.setSectionsDrawBackground(true);
        ((wb3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new h66());
        a89 a89Var2 = this.a;
        st stVar = new st((Object) this, (Object) context, (byte) 28);
        this.b = stVar;
        a89Var2.setAdapter(stVar);
        this.a.setOnItemClickListener(new k09(this, (byte) 3));
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        n0();
        return frameLayout;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == jq7.e5) {
                this.b.f();
            } else if (i == jq7.o5) {
                n0();
                this.b.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 16), eve.X5, eve.A6, eve.t6, eve.c6, eve.U6, eve.v6, eve.j7, eve.Z5, eve.a6, eve.I6, eve.J6, eve.K6, eve.L6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(View view) {
        int i;
        int i2;
        if (view instanceof tc0) {
            tc0 tc0Var = (tc0) view;
            if (tc0Var.n && !getUserConfig().p()) {
                showDialog(new gn8((e) this, 4, true));
                return;
            } else {
                ut6.e0(this.currentAccount).e2(tc0Var.f.reaction);
                this.a.getAdapter().m(0, this.a.getAdapter().b());
                return;
            }
        }
        if (view instanceof q59) {
            q59 q59Var = (q59) view;
            if (this.n == null) {
                u0a[] u0aVarArr = new u0a[1];
                cn cnVar = q59Var.a;
                if (cnVar != null) {
                    cnVar.f();
                    q59Var.b();
                    Rect rect = pm.Q;
                    rect.set(cnVar.getBounds());
                    i2 = (-(q59Var.getHeight() - rect.centerY())) - pm.M(16.0f);
                    float M = pm.M(324.0f);
                    i = rect.centerX() - ((pm.q.x - pm.M(12.0f)) - ((int) Math.min(M, r4.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                wh1 wh1Var = new wh1(this, this, getParentActivity(), Integer.valueOf(i), q59Var, u0aVarArr);
                String T = getMediaDataController().T();
                if (T != null && T.startsWith("animated_")) {
                    try {
                        wh1Var.setSelected(Long.valueOf(Long.parseLong(T.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    a69 a69Var = new a69();
                    a69Var.f = ((tfb) arrayList.get(i3)).reaction;
                    arrayList2.add(a69Var);
                }
                wh1Var.setRecentReactions(arrayList2);
                wh1Var.setSaveState(3);
                wh1Var.x(cnVar, q59Var);
                p59 p59Var = new p59(this, wh1Var);
                this.n = p59Var;
                u0aVarArr[0] = p59Var;
                p59Var.showAsDropDown(q59Var, 0, i2, 53);
                u0aVarArr[0].a();
            }
        }
    }

    public final void n0() {
        this.f = 2;
        this.c = true;
        if (!yhf.h(this.currentAccount).p()) {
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
    public final boolean onFragmentCreate() {
        f8a f8aVar = this.h;
        if (f8aVar != null) {
            f8aVar.c();
            this.h = null;
        }
        jq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar2 = new f8a(notificationCenter, this);
        f8aVar2.d(jq7.e5);
        f8aVar2.d(jq7.o5);
        this.h = f8aVar2;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        f8a f8aVar = this.h;
        if (f8aVar != null) {
            f8aVar.c();
            this.h = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
