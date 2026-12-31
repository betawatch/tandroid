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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ContactsActivity extends org.telegram.ui.ActionBar.e implements ka4, ss7, gn6, nag {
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
    public vu2 Y;
    public String Z;
    public final la4 a;
    public bf a0;
    public tu2 b;
    public boolean b0;
    public r5b c;
    public boolean c0;
    public rb9 d;
    public final bm6 d0;
    public vz6 e;
    public woa e0;
    public l86 f;
    public String f0;
    public boolean g0;
    public su2 h;
    public long h0;
    public ViewPropertyAnimator i0;
    public boolean j0;
    public final o1 k0;
    public int l0;
    public int m0;
    public woa n;
    public float n0;
    public int o0;
    public int p0;
    public int phonebookRow;
    public boolean q0;
    public boolean r;
    public boolean r0;
    public ds4 s;
    public boolean w;
    public ca1 x;
    public boolean y;

    public ContactsActivity(Bundle bundle) {
        super(bundle);
        this.a = new la4(0, this, t43.h, 380L, 1.0f);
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
        this.d0 = new bm6();
        this.g0 = true;
        this.k0 = new o1(this, (byte) 23);
    }

    @Override // gn6
    public final k45 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            tu2 tu2Var = this.b;
            ArrayList arrayList = tu2Var.R;
            tu2Var.P = f;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((h66) arrayList.get(i2)).setLetterProgress(f);
            }
            this.d.invalidate();
        }
    }

    @Override // nag
    public final View Y() {
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.T8));
        hashSet.add(Integer.valueOf(ave.R8));
        hashSet.add(Integer.valueOf(ave.j6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.t9));
        hashSet.add(Integer.valueOf(ave.u9));
        hashSet.add(Integer.valueOf(ave.Y6));
        hashSet.add(Integer.valueOf(ave.Z6));
        hashSet.add(Integer.valueOf(ave.g6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override // org.telegram.ui.ActionBar.e, gn6
    public final boolean c0(MotionEvent motionEvent, boolean z) {
        rb9 rb9Var = this.d;
        return rb9Var == null || rb9Var.getFastScroll() == null || !this.d.getFastScroll().n;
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
            poa poaVar = this.simpleActionBar;
            if (z) {
                poaVar.setTitle(rf6.M0(2131745184, null));
            } else {
                poaVar.setTitle(rf6.M0(this.N ? 2131747864 : 2131747871, null));
            }
        } else {
            this.simpleActionBar.setTitle(rf6.M0(2131751703, null));
        }
        if (!this.K) {
            this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        }
        this.simpleActionBar.B().c(100, R.drawable.msg_delete, pm.M(54.0f), rf6.M0(2131751521, null));
        byte b = 7;
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, b));
        voa E = this.simpleActionBar.E();
        woa a = E.a(0, R.drawable.outline_header_search);
        this.e0 = a;
        a.setContentDescription(rf6.M0(2131745341, null));
        woa woaVar = this.e0;
        woaVar.O();
        woaVar.H0 = new n30(this, b);
        byte b2 = 1;
        if (!this.N && !this.M) {
            woa a2 = E.a(1, this.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
            this.n = a2;
            a2.setContentDescription(rf6.M0(2131754887, null));
        }
        this.d = new rb9(context, null);
        this.h = new su2(this, context, this.d0, this.X, this.Q, this.P);
        int i3 = 2;
        if (this.V != 0) {
            i2 = gd2.y(3, getMessagesController().O0(Long.valueOf(this.V)));
        } else {
            if (this.U == 0) {
                i = 0;
                tu2 tu2Var = new tu2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
                this.b = tu2Var;
                if (this.n != null) {
                    i3 = 0;
                } else if (this.r) {
                    i3 = 1;
                }
                tu2Var.Y(i3, false);
                tu2 tu2Var2 = this.b;
                tu2Var2.Q = 17.0f;
                tu2Var2.L = this.c0;
                ca1 ca1Var = new ca1(b2, context, this);
                this.x = ca1Var;
                this.fragmentView = ca1Var;
                this.d.z1();
                bwe.h(ave.U6, getResourceProvider(), this.x);
                zm4 zm4Var = new zm4(context, null);
                zm4Var.setViewType(29);
                zm4Var.x = false;
                r5b r5bVar = new r5b(context, zm4Var, 1, null);
                this.c = r5bVar;
                r5bVar.addView(zm4Var, 0);
                this.c.setAnimateLayoutChange(true);
                this.c.e(true, false);
                this.c.d.setText(rf6.M0(2131747703, null));
                this.c.e.setText(rf6.M0(2131745336, null));
                this.x.addView(this.c, g2i.d(-1, -1.0f, ws7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
                ad3 ad3Var = new ad3();
                ad3Var.C = false;
                ad3Var.n(150L);
                ad3Var.m = false;
                this.d.setItemAnimator(ad3Var);
                this.d.setSectionsType(1);
                this.d.setVerticalScrollBarEnabled(false);
                this.d.setFastScrollEnabled(0);
                rb9 rb9Var = this.d;
                l86 l86Var = new l86(1, false);
                this.f = l86Var;
                rb9Var.setLayoutManager(l86Var);
                this.d.setAdapter(this.b);
                this.d.setClipToPadding(false);
                this.e = new vz6(this.d, this.f);
                this.x.addView(this.d, g2i.c(-1.0f, -1));
                this.d.setEmptyView(this.c);
                rb9 rb9Var2 = this.d;
                rb9Var2.a2 = true;
                rb9Var2.b2 = false;
                rb9Var2.setOnItemClickListener(new qi((Object) this, i, (byte) 6));
                this.d.setOnItemLongClickListener(new ru2(this));
                this.d.setOnScrollListener(new uu2(this));
                if (!this.N && !this.M) {
                    ds4 ds4Var = new ds4(this.resourceProvider, context, false);
                    this.s = ds4Var;
                    this.x.addView(ds4Var, ds4.b());
                    this.s.setOnClickListener(new d81(this, (byte) 23));
                    this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
                    this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
                    this.s.setContentDescription(rf6.M0(2131751640, null));
                }
                str = this.Z;
                if (str != null) {
                    poa poaVar2 = this.simpleActionBar;
                    if (poaVar2.V(true, false)) {
                        poaVar2.setSearchFieldText(str);
                    }
                    this.Z = null;
                }
                m0();
                setBulletinDelegate(new pz(this, (byte) 8));
                launchActivity = LaunchActivity.N1;
                if (launchActivity != null) {
                    launchActivity.j1.d.add(this);
                }
                View view = this.fragmentView;
                ru2 ru2Var = new ru2(this);
                WeakHashMap weakHashMap = fqf.a;
                xpf.i(view, ru2Var);
                return this.fragmentView;
            }
            iqb O0 = getMessagesController().O0(Long.valueOf(this.U));
            i2 = (!gd2.y(3, O0) || gd2.t0(O0)) ? 0 : 2;
        }
        i = i2;
        tu2 tu2Var3 = new tu2(this, context, this.I ? 1 : 0, this.J, this.d0, i);
        this.b = tu2Var3;
        if (this.n != null) {
        }
        tu2Var3.Y(i3, false);
        tu2 tu2Var22 = this.b;
        tu2Var22.Q = 17.0f;
        tu2Var22.L = this.c0;
        ca1 ca1Var2 = new ca1(b2, context, this);
        this.x = ca1Var2;
        this.fragmentView = ca1Var2;
        this.d.z1();
        bwe.h(ave.U6, getResourceProvider(), this.x);
        zm4 zm4Var2 = new zm4(context, null);
        zm4Var2.setViewType(29);
        zm4Var2.x = false;
        r5b r5bVar2 = new r5b(context, zm4Var2, 1, null);
        this.c = r5bVar2;
        r5bVar2.addView(zm4Var2, 0);
        this.c.setAnimateLayoutChange(true);
        this.c.e(true, false);
        this.c.d.setText(rf6.M0(2131747703, null));
        this.c.e.setText(rf6.M0(2131745336, null));
        this.x.addView(this.c, g2i.d(-1, -1.0f, ws7.D1, 12.0f, 12.0f, 12.0f, 0.0f));
        ad3 ad3Var2 = new ad3();
        ad3Var2.C = false;
        ad3Var2.n(150L);
        ad3Var2.m = false;
        this.d.setItemAnimator(ad3Var2);
        this.d.setSectionsType(1);
        this.d.setVerticalScrollBarEnabled(false);
        this.d.setFastScrollEnabled(0);
        rb9 rb9Var3 = this.d;
        l86 l86Var2 = new l86(1, false);
        this.f = l86Var2;
        rb9Var3.setLayoutManager(l86Var2);
        this.d.setAdapter(this.b);
        this.d.setClipToPadding(false);
        this.e = new vz6(this.d, this.f);
        this.x.addView(this.d, g2i.c(-1.0f, -1));
        this.d.setEmptyView(this.c);
        rb9 rb9Var22 = this.d;
        rb9Var22.a2 = true;
        rb9Var22.b2 = false;
        rb9Var22.setOnItemClickListener(new qi((Object) this, i, (byte) 6));
        this.d.setOnItemLongClickListener(new ru2(this));
        this.d.setOnScrollListener(new uu2(this));
        if (!this.N) {
            ds4 ds4Var2 = new ds4(this.resourceProvider, context, false);
            this.s = ds4Var2;
            this.x.addView(ds4Var2, ds4.b());
            this.s.setOnClickListener(new d81(this, (byte) 23));
            this.s.c.f(R.raw.write_contacts_fab_icon, 44, 44, null);
            this.s.c.getAnimatedDrawable().I(this.s.c.getAnimatedDrawable().e[0] - 1);
            this.s.setContentDescription(rf6.M0(2131751640, null));
        }
        str = this.Z;
        if (str != null) {
        }
        m0();
        setBulletinDelegate(new pz(this, (byte) 8));
        launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
        }
        View view2 = this.fragmentView;
        ru2 ru2Var2 = new ru2(this);
        WeakHashMap weakHashMap2 = fqf.a;
        xpf.i(view2, ru2Var2);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rb9 rb9Var;
        if (i == ws7.N) {
            tu2 tu2Var = this.b;
            if (tu2Var != null) {
                if (!this.r) {
                    tu2Var.Y(2, true);
                }
                this.b.f();
            }
            if (this.h != null) {
                vb9 adapter = this.d.getAdapter();
                su2 su2Var = this.h;
                if (adapter == su2Var) {
                    su2Var.G(this.f0);
                    return;
                }
                return;
            }
            return;
        }
        if (i != 2) {
            int i3 = ws7.c0;
            int i4 = ws7.s;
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
                ws7.f(this.currentAccount).k(i4, new Object[0]);
                presentFragment(new wu1(bundle), false);
                return;
            }
            return;
        }
        int intValue = ((Integer) objArr[0]).intValue();
        int i5 = gg7.A5;
        if (((intValue & 2) != 0 || (intValue & 1) != 0 || (intValue & 4) != 0) && (rb9Var = this.d) != null) {
            int childCount = rb9Var.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.d.getChildAt(i6);
                if (childAt instanceof whf) {
                    ((whf) childAt).i(intValue);
                }
            }
        }
        int i7 = gg7.A5;
        if ((intValue & 4) == 0 || this.r || this.b == null || this.j0) {
            return;
        }
        this.j0 = true;
        o1 o1Var = this.k0;
        pm.r(o1Var);
        pm.i3(o1Var, 5000L);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return !this.K;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        ra2 ra2Var = new ra2(this, (byte) 3);
        if (!this.K) {
            arrayList.add(new dwe(this.fragmentView, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
        }
        arrayList.add(new dwe(this.d, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.g7));
        arrayList.add(new dwe(this.d, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.h7));
        arrayList.add(new dwe(this.d, 0, new Class[]{whf.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, ra2Var, ave.h6));
        arrayList.add(new dwe(this.d, 262148, new Class[]{rre.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, ave.i6));
        ds4 ds4Var = this.s;
        if (ds4Var != null) {
            arrayList.add(new dwe(ds4Var.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.J9));
            arrayList.add(new dwe(this.s.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.K9));
        }
        return arrayList;
    }

    public final void i0(boolean z) {
        Activity parentActivity = getParentActivity();
        if (parentActivity == null || !zhf.h(this.currentAccount).Y || parentActivity.checkSelfPermission("android.permission.READ_CONTACTS") == 0) {
            return;
        }
        if (z && this.b0) {
            showDialog(sk.v(parentActivity, new ou2(this, (byte) 1)).a);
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
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // gn6
    public final k45 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0() {
        r5b r5bVar = this.c;
        if (r5bVar != null) {
            r5bVar.b(Math.max(this.o0 + this.l0, this.p0), false);
        }
    }

    public final void k0() {
        ds4 ds4Var = this.s;
        if (ds4Var != null) {
            ds4Var.setTranslationY(((-this.o0) - this.m0) - this.n0);
        }
    }

    public final void l0() {
        tu2 tu2Var;
        ds4 ds4Var = this.s;
        if (ds4Var == null || (tu2Var = this.b) == null) {
            return;
        }
        ds4Var.e((!this.w || this.H || tu2Var.M) ? false : true, true);
    }

    public final void m0() {
        tu2 tu2Var = this.b;
        boolean z = tu2Var != null && tu2Var.M;
        if (this.q0 == z && this.r0) {
            return;
        }
        this.e0.setSearchFieldHint(rf6.M0(z ? 2131745263 : 2131745341, null));
        this.q0 = z;
        this.r0 = true;
    }

    public final void n0(s8d s8dVar, boolean z, String str) {
        EditTextBoldCursor editTextBoldCursor;
        if (!z || this.W == null) {
            vu2 vu2Var = this.Y;
            if (vu2Var != null) {
                vu2Var.b(s8dVar);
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
            if (s8dVar.bot) {
                if (s8dVar.bot_nochats) {
                    try {
                        j41.b0(this).t(rf6.M0(2131753063, null), null).j();
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                if (this.U != 0) {
                    iqb O0 = getMessagesController().O0(Long.valueOf(this.U));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    boolean w = gd2.w(4, O0);
                    bf bfVar = alertDialog$Builder.a;
                    if (w) {
                        bfVar.V = rf6.M0(2131754454, null);
                        bfVar.X = rf6.M0(2131754453, null);
                        alertDialog$Builder.j(rf6.M0(2131754459, null), new y72(this, s8dVar, str));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    } else {
                        bfVar.X = rf6.M0(2131752509, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                    }
                    showDialog(bfVar);
                    return;
                }
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(R.string.AppName, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M0;
            byte b = 0;
            String b0 = rf6.b0(this.W, iif.r(s8dVar));
            if (s8dVar.bot || !this.R) {
                editTextBoldCursor = null;
            } else {
                b0 = zo6.o(b0, "\n\n", rf6.M0(2131754358, null));
                editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
                editTextBoldCursor.setTextSize(1, 18.0f);
                editTextBoldCursor.setText("50");
                bwe.X(editTextBoldCursor, ave.d5, getResourceProvider());
                editTextBoldCursor.setGravity(17);
                editTextBoldCursor.setInputType(2);
                editTextBoldCursor.setImeOptions(6);
                editTextBoldCursor.setBackground(ave.R(getParentActivity()));
                editTextBoldCursor.addTextChangedListener(new u(editTextBoldCursor, (byte) 20));
                alertDialog$Builder2.n(editTextBoldCursor);
            }
            bfVar2.X = b0;
            alertDialog$Builder2.j(rf6.M0(2131747363, null), new qu2(this, s8dVar, editTextBoldCursor, b));
            alertDialog$Builder2.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar2);
            if (editTextBoldCursor != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) editTextBoldCursor.getLayoutParams();
                if (marginLayoutParams != null) {
                    if (marginLayoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 1;
                    }
                    int M = pm.M(24.0f);
                    marginLayoutParams.leftMargin = M;
                    marginLayoutParams.rightMargin = M;
                    marginLayoutParams.height = pm.M(36.0f);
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
            bm6 bm6Var = this.d0;
            if (i >= childCount) {
                bm6Var.b();
                return;
            }
            View childAt = this.d.getChildAt(i);
            if (childAt instanceof whf) {
                whf whfVar = (whf) childAt;
                if (bm6Var.h(whfVar.getDialogId()) >= 0) {
                    whfVar.c(false, true);
                }
            } else if (childAt instanceof f09) {
                f09 f09Var = (f09) childAt;
                if (bm6Var.h(f09Var.getDialogId()) >= 0) {
                    f09Var.u(false, true);
                }
            }
            i++;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            poa poaVar = this.simpleActionBar;
            if (!poaVar.Q) {
                return super.onBackPressed(z);
            }
            if (z) {
                poaVar.y(true);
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
            bf bfVar = sk.v(parentActivity, new ou2(this, (byte) 0)).a;
            this.a0 = bfVar;
            showDialog(bfVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        super.onDialogDismiss(dialog);
        bf bfVar = this.a0;
        if (bfVar == null || dialog != bfVar || getParentActivity() == null || !this.b0) {
            return;
        }
        i0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ws7.f(this.currentAccount).b(this, ws7.N);
        ws7.f(this.currentAccount).b(this, 2);
        ws7.f(this.currentAccount).b(this, ws7.c0);
        ws7.f(this.currentAccount).b(this, ws7.s);
        this.g0 = zhf.h(this.currentAccount).Y;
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
            this.r = oia.H0;
        }
        getContactsController().f();
        getContactsController().J(false);
        this.l0 = this.K ? pm.M(72.0f) : 0;
        this.m0 = this.K ? pm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.N);
        ws7.f(this.currentAccount).n(this, 2);
        ws7.f(this.currentAccount).n(this, ws7.c0);
        ws7.f(this.currentAccount).n(this, ws7.s);
        this.Y = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.o0 = i4;
        xh0.i(this.d, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), this.l0);
        k0();
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.y(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 1) {
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (iArr.length > i2 && "android.permission.READ_CONTACTS".equals(strArr[i2])) {
                    if (iArr[i2] == 0) {
                        uv2.r(this.currentAccount).l();
                        return;
                    }
                    SharedPreferences.Editor edit = gg7.h1().edit();
                    this.b0 = false;
                    edit.putBoolean("askAboutContacts", false).putBoolean("askAboutContacts2", false).apply();
                    if (SystemClock.elapsedRealtime() - this.h0 < 200) {
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent.setData(Uri.fromParts("package", org.telegram.messenger.a.b.getPackageName(), null));
                            getParentActivity().startActivity(intent);
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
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
        tu2 tu2Var = this.b;
        if (tu2Var != null) {
            tu2Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            try {
                rb9 rb9Var = this.d;
                if (rb9Var != null) {
                    rb9Var.F1();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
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
        gg7.h1().edit().putBoolean("askAboutContacts2", false).commit();
        ws7.f(this.currentAccount).k(ws7.Y5, new Object[0]);
        this.b0 = i != 0;
        if (i == 0) {
            return;
        }
        i0(false);
    }

    @Override // nag
    public final void q(qbg qbgVar) {
        this.p0 = qbgVar.a.f(8).d;
        j0();
    }

    public final void q0(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.fromParts("sms", str, null));
            intent.putExtra("sms_body", uv2.r(this.currentAccount).s(1));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void r0(View view, int i, int i2) {
        vb9 adapter = this.d.getAdapter();
        su2 su2Var = this.h;
        bm6 bm6Var = this.d0;
        if (adapter == su2Var) {
            su2Var.getClass();
            Object E = this.h.E(i2);
            if (!bm6Var.i() && (view instanceof f09)) {
                f09 f09Var = (f09) view;
                if (f09Var.getUser() == null || !f09Var.getUser().contact) {
                    return;
                }
                t0(f09Var);
                return;
            }
            if (!(E instanceof s8d)) {
                if (!(E instanceof String)) {
                    if (E instanceof rv2) {
                        rv2 rv2Var = (rv2) E;
                        sk.u(this, rv2Var.i, rv2Var.j, (String) rv2Var.e.get(0));
                        return;
                    }
                    return;
                }
                String str = (String) E;
                if (str.equals("section")) {
                    return;
                }
                if (gg7.w1(this.currentAccount).B2()) {
                    rzg.b(this.currentAccount);
                    return;
                }
                kp7 kp7Var = new kp7(this, getParentActivity());
                kp7Var.C0(str, true);
                kp7Var.show();
                return;
            }
            s8d s8dVar = (s8d) E;
            su2 su2Var2 = this.h;
            int size = su2Var2.d.size();
            int size2 = su2Var2.L.size();
            sz9 sz9Var = su2Var2.f;
            int size3 = sz9Var.e.size();
            int size4 = sz9Var.j.size();
            if ((i2 < 0 || i2 >= size) && ((i2 <= size || i2 >= size + size2 + 1) && ((i2 <= size + size2 + 1 || i2 >= size + size4 + size2 + 1) && i2 > size + size4 + size2 + 1 && i2 <= size3 + size4 + size + size2 + 1))) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(s8dVar);
                getMessagesController().o4(arrayList, false);
                wi7.c0(this.currentAccount).s1(arrayList, null, false, true);
            }
            if (this.M) {
                n0(s8dVar, true, null);
                return;
            }
            if (this.N) {
                if (s8dVar.id != zhf.h(this.currentAccount).e()) {
                    this.O = true;
                    t1a.i(this.currentAccount).A(getParentActivity(), s8dVar);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", s8dVar.id);
            if (getMessagesController().C(bundle, this, null, null)) {
                presentFragment(new wu1(bundle), this.S);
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
        if ((view instanceof ViewGroup) && (((ViewGroup) view).getChildAt(0) instanceof vv2)) {
            ds4 ds4Var = this.s;
            if (ds4Var != null) {
                ds4Var.performClick();
                return;
            }
            return;
        }
        if (!bm6Var.i() && (view instanceof whf)) {
            t0((whf) view);
            return;
        }
        if ((this.I && i == 0) || S != 0) {
            Object O = this.b.O(this.b.S(i2), this.b.Q(i2));
            if (O instanceof s8d) {
                s8d s8dVar2 = (s8d) O;
                if (this.M) {
                    n0(s8dVar2, true, null);
                    return;
                }
                if (this.N) {
                    this.O = true;
                    t1a.i(this.currentAccount).A(getParentActivity(), s8dVar2);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", s8dVar2.id);
                if (getMessagesController().C(bundle2, this, null, null)) {
                    presentFragment(new wu1(bundle2), this.S);
                    return;
                }
                return;
            }
            if (O instanceof rv2) {
                ArrayList arrayList2 = ((rv2) O).e;
                String str2 = !arrayList2.isEmpty() ? (String) arrayList2.get(0) : null;
                if (str2 == null || getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131748748, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.X = M0;
                bfVar.V = rf6.M0(R.string.AppName, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), new y72((Object) this, (Object) str2, (byte) 11));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        if (this.J) {
            if (Q != 0) {
                if (Q == 1) {
                    presentFragment(new la1(null));
                    return;
                }
                return;
            } else if (gg7.w1(this.currentAccount).B2()) {
                rzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new bw5());
                return;
            }
        }
        if (i != 0) {
            if (Q == 0) {
                if (gg7.w1(this.currentAccount).B2()) {
                    rzg.b(this.currentAccount);
                    return;
                }
                long j = this.V;
                if (j == 0) {
                    j = this.U;
                }
                ug5 ug5Var = new ug5(null);
                ug5Var.d = j;
                presentFragment(ug5Var);
                return;
            }
            return;
        }
        if (Q == 0) {
            if (gg7.w1(this.currentAccount).B2()) {
                rzg.b(this.currentAccount);
                return;
            } else {
                presentFragment(new mg5(new Bundle()), false);
                return;
            }
        }
        if (Q == 1) {
            if (gg7.w1(this.currentAccount).B2()) {
                rzg.b(this.currentAccount);
                return;
            }
            SharedPreferences g1 = gg7.g1();
            boolean z = n21.a;
            presentFragment(new x8(0));
            g1.edit().putBoolean("channel_intro", true).commit();
        }
    }

    public final void s0() {
        if (gg7.w1(this.currentAccount).B2()) {
            rzg.b(this.currentAccount);
        } else {
            new kp7(this, getParentActivity()).show();
        }
    }

    public final void t0(ViewGroup viewGroup) {
        boolean z;
        boolean z2 = viewGroup instanceof whf;
        boolean z3 = true;
        bm6 bm6Var = this.d0;
        if (z2) {
            whf whfVar = (whf) viewGroup;
            long dialogId = whfVar.getDialogId();
            if (bm6Var.h(dialogId) >= 0) {
                bm6Var.l(dialogId);
                whfVar.c(false, true);
            } else if (whfVar.getCurrentObject() instanceof s8d) {
                bm6Var.k(dialogId, (s8d) whfVar.getCurrentObject());
                whfVar.c(true, true);
                z = true;
            }
            z = false;
        } else {
            if (!(viewGroup instanceof f09)) {
                return;
            }
            f09 f09Var = (f09) viewGroup;
            long dialogId2 = f09Var.getDialogId();
            if (bm6Var.h(dialogId2) >= 0) {
                bm6Var.l(dialogId2);
                f09Var.u(false, true);
            } else if (f09Var.getUser() != null) {
                bm6Var.k(dialogId2, f09Var.getUser());
                f09Var.u(true, true);
                z = true;
            }
            z = false;
        }
        if (!this.simpleActionBar.M()) {
            if (z) {
                pm.x1(this.fragmentView.findFocus());
                this.simpleActionBar.Z(bm6Var.m(), false);
                this.simpleActionBar.g0();
            }
            z3 = false;
        } else if (bm6Var.i()) {
            o0();
            return;
        }
        this.simpleActionBar.Z(bm6Var.m(), z3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // gn6
    public final void v() {
        if (this.f.K0() < 15) {
            this.d.E0(0);
            return;
        }
        vz6 vz6Var = this.e;
        vz6Var.b = 1;
        vz6Var.d(0, 0, false, false);
    }

    @Override // gn6
    public final void K() {
    }

    @Override // nag
    public final void W() {
    }

    @Override // nag
    public final void y() {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
