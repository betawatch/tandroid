package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_toggleDialogFilterTags;
import org.telegram.tlgen.TLMethod_messages_updateDialogFiltersOrder;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements tw7 {
    public cv a;
    public fl4 b;
    public m16 c;
    public UndoView d;
    public boolean e;
    public boolean f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    private int showTagsRow;
    public int w;
    public int x;
    public boolean y;

    public FiltersSetupActivity() {
        super(null);
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.e7));
        hashSet.add(Integer.valueOf(p0c.H6));
        hashSet.add(Integer.valueOf(p0c.i6));
        hashSet.add(Integer.valueOf(p0c.Di));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void c0(tr5 tr5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.o1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.p1.f()) {
            showDialog(new qb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (tr5Var != null) {
            ((ActionBarLayout) tr5Var).R(new kj4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(wi6.M0(2131750647, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 18));
        tr5 tr5Var = this.parentLayout;
        if (tr5Var != null && ((ActionBarLayout) tr5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cv cvVar = new cv((byte) 21, context, (Object) this);
        this.a = cvVar;
        cvVar.z1();
        this.a.setClipChildren(false);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.a.setItemAnimator(qe3Var);
        this.a.setSectionsDrawBackground(true);
        ((qe3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new cc6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        m16 m16Var = new m16(new bk4(this));
        this.c = m16Var;
        m16Var.h(this.a);
        frameLayout.addView(this.a, o6f.c(-1.0f, -1));
        cv cvVar2 = this.a;
        fl4 fl4Var = new fl4(this, context);
        this.b = fl4Var;
        cvVar2.setAdapter(fl4Var);
        this.a.setOnItemClickListener(new t64(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            bm.h3(new zk4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final UndoView d0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, o6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.P2) {
            g0(true);
        } else if (i == xw7.T2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        dl4 dl4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (dl4Var = (dl4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = dl4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        c0(getParentLayout());
                        return;
                    }
                    return;
                }
                vj7 vj7Var = dl4Var.d;
                if (vj7Var == null || vj7Var.d()) {
                    return;
                }
                if (vj7Var.p) {
                    showDialog(new qb6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new kj4(vj7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new lv8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLMethod_messages_toggleDialogFilterTags tLMethod_messages_toggleDialogFilterTags = new TLMethod_messages_toggleDialogFilterTags();
            tLMethod_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
            pk7 messagesController = getMessagesController();
            boolean z = tLMethod_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.a4.edit();
            messagesController.o4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tLMethod_messages_toggleDialogFilterTags, new oz3(this, tLMethod_messages_toggleDialogFilterTags, (byte) 5));
            ((kxb) view).setChecked(getMessagesController().o4);
            fl4 fl4Var = this.b;
            int i3 = this.s;
            fl4Var.m(i3, this.w - i3);
        }
    }

    public final void f0(zk4 zk4Var) {
        if (!this.e) {
            if (zk4Var != null) {
                zk4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(xw7.P2, new Object[0]);
        getMessagesStorage().C1();
        TLMethod_messages_updateDialogFiltersOrder tLMethod_messages_updateDialogFiltersOrder = new TLMethod_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            vj7 vj7Var = (vj7) T0.get(i);
            i = ho4.g(vj7Var.a, i, 1, tLMethod_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFiltersOrder, new tf(zk4Var, (byte) 27));
    }

    public final void g0(boolean z) {
        this.showTagsRow = -1;
        cv cvVar = this.a;
        if (cvVar != null) {
            ArrayList arrayList = cvVar.L2;
            if (arrayList == null) {
                cvVar.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().O0;
        ArrayList T0 = getMessagesController().T0();
        byte b = 0;
        arrayList3.add(new dl4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = wi6.M0(2131750672, null);
            dl4 dl4Var = new dl4(0, false);
            dl4Var.c = M0;
            arrayList3.add(dl4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                dl4 dl4Var2 = new dl4(5, false);
                dl4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(dl4Var2);
            }
            cv cvVar2 = this.a;
            if (cvVar2 != null) {
                cvVar2.L2.add(Long.valueOf(bm.y2(size, arrayList3.size() - 1)));
            }
            dl4 dl4Var3 = new dl4(3, false);
            dl4Var3.c = null;
            arrayList3.add(dl4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = wi6.M0(2131750647, null);
            dl4 dl4Var4 = new dl4(0, false);
            dl4Var4.c = M02;
            arrayList3.add(dl4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                vj7 vj7Var = (vj7) T0.get(i2);
                dl4 dl4Var5 = new dl4(2, false);
                dl4Var5.d = vj7Var;
                arrayList3.add(dl4Var5);
                if (pk7.u1(this.currentAccount).o4 && ((vj7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            cv cvVar3 = this.a;
            if (cvVar3 != null) {
                cvVar3.L2.add(Long.valueOf(bm.y2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().n4.p1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().n4.p1.f()) {
            String M03 = wi6.M0(2131751672, null);
            dl4 dl4Var6 = new dl4(4, false);
            dl4Var6.c = M03;
            arrayList3.add(dl4Var6);
        }
        dl4 dl4Var7 = new dl4(3, false);
        dl4Var7.c = null;
        arrayList3.add(dl4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = wi6.M0(2131750576, null);
        dl4 dl4Var8 = new dl4(6, false);
        dl4Var8.c = M04;
        arrayList3.add(dl4Var8);
        CharSequence R2 = !getUserConfig().p() ? bm.R2(wi6.M0(2131750574, null), p0c.F6, 2, new zk4(this, b), null) : wi6.M0(2131750575, null);
        dl4 dl4Var9 = new dl4(3, false);
        dl4Var9.c = R2;
        arrayList3.add(dl4Var9);
        fl4 fl4Var = this.b;
        if (fl4Var != null) {
            if (z) {
                fl4Var.E(arrayList2, arrayList3);
            } else {
                fl4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.a, 16, new Class[]{jm5.class, hl4.class, gl4.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        arrayList.add(new t1c(this.a, 196608, new Class[]{bl4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (s1c) null, p0c.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().m3(true, null);
        getNotificationCenter().b(this, xw7.P2);
        getNotificationCenter().b(this, xw7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().n3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.P2);
        getNotificationCenter().n(this, xw7.T2);
        f0(null);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        UndoView undoView = this.d;
        if (undoView != null) {
            undoView.setTranslationY(-i4);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fl4 fl4Var = this.b;
        if (fl4Var != null) {
            fl4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
