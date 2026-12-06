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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements wa4, ut7, vn6, w9d {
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
    public nw2 V;
    public String W;
    public wd X;
    public boolean Y;
    public boolean Z;
    public final xa4 a;
    public final qm6 a0;
    public kw2 b;
    public hta b0;
    public pab c;
    public String c0;
    public ce9 d;
    public boolean d0;
    public v07 e;
    public long e0;
    public l96 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public jw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public hta n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public ct4 s;
    public boolean w;
    public ca1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new xa4(0, this, n63.h, 380L, 1.0f);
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
        this.a0 = new qm6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // vn6
    public final q35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // w9d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, vn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        ce9 ce9Var = this.d;
        return ce9Var == null || ce9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.p6));
        hashSet.add(Integer.valueOf(svb.A6));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !uic.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(xj.v(parentActivity, new ew2(this, (byte) 1)).a);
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
            if4.g(e, true);
        }
    }

    public final void c0() {
        pab pabVar = this.c;
        if (pabVar != null) {
            pabVar.b(Math.max(this.l0 + this.i0, this.m0), false);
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
            ata ataVar = this.simpleActionBar;
            if (z) {
                ataVar.setTitle(fg6.M0(2131745334, null));
            } else {
                ataVar.setTitle(fg6.M0(this.K ? 2131748007 : 2131748014, null));
            }
        } else {
            this.simpleActionBar.setTitle(fg6.M0(2131751738, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new je0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, ul.M(54.0f), fg6.M0(2131751556, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, b));
        gta D = this.simpleActionBar.D();
        hta a = D.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(fg6.M0(2131745485, null));
        hta htaVar = this.b0;
        htaVar.N();
        byte b2 = 7;
        htaVar.E0 = new u20(this, b2);
        byte b3 = 1;
        if (!this.K && !this.J) {
            hta a2 = D.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(fg6.M0(2131754887, null));
        }
        this.d = new ce9(context, null);
        this.h = new jw2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = se2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                kw2 kw2Var = new kw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = kw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                kw2Var.Y(i3, false);
                kw2 kw2Var2 = this.b;
                kw2Var2.N = 17.0f;
                kw2Var2.I = this.Z;
                ca1 ca1Var = new ca1(b3, context, this);
                this.x = ca1Var;
                this.fragmentView = ca1Var;
                this.d.y1();
                qwb.h(svb.a7, getResourceProvider(), this.x);
                wn4 wn4Var = new wn4(context, null);
                wn4Var.setViewType(29);
                wn4Var.x = false;
                pab pabVar = new pab(context, wn4Var, 1, null);
                this.c = pabVar;
                pabVar.addView(wn4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(fg6.M0(2131747846, null));
                this.c.e.setText(fg6.M0(2131745480, null));
                this.x.addView(this.c, n0f.d(-1, -1.0f, yt7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                ee3 ee3Var = new ee3();
                ee3Var.C = false;
                ee3Var.n(150L);
                ee3Var.m = false;
                this.d.setItemAnimator(ee3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                ce9 ce9Var = this.d;
                l96 l96Var = new l96(1, false);
                this.f = l96Var;
                ce9Var.setLayoutManager(l96Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new v07(this.d, this.f);
                this.x.addView(this.d, n0f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                ce9 ce9Var2 = this.d;
                ce9Var2.X1 = true;
                ce9Var2.Y1 = false;
                ce9Var2.setOnItemClickListener(new kh(this, i, b));
                this.d.setOnItemLongClickListener(new hw2(this));
                this.d.setOnScrollListener(new lw2(this));
                if (!this.K && !this.J) {
                    ct4 ct4Var = new ct4(this.resourceProvider, context, false);
                    this.s = ct4Var;
                    this.x.addView(ct4Var, ct4.b());
                    this.s.setOnClickListener(new x91(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(fg6.M0(2131751675, null));
                }
                str = this.W;
                if (str != null) {
                    this.simpleActionBar.U(str);
                    this.W = null;
                }
                f0();
                setBulletinDelegate(new yy(this, b2));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                hw2 hw2Var = new hw2(this);
                WeakHashMap weakHashMap = gpc.a;
                yoc.i(view, hw2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!se2.y(3, M0) || se2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        kw2 kw2Var3 = new kw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = kw2Var3;
        if (this.n != null) {
        }
        kw2Var3.Y(i3, false);
        kw2 kw2Var22 = this.b;
        kw2Var22.N = 17.0f;
        kw2Var22.I = this.Z;
        ca1 ca1Var2 = new ca1(b3, context, this);
        this.x = ca1Var2;
        this.fragmentView = ca1Var2;
        this.d.y1();
        qwb.h(svb.a7, getResourceProvider(), this.x);
        wn4 wn4Var2 = new wn4(context, null);
        wn4Var2.setViewType(29);
        wn4Var2.x = false;
        pab pabVar2 = new pab(context, wn4Var2, 1, null);
        this.c = pabVar2;
        pabVar2.addView(wn4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(fg6.M0(2131747846, null));
        this.c.e.setText(fg6.M0(2131745480, null));
        this.x.addView(this.c, n0f.d(-1, -1.0f, yt7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        ee3 ee3Var2 = new ee3();
        ee3Var2.C = false;
        ee3Var2.n(150L);
        ee3Var2.m = false;
        this.d.setItemAnimator(ee3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        ce9 ce9Var3 = this.d;
        l96 l96Var2 = new l96(1, false);
        this.f = l96Var2;
        ce9Var3.setLayoutManager(l96Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new v07(this.d, this.f);
        this.x.addView(this.d, n0f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        ce9 ce9Var22 = this.d;
        ce9Var22.X1 = true;
        ce9Var22.Y1 = false;
        ce9Var22.setOnItemClickListener(new kh(this, i, b));
        this.d.setOnItemLongClickListener(new hw2(this));
        this.d.setOnScrollListener(new lw2(this));
        if (!this.K) {
            ct4 ct4Var2 = new ct4(this.resourceProvider, context, false);
            this.s = ct4Var2;
            this.x.addView(ct4Var2, ct4.b());
            this.s.setOnClickListener(new x91(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(fg6.M0(2131751675, null));
        }
        str = this.W;
        if (str != null) {
        }
        f0();
        setBulletinDelegate(new yy(this, b2));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        hw2 hw2Var2 = new hw2(this);
        WeakHashMap weakHashMap2 = gpc.a;
        yoc.i(view2, hw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        ct4 ct4Var = this.s;
        if (ct4Var != null) {
            ct4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ce9 ce9Var;
        if (i == yt7.N) {
            kw2 kw2Var = this.b;
            if (kw2Var != null) {
                if (!this.r) {
                    kw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                ie9 adapter = this.d.getAdapter();
                jw2 jw2Var = this.h;
                if (adapter == jw2Var) {
                    jw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = yt7.c0;
            int i4 = yt7.s;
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
                yt7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new gw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = qh7.w5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ce9Var = this.d) != null) {
            int childCount = ce9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof ric) {
                    ((ric) childAt).i(intValue);
                }
            }
        }
        int i7 = qh7.w5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        ul.r(p1Var);
        ul.f3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        kw2 kw2Var;
        ct4 ct4Var = this.s;
        if (ct4Var == null || (kw2Var = this.b) == null) {
            return;
        }
        ct4Var.e((!this.w || this.E || kw2Var.J) ? false : true, true);
    }

    public final void f0() {
        kw2 kw2Var = this.b;
        boolean z = kw2Var != null && kw2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(fg6.M0(z ? 2131745407 : 2131745485, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            nw2 nw2Var = this.V;
            if (nw2Var != null) {
                nw2Var.b(user);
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
                        h41.b0(this).t(fg6.M0(2131753094, null), null).j();
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = se2.w(4, M0);
                    wd wdVar = alertDialog$Builder.a;
                    if (w) {
                        wdVar.S = fg6.M0(2131754454, null);
                        wdVar.U = fg6.M0(2131754453, null);
                        alertDialog$Builder.j(fg6.M0(2131754459, null), new j92(this, user, str));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                    } else {
                        wdVar.U = fg6.M0(2131752540, null);
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                    }
                    showDialog(wdVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = fg6.M0(R.string.AppName, null);
            wd wdVar2 = alertDialog$Builder2.a;
            wdVar2.S = M02;
            byte b = 0;
            String b0 = fg6.b0(this.T, ijc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = xg4.y(b0, "\n\n", fg6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                qwb.X(editTextBoldCursor, svb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(svb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new mw2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            wdVar2.U = b0;
            alertDialog$Builder2.j(fg6.M0(2131747506, null), new gw2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(fg6.M0(2131752563, null), null);
            showDialog(wdVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = ul.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = ul.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new swb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        }
        arrayList.add(new swb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.s8));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.l7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.m7));
        arrayList.add(new swb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.n7));
        arrayList.add(new swb(this.d, 0, new Class[]{ric.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        arrayList.add(new swb(this.d, 262148, new Class[]{ksb.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, svb.o6));
        ct4 ct4Var = this.s;
        if (ct4Var != null) {
            arrayList.add(new swb(ct4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.P9));
            arrayList.add(new swb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            qm6 qm6Var = this.a0;
            if (i >= childCount) {
                qm6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof ric) {
                ric ricVar = (ric) childAt;
                if (qm6Var.h(ricVar.getDialogId()) >= 0) {
                    ricVar.c(false, true);
                }
            } else if (childAt instanceof c29) {
                c29 c29Var = (c29) childAt;
                if (qm6Var.h(c29Var.getDialogId()) >= 0) {
                    c29Var.x(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void i0(int i) {
        qh7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        yt7.f(this.currentAccount).k(yt7.U5, new Object[0]);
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

    @Override // vn6
    public final q35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", nx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        ie9 adapter = this.d.getAdapter();
        jw2 jw2Var = this.h;
        qm6 qm6Var = this.a0;
        if (adapter == jw2Var) {
            jw2Var.getClass();
            Object E = this.h.E(i2);
            if (!qm6Var.i() && (view instanceof c29)) {
                c29 c29Var = (c29) view;
                if (c29Var.getUser() == null || !c29Var.getUser().contact) {
                    return;
                }
                m0(c29Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof kx2) {
                        kx2 kx2Var = (kx2) E;
                        xj.u(this, kx2Var.i, kx2Var.j, (String) kx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (qh7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                kq7 kq7Var = new kq7(this, getParentActivity());
                kq7Var.C0(str, true);
                kq7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            jw2 jw2Var2 = this.h;
            int size = jw2Var2.d.size();
            int size2 = jw2Var2.I.size();
            u2a u2aVar = jw2Var2.f;
            int size3 = u2aVar.e.size();
            int size4 = u2aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                gk7.a0(this.currentAccount).o1(arrayList, null, false, true);
            }
            if (this.J) {
                g0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != uic.h(this.currentAccount).e()) {
                    this.L = true;
                    z4a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new gw1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof ox2)) {
            ct4 ct4Var = this.s;
            if (ct4Var != null) {
                ct4Var.performClick();
                return;
            }
            return;
        }
        if (!qm6Var.i() && (view instanceof ric)) {
            m0((ric) view);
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
                    z4a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new gw1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof kx2) {
                ArrayList arrayList2 = ((kx2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fg6.M0(2131748853, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.U = M0;
                wdVar.S = fg6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), new j92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                showDialog(wdVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new oa1(null));
                    return;
                }
                return;
            } else if (qh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new rw5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (qh7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                lh5 lh5Var = new lh5(null);
                lh5Var.d = j;
                presentFragment(lh5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (qh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ah5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (qh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = qh7.e1();
            boolean z = j21.a;
            presentFragment(new w8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void l0() {
        if (qh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new kq7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof ric;
        boolean z3 = true;
        qm6 qm6Var = this.a0;
        if (z2) {
            ric ricVar = (ric) viewGroup;
            long dialogId = ricVar.getDialogId();
            if (qm6Var.h(dialogId) >= 0) {
                qm6Var.l(dialogId);
                ricVar.c(false, true);
            } else if (ricVar.getCurrentObject() instanceof TLRPC.User) {
                qm6Var.k(dialogId, (TLRPC.User) ricVar.getCurrentObject());
                ricVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof c29)) {
                return;
            }
            c29 c29Var = (c29) viewGroup;
            long dialogId2 = c29Var.getDialogId();
            if (qm6Var.h(dialogId2) >= 0) {
                qm6Var.l(dialogId2);
                c29Var.x(false, true);
            } else if (c29Var.getUser() != null) {
                qm6Var.k(dialogId2, c29Var.getUser());
                c29Var.x(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                ul.v1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(qm6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (qm6Var.i()) {
            h0();
            return;
        }
        this.simpleActionBar.Z(qm6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            ata ataVar = this.simpleActionBar;
            if (!ataVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                ataVar.x(true);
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
            wd wdVar = xj.v(parentActivity, new ew2(this, (byte) 0)).a;
            this.X = wdVar;
            showDialog(wdVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        wd wdVar = this.X;
        if (wdVar == null || dialog != wdVar || getParentActivity() == null || !this.Y) {
            return;
        }
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yt7.f(this.currentAccount).b(this, yt7.N);
        yt7.f(this.currentAccount).b(this, 2);
        yt7.f(this.currentAccount).b(this, yt7.c0);
        yt7.f(this.currentAccount).b(this, yt7.s);
        this.d0 = uic.h(this.currentAccount).V;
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
            this.r = fma.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? ul.M(72.0f) : 0;
        this.j0 = this.H ? ul.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.N);
        yt7.f(this.currentAccount).n(this, 2);
        yt7.f(this.currentAccount).n(this, yt7.c0);
        yt7.f(this.currentAccount).n(this, yt7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        hh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.x(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        nx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = qh7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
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
        kw2 kw2Var = this.b;
        if (kw2Var != null) {
            kw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ce9 ce9Var = this.d;
                if (ce9Var != null) {
                    ce9Var.E1();
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        } catch (Exception e2) {
            if4.g(e2, true);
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

    @Override // w9d
    public final void p(zad zadVar) {
        this.m0 = zadVar.a.f(8).d;
        c0();
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            kw2 kw2Var = this.b;
            ArrayList arrayList = kw2Var.O;
            kw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((f76) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // vn6
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        v07 v07Var = this.e;
        v07Var.b = 1;
        v07Var.o(0, 0, false, false);
    }

    @Override // vn6
    public final void G() {
    }

    @Override // w9d
    public final void Q() {
    }

    @Override // w9d
    public final void x() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
