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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements za4, nu7, ap6, had {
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
    public qw2 V;
    public String W;
    public ce X;
    public boolean Y;
    public boolean Z;
    public final ab4 a;
    public final vn6 a0;
    public nw2 b;
    public xta b0;
    public gbb c;
    public String c0;
    public ye9 d;
    public boolean d0;
    public n17 e;
    public long e0;
    public pa6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public mw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public xta n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public gt4 s;
    public boolean w;
    public ha1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ab4(0, this, r63.h, 380L, 1.0f);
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
        this.a0 = new vn6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // ap6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // had
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, ap6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        ye9 ye9Var = this.d;
        return ye9Var == null || ye9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.Z8));
        hashSet.add(Integer.valueOf(jwb.X8));
        hashSet.add(Integer.valueOf(jwb.p6));
        hashSet.add(Integer.valueOf(jwb.A6));
        hashSet.add(Integer.valueOf(jwb.z9));
        hashSet.add(Integer.valueOf(jwb.A9));
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !djc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(ck.v(parentActivity, new hw2(this, (byte) 1)).a);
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
            lf4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012d  */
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
            qta qtaVar = this.simpleActionBar;
            if (z) {
                qtaVar.setTitle(jh6.M0(2131745311, null));
            } else {
                qtaVar.setTitle(jh6.M0(this.K ? 2131747990 : 2131747997, null));
            }
        } else {
            this.simpleActionBar.setTitle(jh6.M0(2131751739, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, am.M(54.0f), jh6.M0(2131751557, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, b));
        wta D = this.simpleActionBar.D();
        xta a = D.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(jh6.M0(2131745468, null));
        xta xtaVar = this.b0;
        xtaVar.N();
        xtaVar.E0 = new y20(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            xta a2 = D.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(jh6.M0(2131754887, null));
        }
        this.d = new ye9(context, null);
        this.h = new mw2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = ve2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                nw2 nw2Var = new nw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = nw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                nw2Var.Y(i3, false);
                nw2 nw2Var2 = this.b;
                nw2Var2.N = 17.0f;
                nw2Var2.I = this.Z;
                ha1 ha1Var = new ha1(b2, context, this);
                this.x = ha1Var;
                this.fragmentView = ha1Var;
                this.d.y1();
                hxb.h(jwb.a7, getResourceProvider(), this.x);
                ao4 ao4Var = new ao4(context, null);
                ao4Var.setViewType(29);
                ao4Var.x = false;
                gbb gbbVar = new gbb(context, ao4Var, 1, null);
                this.c = gbbVar;
                gbbVar.addView(ao4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(jh6.M0(2131747829, null));
                this.c.e.setText(jh6.M0(2131745463, null));
                this.x.addView(this.c, b1f.d(-1, -1.0f, ru7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                he3 he3Var = new he3();
                he3Var.C = false;
                he3Var.n(150L);
                he3Var.m = false;
                this.d.setItemAnimator(he3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                ye9 ye9Var = this.d;
                pa6 pa6Var = new pa6(1, false);
                this.f = pa6Var;
                ye9Var.setLayoutManager(pa6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new n17(this.d, this.f);
                this.x.addView(this.d, b1f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                ye9 ye9Var2 = this.d;
                ye9Var2.X1 = true;
                ye9Var2.Y1 = false;
                ye9Var2.setOnItemClickListener(new ph((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new kw2(this));
                this.d.setOnScrollListener(new ow2(this));
                if (!this.K && !this.J) {
                    gt4 gt4Var = new gt4(this.resourceProvider, context, false);
                    this.s = gt4Var;
                    this.x.addView(gt4Var, gt4.b());
                    this.s.setOnClickListener(new u81(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(jh6.M0(2131751676, null));
                }
                str = this.W;
                if (str != null) {
                    this.simpleActionBar.U(str);
                    this.W = null;
                }
                g0();
                setBulletinDelegate(new cz(this, b));
                launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                kw2 kw2Var = new kw2(this);
                WeakHashMap weakHashMap = qpc.a;
                ipc.i(view, kw2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!ve2.y(3, M0) || ve2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        nw2 nw2Var3 = new nw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = nw2Var3;
        if (this.n != null) {
        }
        nw2Var3.Y(i3, false);
        nw2 nw2Var22 = this.b;
        nw2Var22.N = 17.0f;
        nw2Var22.I = this.Z;
        ha1 ha1Var2 = new ha1(b2, context, this);
        this.x = ha1Var2;
        this.fragmentView = ha1Var2;
        this.d.y1();
        hxb.h(jwb.a7, getResourceProvider(), this.x);
        ao4 ao4Var2 = new ao4(context, null);
        ao4Var2.setViewType(29);
        ao4Var2.x = false;
        gbb gbbVar2 = new gbb(context, ao4Var2, 1, null);
        this.c = gbbVar2;
        gbbVar2.addView(ao4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(jh6.M0(2131747829, null));
        this.c.e.setText(jh6.M0(2131745463, null));
        this.x.addView(this.c, b1f.d(-1, -1.0f, ru7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        he3 he3Var2 = new he3();
        he3Var2.C = false;
        he3Var2.n(150L);
        he3Var2.m = false;
        this.d.setItemAnimator(he3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        ye9 ye9Var3 = this.d;
        pa6 pa6Var2 = new pa6(1, false);
        this.f = pa6Var2;
        ye9Var3.setLayoutManager(pa6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new n17(this.d, this.f);
        this.x.addView(this.d, b1f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        ye9 ye9Var22 = this.d;
        ye9Var22.X1 = true;
        ye9Var22.Y1 = false;
        ye9Var22.setOnItemClickListener(new ph((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new kw2(this));
        this.d.setOnScrollListener(new ow2(this));
        if (!this.K) {
            gt4 gt4Var2 = new gt4(this.resourceProvider, context, false);
            this.s = gt4Var2;
            this.x.addView(gt4Var2, gt4.b());
            this.s.setOnClickListener(new u81(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(jh6.M0(2131751676, null));
        }
        str = this.W;
        if (str != null) {
        }
        g0();
        setBulletinDelegate(new cz(this, b));
        launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        kw2 kw2Var2 = new kw2(this);
        WeakHashMap weakHashMap2 = qpc.a;
        ipc.i(view2, kw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        gbb gbbVar = this.c;
        if (gbbVar != null) {
            gbbVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ye9 ye9Var;
        if (i == ru7.N) {
            nw2 nw2Var = this.b;
            if (nw2Var != null) {
                if (!this.r) {
                    nw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                df9 adapter = this.d.getAdapter();
                mw2 mw2Var = this.h;
                if (adapter == mw2Var) {
                    mw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = ru7.c0;
            int i4 = ru7.s;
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
                ru7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new hw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = li7.w5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ye9Var = this.d) != null) {
            int childCount = ye9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof ajc) {
                    ((ajc) childAt).i(intValue);
                }
            }
        }
        int i7 = li7.w5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        am.r(p1Var);
        am.g3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        gt4 gt4Var = this.s;
        if (gt4Var != null) {
            gt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        nw2 nw2Var;
        gt4 gt4Var = this.s;
        if (gt4Var == null || (nw2Var = this.b) == null) {
            return;
        }
        gt4Var.e((!this.w || this.E || nw2Var.J) ? false : true, true);
    }

    public final void g0() {
        nw2 nw2Var = this.b;
        boolean z = nw2Var != null && nw2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(jh6.M0(z ? 2131745390 : 2131745468, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ac2 ac2Var = new ac2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new jxb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        }
        arrayList.add(new jxb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.s8));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.l7));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.m7));
        arrayList.add(new jxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.n7));
        arrayList.add(new jxb(this.d, 0, new Class[]{ajc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ac2Var, jwb.n6));
        arrayList.add(new jxb(this.d, 262148, new Class[]{btb.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, jwb.o6));
        gt4 gt4Var = this.s;
        if (gt4Var != null) {
            arrayList.add(new jxb(gt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.P9));
            arrayList.add(new jxb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Q9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            qw2 qw2Var = this.V;
            if (qw2Var != null) {
                qw2Var.b(user);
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
                        m41.b0(this).t(jh6.M0(2131753095, null), null).j();
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = ve2.w(4, M0);
                    ce ceVar = alertDialog$Builder.a;
                    if (w) {
                        ceVar.S = jh6.M0(2131754454, null);
                        ceVar.U = jh6.M0(2131754453, null);
                        alertDialog$Builder.j(jh6.M0(2131754459, null), new l92(this, user, str));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                    } else {
                        ceVar.U = jh6.M0(2131752541, null);
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                    }
                    showDialog(ceVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = jh6.M0(R.string.AppName, null);
            ce ceVar2 = alertDialog$Builder2.a;
            ceVar2.S = M02;
            byte b = 0;
            String b0 = jh6.b0(this.T, rjc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = ah4.y(b0, "\n\n", jh6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                hxb.X(editTextBoldCursor, jwb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(jwb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new pw2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            ceVar2.U = b0;
            alertDialog$Builder2.j(jh6.M0(2131747489, null), new jw2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = am.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = am.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    public final void i0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            vn6 vn6Var = this.a0;
            if (i >= childCount) {
                vn6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof ajc) {
                ajc ajcVar = (ajc) childAt;
                if (vn6Var.h(ajcVar.getDialogId()) >= 0) {
                    ajcVar.c(false, true);
                }
            } else if (childAt instanceof b39) {
                b39 b39Var = (b39) childAt;
                if (vn6Var.h(b39Var.getDialogId()) >= 0) {
                    b39Var.w(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ap6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void j0(int i) {
        li7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        ru7.f(this.currentAccount).k(ru7.U5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", px2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        df9 adapter = this.d.getAdapter();
        mw2 mw2Var = this.h;
        vn6 vn6Var = this.a0;
        if (adapter == mw2Var) {
            mw2Var.getClass();
            Object E = this.h.E(i2);
            if (!vn6Var.i() && (view instanceof b39)) {
                b39 b39Var = (b39) view;
                if (b39Var.getUser() == null || !b39Var.getUser().contact) {
                    return;
                }
                n0(b39Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof mx2) {
                        mx2 mx2Var = (mx2) E;
                        ck.u(this, mx2Var.i, mx2Var.j, (String) mx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (li7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                fr7 fr7Var = new fr7(this, getParentActivity());
                fr7Var.C0(str, true);
                fr7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            mw2 mw2Var2 = this.h;
            int size = mw2Var2.d.size();
            int size2 = mw2Var2.I.size();
            g3a g3aVar = mw2Var2.f;
            int size3 = g3aVar.e.size();
            int size4 = g3aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                zk7.a0(this.currentAccount).o1(arrayList, null, false, true);
            }
            if (this.J) {
                h0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != djc.h(this.currentAccount).e()) {
                    this.L = true;
                    l5a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new hw1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof qx2)) {
            gt4 gt4Var = this.s;
            if (gt4Var != null) {
                gt4Var.performClick();
                return;
            }
            return;
        }
        if (!vn6Var.i() && (view instanceof ajc)) {
            n0((ajc) view);
            return;
        }
        if ((this.F && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) O;
                if (this.J) {
                    h0(user2, true, null);
                    return;
                }
                if (this.K) {
                    this.L = true;
                    l5a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new hw1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof mx2) {
                ArrayList arrayList2 = ((mx2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = jh6.M0(2131748836, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.U = M0;
                ceVar.S = jh6.M0(R.string.AppName, null);
                alertDialog$Builder.j(jh6.M0(2131747489, null), new l92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new ta1(null));
                    return;
                }
                return;
            } else if (li7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ux5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (li7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                oi5 oi5Var = new oi5(null);
                oi5Var.d = j;
                presentFragment(oi5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (li7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ei5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (li7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = li7.e1();
            boolean z = o21.a;
            presentFragment(new w8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void m0() {
        if (li7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new fr7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof ajc;
        boolean z3 = true;
        vn6 vn6Var = this.a0;
        if (z2) {
            ajc ajcVar = (ajc) viewGroup;
            long dialogId = ajcVar.getDialogId();
            if (vn6Var.h(dialogId) >= 0) {
                vn6Var.l(dialogId);
                ajcVar.c(false, true);
            } else if (ajcVar.getCurrentObject() instanceof TLRPC.User) {
                vn6Var.k(dialogId, (TLRPC.User) ajcVar.getCurrentObject());
                ajcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof b39)) {
                return;
            }
            b39 b39Var = (b39) viewGroup;
            long dialogId2 = b39Var.getDialogId();
            if (vn6Var.h(dialogId2) >= 0) {
                vn6Var.l(dialogId2);
                b39Var.w(false, true);
            } else if (b39Var.getUser() != null) {
                vn6Var.k(dialogId2, b39Var.getUser());
                b39Var.w(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                am.w1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(vn6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (vn6Var.i()) {
            i0();
            return;
        }
        this.simpleActionBar.Z(vn6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            qta qtaVar = this.simpleActionBar;
            if (!qtaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                qtaVar.x(true);
            }
        } else if (z) {
            i0();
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
                c0(true);
                return;
            }
            ce ceVar = ck.v(parentActivity, new hw2(this, (byte) 0)).a;
            this.X = ceVar;
            showDialog(ceVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ce ceVar = this.X;
        if (ceVar == null || dialog != ceVar || getParentActivity() == null || !this.Y) {
            return;
        }
        c0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ru7.f(this.currentAccount).b(this, ru7.N);
        ru7.f(this.currentAccount).b(this, 2);
        ru7.f(this.currentAccount).b(this, ru7.c0);
        ru7.f(this.currentAccount).b(this, ru7.s);
        this.d0 = djc.h(this.currentAccount).V;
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
            this.r = uma.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? am.M(72.0f) : 0;
        this.j0 = this.H ? am.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.N);
        ru7.f(this.currentAccount).n(this, 2);
        ru7.f(this.currentAccount).n(this, ru7.c0);
        ru7.f(this.currentAccount).n(this, ru7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        oh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null) {
            qtaVar.x(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        px2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = li7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            lf4.g(e, true);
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
        nw2 nw2Var = this.b;
        if (nw2Var != null) {
            nw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ye9 ye9Var = this.d;
                if (ye9Var != null) {
                    ye9Var.E1();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } catch (Exception e2) {
            lf4.g(e2, true);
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

    @Override // had
    public final void p(kbd kbdVar) {
        this.m0 = kbdVar.a.f(8).d;
        d0();
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            nw2 nw2Var = this.b;
            ArrayList arrayList = nw2Var.O;
            nw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((k86) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ap6
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        n17 n17Var = this.e;
        n17Var.b = 1;
        n17Var.d(0, 0, false, false);
    }

    @Override // ap6
    public final void G() {
    }

    @Override // had
    public final void Q() {
    }

    @Override // had
    public final void x() {
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
