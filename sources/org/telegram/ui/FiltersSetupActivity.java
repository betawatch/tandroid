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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public eu a;
    public jj4 b;
    public ox5 c;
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
        hashSet.add(Integer.valueOf(ctb.k7));
        hashSet.add(Integer.valueOf(ctb.N6));
        hashSet.add(Integer.valueOf(ctb.o6));
        hashSet.add(Integer.valueOf(ctb.Li));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b0(xn5 xn5Var) {
        int size = getMessagesController().T0().size();
        if ((size - 1 >= getMessagesController().l4.i1.f() && !getUserConfig().p()) || size >= getMessagesController().l4.j1.f()) {
            showDialog(new p76(3, this.currentAccount, null, getParentActivity(), this));
        } else if (xn5Var != null) {
            ((ActionBarLayout) xn5Var).S(new mh4(null, null));
        }
    }

    public final UndoView c0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, uxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ve6.M0(2131750648, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 17));
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eu euVar = new eu((byte) 21, context, (Object) this);
        this.a = euVar;
        euVar.x1();
        this.a.setClipChildren(false);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.a.setItemAnimator(fd3Var);
        this.a.setSectionsDrawBackground(true);
        ((fd3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new b86(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        ox5 ox5Var = new ox5(new fi4(this));
        this.c = ox5Var;
        ox5Var.h(this.a);
        frameLayout.addView(this.a, uxe.c(-1.0f, -1));
        eu euVar2 = this.a;
        jj4 jj4Var = new jj4(this, context);
        this.b = jj4Var;
        euVar2.setAdapter(jj4Var);
        this.a.setOnItemClickListener(new d54(this, context, (byte) 2));
        if (this.f) {
            f0(false);
            this.f = false;
            this.a.z0(this.b.b() - 1);
            gl.e3(new dj4(this, b), 200L);
        }
        return this.fragmentView;
    }

    public final void d0(Context context, View view, int i) {
        hj4 hj4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (hj4Var = (hj4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = hj4Var.a;
            byte b = 4;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        b0(getParentLayout());
                        return;
                    }
                    return;
                }
                lf7 lf7Var = hj4Var.d;
                if (lf7Var == null || lf7Var.d()) {
                    return;
                }
                if (lf7Var.p) {
                    showDialog(new p76(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new mh4(lf7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new np8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            TLRPC.TL_messages_toggleDialogFilterTags tL_messages_toggleDialogFilterTags = new TLRPC.TL_messages_toggleDialogFilterTags();
            tL_messages_toggleDialogFilterTags.enabled = !getMessagesController().m4;
            fg7 messagesController = getMessagesController();
            boolean z = tL_messages_toggleDialogFilterTags.enabled;
            SharedPreferences.Editor edit = messagesController.Y3.edit();
            messagesController.m4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(tL_messages_toggleDialogFilterTags, new wx3(this, tL_messages_toggleDialogFilterTags, b));
            ((zpb) view).setChecked(getMessagesController().m4);
            jj4 jj4Var = this.b;
            int i3 = this.s;
            jj4Var.l(i3, this.w - i3);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.N2) {
            f0(true);
        } else if (i == nr7.R2) {
            f0(true);
        }
    }

    public final void e0(dj4 dj4Var) {
        if (!this.e) {
            if (dj4Var != null) {
                dj4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(nr7.N2, new Object[0]);
        getMessagesStorage().z1();
        TLRPC.TL_messages_updateDialogFiltersOrder tL_messages_updateDialogFiltersOrder = new TLRPC.TL_messages_updateDialogFiltersOrder();
        ArrayList T0 = getMessagesController().T0();
        int size = T0.size();
        while (i < size) {
            lf7 lf7Var = (lf7) T0.get(i);
            i = of4.g(lf7Var.a, i, 1, tL_messages_updateDialogFiltersOrder.order);
        }
        getConnectionsManager().sendRequest(tL_messages_updateDialogFiltersOrder, new xe(dj4Var, (byte) 28));
    }

    public final void f0(boolean z) {
        this.showTagsRow = -1;
        eu euVar = this.a;
        if (euVar != null) {
            ArrayList arrayList = euVar.L2;
            if (arrayList == null) {
                euVar.L2 = new ArrayList();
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
        arrayList3.add(new hj4(1, false));
        if (!arrayList4.isEmpty() && T0.size() < 10) {
            int size = arrayList3.size();
            String M0 = ve6.M0(2131750673, null);
            hj4 hj4Var = new hj4(0, false);
            hj4Var.c = M0;
            arrayList3.add(hj4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                TLRPC.TL_dialogFilterSuggested tL_dialogFilterSuggested = (TLRPC.TL_dialogFilterSuggested) arrayList4.get(i);
                hj4 hj4Var2 = new hj4(5, false);
                hj4Var2.e = tL_dialogFilterSuggested;
                arrayList3.add(hj4Var2);
            }
            eu euVar2 = this.a;
            if (euVar2 != null) {
                euVar2.L2.add(Long.valueOf(gl.v2(size, arrayList3.size() - 1)));
            }
            hj4 hj4Var3 = new hj4(3, false);
            hj4Var3.c = null;
            arrayList3.add(hj4Var3);
        }
        if (T0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = ve6.M0(2131750648, null);
            hj4 hj4Var4 = new hj4(0, false);
            hj4Var4.c = M02;
            arrayList3.add(hj4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < T0.size(); i2++) {
                lf7 lf7Var = (lf7) T0.get(i2);
                hj4 hj4Var5 = new hj4(2, false);
                hj4Var5.d = lf7Var;
                arrayList3.add(hj4Var5);
                if (fg7.s1(this.currentAccount).m4 && ((lf7) T0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            eu euVar3 = this.a;
            if (euVar3 != null) {
                euVar3.L2.add(Long.valueOf(gl.v2(this.s, (size2 - 1) + (T0.size() >= getMessagesController().l4.j1.f() ? 0 : 1))));
            }
        }
        if (T0.size() < getMessagesController().l4.j1.f()) {
            String M03 = ve6.M0(2131751673, null);
            hj4 hj4Var6 = new hj4(4, false);
            hj4Var6.c = M03;
            arrayList3.add(hj4Var6);
        }
        hj4 hj4Var7 = new hj4(3, false);
        hj4Var7.c = null;
        arrayList3.add(hj4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = ve6.M0(2131750577, null);
        hj4 hj4Var8 = new hj4(6, false);
        hj4Var8.c = M04;
        arrayList3.add(hj4Var8);
        CharSequence O2 = !getUserConfig().p() ? gl.O2(ve6.M0(2131750575, null), ctb.L6, 2, new dj4(this, b), null) : ve6.M0(2131750576, null);
        hj4 hj4Var9 = new hj4(3, false);
        hj4Var9.c = O2;
        arrayList3.add(hj4Var9);
        jj4 jj4Var = this.b;
        if (jj4Var != null) {
            if (z) {
                jj4Var.E(arrayList2, arrayList3);
            } else {
                jj4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.a, 16, new Class[]{mi5.class, lj4.class, kj4.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        arrayList.add(new cub(this.a, 196608, new Class[]{fj4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (bub) null, ctb.Mi));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f0(false);
        getMessagesController().k3(true, null);
        getNotificationCenter().b(this, nr7.N2);
        getNotificationCenter().b(this, nr7.R2);
        if (getMessagesController().M0.isEmpty()) {
            getMessagesController().l3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, nr7.N2);
        getNotificationCenter().n(this, nr7.R2);
        e0(null);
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
        jj4 jj4Var = this.b;
        if (jj4Var != null) {
            jj4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
