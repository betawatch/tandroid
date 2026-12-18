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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements df4, r18, hv6, zmd {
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
    public hy2 Y;
    public String Z;
    public final ef4 a;
    public ee a0;
    public ey2 b;
    public boolean b0;
    public rkb c;
    public boolean c0;
    public bn9 d;
    public final cu6 d0;
    public f87 e;
    public g3b e0;
    public ug6 f;
    public String f0;
    public boolean g0;
    public dy2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public g3b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public sx4 s;
    public boolean w;
    public bb1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ef4(0, this, i83.h, 380L, 1.0f);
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
        this.d0 = new cu6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    @Override // hv6
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            ey2 ey2Var = this.b;
            ArrayList arrayList = ey2Var.R;
            ey2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((pe6) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // zmd
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.j6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.g6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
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
        this.H = false;
        this.y = false;
        if (this.L) {
            boolean z = this.M;
            z2b z2bVar = this.simpleActionBar;
            if (z) {
                z2bVar.setTitle(on6.M0(2131745259, null));
            } else {
                z2bVar.setTitle(on6.M0(this.N ? 2131747938 : 2131747945, null));
            }
        } else {
            this.simpleActionBar.setTitle(on6.M0(2131751739, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new af0(false));
        }
        this.simpleActionBar.z().c(100, R.drawable.msg_delete, cm.M(54.0f), on6.M0(2131751557, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new xj2(this, b));
        f3b C = this.simpleActionBar.C();
        g3b a = C.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(on6.M0(2131745416, null));
        g3b g3bVar = this.e0;
        g3bVar.N();
        g3bVar.H0 = new i30(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            g3b a2 = C.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(on6.M0(2131754887, null));
        }
        this.d = new bn9(context, null);
        this.h = new dy2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = dg2.y(3, getMessagesController().M0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                ey2 ey2Var = new ey2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = ey2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                ey2Var.Y(i3, false);
                ey2 ey2Var2 = this.b;
                ey2Var2.Q = 17.0f;
                ey2Var2.L = this.c0;
                bb1 bb1Var = new bb1(b2, context, this);
                this.x = bb1Var;
                this.fragmentView = bb1Var;
                this.d.y1();
                m7c.h(j6c.U6, getResourceProvider(), this.x);
                js4 js4Var = new js4(context, null);
                js4Var.setViewType(29);
                js4Var.x = false;
                rkb rkbVar = new rkb(context, js4Var, 1, null);
                this.c = rkbVar;
                rkbVar.addView(js4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(on6.M0(2131747777, null));
                this.c.e.setText(on6.M0(2131745411, null));
                this.x.addView(this.c, zdf.d(-1, -1.0f, v18.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                pg3 pg3Var = new pg3();
                pg3Var.C = false;
                pg3Var.n(150L);
                pg3Var.m = false;
                this.d.setItemAnimator(pg3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                bn9 bn9Var = this.d;
                ug6 ug6Var = new ug6(1, false);
                this.f = ug6Var;
                bn9Var.setLayoutManager(ug6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new f87(this.d, this.f);
                this.x.addView(this.d, zdf.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                bn9 bn9Var2 = this.d;
                bn9Var2.a2 = true;
                bn9Var2.b2 = false;
                bn9Var2.setOnItemClickListener(new rh((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new cy2(this));
                this.d.setOnScrollListener(new fy2(this));
                if (!this.N && !this.M) {
                    sx4 sx4Var = new sx4(this.resourceProvider, context, false);
                    this.s = sx4Var;
                    this.x.addView(sx4Var, sx4.b());
                    this.s.setOnClickListener(new o91(this, (byte) 22));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(on6.M0(2131751676, null));
                }
                str = this.Z;
                if (str != null) {
                    z2b z2bVar2 = this.simpleActionBar;
                    if (z2bVar2.T(true, false)) {
                        z2bVar2.setSearchFieldText(str);
                    }
                    this.Z = null;
                }
                m0();
                setBulletinDelegate(new iz(this, b));
                launchActivity = LaunchActivity.L1;
                if (launchActivity != null) {
                    launchActivity.j1.d.add(this);
                }
                View view = this.fragmentView;
                cy2 cy2Var = new cy2(this);
                WeakHashMap weakHashMap = c2d.a;
                u1d.i(view, cy2Var);
                return this.fragmentView;
            }
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.U));
            i2 = (!dg2.y(3, M0) || dg2.t0(M0)) ? 0 : 2;
        }
        i = i2;
        ey2 ey2Var3 = new ey2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = ey2Var3;
        if (this.n != null) {
        }
        ey2Var3.Y(i3, false);
        ey2 ey2Var22 = this.b;
        ey2Var22.Q = 17.0f;
        ey2Var22.L = this.c0;
        bb1 bb1Var2 = new bb1(b2, context, this);
        this.x = bb1Var2;
        this.fragmentView = bb1Var2;
        this.d.y1();
        m7c.h(j6c.U6, getResourceProvider(), this.x);
        js4 js4Var2 = new js4(context, null);
        js4Var2.setViewType(29);
        js4Var2.x = false;
        rkb rkbVar2 = new rkb(context, js4Var2, 1, null);
        this.c = rkbVar2;
        rkbVar2.addView(js4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(on6.M0(2131747777, null));
        this.c.e.setText(on6.M0(2131745411, null));
        this.x.addView(this.c, zdf.d(-1, -1.0f, v18.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        pg3 pg3Var2 = new pg3();
        pg3Var2.C = false;
        pg3Var2.n(150L);
        pg3Var2.m = false;
        this.d.setItemAnimator(pg3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        bn9 bn9Var3 = this.d;
        ug6 ug6Var2 = new ug6(1, false);
        this.f = ug6Var2;
        bn9Var3.setLayoutManager(ug6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new f87(this.d, this.f);
        this.x.addView(this.d, zdf.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        bn9 bn9Var22 = this.d;
        bn9Var22.a2 = true;
        bn9Var22.b2 = false;
        bn9Var22.setOnItemClickListener(new rh((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new cy2(this));
        this.d.setOnScrollListener(new fy2(this));
        if (!this.N) {
            sx4 sx4Var2 = new sx4(this.resourceProvider, context, false);
            this.s = sx4Var2;
            this.x.addView(sx4Var2, sx4.b());
            this.s.setOnClickListener(new o91(this, (byte) 22));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(on6.M0(2131751676, null));
        }
        str = this.Z;
        if (str != null) {
        }
        m0();
        setBulletinDelegate(new iz(this, b));
        launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        cy2 cy2Var2 = new cy2(this);
        WeakHashMap weakHashMap2 = c2d.a;
        u1d.i(view2, cy2Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, hv6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        bn9 bn9Var = this.d;
        return bn9Var == null || bn9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var;
        if (i == v18.N) {
            ey2 ey2Var = this.b;
            if (ey2Var != null) {
                if (!this.r) {
                    ey2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                gn9 adapter = this.d.getAdapter();
                dy2 dy2Var = this.h;
                if (adapter == dy2Var) {
                    dy2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = v18.c0;
            int i4 = v18.s;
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
                v18.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new zw1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = ep7.z5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (bn9Var = this.d) != null) {
            int childCount = bn9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof wtc) {
                    ((wtc) childAt).i(intValue);
                }
            }
        }
        int i7 = ep7.z5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.j0) {
            return;
        }
        this.j0 = true;
        o1 o1Var = this.k0;
        cm.r(o1Var);
        cm.g3(o1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        id2 id2Var = new id2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new o7c(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
        }
        arrayList.add(new o7c(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.d, 0, new Class[]{wtc.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, id2Var, j6c.h6));
        arrayList.add(new o7c(this.d, 262148, new Class[]{b3c.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.i6));
        sx4 sx4Var = this.s;
        if (sx4Var != null) {
            arrayList.add(new o7c(sx4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.J9));
            arrayList.add(new o7c(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !ztc.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(ek.v(parentActivity, new zx2(this, (byte) 1)).a);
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
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        rkb rkbVar = this.c;
        if (rkbVar != null) {
            rkbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    @Override // hv6
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        sx4 sx4Var = this.s;
        if (sx4Var != null) {
            sx4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        ey2 ey2Var;
        sx4 sx4Var = this.s;
        if (sx4Var == null || (ey2Var = this.b) == null) {
            return;
        }
        sx4Var.e((!this.w || this.H || ey2Var.M) ? false : true, true);
    }

    public final void m0() {
        ey2 ey2Var = this.b;
        boolean z = ey2Var != null && ey2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(on6.M0(z ? 2131745338 : 2131745416, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void n0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            hy2 hy2Var = this.Y;
            if (hy2Var != null) {
                hy2Var.b(user);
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
                        d51.b0(this).t(on6.M0(2131753095, null), null).j();
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = dg2.w(4, M0);
                    ee eeVar = alertDialog$Builder.a;
                    if (w) {
                        eeVar.V = on6.M0(2131754454, null);
                        eeVar.X = on6.M0(2131754453, null);
                        alertDialog$Builder.j(on6.M0(2131754459, null), new oa2(this, user, str));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    } else {
                        eeVar.X = on6.M0(2131752541, null);
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                    }
                    showDialog(eeVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M02 = on6.M0(R.string.AppName, null);
            ee eeVar2 = alertDialog$Builder2.a;
            eeVar2.V = M02;
            byte b = 0;
            String b0 = on6.b0(this.W, muc.r(user));
            if (user.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = ny6.m(b0, "\n\n", on6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                m7c.X(editTextBoldCursor, j6c.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(j6c.Q(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new gy2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            eeVar2.X = b0;
            alertDialog$Builder2.j(on6.M0(2131747437, null), new by2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(on6.M0(2131752564, null), null);
            showDialog(eeVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = cm.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = cm.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    public final void o0() {
        this.simpleActionBar.J();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            cu6 cu6Var = this.d0;
            if (i >= childCount) {
                cu6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof wtc) {
                wtc wtcVar = (wtc) childAt;
                if (cu6Var.h(wtcVar.getDialogId()) >= 0) {
                    wtcVar.c(false, true);
                }
            } else if (childAt instanceof cb9) {
                cb9 cb9Var = (cb9) childAt;
                if (cu6Var.h(cb9Var.getDialogId()) >= 0) {
                    cb9Var.w(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.K()) {
            z2b z2bVar = this.simpleActionBar;
            if (!z2bVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                z2bVar.w(true);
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
            ee eeVar = ek.v(parentActivity, new zx2(this, (byte) 0)).a;
            this.a0 = eeVar;
            showDialog(eeVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        ee eeVar = this.a0;
        if (eeVar == null || dialog != eeVar || getParentActivity() == null || !this.b0) {
            return;
        }
        i0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        v18.f(this.currentAccount).b(this, v18.N);
        v18.f(this.currentAccount).b(this, 2);
        v18.f(this.currentAccount).b(this, v18.c0);
        v18.f(this.currentAccount).b(this, v18.s);
        this.g0 = ztc.h(this.currentAccount).Y;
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
            this.r = hwa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.l0 = this.K ? cm.M(72.0f) : 0;
        this.m0 = this.K ? cm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.N);
        v18.f(this.currentAccount).n(this, 2);
        v18.f(this.currentAccount).n(this, v18.c0);
        v18.f(this.currentAccount).n(this, v18.s);
        this.Y = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        zh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        k0();
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null) {
            z2bVar.w(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        gz2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = ep7.f1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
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
        ey2 ey2Var = this.b;
        if (ey2Var != null) {
            ey2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                bn9 bn9Var = this.d;
                if (bn9Var != null) {
                    bn9Var.E1();
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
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
        ep7.f1().edit().putBoolean("askAboutContacts2", false).commit();
        v18.f(this.currentAccount).k(v18.U5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        i0(false);
    }

    @Override // zmd
    public final void q(cod codVar) {
        this.p0 = codVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", gz2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        gn9 adapter = this.d.getAdapter();
        dy2 dy2Var = this.h;
        cu6 cu6Var = this.d0;
        if (adapter == dy2Var) {
            dy2Var.getClass();
            Object E = this.h.E(i2);
            if (!cu6Var.i() && (view instanceof cb9)) {
                cb9 cb9Var = (cb9) view;
                if (cb9Var.getUser() == null || !cb9Var.getUser().contact) {
                    return;
                }
                t0(cb9Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof dz2) {
                        dz2 dz2Var = (dz2) E;
                        ek.u(this, dz2Var.i, dz2Var.j, (String) dz2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (ep7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                jy7 jy7Var = new jy7(this, getParentActivity());
                jy7Var.C0(str, true);
                jy7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            dy2 dy2Var2 = this.h;
            int size = dy2Var2.d.size();
            int size2 = dy2Var2.L.size();
            ica icaVar = dy2Var2.f;
            int size3 = icaVar.e.size();
            int size4 = icaVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().k4(arrayList, false);
                sr7.a0(this.currentAccount).q1(arrayList, null, false, true);
            }
            if (this.M) {
                n0(user, true, null);
                return;
            }
            if (this.N) {
                if (user.id != ztc.h(this.currentAccount).e()) {
                    this.O = true;
                    lea.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new zw1(bundle), this.S);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof hz2)) {
            sx4 sx4Var = this.s;
            if (sx4Var != null) {
                sx4Var.performClick();
                return;
            }
            return;
        }
        if (!cu6Var.i() && (view instanceof wtc)) {
            t0((wtc) view);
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
                    lea.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new zw1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof dz2) {
                ArrayList arrayList2 = ((dz2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = on6.M0(2131748791, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.X = M0;
                eeVar.V = on6.M0(R.string.AppName, null);
                alertDialog$Builder.j(on6.M0(2131747437, null), new oa2((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                showDialog(eeVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new nb1(null));
                    return;
                }
                return;
            } else if (ep7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new y36());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (ep7.s1(this.currentAccount).x2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                ho5 ho5Var = new ho5(null);
                ho5Var.d = j;
                presentFragment(ho5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (ep7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new xn5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (ep7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences e1 = ep7.e1();
            boolean z = g31.a;
            presentFragment(new x8(0));
            e1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void s0() {
        if (ep7.s1(this.currentAccount).x2()) {
            i5.b(this.currentAccount);
        } else {
            new jy7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof wtc;
        boolean z3 = true;
        cu6 cu6Var = this.d0;
        if (z2) {
            wtc wtcVar = (wtc) viewGroup;
            long dialogId = wtcVar.getDialogId();
            if (cu6Var.h(dialogId) >= 0) {
                cu6Var.l(dialogId);
                wtcVar.c(false, true);
            } else if (wtcVar.getCurrentObject() instanceof TLRPC.User) {
                cu6Var.k(dialogId, (TLRPC.User) wtcVar.getCurrentObject());
                wtcVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof cb9)) {
                return;
            }
            cb9 cb9Var = (cb9) viewGroup;
            long dialogId2 = cb9Var.getDialogId();
            if (cu6Var.h(dialogId2) >= 0) {
                cu6Var.l(dialogId2);
                cb9Var.w(false, true);
            } else if (cb9Var.getUser() != null) {
                cu6Var.k(dialogId2, cb9Var.getUser());
                cb9Var.w(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.K()) {
            if (z) {
                cm.w1(this.fragmentView.findFocus());
                this.simpleActionBar.X(cu6Var.m(), false);
                this.simpleActionBar.e0();
            }
            z3 = false;
        } else if (cu6Var.i()) {
            o0();
            return;
        }
        this.simpleActionBar.X(cu6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hv6
    public final void x() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        f87 f87Var = this.e;
        f87Var.b = 1;
        f87Var.d(0, 0, false, false);
    }

    @Override // hv6
    public final void J() {
    }

    @Override // zmd
    public final void V() {
    }

    @Override // zmd
    public final void y() {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
