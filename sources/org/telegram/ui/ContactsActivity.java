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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements d94, hq7, nl6, x5d {
    public boolean E;
    public boolean F;
    public boolean G;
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
    public long R;
    public long S;
    public String T;
    public boolean U;
    public wu2 V;
    public String W;
    public id X;
    public boolean Y;
    public boolean Z;
    public final e94 a;
    public final ik6 a0;
    public tu2 b;
    public kpa b0;
    public u6b c;
    public String c0;
    public ra9 d;
    public boolean d0;
    public my6 e;
    public long e0;
    public e76 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public su2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public kpa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public br4 s;
    public boolean w;
    public y81 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new e94(0, this, v43.h, 380L, 1.0f);
        this.phonebookRow = 0;
        this.w = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.T = null;
        this.U = true;
        this.Y = true;
        this.a0 = new ik6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 19);
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            tu2 tu2Var = this.b;
            ArrayList arrayList = tu2Var.O;
            tu2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((y46) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // x5d
    public final View Q() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, nl6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        ra9 ra9Var = this.d;
        return ra9Var == null || ra9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.p6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.m6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.y6));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !wec.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(jj.v(parentActivity, new nu2(this, (byte) 1)).a);
            return;
        }
        this.e0 = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_CONTACTS");
        arrayList.add("android.permission.WRITE_CONTACTS");
        arrayList.add("android.permission.GET_ACCOUNTS");
        try {
            parentActivity.requestPermissions((String[]) arrayList.toArray(new String[0]), 1);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void c0() {
        u6b u6bVar = this.c;
        if (u6bVar != null) {
            u6bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        String str;
        LaunchActivity launchActivity;
        this.E = false;
        this.y = false;
        if (this.I) {
            boolean z = this.J;
            cpa cpaVar = this.simpleActionBar;
            if (z) {
                cpaVar.setTitle(xd6.M0(2131745381, null));
            } else {
                cpaVar.setTitle(xd6.M0(this.K ? 2131748009 : 2131748016, null));
            }
        } else {
            this.simpleActionBar.setTitle(xd6.M0(2131751737, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        }
        this.simpleActionBar.r().c(100, R.drawable.msg_delete, hl.M(54.0f), xd6.M0(2131751555, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ug2(this, b));
        jpa u = this.simpleActionBar.u();
        kpa a = u.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(xd6.M0(2131745532, null));
        kpa kpaVar = this.b0;
        kpaVar.N();
        kpaVar.C0 = new q10(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            kpa a2 = u.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(xd6.M0(2131754887, null));
        }
        this.d = new ra9(context, null);
        this.h = new su2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = gd2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                tu2 tu2Var = new tu2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = tu2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                tu2Var.Y(i3, false);
                tu2 tu2Var2 = this.b;
                tu2Var2.N = 17.0f;
                tu2Var2.I = this.Z;
                y81 y81Var = new y81(b2, context, this);
                this.x = y81Var;
                this.fragmentView = y81Var;
                this.d.u1();
                vsb.h(xrb.a7, getResourceProvider(), this.x);
                ul4 ul4Var = new ul4(context, null);
                ul4Var.setViewType(29);
                ul4Var.x = false;
                u6b u6bVar = new u6b(context, ul4Var, 1, null);
                this.c = u6bVar;
                u6bVar.addView(ul4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(xd6.M0(2131747890, null));
                this.c.e.setText(xd6.M0(2131745527, null));
                this.x.addView(this.c, rwe.d(-1, -1.0f, lq7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                lc3 lc3Var = new lc3();
                lc3Var.C = false;
                lc3Var.n(150L);
                lc3Var.m = false;
                this.d.setItemAnimator(lc3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                ra9 ra9Var = this.d;
                e76 e76Var = new e76(1, false);
                this.f = e76Var;
                ra9Var.setLayoutManager(e76Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new my6(this.d, this.f);
                this.x.addView(this.d, rwe.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                ra9 ra9Var2 = this.d;
                ra9Var2.X1 = true;
                ra9Var2.Y1 = false;
                ra9Var2.setOnItemClickListener(new wg((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new qu2(this));
                this.d.setOnScrollListener(new uu2(this));
                if (!this.K && !this.J) {
                    br4 br4Var = new br4(this.resourceProvider, context, false);
                    this.s = br4Var;
                    this.x.addView(br4Var, br4.b());
                    this.s.setOnClickListener(new t81(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(xd6.M0(2131751674, null));
                }
                str = this.W;
                if (str != null) {
                    cpa cpaVar2 = this.simpleActionBar;
                    if (cpaVar2.F(true, false)) {
                        cpaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                f0();
                setBulletinDelegate(new s10(this, b));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                qu2 qu2Var = new qu2(this);
                WeakHashMap weakHashMap = hlc.a;
                zkc.i(view, qu2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!gd2.y(3, M0) || gd2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        tu2 tu2Var3 = new tu2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = tu2Var3;
        if (this.n != null) {
        }
        tu2Var3.Y(i3, false);
        tu2 tu2Var22 = this.b;
        tu2Var22.N = 17.0f;
        tu2Var22.I = this.Z;
        y81 y81Var2 = new y81(b2, context, this);
        this.x = y81Var2;
        this.fragmentView = y81Var2;
        this.d.u1();
        vsb.h(xrb.a7, getResourceProvider(), this.x);
        ul4 ul4Var2 = new ul4(context, null);
        ul4Var2.setViewType(29);
        ul4Var2.x = false;
        u6b u6bVar2 = new u6b(context, ul4Var2, 1, null);
        this.c = u6bVar2;
        u6bVar2.addView(ul4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(xd6.M0(2131747890, null));
        this.c.e.setText(xd6.M0(2131745527, null));
        this.x.addView(this.c, rwe.d(-1, -1.0f, lq7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        lc3 lc3Var2 = new lc3();
        lc3Var2.C = false;
        lc3Var2.n(150L);
        lc3Var2.m = false;
        this.d.setItemAnimator(lc3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        ra9 ra9Var3 = this.d;
        e76 e76Var2 = new e76(1, false);
        this.f = e76Var2;
        ra9Var3.setLayoutManager(e76Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new my6(this.d, this.f);
        this.x.addView(this.d, rwe.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        ra9 ra9Var22 = this.d;
        ra9Var22.X1 = true;
        ra9Var22.Y1 = false;
        ra9Var22.setOnItemClickListener(new wg((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new qu2(this));
        this.d.setOnScrollListener(new uu2(this));
        if (!this.K) {
            br4 br4Var2 = new br4(this.resourceProvider, context, false);
            this.s = br4Var2;
            this.x.addView(br4Var2, br4.b());
            this.s.setOnClickListener(new t81(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(xd6.M0(2131751674, null));
        }
        str = this.W;
        if (str != null) {
        }
        f0();
        setBulletinDelegate(new s10(this, b));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        qu2 qu2Var2 = new qu2(this);
        WeakHashMap weakHashMap2 = hlc.a;
        zkc.i(view2, qu2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        br4 br4Var = this.s;
        if (br4Var != null) {
            br4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ra9 ra9Var;
        if (i == lq7.N) {
            tu2 tu2Var = this.b;
            if (tu2Var != null) {
                if (!this.r) {
                    tu2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                xa9 adapter = this.d.getAdapter();
                su2 su2Var = this.h;
                if (adapter == su2Var) {
                    su2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = lq7.a0;
            int i4 = lq7.s;
            if (i != i3) {
                if (i != i4 || this.L) {
                    return;
                }
                removeSelfFromStack(true);
                return;
            }
            if (this.K && this.L) {
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                lq7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new cv1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = ef7.s5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ra9Var = this.d) != null) {
            int childCount = ra9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof tec) {
                    ((tec) childAt).i(intValue);
                }
            }
        }
        int i7 = ef7.s5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        hl.r(p1Var);
        hl.e3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        tu2 tu2Var;
        br4 br4Var = this.s;
        if (br4Var == null || (tu2Var = this.b) == null) {
            return;
        }
        br4Var.e((!this.w || this.E || tu2Var.J) ? false : true, true);
    }

    public final void f0() {
        tu2 tu2Var = this.b;
        boolean z = tu2Var != null && tu2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(xd6.M0(z ? 2131745454 : 2131745532, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            wu2 wu2Var = this.V;
            if (wu2Var != null) {
                wu2Var.b(user);
                if (this.Q) {
                    this.V = null;
                }
            }
            if (this.P) {
                finishFragment();
                return;
            }
            return;
        }
        if (getParentActivity() != null) {
            if (user.bot) {
                if (user.bot_nochats) {
                    try {
                        e31.b0(this).t(xd6.M0(2131753093, null), null).j();
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = gd2.w(4, M0);
                    id idVar = alertDialog$Builder.a;
                    if (w) {
                        idVar.S = xd6.M0(2131754454, null);
                        idVar.U = xd6.M0(2131754453, null);
                        alertDialog$Builder.j(xd6.M0(2131754459, null), new x72(this, user, str));
                        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    } else {
                        idVar.U = xd6.M0(2131752539, null);
                        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                    }
                    showDialog(idVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = xd6.M0(R.string.AppName, null);
            id idVar2 = alertDialog$Builder2.a;
            idVar2.S = M02;
            byte b = 0;
            String b0 = xd6.b0(this.T, jfc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = uv6.o(b0, "\n\n", xd6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                vsb.X(editTextBoldCursor, xrb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(xrb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new vu2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            idVar2.U = b0;
            alertDialog$Builder2.j(xd6.M0(2131747550, null), new pu2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
            showDialog(idVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = hl.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = hl.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        la2 la2Var = new la2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new xsb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.d6));
        }
        arrayList.add(new xsb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.s8));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.m7));
        arrayList.add(new xsb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.n7));
        arrayList.add(new xsb(this.d, 0, new Class[]{tec.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, la2Var, xrb.n6));
        arrayList.add(new xsb(this.d, 262148, new Class[]{pob.class}, new String[]{"textView"}, (Drawable[]) null, (wsb) null, xrb.o6));
        br4 br4Var = this.s;
        if (br4Var != null) {
            arrayList.add(new xsb(br4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.P9));
            arrayList.add(new xsb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.x();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            ik6 ik6Var = this.a0;
            if (i >= childCount) {
                ik6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof tec) {
                tec tecVar = (tec) childAt;
                if (ik6Var.h(tecVar.getDialogId()) >= 0) {
                    tecVar.c(false, true);
                }
            } else if (childAt instanceof qy8) {
                qy8 qy8Var = (qy8) childAt;
                if (ik6Var.h(qy8Var.getDialogId()) >= 0) {
                    qy8Var.y(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void i0(int i) {
        ef7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        lq7.f(this.currentAccount).k(lq7.S5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // nl6
    public final j15 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", wv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        xa9 adapter = this.d.getAdapter();
        su2 su2Var = this.h;
        ik6 ik6Var = this.a0;
        if (adapter == su2Var) {
            su2Var.getClass();
            Object E = this.h.E(i2);
            if (!ik6Var.i() && (view instanceof qy8)) {
                qy8 qy8Var = (qy8) view;
                if (qy8Var.getUser() == null || !qy8Var.getUser().contact) {
                    return;
                }
                m0(qy8Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof tv2) {
                        tv2 tv2Var = (tv2) E;
                        jj.u(this, tv2Var.i, tv2Var.j, (String) tv2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (ef7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                eo7 eo7Var = new eo7(this, getParentActivity());
                eo7Var.I0(str, true);
                eo7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            su2 su2Var2 = this.h;
            int size = su2Var2.d.size();
            int size2 = su2Var2.I.size();
            jz9 jz9Var = su2Var2.f;
            int size3 = jz9Var.e.size();
            int size4 = jz9Var.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().j4(arrayList, false);
                uh7.a0(this.currentAccount).n1(arrayList, null, false, true);
            }
            if (this.J) {
                g0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != wec.h(this.currentAccount).e()) {
                    this.L = true;
                    o1a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new cv1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof xv2)) {
            br4 br4Var = this.s;
            if (br4Var != null) {
                br4Var.performClick();
                return;
            }
            return;
        }
        if (!ik6Var.i() && (view instanceof tec)) {
            m0((tec) view);
            return;
        }
        if ((this.F && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) O;
                if (this.J) {
                    g0(user2, true, null);
                    return;
                }
                if (this.K) {
                    this.L = true;
                    o1a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new cv1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof tv2) {
                ArrayList arrayList2 = ((tv2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xd6.M0(2131748852, null);
                id idVar = alertDialog$Builder.a;
                idVar.U = M0;
                idVar.S = xd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(xd6.M0(2131747550, null), new x72((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                showDialog(idVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new k91(null));
                    return;
                }
                return;
            } else if (ef7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ku5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (ef7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                ff5 ff5Var = new ff5(null);
                ff5Var.d = j;
                presentFragment(ff5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (ef7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new te5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (ef7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = ef7.e1();
            boolean z = g11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void l0() {
        if (ef7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new eo7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof tec;
        boolean z3 = true;
        ik6 ik6Var = this.a0;
        if (z2) {
            tec tecVar = (tec) viewGroup;
            long dialogId = tecVar.getDialogId();
            if (ik6Var.h(dialogId) >= 0) {
                ik6Var.l(dialogId);
                tecVar.c(false, true);
            } else if (tecVar.getCurrentObject() instanceof TLRPC.User) {
                ik6Var.k(dialogId, (TLRPC.User) tecVar.getCurrentObject());
                tecVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof qy8)) {
                return;
            }
            qy8 qy8Var = (qy8) viewGroup;
            long dialogId2 = qy8Var.getDialogId();
            if (ik6Var.h(dialogId2) >= 0) {
                ik6Var.l(dialogId2);
                qy8Var.y(false, true);
            } else if (qy8Var.getUser() != null) {
                ik6Var.k(dialogId2, qy8Var.getUser());
                qy8Var.y(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.y()) {
            if (z) {
                hl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.H(ik6Var.m(), false);
                this.simpleActionBar.L();
            }
            z3 = false;
        } else if (ik6Var.i()) {
            h0();
            return;
        }
        this.simpleActionBar.H(ik6Var.m(), z3);
    }

    @Override // x5d
    public final void o(a7d a7dVar) {
        this.m0 = a7dVar.a.f(8).d;
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.y()) {
            cpa cpaVar = this.simpleActionBar;
            if (!cpaVar.L) {
                return super.onBackPressed(z);
            }
            if (z) {
                cpaVar.o(true);
            }
        } else if (z) {
            h0();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        Activity parentActivity;
        super.onBecomeFullyVisible();
        if (!this.d0 || (parentActivity = getParentActivity()) == null) {
            return;
        }
        this.d0 = false;
        if (parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
            if (!parentActivity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                b0(true);
                return;
            }
            id idVar = jj.v(parentActivity, new nu2(this, (byte) 0)).a;
            this.X = idVar;
            showDialog(idVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        id idVar = this.X;
        if (idVar == null || dialog != idVar || getParentActivity() == null || !this.Y) {
            return;
        }
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        lq7.f(this.currentAccount).b(this, lq7.N);
        lq7.f(this.currentAccount).b(this, 2);
        lq7.f(this.currentAccount).b(this, lq7.a0);
        lq7.f(this.currentAccount).b(this, lq7.s);
        this.d0 = wec.h(this.currentAccount).V;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.F = bundle.getBoolean("onlyUsers", false);
            this.I = this.arguments.getBoolean("destroyAfterSelect", false);
            this.J = this.arguments.getBoolean("returnAsResult", false);
            this.K = this.arguments.getBoolean("createSecretChat", false);
            this.T = this.arguments.getString("selectAlertString");
            this.U = this.arguments.getBoolean("allowUsernameSearch", true);
            this.O = this.arguments.getBoolean("needForwardCount", true);
            this.N = this.arguments.getBoolean("allowBots", true);
            this.M = this.arguments.getBoolean("allowSelf", true);
            this.R = this.arguments.getLong("channelId", 0L);
            this.P = this.arguments.getBoolean("needFinishFragment", true);
            this.S = this.arguments.getLong("chat_id", 0L);
            this.Z = this.arguments.getBoolean("disableSections", false);
            this.Q = this.arguments.getBoolean("resetDelegate", false);
            this.G = this.arguments.getBoolean("needPhonebook", false);
            this.H = this.arguments.getBoolean("hasMainTabs", false);
        } else {
            this.G = true;
        }
        if (!this.K && !this.J) {
            this.r = qia.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? hl.M(72.0f) : 0;
        this.j0 = this.H ? hl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        lq7.f(this.currentAccount).n(this, lq7.N);
        lq7.f(this.currentAccount).n(this, 2);
        lq7.f(this.currentAccount).n(this, lq7.a0);
        lq7.f(this.currentAccount).n(this, lq7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        eg0.g(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.o(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        wv2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ef7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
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
        tu2 tu2Var = this.b;
        if (tu2Var != null) {
            tu2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ra9 ra9Var = this.d;
                if (ra9Var != null) {
                    ra9Var.A1();
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        } catch (Exception e2) {
            ed4.g(e2, true);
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

    @Override // nl6
    public final void u() {
        if (this.f.K0() < 15) {
            this.d.B0(0);
            return;
        }
        my6 my6Var = this.e;
        my6Var.b = 1;
        my6Var.k(0, 0, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // nl6
    public final j15 z() {
        return getBaseSimpleGlass().d();
    }

    @Override // x5d
    public final void O() {
    }

    @Override // x5d
    public final void v() {
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
