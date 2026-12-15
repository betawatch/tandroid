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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements qb4, qv7, aq6, ocd {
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
    public dx2 V;
    public String W;
    public de X;
    public boolean Y;
    public boolean Z;
    public final rb4 a;
    public final wo6 a0;
    public ax2 b;
    public lva b0;
    public zcb c;
    public String c0;
    public gg9 d;
    public boolean d0;
    public n27 e;
    public long e0;
    public qb6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public zw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public lva n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public wt4 s;
    public boolean w;
    public ka1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new rb4(0, this, f73.h, 380L, 1.0f);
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
        this.a0 = new wo6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // aq6
    public final p55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // ocd
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, aq6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        gg9 gg9Var = this.d;
        return gg9Var == null || gg9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.T8));
        hashSet.add(Integer.valueOf(gyb.R8));
        hashSet.add(Integer.valueOf(gyb.j6));
        hashSet.add(Integer.valueOf(gyb.u6));
        hashSet.add(Integer.valueOf(gyb.t9));
        hashSet.add(Integer.valueOf(gyb.u9));
        hashSet.add(Integer.valueOf(gyb.Y6));
        hashSet.add(Integer.valueOf(gyb.Z6));
        hashSet.add(Integer.valueOf(gyb.g6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !ilc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(dk.v(parentActivity, new uw2(this, (byte) 1)).a);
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
            cg4.g(e, true);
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
            eva evaVar = this.simpleActionBar;
            if (z) {
                evaVar.setTitle(ki6.M0(2131745295, null));
            } else {
                evaVar.setTitle(ki6.M0(this.K ? 2131747974 : 2131747981, null));
            }
        } else {
            this.simpleActionBar.setTitle(ki6.M0(2131751739, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, bm.M(54.0f), ki6.M0(2131751557, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, b));
        kva D = this.simpleActionBar.D();
        lva a = D.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(ki6.M0(2131745452, null));
        lva lvaVar = this.b0;
        lvaVar.N();
        lvaVar.E0 = new y20(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            lva a2 = D.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(ki6.M0(2131754887, null));
        }
        this.d = new gg9(context, null);
        this.h = new zw2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = bf2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                ax2 ax2Var = new ax2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = ax2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                ax2Var.Y(i3, false);
                ax2 ax2Var2 = this.b;
                ax2Var2.N = 17.0f;
                ax2Var2.I = this.Z;
                ka1 ka1Var = new ka1(b2, context, this);
                this.x = ka1Var;
                this.fragmentView = ka1Var;
                this.d.y1();
                izb.h(gyb.U6, getResourceProvider(), this.x);
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setViewType(29);
                ro4Var.x = false;
                zcb zcbVar = new zcb(context, ro4Var, 1, null);
                this.c = zcbVar;
                zcbVar.addView(ro4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(ki6.M0(2131747813, null));
                this.c.e.setText(ki6.M0(2131745447, null));
                this.x.addView(this.c, l3f.d(-1, -1.0f, uv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                ve3 ve3Var = new ve3();
                ve3Var.C = false;
                ve3Var.n(150L);
                ve3Var.m = false;
                this.d.setItemAnimator(ve3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                gg9 gg9Var = this.d;
                qb6 qb6Var = new qb6(1, false);
                this.f = qb6Var;
                gg9Var.setLayoutManager(qb6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new n27(this.d, this.f);
                this.x.addView(this.d, l3f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                gg9 gg9Var2 = this.d;
                gg9Var2.X1 = true;
                gg9Var2.Y1 = false;
                gg9Var2.setOnItemClickListener(new qh((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new xw2(this));
                this.d.setOnScrollListener(new bx2(this));
                if (!this.K && !this.J) {
                    wt4 wt4Var = new wt4(this.resourceProvider, context, false);
                    this.s = wt4Var;
                    this.x.addView(wt4Var, wt4.b());
                    this.s.setOnClickListener(new x81(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(ki6.M0(2131751676, null));
                }
                str = this.W;
                if (str != null) {
                    eva evaVar2 = this.simpleActionBar;
                    if (evaVar2.U(true, false)) {
                        evaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                g0();
                setBulletinDelegate(new dz(this, b));
                launchActivity = LaunchActivity.I1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                xw2 xw2Var = new xw2(this);
                WeakHashMap weakHashMap = vrc.a;
                nrc.i(view, xw2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!bf2.y(3, M0) || bf2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        ax2 ax2Var3 = new ax2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = ax2Var3;
        if (this.n != null) {
        }
        ax2Var3.Y(i3, false);
        ax2 ax2Var22 = this.b;
        ax2Var22.N = 17.0f;
        ax2Var22.I = this.Z;
        ka1 ka1Var2 = new ka1(b2, context, this);
        this.x = ka1Var2;
        this.fragmentView = ka1Var2;
        this.d.y1();
        izb.h(gyb.U6, getResourceProvider(), this.x);
        ro4 ro4Var2 = new ro4(context, null);
        ro4Var2.setViewType(29);
        ro4Var2.x = false;
        zcb zcbVar2 = new zcb(context, ro4Var2, 1, null);
        this.c = zcbVar2;
        zcbVar2.addView(ro4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(ki6.M0(2131747813, null));
        this.c.e.setText(ki6.M0(2131745447, null));
        this.x.addView(this.c, l3f.d(-1, -1.0f, uv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        ve3 ve3Var2 = new ve3();
        ve3Var2.C = false;
        ve3Var2.n(150L);
        ve3Var2.m = false;
        this.d.setItemAnimator(ve3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        gg9 gg9Var3 = this.d;
        qb6 qb6Var2 = new qb6(1, false);
        this.f = qb6Var2;
        gg9Var3.setLayoutManager(qb6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new n27(this.d, this.f);
        this.x.addView(this.d, l3f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        gg9 gg9Var22 = this.d;
        gg9Var22.X1 = true;
        gg9Var22.Y1 = false;
        gg9Var22.setOnItemClickListener(new qh((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new xw2(this));
        this.d.setOnScrollListener(new bx2(this));
        if (!this.K) {
            wt4 wt4Var2 = new wt4(this.resourceProvider, context, false);
            this.s = wt4Var2;
            this.x.addView(wt4Var2, wt4.b());
            this.s.setOnClickListener(new x81(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(ki6.M0(2131751676, null));
        }
        str = this.W;
        if (str != null) {
        }
        g0();
        setBulletinDelegate(new dz(this, b));
        launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        xw2 xw2Var2 = new xw2(this);
        WeakHashMap weakHashMap2 = vrc.a;
        nrc.i(view2, xw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        zcb zcbVar = this.c;
        if (zcbVar != null) {
            zcbVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gg9 gg9Var;
        if (i == uv7.N) {
            ax2 ax2Var = this.b;
            if (ax2Var != null) {
                if (!this.r) {
                    ax2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                lg9 adapter = this.d.getAdapter();
                zw2 zw2Var = this.h;
                if (adapter == zw2Var) {
                    zw2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = uv7.c0;
            int i4 = uv7.s;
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
                uv7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new gw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = oj7.w5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (gg9Var = this.d) != null) {
            int childCount = gg9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof elc) {
                    ((elc) childAt).i(intValue);
                }
            }
        }
        int i7 = oj7.w5;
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
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            wt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        ax2 ax2Var;
        wt4 wt4Var = this.s;
        if (wt4Var == null || (ax2Var = this.b) == null) {
            return;
        }
        wt4Var.e((!this.w || this.E || ax2Var.J) ? false : true, true);
    }

    public final void g0() {
        ax2 ax2Var = this.b;
        boolean z = ax2Var != null && ax2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(ki6.M0(z ? 2131745374 : 2131745452, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new kzb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        }
        arrayList.add(new kzb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f7));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.g7));
        arrayList.add(new kzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.h7));
        arrayList.add(new kzb(this.d, 0, new Class[]{elc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, gyb.h6));
        arrayList.add(new kzb(this.d, 262148, new Class[]{avb.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.i6));
        wt4 wt4Var = this.s;
        if (wt4Var != null) {
            arrayList.add(new kzb(wt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.J9));
            arrayList.add(new kzb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.K9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            dx2 dx2Var = this.V;
            if (dx2Var != null) {
                dx2Var.b(user);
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
                        m41.b0(this).t(ki6.M0(2131753095, null), null).j();
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = bf2.w(4, M0);
                    de deVar = alertDialog$Builder.a;
                    if (w) {
                        deVar.S = ki6.M0(2131754454, null);
                        deVar.U = ki6.M0(2131754453, null);
                        alertDialog$Builder.j(ki6.M0(2131754459, null), new l92(this, user, str));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                    } else {
                        deVar.U = ki6.M0(2131752541, null);
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                    }
                    showDialog(deVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = ki6.M0(R.string.AppName, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            byte b = 0;
            String b0 = ki6.b0(this.T, wlc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = jo4.x(b0, "\n\n", ki6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                izb.X(editTextBoldCursor, gyb.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(gyb.Q(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new cx2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            deVar2.U = b0;
            alertDialog$Builder2.j(ki6.M0(2131747473, null), new ww2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(ki6.M0(2131752564, null), null);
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

    public final void i0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            wo6 wo6Var = this.a0;
            if (i >= childCount) {
                wo6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof elc) {
                elc elcVar = (elc) childAt;
                if (wo6Var.h(elcVar.getDialogId()) >= 0) {
                    elcVar.c(false, true);
                }
            } else if (childAt instanceof k49) {
                k49 k49Var = (k49) childAt;
                if (wo6Var.h(k49Var.getDialogId()) >= 0) {
                    k49Var.y(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // aq6
    public final p55 j() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void j0(int i) {
        oj7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        uv7.f(this.currentAccount).k(uv7.U5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        lg9 adapter = this.d.getAdapter();
        zw2 zw2Var = this.h;
        wo6 wo6Var = this.a0;
        if (adapter == zw2Var) {
            zw2Var.getClass();
            Object E = this.h.E(i2);
            if (!wo6Var.i() && (view instanceof k49)) {
                k49 k49Var = (k49) view;
                if (k49Var.getUser() == null || !k49Var.getUser().contact) {
                    return;
                }
                n0(k49Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof yx2) {
                        yx2 yx2Var = (yx2) E;
                        dk.u(this, yx2Var.i, yx2Var.j, (String) yx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (oj7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                hs7 hs7Var = new hs7(this, getParentActivity());
                hs7Var.C0(str, true);
                hs7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            zw2 zw2Var2 = this.h;
            int size = zw2Var2.d.size();
            int size2 = zw2Var2.I.size();
            s4a s4aVar = zw2Var2.f;
            int size3 = s4aVar.e.size();
            int size4 = s4aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                cm7.a0(this.currentAccount).q1(arrayList, null, false, true);
            }
            if (this.J) {
                h0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != ilc.h(this.currentAccount).e()) {
                    this.L = true;
                    v6a.i(this.currentAccount).A(getParentActivity(), user);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof cy2)) {
            wt4 wt4Var = this.s;
            if (wt4Var != null) {
                wt4Var.performClick();
                return;
            }
            return;
        }
        if (!wo6Var.i() && (view instanceof elc)) {
            n0((elc) view);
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
                    v6a.i(this.currentAccount).A(getParentActivity(), user2);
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
            if (O instanceof yx2) {
                ArrayList arrayList2 = ((yx2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131748827, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = ki6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ki6.M0(2131747473, null), new l92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                showDialog(deVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new wa1(null));
                    return;
                }
                return;
            } else if (oj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new vy5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (oj7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                oj5 oj5Var = new oj5(null);
                oj5Var.d = j;
                presentFragment(oj5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (oj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ej5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (oj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = oj7.e1();
            boolean z = o21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void m0() {
        if (oj7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new hs7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof elc;
        boolean z3 = true;
        wo6 wo6Var = this.a0;
        if (z2) {
            elc elcVar = (elc) viewGroup;
            long dialogId = elcVar.getDialogId();
            if (wo6Var.h(dialogId) >= 0) {
                wo6Var.l(dialogId);
                elcVar.c(false, true);
            } else if (elcVar.getCurrentObject() instanceof TLRPC.User) {
                wo6Var.k(dialogId, (TLRPC.User) elcVar.getCurrentObject());
                elcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof k49)) {
                return;
            }
            k49 k49Var = (k49) viewGroup;
            long dialogId2 = k49Var.getDialogId();
            if (wo6Var.h(dialogId2) >= 0) {
                wo6Var.l(dialogId2);
                k49Var.y(false, true);
            } else if (k49Var.getUser() != null) {
                wo6Var.k(dialogId2, k49Var.getUser());
                k49Var.y(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                bm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(wo6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        } else if (wo6Var.i()) {
            i0();
            return;
        }
        this.simpleActionBar.Y(wo6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            eva evaVar = this.simpleActionBar;
            if (!evaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                evaVar.x(true);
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
            de deVar = dk.v(parentActivity, new uw2(this, (byte) 0)).a;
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
        c0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uv7.f(this.currentAccount).b(this, uv7.N);
        uv7.f(this.currentAccount).b(this, 2);
        uv7.f(this.currentAccount).b(this, uv7.c0);
        uv7.f(this.currentAccount).b(this, uv7.s);
        this.d0 = ilc.h(this.currentAccount).V;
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
            this.r = joa.H0;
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
        uv7.f(this.currentAccount).n(this, uv7.N);
        uv7.f(this.currentAccount).n(this, 2);
        uv7.f(this.currentAccount).n(this, uv7.c0);
        uv7.f(this.currentAccount).n(this, uv7.s);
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
        eva evaVar = this.simpleActionBar;
        if (evaVar != null) {
            evaVar.x(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        by2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = oj7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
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
        ax2 ax2Var = this.b;
        if (ax2Var != null) {
            ax2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                gg9 gg9Var = this.d;
                if (gg9Var != null) {
                    gg9Var.E1();
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } catch (Exception e2) {
            cg4.g(e2, true);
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

    @Override // ocd
    public final void p(rdd rddVar) {
        this.m0 = rddVar.a.f(8).d;
        d0();
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            ax2 ax2Var = this.b;
            ArrayList arrayList = ax2Var.O;
            ax2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((l96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // aq6
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.D0(0);
            return;
        }
        n27 n27Var = this.e;
        n27Var.b = 1;
        n27Var.d(0, 0, false, false);
    }

    @Override // aq6
    public final void H() {
    }

    @Override // ocd
    public final void Q() {
    }

    @Override // ocd
    public final void x() {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
