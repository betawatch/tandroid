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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class FiltersSetupActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public ov a;
    public em4 b;
    public n16 c;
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
        hashSet.add(Integer.valueOf(yle.e7));
        hashSet.add(Integer.valueOf(yle.H6));
        hashSet.add(Integer.valueOf(yle.i6));
        hashSet.add(Integer.valueOf(yle.Di));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131750614, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 18));
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ov ovVar = new ov((byte) 21, context, (Object) this);
        this.a = ovVar;
        ovVar.z1();
        this.a.setClipChildren(false);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.a.setItemAnimator(re3Var);
        this.a.setSectionsDrawBackground(true);
        ((re3) this.a.getItemAnimator()).C = false;
        this.a.setLayoutManager(new xb6(1, false));
        this.a.setVerticalScrollBarEnabled(false);
        n16 n16Var = new n16(new bl4(this));
        this.c = n16Var;
        n16Var.h(this.a);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        ov ovVar2 = this.a;
        em4 em4Var = new em4(this, context);
        this.b = em4Var;
        ovVar2.setAdapter(em4Var);
        this.a.setOnItemClickListener(new jx3(this, context, (byte) 4));
        if (this.f) {
            o0(false);
            this.f = false;
            this.a.B0(this.b.b() - 1);
            nm.i3(new yl4(this, b), 200L);
        }
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.P2) {
            o0(true);
        } else if (i == ex7.T2) {
            o0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.a, 16, new Class[]{bm5.class, gm4.class, fm4.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.a, 196608, new Class[]{am4.class}, new String[]{"optionsImageView"}, (Drawable[]) null, (bne) null, yle.Ei));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0(lr5 lr5Var) {
        int size = getMessagesController().V0().size();
        if ((size - 1 >= getMessagesController().r4.r1.f() && !getUserConfig().p()) || size >= getMessagesController().r4.s1.f()) {
            showDialog(new kb6(3, this.currentAccount, null, getParentActivity(), this));
        } else if (lr5Var != null) {
            ((ActionBarLayout) lr5Var).S(new ik4(null, null));
        }
    }

    public final UndoView l0() {
        if (getParentActivity() == null) {
            return null;
        }
        if (this.d == null) {
            FrameLayout frameLayout = (FrameLayout) this.fragmentView;
            UndoView undoView = new UndoView(getParentActivity());
            this.d = undoView;
            frameLayout.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
            this.d.setTranslationY(-getBottomInset());
        }
        return this.d;
    }

    public final void m0(Context context, View view, int i) {
        cm4 cm4Var;
        if (i >= 0) {
            ArrayList arrayList = this.n;
            if (i >= arrayList.size() || (cm4Var = (cm4) arrayList.get(i)) == null) {
                return;
            }
            int i2 = cm4Var.a;
            if (i2 != 6) {
                if (i2 != 2) {
                    if (i2 == 4) {
                        k0(getParentLayout());
                        return;
                    }
                    return;
                }
                sj7 sj7Var = cm4Var.d;
                if (sj7Var == null || sj7Var.d()) {
                    return;
                }
                if (sj7Var.p) {
                    showDialog(new kb6(3, this.currentAccount, null, context, this));
                    return;
                } else {
                    presentFragment(new ik4(sj7Var, null));
                    return;
                }
            }
            if (!getUserConfig().p()) {
                showDialog(new dv8((org.telegram.ui.ActionBar.e) this, 35, true));
                return;
            }
            p6e p6eVar = new p6e();
            p6eVar.enabled = !getMessagesController().s4;
            mk7 messagesController = getMessagesController();
            boolean z = p6eVar.enabled;
            SharedPreferences.Editor edit = messagesController.d4.edit();
            messagesController.s4 = z;
            edit.putBoolean("folderTags", z).apply();
            getConnectionsManager().sendRequest(p6eVar, new j04(this, p6eVar, (byte) 5));
            ((tie) view).setChecked(getMessagesController().s4);
            em4 em4Var = this.b;
            int i3 = this.s;
            em4Var.m(i3, this.w - i3);
        }
    }

    public final void n0(yl4 yl4Var) {
        if (!this.e) {
            if (yl4Var != null) {
                yl4Var.run();
                return;
            }
            return;
        }
        int i = 0;
        this.e = false;
        getNotificationCenter().k(ex7.P2, new Object[0]);
        getMessagesStorage().E1();
        d7e d7eVar = new d7e();
        ArrayList V0 = getMessagesController().V0();
        int size = V0.size();
        while (i < size) {
            sj7 sj7Var = (sj7) V0.get(i);
            i = zt6.g(sj7Var.a, i, 1, d7eVar.order);
        }
        getConnectionsManager().sendRequest(d7eVar, new fg(yl4Var, (byte) 26));
    }

    public final void o0(boolean z) {
        this.showTagsRow = -1;
        ov ovVar = this.a;
        if (ovVar != null) {
            ArrayList arrayList = ovVar.O2;
            if (arrayList == null) {
                ovVar.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
        }
        ArrayList arrayList2 = this.h;
        arrayList2.clear();
        ArrayList arrayList3 = this.n;
        arrayList2.addAll(arrayList3);
        arrayList3.clear();
        ArrayList arrayList4 = getMessagesController().R0;
        ArrayList V0 = getMessagesController().V0();
        byte b = 0;
        arrayList3.add(new cm4(1, false));
        if (!arrayList4.isEmpty() && V0.size() < 10) {
            int size = arrayList3.size();
            String M0 = fj6.M0(2131750639, null);
            cm4 cm4Var = new cm4(0, false);
            cm4Var.c = M0;
            arrayList3.add(cm4Var);
            for (int i = 0; i < arrayList4.size(); i++) {
                i0c i0cVar = (i0c) arrayList4.get(i);
                cm4 cm4Var2 = new cm4(5, false);
                cm4Var2.e = i0cVar;
                arrayList3.add(cm4Var2);
            }
            ov ovVar2 = this.a;
            if (ovVar2 != null) {
                ovVar2.O2.add(Long.valueOf(nm.y2(size, arrayList3.size() - 1)));
            }
            cm4 cm4Var3 = new cm4(3, false);
            cm4Var3.c = null;
            arrayList3.add(cm4Var3);
        }
        if (V0.isEmpty()) {
            this.w = -1;
            this.s = -1;
        } else {
            this.s = arrayList3.size();
            String M02 = fj6.M0(2131750614, null);
            cm4 cm4Var4 = new cm4(0, false);
            cm4Var4.c = M02;
            arrayList3.add(cm4Var4);
            this.r = arrayList3.size();
            for (int i2 = 0; i2 < V0.size(); i2++) {
                sj7 sj7Var = (sj7) V0.get(i2);
                cm4 cm4Var5 = new cm4(2, false);
                cm4Var5.d = sj7Var;
                arrayList3.add(cm4Var5);
                if (mk7.w1(this.currentAccount).s4 && ((sj7) V0.get(i2)).m >= 0) {
                    this.y = true;
                }
            }
            int size2 = arrayList3.size();
            this.w = size2;
            ov ovVar3 = this.a;
            if (ovVar3 != null) {
                ovVar3.O2.add(Long.valueOf(nm.y2(this.s, (size2 - 1) + (V0.size() >= getMessagesController().r4.s1.f() ? 0 : 1))));
            }
        }
        if (V0.size() < getMessagesController().r4.s1.f()) {
            String M03 = fj6.M0(2131751639, null);
            cm4 cm4Var6 = new cm4(4, false);
            cm4Var6.c = M03;
            arrayList3.add(cm4Var6);
        }
        cm4 cm4Var7 = new cm4(3, false);
        cm4Var7.c = null;
        arrayList3.add(cm4Var7);
        this.x = arrayList3.size();
        this.showTagsRow = arrayList3.size();
        String M04 = fj6.M0(2131750543, null);
        cm4 cm4Var8 = new cm4(6, false);
        cm4Var8.c = M04;
        arrayList3.add(cm4Var8);
        CharSequence S2 = !getUserConfig().p() ? nm.S2(fj6.M0(2131750541, null), yle.F6, 2, new yl4(this, b), null) : fj6.M0(2131750542, null);
        cm4 cm4Var9 = new cm4(3, false);
        cm4Var9.c = S2;
        arrayList3.add(cm4Var9);
        em4 em4Var = this.b;
        if (em4Var != null) {
            if (z) {
                em4Var.E(arrayList2, arrayList3);
            } else {
                em4Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        o0(false);
        getMessagesController().n3(true, null);
        getNotificationCenter().b(this, ex7.P2);
        getNotificationCenter().b(this, ex7.T2);
        if (getMessagesController().R0.isEmpty()) {
            getMessagesController().o3();
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.P2);
        getNotificationCenter().n(this, ex7.T2);
        n0(null);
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
        em4 em4Var = this.b;
        if (em4Var != null) {
            em4Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
