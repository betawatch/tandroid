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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements b94, ap7, jk6, f4d {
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
    public uu2 V;
    public String W;
    public hd X;
    public boolean Y;
    public boolean Z;
    public final c94 a;
    public final ej6 a0;
    public ru2 b;
    public doa b0;
    public o5b c;
    public String c0;
    public l99 d;
    public boolean d0;
    public lx6 e;
    public long e0;
    public a66 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public qu2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public doa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public wq4 s;
    public boolean w;
    public y81 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new c94(0, this, t43.h, 380L, 1.0f);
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
        this.a0 = new ej6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 19);
    }

    @Override // jk6
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    @Override // f4d
    public final View Q() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, jk6
    public final boolean V(MotionEvent motionEvent, boolean z) {
        l99 l99Var = this.d;
        return l99Var == null || l99Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    public final void a0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !pdc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(ij.v(parentActivity, new mu2(this, (byte) 1)).a);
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
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Z8));
        hashSet.add(Integer.valueOf(pqb.X8));
        hashSet.add(Integer.valueOf(pqb.p6));
        hashSet.add(Integer.valueOf(pqb.A6));
        hashSet.add(Integer.valueOf(pqb.z9));
        hashSet.add(Integer.valueOf(pqb.A9));
        hashSet.add(Integer.valueOf(pqb.e7));
        hashSet.add(Integer.valueOf(pqb.f7));
        hashSet.add(Integer.valueOf(pqb.m6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    public final void b0() {
        o5b o5bVar = this.c;
        if (o5bVar != null) {
            o5bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    public final void c0() {
        wq4 wq4Var = this.s;
        if (wq4Var != null) {
            wq4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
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
            vna vnaVar = this.simpleActionBar;
            if (z) {
                vnaVar.setTitle(sc6.M0(2131745381, null));
            } else {
                vnaVar.setTitle(sc6.M0(this.K ? 2131748009 : 2131748016, null));
            }
        } else {
            this.simpleActionBar.setTitle(sc6.M0(2131751737, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        }
        this.simpleActionBar.r().c(100, R.drawable.msg_delete, gl.M(54.0f), sc6.M0(2131751555, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, b));
        coa v = this.simpleActionBar.v();
        doa a = v.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(sc6.M0(2131745532, null));
        doa doaVar = this.b0;
        doaVar.N();
        doaVar.C0 = new q10(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            doa a2 = v.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(sc6.M0(2131754887, null));
        }
        this.d = new l99(context, null);
        this.h = new qu2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = fd2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                ru2 ru2Var = new ru2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = ru2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                ru2Var.Y(i3, false);
                ru2 ru2Var2 = this.b;
                ru2Var2.N = 17.0f;
                ru2Var2.I = this.Z;
                y81 y81Var = new y81(b2, context, this);
                this.x = y81Var;
                this.fragmentView = y81Var;
                this.d.u1();
                nrb.h(pqb.a7, getResourceProvider(), this.x);
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setViewType(29);
                pl4Var.x = false;
                o5b o5bVar = new o5b(context, pl4Var, 1, null);
                this.c = o5bVar;
                o5bVar.addView(pl4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(sc6.M0(2131747890, null));
                this.c.e.setText(sc6.M0(2131745527, null));
                this.x.addView(this.c, que.d(-1, -1.0f, ep7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                ic3 ic3Var = new ic3();
                ic3Var.C = false;
                ic3Var.n(150L);
                ic3Var.m = false;
                this.d.setItemAnimator(ic3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                l99 l99Var = this.d;
                a66 a66Var = new a66(1, false);
                this.f = a66Var;
                l99Var.setLayoutManager(a66Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new lx6(this.d, this.f);
                this.x.addView(this.d, que.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                l99 l99Var2 = this.d;
                l99Var2.X1 = true;
                l99Var2.Y1 = false;
                l99Var2.setOnItemClickListener(new vg((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new pu2(this));
                this.d.setOnScrollListener(new su2(this));
                if (!this.K && !this.J) {
                    wq4 wq4Var = new wq4(this.resourceProvider, context, false);
                    this.s = wq4Var;
                    this.x.addView(wq4Var, wq4.b());
                    this.s.setOnClickListener(new t81(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(sc6.M0(2131751674, null));
                }
                str = this.W;
                if (str != null) {
                    vna vnaVar2 = this.simpleActionBar;
                    if (vnaVar2.F(true, false)) {
                        vnaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                e0();
                setBulletinDelegate(new s10(this, b));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                pu2 pu2Var = new pu2(this);
                WeakHashMap weakHashMap = zjc.a;
                rjc.i(view, pu2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!fd2.y(3, M0) || fd2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        ru2 ru2Var3 = new ru2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = ru2Var3;
        if (this.n != null) {
        }
        ru2Var3.Y(i3, false);
        ru2 ru2Var22 = this.b;
        ru2Var22.N = 17.0f;
        ru2Var22.I = this.Z;
        y81 y81Var2 = new y81(b2, context, this);
        this.x = y81Var2;
        this.fragmentView = y81Var2;
        this.d.u1();
        nrb.h(pqb.a7, getResourceProvider(), this.x);
        pl4 pl4Var2 = new pl4(context, null);
        pl4Var2.setViewType(29);
        pl4Var2.x = false;
        o5b o5bVar2 = new o5b(context, pl4Var2, 1, null);
        this.c = o5bVar2;
        o5bVar2.addView(pl4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(sc6.M0(2131747890, null));
        this.c.e.setText(sc6.M0(2131745527, null));
        this.x.addView(this.c, que.d(-1, -1.0f, ep7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        ic3 ic3Var2 = new ic3();
        ic3Var2.C = false;
        ic3Var2.n(150L);
        ic3Var2.m = false;
        this.d.setItemAnimator(ic3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        l99 l99Var3 = this.d;
        a66 a66Var2 = new a66(1, false);
        this.f = a66Var2;
        l99Var3.setLayoutManager(a66Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new lx6(this.d, this.f);
        this.x.addView(this.d, que.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        l99 l99Var22 = this.d;
        l99Var22.X1 = true;
        l99Var22.Y1 = false;
        l99Var22.setOnItemClickListener(new vg((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new pu2(this));
        this.d.setOnScrollListener(new su2(this));
        if (!this.K) {
            wq4 wq4Var2 = new wq4(this.resourceProvider, context, false);
            this.s = wq4Var2;
            this.x.addView(wq4Var2, wq4.b());
            this.s.setOnClickListener(new t81(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(sc6.M0(2131751674, null));
        }
        str = this.W;
        if (str != null) {
        }
        e0();
        setBulletinDelegate(new s10(this, b));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        pu2 pu2Var2 = new pu2(this);
        WeakHashMap weakHashMap2 = zjc.a;
        rjc.i(view2, pu2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        ru2 ru2Var;
        wq4 wq4Var = this.s;
        if (wq4Var == null || (ru2Var = this.b) == null) {
            return;
        }
        wq4Var.e((!this.w || this.E || ru2Var.J) ? false : true, true);
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l99 l99Var;
        if (i == ep7.N) {
            ru2 ru2Var = this.b;
            if (ru2Var != null) {
                if (!this.r) {
                    ru2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                r99 adapter = this.d.getAdapter();
                qu2 qu2Var = this.h;
                if (adapter == qu2Var) {
                    qu2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = ep7.a0;
            int i4 = ep7.s;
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
                ep7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new cv1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = ce7.s5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (l99Var = this.d) != null) {
            int childCount = l99Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof mdc) {
                    ((mdc) childAt).i(intValue);
                }
            }
        }
        int i7 = ce7.s5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        gl.r(p1Var);
        gl.e3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        ru2 ru2Var = this.b;
        boolean z = ru2Var != null && ru2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(sc6.M0(z ? 2131745454 : 2131745532, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void f0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            uu2 uu2Var = this.V;
            if (uu2Var != null) {
                uu2Var.b(user);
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
                        e31.b0(this).t(sc6.M0(2131753093, null), null).j();
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = fd2.w(4, M0);
                    hd hdVar = alertDialog$Builder.a;
                    if (w) {
                        hdVar.S = sc6.M0(2131754454, null);
                        hdVar.U = sc6.M0(2131754453, null);
                        alertDialog$Builder.j(sc6.M0(2131754459, null), new w72(this, user, str));
                        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    } else {
                        hdVar.U = sc6.M0(2131752539, null);
                        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                    }
                    showDialog(hdVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = sc6.M0(R.string.AppName, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            byte b = 0;
            String b0 = sc6.b0(this.T, cec.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = me4.y(b0, "\n\n", sc6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                nrb.X(editTextBoldCursor, pqb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(pqb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new tu2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            hdVar2.U = b0;
            alertDialog$Builder2.j(sc6.M0(2131747550, null), new ou2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = gl.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = gl.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    public final void g0() {
        this.simpleActionBar.y();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            ej6 ej6Var = this.a0;
            if (i >= childCount) {
                ej6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof mdc) {
                mdc mdcVar = (mdc) childAt;
                if (ej6Var.h(mdcVar.getDialogId()) >= 0) {
                    mdcVar.c(false, true);
                }
            } else if (childAt instanceof hx8) {
                hx8 hx8Var = (hx8) childAt;
                if (ej6Var.h(hx8Var.getDialogId()) >= 0) {
                    hx8Var.A(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ka2 ka2Var = new ka2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new prb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.d6));
        }
        arrayList.add(new prb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.s8));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.m7));
        arrayList.add(new prb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.n7));
        arrayList.add(new prb(this.d, 0, new Class[]{mdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ka2Var, pqb.n6));
        arrayList.add(new prb(this.d, 262148, new Class[]{hnb.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, pqb.o6));
        wq4 wq4Var = this.s;
        if (wq4Var != null) {
            arrayList.add(new prb(wq4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.P9));
            arrayList.add(new prb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.Q9));
        }
        return arrayList;
    }

    public final /* synthetic */ void h0(int i) {
        ce7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        ep7.f(this.currentAccount).k(ep7.S5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        a0(false);
    }

    public final void i0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // jk6
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(View view, int i, int i2) {
        r99 adapter = this.d.getAdapter();
        qu2 qu2Var = this.h;
        ej6 ej6Var = this.a0;
        if (adapter == qu2Var) {
            qu2Var.getClass();
            Object E = this.h.E(i2);
            if (!ej6Var.i() && (view instanceof hx8)) {
                hx8 hx8Var = (hx8) view;
                if (hx8Var.getUser() == null || !hx8Var.getUser().contact) {
                    return;
                }
                l0(hx8Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof rv2) {
                        rv2 rv2Var = (rv2) E;
                        ij.u(this, rv2Var.i, rv2Var.j, (String) rv2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (ce7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                cn7 cn7Var = new cn7(this, getParentActivity());
                cn7Var.I0(str, true);
                cn7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            qu2 qu2Var2 = this.h;
            int size = qu2Var2.d.size();
            int size2 = qu2Var2.I.size();
            cy9 cy9Var = qu2Var2.f;
            int size3 = cy9Var.e.size();
            int size4 = cy9Var.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().j4(arrayList, false);
                rg7.a0(this.currentAccount).n1(arrayList, null, false, true);
            }
            if (this.J) {
                f0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != pdc.h(this.currentAccount).e()) {
                    this.L = true;
                    h0a.i(this.currentAccount).A(getParentActivity(), user);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof vv2)) {
            wq4 wq4Var = this.s;
            if (wq4Var != null) {
                wq4Var.performClick();
                return;
            }
            return;
        }
        if (!ej6Var.i() && (view instanceof mdc)) {
            l0((mdc) view);
            return;
        }
        if ((this.F && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) O;
                if (this.J) {
                    f0(user2, true, null);
                    return;
                }
                if (this.K) {
                    this.L = true;
                    h0a.i(this.currentAccount).A(getParentActivity(), user2);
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
            if (O instanceof rv2) {
                ArrayList arrayList2 = ((rv2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = sc6.M0(2131748852, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = sc6.M0(R.string.AppName, null);
                alertDialog$Builder.j(sc6.M0(2131747550, null), new w72((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                showDialog(hdVar);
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
            } else if (ce7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ht5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (ce7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                be5 be5Var = new be5(null);
                be5Var.d = j;
                presentFragment(be5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (ce7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new pd5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (ce7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = ce7.e1();
            boolean z = g11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void k0() {
        if (ce7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new cn7(this, getParentActivity()).show();
        }
    }

    public final void l0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof mdc;
        boolean z3 = true;
        ej6 ej6Var = this.a0;
        if (z2) {
            mdc mdcVar = (mdc) viewGroup;
            long dialogId = mdcVar.getDialogId();
            if (ej6Var.h(dialogId) >= 0) {
                ej6Var.l(dialogId);
                mdcVar.c(false, true);
            } else if (mdcVar.getCurrentObject() instanceof TLRPC.User) {
                ej6Var.k(dialogId, (TLRPC.User) mdcVar.getCurrentObject());
                mdcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof hx8)) {
                return;
            }
            hx8 hx8Var = (hx8) viewGroup;
            long dialogId2 = hx8Var.getDialogId();
            if (ej6Var.h(dialogId2) >= 0) {
                ej6Var.l(dialogId2);
                hx8Var.A(false, true);
            } else if (hx8Var.getUser() != null) {
                ej6Var.k(dialogId2, hx8Var.getUser());
                hx8Var.A(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.z()) {
            if (z) {
                gl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.H(ej6Var.m(), false);
                this.simpleActionBar.L();
            }
            z3 = false;
        } else if (ej6Var.i()) {
            g0();
            return;
        }
        this.simpleActionBar.H(ej6Var.m(), z3);
    }

    @Override // f4d
    public final void o(i5d i5dVar) {
        this.m0 = i5dVar.a.f(8).d;
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.z()) {
            vna vnaVar = this.simpleActionBar;
            if (!vnaVar.L) {
                return super.onBackPressed(z);
            }
            if (z) {
                vnaVar.o(true);
            }
        } else if (z) {
            g0();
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
                a0(true);
                return;
            }
            hd hdVar = ij.v(parentActivity, new mu2(this, (byte) 0)).a;
            this.X = hdVar;
            showDialog(hdVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        hd hdVar = this.X;
        if (hdVar == null || dialog != hdVar || getParentActivity() == null || !this.Y) {
            return;
        }
        a0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ep7.f(this.currentAccount).b(this, ep7.N);
        ep7.f(this.currentAccount).b(this, 2);
        ep7.f(this.currentAccount).b(this, ep7.a0);
        ep7.f(this.currentAccount).b(this, ep7.s);
        this.d0 = pdc.h(this.currentAccount).V;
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
            this.r = kha.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? gl.M(72.0f) : 0;
        this.j0 = this.H ? gl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ep7.f(this.currentAccount).n(this, ep7.N);
        ep7.f(this.currentAccount).n(this, 2);
        ep7.f(this.currentAccount).n(this, ep7.a0);
        ep7.f(this.currentAccount).n(this, ep7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        eg0.g(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        c0();
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vna vnaVar = this.simpleActionBar;
        if (vnaVar != null) {
            vnaVar.o(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        uv2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ce7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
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
        ru2 ru2Var = this.b;
        if (ru2Var != null) {
            ru2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                l99 l99Var = this.d;
                if (l99Var != null) {
                    l99Var.A1();
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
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

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            ru2 ru2Var = this.b;
            ArrayList arrayList = ru2Var.O;
            ru2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((v36) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // jk6
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.B0(0);
            return;
        }
        lx6 lx6Var = this.e;
        lx6Var.b = 1;
        lx6Var.k(0, 0, false, false);
    }

    @Override // f4d
    public final void O() {
    }

    @Override // f4d
    public final void w() {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
