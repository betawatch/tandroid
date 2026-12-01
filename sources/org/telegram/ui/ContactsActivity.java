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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements y94, kr7, km6, c7d {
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
    public pv2 V;
    public String W;
    public hd X;
    public boolean Y;
    public boolean Z;
    public final z94 a;
    public final fl6 a0;
    public mv2 b;
    public sqa b0;
    public a8b c;
    public String c0;
    public ub9 d;
    public boolean d0;
    public kz6 e;
    public long e0;
    public a86 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public lv2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public sqa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public xr4 s;
    public boolean w;
    public k91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new z94(0, this, q53.h, 380L, 1.0f);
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
        this.a0 = new fl6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // km6
    public final g25 A() {
        return getBaseSimpleGlass().f();
    }

    @Override // c7d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, km6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        ub9 ub9Var = this.d;
        return ub9Var == null || ub9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.Z8));
        hashSet.add(Integer.valueOf(etb.X8));
        hashSet.add(Integer.valueOf(etb.p6));
        hashSet.add(Integer.valueOf(etb.A6));
        hashSet.add(Integer.valueOf(etb.z9));
        hashSet.add(Integer.valueOf(etb.A9));
        hashSet.add(Integer.valueOf(etb.e7));
        hashSet.add(Integer.valueOf(etb.f7));
        hashSet.add(Integer.valueOf(etb.m6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !dgc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(ij.v(parentActivity, new gv2(this, (byte) 1)).a);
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
            zd4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e  */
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
            lqa lqaVar = this.simpleActionBar;
            if (z) {
                lqaVar.setTitle(ue6.M0(2131745379, null));
            } else {
                lqaVar.setTitle(ue6.M0(this.K ? 2131748009 : 2131748016, null));
            }
        } else {
            this.simpleActionBar.setTitle(ue6.M0(2131751737, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, gl.M(54.0f), ue6.M0(2131751555, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, b));
        rqa F = this.simpleActionBar.F();
        sqa a = F.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(ue6.M0(2131745530, null));
        sqa sqaVar = this.b0;
        sqaVar.N();
        byte b2 = 7;
        sqaVar.E0 = new b20(this, b2);
        byte b3 = 1;
        if (!this.K && !this.J) {
            sqa a2 = F.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(ue6.M0(2131754887, null));
        }
        this.d = new ub9(context, null);
        this.h = new lv2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = ae2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                mv2 mv2Var = new mv2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = mv2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                mv2Var.Y(i3, false);
                mv2 mv2Var2 = this.b;
                mv2Var2.N = 17.0f;
                mv2Var2.I = this.Z;
                k91 k91Var = new k91(b3, context, this);
                this.x = k91Var;
                this.fragmentView = k91Var;
                this.d.x1();
                cub.h(etb.a7, getResourceProvider(), this.x);
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setViewType(29);
                rm4Var.x = false;
                a8b a8bVar = new a8b(context, rm4Var, 1, null);
                this.c = a8bVar;
                a8bVar.addView(rm4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(ue6.M0(2131747888, null));
                this.c.e.setText(ue6.M0(2131745525, null));
                this.x.addView(this.c, vxe.d(-1, -1.0f, or7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                fd3 fd3Var = new fd3();
                fd3Var.C = false;
                fd3Var.n(150L);
                fd3Var.m = false;
                this.d.setItemAnimator(fd3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                ub9 ub9Var = this.d;
                a86 a86Var = new a86(1, false);
                this.f = a86Var;
                ub9Var.setLayoutManager(a86Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new kz6(this.d, this.f);
                this.x.addView(this.d, vxe.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                ub9 ub9Var2 = this.d;
                ub9Var2.X1 = true;
                ub9Var2.Y1 = false;
                ub9Var2.setOnItemClickListener(new vg(this, i, b));
                this.d.setOnItemLongClickListener(new jv2(this));
                this.d.setOnScrollListener(new nv2(this));
                if (!this.K && !this.J) {
                    xr4 xr4Var = new xr4(this.resourceProvider, context, false);
                    this.s = xr4Var;
                    this.x.addView(xr4Var, xr4.b());
                    this.s.setOnClickListener(new f91(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(ue6.M0(2131751674, null));
                }
                str = this.W;
                if (str != null) {
                    lqa lqaVar2 = this.simpleActionBar;
                    if (lqaVar2.V(true, false)) {
                        lqaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                g0();
                setBulletinDelegate(new fy(this, b2));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                jv2 jv2Var = new jv2(this);
                WeakHashMap weakHashMap = pmc.a;
                hmc.i(view, jv2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!ae2.y(3, M0) || ae2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        mv2 mv2Var3 = new mv2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = mv2Var3;
        if (this.n != null) {
        }
        mv2Var3.Y(i3, false);
        mv2 mv2Var22 = this.b;
        mv2Var22.N = 17.0f;
        mv2Var22.I = this.Z;
        k91 k91Var2 = new k91(b3, context, this);
        this.x = k91Var2;
        this.fragmentView = k91Var2;
        this.d.x1();
        cub.h(etb.a7, getResourceProvider(), this.x);
        rm4 rm4Var2 = new rm4(context, null);
        rm4Var2.setViewType(29);
        rm4Var2.x = false;
        a8b a8bVar2 = new a8b(context, rm4Var2, 1, null);
        this.c = a8bVar2;
        a8bVar2.addView(rm4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(ue6.M0(2131747888, null));
        this.c.e.setText(ue6.M0(2131745525, null));
        this.x.addView(this.c, vxe.d(-1, -1.0f, or7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        fd3 fd3Var2 = new fd3();
        fd3Var2.C = false;
        fd3Var2.n(150L);
        fd3Var2.m = false;
        this.d.setItemAnimator(fd3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        ub9 ub9Var3 = this.d;
        a86 a86Var2 = new a86(1, false);
        this.f = a86Var2;
        ub9Var3.setLayoutManager(a86Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new kz6(this.d, this.f);
        this.x.addView(this.d, vxe.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        ub9 ub9Var22 = this.d;
        ub9Var22.X1 = true;
        ub9Var22.Y1 = false;
        ub9Var22.setOnItemClickListener(new vg(this, i, b));
        this.d.setOnItemLongClickListener(new jv2(this));
        this.d.setOnScrollListener(new nv2(this));
        if (!this.K) {
            xr4 xr4Var2 = new xr4(this.resourceProvider, context, false);
            this.s = xr4Var2;
            this.x.addView(xr4Var2, xr4.b());
            this.s.setOnClickListener(new f91(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(ue6.M0(2131751674, null));
        }
        str = this.W;
        if (str != null) {
        }
        g0();
        setBulletinDelegate(new fy(this, b2));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        jv2 jv2Var2 = new jv2(this);
        WeakHashMap weakHashMap2 = pmc.a;
        hmc.i(view2, jv2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        a8b a8bVar = this.c;
        if (a8bVar != null) {
            a8bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ub9 ub9Var;
        if (i == or7.N) {
            mv2 mv2Var = this.b;
            if (mv2Var != null) {
                if (!this.r) {
                    mv2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                cc9 adapter = this.d.getAdapter();
                lv2 lv2Var = this.h;
                if (adapter == lv2Var) {
                    lv2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = or7.a0;
            int i4 = or7.s;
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
                or7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new ov1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = fg7.s5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ub9Var = this.d) != null) {
            int childCount = ub9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof agc) {
                    ((agc) childAt).i(intValue);
                }
            }
        }
        int i7 = fg7.s5;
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
        xr4 xr4Var = this.s;
        if (xr4Var != null) {
            xr4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        mv2 mv2Var;
        xr4 xr4Var = this.s;
        if (xr4Var == null || (mv2Var = this.b) == null) {
            return;
        }
        xr4Var.e((!this.w || this.E || mv2Var.J) ? false : true, true);
    }

    public final void g0() {
        mv2 mv2Var = this.b;
        boolean z = mv2Var != null && mv2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(ue6.M0(z ? 2131745452 : 2131745530, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new eub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.d6));
        }
        arrayList.add(new eub(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.s8));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.l7));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.m7));
        arrayList.add(new eub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.n7));
        arrayList.add(new eub(this.d, 0, new Class[]{agc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, etb.n6));
        arrayList.add(new eub(this.d, 262148, new Class[]{xpb.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, etb.o6));
        xr4 xr4Var = this.s;
        if (xr4Var != null) {
            arrayList.add(new eub(xr4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.P9));
            arrayList.add(new eub(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Q9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            pv2 pv2Var = this.V;
            if (pv2Var != null) {
                pv2Var.b(user);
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
                        p31.b0(this).t(ue6.M0(2131753093, null), null).j();
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = ae2.w(4, M0);
                    hd hdVar = alertDialog$Builder.a;
                    if (w) {
                        hdVar.S = ue6.M0(2131754454, null);
                        hdVar.U = ue6.M0(2131754453, null);
                        alertDialog$Builder.j(ue6.M0(2131754459, null), new r82(this, user, str));
                        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    } else {
                        hdVar.U = ue6.M0(2131752539, null);
                        alertDialog$Builder.j(ue6.M0(2131747548, null), null);
                    }
                    showDialog(hdVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = ue6.M0(R.string.AppName, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            byte b = 0;
            String b0 = ue6.b0(this.T, rgc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = rw6.o(b0, "\n\n", ue6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                cub.X(editTextBoldCursor, etb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(etb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new ov2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            hdVar2.U = b0;
            alertDialog$Builder2.j(ue6.M0(2131747548, null), new iv2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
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

    public final void i0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            fl6 fl6Var = this.a0;
            if (i >= childCount) {
                fl6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof agc) {
                agc agcVar = (agc) childAt;
                if (fl6Var.h(agcVar.getDialogId()) >= 0) {
                    agcVar.c(false, true);
                }
            } else if (childAt instanceof uz8) {
                uz8 uz8Var = (uz8) childAt;
                if (fl6Var.h(uz8Var.getDialogId()) >= 0) {
                    uz8Var.x(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // km6
    public final g25 j() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void j0(int i) {
        fg7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        or7.f(this.currentAccount).k(or7.S5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", pw2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        cc9 adapter = this.d.getAdapter();
        lv2 lv2Var = this.h;
        fl6 fl6Var = this.a0;
        if (adapter == lv2Var) {
            lv2Var.getClass();
            Object E = this.h.E(i2);
            if (!fl6Var.i() && (view instanceof uz8)) {
                uz8 uz8Var = (uz8) view;
                if (uz8Var.getUser() == null || !uz8Var.getUser().contact) {
                    return;
                }
                n0(uz8Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof mw2) {
                        mw2 mw2Var = (mw2) E;
                        ij.u(this, mw2Var.i, mw2Var.j, (String) mw2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (fg7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                ep7 ep7Var = new ep7(this, getParentActivity());
                ep7Var.C0(str, true);
                ep7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            lv2 lv2Var2 = this.h;
            int size = lv2Var2.d.size();
            int size2 = lv2Var2.I.size();
            m0a m0aVar = lv2Var2.f;
            int size3 = m0aVar.e.size();
            int size4 = m0aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().j4(arrayList, false);
                vi7.a0(this.currentAccount).n1(arrayList, null, false, true);
            }
            if (this.J) {
                h0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != dgc.h(this.currentAccount).e()) {
                    this.L = true;
                    r2a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new ov1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof qw2)) {
            xr4 xr4Var = this.s;
            if (xr4Var != null) {
                xr4Var.performClick();
                return;
            }
            return;
        }
        if (!fl6Var.i() && (view instanceof agc)) {
            n0((agc) view);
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
                    r2a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new ov1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof mw2) {
                ArrayList arrayList2 = ((mw2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ue6.M0(2131748852, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ue6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ue6.M0(2131747548, null), new r82((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                showDialog(hdVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new w91(null));
                    return;
                }
                return;
            } else if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new iv5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (fg7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                cg5 cg5Var = new cg5(null);
                cg5Var.d = j;
                presentFragment(cg5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new rf5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = fg7.e1();
            boolean z = r11.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void m0() {
        if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new ep7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof agc;
        boolean z3 = true;
        fl6 fl6Var = this.a0;
        if (z2) {
            agc agcVar = (agc) viewGroup;
            long dialogId = agcVar.getDialogId();
            if (fl6Var.h(dialogId) >= 0) {
                fl6Var.l(dialogId);
                agcVar.c(false, true);
            } else if (agcVar.getCurrentObject() instanceof TLRPC.User) {
                fl6Var.k(dialogId, (TLRPC.User) agcVar.getCurrentObject());
                agcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof uz8)) {
                return;
            }
            uz8 uz8Var = (uz8) viewGroup;
            long dialogId2 = uz8Var.getDialogId();
            if (fl6Var.h(dialogId2) >= 0) {
                fl6Var.l(dialogId2);
                uz8Var.x(false, true);
            } else if (uz8Var.getUser() != null) {
                fl6Var.k(dialogId2, uz8Var.getUser());
                uz8Var.x(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.N()) {
            if (z) {
                gl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(fl6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (fl6Var.i()) {
            i0();
            return;
        }
        this.simpleActionBar.Z(fl6Var.m(), z3);
    }

    @Override // c7d
    public final void o(f8d f8dVar) {
        this.m0 = f8dVar.a.f(8).d;
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            lqa lqaVar = this.simpleActionBar;
            if (!lqaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                lqaVar.x(true);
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
            hd hdVar = ij.v(parentActivity, new gv2(this, (byte) 0)).a;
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
        c0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        or7.f(this.currentAccount).b(this, or7.N);
        or7.f(this.currentAccount).b(this, 2);
        or7.f(this.currentAccount).b(this, or7.a0);
        or7.f(this.currentAccount).b(this, or7.s);
        this.d0 = dgc.h(this.currentAccount).V;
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
            this.r = wja.H0;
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
        or7.f(this.currentAccount).n(this, or7.N);
        or7.f(this.currentAccount).n(this, 2);
        or7.f(this.currentAccount).n(this, or7.a0);
        or7.f(this.currentAccount).n(this, or7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        pg0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        lqa lqaVar = this.simpleActionBar;
        if (lqaVar != null) {
            lqaVar.x(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        pw2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = fg7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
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
        mv2 mv2Var = this.b;
        if (mv2Var != null) {
            mv2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ub9 ub9Var = this.d;
                if (ub9Var != null) {
                    ub9Var.D1();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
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

    @Override // km6
    public final void u() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        kz6 kz6Var = this.e;
        kz6Var.b = 1;
        kz6Var.o(0, 0, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            mv2 mv2Var = this.b;
            ArrayList arrayList = mv2Var.O;
            mv2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((v56) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // km6
    public final void G() {
    }

    @Override // c7d
    public final void Q() {
    }

    @Override // c7d
    public final void w() {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
