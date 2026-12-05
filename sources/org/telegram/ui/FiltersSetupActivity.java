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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements nt7 {
    public su a;
    public nk4 b;
    public ty5 c;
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
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.N6));
        hashSet.add(Integer.valueOf(lvb.o6));
        hashSet.add(Integer.valueOf(lvb.Li));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    public final void c0(zo5 zo5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().n4.k1.f() && !getUserConfig().p()) || size >= getMessagesController().n4.l1.f()) {
            showDialog(new u86(3, this.currentAccount, null, getParentActivity(), this));
        } else if (zo5Var != null) {
            ((ActionBarLayout) zo5Var).S(new ri4(null, null));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ag6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 17));
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        su suVar = new su((byte) 21, context, (Object) this);
        this.a = suVar;
        suVar.x1();
        this.a.setClipChildren(false);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.a.setItemAnimator(yd3Var);
        this.a.setSectionsDrawBackground(true);
        ((yd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new g96(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        ty5 ty5Var = new ty5(new jj4(this));
        this.c = ty5Var;
        ty5Var.h(this.a);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
        su suVar2 = this.a;
        nk4 nk4Var = new nk4(this, context);
        this.b = nk4Var;
        suVar2.setAdapter(nk4Var);
        this.a.setOnItemClickListener(new y54(this, context, (byte) 2));
        if (this.f) {
            g0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            pl.f3(new hk4(this, b), 200L);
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
            frameLayout.addView(undoView, j0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.P2) {
            g0(true);
        } else if (i == rt7.T2) {
            g0(true);
        }
    }

    public final void e0(Context context, View view, int i) {
        lk4 lk4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (lk4Var = (lk4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = lk4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        c0(getParentLayout());
                        return;
                    }
                    return;
                }
                qg7 qg7Var = lk4Var.d;
                if (qg7Var == null || qg7Var.d()) {
                    return;
                }
                if (qg7Var.p) {
                    showDialog(new u86(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new ri4(qg7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new mr8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().o4;
            kh7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.a4.edit();
            messagesController.o4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new ry3(this, tL_messages_toggleDialogFilterTags, b));
            ((hsb) view).setChecked(getMessagesController().o4);
            nk4 nk4Var = this.b;
            int i3 = this.s;
            nk4Var.m(i3, this.w - i3);
        }
    }

    public final void f0(hk4 hk4Var) {
        if (!this.e) {
            if (hk4Var != null) {
                hk4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(rt7.P2, new Object[0]);
        getMessagesStorage().A1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            qg7 qg7Var = (qg7) T0.get(i);
            i = tg4.g(qg7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new gf(hk4Var, (byte) 28));
    }

    public final void g0(boolean z) {
        this.showTagsRow = -1;
        su suVar = this.a;
        if (suVar != null) {
            ArrayList arrayList = suVar.L2;
            if (arrayList == null) {
                suVar.L2 = new ArrayList();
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
        arrayList3.add(new lk4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = ag6.M0(2131750673, null);
            lk4 lk4Var = new lk4(0, false);
            lk4Var.c = M0;
            arrayList3.add(lk4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                lk4 lk4Var2 = new lk4(5, false);
                lk4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(lk4Var2);
            }
            su suVar2 = this.a;
            if (suVar2 != null) {
                suVar2.L2.add(Long.valueOf(pl.w2(size, arrayList3.size() - 1)));
            }
            lk4 lk4Var3 = new lk4(3, false);
            lk4Var3.c = null;
            arrayList3.add(lk4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = ag6.M0(2131750648, null);
            lk4 lk4Var4 = new lk4(0, false);
            lk4Var4.c = M02;
            arrayList3.add(lk4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                qg7 qg7Var = (qg7) T0.get(i2);
                lk4 lk4Var5 = new lk4(2, false);
                lk4Var5.d = qg7Var;
                arrayList3.add(lk4Var5);
                if (kh7.s1(this.currentAccount).o4 && ((qg7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            su suVar3 = this.a;
            if (suVar3 != null) {
                suVar3.L2.add(Long.valueOf(pl.w2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().n4.l1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().n4.l1.f()) {
            String M03 = ag6.M0(2131751673, null);
            lk4 lk4Var6 = new lk4(4, false);
            lk4Var6.c = M03;
            arrayList3.add(lk4Var6);
        }
        lk4 lk4Var7 = new lk4(3, false);
        lk4Var7.c = null;
        arrayList3.add(lk4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = ag6.M0(2131750577, null);
        lk4 lk4Var8 = new lk4(6, false);
        lk4Var8.c = M04;
        arrayList3.add(lk4Var8);
        CharSequence P2 = !getUserConfig().p() ? pl.P2(ag6.M0(2131750575, null), lvb.L6, 2, new hk4(this, b), null) : ag6.M0(2131750576, null);
        lk4 lk4Var9 = new lk4(3, false);
        lk4Var9.c = P2;
        arrayList3.add(lk4Var9);
        nk4 nk4Var = this.b;
        if (nk4Var != null) {
            if (z) {
                nk4Var.E(arrayList2, arrayList3);
            } else {
                nk4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.a, 16, new Class[]{pj5.class, pk4.class, ok4.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        arrayList.add(new lwb(this.a, 196608, new Class[]{jk4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (kwb) null, lvb.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        g0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, rt7.P2);
        getNotificationCenter().b(this, rt7.T2);
        if (getMessagesController().O0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.P2);
        getNotificationCenter().n(this, rt7.T2);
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
        nk4 nk4Var = this.b;
        if (nk4Var != null) {
            nk4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
