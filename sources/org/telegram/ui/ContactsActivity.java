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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements zf4, m28, iw6, e7f {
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
    public bz2 Y;
    public String Z;
    public final ag4 a;
    public df a0;
    public yy2 b;
    public boolean b0;
    public ilb c;
    public boolean c0;
    public pn9 d;
    public final dv6 d0;
    public v87 e;
    public v3b e0;
    public vh6 f;
    public String f0;
    public boolean g0;
    public xy2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public v3b n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public py4 s;
    public boolean w;
    public tb1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new ag4(0, this, c93.h, 380L, 1.0f);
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
        this.d0 = new dv6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 21);
    }

    @Override // iw6
    public final eb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            yy2 yy2Var = this.b;
            ArrayList arrayList = yy2Var.R;
            yy2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((of6) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // e7f
    public final View X() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.j6));
        hashSet.add(Integer.valueOf(fqd.u6));
        hashSet.add(Integer.valueOf(fqd.t9));
        hashSet.add(Integer.valueOf(fqd.u9));
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.Z6));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
        hashSet.add(Integer.valueOf(fqd.X5));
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
            o3b o3bVar = this.simpleActionBar;
            if (z) {
                o3bVar.setTitle(oo6.M0(2131745217, null));
            } else {
                o3bVar.setTitle(oo6.M0(this.N ? 2131747897 : 2131747904, null));
            }
        } else {
            this.simpleActionBar.setTitle(oo6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, an.M(54.0f), oo6.M0(2131751521, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, b));
        u3b E = this.simpleActionBar.E();
        v3b a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(oo6.M0(2131745374, null));
        v3b v3bVar = this.e0;
        v3bVar.N();
        v3bVar.H0 = new h40(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            v3b a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(oo6.M0(2131754887, null));
        }
        this.d = new pn9(context, null);
        this.h = new xy2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = xg2.y(3, getMessagesController().O0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                yy2 yy2Var = new yy2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = yy2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                yy2Var.Y(i3, false);
                yy2 yy2Var2 = this.b;
                yy2Var2.Q = 17.0f;
                yy2Var2.L = this.c0;
                tb1 tb1Var = new tb1(b2, context, this);
                this.x = tb1Var;
                this.fragmentView = tb1Var;
                this.d.z1();
                hrd.h(fqd.U6, getResourceProvider(), this.x);
                ht4 ht4Var = new ht4(context, null);
                ht4Var.setViewType(29);
                ht4Var.x = false;
                ilb ilbVar = new ilb(context, ht4Var, 1, null);
                this.c = ilbVar;
                ilbVar.addView(ht4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(oo6.M0(2131747736, null));
                this.c.e.setText(oo6.M0(2131745369, null));
                this.x.addView(this.c, hyg.d(-1, -1.0f, q28.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                kh3 kh3Var = new kh3();
                kh3Var.C = false;
                kh3Var.n(150L);
                kh3Var.m = false;
                this.d.setItemAnimator(kh3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                pn9 pn9Var = this.d;
                vh6 vh6Var = new vh6(1, false);
                this.f = vh6Var;
                pn9Var.setLayoutManager(vh6Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new v87(this.d, this.f);
                this.x.addView(this.d, hyg.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                pn9 pn9Var2 = this.d;
                pn9Var2.a2 = true;
                pn9Var2.b2 = false;
                pn9Var2.setOnItemClickListener(new qi((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new wy2(this));
                this.d.setOnScrollListener(new zy2(this));
                if (!this.N && !this.M) {
                    py4 py4Var = new py4(this.resourceProvider, context, false);
                    this.s = py4Var;
                    this.x.addView(py4Var, py4.b());
                    this.s.setOnClickListener(new s91(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(oo6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    o3b o3bVar2 = this.simpleActionBar;
                    if (o3bVar2.V(true, false)) {
                        o3bVar2.setSearchFieldText(str);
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
                wy2 wy2Var = new wy2(this);
                WeakHashMap weakHashMap = dme.a;
                vle.i(view, wy2Var);
                return this.fragmentView;
            }
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.U));
            i2 = (!xg2.y(3, O0) || xg2.t0(O0)) ? 0 : 2;
        }
        i = i2;
        yy2 yy2Var3 = new yy2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = yy2Var3;
        if (this.n != null) {
        }
        yy2Var3.Y(i3, false);
        yy2 yy2Var22 = this.b;
        yy2Var22.Q = 17.0f;
        yy2Var22.L = this.c0;
        tb1 tb1Var2 = new tb1(b2, context, this);
        this.x = tb1Var2;
        this.fragmentView = tb1Var2;
        this.d.z1();
        hrd.h(fqd.U6, getResourceProvider(), this.x);
        ht4 ht4Var2 = new ht4(context, null);
        ht4Var2.setViewType(29);
        ht4Var2.x = false;
        ilb ilbVar2 = new ilb(context, ht4Var2, 1, null);
        this.c = ilbVar2;
        ilbVar2.addView(ht4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(oo6.M0(2131747736, null));
        this.c.e.setText(oo6.M0(2131745369, null));
        this.x.addView(this.c, hyg.d(-1, -1.0f, q28.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        kh3 kh3Var2 = new kh3();
        kh3Var2.C = false;
        kh3Var2.n(150L);
        kh3Var2.m = false;
        this.d.setItemAnimator(kh3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        pn9 pn9Var3 = this.d;
        vh6 vh6Var2 = new vh6(1, false);
        this.f = vh6Var2;
        pn9Var3.setLayoutManager(vh6Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new v87(this.d, this.f);
        this.x.addView(this.d, hyg.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        pn9 pn9Var22 = this.d;
        pn9Var22.a2 = true;
        pn9Var22.b2 = false;
        pn9Var22.setOnItemClickListener(new qi((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new wy2(this));
        this.d.setOnScrollListener(new zy2(this));
        if (!this.N) {
            py4 py4Var2 = new py4(this.resourceProvider, context, false);
            this.s = py4Var2;
            this.x.addView(py4Var2, py4.b());
            this.s.setOnClickListener(new s91(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(oo6.M0(2131751640, null));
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
        wy2 wy2Var2 = new wy2(this);
        WeakHashMap weakHashMap2 = dme.a;
        vle.i(view2, wy2Var2);
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e, iw6
    public final boolean d0(MotionEvent motionEvent, boolean z) {
        pn9 pn9Var = this.d;
        return pn9Var == null || pn9Var.getFastScroll() == null || !this.d.getFastScroll().n;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pn9 pn9Var;
        if (i == q28.N) {
            yy2 yy2Var = this.b;
            if (yy2Var != null) {
                if (!this.r) {
                    yy2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                un9 adapter = this.d.getAdapter();
                xy2 xy2Var = this.h;
                if (adapter == xy2Var) {
                    xy2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = q28.c0;
            int i4 = q28.s;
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
                q28.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new qx1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = wp7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (pn9Var = this.d) != null) {
            int childCount = pn9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof xde) {
                    ((xde) childAt).i(intValue);
                }
            }
        }
        int i7 = wp7.A5;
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
    public final pn9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ae2 ae2Var = new ae2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new jrd(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
        }
        arrayList.add(new jrd(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m8));
        arrayList.add(new jrd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.f7));
        arrayList.add(new jrd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.g7));
        arrayList.add(new jrd(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.h7));
        arrayList.add(new jrd(this.d, 0, new Class[]{xde.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ae2Var, fqd.h6));
        arrayList.add(new jrd(this.d, 262148, new Class[]{ymd.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.i6));
        py4 py4Var = this.s;
        if (py4Var != null) {
            arrayList.add(new jrd(py4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.J9));
            arrayList.add(new jrd(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.K9));
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !aee.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(dl.v(parentActivity, new ty2(this, (byte) 1)).a);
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
            lk4.g(e, true);
        }
    }

    @Override // iw6
    public final eb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        ilb ilbVar = this.c;
        if (ilbVar != null) {
            ilbVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void l0() {
        py4 py4Var = this.s;
        if (py4Var != null) {
            py4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void m0() {
        yy2 yy2Var;
        py4 py4Var = this.s;
        if (py4Var == null || (yy2Var = this.b) == null) {
            return;
        }
        py4Var.e((!this.w || this.H || yy2Var.M) ? false : true, true);
    }

    public final void n0() {
        yy2 yy2Var = this.b;
        boolean z = yy2Var != null && yy2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(oo6.M0(z ? 2131745296 : 2131745374, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void o0(TLRPC.User user, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            bz2 bz2Var = this.Y;
            if (bz2Var != null) {
                bz2Var.b(user);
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
                        w51.b0(this).t(oo6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = xg2.w(4, O0);
                    df dfVar = alertDialog$Builder.a;
                    if (w) {
                        dfVar.V = oo6.M0(2131754454, null);
                        dfVar.X = oo6.M0(2131754453, null);
                        alertDialog$Builder.j(oo6.M0(2131754459, null), new db2(this, user, str));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                    } else {
                        dfVar.X = oo6.M0(2131752509, null);
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                    }
                    showDialog(dfVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(R.string.AppName, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M0;
            byte b = 0;
            String b0 = oo6.b0(this.W, nee.r(user));
            if (user.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = cz6.n(b0, "\n\n", oo6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                hrd.X(editTextBoldCursor, fqd.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(fqd.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new az2(editTextBoldCursor));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            dfVar2.X = b0;
            alertDialog$Builder2.j(oo6.M0(2131747396, null), new vy2(this, user, editTextBoldCursor, b));
            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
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
            o3b o3bVar = this.simpleActionBar;
            if (!o3bVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                o3bVar.y(true);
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
            df dfVar = dl.v(parentActivity, new ty2(this, (byte) 0)).a;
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
        q28.f(this.currentAccount).b(this, q28.N);
        q28.f(this.currentAccount).b(this, 2);
        q28.f(this.currentAccount).b(this, q28.c0);
        q28.f(this.currentAccount).b(this, q28.s);
        this.g0 = aee.h(this.currentAccount).Y;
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
            this.r = pwa.H0;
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
        q28.f(this.currentAccount).n(this, q28.N);
        q28.f(this.currentAccount).n(this, 2);
        q28.f(this.currentAccount).n(this, q28.c0);
        q28.f(this.currentAccount).n(this, q28.s);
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
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        a03.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = wp7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            lk4.g(e, true);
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
        yy2 yy2Var = this.b;
        if (yy2Var != null) {
            yy2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                pn9 pn9Var = this.d;
                if (pn9Var != null) {
                    pn9Var.F1();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        } catch (Exception e2) {
            lk4.g(e2, true);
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
            dv6 dv6Var = this.d0;
            if (i >= childCount) {
                dv6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof xde) {
                xde xdeVar = (xde) childAt;
                if (dv6Var.h(xdeVar.getDialogId()) >= 0) {
                    xdeVar.c(false, true);
                }
            } else if (childAt instanceof qb9) {
                qb9 qb9Var = (qb9) childAt;
                if (dv6Var.h(qb9Var.getDialogId()) >= 0) {
                    qb9Var.s(false, true);
                }
            }
            i++;
        }
    }

    @Override // e7f
    public final void q(h8f h8fVar) {
        this.p0 = h8fVar.a.f(8).d;
        k0();
    }

    public final /* synthetic */ void q0(int i) {
        wp7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        q28.f(this.currentAccount).k(q28.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        j0(false);
    }

    public final void r0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", a03.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void s0(View view, int i, int i2) {
        un9 adapter = this.d.getAdapter();
        xy2 xy2Var = this.h;
        dv6 dv6Var = this.d0;
        if (adapter == xy2Var) {
            xy2Var.getClass();
            Object E = this.h.E(i2);
            if (!dv6Var.i() && (view instanceof qb9)) {
                qb9 qb9Var = (qb9) view;
                if (qb9Var.getUser() == null || !qb9Var.getUser().contact) {
                    return;
                }
                u0(qb9Var);
                return;
            }
            if (!(E instanceof TLRPC.User)) {
                if (!(E instanceof String)) {
                    if (E instanceof xz2) {
                        xz2 xz2Var = (xz2) E;
                        dl.u(this, xz2Var.i, xz2Var.j, (String) xz2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (wp7.w1(this.currentAccount).B2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                dz7 dz7Var = new dz7(this, getParentActivity());
                dz7Var.D0(str, true);
                dz7Var.show();
                return;
            }
            TLRPC.User user = (TLRPC.User) E;
            xy2 xy2Var2 = this.h;
            int size = xy2Var2.d.size();
            int size2 = xy2Var2.L.size();
            pca pcaVar = xy2Var2.f;
            int size3 = pcaVar.e.size();
            int size4 = pcaVar.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                getMessagesController().q4(arrayList, false);
                ms7.b0(this.currentAccount).r1(arrayList, null, false, true);
            }
            if (this.M) {
                o0(user, true, null);
                return;
            }
            if (this.N) {
                if (user.id != aee.h(this.currentAccount).e()) {
                    this.O = true;
                    uea.i(this.currentAccount).A(getParentActivity(), user);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new qx1(bundle), this.S);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof b03)) {
            py4 py4Var = this.s;
            if (py4Var != null) {
                py4Var.performClick();
                return;
            }
            return;
        }
        if (!dv6Var.i() && (view instanceof xde)) {
            u0((xde) view);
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
                    uea.i(this.currentAccount).A(getParentActivity(), user2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new qx1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof xz2) {
                ArrayList arrayList2 = ((xz2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = oo6.M0(2131748748, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = oo6.M0(R.string.AppName, null);
                alertDialog$Builder.j(oo6.M0(2131747396, null), new db2((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                showDialog(dfVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new fc1(null));
                    return;
                }
                return;
            } else if (wp7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new w46());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (wp7.w1(this.currentAccount).B2()) {
                    i5.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                dp5 dp5Var = new dp5(null);
                dp5Var.d = j;
                presentFragment(dp5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (wp7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            } else {
                presentFragment(new to5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (wp7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
                return;
            }
            SharedPreferences g1 = wp7.g1();
            boolean z = z31.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void t0() {
        if (wp7.w1(this.currentAccount).B2()) {
            i5.b(this.currentAccount);
        } else {
            new dz7(this, getParentActivity()).show();
        }
    }

    public final void u0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof xde;
        boolean z3 = true;
        dv6 dv6Var = this.d0;
        if (z2) {
            xde xdeVar = (xde) viewGroup;
            long dialogId = xdeVar.getDialogId();
            if (dv6Var.h(dialogId) >= 0) {
                dv6Var.l(dialogId);
                xdeVar.c(false, true);
            } else if (xdeVar.getCurrentObject() instanceof TLRPC.User) {
                dv6Var.k(dialogId, (TLRPC.User) xdeVar.getCurrentObject());
                xdeVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof qb9)) {
                return;
            }
            qb9 qb9Var = (qb9) viewGroup;
            long dialogId2 = qb9Var.getDialogId();
            if (dv6Var.h(dialogId2) >= 0) {
                dv6Var.l(dialogId2);
                qb9Var.s(false, true);
            } else if (qb9Var.getUser() != null) {
                dv6Var.k(dialogId2, qb9Var.getUser());
                qb9Var.s(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                an.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(dv6Var.m(), false);
                this.simpleActionBar.h0();
            }
            z3 = false;
        } else if (dv6Var.i()) {
            p0();
            return;
        }
        this.simpleActionBar.Z(dv6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // iw6
    public final void x() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        v87 v87Var = this.e;
        v87Var.b = 1;
        v87Var.d(0, 0, false, false);
    }

    @Override // iw6
    public final void J() {
    }

    @Override // e7f
    public final void V() {
    }

    @Override // e7f
    public final void y() {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
