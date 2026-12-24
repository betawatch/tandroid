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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements hg4, f38, rw6, opd {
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
    public kz2 Y;
    public String Z;
    public final ig4 a;
    public ef a0;
    public hz2 b;
    public boolean b0;
    public omb c;
    public boolean c0;
    public uo9 d;
    public final mv6 d0;
    public r97 e;
    public c5b e0;
    public di6 f;
    public String f0;
    public boolean g0;
    public gz2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public c5b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public wy4 s;
    public boolean w;
    public ac1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ig4(0, this, m93.h, 380L, 1.0f);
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
        this.d0 = new mv6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    @Override // rw6
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // opd
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.j6));
        hashSet.add(Integer.valueOf(l8c.u6));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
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
        this.H = false;
        this.y = false;
        if (this.L) {
            boolean z = this.M;
            v4b v4bVar = this.simpleActionBar;
            if (z) {
                v4bVar.setTitle(xo6.M0(2131745214, null));
            } else {
                v4bVar.setTitle(xo6.M0(this.N ? 2131747894 : 2131747901, null));
            }
        } else {
            this.simpleActionBar.setTitle(xo6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, cn.M(54.0f), xo6.M0(2131751521, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, b));
        b5b E = this.simpleActionBar.E();
        c5b a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(xo6.M0(2131745371, null));
        c5b c5bVar = this.e0;
        c5bVar.N();
        c5bVar.H0 = new j40(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            c5b a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(xo6.M0(2131754887, null));
        }
        this.d = new uo9(context, null);
        this.h = new gz2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = hh2.y(3, getMessagesController().N0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                hz2 hz2Var = new hz2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = hz2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                hz2Var.Y(i3, false);
                hz2 hz2Var2 = this.b;
                hz2Var2.Q = 17.0f;
                hz2Var2.L = this.c0;
                ac1 ac1Var = new ac1(b2, context, this);
                this.x = ac1Var;
                this.fragmentView = ac1Var;
                this.d.z1();
                n9c.h(l8c.U6, getResourceProvider(), this.x);
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setViewType(29);
                pt4Var.x = false;
                omb ombVar = new omb(context, pt4Var, 1, null);
                this.c = ombVar;
                ombVar.addView(pt4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(xo6.M0(2131747733, null));
                this.c.e.setText(xo6.M0(2131745366, null));
                this.x.addView(this.c, mgf.d(-1, -1.0f, j38.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                th3 th3Var = new th3();
                th3Var.C = false;
                th3Var.n(150L);
                th3Var.m = false;
                this.d.setItemAnimator(th3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                uo9 uo9Var = this.d;
                di6 di6Var = new di6(1, false);
                this.f = di6Var;
                uo9Var.setLayoutManager(di6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new r97(this.d, this.f);
                this.x.addView(this.d, mgf.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                uo9 uo9Var2 = this.d;
                uo9Var2.a2 = true;
                uo9Var2.b2 = false;
                uo9Var2.setOnItemClickListener(new ri((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new fz2(this));
                this.d.setOnScrollListener(new iz2(this));
                if (!this.N && !this.M) {
                    wy4 wy4Var = new wy4(this.resourceProvider, context, false);
                    this.s = wy4Var;
                    this.x.addView(wy4Var, wy4.b());
                    this.s.setOnClickListener(new z91(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(xo6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    v4b v4bVar2 = this.simpleActionBar;
                    if (v4bVar2.U(true, false)) {
                        v4bVar2.setSearchFieldText(str);
                    }
                    this.Z = null;
                }
                m0();
                setBulletinDelegate(new k00(this, (byte) 8));
                launchActivity = LaunchActivity.O1;
                if (launchActivity != null) {
                    launchActivity.j1.d.add(this);
                }
                View view = this.fragmentView;
                fz2 fz2Var = new fz2(this);
                WeakHashMap weakHashMap = m4d.a;
                e4d.i(view, fz2Var);
                return this.fragmentView;
            }
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.U));
            i2 = (!hh2.y(3, N0) || hh2.t0(N0)) ? 0 : 2;
        }
        i = i2;
        hz2 hz2Var3 = new hz2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = hz2Var3;
        if (this.n != null) {
        }
        hz2Var3.Y(i3, false);
        hz2 hz2Var22 = this.b;
        hz2Var22.Q = 17.0f;
        hz2Var22.L = this.c0;
        ac1 ac1Var2 = new ac1(b2, context, this);
        this.x = ac1Var2;
        this.fragmentView = ac1Var2;
        this.d.z1();
        n9c.h(l8c.U6, getResourceProvider(), this.x);
        pt4 pt4Var2 = new pt4(context, null);
        pt4Var2.setViewType(29);
        pt4Var2.x = false;
        omb ombVar2 = new omb(context, pt4Var2, 1, null);
        this.c = ombVar2;
        ombVar2.addView(pt4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(xo6.M0(2131747733, null));
        this.c.e.setText(xo6.M0(2131745366, null));
        this.x.addView(this.c, mgf.d(-1, -1.0f, j38.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        th3 th3Var2 = new th3();
        th3Var2.C = false;
        th3Var2.n(150L);
        th3Var2.m = false;
        this.d.setItemAnimator(th3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        uo9 uo9Var3 = this.d;
        di6 di6Var2 = new di6(1, false);
        this.f = di6Var2;
        uo9Var3.setLayoutManager(di6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new r97(this.d, this.f);
        this.x.addView(this.d, mgf.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        uo9 uo9Var22 = this.d;
        uo9Var22.a2 = true;
        uo9Var22.b2 = false;
        uo9Var22.setOnItemClickListener(new ri((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new fz2(this));
        this.d.setOnScrollListener(new iz2(this));
        if (!this.N) {
            wy4 wy4Var2 = new wy4(this.resourceProvider, context, false);
            this.s = wy4Var2;
            this.x.addView(wy4Var2, wy4.b());
            this.s.setOnClickListener(new z91(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(xo6.M0(2131751640, null));
        }
        str = this.Z;
        if (str != null) {
        }
        m0();
        setBulletinDelegate(new k00(this, (byte) 8));
        launchActivity = LaunchActivity.O1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        fz2 fz2Var2 = new fz2(this);
        WeakHashMap weakHashMap2 = m4d.a;
        e4d.i(view2, fz2Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, rw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        uo9 uo9Var = this.d;
        return uo9Var == null || uo9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo9 uo9Var;
        if (i == j38.N) {
            hz2 hz2Var = this.b;
            if (hz2Var != null) {
                if (!this.r) {
                    hz2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                zo9 adapter = this.d.getAdapter();
                gz2 gz2Var = this.h;
                if (adapter == gz2Var) {
                    gz2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = j38.c0;
            int i4 = j38.s;
            if (i != i3) {
                if (i != i4 || this.O) {
                    return;
                }
                removeSelfFromStack(true);
                return;
            }
            if (this.N && this.O) {
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                j38.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new yx1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = pq7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (uo9Var = this.d) != null) {
            int childCount = uo9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof ewc) {
                    ((ewc) childAt).i(intValue);
                }
            }
        }
        int i7 = pq7.A5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.j0) {
            return;
        }
        this.j0 = true;
        o1 o1Var = this.k0;
        cn.r(o1Var);
        cn.h3(o1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new p9c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        }
        arrayList.add(new p9c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.m8));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.f7));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.g7));
        arrayList.add(new p9c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.h7));
        arrayList.add(new p9c(this.d, 0, new Class[]{ewc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
        arrayList.add(new p9c(this.d, 262148, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.i6));
        wy4 wy4Var = this.s;
        if (wy4Var != null) {
            arrayList.add(new p9c(wy4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.J9));
            arrayList.add(new p9c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !hwc.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(el.v(parentActivity, new cz2(this, (byte) 1)).a);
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
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        omb ombVar = this.c;
        if (ombVar != null) {
            ombVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    @Override // rw6
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        wy4 wy4Var = this.s;
        if (wy4Var != null) {
            wy4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        hz2 hz2Var;
        wy4 wy4Var = this.s;
        if (wy4Var == null || (hz2Var = this.b) == null) {
            return;
        }
        wy4Var.e((!this.w || this.H || hz2Var.M) ? false : true, true);
    }

    public final void m0() {
        hz2 hz2Var = this.b;
        boolean z = hz2Var != null && hz2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(xo6.M0(z ? 2131745293 : 2131745371, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void n0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            kz2 kz2Var = this.Y;
            if (kz2Var != null) {
                kz2Var.b(user);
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
            if (user.bot) {
                if (user.bot_nochats) {
                    try {
                        d61.b0(this).t(xo6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = hh2.w(4, N0);
                    ef efVar = alertDialog$Builder.a;
                    if (w) {
                        efVar.V = xo6.M0(2131754454, null);
                        efVar.X = xo6.M0(2131754453, null);
                        alertDialog$Builder.j(xo6.M0(2131754459, null), new lb2(this, user, str));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    } else {
                        efVar.X = xo6.M0(2131752509, null);
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                    }
                    showDialog(efVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = xo6.M0(R.string.AppName, null);
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.V = M0;
            byte b = 0;
            String b0 = xo6.b0(this.W, uwc.r(user));
            if (user.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = yz6.m(b0, "\n\n", xo6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                n9c.X(editTextBoldCursor, l8c.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(l8c.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new jz2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            efVar2.X = b0;
            alertDialog$Builder2.j(xo6.M0(2131747393, null), new ez2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(xo6.M0(2131752532, null), null);
            showDialog(efVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = cn.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = cn.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    public final void o0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            mv6 mv6Var = this.d0;
            if (i >= childCount) {
                mv6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof ewc) {
                ewc ewcVar = (ewc) childAt;
                if (mv6Var.h(ewcVar.getDialogId()) >= 0) {
                    ewcVar.c(false, true);
                }
            } else if (childAt instanceof tc9) {
                tc9 tc9Var = (tc9) childAt;
                if (mv6Var.h(tc9Var.getDialogId()) >= 0) {
                    tc9Var.u(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            v4b v4bVar = this.simpleActionBar;
            if (!v4bVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                v4bVar.y(true);
            }
        } else if (z) {
            o0();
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
                i0(true);
                return;
            }
            ef efVar = el.v(parentActivity, new cz2(this, (byte) 0)).a;
            this.a0 = efVar;
            showDialog(efVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ef efVar = this.a0;
        if (efVar == null || dialog != efVar || getParentActivity() == null || !this.b0) {
            return;
        }
        i0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        j38.f(this.currentAccount).b(this, j38.N);
        j38.f(this.currentAccount).b(this, 2);
        j38.f(this.currentAccount).b(this, j38.c0);
        j38.f(this.currentAccount).b(this, j38.s);
        this.g0 = hwc.h(this.currentAccount).Y;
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
            this.r = yxa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.l0 = this.K ? cn.M(72.0f) : 0;
        this.m0 = this.K ? cn.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.N);
        j38.f(this.currentAccount).n(this, 2);
        j38.f(this.currentAccount).n(this, j38.c0);
        j38.f(this.currentAccount).n(this, j38.s);
        this.Y = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        zi0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        k0();
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null) {
            v4bVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        j03.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = pq7.g1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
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
        hz2 hz2Var = this.b;
        if (hz2Var != null) {
            hz2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                uo9 uo9Var = this.d;
                if (uo9Var != null) {
                    uo9Var.F1();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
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
        pq7.g1().edit().putBoolean("askAboutContacts2", false).commit();
        j38.f(this.currentAccount).k(j38.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        i0(false);
    }

    @Override // opd
    public final void q(rqd rqdVar) {
        this.p0 = rqdVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", j03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        zo9 adapter = this.d.getAdapter();
        gz2 gz2Var = this.h;
        mv6 mv6Var = this.d0;
        if (adapter == gz2Var) {
            gz2Var.getClass();
            Object E = this.h.E(i2);
            if (!mv6Var.i() && (view instanceof tc9)) {
                tc9 tc9Var = (tc9) view;
                if (tc9Var.getUser() == null || !tc9Var.getUser().contact) {
                    return;
                }
                t0(tc9Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof g03) {
                        g03 g03Var = (g03) E;
                        el.u(this, g03Var.i, g03Var.j, (String) g03Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (pq7.v1(this.currentAccount).A2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                vz7 vz7Var = new vz7(this, getParentActivity());
                vz7Var.D0(str, true);
                vz7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            gz2 gz2Var2 = this.h;
            int size = gz2Var2.d.size();
            int size2 = gz2Var2.L.size();
            wda wdaVar = gz2Var2.f;
            int size3 = wdaVar.e.size();
            int size4 = wdaVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().o4(arrayList, false);
                et7.a0(this.currentAccount).q1(arrayList, null, false, true);
            }
            if (this.M) {
                n0(user, true, null);
                return;
            }
            if (this.N) {
                if (user.id != hwc.h(this.currentAccount).e()) {
                    this.O = true;
                    bga.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new yx1(bundle), this.S);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof k03)) {
            wy4 wy4Var = this.s;
            if (wy4Var != null) {
                wy4Var.performClick();
                return;
            }
            return;
        }
        if (!mv6Var.i() && (view instanceof ewc)) {
            t0((ewc) view);
            return;
        }
        if ((this.I && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) O;
                if (this.M) {
                    n0(user2, true, null);
                    return;
                }
                if (this.N) {
                    this.O = true;
                    bga.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new yx1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof g03) {
                ArrayList arrayList2 = ((g03) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = xo6.M0(2131748745, null);
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                efVar.V = xo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), new lb2((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                showDialog(efVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new mc1(null));
                    return;
                }
                return;
            } else if (pq7.v1(this.currentAccount).A2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new g56());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (pq7.v1(this.currentAccount).A2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                op5 op5Var = new op5(null);
                op5Var.d = j;
                presentFragment(op5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (pq7.v1(this.currentAccount).A2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ep5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (pq7.v1(this.currentAccount).A2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences f1 = pq7.f1();
            boolean z = g41.a;
            presentFragment(new x8(0));
            f1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void s0() {
        if (pq7.v1(this.currentAccount).A2()) {
            i5.b(this.currentAccount);
        } else {
            new vz7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof ewc;
        boolean z3 = true;
        mv6 mv6Var = this.d0;
        if (z2) {
            ewc ewcVar = (ewc) viewGroup;
            long dialogId = ewcVar.getDialogId();
            if (mv6Var.h(dialogId) >= 0) {
                mv6Var.l(dialogId);
                ewcVar.c(false, true);
            } else if (ewcVar.getCurrentObject() instanceof TLRPC.User) {
                mv6Var.k(dialogId, (TLRPC.User) ewcVar.getCurrentObject());
                ewcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof tc9)) {
                return;
            }
            tc9 tc9Var = (tc9) viewGroup;
            long dialogId2 = tc9Var.getDialogId();
            if (mv6Var.h(dialogId2) >= 0) {
                mv6Var.l(dialogId2);
                tc9Var.u(false, true);
            } else if (tc9Var.getUser() != null) {
                mv6Var.k(dialogId2, tc9Var.getUser());
                tc9Var.u(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                cn.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(mv6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        } else if (mv6Var.i()) {
            o0();
            return;
        }
        this.simpleActionBar.Y(mv6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            hz2 hz2Var = this.b;
            ArrayList arrayList = hz2Var.R;
            hz2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((yf6) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // rw6
    public final void y() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        r97 r97Var = this.e;
        r97Var.b = 1;
        r97Var.d(0, 0, false, false);
    }

    @Override // rw6
    public final void K() {
    }

    @Override // opd
    public final void V() {
    }

    @Override // opd
    public final void z() {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
