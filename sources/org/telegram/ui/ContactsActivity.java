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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements sa4, zr7, dn6, a8d {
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
    public iw2 V;
    public String W;
    public pd X;
    public boolean Y;
    public boolean Z;
    public final ta4 a;
    public final zl6 a0;
    public fw2 b;
    public hra b0;
    public s8b c;
    public String c0;
    public lc9 d;
    public boolean d0;
    public d07 e;
    public long e0;
    public u86 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public ew2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public hra n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public qs4 s;
    public boolean w;
    public w91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ta4(0, this, j63.h, 380L, 1.0f);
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
        this.a0 = new zl6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // dn6
    public final a35 A() {
        return getBaseSimpleGlass().f();
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            fw2 fw2Var = this.b;
            ArrayList arrayList = fw2Var.O;
            fw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((p66) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // a8d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, dn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        lc9 lc9Var = this.d;
        return lc9Var == null || lc9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.p6));
        hashSet.add(Integer.valueOf(wtb.A6));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.m6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !xgc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(qj.v(parentActivity, new zv2(this, (byte) 1)).a);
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
            ue4.g(e, true);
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
            ara araVar = this.simpleActionBar;
            if (z) {
                araVar.setTitle(of6.M0(2131745376, null));
            } else {
                araVar.setTitle(of6.M0(this.K ? 2131748006 : 2131748013, null));
            }
        } else {
            this.simpleActionBar.setTitle(of6.M0(2131751737, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new de0(false));
        }
        this.simpleActionBar.z().c(100, R.drawable.msg_delete, ol.M(54.0f), of6.M0(2131751555, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ep2(this, b));
        gra E = this.simpleActionBar.E();
        hra a = E.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(of6.M0(2131745527, null));
        hra hraVar = this.b0;
        hraVar.N();
        byte b2 = 7;
        hraVar.E0 = new o20(this, b2);
        byte b3 = 1;
        if (!this.K && !this.J) {
            hra a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(of6.M0(2131754887, null));
        }
        this.d = new lc9(context, null);
        this.h = new ew2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = ne2.y(3, getMessagesController().M0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                fw2 fw2Var = new fw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = fw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                fw2Var.Y(i3, false);
                fw2 fw2Var2 = this.b;
                fw2Var2.N = 17.0f;
                fw2Var2.I = this.Z;
                w91 w91Var = new w91(b3, context, this);
                this.x = w91Var;
                this.fragmentView = w91Var;
                this.d.y1();
                uub.h(wtb.a7, getResourceProvider(), this.x);
                kn4 kn4Var = new kn4(context, null);
                kn4Var.setViewType(29);
                kn4Var.x = false;
                s8b s8bVar = new s8b(context, kn4Var, 1, null);
                this.c = s8bVar;
                s8bVar.addView(kn4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(of6.M0(2131747885, null));
                this.c.e.setText(of6.M0(2131745522, null));
                this.x.addView(this.c, sye.d(-1, -1.0f, ds7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                yd3 yd3Var = new yd3();
                yd3Var.C = false;
                yd3Var.n(150L);
                yd3Var.m = false;
                this.d.setItemAnimator(yd3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                lc9 lc9Var = this.d;
                u86 u86Var = new u86(1, false);
                this.f = u86Var;
                lc9Var.setLayoutManager(u86Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new d07(this.d, this.f);
                this.x.addView(this.d, sye.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                lc9 lc9Var2 = this.d;
                lc9Var2.X1 = true;
                lc9Var2.Y1 = false;
                lc9Var2.setOnItemClickListener(new dh(this, i, b));
                this.d.setOnItemLongClickListener(new cw2(this));
                this.d.setOnScrollListener(new gw2(this));
                if (!this.K && !this.J) {
                    qs4 qs4Var = new qs4(this.resourceProvider, context, false);
                    this.s = qs4Var;
                    this.x.addView(qs4Var, qs4.b());
                    this.s.setOnClickListener(new r91(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(of6.M0(2131751674, null));
                }
                str = this.W;
                if (str != null) {
                    ara araVar2 = this.simpleActionBar;
                    if (araVar2.V(true, false)) {
                        araVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                g0();
                setBulletinDelegate(new sy(this, b2));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                cw2 cw2Var = new cw2(this);
                WeakHashMap weakHashMap = jnc.a;
                bnc.i(view, cw2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
            i2 = (!ne2.y(3, M0) || ne2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        fw2 fw2Var3 = new fw2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = fw2Var3;
        if (this.n != null) {
        }
        fw2Var3.Y(i3, false);
        fw2 fw2Var22 = this.b;
        fw2Var22.N = 17.0f;
        fw2Var22.I = this.Z;
        w91 w91Var2 = new w91(b3, context, this);
        this.x = w91Var2;
        this.fragmentView = w91Var2;
        this.d.y1();
        uub.h(wtb.a7, getResourceProvider(), this.x);
        kn4 kn4Var2 = new kn4(context, null);
        kn4Var2.setViewType(29);
        kn4Var2.x = false;
        s8b s8bVar2 = new s8b(context, kn4Var2, 1, null);
        this.c = s8bVar2;
        s8bVar2.addView(kn4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(of6.M0(2131747885, null));
        this.c.e.setText(of6.M0(2131745522, null));
        this.x.addView(this.c, sye.d(-1, -1.0f, ds7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        yd3 yd3Var2 = new yd3();
        yd3Var2.C = false;
        yd3Var2.n(150L);
        yd3Var2.m = false;
        this.d.setItemAnimator(yd3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        lc9 lc9Var3 = this.d;
        u86 u86Var2 = new u86(1, false);
        this.f = u86Var2;
        lc9Var3.setLayoutManager(u86Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new d07(this.d, this.f);
        this.x.addView(this.d, sye.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        lc9 lc9Var22 = this.d;
        lc9Var22.X1 = true;
        lc9Var22.Y1 = false;
        lc9Var22.setOnItemClickListener(new dh(this, i, b));
        this.d.setOnItemLongClickListener(new cw2(this));
        this.d.setOnScrollListener(new gw2(this));
        if (!this.K) {
            qs4 qs4Var2 = new qs4(this.resourceProvider, context, false);
            this.s = qs4Var2;
            this.x.addView(qs4Var2, qs4.b());
            this.s.setOnClickListener(new r91(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(of6.M0(2131751674, null));
        }
        str = this.W;
        if (str != null) {
        }
        g0();
        setBulletinDelegate(new sy(this, b2));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        cw2 cw2Var2 = new cw2(this);
        WeakHashMap weakHashMap2 = jnc.a;
        bnc.i(view2, cw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        s8b s8bVar = this.c;
        if (s8bVar != null) {
            s8bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lc9 lc9Var;
        if (i == ds7.N) {
            fw2 fw2Var = this.b;
            if (fw2Var != null) {
                if (!this.r) {
                    fw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                rc9 adapter = this.d.getAdapter();
                ew2 ew2Var = this.h;
                if (adapter == ew2Var) {
                    ew2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = ds7.a0;
            int i4 = ds7.s;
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
                ds7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new bw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = yg7.s5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (lc9Var = this.d) != null) {
            int childCount = lc9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof ugc) {
                    ((ugc) childAt).i(intValue);
                }
            }
        }
        int i7 = yg7.s5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        ol.r(p1Var);
        ol.e3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        qs4 qs4Var = this.s;
        if (qs4Var != null) {
            qs4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        fw2 fw2Var;
        qs4 qs4Var = this.s;
        if (qs4Var == null || (fw2Var = this.b) == null) {
            return;
        }
        qs4Var.e((!this.w || this.E || fw2Var.J) ? false : true, true);
    }

    public final void g0() {
        fw2 fw2Var = this.b;
        boolean z = fw2Var != null && fw2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(of6.M0(z ? 2131745449 : 2131745527, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new wub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        }
        arrayList.add(new wub(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.l7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.m7));
        arrayList.add(new wub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.n7));
        arrayList.add(new wub(this.d, 0, new Class[]{ugc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, wtb.n6));
        arrayList.add(new wub(this.d, 262148, new Class[]{pqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, wtb.o6));
        qs4 qs4Var = this.s;
        if (qs4Var != null) {
            arrayList.add(new wub(qs4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.P9));
            arrayList.add(new wub(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.Q9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            iw2 iw2Var = this.V;
            if (iw2Var != null) {
                iw2Var.b(user);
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
                        b41.b0(this).t(of6.M0(2131753093, null), null).j();
                        return;
                    } catch (Exception e) {
                        ue4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = ne2.w(4, M0);
                    pd pdVar = alertDialog$Builder.a;
                    if (w) {
                        pdVar.S = of6.M0(2131754454, null);
                        pdVar.U = of6.M0(2131754453, null);
                        alertDialog$Builder.j(of6.M0(2131754459, null), new e92(this, user, str));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    } else {
                        pdVar.U = of6.M0(2131752539, null);
                        alertDialog$Builder.j(of6.M0(2131747545, null), null);
                    }
                    showDialog(pdVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = of6.M0(R.string.AppName, null);
            pd pdVar2 = alertDialog$Builder2.a;
            pdVar2.S = M02;
            byte b = 0;
            String b0 = of6.b0(this.T, lhc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = ig4.y(b0, "\n\n", of6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                uub.X(editTextBoldCursor, wtb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(wtb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new hw2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            pdVar2.U = b0;
            alertDialog$Builder2.j(of6.M0(2131747545, null), new bw2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(of6.M0(2131752562, null), null);
            showDialog(pdVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = ol.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = ol.M(36.0f);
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
            zl6 zl6Var = this.a0;
            if (i >= childCount) {
                zl6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof ugc) {
                ugc ugcVar = (ugc) childAt;
                if (zl6Var.h(ugcVar.getDialogId()) >= 0) {
                    ugcVar.c(false, true);
                }
            } else if (childAt instanceof k09) {
                k09 k09Var = (k09) childAt;
                if (zl6Var.h(k09Var.getDialogId()) >= 0) {
                    k09Var.x(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // dn6
    public final a35 j() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void j0(int i) {
        yg7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        ds7.f(this.currentAccount).k(ds7.S5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", ix2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        rc9 adapter = this.d.getAdapter();
        ew2 ew2Var = this.h;
        zl6 zl6Var = this.a0;
        if (adapter == ew2Var) {
            ew2Var.getClass();
            Object E = this.h.E(i2);
            if (!zl6Var.i() && (view instanceof k09)) {
                k09 k09Var = (k09) view;
                if (k09Var.getUser() == null || !k09Var.getUser().contact) {
                    return;
                }
                n0(k09Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof fx2) {
                        fx2 fx2Var = (fx2) E;
                        qj.u(this, fx2Var.i, fx2Var.j, (String) fx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (yg7.s1(this.currentAccount).w2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                tp7 tp7Var = new tp7(this, getParentActivity());
                tp7Var.C0(str, true);
                tp7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            ew2 ew2Var2 = this.h;
            int size = ew2Var2.d.size();
            int size2 = ew2Var2.I.size();
            b1a b1aVar = ew2Var2.f;
            int size3 = b1aVar.e.size();
            int size4 = b1aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().i4(arrayList, false);
                oj7.a0(this.currentAccount).n1(arrayList, null, false, true);
            }
            if (this.J) {
                h0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != xgc.h(this.currentAccount).e()) {
                    this.L = true;
                    g3a.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new bw1(bundle), this.P);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof jx2)) {
            qs4 qs4Var = this.s;
            if (qs4Var != null) {
                qs4Var.performClick();
                return;
            }
            return;
        }
        if (!zl6Var.i() && (view instanceof ugc)) {
            n0((ugc) view);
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
                    g3a.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new bw1(bundle2), this.P);
                    return;
                }
                return;
            }
            if (O instanceof fx2) {
                ArrayList arrayList2 = ((fx2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = of6.M0(2131748852, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.U = M0;
                pdVar.S = of6.M0(R.string.AppName, null);
                alertDialog$Builder.j(of6.M0(2131747545, null), new e92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                showDialog(pdVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new ia1(null));
                    return;
                }
                return;
            } else if (yg7.s1(this.currentAccount).w2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new cw5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (yg7.s1(this.currentAccount).w2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                wg5 wg5Var = new wg5(null);
                wg5Var.d = j;
                presentFragment(wg5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (yg7.s1(this.currentAccount).w2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new lg5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (yg7.s1(this.currentAccount).w2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = yg7.e1();
            boolean z = d21.a;
            presentFragment(new u8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void m0() {
        if (yg7.s1(this.currentAccount).w2()) {
            i5.b(this.currentAccount);
        } else {
            new tp7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof ugc;
        boolean z3 = true;
        zl6 zl6Var = this.a0;
        if (z2) {
            ugc ugcVar = (ugc) viewGroup;
            long dialogId = ugcVar.getDialogId();
            if (zl6Var.h(dialogId) >= 0) {
                zl6Var.l(dialogId);
                ugcVar.c(false, true);
            } else if (ugcVar.getCurrentObject() instanceof TLRPC.User) {
                zl6Var.k(dialogId, (TLRPC.User) ugcVar.getCurrentObject());
                ugcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof k09)) {
                return;
            }
            k09 k09Var = (k09) viewGroup;
            long dialogId2 = k09Var.getDialogId();
            if (zl6Var.h(dialogId2) >= 0) {
                zl6Var.l(dialogId2);
                k09Var.x(false, true);
            } else if (k09Var.getUser() != null) {
                zl6Var.k(dialogId2, k09Var.getUser());
                k09Var.x(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.N()) {
            if (z) {
                ol.u1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(zl6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (zl6Var.i()) {
            i0();
            return;
        }
        this.simpleActionBar.Z(zl6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            ara araVar = this.simpleActionBar;
            if (!araVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                araVar.w(true);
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
            pd pdVar = qj.v(parentActivity, new zv2(this, (byte) 0)).a;
            this.X = pdVar;
            showDialog(pdVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        pd pdVar = this.X;
        if (pdVar == null || dialog != pdVar || getParentActivity() == null || !this.Y) {
            return;
        }
        c0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ds7.f(this.currentAccount).b(this, ds7.N);
        ds7.f(this.currentAccount).b(this, 2);
        ds7.f(this.currentAccount).b(this, ds7.a0);
        ds7.f(this.currentAccount).b(this, ds7.s);
        this.d0 = xgc.h(this.currentAccount).V;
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
            this.r = lka.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? ol.M(72.0f) : 0;
        this.j0 = this.H ? ol.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ds7.f(this.currentAccount).n(this, ds7.N);
        ds7.f(this.currentAccount).n(this, 2);
        ds7.f(this.currentAccount).n(this, ds7.a0);
        ds7.f(this.currentAccount).n(this, ds7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        ch0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ara araVar = this.simpleActionBar;
        if (araVar != null) {
            araVar.w(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        ix2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = yg7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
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
        fw2 fw2Var = this.b;
        if (fw2Var != null) {
            fw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                lc9 lc9Var = this.d;
                if (lc9Var != null) {
                    lc9Var.E1();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        } catch (Exception e2) {
            ue4.g(e2, true);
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

    @Override // a8d
    public final void p(d9d d9dVar) {
        this.m0 = d9dVar.a.f(8).d;
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // dn6
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        d07 d07Var = this.e;
        d07Var.b = 1;
        d07Var.o(0, 0, false, false);
    }

    @Override // dn6
    public final void H() {
    }

    @Override // a8d
    public final void Q() {
    }

    @Override // a8d
    public final void w() {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
