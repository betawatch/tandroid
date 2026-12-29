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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements lc4, ax7, xq6, x2g {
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
    public kw2 Y;
    public String Z;
    public final mc4 a;
    public ze a0;
    public iw2 b;
    public boolean b0;
    public scb c;
    public boolean c0;
    public ch9 d;
    public final sp6 d0;
    public t37 e;
    public nva e0;
    public xb6 f;
    public String f0;
    public boolean g0;
    public hw2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public nva n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public ru4 s;
    public boolean w;
    public qa1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new mc4(0, this, i63.h, 380L, 1.0f);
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
        this.d0 = new sp6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    @Override // xq6
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            iw2 iw2Var = this.b;
            ArrayList arrayList = iw2Var.R;
            iw2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((s96) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // x2g
    public final View Z() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.T8));
        hashSet.add(Integer.valueOf(yle.R8));
        hashSet.add(Integer.valueOf(yle.j6));
        hashSet.add(Integer.valueOf(yle.u6));
        hashSet.add(Integer.valueOf(yle.t9));
        hashSet.add(Integer.valueOf(yle.u9));
        hashSet.add(Integer.valueOf(yle.Y6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.X5));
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
            gva gvaVar = this.simpleActionBar;
            if (z) {
                gvaVar.setTitle(fj6.M0(2131745184, null));
            } else {
                gvaVar.setTitle(fj6.M0(this.N ? 2131747864 : 2131747871, null));
            }
        } else {
            this.simpleActionBar.setTitle(fj6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, nm.M(54.0f), fj6.M0(2131751521, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, b));
        mva E = this.simpleActionBar.E();
        nva a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(fj6.M0(2131745341, null));
        nva nvaVar = this.e0;
        nvaVar.O();
        nvaVar.H0 = new s30(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            nva a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(fj6.M0(2131754887, null));
        }
        this.d = new ch9(context, null);
        this.h = new hw2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = qe2.y(3, getMessagesController().O0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                iw2 iw2Var = new iw2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = iw2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                iw2Var.Y(i3, false);
                iw2 iw2Var2 = this.b;
                iw2Var2.Q = 17.0f;
                iw2Var2.L = this.c0;
                qa1 qa1Var = new qa1(b2, context, this);
                this.x = qa1Var;
                this.fragmentView = qa1Var;
                this.d.z1();
                ane.h(yle.U6, getResourceProvider(), this.x);
                lp4 lp4Var = new lp4(context, null);
                lp4Var.setViewType(29);
                lp4Var.x = false;
                scb scbVar = new scb(context, lp4Var, 1, null);
                this.c = scbVar;
                scbVar.addView(lp4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(fj6.M0(2131747703, null));
                this.c.e.setText(fj6.M0(2131745336, null));
                this.x.addView(this.c, euh.d(-1, -1.0f, ex7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                re3 re3Var = new re3();
                re3Var.C = false;
                re3Var.n(150L);
                re3Var.m = false;
                this.d.setItemAnimator(re3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                ch9 ch9Var = this.d;
                xb6 xb6Var = new xb6(1, false);
                this.f = xb6Var;
                ch9Var.setLayoutManager(xb6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new t37(this.d, this.f);
                this.x.addView(this.d, euh.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                ch9 ch9Var2 = this.d;
                ch9Var2.a2 = true;
                ch9Var2.b2 = false;
                ch9Var2.setOnItemClickListener(new oi((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new gw2(this));
                this.d.setOnScrollListener(new jw2(this));
                if (!this.N && !this.M) {
                    ru4 ru4Var = new ru4(this.resourceProvider, context, false);
                    this.s = ru4Var;
                    this.x.addView(ru4Var, ru4.b());
                    this.s.setOnClickListener(new p81(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(fj6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    gva gvaVar2 = this.simpleActionBar;
                    if (gvaVar2.W(true, false)) {
                        gvaVar2.setSearchFieldText(str);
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
                gw2 gw2Var = new gw2(this);
                WeakHashMap weakHashMap = cif.a;
                uhf.i(view, gw2Var);
                return this.fragmentView;
            }
            bxb O0 = getMessagesController().O0(Long.valueOf(this.U));
            i2 = (!qe2.y(3, O0) || qe2.t0(O0)) ? 0 : 2;
        }
        i = i2;
        iw2 iw2Var3 = new iw2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = iw2Var3;
        if (this.n != null) {
        }
        iw2Var3.Y(i3, false);
        iw2 iw2Var22 = this.b;
        iw2Var22.Q = 17.0f;
        iw2Var22.L = this.c0;
        qa1 qa1Var2 = new qa1(b2, context, this);
        this.x = qa1Var2;
        this.fragmentView = qa1Var2;
        this.d.z1();
        ane.h(yle.U6, getResourceProvider(), this.x);
        lp4 lp4Var2 = new lp4(context, null);
        lp4Var2.setViewType(29);
        lp4Var2.x = false;
        scb scbVar2 = new scb(context, lp4Var2, 1, null);
        this.c = scbVar2;
        scbVar2.addView(lp4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(fj6.M0(2131747703, null));
        this.c.e.setText(fj6.M0(2131745336, null));
        this.x.addView(this.c, euh.d(-1, -1.0f, ex7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        re3 re3Var2 = new re3();
        re3Var2.C = false;
        re3Var2.n(150L);
        re3Var2.m = false;
        this.d.setItemAnimator(re3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        ch9 ch9Var3 = this.d;
        xb6 xb6Var2 = new xb6(1, false);
        this.f = xb6Var2;
        ch9Var3.setLayoutManager(xb6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new t37(this.d, this.f);
        this.x.addView(this.d, euh.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        ch9 ch9Var22 = this.d;
        ch9Var22.a2 = true;
        ch9Var22.b2 = false;
        ch9Var22.setOnItemClickListener(new oi((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new gw2(this));
        this.d.setOnScrollListener(new jw2(this));
        if (!this.N) {
            ru4 ru4Var2 = new ru4(this.resourceProvider, context, false);
            this.s = ru4Var2;
            this.x.addView(ru4Var2, ru4.b());
            this.s.setOnClickListener(new p81(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(fj6.M0(2131751640, null));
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
        gw2 gw2Var2 = new gw2(this);
        WeakHashMap weakHashMap2 = cif.a;
        uhf.i(view2, gw2Var2);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ch9 ch9Var;
        if (i == ex7.N) {
            iw2 iw2Var = this.b;
            if (iw2Var != null) {
                if (!this.r) {
                    iw2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                gh9 adapter = this.d.getAdapter();
                hw2 hw2Var = this.h;
                if (adapter == hw2Var) {
                    hw2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = ex7.c0;
            int i4 = ex7.s;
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
                ex7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new yv1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = mk7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (ch9Var = this.d) != null) {
            int childCount = ch9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof q9f) {
                    ((q9f) childAt).i(intValue);
                }
            }
        }
        int i7 = mk7.A5;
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

    @Override // org.telegram.ui.ActionBar.e, xq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        ch9 ch9Var = this.d;
        return ch9Var == null || ch9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new cne(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        }
        arrayList.add(new cne(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.g7));
        arrayList.add(new cne(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.h7));
        arrayList.add(new cne(this.d, 0, new Class[]{q9f.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        arrayList.add(new cne(this.d, 262148, new Class[]{pie.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, yle.i6));
        ru4 ru4Var = this.s;
        if (ru4Var != null) {
            arrayList.add(new cne(ru4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.J9));
            arrayList.add(new cne(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.K9));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !t9f.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(qk.v(parentActivity, new dw2(this, (byte) 1)).a);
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
            ug4.g(e, true);
        }
    }

    @Override // xq6
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        scb scbVar = this.c;
        if (scbVar != null) {
            scbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        ru4 ru4Var = this.s;
        if (ru4Var != null) {
            ru4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        iw2 iw2Var;
        ru4 ru4Var = this.s;
        if (ru4Var == null || (iw2Var = this.b) == null) {
            return;
        }
        ru4Var.e((!this.w || this.H || iw2Var.M) ? false : true, true);
    }

    public final void n0() {
        iw2 iw2Var = this.b;
        boolean z = iw2Var != null && iw2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(fj6.M0(z ? 2131745263 : 2131745341, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(k2d k2dVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            kw2 kw2Var = this.Y;
            if (kw2Var != null) {
                kw2Var.b(k2dVar);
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
            if (k2dVar.bot) {
                if (k2dVar.bot_nochats) {
                    try {
                        v41.b0(this).t(fj6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    bxb O0 = getMessagesController().O0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = qe2.w(4, O0);
                    ze zeVar = alertDialog$Builder.a;
                    if (w) {
                        zeVar.V = fj6.M0(2131754454, null);
                        zeVar.X = fj6.M0(2131754453, null);
                        alertDialog$Builder.j(fj6.M0(2131754459, null), new f92(this, k2dVar, str));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                    } else {
                        zeVar.X = fj6.M0(2131752509, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                    }
                    showDialog(zeVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(R.string.AppName, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M0;
            byte b = 0;
            String b0 = fj6.b0(this.W, faf.r(k2dVar));
            if (k2dVar.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = zt6.o(b0, "\n\n", fj6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                ane.X(editTextBoldCursor, yle.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(yle.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new u(editTextBoldCursor, (byte) 19));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            zeVar2.X = b0;
            alertDialog$Builder2.j(fj6.M0(2131747363, null), new fw2(this, k2dVar, editTextBoldCursor, b));
            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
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
            gva gvaVar = this.simpleActionBar;
            if (!gvaVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                gvaVar.y(true);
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
            ze zeVar = qk.v(parentActivity, new dw2(this, (byte) 0)).a;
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
        ex7.f(this.currentAccount).b(this, ex7.N);
        ex7.f(this.currentAccount).b(this, 2);
        ex7.f(this.currentAccount).b(this, ex7.c0);
        ex7.f(this.currentAccount).b(this, ex7.s);
        this.g0 = t9f.h(this.currentAccount).Y;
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
            this.r = apa.H0;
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
        ex7.f(this.currentAccount).n(this, ex7.N);
        ex7.f(this.currentAccount).n(this, 2);
        ex7.f(this.currentAccount).n(this, ex7.c0);
        ex7.f(this.currentAccount).n(this, ex7.s);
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
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        jx2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = mk7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
        iw2 iw2Var = this.b;
        if (iw2Var != null) {
            iw2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                ch9 ch9Var = this.d;
                if (ch9Var != null) {
                    ch9Var.F1();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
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
            sp6 sp6Var = this.d0;
            if (i >= childCount) {
                sp6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof q9f) {
                q9f q9fVar = (q9f) childAt;
                if (sp6Var.h(q9fVar.getDialogId()) >= 0) {
                    q9fVar.c(false, true);
                }
            } else if (childAt instanceof l59) {
                l59 l59Var = (l59) childAt;
                if (sp6Var.h(l59Var.getDialogId()) >= 0) {
                    l59Var.v(false, true);
                }
            }
            i++;
        }
    }

    public final /* synthetic */ void q0(int i) {
        mk7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        ex7.f(this.currentAccount).k(ex7.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        j0(false);
    }

    @Override // x2g
    public final void r(b4g b4gVar) {
        this.p0 = b4gVar.a.f(8).d;
        k0();
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", jx2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        gh9 adapter = this.d.getAdapter();
        hw2 hw2Var = this.h;
        sp6 sp6Var = this.d0;
        if (adapter == hw2Var) {
            hw2Var.getClass();
            Object E = this.h.E(i2);
            if (!sp6Var.i() && (view instanceof l59)) {
                l59 l59Var = (l59) view;
                if (l59Var.getUser() == null || !l59Var.getUser().contact) {
                    return;
                }
                u0(l59Var);
                return;
            }
            if (!(E instanceof k2d)) {
                if (!(E instanceof String)) {
                    if (E instanceof gx2) {
                        gx2 gx2Var = (gx2) E;
                        qk.u(this, gx2Var.i, gx2Var.j, (String) gx2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (mk7.w1(this.currentAccount).B2()) {
                    csg.b(this.currentAccount);
                    return;
                }
                qt7 qt7Var = new qt7(this, getParentActivity());
                qt7Var.D0(str, true);
                qt7Var.show();
                return;
            }
            k2d k2dVar = (k2d) E;
            hw2 hw2Var2 = this.h;
            int size = hw2Var2.d.size();
            int size2 = hw2Var2.L.size();
            q5a q5aVar = hw2Var2.f;
            int size3 = q5aVar.e.size();
            int size4 = q5aVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(k2dVar);
                getMessagesController().o4(arrayList, false);
                cn7.c0(this.currentAccount).s1(arrayList, null, false, true);
            }
            if (this.M) {
                o0(k2dVar, true, null);
                return;
            }
            if (this.N) {
                if (k2dVar.id != t9f.h(this.currentAccount).e()) {
                    this.O = true;
                    t7a.i(this.currentAccount).A(getParentActivity(), k2dVar);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", k2dVar.id);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof kx2)) {
            ru4 ru4Var = this.s;
            if (ru4Var != null) {
                ru4Var.performClick();
                return;
            }
            return;
        }
        if (!sp6Var.i() && (view instanceof q9f)) {
            u0((q9f) view);
            return;
        }
        if ((this.I && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof k2d) {
                k2d k2dVar2 = (k2d) O;
                if (this.M) {
                    o0(k2dVar2, true, null);
                    return;
                }
                if (this.N) {
                    this.O = true;
                    t7a.i(this.currentAccount).A(getParentActivity(), k2dVar2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", k2dVar2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new yv1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof gx2) {
                ArrayList arrayList2 = ((gx2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131748748, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = fj6.M0(R.string.AppName, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), new f92((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new ab1(null));
                    return;
                }
                return;
            } else if (mk7.w1(this.currentAccount).B2()) {
                csg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new mz5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (mk7.w1(this.currentAccount).B2()) {
                    csg.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                tj5 tj5Var = new tj5(null);
                tj5Var.d = j;
                presentFragment(tj5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (mk7.w1(this.currentAccount).B2()) {
                csg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new lj5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (mk7.w1(this.currentAccount).B2()) {
                csg.b(this.currentAccount);
                return;
            }
            SharedPreferences g1 = mk7.g1();
            boolean z = z21.a;
            presentFragment(new v8(0));
            g1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void t0() {
        if (mk7.w1(this.currentAccount).B2()) {
            csg.b(this.currentAccount);
        } else {
            new qt7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof q9f;
        boolean z3 = true;
        sp6 sp6Var = this.d0;
        if (z2) {
            q9f q9fVar = (q9f) viewGroup;
            long dialogId = q9fVar.getDialogId();
            if (sp6Var.h(dialogId) >= 0) {
                sp6Var.l(dialogId);
                q9fVar.c(false, true);
            } else if (q9fVar.getCurrentObject() instanceof k2d) {
                sp6Var.k(dialogId, (k2d) q9fVar.getCurrentObject());
                q9fVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof l59)) {
                return;
            }
            l59 l59Var = (l59) viewGroup;
            long dialogId2 = l59Var.getDialogId();
            if (sp6Var.h(dialogId2) >= 0) {
                sp6Var.l(dialogId2);
                l59Var.v(false, true);
            } else if (l59Var.getUser() != null) {
                sp6Var.k(dialogId2, l59Var.getUser());
                l59Var.v(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.N()) {
            if (z) {
                nm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.a0(sp6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        } else if (sp6Var.i()) {
            p0();
            return;
        }
        this.simpleActionBar.a0(sp6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // xq6
    public final void y() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        t37 t37Var = this.e;
        t37Var.b = 1;
        t37Var.d(0, 0, false, false);
    }

    @Override // xq6
    public final void L() {
    }

    @Override // x2g
    public final void X() {
    }

    @Override // x2g
    public final void z() {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
