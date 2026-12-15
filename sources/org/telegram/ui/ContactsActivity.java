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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements pb4, nv7, xp6, kcd {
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
    public final qb4 a;
    public final to6 a0;
    public ax2 b;
    public iva b0;
    public wcb c;
    public String c0;
    public dg9 d;
    public boolean d0;
    public k27 e;
    public long e0;
    public nb6 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public zw2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public iva n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public vt4 s;
    public boolean w;
    public ka1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new qb4(0, this, f73.h, 380L, 1.0f);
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
        this.a0 = new to6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // xp6
    public final m55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // kcd
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, xp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        dg9 dg9Var = this.d;
        return dg9Var == null || dg9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.T8));
        hashSet.add(Integer.valueOf(cyb.R8));
        hashSet.add(Integer.valueOf(cyb.j6));
        hashSet.add(Integer.valueOf(cyb.u6));
        hashSet.add(Integer.valueOf(cyb.t9));
        hashSet.add(Integer.valueOf(cyb.u9));
        hashSet.add(Integer.valueOf(cyb.Y6));
        hashSet.add(Integer.valueOf(cyb.Z6));
        hashSet.add(Integer.valueOf(cyb.g6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.X6));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.c6));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !dlc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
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
            bg4.g(e, true);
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
            bva bvaVar = this.simpleActionBar;
            if (z) {
                bvaVar.setTitle(hi6.M0(2131745295, null));
            } else {
                bvaVar.setTitle(hi6.M0(this.K ? 2131747974 : 2131747981, null));
            }
        } else {
            this.simpleActionBar.setTitle(hi6.M0(2131751739, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, bm.M(54.0f), hi6.M0(2131751557, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, b));
        hva D = this.simpleActionBar.D();
        iva a = D.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(hi6.M0(2131745452, null));
        iva ivaVar = this.b0;
        ivaVar.N();
        ivaVar.E0 = new y20(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            iva a2 = D.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(hi6.M0(2131754887, null));
        }
        this.d = new dg9(context, null);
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
                ezb.h(cyb.U6, getResourceProvider(), this.x);
                qo4 qo4Var = new qo4(context, null);
                qo4Var.setViewType(29);
                qo4Var.x = false;
                wcb wcbVar = new wcb(context, qo4Var, 1, null);
                this.c = wcbVar;
                wcbVar.addView(qo4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(hi6.M0(2131747813, null));
                this.c.e.setText(hi6.M0(2131745447, null));
                this.x.addView(this.c, h3f.d(-1, -1.0f, rv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                ve3 ve3Var = new ve3();
                ve3Var.C = false;
                ve3Var.n(150L);
                ve3Var.m = false;
                this.d.setItemAnimator(ve3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                dg9 dg9Var = this.d;
                nb6 nb6Var = new nb6(1, false);
                this.f = nb6Var;
                dg9Var.setLayoutManager(nb6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new k27(this.d, this.f);
                this.x.addView(this.d, h3f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                dg9 dg9Var2 = this.d;
                dg9Var2.X1 = true;
                dg9Var2.Y1 = false;
                dg9Var2.setOnItemClickListener(new qh((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new xw2(this));
                this.d.setOnScrollListener(new bx2(this));
                if (!this.K && !this.J) {
                    vt4 vt4Var = new vt4(this.resourceProvider, context, false);
                    this.s = vt4Var;
                    this.x.addView(vt4Var, vt4.b());
                    this.s.setOnClickListener(new x81(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(hi6.M0(2131751676, null));
                }
                str = this.W;
                if (str != null) {
                    bva bvaVar2 = this.simpleActionBar;
                    if (bvaVar2.U(true, false)) {
                        bvaVar2.setSearchFieldText(str);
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
                WeakHashMap weakHashMap = rrc.a;
                jrc.i(view, xw2Var);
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
        ezb.h(cyb.U6, getResourceProvider(), this.x);
        qo4 qo4Var2 = new qo4(context, null);
        qo4Var2.setViewType(29);
        qo4Var2.x = false;
        wcb wcbVar2 = new wcb(context, qo4Var2, 1, null);
        this.c = wcbVar2;
        wcbVar2.addView(qo4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(hi6.M0(2131747813, null));
        this.c.e.setText(hi6.M0(2131745447, null));
        this.x.addView(this.c, h3f.d(-1, -1.0f, rv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        ve3 ve3Var2 = new ve3();
        ve3Var2.C = false;
        ve3Var2.n(150L);
        ve3Var2.m = false;
        this.d.setItemAnimator(ve3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        dg9 dg9Var3 = this.d;
        nb6 nb6Var2 = new nb6(1, false);
        this.f = nb6Var2;
        dg9Var3.setLayoutManager(nb6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new k27(this.d, this.f);
        this.x.addView(this.d, h3f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        dg9 dg9Var22 = this.d;
        dg9Var22.X1 = true;
        dg9Var22.Y1 = false;
        dg9Var22.setOnItemClickListener(new qh((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new xw2(this));
        this.d.setOnScrollListener(new bx2(this));
        if (!this.K) {
            vt4 vt4Var2 = new vt4(this.resourceProvider, context, false);
            this.s = vt4Var2;
            this.x.addView(vt4Var2, vt4.b());
            this.s.setOnClickListener(new x81(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(hi6.M0(2131751676, null));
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
        WeakHashMap weakHashMap2 = rrc.a;
        jrc.i(view2, xw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        wcb wcbVar = this.c;
        if (wcbVar != null) {
            wcbVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dg9 dg9Var;
        if (i == rv7.N) {
            ax2 ax2Var = this.b;
            if (ax2Var != null) {
                if (!this.r) {
                    ax2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                ig9 adapter = this.d.getAdapter();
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
            int i3 = rv7.c0;
            int i4 = rv7.s;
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
                rv7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new gw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = lj7.w5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (dg9Var = this.d) != null) {
            int childCount = dg9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof alc) {
                    ((alc) childAt).i(intValue);
                }
            }
        }
        int i7 = lj7.w5;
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
        vt4 vt4Var = this.s;
        if (vt4Var != null) {
            vt4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        ax2 ax2Var;
        vt4 vt4Var = this.s;
        if (vt4Var == null || (ax2Var = this.b) == null) {
            return;
        }
        vt4Var.e((!this.w || this.E || ax2Var.J) ? false : true, true);
    }

    public final void g0() {
        ax2 ax2Var = this.b;
        boolean z = ax2Var != null && ax2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(hi6.M0(z ? 2131745374 : 2131745452, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final dg9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fc2 fc2Var = new fc2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new gzb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.X5));
        }
        arrayList.add(new gzb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.m8));
        arrayList.add(new gzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.f7));
        arrayList.add(new gzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.g7));
        arrayList.add(new gzb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.h7));
        arrayList.add(new gzb(this.d, 0, new Class[]{alc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fc2Var, cyb.h6));
        arrayList.add(new gzb(this.d, 262148, new Class[]{wub.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, cyb.i6));
        vt4 vt4Var = this.s;
        if (vt4Var != null) {
            arrayList.add(new gzb(vt4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.J9));
            arrayList.add(new gzb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.K9));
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
                        m41.b0(this).t(hi6.M0(2131753095, null), null).j();
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = bf2.w(4, M0);
                    de deVar = alertDialog$Builder.a;
                    if (w) {
                        deVar.S = hi6.M0(2131754454, null);
                        deVar.U = hi6.M0(2131754453, null);
                        alertDialog$Builder.j(hi6.M0(2131754459, null), new l92(this, user, str));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    } else {
                        deVar.U = hi6.M0(2131752541, null);
                        alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                    }
                    showDialog(deVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = hi6.M0(R.string.AppName, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            byte b = 0;
            String b0 = hi6.b0(this.T, rlc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = io4.x(b0, "\n\n", hi6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                ezb.X(editTextBoldCursor, cyb.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(cyb.Q(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new cx2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            deVar2.U = b0;
            alertDialog$Builder2.j(hi6.M0(2131747473, null), new ww2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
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
            to6 to6Var = this.a0;
            if (i >= childCount) {
                to6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof alc) {
                alc alcVar = (alc) childAt;
                if (to6Var.h(alcVar.getDialogId()) >= 0) {
                    alcVar.c(false, true);
                }
            } else if (childAt instanceof g49) {
                g49 g49Var = (g49) childAt;
                if (to6Var.h(g49Var.getDialogId()) >= 0) {
                    g49Var.y(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // xp6
    public final m55 j() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void j0(int i) {
        lj7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        rv7.f(this.currentAccount).k(rv7.U5, new Object[0]);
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
            bg4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        ig9 adapter = this.d.getAdapter();
        zw2 zw2Var = this.h;
        to6 to6Var = this.a0;
        if (adapter == zw2Var) {
            zw2Var.getClass();
            Object E = this.h.E(i2);
            if (!to6Var.i() && (view instanceof g49)) {
                g49 g49Var = (g49) view;
                if (g49Var.getUser() == null || !g49Var.getUser().contact) {
                    return;
                }
                n0(g49Var);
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
                if (lj7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                es7 es7Var = new es7(this, getParentActivity());
                es7Var.C0(str, true);
                es7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            zw2 zw2Var2 = this.h;
            int size = zw2Var2.d.size();
            int size2 = zw2Var2.I.size();
            p4a p4aVar = zw2Var2.f;
            int size3 = p4aVar.e.size();
            int size4 = p4aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                zl7.a0(this.currentAccount).q1(arrayList, null, false, true);
            }
            if (this.J) {
                h0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != dlc.h(this.currentAccount).e()) {
                    this.L = true;
                    s6a.i(this.currentAccount).A(getParentActivity(), user);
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
            vt4 vt4Var = this.s;
            if (vt4Var != null) {
                vt4Var.performClick();
                return;
            }
            return;
        }
        if (!to6Var.i() && (view instanceof alc)) {
            n0((alc) view);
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
                    s6a.i(this.currentAccount).A(getParentActivity(), user2);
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
                String M0 = hi6.M0(2131748827, null);
                de deVar = alertDialog$Builder.a;
                deVar.U = M0;
                deVar.S = hi6.M0(R.string.AppName, null);
                alertDialog$Builder.j(hi6.M0(2131747473, null), new l92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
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
            } else if (lj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new sy5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (lj7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                lj5 lj5Var = new lj5(null);
                lj5Var.d = j;
                presentFragment(lj5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (lj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new bj5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (lj7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = lj7.e1();
            boolean z = o21.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void m0() {
        if (lj7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new es7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof alc;
        boolean z3 = true;
        to6 to6Var = this.a0;
        if (z2) {
            alc alcVar = (alc) viewGroup;
            long dialogId = alcVar.getDialogId();
            if (to6Var.h(dialogId) >= 0) {
                to6Var.l(dialogId);
                alcVar.c(false, true);
            } else if (alcVar.getCurrentObject() instanceof TLRPC.User) {
                to6Var.k(dialogId, (TLRPC.User) alcVar.getCurrentObject());
                alcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof g49)) {
                return;
            }
            g49 g49Var = (g49) viewGroup;
            long dialogId2 = g49Var.getDialogId();
            if (to6Var.h(dialogId2) >= 0) {
                to6Var.l(dialogId2);
                g49Var.y(false, true);
            } else if (g49Var.getUser() != null) {
                to6Var.k(dialogId2, g49Var.getUser());
                g49Var.y(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                bm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(to6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        } else if (to6Var.i()) {
            i0();
            return;
        }
        this.simpleActionBar.Y(to6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            bva bvaVar = this.simpleActionBar;
            if (!bvaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                bvaVar.x(true);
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
        rv7.f(this.currentAccount).b(this, rv7.N);
        rv7.f(this.currentAccount).b(this, 2);
        rv7.f(this.currentAccount).b(this, rv7.c0);
        rv7.f(this.currentAccount).b(this, rv7.s);
        this.d0 = dlc.h(this.currentAccount).V;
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
            this.r = goa.H0;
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
        rv7.f(this.currentAccount).n(this, rv7.N);
        rv7.f(this.currentAccount).n(this, 2);
        rv7.f(this.currentAccount).n(this, rv7.c0);
        rv7.f(this.currentAccount).n(this, rv7.s);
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
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null) {
            bvaVar.x(true);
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
                    SharedPreferences.Editor edit = lj7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            bg4.g(e, true);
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
                dg9 dg9Var = this.d;
                if (dg9Var != null) {
                    dg9Var.E1();
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        } catch (Exception e2) {
            bg4.g(e2, true);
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

    @Override // kcd
    public final void p(ndd nddVar) {
        this.m0 = nddVar.a.f(8).d;
        d0();
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (i == 0) {
            ax2 ax2Var = this.b;
            ArrayList arrayList = ax2Var.O;
            ax2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((i96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // xp6
    public final void w() {
        if (this.f.K0() < 15) {
            this.d.D0(0);
            return;
        }
        k27 k27Var = this.e;
        k27Var.b = 1;
        k27Var.d(0, 0, false, false);
    }

    @Override // xp6
    public final void H() {
    }

    @Override // kcd
    public final void Q() {
    }

    @Override // kcd
    public final void x() {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }
}
