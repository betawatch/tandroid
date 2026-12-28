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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements kc4, uv7, cq6, dzf {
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
    public jw2 Y;
    public String Z;
    public final lc4 a;
    public ze a0;
    public hw2 b;
    public boolean b0;
    public zab c;
    public boolean c0;
    public kf9 d;
    public final xo6 d0;
    public m27 e;
    public tta e0;
    public tb6 f;
    public String f0;
    public boolean g0;
    public gw2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public tta n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public qu4 s;
    public boolean w;
    public pa1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new lc4(0, this, h63.h, 380L, 1.0f);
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
        this.d0 = new xo6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    @Override // cq6
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            hw2 hw2Var = this.b;
            ArrayList arrayList = hw2Var.R;
            hw2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((o96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // dzf
    public final View Y() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.j6));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.g6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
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
            mta mtaVar = this.simpleActionBar;
            if (z) {
                mtaVar.setTitle(ki6.M0(2131745217, null));
            } else {
                mtaVar.setTitle(ki6.M0(this.N ? 2131747897 : 2131747904, null));
            }
        } else {
            this.simpleActionBar.setTitle(ki6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, nm.M(54.0f), ki6.M0(2131751521, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, b));
        sta E = this.simpleActionBar.E();
        tta a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(ki6.M0(2131745374, null));
        tta ttaVar = this.e0;
        ttaVar.N();
        ttaVar.H0 = new s30(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            tta a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(ki6.M0(2131754887, null));
        }
        this.d = new kf9(context, null);
        this.h = new gw2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = pe2.y(3, getMessagesController().O0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                hw2 hw2Var = new hw2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = hw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                hw2Var.Y(i3, false);
                hw2 hw2Var2 = this.b;
                hw2Var2.Q = 17.0f;
                hw2Var2.L = this.c0;
                pa1 pa1Var = new pa1(b2, context, this);
                this.x = pa1Var;
                this.fragmentView = pa1Var;
                this.d.z1();
                cke.h(aje.U6, getResourceProvider(), this.x);
                kp4 kp4Var = new kp4(context, null);
                kp4Var.setViewType(29);
                kp4Var.x = false;
                zab zabVar = new zab(context, kp4Var, 1, null);
                this.c = zabVar;
                zabVar.addView(kp4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(ki6.M0(2131747736, null));
                this.c.e.setText(ki6.M0(2131745369, null));
                this.x.addView(this.c, nqh.d(-1, -1.0f, yv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                qe3 qe3Var = new qe3();
                qe3Var.C = false;
                qe3Var.n(150L);
                qe3Var.m = false;
                this.d.setItemAnimator(qe3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                kf9 kf9Var = this.d;
                tb6 tb6Var = new tb6(1, false);
                this.f = tb6Var;
                kf9Var.setLayoutManager(tb6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new m27(this.d, this.f);
                this.x.addView(this.d, nqh.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                kf9 kf9Var2 = this.d;
                kf9Var2.a2 = true;
                kf9Var2.b2 = false;
                kf9Var2.setOnItemClickListener(new oi((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new fw2(this));
                this.d.setOnScrollListener(new iw2(this));
                if (!this.N && !this.M) {
                    qu4 qu4Var = new qu4(this.resourceProvider, context, false);
                    this.s = qu4Var;
                    this.x.addView(qu4Var, qu4.b());
                    this.s.setOnClickListener(new o81(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(ki6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    mta mtaVar2 = this.simpleActionBar;
                    if (mtaVar2.V(true, false)) {
                        mtaVar2.setSearchFieldText(str);
                    }
                    this.Z = null;
                }
                n0();
                setBulletinDelegate(new tz(this, (byte) 8));
                launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.j1.d.add(this);
                }
                View view = this.fragmentView;
                fw2 fw2Var = new fw2(this);
                WeakHashMap weakHashMap = fef.a;
                xdf.i(view, fw2Var);
                return this.fragmentView;
            }
            tub O0 = getMessagesController().O0(Long.valueOf(this.U));
            i2 = (!pe2.y(3, O0) || pe2.t0(O0)) ? 0 : 2;
        }
        i = i2;
        hw2 hw2Var3 = new hw2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = hw2Var3;
        if (this.n != null) {
        }
        hw2Var3.Y(i3, false);
        hw2 hw2Var22 = this.b;
        hw2Var22.Q = 17.0f;
        hw2Var22.L = this.c0;
        pa1 pa1Var2 = new pa1(b2, context, this);
        this.x = pa1Var2;
        this.fragmentView = pa1Var2;
        this.d.z1();
        cke.h(aje.U6, getResourceProvider(), this.x);
        kp4 kp4Var2 = new kp4(context, null);
        kp4Var2.setViewType(29);
        kp4Var2.x = false;
        zab zabVar2 = new zab(context, kp4Var2, 1, null);
        this.c = zabVar2;
        zabVar2.addView(kp4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(ki6.M0(2131747736, null));
        this.c.e.setText(ki6.M0(2131745369, null));
        this.x.addView(this.c, nqh.d(-1, -1.0f, yv7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        qe3 qe3Var2 = new qe3();
        qe3Var2.C = false;
        qe3Var2.n(150L);
        qe3Var2.m = false;
        this.d.setItemAnimator(qe3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        kf9 kf9Var3 = this.d;
        tb6 tb6Var2 = new tb6(1, false);
        this.f = tb6Var2;
        kf9Var3.setLayoutManager(tb6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new m27(this.d, this.f);
        this.x.addView(this.d, nqh.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        kf9 kf9Var22 = this.d;
        kf9Var22.a2 = true;
        kf9Var22.b2 = false;
        kf9Var22.setOnItemClickListener(new oi((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new fw2(this));
        this.d.setOnScrollListener(new iw2(this));
        if (!this.N) {
            qu4 qu4Var2 = new qu4(this.resourceProvider, context, false);
            this.s = qu4Var2;
            this.x.addView(qu4Var2, qu4.b());
            this.s.setOnClickListener(new o81(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(ki6.M0(2131751640, null));
        }
        str = this.Z;
        if (str != null) {
        }
        n0();
        setBulletinDelegate(new tz(this, (byte) 8));
        launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        fw2 fw2Var2 = new fw2(this);
        WeakHashMap weakHashMap2 = fef.a;
        xdf.i(view2, fw2Var2);
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kf9 kf9Var;
        if (i == yv7.N) {
            hw2 hw2Var = this.b;
            if (hw2Var != null) {
                if (!this.r) {
                    hw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                of9 adapter = this.d.getAdapter();
                gw2 gw2Var = this.h;
                if (adapter == gw2Var) {
                    gw2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = yv7.c0;
            int i4 = yv7.s;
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
                yv7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new yv1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = gj7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (kf9Var = this.d) != null) {
            int childCount = kf9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof y5f) {
                    ((y5f) childAt).i(intValue);
                }
            }
        }
        int i7 = gj7.A5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.j0) {
            return;
        }
        this.j0 = true;
        o1 o1Var = this.k0;
        nm.r(o1Var);
        nm.i3(o1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override // org.telegram.ui.ActionBar.e, cq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        kf9 kf9Var = this.d;
        return kf9Var == null || kf9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        yb2 yb2Var = new yb2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new eke(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        }
        arrayList.add(new eke(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.g7));
        arrayList.add(new eke(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.h7));
        arrayList.add(new eke(this.d, 0, new Class[]{y5f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, yb2Var, aje.h6));
        arrayList.add(new eke(this.d, 262148, new Class[]{tfe.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, aje.i6));
        qu4 qu4Var = this.s;
        if (qu4Var != null) {
            arrayList.add(new eke(qu4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.J9));
            arrayList.add(new eke(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K9));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !b6f.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(qk.v(parentActivity, new cw2(this, (byte) 1)).a);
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
            tg4.g(e, true);
        }
    }

    @Override // cq6
    public final d75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        zab zabVar = this.c;
        if (zabVar != null) {
            zabVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        qu4 qu4Var = this.s;
        if (qu4Var != null) {
            qu4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        hw2 hw2Var;
        qu4 qu4Var = this.s;
        if (qu4Var == null || (hw2Var = this.b) == null) {
            return;
        }
        qu4Var.e((!this.w || this.H || hw2Var.M) ? false : true, true);
    }

    public final void n0() {
        hw2 hw2Var = this.b;
        boolean z = hw2Var != null && hw2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(ki6.M0(z ? 2131745296 : 2131745374, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(qzc qzcVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            jw2 jw2Var = this.Y;
            if (jw2Var != null) {
                jw2Var.b(qzcVar);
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
            if (qzcVar.bot) {
                if (qzcVar.bot_nochats) {
                    try {
                        u41.b0(this).t(ki6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    tub O0 = getMessagesController().O0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = pe2.w(4, O0);
                    ze zeVar = alertDialog$Builder.a;
                    if (w) {
                        zeVar.V = ki6.M0(2131754454, null);
                        zeVar.X = ki6.M0(2131754453, null);
                        alertDialog$Builder.j(ki6.M0(2131754459, null), new e92(this, qzcVar, str));
                        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                    } else {
                        zeVar.X = ki6.M0(2131752509, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                    }
                    showDialog(zeVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(R.string.AppName, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M0;
            byte b = 0;
            String b0 = ki6.b0(this.W, n6f.r(qzcVar));
            if (qzcVar.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = ss6.o(b0, "\n\n", ki6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                cke.X(editTextBoldCursor, aje.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(aje.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new u(editTextBoldCursor, (byte) 19));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            zeVar2.X = b0;
            alertDialog$Builder2.j(ki6.M0(2131747396, null), new ew2(this, qzcVar, editTextBoldCursor, b));
            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = nm.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = nm.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            mta mtaVar = this.simpleActionBar;
            if (!mtaVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                mtaVar.y(true);
            }
        } else if (z) {
            p0();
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
                j0(true);
                return;
            }
            ze zeVar = qk.v(parentActivity, new cw2(this, (byte) 0)).a;
            this.a0 = zeVar;
            showDialog(zeVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ze zeVar = this.a0;
        if (zeVar == null || dialog != zeVar || getParentActivity() == null || !this.b0) {
            return;
        }
        j0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yv7.f(this.currentAccount).b(this, yv7.N);
        yv7.f(this.currentAccount).b(this, 2);
        yv7.f(this.currentAccount).b(this, yv7.c0);
        yv7.f(this.currentAccount).b(this, yv7.s);
        this.g0 = b6f.h(this.currentAccount).Y;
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
            this.r = fna.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.l0 = this.K ? nm.M(72.0f) : 0;
        this.m0 = this.K ? nm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.N);
        yv7.f(this.currentAccount).n(this, 2);
        yv7.f(this.currentAccount).n(this, yv7.c0);
        yv7.f(this.currentAccount).n(this, yv7.s);
        this.Y = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        di0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        l0();
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        mta mtaVar = this.simpleActionBar;
        if (mtaVar != null) {
            mtaVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        hx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = gj7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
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
        hw2 hw2Var = this.b;
        if (hw2Var != null) {
            hw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                kf9 kf9Var = this.d;
                if (kf9Var != null) {
                    kf9Var.F1();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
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

    public final void p0() {
        this.simpleActionBar.M();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            xo6 xo6Var = this.d0;
            if (i >= childCount) {
                xo6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof y5f) {
                y5f y5fVar = (y5f) childAt;
                if (xo6Var.h(y5fVar.getDialogId()) >= 0) {
                    y5fVar.c(false, true);
                }
            } else if (childAt instanceof t39) {
                t39 t39Var = (t39) childAt;
                if (xo6Var.h(t39Var.getDialogId()) >= 0) {
                    t39Var.v(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void q0(int i) {
        gj7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        yv7.f(this.currentAccount).k(yv7.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        j0(false);
    }

    @Override // dzf
    public final void r(g0g g0gVar) {
        this.p0 = g0gVar.a.f(8).d;
        k0();
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", hx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        of9 adapter = this.d.getAdapter();
        gw2 gw2Var = this.h;
        xo6 xo6Var = this.d0;
        if (adapter == gw2Var) {
            gw2Var.getClass();
            Object E = this.h.E(i2);
            if (!xo6Var.i() && (view instanceof t39)) {
                t39 t39Var = (t39) view;
                if (t39Var.getUser() == null || !t39Var.getUser().contact) {
                    return;
                }
                u0(t39Var);
                return;
            }
            if (!(E instanceof qzc)) {
                if (!(E instanceof String)) {
                    if (E instanceof ex2) {
                        ex2 ex2Var = (ex2) E;
                        qk.u(this, ex2Var.i, ex2Var.j, (String) ex2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (gj7.w1(this.currentAccount).B2()) {
                    jog.b(this.currentAccount);
                    return;
                }
                ls7 ls7Var = new ls7(this, getParentActivity());
                ls7Var.D0(str, true);
                ls7Var.show();
                return;
            }
            qzc qzcVar = (qzc) E;
            gw2 gw2Var2 = this.h;
            int size = gw2Var2.d.size();
            int size2 = gw2Var2.L.size();
            v3a v3aVar = gw2Var2.f;
            int size3 = v3aVar.e.size();
            int size4 = v3aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(qzcVar);
                getMessagesController().q4(arrayList, false);
                xl7.b0(this.currentAccount).r1(arrayList, null, false, true);
            }
            if (this.M) {
                o0(qzcVar, true, null);
                return;
            }
            if (this.N) {
                if (qzcVar.id != b6f.h(this.currentAccount).e()) {
                    this.O = true;
                    y5a.i(this.currentAccount).A(getParentActivity(), qzcVar);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qzcVar.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new yv1(bundle), this.S);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof ix2)) {
            qu4 qu4Var = this.s;
            if (qu4Var != null) {
                qu4Var.performClick();
                return;
            }
            return;
        }
        if (!xo6Var.i() && (view instanceof y5f)) {
            u0((y5f) view);
            return;
        }
        if ((this.I && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof qzc) {
                qzc qzcVar2 = (qzc) O;
                if (this.M) {
                    o0(qzcVar2, true, null);
                    return;
                }
                if (this.N) {
                    this.O = true;
                    y5a.i(this.currentAccount).A(getParentActivity(), qzcVar2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", qzcVar2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new yv1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof ex2) {
                ArrayList arrayList2 = ((ex2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131748748, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = ki6.M0(R.string.AppName, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), new e92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new za1(null));
                    return;
                }
                return;
            } else if (gj7.w1(this.currentAccount).B2()) {
                jog.b(this.currentAccount);
                return;
            } else {
                presentFragment(new kz5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (gj7.w1(this.currentAccount).B2()) {
                    jog.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                rj5 rj5Var = new rj5(null);
                rj5Var.d = j;
                presentFragment(rj5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (gj7.w1(this.currentAccount).B2()) {
                jog.b(this.currentAccount);
                return;
            } else {
                presentFragment(new jj5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (gj7.w1(this.currentAccount).B2()) {
                jog.b(this.currentAccount);
                return;
            }
            SharedPreferences g1 = gj7.g1();
            boolean z = y21.a;
            presentFragment(new v8(0));
            g1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void t0() {
        if (gj7.w1(this.currentAccount).B2()) {
            jog.b(this.currentAccount);
        } else {
            new ls7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof y5f;
        boolean z3 = true;
        xo6 xo6Var = this.d0;
        if (z2) {
            y5f y5fVar = (y5f) viewGroup;
            long dialogId = y5fVar.getDialogId();
            if (xo6Var.h(dialogId) >= 0) {
                xo6Var.l(dialogId);
                y5fVar.c(false, true);
            } else if (y5fVar.getCurrentObject() instanceof qzc) {
                xo6Var.k(dialogId, (qzc) y5fVar.getCurrentObject());
                y5fVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof t39)) {
                return;
            }
            t39 t39Var = (t39) viewGroup;
            long dialogId2 = t39Var.getDialogId();
            if (xo6Var.h(dialogId2) >= 0) {
                xo6Var.l(dialogId2);
                t39Var.v(false, true);
            } else if (t39Var.getUser() != null) {
                xo6Var.k(dialogId2, t39Var.getUser());
                t39Var.v(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.N()) {
            if (z) {
                nm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(xo6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        } else if (xo6Var.i()) {
            p0();
            return;
        }
        this.simpleActionBar.Z(xo6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // cq6
    public final void y() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        m27 m27Var = this.e;
        m27Var.b = 1;
        m27Var.d(0, 0, false, false);
    }

    @Override // cq6
    public final void L() {
    }

    @Override // dzf
    public final void W() {
    }

    @Override // dzf
    public final void z() {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
