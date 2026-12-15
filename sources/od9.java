// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class od9 extends e implements nv7 {
    public dg9 a;
    public kd9 b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public o9d h;
    public md9 n;

    public od9() {
        super(null);
        this.d = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(hi6.M0(2131746029, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        dg9 dg9Var = new dg9(context, null);
        this.a = dg9Var;
        dg9Var.y1();
        this.a.setSectionsDrawBackground(true);
        ((ve3) this.a.getItemAnimator()).m = false;
        this.a.setLayoutManager(new nb6());
        dg9 dg9Var2 = this.a;
        kd9 kd9Var = new kd9(this, context);
        this.b = kd9Var;
        dg9Var2.setAdapter(kd9Var);
        this.a.setOnItemClickListener(new gc9(this, (byte) 2));
        frameLayout.addView(this.a, h3f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        this.b.f();
        i0();
        return frameLayout;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i2 == this.currentAccount) {
            if (i == rv7.a5) {
                this.b.f();
            } else if (i == rv7.k5) {
                i0();
                this.b.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return jaf.a(new b20(this, (byte) 16), cyb.X5, cyb.A6, cyb.t6, cyb.c6, cyb.U6, cyb.v6, cyb.j7, cyb.Z5, cyb.a6, cyb.I6, cyb.J6, cyb.K6, cyb.L6);
    }

    public final void h0(View view) {
        int i;
        int i2;
        if (view instanceof gc0) {
            gc0 gc0Var = (gc0) view;
            if (gc0Var.n && !getUserConfig().p()) {
                showDialog(new rt8((e) this, 4, true));
                return;
            } else {
                py6.d0(this.currentAccount).d2(gc0Var.f.reaction);
                this.a.getAdapter().m(0, this.a.getAdapter().b());
                return;
            }
        }
        if (view instanceof nd9) {
            nd9 nd9Var = (nd9) view;
            if (this.n == null) {
                baa[] baaVarArr = new baa[1];
                om omVar = nd9Var.a;
                if (omVar != null) {
                    omVar.f();
                    nd9Var.b();
                    Rect rect = bm.Q;
                    rect.set(omVar.getBounds());
                    i2 = (-(nd9Var.getHeight() - rect.centerY())) - bm.M(16.0f);
                    float M = bm.M(324.0f);
                    i = rect.centerX() - ((bm.q.x - bm.M(12.0f)) - ((int) Math.min(M, r4.x * 0.95f)));
                } else {
                    i = 0;
                    i2 = 0;
                }
                ld9 ld9Var = new ld9(this, this, getParentActivity(), Integer.valueOf(i), nd9Var, baaVarArr);
                String S = getMediaDataController().S();
                if (S != null && S.startsWith("animated_")) {
                    try {
                        ld9Var.setSelected(Long.valueOf(Long.parseLong(S.substring(9))));
                    } catch (Exception unused) {
                    }
                }
                ArrayList arrayList = getMediaDataController().h;
                ArrayList arrayList2 = new ArrayList(20);
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xd9 xd9Var = new xd9();
                    xd9Var.f = ((TLRPC.TL_availableReaction) arrayList.get(i3)).reaction;
                    arrayList2.add(xd9Var);
                }
                ld9Var.setRecentReactions(arrayList2);
                ld9Var.setSaveState(3);
                ld9Var.y(omVar, nd9Var);
                md9 md9Var = new md9(this, ld9Var);
                this.n = md9Var;
                baaVarArr[0] = md9Var;
                md9Var.showAsDropDown(nd9Var, 0, i2, 53);
                baaVarArr[0].a();
            }
        }
    }

    public final void i0() {
        this.f = 2;
        this.c = true;
        if (!dlc.h(this.currentAccount).p()) {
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        o9d o9dVar = this.h;
        if (o9dVar != null) {
            o9dVar.a();
            this.h = null;
        }
        rv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        o9d o9dVar2 = new o9d(notificationCenter, this);
        o9dVar2.b(rv7.a5);
        o9dVar2.b(rv7.k5);
        this.h = o9dVar2;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        o9d o9dVar = this.h;
        if (o9dVar != null) {
            o9dVar.a();
            this.h = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
