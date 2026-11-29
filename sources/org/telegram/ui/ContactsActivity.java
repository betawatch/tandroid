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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements v94, kp7, el6, q4d {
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
    public rv2 V;
    public String W;
    public ie X;
    public boolean Y;
    public boolean Z;
    public final w94 a;
    public final zj6 a0;
    public ov2 b;
    public moa b0;
    public v5b c;
    public String c0;
    public u99 d;
    public boolean d0;
    public ey6 e;
    public long e0;
    public v66 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public nv2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public moa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public br4 s;
    public boolean w;
    public y91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new w94(0, this, r53.h, 380L, 1.0f);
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
        this.a0 = new zj6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 19);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            ov2 ov2Var = this.b;
            ArrayList arrayList = ov2Var.O;
            ov2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((q46) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // q4d
    public final View R() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, el6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        u99 u99Var = this.d;
        return u99Var == null || u99Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.p6));
        hashSet.add(Integer.valueOf(brb.A6));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
        hashSet.add(Integer.valueOf(brb.m6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    public final void c0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !aec.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(jk.v(parentActivity, new iv2(this, (byte) 1)).a);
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
            fd4.g(e, true);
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
            eoa eoaVar = this.simpleActionBar;
            if (z) {
                eoaVar.setTitle(nd6.M0(2131745357, null));
            } else {
                eoaVar.setTitle(nd6.M0(this.K ? 2131747985 : 2131747992, null));
            }
        } else {
            this.simpleActionBar.setTitle(nd6.M0(2131751713, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        }
        this.simpleActionBar.s().c(100, R.drawable.msg_delete, hm.L(54.0f), nd6.M0(2131751531, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, b));
        loa v = this.simpleActionBar.v();
        moa a = v.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(nd6.M0(2131745508, null));
        moa moaVar = this.b0;
        moaVar.N();
        moaVar.C0 = new q20(this, b);
        byte b2 = 1;
        if (!this.K && !this.J) {
            moa a2 = v.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(nd6.M0(2131754887, null));
        }
        this.d = new u99(context, null);
        this.h = new nv2(this, context, this.a0, this.U, this.N, this.M);
        int i3 = 2;
        if (this.S != 0) {
            i2 = de2.y(3, getMessagesController().N0(Long.valueOf(this.S)));
        } else {
            if (this.R == 0) {
                i = 0;
                ov2 ov2Var = new ov2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
                this.b = ov2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                ov2Var.Y(i3, false);
                ov2 ov2Var2 = this.b;
                ov2Var2.N = 17.0f;
                ov2Var2.I = this.Z;
                y91 y91Var = new y91(b2, context, this);
                this.x = y91Var;
                this.fragmentView = y91Var;
                this.d.t1();
                asb.h(brb.a7, getResourceProvider(), this.x);
                xl4 xl4Var = new xl4(context, null);
                xl4Var.setViewType(29);
                xl4Var.x = false;
                v5b v5bVar = new v5b(context, xl4Var, 1, null);
                this.c = v5bVar;
                v5bVar.addView(xl4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(nd6.M0(2131747866, null));
                this.c.e.setText(nd6.M0(2131745503, null));
                this.x.addView(this.c, dve.d(-1, -1.0f, op7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                hd3 hd3Var = new hd3();
                hd3Var.C = false;
                hd3Var.n(150L);
                hd3Var.m = false;
                this.d.setItemAnimator(hd3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                u99 u99Var = this.d;
                v66 v66Var = new v66(1, false);
                this.f = v66Var;
                u99Var.setLayoutManager(v66Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new ey6(this.d, this.f);
                this.x.addView(this.d, dve.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                u99 u99Var2 = this.d;
                u99Var2.X1 = true;
                u99Var2.Y1 = false;
                u99Var2.setOnItemClickListener(new wh((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new lv2(this));
                this.d.setOnScrollListener(new pv2(this));
                if (!this.K && !this.J) {
                    br4 br4Var = new br4(this.resourceProvider, context, false);
                    this.s = br4Var;
                    this.x.addView(br4Var, br4.b());
                    this.s.setOnClickListener(new l81(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(nd6.M0(2131751650, null));
                }
                str = this.W;
                if (str != null) {
                    eoa eoaVar2 = this.simpleActionBar;
                    if (eoaVar2.G(true, false)) {
                        eoaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                g0();
                setBulletinDelegate(new s20(this, b));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                lv2 lv2Var = new lv2(this);
                WeakHashMap weakHashMap = lkc.a;
                dkc.i(view, lv2Var);
                return this.fragmentView;
            }
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.R));
            i2 = (!de2.y(3, N0) || de2.t0(N0)) ? 0 : 2;
        }
        i = i2;
        ov2 ov2Var3 = new ov2(this, context, this.F ? 1 : 0, this.G, this.a0, i);
        this.b = ov2Var3;
        if (this.n != null) {
        }
        ov2Var3.Y(i3, false);
        ov2 ov2Var22 = this.b;
        ov2Var22.N = 17.0f;
        ov2Var22.I = this.Z;
        y91 y91Var2 = new y91(b2, context, this);
        this.x = y91Var2;
        this.fragmentView = y91Var2;
        this.d.t1();
        asb.h(brb.a7, getResourceProvider(), this.x);
        xl4 xl4Var2 = new xl4(context, null);
        xl4Var2.setViewType(29);
        xl4Var2.x = false;
        v5b v5bVar2 = new v5b(context, xl4Var2, 1, null);
        this.c = v5bVar2;
        v5bVar2.addView(xl4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(nd6.M0(2131747866, null));
        this.c.e.setText(nd6.M0(2131745503, null));
        this.x.addView(this.c, dve.d(-1, -1.0f, op7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        hd3 hd3Var2 = new hd3();
        hd3Var2.C = false;
        hd3Var2.n(150L);
        hd3Var2.m = false;
        this.d.setItemAnimator(hd3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        u99 u99Var3 = this.d;
        v66 v66Var2 = new v66(1, false);
        this.f = v66Var2;
        u99Var3.setLayoutManager(v66Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new ey6(this.d, this.f);
        this.x.addView(this.d, dve.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        u99 u99Var22 = this.d;
        u99Var22.X1 = true;
        u99Var22.Y1 = false;
        u99Var22.setOnItemClickListener(new wh((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new lv2(this));
        this.d.setOnScrollListener(new pv2(this));
        if (!this.K) {
            br4 br4Var2 = new br4(this.resourceProvider, context, false);
            this.s = br4Var2;
            this.x.addView(br4Var2, br4.b());
            this.s.setOnClickListener(new l81(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(nd6.M0(2131751650, null));
        }
        str = this.W;
        if (str != null) {
        }
        g0();
        setBulletinDelegate(new s20(this, b));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        lv2 lv2Var2 = new lv2(this);
        WeakHashMap weakHashMap2 = lkc.a;
        dkc.i(view2, lv2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        v5b v5bVar = this.c;
        if (v5bVar != null) {
            v5bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u99 u99Var;
        if (i == op7.N) {
            ov2 ov2Var = this.b;
            if (ov2Var != null) {
                if (!this.r) {
                    ov2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                aa9 adapter = this.d.getAdapter();
                nv2 nv2Var = this.h;
                if (adapter == nv2Var) {
                    nv2Var.G(this.c0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = op7.a0;
            int i4 = op7.s;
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
                op7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new zv1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = ye7.t5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (u99Var = this.d) != null) {
            int childCount = u99Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof xdc) {
                    ((xdc) childAt).i(intValue);
                }
            }
        }
        int i7 = ye7.t5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        hm.r(p1Var);
        hm.d3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        br4 br4Var = this.s;
        if (br4Var != null) {
            br4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    public final void f0() {
        ov2 ov2Var;
        br4 br4Var = this.s;
        if (br4Var == null || (ov2Var = this.b) == null) {
            return;
        }
        br4Var.e((!this.w || this.E || ov2Var.J) ? false : true, true);
    }

    public final void g0() {
        ov2 ov2Var = this.b;
        boolean z = ov2Var != null && ov2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(nd6.M0(z ? 2131745430 : 2131745508, null));
        this.n0 = z;
        this.o0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ib2 ib2Var = new ib2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new csb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.d6));
        }
        arrayList.add(new csb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.s8));
        arrayList.add(new csb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.l7));
        arrayList.add(new csb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.m7));
        arrayList.add(new csb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.n7));
        arrayList.add(new csb(this.d, 0, new Class[]{xdc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ib2Var, brb.n6));
        arrayList.add(new csb(this.d, 262148, new Class[]{tnb.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, brb.o6));
        br4 br4Var = this.s;
        if (br4Var != null) {
            arrayList.add(new csb(br4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.P9));
            arrayList.add(new csb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.Q9));
        }
        return arrayList;
    }

    public final void h0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.T == null) {
            rv2 rv2Var = this.V;
            if (rv2Var != null) {
                rv2Var.b(user);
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
                        d41.b0(this).t(nd6.M0(2131753069, null), null).j();
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = de2.w(4, N0);
                    ie ieVar = alertDialog$Builder.a;
                    if (w) {
                        ieVar.S = nd6.M0(2131754454, null);
                        ieVar.U = nd6.M0(2131754453, null);
                        alertDialog$Builder.j(nd6.M0(2131754459, null), new t82(this, user, str));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    } else {
                        ieVar.U = nd6.M0(2131752515, null);
                        alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                    }
                    showDialog(ieVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = nd6.M0(R.string.AppName, null);
            ie ieVar2 = alertDialog$Builder2.a;
            ieVar2.S = M0;
            byte b = 0;
            String b0 = nd6.b0(this.T, nec.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = te4.y(b0, "\n\n", nd6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                asb.X(editTextBoldCursor, brb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(brb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new qv2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            ieVar2.U = b0;
            alertDialog$Builder2.j(nd6.M0(2131747526, null), new kv2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(nd6.M0(2131752538, null), null);
            showDialog(ieVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int L = hm.L(24.0f);
                    marginLayoutParams.leftMargin = L;
                    marginLayoutParams.rightMargin = L;
                    marginLayoutParams.height = hm.L(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    public final void i0() {
        this.simpleActionBar.y();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            zj6 zj6Var = this.a0;
            if (i >= childCount) {
                zj6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof xdc) {
                xdc xdcVar = (xdc) childAt;
                if (zj6Var.h(xdcVar.getDialogId()) >= 0) {
                    xdcVar.c(false, true);
                }
            } else if (childAt instanceof rx8) {
                rx8 rx8Var = (rx8) childAt;
                if (zj6Var.h(rx8Var.getDialogId()) >= 0) {
                    rx8Var.y(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // el6
    public final k15 j() {
        return getBaseSimpleGlass().c();
    }

    public final /* synthetic */ void j0(int i) {
        ye7.g1().edit().putBoolean("askAboutContacts2", false).commit();
        op7.f(this.currentAccount).k(op7.S5, new Object[0]);
        this.Y = i != 0;
        if (i == 0) {
            return;
        }
        c0(false);
    }

    public final void k0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", rw2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void l0(View view, int i, int i2) {
        aa9 adapter = this.d.getAdapter();
        nv2 nv2Var = this.h;
        zj6 zj6Var = this.a0;
        if (adapter == nv2Var) {
            nv2Var.getClass();
            Object E = this.h.E(i2);
            if (!zj6Var.i() && (view instanceof rx8)) {
                rx8 rx8Var = (rx8) view;
                if (rx8Var.getUser() == null || !rx8Var.getUser().contact) {
                    return;
                }
                n0(rx8Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof ow2) {
                        ow2 ow2Var = (ow2) E;
                        jk.u(this, ow2Var.i, ow2Var.j, (String) ow2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (ye7.t1(this.currentAccount).y2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                xn7 xn7Var = new xn7(this, getParentActivity());
                xn7Var.I0(str, true);
                xn7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            nv2 nv2Var2 = this.h;
            int size = nv2Var2.d.size();
            int size2 = nv2Var2.I.size();
            ky9 ky9Var = nv2Var2.f;
            int size3 = ky9Var.e.size();
            int size4 = ky9Var.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                nh7.a0(this.currentAccount).n1(arrayList, null, false, true);
            }
            if (this.J) {
                h0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != aec.h(this.currentAccount).e()) {
                    this.L = true;
                    p0a.i(this.currentAccount).A(getParentActivity(), user);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof sw2)) {
            br4 br4Var = this.s;
            if (br4Var != null) {
                br4Var.performClick();
                return;
            }
            return;
        }
        if (!zj6Var.i() && (view instanceof xdc)) {
            n0((xdc) view);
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
                    p0a.i(this.currentAccount).A(getParentActivity(), user2);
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
            if (O instanceof ow2) {
                ArrayList arrayList2 = ((ow2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = nd6.M0(2131748828, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.U = M0;
                ieVar.S = nd6.M0(R.string.AppName, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), new t82((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                showDialog(ieVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new ka1(null));
                    return;
                }
                return;
            } else if (ye7.t1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new cu5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (ye7.t1(this.currentAccount).y2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                we5 we5Var = new we5(null);
                we5Var.d = j;
                presentFragment(we5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (ye7.t1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new le5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (ye7.t1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences f1 = ye7.f1();
            boolean z = f21.a;
            presentFragment(new u8(0));
            f1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void m0() {
        if (ye7.t1(this.currentAccount).y2()) {
            i5.b(this.currentAccount);
        } else {
            new xn7(this, getParentActivity()).show();
        }
    }

    public final void n0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof xdc;
        boolean z3 = true;
        zj6 zj6Var = this.a0;
        if (z2) {
            xdc xdcVar = (xdc) viewGroup;
            long dialogId = xdcVar.getDialogId();
            if (zj6Var.h(dialogId) >= 0) {
                zj6Var.l(dialogId);
                xdcVar.c(false, true);
            } else if (xdcVar.getCurrentObject() instanceof TLRPC.User) {
                zj6Var.k(dialogId, (TLRPC.User) xdcVar.getCurrentObject());
                xdcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof rx8)) {
                return;
            }
            rx8 rx8Var = (rx8) viewGroup;
            long dialogId2 = rx8Var.getDialogId();
            if (zj6Var.h(dialogId2) >= 0) {
                zj6Var.l(dialogId2);
                rx8Var.y(false, true);
            } else if (rx8Var.getUser() != null) {
                zj6Var.k(dialogId2, rx8Var.getUser());
                rx8Var.y(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.z()) {
            if (z) {
                hm.t1(this.fragmentView.findFocus());
                this.simpleActionBar.I(zj6Var.m(), false);
                this.simpleActionBar.M();
            }
            z3 = false;
        } else if (zj6Var.i()) {
            i0();
            return;
        }
        this.simpleActionBar.I(zj6Var.m(), z3);
    }

    @Override // q4d
    public final void o(t5d t5dVar) {
        this.m0 = t5dVar.a.f(8).d;
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.z()) {
            eoa eoaVar = this.simpleActionBar;
            if (!eoaVar.L) {
                return super.onBackPressed(z);
            }
            if (z) {
                eoaVar.p(true);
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
            ie ieVar = jk.v(parentActivity, new iv2(this, (byte) 0)).a;
            this.X = ieVar;
            showDialog(ieVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ie ieVar = this.X;
        if (ieVar == null || dialog != ieVar || getParentActivity() == null || !this.Y) {
            return;
        }
        c0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        op7.f(this.currentAccount).b(this, op7.N);
        op7.f(this.currentAccount).b(this, 2);
        op7.f(this.currentAccount).b(this, op7.a0);
        op7.f(this.currentAccount).b(this, op7.s);
        this.d0 = aec.h(this.currentAccount).V;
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
            this.r = rha.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? hm.L(72.0f) : 0;
        this.j0 = this.H ? hm.L(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.N);
        op7.f(this.currentAccount).n(this, 2);
        op7.f(this.currentAccount).n(this, op7.a0);
        op7.f(this.currentAccount).n(this, op7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        fh0.g(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        e0();
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.p(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        rw2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ye7.g1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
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
        ov2 ov2Var = this.b;
        if (ov2Var != null) {
            ov2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                u99 u99Var = this.d;
                if (u99Var != null) {
                    u99Var.z1();
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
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

    @Override // el6
    public final void u() {
        if (this.f.K0() < 15) {
            this.d.A0(0);
            return;
        }
        ey6 ey6Var = this.e;
        ey6Var.b = 1;
        ey6Var.m(0, 0, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // el6
    public final k15 z() {
        return getBaseSimpleGlass().d();
    }

    @Override // el6
    public final void F() {
    }

    @Override // q4d
    public final void P() {
    }

    @Override // q4d
    public final void v() {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
