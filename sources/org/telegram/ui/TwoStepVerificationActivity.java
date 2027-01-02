package org.telegram.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements fq7 {
    public oed H;
    public boolean I;
    public byte[] J;
    public long K;
    public byte[] L;
    public boolean M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public aaa a;
    public boolean a0;
    public a89 b;
    public int b0;
    public vja c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public p39 e;
    public cef e0;
    public TextView f;
    public final ydf f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public bf s;
    private int turnPasswordOffRow;
    public q24 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new ydf(this, (byte) 0);
    }

    public static boolean h0(oed oedVar, boolean z) {
        return z ? !(oedVar.current_algo instanceof tlc) : ((oedVar.new_algo instanceof tlc) || (oedVar.current_algo instanceof tlc) || (oedVar.new_secure_algo instanceof qtc)) ? false : true;
    }

    public static void l0(oed oedVar) {
        rlc rlcVar = oedVar.new_algo;
        if (rlcVar instanceof slc) {
            slc slcVar = (slc) rlcVar;
            byte[] bArr = new byte[slcVar.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = slcVar.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            slcVar.salt1 = bArr;
        }
        ntc ntcVar = oedVar.new_secure_algo;
        if (ntcVar instanceof otc) {
            otc otcVar = (otc) ntcVar;
            byte[] bArr3 = new byte[otcVar.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = otcVar.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            otcVar.salt = bArr3;
        }
    }

    public final void A0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            aaa aaaVar = this.a;
            if (aaaVar != null) {
                aaaVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new x2b(this, z2, z, runnable), 10);
    }

    public final void B0() {
        bf bfVar;
        vja vjaVar = this.c;
        if (vjaVar != null) {
            vjaVar.b(false);
        }
        if (!this.I || (bfVar = this.s) == null) {
            return;
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        this.s = null;
    }

    public final void C0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.s != null) {
            return;
        }
        if (!this.I) {
            vja vjaVar = this.c;
            if (vjaVar != null) {
                vjaVar.b(true);
                return;
            }
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.s = bfVar;
        bfVar.m0 = false;
        if (z) {
            bfVar.r(300L);
        } else {
            bfVar.show();
        }
    }

    public final void D0(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            this.r.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            this.r.setText("");
        }
        pm.F3(5.0f, this.n, null);
    }

    public final void E0() {
        oed oedVar = this.H;
        if (oedVar.pending_reset_date == 0 && oedVar.has_recovery) {
            C0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new jwd((byte) 17), new xdf(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.H.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(md6.M0(2131745646, null), new q45(this, (byte) 5));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                String M0 = md6.M0(2131745621, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131745600, null);
                showDialog(bfVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
                i0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(md6.M0(2131745646, null), new q45(this, (byte) 4));
            alertDialog$Builder2.g(md6.M0(2131752532, null), null);
            String M02 = md6.M0(2131745621, null);
            bf bfVar2 = alertDialog$Builder2.a;
            bfVar2.V = M02;
            bfVar2.X = md6.M0(2131745594, null);
            showDialog(bfVar2);
            TextView textView = (TextView) bfVar2.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, null);
            }
        }
    }

    public final void F0(Runnable runnable) {
        byte[] bArr;
        oed oedVar = this.H;
        if (oedVar == null || oedVar.current_algo == null || (bArr = this.J) == null || bArr.length <= 0) {
            A0(runnable, true, oedVar != null);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void G0() {
        if (this.I) {
            return;
        }
        String obj = this.r.getText().toString();
        if (obj.length() == 0) {
            D0(false);
            return;
        }
        byte[] k1 = pm.k1(obj);
        C0(false);
        Utilities.e.b(new qwe((Object) this, (Object) k1, (byte) 22));
    }

    public final void H0() {
        C0(true);
        getConnectionsManager().sendRequest(new jwd((byte) 14), new xdf(this, (byte) 6));
    }

    public final void I0(oed oedVar, byte[] bArr, long j, byte[] bArr2) {
        this.H = oedVar;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        this.I = (bArr != null && bArr.length > 0) || !oedVar.has_password;
    }

    public final void J0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131742195, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(md6.M0(2131743284, null), null);
        alertDialog$Builder.g(md6.M0(2131750512, null), new q45(this, (byte) 1));
        fwe.X((TextView) alertDialog$Builder.o().d(-2), eve.k7, null);
    }

    public final void L0() {
        oed oedVar;
        int i;
        int i2;
        int i3;
        int i4 = this.Z;
        int i5 = this.S;
        int i6 = this.W;
        int i7 = this.X;
        int i8 = this.Y;
        int i9 = this.changePasswordRow;
        int i10 = this.N;
        int i11 = this.P;
        int i12 = this.Q;
        this.Z = 0;
        this.N = -1;
        this.O = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.S = -1;
        this.U = -1;
        this.V = -1;
        this.W = -1;
        this.X = -1;
        this.Y = -1;
        boolean z = this.x;
        byte b = 1;
        boolean z2 = (z || this.H == null || this.I) ? false : true;
        int i13 = 2;
        if (z2) {
            this.S = 0;
            this.U = 1;
            this.Z = 3;
            this.V = 2;
            oed oedVar2 = this.H;
            if (oedVar2 == null || oedVar2.pending_reset_date == 0 || getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
                int i14 = this.Z;
                int i15 = i14 + 1;
                this.Z = i15;
                this.W = i14;
                i13 = i15;
            } else {
                int i16 = this.Z;
                int i17 = i16 + 1;
                this.X = i16;
                int i18 = i16 + 2;
                this.Z = i18;
                this.Y = i17;
                i13 = i18;
            }
        } else if (z || (oedVar = this.H) == null) {
            i13 = 0;
        } else if (oedVar.has_password) {
            this.changePasswordRow = 0;
            this.Z = 2;
            this.turnPasswordOffRow = 1;
            if (oedVar.has_recovery) {
                i = 3;
                this.Z = 3;
                this.Q = 2;
            } else {
                i = 3;
                this.Z = 3;
                this.P = 2;
            }
            i13 = 4;
            this.Z = 4;
            this.R = i;
        } else {
            this.N = 0;
            this.Z = 2;
            this.O = 1;
        }
        aaa aaaVar = this.a;
        if (aaaVar != null) {
            if (i4 != i13 || i5 != this.S || i6 != (i2 = this.W) || i7 != this.X || i8 != (i3 = this.Y) || i9 != this.changePasswordRow || i10 != this.N || i11 != this.P || i12 != this.Q) {
                aaaVar.f();
            } else if (i3 >= 0) {
                aaaVar.g(i3);
            } else if (i2 >= 0) {
                aaaVar.g(i2);
            }
        }
        ydf ydfVar = this.f0;
        pm.r(ydfVar);
        if (this.Y >= 0) {
            pm.i3(ydfVar, 1000L);
        }
        if (this.fragmentView != null) {
            sja sjaVar = this.simpleActionBar;
            if (sjaVar != null) {
                sjaVar.setTitle((this.I && this.e0 == null) ? md6.M0(2131743282, null) : null);
            }
            this.c.c(z2, this.fragmentBeginToShow);
            if (!z2) {
                this.T = false;
                return;
            }
            if (this.T) {
                return;
            }
            this.T = true;
            boolean isEmpty = TextUtils.isEmpty(this.H.hint);
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (isEmpty) {
                editTextBoldCursor.setHint(md6.M0(2131748332, null));
            } else {
                editTextBoldCursor.setHint(this.H.hint);
            }
            pm.i3(new ydf(this, b), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.j7));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x026a  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 4));
        vja D = this.simpleActionBar.D(1, md6.M0(this.e0 != null ? 2131751277 : 2131747786, null), null, null);
        this.c = D;
        byte b = 0;
        D.a(false, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        fwe.h(eve.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setGravity(1);
        this.d.setTag(-33024);
        this.d.setLayoutParams(new l89(-1, -2));
        p39 p39Var = new p39(context);
        this.e = p39Var;
        p39Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.e.d();
        p39 p39Var2 = this.e;
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                p39Var2.setVisibility(i);
                this.d.addView(this.e, f2i.t(100, 100, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.f = textView;
                int i2 = eve.A6;
                fwe.X(textView, i2, null);
                this.f.setTextSize(1, 20.0f);
                this.f.setGravity(1);
                this.f.setTypeface(pm.o());
                TextView i3 = dja.i(this.d, this.f, f2i.t(-2, -2, 1, 24, 12, 24, 0), context);
                this.h = i3;
                fwe.X(i3, eve.x6, null);
                this.h.setTextSize(1, 15.0f);
                this.h.setGravity(1);
                this.h.setLineSpacing(pm.M(2.0f), 1.0f);
                this.d.addView(this.h, f2i.t(-2, -2, 1, 24, 8, 24, 20));
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.n = frameLayout3;
                frameLayout3.setLayoutParams(new l89(-1, -2));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 17.0f);
                fwe.X(this.r, i2, null);
                fwe.D(this.r, eve.B6, null);
                this.r.setBackground(null);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setSingleLine(true);
                this.r.setInputType(jq7.M1);
                this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setImeOptions(268435462);
                fwe.v(this.r, eve.f6, null);
                this.r.setCursorSize(pm.M(20.0f));
                this.r.setCursorWidth(1.5f);
                this.r.setContentDescription(md6.M0(2131751039, null));
                this.n.addView(this.r, f2i.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
                this.r.setOnEditorActionListener(new u6(this, (byte) 29));
                this.r.addTextChangedListener(new qcb(this, (byte) 5));
                q24 q24Var = new q24(context, null);
                this.w = q24Var;
                q24Var.b();
                frameLayout2.addView(this.w, f2i.c(-1.0f, -1));
                a89 a89Var = new a89(context, null);
                this.b = a89Var;
                a89Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new h66(1, false));
                this.b.setEmptyView(this.w);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout2.addView(this.b, 0, f2i.c(-1.0f, -1));
                a89 a89Var2 = this.b;
                aaa aaaVar = new aaa(this, context, (byte) 6);
                this.a = aaaVar;
                a89Var2.setAdapter(aaaVar);
                this.b.setOnItemClickListener(new aef(this, b));
                this.f.setText(md6.M0(2131742052, null));
                if (this.e0 == null) {
                    byte b2 = this.c0;
                    if (b2 == 1) {
                        this.h.setText(md6.M0(2131746744, null));
                    } else {
                        TextView textView2 = this.h;
                        if (b2 == 2) {
                            s98.p(null, null, 2131746747, new Object[]{this.d0}, textView2);
                        } else if (b2 == 3) {
                            s98.p(null, null, 2131746746, new Object[]{this.d0}, textView2);
                        } else {
                            textView2.setText(md6.M0(2131746745, null));
                        }
                    }
                } else {
                    this.h.setText(md6.M0(2131748330, null));
                }
                L0();
                return this.fragmentView;
            }
        }
        i = 8;
        p39Var2.setVisibility(i);
        this.d.addView(this.e, f2i.t(100, 100, 1, 0, 8, 0, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        int i22 = eve.A6;
        fwe.X(textView3, i22, null);
        this.f.setTextSize(1, 20.0f);
        this.f.setGravity(1);
        this.f.setTypeface(pm.o());
        TextView i32 = dja.i(this.d, this.f, f2i.t(-2, -2, 1, 24, 12, 24, 0), context);
        this.h = i32;
        fwe.X(i32, eve.x6, null);
        this.h.setTextSize(1, 15.0f);
        this.h.setGravity(1);
        this.h.setLineSpacing(pm.M(2.0f), 1.0f);
        this.d.addView(this.h, f2i.t(-2, -2, 1, 24, 8, 24, 20));
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.n = frameLayout32;
        frameLayout32.setLayoutParams(new l89(-1, -2));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor2;
        editTextBoldCursor2.setTextSize(1, 17.0f);
        fwe.X(this.r, i22, null);
        fwe.D(this.r, eve.B6, null);
        this.r.setBackground(null);
        this.r.setPadding(0, 0, 0, 0);
        this.r.setSingleLine(true);
        this.r.setInputType(jq7.M1);
        this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.r.setTypeface(Typeface.DEFAULT);
        this.r.setImeOptions(268435462);
        fwe.v(this.r, eve.f6, null);
        this.r.setCursorSize(pm.M(20.0f));
        this.r.setCursorWidth(1.5f);
        this.r.setContentDescription(md6.M0(2131751039, null));
        this.n.addView(this.r, f2i.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
        this.r.setOnEditorActionListener(new u6(this, (byte) 29));
        this.r.addTextChangedListener(new qcb(this, (byte) 5));
        q24 q24Var2 = new q24(context, null);
        this.w = q24Var2;
        q24Var2.b();
        frameLayout2.addView(this.w, f2i.c(-1.0f, -1));
        a89 a89Var3 = new a89(context, null);
        this.b = a89Var3;
        a89Var3.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new h66(1, false));
        this.b.setEmptyView(this.w);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout2.addView(this.b, 0, f2i.c(-1.0f, -1));
        a89 a89Var22 = this.b;
        aaa aaaVar2 = new aaa(this, context, (byte) 6);
        this.a = aaaVar2;
        a89Var22.setAdapter(aaaVar2);
        this.b.setOnItemClickListener(new aef(this, b));
        this.f.setText(md6.M0(2131742052, null));
        if (this.e0 == null) {
        }
        L0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == jq7.r0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.J = (byte[]) obj;
            }
            A0(null, false, false);
            L0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.b0 < 0) {
            super.finishFragment();
            return;
        }
        Bundle m = sr2.m("afterSignup", true);
        dl6 dl6Var = new dl6();
        dl6Var.B0(m);
        presentFragment(dl6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        return arrayList;
    }

    public final void i0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131752518, null), new q45(this, (byte) 2));
        alertDialog$Builder.g(md6.M0(2131752519, null), null);
        String M0 = md6.M0(2131752514, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131752520, null);
        showDialog(bfVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        kzd kzdVar = new kzd();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            kzdVar.password = new xyb();
        }
        kzdVar.new_settings = new ped();
        yhf.h(this.currentAccount).t();
        this.L = null;
        ped pedVar = kzdVar.new_settings;
        pedVar.flags = 3;
        pedVar.hint = "";
        pedVar.new_password_hash = new byte[0];
        pedVar.new_algo = new tlc();
        kzdVar.new_settings.email = "";
        C0(false);
        Utilities.e.b(new qwe((Object) this, (Object) kzdVar, (byte) 21));
    }

    public final yyb k0() {
        oed oedVar = this.H;
        rlc rlcVar = oedVar.current_algo;
        if (!(rlcVar instanceof slc)) {
            return null;
        }
        return x8i.d(this.J, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar);
    }

    public final /* synthetic */ void m0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            oed oedVar = (oed) tLObject;
            this.H = oedVar;
            l0(oedVar);
            jq7.f(this.currentAccount).k(jq7.s0, this.H);
            j0();
        }
    }

    public final /* synthetic */ void n0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            oed oedVar = (oed) tLObject;
            this.H = oedVar;
            l0(oedVar);
            jq7.f(this.currentAccount).k(jq7.s0, this.H);
            j0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.b0 < 0) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        K0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        p39 p39Var = this.e;
        if (p39Var == null) {
            return;
        }
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                p39Var.setVisibility(i);
            }
        }
        i = 8;
        p39Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        F0(null);
        L0();
        jq7.f(this.currentAccount).b(this, jq7.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        pm.r(this.f0);
        jq7.f(this.currentAccount).n(this, jq7.r0);
        this.y = true;
        bf bfVar = this.s;
        if (bfVar != null) {
            try {
                bfVar.dismiss();
            } catch (Exception e) {
                xc4.g(e, true);
            }
            this.s = null;
        }
        pm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            q24 q24Var = this.w;
            if (q24Var != null) {
                q24Var.setProgressBarColor(eve.v0(null, eve.b6, false));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.a0) {
                E0();
                this.a0 = false;
            } else if (this.M) {
                H0();
                this.M = false;
            }
        }
    }

    public final void p0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar != null && "SRP_ID_INVALID".equals(bvbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new xdf(this, (byte) 5), 8);
            return;
        }
        B0();
        if (bvbVar != null) {
            if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                J0(md6.M0(R.string.AppName, null), bvbVar.text);
                return;
            } else {
                int intValue = Utilities.A(bvbVar.text).intValue();
                J0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (dja.b(xfb.b, tLObject)) {
            this.H = null;
            this.J = new byte[0];
            jq7.f(this.currentAccount).k(jq7.t0, new Object[0]);
            jq7.f(this.currentAccount).k(jq7.s0, new Object[0]);
            finishFragment();
        }
    }

    public final void r0(kzd kzdVar) {
        if (kzdVar.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new xdf(this, (byte) 3), 8);
                return;
            }
            kzdVar.password = k0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(kzdVar, new xdf(this, (byte) 4), 10);
    }

    public final void s0(int i) {
        if (i == this.W) {
            E0();
            return;
        }
        if (i == this.X) {
            i0();
            return;
        }
        if (i == this.N || i == this.changePasswordRow) {
            mef mefVar = new mef(this.currentAccount, 0, this.H);
            mefVar.O.add(this);
            mefVar.L0(this.J, this.K, this.L, false);
            presentFragment(mefVar);
            return;
        }
        byte b = 3;
        if (i == this.P || i == this.Q) {
            mef mefVar2 = new mef(this.currentAccount, 3, this.H);
            mefVar2.O.add(this);
            mefVar2.L0(this.J, this.K, this.L, true);
            presentFragment(mefVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743291, null);
            if (this.H.has_secure_values) {
                StringBuilder l = b50.l(M0, "\n\n");
                l.append(md6.M0(2131743292, null));
                M0 = l.toString();
            }
            String M02 = md6.M0(2131743290, null);
            String M03 = md6.M0(2131751358, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.X = M0;
            bfVar.V = M02;
            alertDialog$Builder.j(M03, new q45(this, b));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                fwe.X(textView, eve.k7, null);
            }
        }
    }

    public final void t0(bvb bvbVar, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (bvbVar == null) {
            this.x = false;
            oed oedVar = (oed) tLObject;
            this.H = oedVar;
            if (!h0(oedVar, false)) {
                sk.u0(getParentActivity(), md6.M0(2131743171, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.J;
                this.I = (bArr != null && bArr.length > 0) || !this.H.has_password;
            }
            l0(this.H);
            jq7.f(this.currentAccount).k(jq7.s0, this.H);
        }
        if (runnable != null) {
            runnable.run();
        }
        L0();
    }

    public final void u0(bvb bvbVar, TLObject tLObject) {
        B0();
        if (bvbVar != null) {
            if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                J0(md6.M0(R.string.AppName, null), bvbVar.text);
                return;
            } else {
                int intValue = Utilities.A(bvbVar.text).intValue();
                J0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        oed oedVar = this.H;
        oedVar.email_unconfirmed_pattern = ((pgd) tLObject).email_pattern;
        bef befVar = new bef(this, this.currentAccount, oedVar);
        befVar.O.add(this);
        befVar.L0(this.J, this.K, this.L, false);
        presentFragment(befVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(byte[] bArr, boolean z) {
        if (this.e0 == null || !z) {
            B0();
        }
        if (!z) {
            sk.u0(getParentActivity(), md6.M0(2131743171, null), true);
            return;
        }
        this.J = bArr;
        this.I = true;
        if (this.e0 != null) {
            pm.x1(this.r);
            this.e0.e(k0());
            return;
        }
        if (!TextUtils.isEmpty(this.H.email_unconfirmed_pattern)) {
            mef mefVar = new mef(this.currentAccount, 5, this.H);
            mefVar.L0(this.J, this.K, this.L, true);
            presentFragment(mefVar, true);
            return;
        }
        pm.x1(this.r);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        twoStepVerificationActivity.I = true;
        twoStepVerificationActivity.J = this.J;
        twoStepVerificationActivity.H = this.H;
        twoStepVerificationActivity.L = this.L;
        twoStepVerificationActivity.K = this.K;
        presentFragment(twoStepVerificationActivity, true);
    }

    public final void w0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] t;
        qed qedVar = (qed) tLObject;
        xtc xtcVar = qedVar.secure_settings;
        byte b = 0;
        if (xtcVar != null) {
            this.L = xtcVar.secure_secret;
            ntc ntcVar = xtcVar.secure_algo;
            if (ntcVar instanceof otc) {
                t = Utilities.m(bArr, ((otc) ntcVar).salt);
            } else if (!(ntcVar instanceof ptc)) {
                z = false;
                pm.h3(new zdf(this, z, bArr2, b));
            } else {
                byte[] bArr3 = ((ptc) ntcVar).salt;
                t = Utilities.t(bArr3, bArr, bArr3);
            }
            this.K = qedVar.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(t, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(t, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            xtc xtcVar2 = qedVar.secure_settings;
            if (!i48.a1(xtcVar2.secure_secret, Long.valueOf(xtcVar2.secure_secret_id))) {
                kzd kzdVar = new kzd();
                kzdVar.password = k0();
                ped pedVar = new ped();
                kzdVar.new_settings = pedVar;
                pedVar.new_secure_settings = new xtc();
                xtc xtcVar3 = kzdVar.new_settings.new_secure_settings;
                xtcVar3.secure_secret = new byte[0];
                xtcVar3.secure_algo = new qtc();
                kzdVar.new_settings.new_secure_settings.secure_secret_id = 0L;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(kzdVar, new gf1((byte) 2));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        pm.h3(new zdf(this, z, bArr2, b));
    }

    public final /* synthetic */ void x0(bvb bvbVar, TLObject tLObject) {
        if (bvbVar == null) {
            oed oedVar = (oed) tLObject;
            this.H = oedVar;
            l0(oedVar);
            jq7.f(this.currentAccount).k(jq7.s0, this.H);
            G0();
        }
    }

    public final void y0(bvb bvbVar) {
        if ("SRP_ID_INVALID".equals(bvbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new xdf(this, (byte) 2), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(bvbVar.text)) {
            D0(true);
        } else if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
            J0(md6.M0(R.string.AppName, null), bvbVar.text);
        } else {
            int intValue = Utilities.A(bvbVar.text).intValue();
            J0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void z0(byte[] bArr) {
        zwd zwdVar = new zwd();
        rlc rlcVar = this.H.current_algo;
        byte[] c = rlcVar instanceof slc ? x8i.c(bArr, (slc) rlcVar) : null;
        x4f x4fVar = new x4f(this, bArr, c, (byte) 1);
        oed oedVar = this.H;
        rlc rlcVar2 = oedVar.current_algo;
        if (!(rlcVar2 instanceof slc)) {
            bvb bvbVar = new bvb();
            bvbVar.text = "PASSWORD_HASH_INVALID";
            x4fVar.run(null, bvbVar);
            return;
        }
        yyb d = x8i.d(c, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar2);
        zwdVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(zwdVar, x4fVar, 10);
            return;
        }
        bvb bvbVar2 = new bvb();
        bvbVar2.text = "ALGO_INVALID";
        x4fVar.run(null, bvbVar2);
    }
}
