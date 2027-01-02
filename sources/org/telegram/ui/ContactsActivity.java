package org.telegram.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements s84, fq7, cl6, iag {
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public long U;
    public long V;
    public String W;
    public boolean X;
    public xt2 Y;
    public String Z;
    public final t84 a;
    public bf a0;
    public vt2 b;
    public boolean b0;
    public r0b c;
    public boolean c0;
    public a89 d;
    public final xj6 d0;
    public ox6 e;
    public zja e0;
    public h66 f;
    public String f0;
    public boolean g0;
    public ut2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public zja n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public jq4 s;
    public boolean w;
    public w91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new t84(0, this, q33.h, 380L, 1.0f);
        this.phonebookRow = 0;
        this.w = true;
        this.P = true;
        this.Q = true;
        this.R = true;
        this.S = true;
        this.T = true;
        this.W = null;
        this.X = true;
        this.b0 = true;
        this.d0 = new xj6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    @Override // cl6
    public final o25 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            vt2 vt2Var = this.b;
            ArrayList arrayList = vt2Var.R;
            vt2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((c46) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // iag
    public final View Y() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.T8));
        hashSet.add(Integer.valueOf(eve.R8));
        hashSet.add(Integer.valueOf(eve.j6));
        hashSet.add(Integer.valueOf(eve.u6));
        hashSet.add(Integer.valueOf(eve.t9));
        hashSet.add(Integer.valueOf(eve.u9));
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.g6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.s6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.X5));
    }

    @Override // org.telegram.ui.ActionBar.e, cl6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        a89 a89Var = this.d;
        return a89Var == null || a89Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012f  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        String str;
        LaunchActivity launchActivity;
        this.H = false;
        this.y = false;
        if (this.L) {
            boolean z = this.M;
            sja sjaVar = this.simpleActionBar;
            if (z) {
                sjaVar.setTitle(md6.M0(2131745184, null));
            } else {
                sjaVar.setTitle(md6.M0(this.N ? 2131747864 : 2131747871, null));
            }
        } else {
            this.simpleActionBar.setTitle(md6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, pm.M(54.0f), md6.M0(2131751521, null));
        byte b = 8;
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, b));
        yja E = this.simpleActionBar.E();
        zja a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(md6.M0(2131745341, null));
        zja zjaVar = this.e0;
        zjaVar.O();
        zjaVar.H0 = new m30(this, (byte) 7);
        byte b2 = 1;
        if (!this.N && !this.M) {
            zja a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(md6.M0(2131754887, null));
        }
        this.d = new a89(context, null);
        this.h = new ut2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = lc2.y(3, getMessagesController().O0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                vt2 vt2Var = new vt2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = vt2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                vt2Var.Y(i3, false);
                vt2 vt2Var2 = this.b;
                vt2Var2.Q = 17.0f;
                vt2Var2.L = this.c0;
                w91 w91Var = new w91(b2, context, this);
                this.x = w91Var;
                this.fragmentView = w91Var;
                this.d.z1();
                fwe.h(eve.U6, getResourceProvider(), this.x);
                fl4 fl4Var = new fl4(context, null);
                fl4Var.setViewType(29);
                fl4Var.x = false;
                r0b r0bVar = new r0b(context, fl4Var, 1, null);
                this.c = r0bVar;
                r0bVar.addView(fl4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(md6.M0(2131747703, null));
                this.c.e.setText(md6.M0(2131745336, null));
                this.x.addView(this.c, f2i.d(-1, -1.0f, jq7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                wb3 wb3Var = new wb3();
                wb3Var.C = false;
                wb3Var.n(150L);
                wb3Var.m = false;
                this.d.setItemAnimator(wb3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                a89 a89Var = this.d;
                h66 h66Var = new h66(1, false);
                this.f = h66Var;
                a89Var.setLayoutManager(h66Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new ox6(this.d, this.f);
                this.x.addView(this.d, f2i.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                a89 a89Var2 = this.d;
                a89Var2.a2 = true;
                a89Var2.b2 = false;
                a89Var2.setOnItemClickListener(new ri((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new tt2(this));
                this.d.setOnScrollListener(new wt2(this));
                if (!this.N && !this.M) {
                    jq4 jq4Var = new jq4(this.resourceProvider, context, false);
                    this.s = jq4Var;
                    this.x.addView(jq4Var, jq4.b());
                    this.s.setOnClickListener(new x71(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(md6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    sja sjaVar2 = this.simpleActionBar;
                    if (sjaVar2.V(true, false)) {
                        sjaVar2.setSearchFieldText(str);
                    }
                    this.Z = null;
                }
                l0();
                setBulletinDelegate(new oz(this, b));
                launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.j1.d.add(this);
                }
                View view = this.fragmentView;
                tt2 tt2Var = new tt2(this);
                WeakHashMap weakHashMap = eqf.a;
                wpf.i(view, tt2Var);
                return this.fragmentView;
            }
            jlb O0 = getMessagesController().O0(Long.valueOf(this.U));
            i2 = (!lc2.y(3, O0) || lc2.t0(O0)) ? 0 : 2;
        }
        i = i2;
        vt2 vt2Var3 = new vt2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = vt2Var3;
        if (this.n != null) {
        }
        vt2Var3.Y(i3, false);
        vt2 vt2Var22 = this.b;
        vt2Var22.Q = 17.0f;
        vt2Var22.L = this.c0;
        w91 w91Var2 = new w91(b2, context, this);
        this.x = w91Var2;
        this.fragmentView = w91Var2;
        this.d.z1();
        fwe.h(eve.U6, getResourceProvider(), this.x);
        fl4 fl4Var2 = new fl4(context, null);
        fl4Var2.setViewType(29);
        fl4Var2.x = false;
        r0b r0bVar2 = new r0b(context, fl4Var2, 1, null);
        this.c = r0bVar2;
        r0bVar2.addView(fl4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(md6.M0(2131747703, null));
        this.c.e.setText(md6.M0(2131745336, null));
        this.x.addView(this.c, f2i.d(-1, -1.0f, jq7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        wb3 wb3Var2 = new wb3();
        wb3Var2.C = false;
        wb3Var2.n(150L);
        wb3Var2.m = false;
        this.d.setItemAnimator(wb3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        a89 a89Var3 = this.d;
        h66 h66Var2 = new h66(1, false);
        this.f = h66Var2;
        a89Var3.setLayoutManager(h66Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new ox6(this.d, this.f);
        this.x.addView(this.d, f2i.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        a89 a89Var22 = this.d;
        a89Var22.a2 = true;
        a89Var22.b2 = false;
        a89Var22.setOnItemClickListener(new ri((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new tt2(this));
        this.d.setOnScrollListener(new wt2(this));
        if (!this.N) {
            jq4 jq4Var2 = new jq4(this.resourceProvider, context, false);
            this.s = jq4Var2;
            this.x.addView(jq4Var2, jq4.b());
            this.s.setOnClickListener(new x71(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(md6.M0(2131751640, null));
        }
        str = this.Z;
        if (str != null) {
        }
        l0();
        setBulletinDelegate(new oz(this, b));
        launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        tt2 tt2Var2 = new tt2(this);
        WeakHashMap weakHashMap2 = eqf.a;
        wpf.i(view2, tt2Var2);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a89 a89Var;
        if (i == jq7.N) {
            vt2 vt2Var = this.b;
            if (vt2Var != null) {
                if (!this.r) {
                    vt2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                d89 adapter = this.d.getAdapter();
                ut2 ut2Var = this.h;
                if (adapter == ut2Var) {
                    ut2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = jq7.c0;
            int i4 = jq7.s;
            if (i != i3) {
                if (i != i4 || this.O) {
                    return;
                }
                removeSelfFromStack(true);
                return;
            }
            if (this.N && this.O) {
                eub eubVar = (eub) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", eubVar.id);
                jq7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new ku1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = rd7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (a89Var = this.d) != null) {
            int childCount = a89Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof vhf) {
                    ((vhf) childAt).i(intValue);
                }
            }
        }
        int i7 = rd7.A5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.j0) {
            return;
        }
        this.j0 = true;
        o1 o1Var = this.k0;
        pm.r(o1Var);
        pm.i3(o1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override // cl6
    public final o25 e() {
        return getBaseSimpleGlass().e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        w92 w92Var = new w92(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new hwe(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        }
        arrayList.add(new hwe(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        arrayList.add(new hwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f7));
        arrayList.add(new hwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.g7));
        arrayList.add(new hwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.h7));
        arrayList.add(new hwe(this.d, 0, new Class[]{vhf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, w92Var, eve.h6));
        arrayList.add(new hwe(this.d, 262148, new Class[]{wre.class}, new String[]{"textView"}, (Drawable[]) null, (gwe) null, eve.i6));
        jq4 jq4Var = this.s;
        if (jq4Var != null) {
            arrayList.add(new hwe(jq4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.J9));
            arrayList.add(new hwe(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.K9));
        }
        return arrayList;
    }

    public final void h0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !yhf.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(sk.v(parentActivity, new qt2(this, (byte) 1)).a);
            return;
        }
        this.h0 = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_CONTACTS");
        arrayList.add("android.permission.WRITE_CONTACTS");
        arrayList.add("android.permission.GET_ACCOUNTS");
        try {
            parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void i0() {
        r0b r0bVar = this.c;
        if (r0bVar != null) {
            r0bVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        jq4 jq4Var = this.s;
        if (jq4Var != null) {
            jq4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void k0() {
        vt2 vt2Var;
        jq4 jq4Var = this.s;
        if (jq4Var == null || (vt2Var = this.b) == null) {
            return;
        }
        jq4Var.e((!this.w || this.H || vt2Var.M) ? false : true, true);
    }

    public final void l0() {
        vt2 vt2Var = this.b;
        boolean z = vt2Var != null && vt2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(md6.M0(z ? 2131745263 : 2131745341, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void m0(w8d w8dVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            xt2 xt2Var = this.Y;
            if (xt2Var != null) {
                xt2Var.b(w8dVar);
                if (this.T) {
                    this.Y = null;
                }
            }
            if (this.S) {
                finishFragment();
                return;
            }
            return;
        }
        if (getParentActivity() != null) {
            if (w8dVar.bot) {
                if (w8dVar.bot_nochats) {
                    try {
                        d41.b0(this).t(md6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    jlb O0 = getMessagesController().O0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = lc2.w(4, O0);
                    bf bfVar = alertDialog$Builder.a;
                    if (w) {
                        bfVar.V = md6.M0(2131754454, null);
                        bfVar.X = md6.M0(2131754453, null);
                        alertDialog$Builder.j(md6.M0(2131754459, null), new i72(this, w8dVar, str));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
                    } else {
                        bfVar.X = md6.M0(2131752509, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                    }
                    showDialog(bfVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(R.string.AppName, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M0;
            byte b = 0;
            String b0 = md6.b0(this.W, hif.r(w8dVar));
            if (w8dVar.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = tm6.p(b0, "\n\n", md6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                fwe.X(editTextBoldCursor, eve.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(eve.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new u(editTextBoldCursor, (byte) 20));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            bfVar2.X = b0;
            alertDialog$Builder2.j(md6.M0(2131747363, null), new st2(this, w8dVar, editTextBoldCursor, b));
            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
            showDialog(bfVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = pm.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = pm.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    public final void n0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            xj6 xj6Var = this.d0;
            if (i >= childCount) {
                xj6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof vhf) {
                vhf vhfVar = (vhf) childAt;
                if (xj6Var.h(vhfVar.getDialogId()) >= 0) {
                    vhfVar.c(false, true);
                }
            } else if (childAt instanceof ww8) {
                ww8 ww8Var = (ww8) childAt;
                if (xj6Var.h(ww8Var.getDialogId()) >= 0) {
                    ww8Var.u(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            sja sjaVar = this.simpleActionBar;
            if (!sjaVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                sjaVar.y(true);
            }
        } else if (z) {
            n0();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        Activity parentActivity;
        super.onBecomeFullyVisible();
        if (!this.g0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.g0 = false;
        if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (!parentActivity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                h0(true);
                return;
            }
            bf bfVar = sk.v(parentActivity, new qt2(this, (byte) 0)).a;
            this.a0 = bfVar;
            showDialog(bfVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        bf bfVar = this.a0;
        if (bfVar == null || dialog != bfVar || getParentActivity() == null || !this.b0) {
            return;
        }
        h0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        jq7.f(this.currentAccount).b(this, jq7.N);
        jq7.f(this.currentAccount).b(this, 2);
        jq7.f(this.currentAccount).b(this, jq7.c0);
        jq7.f(this.currentAccount).b(this, jq7.s);
        this.g0 = yhf.h(this.currentAccount).Y;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.I = bundle.getBoolean("onlyUsers", false);
            this.L = this.arguments.getBoolean("destroyAfterSelect", false);
            this.M = this.arguments.getBoolean("returnAsResult", false);
            this.N = this.arguments.getBoolean("createSecretChat", false);
            this.W = this.arguments.getString("selectAlertString");
            this.X = this.arguments.getBoolean("allowUsernameSearch", true);
            this.R = this.arguments.getBoolean("needForwardCount", true);
            this.Q = this.arguments.getBoolean("allowBots", true);
            this.P = this.arguments.getBoolean("allowSelf", true);
            this.U = this.arguments.getLong("channelId", 0L);
            this.S = this.arguments.getBoolean("needFinishFragment", true);
            this.V = this.arguments.getLong("chat_id", 0L);
            this.c0 = this.arguments.getBoolean("disableSections", false);
            this.T = this.arguments.getBoolean("resetDelegate", false);
            this.J = this.arguments.getBoolean("needPhonebook", false);
            this.K = this.arguments.getBoolean("hasMainTabs", false);
        } else {
            this.J = true;
        }
        if (!this.N && !this.M) {
            this.r = yda.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.l0 = this.K ? pm.M(72.0f) : 0;
        this.m0 = this.K ? pm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.N);
        jq7.f(this.currentAccount).n(this, 2);
        jq7.f(this.currentAccount).n(this, jq7.c0);
        jq7.f(this.currentAccount).n(this, jq7.s);
        this.Y = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        wh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        j0();
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        wu2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = rd7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            xc4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vt2 vt2Var = this.b;
        if (vt2Var != null) {
            vt2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                a89 a89Var = this.d;
                if (a89Var != null) {
                    a89Var.F1();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationProgress(boolean z, float f) {
        super.onTransitionAnimationProgress(z, f);
        View view = this.fragmentView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final /* synthetic */ void p0(int i) {
        rd7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        jq7.f(this.currentAccount).k(jq7.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        h0(false);
    }

    @Override // iag
    public final void q(mbg mbgVar) {
        this.p0 = mbgVar.a.f(8).d;
        i0();
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", wu2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        d89 adapter = this.d.getAdapter();
        ut2 ut2Var = this.h;
        xj6 xj6Var = this.d0;
        if (adapter == ut2Var) {
            ut2Var.getClass();
            Object E = this.h.E(i2);
            if (!xj6Var.i() && (view instanceof ww8)) {
                ww8 ww8Var = (ww8) view;
                if (ww8Var.getUser() == null || !ww8Var.getUser().contact) {
                    return;
                }
                u0(ww8Var);
                return;
            }
            if (!(E instanceof w8d)) {
                if (!(E instanceof String)) {
                    if (E instanceof tu2) {
                        tu2 tu2Var = (tu2) E;
                        sk.u(this, tu2Var.i, tu2Var.j, (String) tu2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (rd7.w1(this.currentAccount).B2()) {
                    kzg.b(this.currentAccount);
                    return;
                }
                xm7 xm7Var = new xm7(this, getParentActivity());
                xm7Var.D0(str, true);
                xm7Var.show();
                return;
            }
            w8d w8dVar = (w8d) E;
            ut2 ut2Var2 = this.h;
            int size = ut2Var2.d.size();
            int size2 = ut2Var2.K.size();
            jv9 jv9Var = ut2Var2.f;
            int size3 = jv9Var.e.size();
            int size4 = jv9Var.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(w8dVar);
                getMessagesController().o4(arrayList, false);
                hg7.c0(this.currentAccount).s1(arrayList, null, false, true);
            }
            if (this.M) {
                m0(w8dVar, true, null);
                return;
            }
            if (this.N) {
                if (w8dVar.id != yhf.h(this.currentAccount).e()) {
                    this.O = true;
                    jx9.i(this.currentAccount).A(getParentActivity(), w8dVar);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", w8dVar.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new ku1(bundle), this.S);
                return;
            }
            return;
        }
        this.b.getClass();
        int S = this.b.S(i2);
        int Q = this.b.Q(i2);
        if (Q < 0 || S < 0) {
            return;
        }
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof xu2)) {
            jq4 jq4Var = this.s;
            if (jq4Var != null) {
                jq4Var.performClick();
                return;
            }
            return;
        }
        if (!xj6Var.i() && (view instanceof vhf)) {
            u0((vhf) view);
            return;
        }
        if ((this.I && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof w8d) {
                w8d w8dVar2 = (w8d) O;
                if (this.M) {
                    m0(w8dVar2, true, null);
                    return;
                }
                if (this.N) {
                    this.O = true;
                    jx9.i(this.currentAccount).A(getParentActivity(), w8dVar2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", w8dVar2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new ku1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof tu2) {
                ArrayList arrayList2 = ((tu2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = md6.M0(2131748748, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = md6.M0(R.string.AppName, null);
                alertDialog$Builder.j(md6.M0(2131747363, null), new i72((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new fa1(null));
                    return;
                }
                return;
            } else if (rd7.w1(this.currentAccount).B2()) {
                kzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new zt5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (rd7.w1(this.currentAccount).B2()) {
                    kzg.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                ye5 ye5Var = new ye5(null);
                ye5Var.d = j;
                presentFragment(ye5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (rd7.w1(this.currentAccount).B2()) {
                kzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new qe5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (rd7.w1(this.currentAccount).B2()) {
                kzg.b(this.currentAccount);
                return;
            }
            SharedPreferences g1 = rd7.g1();
            boolean z = i21.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void t0() {
        if (rd7.w1(this.currentAccount).B2()) {
            kzg.b(this.currentAccount);
        } else {
            new xm7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof vhf;
        boolean z3 = true;
        xj6 xj6Var = this.d0;
        if (z2) {
            vhf vhfVar = (vhf) viewGroup;
            long dialogId = vhfVar.getDialogId();
            if (xj6Var.h(dialogId) >= 0) {
                xj6Var.l(dialogId);
                vhfVar.c(false, true);
            } else if (vhfVar.getCurrentObject() instanceof w8d) {
                xj6Var.k(dialogId, (w8d) vhfVar.getCurrentObject());
                vhfVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof ww8)) {
                return;
            }
            ww8 ww8Var = (ww8) viewGroup;
            long dialogId2 = ww8Var.getDialogId();
            if (xj6Var.h(dialogId2) >= 0) {
                xj6Var.l(dialogId2);
                ww8Var.u(false, true);
            } else if (ww8Var.getUser() != null) {
                xj6Var.k(dialogId2, ww8Var.getUser());
                ww8Var.u(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.N()) {
            if (z) {
                pm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(xj6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        } else if (xj6Var.i()) {
            n0();
            return;
        }
        this.simpleActionBar.Z(xj6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // cl6
    public final void x() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        ox6 ox6Var = this.e;
        ox6Var.b = 1;
        ox6Var.g(0, 0, false, false);
    }

    @Override // cl6
    public final void J() {
    }

    @Override // iag
    public final void W() {
    }

    @Override // iag
    public final void y() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
