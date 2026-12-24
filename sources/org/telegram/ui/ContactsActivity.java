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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements nb4, tw7, pq6, xfd {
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
    public ax2 V;
    public String W;
    public de X;
    public boolean Y;
    public boolean Z;
    public final ob4 a;
    public final kp6 a0;
    public xw2 b;
    public kxa b0;
    public teb c;
    public String c0;
    public bi9 d;
    public boolean d0;
    public q37 e;
    public long e0;
    public cc6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public ww2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public kxa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public wt4 s;
    public boolean w;
    public ha1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ob4(0, this, a73.h, 380L, 1.0f);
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
        this.a0 = new kp6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // pq6
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // xfd
    public final View R() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, pq6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        bi9 bi9Var = this.d;
        return bi9Var == null || bi9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.T8));
        hashSet.add(Integer.valueOf(p0c.R8));
        hashSet.add(Integer.valueOf(p0c.j6));
        hashSet.add(Integer.valueOf(p0c.u6));
        hashSet.add(Integer.valueOf(p0c.t9));
        hashSet.add(Integer.valueOf(p0c.u9));
        hashSet.add(Integer.valueOf(p0c.Y6));
        hashSet.add(Integer.valueOf(p0c.Z6));
        hashSet.add(Integer.valueOf(p0c.g6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !znc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(dk.v(parentActivity, new rw2(this, (byte) 1)).a);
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
            zf4.g(e, true);
        }
    }

    public final void c0() {
        teb tebVar = this.c;
        if (tebVar != null) {
            tebVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x029d  */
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
            dxa dxaVar = this.simpleActionBar;
            if (z) {
                dxaVar.setTitle(wi6.M0(2131745245, null));
            } else {
                dxaVar.setTitle(wi6.M0(this.K ? 2131747925 : 2131747932, null));
            }
        } else {
            this.simpleActionBar.setTitle(wi6.M0(2131751736, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, bm.M(54.0f), wi6.M0(2131751554, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, b));
        jxa D = this.simpleActionBar.D();
        kxa a = D.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(wi6.M0(2131745402, null));
        kxa kxaVar = this.b0;
        kxaVar.N();
        kxaVar.E0 = new y20(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            kxa a2 = D.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(wi6.M0(2131754887, null));
        }
        this.d = new bi9(context, null);
        this.h = new ww2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = bf2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                xw2 xw2Var = new xw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = xw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                xw2Var.Y(i3, false);
                xw2 xw2Var2 = this.b;
                xw2Var2.N = 17.0f;
                xw2Var2.I = this.Z;
                ha1 ha1Var = new ha1(b2, context, this);
                this.x = ha1Var;
                this.fragmentView = ha1Var;
                this.d.z1();
                r1c.h(p0c.U6, getResourceProvider(), this.x);
                po4 po4Var = new po4(context, null);
                po4Var.setViewType(29);
                po4Var.x = false;
                teb tebVar = new teb(context, po4Var, 1, null);
                this.c = tebVar;
                tebVar.addView(po4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(wi6.M0(2131747764, null));
                this.c.e.setText(wi6.M0(2131745397, null));
                this.x.addView(this.c, n6f.d(-1, -1.0f, xw7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                qe3 qe3Var = new qe3();
                qe3Var.C = false;
                qe3Var.n(150L);
                qe3Var.m = false;
                this.d.setItemAnimator(qe3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                bi9 bi9Var = this.d;
                cc6 cc6Var = new cc6(1, false);
                this.f = cc6Var;
                bi9Var.setLayoutManager(cc6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new q37(this.d, this.f);
                this.x.addView(this.d, n6f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                bi9 bi9Var2 = this.d;
                bi9Var2.X1 = true;
                bi9Var2.Y1 = false;
                bi9Var2.setOnItemClickListener(new qh((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new uw2(this));
                this.d.setOnScrollListener(new yw2(this));
                if (!this.K && !this.J) {
                    wt4 wt4Var = new wt4(this.resourceProvider, context, false);
                    this.s = wt4Var;
                    this.x.addView(wt4Var, wt4.b());
                    this.s.setOnClickListener(new u81(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(wi6.M0(2131751673, null));
                }
                str = this.W;
                if (str != null) {
                    dxa dxaVar2 = this.simpleActionBar;
                    if (dxaVar2.T(true, false)) {
                        dxaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                f0();
                setBulletinDelegate(new dz(this, (byte) 8));
                launchActivity = LaunchActivity.L1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                uw2 uw2Var = new uw2(this);
                WeakHashMap weakHashMap = cvc.a;
                uuc.i(view, uw2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!bf2.y(3, M0) || bf2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        xw2 xw2Var3 = new xw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = xw2Var3;
        if (this.n != null) {
        }
        xw2Var3.Y(i3, false);
        xw2 xw2Var22 = this.b;
        xw2Var22.N = 17.0f;
        xw2Var22.I = this.Z;
        ha1 ha1Var2 = new ha1(b2, context, this);
        this.x = ha1Var2;
        this.fragmentView = ha1Var2;
        this.d.z1();
        r1c.h(p0c.U6, getResourceProvider(), this.x);
        po4 po4Var2 = new po4(context, null);
        po4Var2.setViewType(29);
        po4Var2.x = false;
        teb tebVar2 = new teb(context, po4Var2, 1, null);
        this.c = tebVar2;
        tebVar2.addView(po4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(wi6.M0(2131747764, null));
        this.c.e.setText(wi6.M0(2131745397, null));
        this.x.addView(this.c, n6f.d(-1, -1.0f, xw7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        qe3 qe3Var2 = new qe3();
        qe3Var2.C = false;
        qe3Var2.n(150L);
        qe3Var2.m = false;
        this.d.setItemAnimator(qe3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        bi9 bi9Var3 = this.d;
        cc6 cc6Var2 = new cc6(1, false);
        this.f = cc6Var2;
        bi9Var3.setLayoutManager(cc6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new q37(this.d, this.f);
        this.x.addView(this.d, n6f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        bi9 bi9Var22 = this.d;
        bi9Var22.X1 = true;
        bi9Var22.Y1 = false;
        bi9Var22.setOnItemClickListener(new qh((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new uw2(this));
        this.d.setOnScrollListener(new yw2(this));
        if (!this.K) {
            wt4 wt4Var2 = new wt4(this.resourceProvider, context, false);
            this.s = wt4Var2;
            this.x.addView(wt4Var2, wt4.b());
            this.s.setOnClickListener(new u81(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(wi6.M0(2131751673, null));
        }
        str = this.W;
        if (str != null) {
        }
        f0();
        setBulletinDelegate(new dz(this, (byte) 8));
        launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        uw2 uw2Var2 = new uw2(this);
        WeakHashMap weakHashMap2 = cvc.a;
        uuc.i(view2, uw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            wt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var;
        if (i == xw7.N) {
            xw2 xw2Var = this.b;
            if (xw2Var != null) {
                if (!this.r) {
                    xw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                gi9 adapter = this.d.getAdapter();
                ww2 ww2Var = this.h;
                if (adapter == ww2Var) {
                    ww2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = xw7.c0;
            int i4 = xw7.s;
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
                xw7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new zv1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = pk7.w5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (bi9Var = this.d) != null) {
            int childCount = bi9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof wnc) {
                    ((wnc) childAt).i(intValue);
                }
            }
        }
        int i7 = pk7.w5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        bm.r(p1Var);
        bm.h3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        xw2 xw2Var;
        wt4 wt4Var = this.s;
        if (wt4Var == null || (xw2Var = this.b) == null) {
            return;
        }
        wt4Var.e((!this.w || this.E || xw2Var.J) ? false : true, true);
    }

    public final void f0() {
        xw2 xw2Var = this.b;
        boolean z = xw2Var != null && xw2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(wi6.M0(z ? 2131745324 : 2131745402, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            ax2 ax2Var = this.V;
            if (ax2Var != null) {
                ax2Var.b(user);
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
                        j41.b0(this).t(wi6.M0(2131753095, null), null).j();
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = bf2.w(4, M0);
                    de deVar = alertDialog$Builder.a;
                    if (w) {
                        deVar.S = wi6.M0(2131754454, null);
                        deVar.U = wi6.M0(2131754453, null);
                        alertDialog$Builder.j(wi6.M0(2131754459, null), new g92(this, user, str));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    } else {
                        deVar.U = wi6.M0(2131752541, null);
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                    }
                    showDialog(deVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = wi6.M0(R.string.AppName, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            byte b = 0;
            String b0 = wi6.b0(this.T, moc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = ho4.x(b0, "\n\n", wi6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                r1c.X(editTextBoldCursor, p0c.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(p0c.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new zw2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            deVar2.U = b0;
            alertDialog$Builder2.j(wi6.M0(2131747424, null), new tw2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(wi6.M0(2131752564, null), null);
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
    public final bi9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ec2 ec2Var = new ec2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new t1c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.X5));
        }
        arrayList.add(new t1c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.m8));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.f7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.g7));
        arrayList.add(new t1c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.h7));
        arrayList.add(new t1c(this.d, 0, new Class[]{wnc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ec2Var, p0c.h6));
        arrayList.add(new t1c(this.d, 262148, new Class[]{gxb.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, p0c.i6));
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            arrayList.add(new t1c(wt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.J9));
            arrayList.add(new t1c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.K9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.K();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            kp6 kp6Var = this.a0;
            if (i >= childCount) {
                kp6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof wnc) {
                wnc wncVar = (wnc) childAt;
                if (kp6Var.h(wncVar.getDialogId()) >= 0) {
                    wncVar.c(false, true);
                }
            } else if (childAt instanceof d69) {
                d69 d69Var = (d69) childAt;
                if (kp6Var.h(d69Var.getDialogId()) >= 0) {
                    d69Var.v(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void i0(int i) {
        pk7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        xw7.f(this.currentAccount).k(xw7.X5, new Object[0]);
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

    @Override // pq6
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", yx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        gi9 adapter = this.d.getAdapter();
        ww2 ww2Var = this.h;
        kp6 kp6Var = this.a0;
        if (adapter == ww2Var) {
            ww2Var.getClass();
            Object E = this.h.E(i2);
            if (!kp6Var.i() && (view instanceof d69)) {
                d69 d69Var = (d69) view;
                if (d69Var.getUser() == null || !d69Var.getUser().contact) {
                    return;
                }
                m0(d69Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof vx2) {
                        vx2 vx2Var = (vx2) E;
                        dk.u(this, vx2Var.i, vx2Var.j, (String) vx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (pk7.u1(this.currentAccount).y2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                jt7 jt7Var = new jt7(this, getParentActivity());
                jt7Var.D0(str, true);
                jt7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            ww2 ww2Var2 = this.h;
            int size = ww2Var2.d.size();
            int size2 = ww2Var2.I.size();
            m6a m6aVar = ww2Var2.f;
            int size3 = m6aVar.e.size();
            int size4 = m6aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().m4(arrayList, false);
                en7.a0(this.currentAccount).q1(arrayList, null, false, true);
            }
            if (this.J) {
                g0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != znc.h(this.currentAccount).e()) {
                    this.L = true;
                    q8a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new zv1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof zx2)) {
            wt4 wt4Var = this.s;
            if (wt4Var != null) {
                wt4Var.performClick();
                return;
            }
            return;
        }
        if (!kp6Var.i() && (view instanceof wnc)) {
            m0((wnc) view);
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
                    q8a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new zv1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof vx2) {
                ArrayList arrayList2 = ((vx2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = wi6.M0(2131748778, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = wi6.M0(R.string.AppName, null);
                alertDialog$Builder.j(wi6.M0(2131747424, null), new g92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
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
            } else if (pk7.u1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new gz5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (pk7.u1(this.currentAccount).y2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                zj5 zj5Var = new zj5(null);
                zj5Var.d = j;
                presentFragment(zj5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (pk7.u1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new pj5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (pk7.u1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = pk7.e1();
            boolean z = l21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void l0() {
        if (pk7.u1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new jt7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof wnc;
        boolean z3 = true;
        kp6 kp6Var = this.a0;
        if (z2) {
            wnc wncVar = (wnc) viewGroup;
            long dialogId = wncVar.getDialogId();
            if (kp6Var.h(dialogId) >= 0) {
                kp6Var.l(dialogId);
                wncVar.c(false, true);
            } else if (wncVar.getCurrentObject() instanceof TLRPC.User) {
                kp6Var.k(dialogId, (TLRPC.User) wncVar.getCurrentObject());
                wncVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof d69)) {
                return;
            }
            d69 d69Var = (d69) viewGroup;
            long dialogId2 = d69Var.getDialogId();
            if (kp6Var.h(dialogId2) >= 0) {
                kp6Var.l(dialogId2);
                d69Var.v(false, true);
            } else if (d69Var.getUser() != null) {
                kp6Var.k(dialogId2, d69Var.getUser());
                d69Var.v(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.L()) {
            if (z) {
                bm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.X(kp6Var.m(), false);
                this.simpleActionBar.e0();
            }
            z3 = false;
        } else if (kp6Var.i()) {
            h0();
            return;
        }
        this.simpleActionBar.X(kp6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.L()) {
            dxa dxaVar = this.simpleActionBar;
            if (!dxaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                dxaVar.w(true);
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
            de deVar = dk.v(parentActivity, new rw2(this, (byte) 0)).a;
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
        xw7.f(this.currentAccount).b(this, xw7.N);
        xw7.f(this.currentAccount).b(this, 2);
        xw7.f(this.currentAccount).b(this, xw7.c0);
        xw7.f(this.currentAccount).b(this, xw7.s);
        this.d0 = znc.h(this.currentAccount).V;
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
            this.r = hqa.I0;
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
        xw7.f(this.currentAccount).n(this, xw7.N);
        xw7.f(this.currentAccount).n(this, 2);
        xw7.f(this.currentAccount).n(this, xw7.c0);
        xw7.f(this.currentAccount).n(this, xw7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        oh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null) {
            dxaVar.w(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        yx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = pk7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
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
        xw2 xw2Var = this.b;
        if (xw2Var != null) {
            xw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                bi9 bi9Var = this.d;
                if (bi9Var != null) {
                    bi9Var.F1();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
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

    @Override // xfd
    public final void p(bhd bhdVar) {
        this.m0 = bhdVar.a.f(8).d;
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pq6
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        q37 q37Var = this.e;
        q37Var.b = 1;
        q37Var.d(0, 0, false, false);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            xw2 xw2Var = this.b;
            ArrayList arrayList = xw2Var.O;
            xw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((x96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // pq6
    public final void F() {
    }

    @Override // xfd
    public final void P() {
    }

    @Override // xfd
    public final void w() {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
