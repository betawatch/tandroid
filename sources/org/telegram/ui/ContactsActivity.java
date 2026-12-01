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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements z94, jr7, lm6, b7d {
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
    public final aa4 a;
    public final gl6 a0;
    public mv2 b;
    public rqa b0;
    public z7b c;
    public String c0;
    public tb9 d;
    public boolean d0;
    public lz6 e;
    public long e0;
    public b86 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public lv2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public rqa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public yr4 s;
    public boolean w;
    public k91 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new aa4(0, this, q53.h, 380L, 1.0f);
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
        this.a0 = new gl6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // lm6
    public final h25 A() {
        return getBaseSimpleGlass().f();
    }

    @Override // b7d
    public final View R() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, lm6
    public final boolean W(MotionEvent motionEvent, boolean z) {
        tb9 tb9Var = this.d;
        return tb9Var == null || tb9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.p6));
        hashSet.add(Integer.valueOf(ctb.A6));
        hashSet.add(Integer.valueOf(ctb.z9));
        hashSet.add(Integer.valueOf(ctb.A9));
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !bgc.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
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
            ae4.g(e, true);
        }
    }

    public final void c0() {
        z7b z7bVar = this.c;
        if (z7bVar != null) {
            z7bVar.b(Math.max(this.l0 + this.i0, this.m0), false);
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
            kqa kqaVar = this.simpleActionBar;
            if (z) {
                kqaVar.setTitle(ve6.M0(2131745381, null));
            } else {
                kqaVar.setTitle(ve6.M0(this.K ? 2131748009 : 2131748016, null));
            }
        } else {
            this.simpleActionBar.setTitle(ve6.M0(2131751737, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        }
        this.simpleActionBar.A().c(100, R.drawable.msg_delete, gl.M(54.0f), ve6.M0(2131751555, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, b));
        qqa F = this.simpleActionBar.F();
        rqa a = F.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(ve6.M0(2131745532, null));
        rqa rqaVar = this.b0;
        rqaVar.N();
        byte b2 = 7;
        rqaVar.E0 = new b20(this, b2);
        byte b3 = 1;
        if (!this.K && !this.J) {
            rqa a2 = F.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(ve6.M0(2131754887, null));
        }
        this.d = new tb9(context, null);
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
                aub.h(ctb.a7, getResourceProvider(), this.x);
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setViewType(29);
                sm4Var.x = false;
                z7b z7bVar = new z7b(context, sm4Var, 1, null);
                this.c = z7bVar;
                z7bVar.addView(sm4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(ve6.M0(2131747890, null));
                this.c.e.setText(ve6.M0(2131745527, null));
                this.x.addView(this.c, uxe.d(-1, -1.0f, nr7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                fd3 fd3Var = new fd3();
                fd3Var.C = false;
                fd3Var.n(150L);
                fd3Var.m = false;
                this.d.setItemAnimator(fd3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                tb9 tb9Var = this.d;
                b86 b86Var = new b86(1, false);
                this.f = b86Var;
                tb9Var.setLayoutManager(b86Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new lz6(this.d, this.f);
                this.x.addView(this.d, uxe.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                tb9 tb9Var2 = this.d;
                tb9Var2.X1 = true;
                tb9Var2.Y1 = false;
                tb9Var2.setOnItemClickListener(new vg(this, i, b));
                this.d.setOnItemLongClickListener(new jv2(this));
                this.d.setOnScrollListener(new nv2(this));
                if (!this.K && !this.J) {
                    yr4 yr4Var = new yr4(this.resourceProvider, context, false);
                    this.s = yr4Var;
                    this.x.addView(yr4Var, yr4.b());
                    this.s.setOnClickListener(new f91(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(ve6.M0(2131751674, null));
                }
                str = this.W;
                if (str != null) {
                    kqa kqaVar2 = this.simpleActionBar;
                    if (kqaVar2.V(true, false)) {
                        kqaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                f0();
                setBulletinDelegate(new fy(this, b2));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                jv2 jv2Var = new jv2(this);
                WeakHashMap weakHashMap = lmc.a;
                dmc.i(view, jv2Var);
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
        aub.h(ctb.a7, getResourceProvider(), this.x);
        sm4 sm4Var2 = new sm4(context, null);
        sm4Var2.setViewType(29);
        sm4Var2.x = false;
        z7b z7bVar2 = new z7b(context, sm4Var2, 1, null);
        this.c = z7bVar2;
        z7bVar2.addView(sm4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(ve6.M0(2131747890, null));
        this.c.e.setText(ve6.M0(2131745527, null));
        this.x.addView(this.c, uxe.d(-1, -1.0f, nr7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        fd3 fd3Var2 = new fd3();
        fd3Var2.C = false;
        fd3Var2.n(150L);
        fd3Var2.m = false;
        this.d.setItemAnimator(fd3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        tb9 tb9Var3 = this.d;
        b86 b86Var2 = new b86(1, false);
        this.f = b86Var2;
        tb9Var3.setLayoutManager(b86Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new lz6(this.d, this.f);
        this.x.addView(this.d, uxe.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        tb9 tb9Var22 = this.d;
        tb9Var22.X1 = true;
        tb9Var22.Y1 = false;
        tb9Var22.setOnItemClickListener(new vg(this, i, b));
        this.d.setOnItemLongClickListener(new jv2(this));
        this.d.setOnScrollListener(new nv2(this));
        if (!this.K) {
            yr4 yr4Var2 = new yr4(this.resourceProvider, context, false);
            this.s = yr4Var2;
            this.x.addView(yr4Var2, yr4.b());
            this.s.setOnClickListener(new f91(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().H(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(ve6.M0(2131751674, null));
        }
        str = this.W;
        if (str != null) {
        }
        f0();
        setBulletinDelegate(new fy(this, b2));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        jv2 jv2Var2 = new jv2(this);
        WeakHashMap weakHashMap2 = lmc.a;
        dmc.i(view2, jv2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        yr4 yr4Var = this.s;
        if (yr4Var != null) {
            yr4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tb9 tb9Var;
        if (i == nr7.N) {
            mv2 mv2Var = this.b;
            if (mv2Var != null) {
                if (!this.r) {
                    mv2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                bc9 adapter = this.d.getAdapter();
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
            int i3 = nr7.a0;
            int i4 = nr7.s;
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
                nr7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new ov1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = fg7.s5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (tb9Var = this.d) != null) {
            int childCount = tb9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof yfc) {
                    ((yfc) childAt).i(intValue);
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
        mv2 mv2Var;
        yr4 yr4Var = this.s;
        if (yr4Var == null || (mv2Var = this.b) == null) {
            return;
        }
        yr4Var.e((!this.w || this.E || mv2Var.J) ? false : true, true);
    }

    public final void f0() {
        mv2 mv2Var = this.b;
        boolean z = mv2Var != null && mv2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(ve6.M0(z ? 2131745454 : 2131745532, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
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
                        p31.b0(this).t(ve6.M0(2131753093, null), null).j();
                        return;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = ae2.w(4, M0);
                    hd hdVar = alertDialog$Builder.a;
                    if (w) {
                        hdVar.S = ve6.M0(2131754454, null);
                        hdVar.U = ve6.M0(2131754453, null);
                        alertDialog$Builder.j(ve6.M0(2131754459, null), new r82(this, user, str));
                        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    } else {
                        hdVar.U = ve6.M0(2131752539, null);
                        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                    }
                    showDialog(hdVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = ve6.M0(R.string.AppName, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            byte b = 0;
            String b0 = ve6.b0(this.T, ogc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = sw6.o(b0, "\n\n", ve6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                aub.X(editTextBoldCursor, ctb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(ctb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new ov2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            hdVar2.U = b0;
            alertDialog$Builder2.j(ve6.M0(2131747550, null), new iv2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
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

    @Override // org.telegram.ui.ActionBar.e
    public final tb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        fb2 fb2Var = new fb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new cub(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        }
        arrayList.add(new cub(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l7));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.m7));
        arrayList.add(new cub(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.n7));
        arrayList.add(new cub(this.d, 0, new Class[]{yfc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, fb2Var, ctb.n6));
        arrayList.add(new cub(this.d, 262148, new Class[]{vpb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.o6));
        yr4 yr4Var = this.s;
        if (yr4Var != null) {
            arrayList.add(new cub(yr4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.P9));
            arrayList.add(new cub(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            gl6 gl6Var = this.a0;
            if (i >= childCount) {
                gl6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof yfc) {
                yfc yfcVar = (yfc) childAt;
                if (gl6Var.h(yfcVar.getDialogId()) >= 0) {
                    yfcVar.c(false, true);
                }
            } else if (childAt instanceof tz8) {
                tz8 tz8Var = (tz8) childAt;
                if (gl6Var.h(tz8Var.getDialogId()) >= 0) {
                    tz8Var.x(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void i0(int i) {
        fg7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        nr7.f(this.currentAccount).k(nr7.S5, new Object[0]);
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

    @Override // lm6
    public final h25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", pw2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        bc9 adapter = this.d.getAdapter();
        lv2 lv2Var = this.h;
        gl6 gl6Var = this.a0;
        if (adapter == lv2Var) {
            lv2Var.getClass();
            Object E = this.h.E(i2);
            if (!gl6Var.i() && (view instanceof tz8)) {
                tz8 tz8Var = (tz8) view;
                if (tz8Var.getUser() == null || !tz8Var.getUser().contact) {
                    return;
                }
                m0(tz8Var);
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
            l0a l0aVar = lv2Var2.f;
            int size3 = l0aVar.e.size();
            int size4 = l0aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().j4(arrayList, false);
                vi7.a0(this.currentAccount).n1(arrayList, null, false, true);
            }
            if (this.J) {
                g0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != bgc.h(this.currentAccount).e()) {
                    this.L = true;
                    q2a.i(this.currentAccount).A(getParentActivity(), user);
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
            yr4 yr4Var = this.s;
            if (yr4Var != null) {
                yr4Var.performClick();
                return;
            }
            return;
        }
        if (!gl6Var.i() && (view instanceof yfc)) {
            m0((yfc) view);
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
                    q2a.i(this.currentAccount).A(getParentActivity(), user2);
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
                String M0 = ve6.M0(2131748852, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.U = M0;
                hdVar.S = ve6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ve6.M0(2131747550, null), new r82((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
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
                presentFragment(new jv5());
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
                dg5 dg5Var = new dg5(null);
                dg5Var.d = j;
                presentFragment(dg5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new sf5(new Bundle()), false);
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

    public final void l0() {
        if (fg7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new ep7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof yfc;
        boolean z3 = true;
        gl6 gl6Var = this.a0;
        if (z2) {
            yfc yfcVar = (yfc) viewGroup;
            long dialogId = yfcVar.getDialogId();
            if (gl6Var.h(dialogId) >= 0) {
                gl6Var.l(dialogId);
                yfcVar.c(false, true);
            } else if (yfcVar.getCurrentObject() instanceof TLRPC.User) {
                gl6Var.k(dialogId, (TLRPC.User) yfcVar.getCurrentObject());
                yfcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof tz8)) {
                return;
            }
            tz8 tz8Var = (tz8) viewGroup;
            long dialogId2 = tz8Var.getDialogId();
            if (gl6Var.h(dialogId2) >= 0) {
                gl6Var.l(dialogId2);
                tz8Var.x(false, true);
            } else if (tz8Var.getUser() != null) {
                gl6Var.k(dialogId2, tz8Var.getUser());
                tz8Var.x(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.N()) {
            if (z) {
                gl.u1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(gl6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (gl6Var.i()) {
            h0();
            return;
        }
        this.simpleActionBar.Z(gl6Var.m(), z3);
    }

    @Override // b7d
    public final void o(e8d e8dVar) {
        this.m0 = e8dVar.a.f(8).d;
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            kqa kqaVar = this.simpleActionBar;
            if (!kqaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                kqaVar.x(true);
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
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        nr7.f(this.currentAccount).b(this, nr7.N);
        nr7.f(this.currentAccount).b(this, 2);
        nr7.f(this.currentAccount).b(this, nr7.a0);
        nr7.f(this.currentAccount).b(this, nr7.s);
        this.d0 = bgc.h(this.currentAccount).V;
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
            this.r = vja.H0;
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
        nr7.f(this.currentAccount).n(this, nr7.N);
        nr7.f(this.currentAccount).n(this, 2);
        nr7.f(this.currentAccount).n(this, nr7.a0);
        nr7.f(this.currentAccount).n(this, nr7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        pg0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.x(true);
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
                            ae4.g(e, true);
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
                tb9 tb9Var = this.d;
                if (tb9Var != null) {
                    tb9Var.D1();
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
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

    @Override // lm6
    public final void u() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        lz6 lz6Var = this.e;
        lz6Var.b = 1;
        lz6Var.n(0, 0, false, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            mv2 mv2Var = this.b;
            ArrayList arrayList = mv2Var.O;
            mv2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((w56) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // b7d
    public final void P() {
    }

    @Override // b7d
    public final void w() {
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
