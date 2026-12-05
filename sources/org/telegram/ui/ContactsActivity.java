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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements sa4, nt7, pn6, q9d {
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
    public qd X;
    public boolean Y;
    public boolean Z;
    public final ta4 a;
    public final lm6 a0;
    public fw2 b;
    public usa b0;
    public gab c;
    public String c0;
    public td9 d;
    public boolean d0;
    public p07 e;
    public long e0;
    public g96 f;
    public ViewPropertyAnimator f0;
    public boolean g0;
    public ew2 h;
    public final p1 h0;
    public int i0;
    public int j0;
    public float k0;
    public int l0;
    public int m0;
    public usa n;
    public boolean n0;
    public boolean o0;
    public int phonebookRow;
    public boolean r;
    public at4 s;
    public boolean w;
    public x91 x;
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
        this.a0 = new lm6();
        this.d0 = true;
        this.h0 = new p1(this, (byte) 21);
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            fw2 fw2Var = this.b;
            ArrayList arrayList = fw2Var.O;
            fw2Var.M = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((a76) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // pn6
    public final k35 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // q9d
    public final View S() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, pn6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        td9 td9Var = this.d;
        return td9Var == null || td9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.p6));
        hashSet.add(Integer.valueOf(lvb.A6));
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.A9));
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.m6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    public final void b0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !nic.h(this.currentAccount).V || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.Y) {
            showDialog(rj.v(parentActivity, new zv2(this, (byte) 1)).a);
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
            ef4.g(e, true);
        }
    }

    public final void c0() {
        gab gabVar = this.c;
        if (gabVar != null) {
            gabVar.b(Math.max(this.l0 + this.i0, this.m0), false);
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
            nsa nsaVar = this.simpleActionBar;
            if (z) {
                nsaVar.setTitle(ag6.M0(2131745333, null));
            } else {
                nsaVar.setTitle(ag6.M0(this.K ? 2131748006 : 2131748013, null));
            }
        } else {
            this.simpleActionBar.setTitle(ag6.M0(2131751737, null));
        }
        if (!this.H) {
            this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        }
        this.simpleActionBar.z().c(100, R.drawable.msg_delete, pl.M(54.0f), ag6.M0(2131751555, null));
        byte b = 6;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fp2(this, b));
        tsa D = this.simpleActionBar.D();
        usa a = D.a(0, R.drawable.outline_header_search);
        this.b0 = a;
        a.setContentDescription(ag6.M0(2131745484, null));
        usa usaVar = this.b0;
        usaVar.N();
        byte b2 = 7;
        usaVar.E0 = new p20(this, b2);
        byte b3 = 1;
        if (!this.K && !this.J) {
            usa a2 = D.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(ag6.M0(2131754887, null));
        }
        this.d = new td9(context, null);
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
                x91 x91Var = new x91(b3, context, this);
                this.x = x91Var;
                this.fragmentView = x91Var;
                this.d.x1();
                jwb.h(lvb.a7, getResourceProvider(), this.x);
                vn4 vn4Var = new vn4(context, null);
                vn4Var.setViewType(29);
                vn4Var.x = false;
                gab gabVar = new gab(context, vn4Var, 1, null);
                this.c = gabVar;
                gabVar.addView(vn4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(ag6.M0(2131747845, null));
                this.c.e.setText(ag6.M0(2131745479, null));
                this.x.addView(this.c, j0f.d(-1, -1.0f, rt7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                yd3 yd3Var = new yd3();
                yd3Var.C = false;
                yd3Var.n(150L);
                yd3Var.m = false;
                this.d.setItemAnimator(yd3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                td9 td9Var = this.d;
                g96 g96Var = new g96(1, false);
                this.f = g96Var;
                td9Var.setLayoutManager(g96Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new p07(this.d, this.f);
                this.x.addView(this.d, j0f.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                td9 td9Var2 = this.d;
                td9Var2.X1 = true;
                td9Var2.Y1 = false;
                td9Var2.setOnItemClickListener(new eh(this, i, b));
                this.d.setOnItemLongClickListener(new cw2(this));
                this.d.setOnScrollListener(new gw2(this));
                if (!this.K && !this.J) {
                    at4 at4Var = new at4(this.resourceProvider, context, false);
                    this.s = at4Var;
                    this.x.addView(at4Var, at4.b());
                    this.s.setOnClickListener(new s91(this, (byte) 21));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(ag6.M0(2131751674, null));
                }
                str = this.W;
                if (str != null) {
                    nsa nsaVar2 = this.simpleActionBar;
                    if (nsaVar2.U(true, false)) {
                        nsaVar2.setSearchFieldText(str);
                    }
                    this.W = null;
                }
                f0();
                setBulletinDelegate(new ty(this, b2));
                launchActivity = LaunchActivity.H1;
                if (launchActivity != null) {
                    launchActivity.g1.d.add(this);
                }
                View view = this.fragmentView;
                cw2 cw2Var = new cw2(this);
                WeakHashMap weakHashMap = zoc.a;
                roc.i(view, cw2Var);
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
        x91 x91Var2 = new x91(b3, context, this);
        this.x = x91Var2;
        this.fragmentView = x91Var2;
        this.d.x1();
        jwb.h(lvb.a7, getResourceProvider(), this.x);
        vn4 vn4Var2 = new vn4(context, null);
        vn4Var2.setViewType(29);
        vn4Var2.x = false;
        gab gabVar2 = new gab(context, vn4Var2, 1, null);
        this.c = gabVar2;
        gabVar2.addView(vn4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(ag6.M0(2131747845, null));
        this.c.e.setText(ag6.M0(2131745479, null));
        this.x.addView(this.c, j0f.d(-1, -1.0f, rt7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        yd3 yd3Var2 = new yd3();
        yd3Var2.C = false;
        yd3Var2.n(150L);
        yd3Var2.m = false;
        this.d.setItemAnimator(yd3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        td9 td9Var3 = this.d;
        g96 g96Var2 = new g96(1, false);
        this.f = g96Var2;
        td9Var3.setLayoutManager(g96Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new p07(this.d, this.f);
        this.x.addView(this.d, j0f.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        td9 td9Var22 = this.d;
        td9Var22.X1 = true;
        td9Var22.Y1 = false;
        td9Var22.setOnItemClickListener(new eh(this, i, b));
        this.d.setOnItemLongClickListener(new cw2(this));
        this.d.setOnScrollListener(new gw2(this));
        if (!this.K) {
            at4 at4Var2 = new at4(this.resourceProvider, context, false);
            this.s = at4Var2;
            this.x.addView(at4Var2, at4.b());
            this.s.setOnClickListener(new s91(this, (byte) 21));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(ag6.M0(2131751674, null));
        }
        str = this.W;
        if (str != null) {
        }
        f0();
        setBulletinDelegate(new ty(this, b2));
        launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        cw2 cw2Var2 = new cw2(this);
        WeakHashMap weakHashMap2 = zoc.a;
        roc.i(view2, cw2Var2);
        return this.fragmentView;
    }

    public final void d0() {
        at4 at4Var = this.s;
        if (at4Var != null) {
            at4Var.setTranslationY(((-this.l0) - this.j0) - this.k0);
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        td9 td9Var;
        if (i == rt7.N) {
            fw2 fw2Var = this.b;
            if (fw2Var != null) {
                if (!this.r) {
                    fw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                yd9 adapter = this.d.getAdapter();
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
            int i3 = rt7.c0;
            int i4 = rt7.s;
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
                rt7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new bw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = kh7.u5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (td9Var = this.d) != null) {
            int childCount = td9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof kic) {
                    ((kic) childAt).i(intValue);
                }
            }
        }
        int i7 = kh7.u5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.g0) {
            return;
        }
        this.g0 = true;
        p1 p1Var = this.h0;
        pl.r(p1Var);
        pl.f3(p1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.H;
    }

    public final void e0() {
        fw2 fw2Var;
        at4 at4Var = this.s;
        if (at4Var == null || (fw2Var = this.b) == null) {
            return;
        }
        at4Var.e((!this.w || this.E || fw2Var.J) ? false : true, true);
    }

    public final void f0() {
        fw2 fw2Var = this.b;
        boolean z = fw2Var != null && fw2Var.J;
        if (this.n0 == z && this.o0) {
            return;
        }
        this.b0.setSearchFieldHint(ag6.M0(z ? 2131745406 : 2131745484, null));
        this.n0 = z;
        this.o0 = true;
    }

    public final void g0(TLRPC.User user, boolean z, String str) {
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
                        c41.b0(this).t(ag6.M0(2131753093, null), null).j();
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                if (this.R != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.R));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = ne2.w(4, M0);
                    qd qdVar = alertDialog$Builder.a;
                    if (w) {
                        qdVar.S = ag6.M0(2131754454, null);
                        qdVar.U = ag6.M0(2131754453, null);
                        alertDialog$Builder.j(ag6.M0(2131754459, null), new e92(this, user, str));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                    } else {
                        qdVar.U = ag6.M0(2131752539, null);
                        alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                    }
                    showDialog(qdVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = ag6.M0(R.string.AppName, null);
            qd qdVar2 = alertDialog$Builder2.a;
            qdVar2.S = M02;
            byte b = 0;
            String b0 = ag6.b0(this.T, bjc.r(user));
            if (user.bot || !this.O) {
                editTextBoldCursor = null;
            } else {
                b0 = wx6.o(b0, "\n\n", ag6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                jwb.X(editTextBoldCursor, lvb.j5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(lvb.T(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new hw2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            qdVar2.U = b0;
            alertDialog$Builder2.j(ag6.M0(2131747505, null), new bw2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(ag6.M0(2131752562, null), null);
            showDialog(qdVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = pl.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = pl.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        sb2 sb2Var = new sb2(this, (byte) 3);
        if (!this.H) {
            arrayList.add(new lwb(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.d6));
        }
        arrayList.add(new lwb(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.s8));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.l7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.m7));
        arrayList.add(new lwb(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.n7));
        arrayList.add(new lwb(this.d, 0, new Class[]{kic.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, sb2Var, lvb.n6));
        arrayList.add(new lwb(this.d, 262148, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, lvb.o6));
        at4 at4Var = this.s;
        if (at4Var != null) {
            arrayList.add(new lwb(at4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.P9));
            arrayList.add(new lwb(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.Q9));
        }
        return arrayList;
    }

    public final void h0() {
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            lm6 lm6Var = this.a0;
            if (i >= childCount) {
                lm6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof kic) {
                kic kicVar = (kic) childAt;
                if (lm6Var.h(kicVar.getDialogId()) >= 0) {
                    kicVar.c(false, true);
                }
            } else if (childAt instanceof t19) {
                t19 t19Var = (t19) childAt;
                if (lm6Var.h(t19Var.getDialogId()) >= 0) {
                    t19Var.w(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void i0(int i) {
        kh7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        rt7.f(this.currentAccount).k(rt7.U5, new Object[0]);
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

    @Override // pn6
    public final k35 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", ix2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void k0(View view, int i, int i2) {
        yd9 adapter = this.d.getAdapter();
        ew2 ew2Var = this.h;
        lm6 lm6Var = this.a0;
        if (adapter == ew2Var) {
            ew2Var.getClass();
            Object E = this.h.E(i2);
            if (!lm6Var.i() && (view instanceof t19)) {
                t19 t19Var = (t19) view;
                if (t19Var.getUser() == null || !t19Var.getUser().contact) {
                    return;
                }
                m0(t19Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof fx2) {
                        fx2 fx2Var = (fx2) E;
                        rj.u(this, fx2Var.i, fx2Var.j, (String) fx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (kh7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                eq7 eq7Var = new eq7(this, getParentActivity());
                eq7Var.C0(str, true);
                eq7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            ew2 ew2Var2 = this.h;
            int size = ew2Var2.d.size();
            int size2 = ew2Var2.I.size();
            j2a j2aVar = ew2Var2.f;
            int size3 = j2aVar.e.size();
            int size4 = j2aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                ak7.a0(this.currentAccount).o1(arrayList, null, false, true);
            }
            if (this.J) {
                g0(user, true, null);
                return;
            }
            if (this.K) {
                if (user.id != nic.h(this.currentAccount).e()) {
                    this.L = true;
                    p4a.i(this.currentAccount).A(getParentActivity(), user);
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
            at4 at4Var = this.s;
            if (at4Var != null) {
                at4Var.performClick();
                return;
            }
            return;
        }
        if (!lm6Var.i() && (view instanceof kic)) {
            m0((kic) view);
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
                    p4a.i(this.currentAccount).A(getParentActivity(), user2);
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
                String M0 = ag6.M0(2131748852, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.U = M0;
                qdVar.S = ag6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ag6.M0(2131747505, null), new e92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                showDialog(qdVar);
                return;
            }
            return;
        }
        if (this.G) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new ja1(null));
                    return;
                }
                return;
            } else if (kh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new mw5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (kh7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.S;
                if (j == 0) {
                    j = this.R;
                }
                fh5 fh5Var = new fh5(null);
                fh5Var.d = j;
                presentFragment(fh5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (kh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new ug5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (kh7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = kh7.e1();
            boolean z = e21.a;
            presentFragment(new v8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void l0() {
        if (kh7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new eq7(this, getParentActivity()).show();
        }
    }

    public final void m0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof kic;
        boolean z3 = true;
        lm6 lm6Var = this.a0;
        if (z2) {
            kic kicVar = (kic) viewGroup;
            long dialogId = kicVar.getDialogId();
            if (lm6Var.h(dialogId) >= 0) {
                lm6Var.l(dialogId);
                kicVar.c(false, true);
            } else if (kicVar.getCurrentObject() instanceof TLRPC.User) {
                lm6Var.k(dialogId, (TLRPC.User) kicVar.getCurrentObject());
                kicVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof t19)) {
                return;
            }
            t19 t19Var = (t19) viewGroup;
            long dialogId2 = t19Var.getDialogId();
            if (lm6Var.h(dialogId2) >= 0) {
                lm6Var.l(dialogId2);
                t19Var.w(false, true);
            } else if (t19Var.getUser() != null) {
                lm6Var.k(dialogId2, t19Var.getUser());
                t19Var.w(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                pl.v1(this.fragmentView.findFocus());
                this.simpleActionBar.Y(lm6Var.m(), false);
                this.simpleActionBar.f0();
            }
            z3 = false;
        } else if (lm6Var.i()) {
            h0();
            return;
        }
        this.simpleActionBar.Y(lm6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            nsa nsaVar = this.simpleActionBar;
            if (!nsaVar.N) {
                return super.onBackPressed(z);
            }
            if (z) {
                nsaVar.w(true);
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
            qd qdVar = rj.v(parentActivity, new zv2(this, (byte) 0)).a;
            this.X = qdVar;
            showDialog(qdVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        qd qdVar = this.X;
        if (qdVar == null || dialog != qdVar || getParentActivity() == null || !this.Y) {
            return;
        }
        b0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        rt7.f(this.currentAccount).b(this, rt7.N);
        rt7.f(this.currentAccount).b(this, 2);
        rt7.f(this.currentAccount).b(this, rt7.c0);
        rt7.f(this.currentAccount).b(this, rt7.s);
        this.d0 = nic.h(this.currentAccount).V;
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
            this.r = tla.G0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.i0 = this.H ? pl.M(72.0f) : 0;
        this.j0 = this.H ? pl.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rt7.f(this.currentAccount).n(this, rt7.N);
        rt7.f(this.currentAccount).n(this, 2);
        rt7.f(this.currentAccount).n(this, rt7.c0);
        rt7.f(this.currentAccount).n(this, rt7.s);
        this.V = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.l0 = i4;
        dh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.i0);
        d0();
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nsa nsaVar = this.simpleActionBar;
        if (nsaVar != null) {
            nsaVar.w(true);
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
                    SharedPreferences.Editor edit = kh7.f1().edit();
                    this.Y = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.e0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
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
                td9 td9Var = this.d;
                if (td9Var != null) {
                    td9Var.D1();
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        } catch (Exception e2) {
            ef4.g(e2, true);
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

    @Override // q9d
    public final void p(tad tadVar) {
        this.m0 = tadVar.a.f(8).d;
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // pn6
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.C0(0);
            return;
        }
        p07 p07Var = this.e;
        p07Var.b = 1;
        p07Var.n(0, 0, false, false);
    }

    @Override // pn6
    public final void G() {
    }

    @Override // q9d
    public final void Q() {
    }

    @Override // q9d
    public final void w() {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
