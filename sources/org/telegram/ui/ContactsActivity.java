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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements ab4, zu7, bp6, pad {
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
    public sw2 V;
    public String W;
    public de X;
    public boolean Y;
    public boolean Z;
    public final bb4 a;
    public final wn6 a0;
    public pw2 b;
    public eua b0;
    public kbb c;
    public String c0;
    public hf9 d;
    public boolean d0;
    public z17 e;
    public long e0;
    public ra6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public ow2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public eua n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public it4 s;
    public boolean w;
    public ha1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new bb4(0, this, t63.h, 380L, 1.0f);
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
        this.a0 = new wn6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // bp6
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // pad
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, bp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        hf9 hf9Var = this.d;
        return hf9Var == null || hf9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.p6));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.z9));
        hashSet.add(Integer.valueOf(nwb.A9));
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !njc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(dk.v(parentActivity, new jw2(this, (byte) 1)).a);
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
            mf4.g(e, true);
        }
    }

    public final void c0() {
        kbb kbbVar = this.c;
        if (kbbVar != null) {
            kbbVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012e  */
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
            xta xtaVar = this.simpleActionBar;
            if (z) {
                xtaVar.setTitle(kh6.M0(2131745325, null));
            } else {
                xtaVar.setTitle(kh6.M0(this.K ? 2131747998 : 2131748005, null));
            }
        } else {
            this.simpleActionBar.setTitle(kh6.M0(2131751738, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, bm.M(54.0f), kh6.M0(2131751556, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new op2(this, b));
        dua E = this.simpleActionBar.E();
        eua a = E.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(kh6.M0(2131745476, null));
        eua euaVar = this.b0;
        euaVar.N();
        byte b2 = 7;
        euaVar.E0 = new z20(this, b2);
        byte b3 = 1;
        if (!this.K && !this.J) {
            eua a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(kh6.M0(2131754887, null));
        }
        this.d = new hf9(context, null);
        this.h = new ow2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = we2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                pw2 pw2Var = new pw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = pw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                pw2Var.Y(i3, false);
                pw2 pw2Var2 = this.b;
                pw2Var2.N = 17.0f;
                pw2Var2.I = this.Z;
                ha1 ha1Var = new ha1(b3, context, this);
                this.x = ha1Var;
                this.fragmentView = ha1Var;
                this.d.y1();
                lxb.h(nwb.a7, getResourceProvider(), this.x);
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setViewType(29);
                bo4Var.x = false;
                kbb kbbVar = new kbb(context, bo4Var, 1, null);
                this.c = kbbVar;
                kbbVar.addView(bo4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(kh6.M0(2131747837, null));
                this.c.e.setText(kh6.M0(2131745471, null));
                this.x.addView(this.c, k1f.d(-1, -1.0f, dv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                je3 je3Var = new je3();
                je3Var.C = false;
                je3Var.n(150L);
                je3Var.m = false;
                this.d.setItemAnimator(je3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                hf9 hf9Var = this.d;
                ra6 ra6Var = new ra6(1, false);
                this.f = ra6Var;
                hf9Var.setLayoutManager(ra6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new z17(this.d, this.f);
                this.x.addView(this.d, k1f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                hf9 hf9Var2 = this.d;
                hf9Var2.X1 = true;
                hf9Var2.Y1 = false;
                hf9Var2.setOnItemClickListener(new qh(this, i, b));
                this.d.setOnItemLongClickListener(new mw2(this));
                this.d.setOnScrollListener(new qw2(this));
                if (!this.K && !this.J) {
                    it4 it4Var = new it4(this.resourceProvider, context, false);
                    this.s = it4Var;
                    this.x.addView(it4Var, it4.b());
                    this.s.setOnClickListener(new u81(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(kh6.M0(2131751675, null));
                }
                str = this.W;
                if (str != null) {
                    this.simpleActionBar.U(str);
                    this.W = null;
                }
                f0();
                setBulletinDelegate(new ez(this, b2));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                mw2 mw2Var = new mw2(this);
                WeakHashMap weakHashMap = aqc.a;
                spc.i(view, mw2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!we2.y(3, M0) || we2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        pw2 pw2Var3 = new pw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = pw2Var3;
        if (this.n != null) {
        }
        pw2Var3.Y(i3, false);
        pw2 pw2Var22 = this.b;
        pw2Var22.N = 17.0f;
        pw2Var22.I = this.Z;
        ha1 ha1Var2 = new ha1(b3, context, this);
        this.x = ha1Var2;
        this.fragmentView = ha1Var2;
        this.d.y1();
        lxb.h(nwb.a7, getResourceProvider(), this.x);
        bo4 bo4Var2 = new bo4(context, null);
        bo4Var2.setViewType(29);
        bo4Var2.x = false;
        kbb kbbVar2 = new kbb(context, bo4Var2, 1, null);
        this.c = kbbVar2;
        kbbVar2.addView(bo4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(kh6.M0(2131747837, null));
        this.c.e.setText(kh6.M0(2131745471, null));
        this.x.addView(this.c, k1f.d(-1, -1.0f, dv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        je3 je3Var2 = new je3();
        je3Var2.C = false;
        je3Var2.n(150L);
        je3Var2.m = false;
        this.d.setItemAnimator(je3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        hf9 hf9Var3 = this.d;
        ra6 ra6Var2 = new ra6(1, false);
        this.f = ra6Var2;
        hf9Var3.setLayoutManager(ra6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new z17(this.d, this.f);
        this.x.addView(this.d, k1f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        hf9 hf9Var22 = this.d;
        hf9Var22.X1 = true;
        hf9Var22.Y1 = false;
        hf9Var22.setOnItemClickListener(new qh(this, i, b));
        this.d.setOnItemLongClickListener(new mw2(this));
        this.d.setOnScrollListener(new qw2(this));
        if (!this.K) {
            it4 it4Var2 = new it4(this.resourceProvider, context, false);
            this.s = it4Var2;
            this.x.addView(it4Var2, it4.b());
            this.s.setOnClickListener(new u81(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(kh6.M0(2131751675, null));
        }
        str = this.W;
        if (str != null) {
        }
        f0();
        setBulletinDelegate(new ez(this, b2));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        mw2 mw2Var2 = new mw2(this);
        WeakHashMap weakHashMap2 = aqc.a;
        spc.i(view2, mw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        it4 it4Var = this.s;
        if (it4Var != null) {
            it4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hf9 hf9Var;
        if (i == dv7.N) {
            pw2 pw2Var = this.b;
            if (pw2Var != null) {
                if (!this.r) {
                    pw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                mf9 adapter = this.d.getAdapter();
                ow2 ow2Var = this.h;
                if (adapter == ow2Var) {
                    ow2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = dv7.c0;
            int i4 = dv7.s;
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
                dv7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new kw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = xi7.w5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (hf9Var = this.d) != null) {
            int childCount = hf9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof kjc) {
                    ((kjc) childAt).i(intValue);
                }
            }
        }
        int i7 = xi7.w5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        bm.r(p1Var);
        bm.g3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        pw2 pw2Var;
        it4 it4Var = this.s;
        if (it4Var == null || (pw2Var = this.b) == null) {
            return;
        }
        it4Var.e((!this.w || this.E || pw2Var.J) ? false : true, true);
    }

    public final void f0() {
        pw2 pw2Var = this.b;
        boolean z = pw2Var != null && pw2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(kh6.M0(z ? 2131745398 : 2131745476, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            sw2 sw2Var = this.V;
            if (sw2Var != null) {
                sw2Var.b(user);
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
                        m41.b0(this).t(kh6.M0(2131753094, null), null).j();
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = we2.w(4, M0);
                    de deVar = alertDialog$Builder.a;
                    if (w) {
                        deVar.S = kh6.M0(2131754454, null);
                        deVar.U = kh6.M0(2131754453, null);
                        alertDialog$Builder.j(kh6.M0(2131754459, null), new n92(this, user, str));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                    } else {
                        deVar.U = kh6.M0(2131752540, null);
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                    }
                    showDialog(deVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = kh6.M0(R.string.AppName, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            byte b = 0;
            String b0 = kh6.b0(this.T, bkc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = bh4.y(b0, "\n\n", kh6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                lxb.X(editTextBoldCursor, nwb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(nwb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new rw2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            deVar2.U = b0;
            alertDialog$Builder2.j(kh6.M0(2131747497, null), new lw2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
            showDialog(deVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = bm.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = bm.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final hf9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new nxb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        }
        arrayList.add(new nxb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.d, 0, new Class[]{kjc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        arrayList.add(new nxb(this.d, 262148, new Class[]{gtb.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.o6));
        it4 it4Var = this.s;
        if (it4Var != null) {
            arrayList.add(new nxb(it4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.P9));
            arrayList.add(new nxb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            wn6 wn6Var = this.a0;
            if (i >= childCount) {
                wn6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof kjc) {
                kjc kjcVar = (kjc) childAt;
                if (wn6Var.h(kjcVar.getDialogId()) >= 0) {
                    kjcVar.c(false, true);
                }
            } else if (childAt instanceof m39) {
                m39 m39Var = (m39) childAt;
                if (wn6Var.h(m39Var.getDialogId()) >= 0) {
                    m39Var.w(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void i0(int i) {
        xi7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        dv7.f(this.currentAccount).k(dv7.U5, new Object[0]);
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

    @Override // bp6
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", sx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        mf9 adapter = this.d.getAdapter();
        ow2 ow2Var = this.h;
        wn6 wn6Var = this.a0;
        if (adapter == ow2Var) {
            ow2Var.getClass();
            Object E = this.h.E(i2);
            if (!wn6Var.i() && (view instanceof m39)) {
                m39 m39Var = (m39) view;
                if (m39Var.getUser() == null || !m39Var.getUser().contact) {
                    return;
                }
                m0(m39Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof px2) {
                        px2 px2Var = (px2) E;
                        dk.u(this, px2Var.i, px2Var.j, (String) px2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (xi7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                sr7 sr7Var = new sr7(this, getParentActivity());
                sr7Var.C0(str, true);
                sr7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            ow2 ow2Var2 = this.h;
            int size = ow2Var2.d.size();
            int size2 = ow2Var2.I.size();
            p3a p3aVar = ow2Var2.f;
            int size3 = p3aVar.e.size();
            int size4 = p3aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                ml7.a0(this.currentAccount).o1(arrayList, null, false, true);
            }
            if (this.J) {
                g0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != njc.h(this.currentAccount).e()) {
                    this.L = true;
                    t5a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new kw1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof tx2)) {
            it4 it4Var = this.s;
            if (it4Var != null) {
                it4Var.performClick();
                return;
            }
            return;
        }
        if (!wn6Var.i() && (view instanceof kjc)) {
            m0((kjc) view);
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
                    t5a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new kw1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof px2) {
                ArrayList arrayList2 = ((px2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = kh6.M0(2131748844, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = kh6.M0(R.string.AppName, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), new n92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                showDialog(deVar);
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
            } else if (xi7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new wx5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (xi7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                pi5 pi5Var = new pi5(null);
                pi5Var.d = j;
                presentFragment(pi5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (xi7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ei5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (xi7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = xi7.e1();
            boolean z = o21.a;
            presentFragment(new w8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void l0() {
        if (xi7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new sr7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof kjc;
        boolean z3 = true;
        wn6 wn6Var = this.a0;
        if (z2) {
            kjc kjcVar = (kjc) viewGroup;
            long dialogId = kjcVar.getDialogId();
            if (wn6Var.h(dialogId) >= 0) {
                wn6Var.l(dialogId);
                kjcVar.c(false, true);
            } else if (kjcVar.getCurrentObject() instanceof TLRPC.User) {
                wn6Var.k(dialogId, (TLRPC.User) kjcVar.getCurrentObject());
                kjcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof m39)) {
                return;
            }
            m39 m39Var = (m39) viewGroup;
            long dialogId2 = m39Var.getDialogId();
            if (wn6Var.h(dialogId2) >= 0) {
                wn6Var.l(dialogId2);
                m39Var.w(false, true);
            } else if (m39Var.getUser() != null) {
                wn6Var.k(dialogId2, m39Var.getUser());
                m39Var.w(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                bm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(wn6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (wn6Var.i()) {
            h0();
            return;
        }
        this.simpleActionBar.Z(wn6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            xta xtaVar = this.simpleActionBar;
            if (!xtaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                xtaVar.x(true);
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
            de deVar = dk.v(parentActivity, new jw2(this, (byte) 0)).a;
            this.X = deVar;
            showDialog(deVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        de deVar = this.X;
        if (deVar == null || dialog != deVar || getParentActivity() == null || !this.Y) {
            return;
        }
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        dv7.f(this.currentAccount).b(this, dv7.N);
        dv7.f(this.currentAccount).b(this, 2);
        dv7.f(this.currentAccount).b(this, dv7.c0);
        dv7.f(this.currentAccount).b(this, dv7.s);
        this.d0 = njc.h(this.currentAccount).V;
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
            this.r = bna.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? bm.M(72.0f) : 0;
        this.j0 = this.H ? bm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.N);
        dv7.f(this.currentAccount).n(this, 2);
        dv7.f(this.currentAccount).n(this, dv7.c0);
        dv7.f(this.currentAccount).n(this, dv7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        nh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null) {
            xtaVar.x(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        sx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = xi7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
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
        pw2 pw2Var = this.b;
        if (pw2Var != null) {
            pw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                hf9 hf9Var = this.d;
                if (hf9Var != null) {
                    hf9Var.E1();
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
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

    @Override // pad
    public final void p(sbd sbdVar) {
        this.m0 = sbdVar.a.f(8).d;
        c0();
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            pw2 pw2Var = this.b;
            ArrayList arrayList = pw2Var.O;
            pw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((m86) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // bp6
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        z17 z17Var = this.e;
        z17Var.b = 1;
        z17Var.n(0, 0, false, false);
    }

    @Override // bp6
    public final void H() {
    }

    @Override // pad
    public final void Q() {
    }

    @Override // pad
    public final void x() {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
