// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class up8 extends e implements fq7 {
    public final boolean H;
    public a89 a;
    public h66 b;
    public st c;
    public q24 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public up8() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.p6));
        hashSet.add(Integer.valueOf(eve.o6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        sja sjaVar = this.simpleActionBar;
        boolean z = this.H;
        if (z == 1) {
            sjaVar.setTitle(md6.M0(2131753635, null));
        } else if (z == 2) {
            sjaVar.setTitle(md6.M0(2131750652, null));
        } else {
            sjaVar.setTitle(md6.M0(2131747891, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 7));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        q24 q24Var = new q24(context, null);
        this.d = q24Var;
        if (z == 1) {
            q24Var.setText(md6.M0(2131747775, null));
        } else {
            q24Var.setText(md6.M0(2131747759, null));
        }
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.z1();
        this.a.setItemSelectorColorProvider(new tp8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        a89 a89Var2 = this.a;
        h66 h66Var = new h66(1, false);
        this.b = h66Var;
        a89Var2.setLayoutManager(h66Var);
        this.a.setVerticalScrollBarEnabled(false);
        a89 a89Var3 = this.a;
        st stVar = new st((byte) 25, context, (Object) this);
        this.c = stVar;
        a89Var3.setAdapter(stVar);
        this.a.setVerticalScrollbarPosition(md6.a0 ? 1 : 2);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        frameLayout.addView(this.d, f2i.c(-1.0f, -1));
        this.a.setOnItemClickListener(new ah4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new tp8(this));
        if (z == 1) {
            this.a.setOnScrollListener(new d67(this, (byte) 12));
            int i = getMessagesController().D0;
            q24 q24Var2 = this.d;
            if (i < 0) {
                q24Var2.b();
            } else {
                q24Var2.c();
            }
        }
        g0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a89 a89Var;
        if (i != 2) {
            if (i == jq7.i0) {
                this.d.c();
                g0();
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i3 = rd7.A5;
        if (((intValue & 2) == 0 && (intValue & 1) == 0) || (a89Var = this.a) == null) {
            return;
        }
        int childCount = a89Var.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.a.getChildAt(i4);
            if (childAt instanceof il6) {
                ((il6) childAt).d(intValue);
            }
        }
    }

    public final void e0(Long l, View view) {
        if (getParentActivity() == null) {
            return;
        }
        uv5 K = uv5.K(this, view);
        K.Z(new ColorDrawable(eve.v0(null, eve.X5, false)));
        boolean z = this.H;
        K.l(0, md6.M0(2131743262, null), new xo8(this, l, (byte) 5), z);
        boolean z2 = !z;
        K.m(z ? 0 : R.drawable.msg_user_remove, new ph6(this, l), md6.M0(2131745852, null), z2, true);
        K.j0 = jq7.T2;
        K.c0();
    }

    public final void g0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().D0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.H;
            if (!z) {
                throw null;
            }
            this.e = i + 2;
            this.h = i2;
            int size = getMessagesController().C0.size();
            if (size != 0) {
                if (z) {
                    int i3 = this.e;
                    this.e = i3 + 1;
                    this.n = i3;
                }
                int i4 = this.e;
                this.r = i4;
                int i5 = i4 + size;
                this.s = i5;
                int i6 = i5 + 1;
                this.e = i6;
                this.w = i5;
                if (!z) {
                    this.e = i5 + 2;
                    this.x = i6;
                }
            } else {
                this.n = -1;
                this.r = -1;
                this.s = -1;
                this.w = -1;
                this.x = -1;
            }
        }
        st stVar = this.c;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 6);
        arrayList.add(new hwe(this.a, 16, new Class[]{il6.class, fl6.class, bh5.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        arrayList.add(new hwe(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.W6));
        arrayList.add(new hwe(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.a, 0, new Class[]{il6.class}, new String[]{"statusColor"}, (Drawable[]) null, w92Var, eve.s6));
        arrayList.add(new hwe(this.a, 0, new Class[]{il6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        jq7.f(this.currentAccount).b(this, 2);
        if (this.H) {
            jq7.f(this.currentAccount).b(this, jq7.i0);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, 2);
        if (this.H) {
            jq7.f(this.currentAccount).n(this, jq7.i0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.c;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            q24 q24Var = this.d;
            if (q24Var != null) {
                q24Var.setProgressBarColor(eve.v0(null, eve.b6, false));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
