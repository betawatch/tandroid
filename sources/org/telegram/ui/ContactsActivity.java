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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements ag4, a38, kw6, t8f {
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
    public cz2 Y;
    public String Z;
    public final bg4 a;
    public df a0;
    public zy2 b;
    public boolean b0;
    public hmb c;
    public boolean c0;
    public oo9 d;
    public final fv6 d0;
    public j97 e;
    public u4b e0;
    public xh6 f;
    public String f0;
    public boolean g0;
    public yy2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public u4b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public qy4 s;
    public boolean w;
    public ub1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new bg4(0, this, d93.h, 380L, 1.0f);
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
        this.d0 = new fv6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    @Override // kw6
    public final fb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            zy2 zy2Var = this.b;
            ArrayList arrayList = zy2Var.R;
            zy2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((qf6) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // t8f
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.j6));
        hashSet.add(Integer.valueOf(ord.u6));
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.u9));
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.g6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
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
            n4b n4bVar = this.simpleActionBar;
            if (z) {
                n4bVar.setTitle(qo6.M0(2131745217, null));
            } else {
                n4bVar.setTitle(qo6.M0(this.N ? 2131747897 : 2131747904, null));
            }
        } else {
            this.simpleActionBar.setTitle(qo6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, an.M(54.0f), qo6.M0(2131751521, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, b));
        t4b E = this.simpleActionBar.E();
        u4b a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(qo6.M0(2131745374, null));
        u4b u4bVar = this.e0;
        u4bVar.N();
        u4bVar.H0 = new h40(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            u4b a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(qo6.M0(2131754887, null));
        }
        this.d = new oo9(context, null);
        this.h = new yy2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = yg2.y(3, getMessagesController().O0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                zy2 zy2Var = new zy2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = zy2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                zy2Var.Y(i3, false);
                zy2 zy2Var2 = this.b;
                zy2Var2.Q = 17.0f;
                zy2Var2.L = this.c0;
                ub1 ub1Var = new ub1(b2, context, this);
                this.x = ub1Var;
                this.fragmentView = ub1Var;
                this.d.z1();
                qsd.h(ord.U6, getResourceProvider(), this.x);
                it4 it4Var = new it4(context, null);
                it4Var.setViewType(29);
                it4Var.x = false;
                hmb hmbVar = new hmb(context, it4Var, 1, null);
                this.c = hmbVar;
                hmbVar.addView(it4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(qo6.M0(2131747736, null));
                this.c.e.setText(qo6.M0(2131745369, null));
                this.x.addView(this.c, tzg.d(-1, -1.0f, e38.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                lh3 lh3Var = new lh3();
                lh3Var.C = false;
                lh3Var.n(150L);
                lh3Var.m = false;
                this.d.setItemAnimator(lh3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                oo9 oo9Var = this.d;
                xh6 xh6Var = new xh6(1, false);
                this.f = xh6Var;
                oo9Var.setLayoutManager(xh6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new j97(this.d, this.f);
                this.x.addView(this.d, tzg.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                oo9 oo9Var2 = this.d;
                oo9Var2.a2 = true;
                oo9Var2.b2 = false;
                oo9Var2.setOnItemClickListener(new qi((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new xy2(this));
                this.d.setOnScrollListener(new az2(this));
                if (!this.N && !this.M) {
                    qy4 qy4Var = new qy4(this.resourceProvider, context, false);
                    this.s = qy4Var;
                    this.x.addView(qy4Var, qy4.b());
                    this.s.setOnClickListener(new t91(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(qo6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    n4b n4bVar2 = this.simpleActionBar;
                    if (n4bVar2.V(true, false)) {
                        n4bVar2.setSearchFieldText(str);
                    }
                    this.Z = null;
                }
                n0();
                setBulletinDelegate(new i00(this, (byte) 8));
                launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.j1.d.add(this);
                }
                View view = this.fragmentView;
                xy2 xy2Var = new xy2(this);
                WeakHashMap weakHashMap = sne.a;
                kne.i(view, xy2Var);
                return this.fragmentView;
            }
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.U));
            i2 = (!yg2.y(3, O0) || yg2.t0(O0)) ? 0 : 2;
        }
        i = i2;
        zy2 zy2Var3 = new zy2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = zy2Var3;
        if (this.n != null) {
        }
        zy2Var3.Y(i3, false);
        zy2 zy2Var22 = this.b;
        zy2Var22.Q = 17.0f;
        zy2Var22.L = this.c0;
        ub1 ub1Var2 = new ub1(b2, context, this);
        this.x = ub1Var2;
        this.fragmentView = ub1Var2;
        this.d.z1();
        qsd.h(ord.U6, getResourceProvider(), this.x);
        it4 it4Var2 = new it4(context, null);
        it4Var2.setViewType(29);
        it4Var2.x = false;
        hmb hmbVar2 = new hmb(context, it4Var2, 1, null);
        this.c = hmbVar2;
        hmbVar2.addView(it4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(qo6.M0(2131747736, null));
        this.c.e.setText(qo6.M0(2131745369, null));
        this.x.addView(this.c, tzg.d(-1, -1.0f, e38.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        lh3 lh3Var2 = new lh3();
        lh3Var2.C = false;
        lh3Var2.n(150L);
        lh3Var2.m = false;
        this.d.setItemAnimator(lh3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        oo9 oo9Var3 = this.d;
        xh6 xh6Var2 = new xh6(1, false);
        this.f = xh6Var2;
        oo9Var3.setLayoutManager(xh6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new j97(this.d, this.f);
        this.x.addView(this.d, tzg.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        oo9 oo9Var22 = this.d;
        oo9Var22.a2 = true;
        oo9Var22.b2 = false;
        oo9Var22.setOnItemClickListener(new qi((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new xy2(this));
        this.d.setOnScrollListener(new az2(this));
        if (!this.N) {
            qy4 qy4Var2 = new qy4(this.resourceProvider, context, false);
            this.s = qy4Var2;
            this.x.addView(qy4Var2, qy4.b());
            this.s.setOnClickListener(new t91(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(qo6.M0(2131751640, null));
        }
        str = this.Z;
        if (str != null) {
        }
        n0();
        setBulletinDelegate(new i00(this, (byte) 8));
        launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        xy2 xy2Var2 = new xy2(this);
        WeakHashMap weakHashMap2 = sne.a;
        kne.i(view2, xy2Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, kw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        oo9 oo9Var = this.d;
        return oo9Var == null || oo9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo9 oo9Var;
        if (i == e38.N) {
            zy2 zy2Var = this.b;
            if (zy2Var != null) {
                if (!this.r) {
                    zy2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                to9 adapter = this.d.getAdapter();
                yy2 yy2Var = this.h;
                if (adapter == yy2Var) {
                    yy2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = e38.c0;
            int i4 = e38.s;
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
                e38.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new rx1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = kq7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (oo9Var = this.d) != null) {
            int childCount = oo9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof jfe) {
                    ((jfe) childAt).i(intValue);
                }
            }
        }
        int i7 = kq7.A5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.j0) {
            return;
        }
        this.j0 = true;
        o1 o1Var = this.k0;
        an.r(o1Var);
        an.i3(o1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        be2 be2Var = new be2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new ssd(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        }
        arrayList.add(new ssd(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.d, 0, new Class[]{jfe.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, be2Var, ord.h6));
        arrayList.add(new ssd(this.d, 262148, new Class[]{hod.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.i6));
        qy4 qy4Var = this.s;
        if (qy4Var != null) {
            arrayList.add(new ssd(qy4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.J9));
            arrayList.add(new ssd(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.K9));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !mfe.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(dl.v(parentActivity, new uy2(this, (byte) 1)).a);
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
            mk4.g(e, true);
        }
    }

    @Override // kw6
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        hmb hmbVar = this.c;
        if (hmbVar != null) {
            hmbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        qy4 qy4Var = this.s;
        if (qy4Var != null) {
            qy4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        zy2 zy2Var;
        qy4 qy4Var = this.s;
        if (qy4Var == null || (zy2Var = this.b) == null) {
            return;
        }
        qy4Var.e((!this.w || this.H || zy2Var.M) ? false : true, true);
    }

    public final void n0() {
        zy2 zy2Var = this.b;
        boolean z = zy2Var != null && zy2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(qo6.M0(z ? 2131745296 : 2131745374, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            cz2 cz2Var = this.Y;
            if (cz2Var != null) {
                cz2Var.b(user);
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
                        x51.b0(this).t(qo6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = yg2.w(4, O0);
                    df dfVar = alertDialog$Builder.a;
                    if (w) {
                        dfVar.V = qo6.M0(2131754454, null);
                        dfVar.X = qo6.M0(2131754453, null);
                        alertDialog$Builder.j(qo6.M0(2131754459, null), new eb2(this, user, str));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    } else {
                        dfVar.X = qo6.M0(2131752509, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                    }
                    showDialog(dfVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(R.string.AppName, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M0;
            byte b = 0;
            String b0 = qo6.b0(this.W, zfe.r(user));
            if (user.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = qz6.n(b0, "\n\n", qo6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                qsd.X(editTextBoldCursor, ord.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(ord.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new bz2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            dfVar2.X = b0;
            alertDialog$Builder2.j(qo6.M0(2131747396, null), new wy2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
            showDialog(dfVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = an.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = an.M(36.0f);
                    editTextBoldCursor.setLayoutParams(marginLayoutParams);
                }
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            n4b n4bVar = this.simpleActionBar;
            if (!n4bVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                n4bVar.y(true);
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
            df dfVar = dl.v(parentActivity, new uy2(this, (byte) 0)).a;
            this.a0 = dfVar;
            showDialog(dfVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        df dfVar = this.a0;
        if (dfVar == null || dialog != dfVar || getParentActivity() == null || !this.b0) {
            return;
        }
        j0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        e38.f(this.currentAccount).b(this, e38.N);
        e38.f(this.currentAccount).b(this, 2);
        e38.f(this.currentAccount).b(this, e38.c0);
        e38.f(this.currentAccount).b(this, e38.s);
        this.g0 = mfe.h(this.currentAccount).Y;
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
            this.r = pxa.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.l0 = this.K ? an.M(72.0f) : 0;
        this.m0 = this.K ? an.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.N);
        e38.f(this.currentAccount).n(this, 2);
        e38.f(this.currentAccount).n(this, e38.c0);
        e38.f(this.currentAccount).n(this, e38.s);
        this.Y = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        wi0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        l0();
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null) {
            n4bVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        b03.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = kq7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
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
        zy2 zy2Var = this.b;
        if (zy2Var != null) {
            zy2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                oo9 oo9Var = this.d;
                if (oo9Var != null) {
                    oo9Var.F1();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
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
        this.simpleActionBar.L();
        int childCount = this.d.getChildCount();
        int i = 0;
        while (true) {
            fv6 fv6Var = this.d0;
            if (i >= childCount) {
                fv6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof jfe) {
                jfe jfeVar = (jfe) childAt;
                if (fv6Var.h(jfeVar.getDialogId()) >= 0) {
                    jfeVar.c(false, true);
                }
            } else if (childAt instanceof pc9) {
                pc9 pc9Var = (pc9) childAt;
                if (fv6Var.h(pc9Var.getDialogId()) >= 0) {
                    pc9Var.s(false, true);
                }
            }
            i++;
        }
    }

    @Override // t8f
    public final void q(w9f w9fVar) {
        this.p0 = w9fVar.a.f(8).d;
        k0();
    }

    public final /* synthetic */ void q0(int i) {
        kq7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        e38.f(this.currentAccount).k(e38.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        j0(false);
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", b03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        to9 adapter = this.d.getAdapter();
        yy2 yy2Var = this.h;
        fv6 fv6Var = this.d0;
        if (adapter == yy2Var) {
            yy2Var.getClass();
            Object E = this.h.E(i2);
            if (!fv6Var.i() && (view instanceof pc9)) {
                pc9 pc9Var = (pc9) view;
                if (pc9Var.getUser() == null || !pc9Var.getUser().contact) {
                    return;
                }
                u0(pc9Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof yz2) {
                        yz2 yz2Var = (yz2) E;
                        dl.u(this, yz2Var.i, yz2Var.j, (String) yz2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (kq7.w1(this.currentAccount).B2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                rz7 rz7Var = new rz7(this, getParentActivity());
                rz7Var.D0(str, true);
                rz7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            yy2 yy2Var2 = this.h;
            int size = yy2Var2.d.size();
            int size2 = yy2Var2.L.size();
            oda odaVar = yy2Var2.f;
            int size3 = odaVar.e.size();
            int size4 = odaVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().q4(arrayList, false);
                at7.b0(this.currentAccount).r1(arrayList, null, false, true);
            }
            if (this.M) {
                o0(user, true, null);
                return;
            }
            if (this.N) {
                if (user.id != mfe.h(this.currentAccount).e()) {
                    this.O = true;
                    tfa.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new rx1(bundle), this.S);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof c03)) {
            qy4 qy4Var = this.s;
            if (qy4Var != null) {
                qy4Var.performClick();
                return;
            }
            return;
        }
        if (!fv6Var.i() && (view instanceof jfe)) {
            u0((jfe) view);
            return;
        }
        if ((this.I && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) O;
                if (this.M) {
                    o0(user2, true, null);
                    return;
                }
                if (this.N) {
                    this.O = true;
                    tfa.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new rx1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof yz2) {
                ArrayList arrayList2 = ((yz2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131748748, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = qo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), new eb2((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                showDialog(dfVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new gc1(null));
                    return;
                }
                return;
            } else if (kq7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new y46());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (kq7.w1(this.currentAccount).B2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                fp5 fp5Var = new fp5(null);
                fp5Var.d = j;
                presentFragment(fp5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (kq7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new vo5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (kq7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences g1 = kq7.g1();
            boolean z = a41.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void t0() {
        if (kq7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new rz7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof jfe;
        boolean z3 = true;
        fv6 fv6Var = this.d0;
        if (z2) {
            jfe jfeVar = (jfe) viewGroup;
            long dialogId = jfeVar.getDialogId();
            if (fv6Var.h(dialogId) >= 0) {
                fv6Var.l(dialogId);
                jfeVar.c(false, true);
            } else if (jfeVar.getCurrentObject() instanceof TLRPC.User) {
                fv6Var.k(dialogId, (TLRPC.User) jfeVar.getCurrentObject());
                jfeVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof pc9)) {
                return;
            }
            pc9 pc9Var = (pc9) viewGroup;
            long dialogId2 = pc9Var.getDialogId();
            if (fv6Var.h(dialogId2) >= 0) {
                fv6Var.l(dialogId2);
                pc9Var.s(false, true);
            } else if (pc9Var.getUser() != null) {
                fv6Var.k(dialogId2, pc9Var.getUser());
                pc9Var.s(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                an.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(fv6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        } else if (fv6Var.i()) {
            p0();
            return;
        }
        this.simpleActionBar.Z(fv6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // kw6
    public final void x() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        j97 j97Var = this.e;
        j97Var.b = 1;
        j97Var.d(0, 0, false, false);
    }

    @Override // kw6
    public final void J() {
    }

    @Override // t8f
    public final void V() {
    }

    @Override // t8f
    public final void y() {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
