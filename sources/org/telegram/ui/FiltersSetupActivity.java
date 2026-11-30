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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public fu a;
    public fi4 b;
    public mv5 c;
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

    public final void a0(vl5 vl5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.h1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.i1.f()) {
            showDialog(new o56(3, this.currentAccount, null, getParentActivity(), this));
        } else if (vl5Var != null) {
            ((ActionBarLayout) vl5Var).S(new kg4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.k7));
        hashSet.add(Integer.valueOf(pqb.N6));
        hashSet.add(Integer.valueOf(pqb.o6));
        hashSet.add(Integer.valueOf(pqb.Li));
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final UndoView b0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, que.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void c0(Context context, View view, int i) {
        di4 di4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (di4Var = (di4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = di4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        a0(getParentLayout());
                        return;
                    }
                    return;
                }
                id7 id7Var = di4Var.d;
                if (id7Var == null || id7Var.d()) {
                    return;
                }
                if (id7Var.p) {
                    showDialog(new o56(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new kg4(id7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new an8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
            ce7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.Y3.edit();
            messagesController.m4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new vw3(this, tL_messages_toggleDialogFilterTags, b));
            ((lnb) view).setChecked(getMessagesController().m4);
            fi4 fi4Var = this.b;
            int i3 = this.s;
            fi4Var.l(i3, this.w - i3);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(sc6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 18));
        vl5 vl5Var = this.parentLayout;
        if (vl5Var != null && ((ActionBarLayout) vl5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fu fuVar = new fu((byte) 21, context, (Object) this);
        this.a = fuVar;
        fuVar.u1();
        this.a.setClipChildren(false);
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.a.setItemAnimator(ic3Var);
        this.a.setSectionsDrawBackground(true);
        ((ic3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new a66(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        mv5 mv5Var = new mv5(new bh4(this));
        this.c = mv5Var;
        mv5Var.h(this.a);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        fu fuVar2 = this.a;
        fi4 fi4Var = new fi4(this, context);
        this.b = fi4Var;
        fuVar2.setAdapter(fi4Var);
        this.a.setOnItemClickListener(new d44(this, context, (byte) 2));
        if (this.f) {
            e0(false);
            this.f = false;
            this.a.y0(this.b.b() - 1);
            gl.e3(new yh4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(yh4 yh4Var) {
        if (!this.e) {
            if (yh4Var != null) {
                yh4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(ep7.O2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            id7 id7Var = (id7) T0.get(i);
            i = me4.g(id7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new xe(yh4Var, (byte) 28));
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.O2) {
            e0(true);
        } else if (i == ep7.S2) {
            e0(true);
        }
    }

    public final void e0(boolean z) {
        this.showTagsRow = -1;
        fu fuVar = this.a;
        if (fuVar != null) {
            ArrayList arrayList = fuVar.L2;
            if (arrayList == null) {
                fuVar.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().M0;
        ArrayList T0 = getMessagesController().T0();
        byte b = 0;
        arrayList3.add(new di4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = sc6.M0(2131750673, null);
            di4 di4Var = new di4(0, false);
            di4Var.c = M0;
            arrayList3.add(di4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                di4 di4Var2 = new di4(5, false);
                di4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(di4Var2);
            }
            fu fuVar2 = this.a;
            if (fuVar2 != null) {
                fuVar2.L2.add(Long.valueOf(gl.v2(size, arrayList3.size() - 1)));
            }
            di4 di4Var3 = new di4(3, false);
            di4Var3.c = null;
            arrayList3.add(di4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = sc6.M0(2131750648, null);
            di4 di4Var4 = new di4(0, false);
            di4Var4.c = M02;
            arrayList3.add(di4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                id7 id7Var = (id7) T0.get(i2);
                di4 di4Var5 = new di4(2, false);
                di4Var5.d = id7Var;
                arrayList3.add(di4Var5);
                if (ce7.s1(this.currentAccount).m4 && ((id7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            fu fuVar3 = this.a;
            if (fuVar3 != null) {
                fuVar3.L2.add(Long.valueOf(gl.v2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().l4.i1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().l4.i1.f()) {
            String M03 = sc6.M0(2131751673, null);
            di4 di4Var6 = new di4(4, false);
            di4Var6.c = M03;
            arrayList3.add(di4Var6);
        }
        di4 di4Var7 = new di4(3, false);
        di4Var7.c = null;
        arrayList3.add(di4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = sc6.M0(2131750577, null);
        di4 di4Var8 = new di4(6, false);
        di4Var8.c = M04;
        arrayList3.add(di4Var8);
        CharSequence O2 = !getUserConfig().p() ? gl.O2(sc6.M0(2131750575, null), pqb.L6, 2, new yh4(this, b), null) : sc6.M0(2131750576, null);
        di4 di4Var9 = new di4(3, false);
        di4Var9.c = O2;
        arrayList3.add(di4Var9);
        fi4 fi4Var = this.b;
        if (fi4Var != null) {
            if (z) {
                fi4Var.E(arrayList2, arrayList3);
            } else {
                fi4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.a, 16, new Class[]{kg5.class, hi4.class, gi4.class}, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        arrayList.add(new prb(this.a, 196608, new Class[]{bi4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (orb) null, pqb.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, ep7.O2);
        getNotificationCenter().b(this, ep7.S2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.O2);
        getNotificationCenter().n(this, ep7.S2);
        d0(null);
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
        fi4 fi4Var = this.b;
        if (fi4Var != null) {
            fi4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
