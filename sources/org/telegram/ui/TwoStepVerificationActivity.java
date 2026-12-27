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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements m28 {
    public TL_account.Password H;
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
    public aae a;
    public boolean a0;
    public pn9 b;
    public int b0;
    public r3b c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public ti9 e;
    public bae e0;
    public TextView f;
    public final w9e f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public df s;
    private int turnPasswordOffRow;
    public v94 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new w9e(this, (byte) 0);
    }

    public static boolean j0(TL_account.Password password, boolean z) {
        return z ? !(password.current_algo instanceof h5c) : ((password.new_algo instanceof h5c) || (password.current_algo instanceof h5c) || (password.new_secure_algo instanceof r6c)) ? false : true;
    }

    public static void n0(TL_account.Password password) {
        f5c f5cVar = password.new_algo;
        if (f5cVar instanceof g5c) {
            g5c g5cVar = (g5c) f5cVar;
            byte[] bArr = new byte[g5cVar.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = g5cVar.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            g5cVar.salt1 = bArr;
        }
        o6c o6cVar = password.new_secure_algo;
        if (o6cVar instanceof p6c) {
            p6c p6cVar = (p6c) o6cVar;
            byte[] bArr3 = new byte[p6cVar.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = p6cVar.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            p6cVar.salt = bArr3;
        }
    }

    public final void A0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            aae aaeVar = this.a;
            if (aaeVar != null) {
                aaeVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new vnb(this, z2, z, runnable), 10);
    }

    public final void B0() {
        df dfVar;
        r3b r3bVar = this.c;
        if (r3bVar != null) {
            r3bVar.b(false);
        }
        if (!this.I || (dfVar = this.s) == null) {
            return;
        }
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            lk4.g(e, true);
        }
        this.s = null;
    }

    public final void C0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.s != null) {
            return;
        }
        if (!this.I) {
            r3b r3bVar = this.c;
            if (r3bVar != null) {
                r3bVar.b(true);
                return;
            }
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        this.s = dfVar;
        dfVar.m0 = false;
        if (z) {
            dfVar.r(300L);
        } else {
            dfVar.show();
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
        an.F3(5.0f, this.n, null);
    }

    public final void E0() {
        TL_account.Password password = this.H;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            C0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new sqc((byte) 10), new v9e(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.H.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(oo6.M0(2131745679, null), new id5(this, (byte) 5));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                String M0 = oo6.M0(2131745654, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131745633, null);
                showDialog(dfVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
                k0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(oo6.M0(2131745679, null), new id5(this, (byte) 4));
            alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
            String M02 = oo6.M0(2131745654, null);
            df dfVar2 = alertDialog$Builder2.a;
            dfVar2.V = M02;
            dfVar2.X = oo6.M0(2131745627, null);
            showDialog(dfVar2);
            TextView textView = (TextView) dfVar2.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        }
    }

    public final void F0(Runnable runnable) {
        byte[] bArr;
        TL_account.Password password = this.H;
        if (password == null || password.current_algo == null || (bArr = this.J) == null || bArr.length <= 0) {
            A0(runnable, true, password != null);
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
        byte[] k1 = an.k1(obj);
        C0(false);
        Utilities.e.b(new vvd((Object) this, (Object) k1, (byte) 16));
    }

    public final void H0() {
        C0(true);
        getConnectionsManager().sendRequest(new sqc((byte) 9), new v9e(this, (byte) 6));
    }

    public final void I0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        this.H = password;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        this.I = (bArr != null && bArr.length > 0) || !password.has_password;
    }

    public final void J0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        showDialog(dfVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131742294, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(oo6.M0(2131743382, null), null);
        alertDialog$Builder.g(oo6.M0(2131750512, null), new id5(this, (byte) 1));
        hrd.X((TextView) alertDialog$Builder.o().d(-2), fqd.k7, null);
    }

    public final void L0() {
        TL_account.Password password;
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
            TL_account.Password password2 = this.H;
            if (password2 == null || password2.pending_reset_date == 0 || getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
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
        } else if (z || (password = this.H) == null) {
            i13 = 0;
        } else if (password.has_password) {
            this.changePasswordRow = 0;
            this.Z = 2;
            this.turnPasswordOffRow = 1;
            if (password.has_recovery) {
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
        aae aaeVar = this.a;
        if (aaeVar != null) {
            if (i4 != i13 || i5 != this.S || i6 != (i2 = this.W) || i7 != this.X || i8 != (i3 = this.Y) || i9 != this.changePasswordRow || i10 != this.N || i11 != this.P || i12 != this.Q) {
                aaeVar.f();
            } else if (i3 >= 0) {
                aaeVar.g(i3);
            } else if (i2 >= 0) {
                aaeVar.g(i2);
            }
        }
        w9e w9eVar = this.f0;
        an.r(w9eVar);
        if (this.Y >= 0) {
            an.i3(w9eVar, 1000L);
        }
        if (this.fragmentView != null) {
            o3b o3bVar = this.simpleActionBar;
            if (o3bVar != null) {
                o3bVar.setTitle((this.I && this.e0 == null) ? oo6.M0(2131743380, null) : null);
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
                editTextBoldCursor.setHint(oo6.M0(2131748365, null));
            } else {
                editTextBoldCursor.setHint(this.H.hint);
            }
            an.i3(new w9e(this, b), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.j7));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.c6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x026b  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 23));
        r3b D = this.simpleActionBar.D(1, oo6.M0(this.e0 != null ? 2131751277 : 2131747819, null), null, null);
        this.c = D;
        byte b = 0;
        D.a(false, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hrd.h(fqd.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setGravity(1);
        this.d.setTag(-33024);
        this.d.setLayoutParams(new co9(-1, -2));
        ti9 ti9Var = new ti9(context);
        this.e = ti9Var;
        ti9Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.e.d();
        ti9 ti9Var2 = this.e;
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                ti9Var2.setVisibility(i);
                this.d.addView(this.e, hyg.t(100, 100, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.f = textView;
                int i2 = fqd.A6;
                hrd.X(textView, i2, null);
                this.f.setTextSize(1, 20.0f);
                this.f.setGravity(1);
                this.f.setTypeface(an.o());
                TextView l = dd9.l(this.d, this.f, hyg.t(-2, -2, 1, 24, 12, 24, 0), context);
                this.h = l;
                hrd.X(l, fqd.x6, null);
                this.h.setTextSize(1, 15.0f);
                this.h.setGravity(1);
                this.h.setLineSpacing(an.M(2.0f), 1.0f);
                this.d.addView(this.h, hyg.t(-2, -2, 1, 24, 8, 24, 20));
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.n = frameLayout3;
                frameLayout3.setLayoutParams(new co9(-1, -2));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 17.0f);
                hrd.X(this.r, i2, null);
                hrd.D(this.r, fqd.B6, null);
                this.r.setBackground(null);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setSingleLine(true);
                this.r.setInputType(q28.M1);
                this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setImeOptions(268435462);
                hrd.v(this.r, fqd.f6, null);
                this.r.setCursorSize(an.M(20.0f));
                this.r.setCursorWidth(1.5f);
                this.r.setContentDescription(oo6.M0(2131751039, null));
                this.n.addView(this.r, hyg.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
                this.r.setOnEditorActionListener(new t6(this, (byte) 29));
                this.r.addTextChangedListener(new gs6(this, (byte) 25));
                v94 v94Var = new v94(context, null);
                this.w = v94Var;
                v94Var.b();
                frameLayout2.addView(this.w, hyg.c(-1.0f, -1));
                pn9 pn9Var = new pn9(context, null);
                this.b = pn9Var;
                pn9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new vh6(1, false));
                this.b.setEmptyView(this.w);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout2.addView(this.b, 0, hyg.c(-1.0f, -1));
                pn9 pn9Var2 = this.b;
                aae aaeVar = new aae(this, context);
                this.a = aaeVar;
                pn9Var2.setAdapter(aaeVar);
                this.b.setOnItemClickListener(new y9e(this, b));
                this.f.setText(oo6.M0(2131742151, null));
                if (this.e0 == null) {
                    byte b2 = this.c0;
                    if (b2 == 1) {
                        this.h.setText(oo6.M0(2131746777, null));
                    } else {
                        TextView textView2 = this.h;
                        if (b2 == 2) {
                            dd9.q(null, null, 2131746780, new Object[]{this.d0}, textView2);
                        } else if (b2 == 3) {
                            dd9.q(null, null, 2131746779, new Object[]{this.d0}, textView2);
                        } else {
                            textView2.setText(oo6.M0(2131746778, null));
                        }
                    }
                } else {
                    this.h.setText(oo6.M0(2131748363, null));
                }
                L0();
                return this.fragmentView;
            }
        }
        i = 8;
        ti9Var2.setVisibility(i);
        this.d.addView(this.e, hyg.t(100, 100, 1, 0, 8, 0, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        int i22 = fqd.A6;
        hrd.X(textView3, i22, null);
        this.f.setTextSize(1, 20.0f);
        this.f.setGravity(1);
        this.f.setTypeface(an.o());
        TextView l2 = dd9.l(this.d, this.f, hyg.t(-2, -2, 1, 24, 12, 24, 0), context);
        this.h = l2;
        hrd.X(l2, fqd.x6, null);
        this.h.setTextSize(1, 15.0f);
        this.h.setGravity(1);
        this.h.setLineSpacing(an.M(2.0f), 1.0f);
        this.d.addView(this.h, hyg.t(-2, -2, 1, 24, 8, 24, 20));
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.n = frameLayout32;
        frameLayout32.setLayoutParams(new co9(-1, -2));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor2;
        editTextBoldCursor2.setTextSize(1, 17.0f);
        hrd.X(this.r, i22, null);
        hrd.D(this.r, fqd.B6, null);
        this.r.setBackground(null);
        this.r.setPadding(0, 0, 0, 0);
        this.r.setSingleLine(true);
        this.r.setInputType(q28.M1);
        this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.r.setTypeface(Typeface.DEFAULT);
        this.r.setImeOptions(268435462);
        hrd.v(this.r, fqd.f6, null);
        this.r.setCursorSize(an.M(20.0f));
        this.r.setCursorWidth(1.5f);
        this.r.setContentDescription(oo6.M0(2131751039, null));
        this.n.addView(this.r, hyg.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
        this.r.setOnEditorActionListener(new t6(this, (byte) 29));
        this.r.addTextChangedListener(new gs6(this, (byte) 25));
        v94 v94Var2 = new v94(context, null);
        this.w = v94Var2;
        v94Var2.b();
        frameLayout2.addView(this.w, hyg.c(-1.0f, -1));
        pn9 pn9Var3 = new pn9(context, null);
        this.b = pn9Var3;
        pn9Var3.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new vh6(1, false));
        this.b.setEmptyView(this.w);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout2.addView(this.b, 0, hyg.c(-1.0f, -1));
        pn9 pn9Var22 = this.b;
        aae aaeVar2 = new aae(this, context);
        this.a = aaeVar2;
        pn9Var22.setAdapter(aaeVar2);
        this.b.setOnItemClickListener(new y9e(this, b));
        this.f.setText(oo6.M0(2131742151, null));
        if (this.e0 == null) {
        }
        L0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == q28.r0) {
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
        Bundle m = rw2.m("afterSignup", true);
        jw6 jw6Var = new jw6();
        jw6Var.B0(m);
        presentFragment(jw6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(oo6.M0(2131752518, null), new id5(this, (byte) 2));
        alertDialog$Builder.g(oo6.M0(2131752519, null), null);
        String M0 = oo6.M0(2131752514, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131752520, null);
        showDialog(dfVar);
    }

    public final void l0() {
        vtc vtcVar = new vtc();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            vtcVar.password = new v2c();
        }
        vtcVar.new_settings = new TL_account.passwordInputSettings();
        aee.h(this.currentAccount).t();
        this.L = null;
        TL_account.passwordInputSettings passwordinputsettings = vtcVar.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new h5c();
        vtcVar.new_settings.email = "";
        C0(false);
        Utilities.e.b(new vvd((Object) this, (Object) vtcVar, (byte) 14));
    }

    public final w2c m0() {
        TL_account.Password password = this.H;
        f5c f5cVar = password.current_algo;
        if (!(f5cVar instanceof g5c)) {
            return null;
        }
        return o4h.d(this.J, password.srp_id, password.srp_B, (g5c) f5cVar);
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            n0(password);
            q28.f(this.currentAccount).k(q28.s0, this.H);
            l0();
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
        ti9 ti9Var = this.e;
        if (ti9Var == null) {
            return;
        }
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                ti9Var.setVisibility(i);
            }
        }
        i = 8;
        ti9Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        F0(null);
        L0();
        q28.f(this.currentAccount).b(this, q28.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        an.r(this.f0);
        q28.f(this.currentAccount).n(this, q28.r0);
        this.y = true;
        df dfVar = this.s;
        if (dfVar != null) {
            try {
                dfVar.dismiss();
            } catch (Exception e) {
                lk4.g(e, true);
            }
            this.s = null;
        }
        an.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            v94 v94Var = this.w;
            if (v94Var != null) {
                v94Var.setProgressBarColor(fqd.v0(null, fqd.b6, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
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

    public final /* synthetic */ void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            n0(password);
            q28.f(this.currentAccount).k(q28.s0, this.H);
            l0();
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new v9e(this, (byte) 5), 8);
            return;
        }
        B0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                J0(oo6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                J0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.H = null;
            this.J = new byte[0];
            q28.f(this.currentAccount).k(q28.t0, new Object[0]);
            q28.f(this.currentAccount).k(q28.s0, new Object[0]);
            finishFragment();
        }
    }

    public final void r0(vtc vtcVar) {
        if (vtcVar.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new v9e(this, (byte) 3), 8);
                return;
            }
            vtcVar.password = m0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(vtcVar, new v9e(this, (byte) 4), 10);
    }

    public final void s0(int i) {
        if (i == this.W) {
            E0();
            return;
        }
        if (i == this.X) {
            k0();
            return;
        }
        if (i == this.N || i == this.changePasswordRow) {
            mae maeVar = new mae(this.currentAccount, 0, this.H);
            maeVar.O.add(this);
            maeVar.L0(this.J, this.K, this.L, false);
            presentFragment(maeVar);
            return;
        }
        byte b = 3;
        if (i == this.P || i == this.Q) {
            mae maeVar2 = new mae(this.currentAccount, 3, this.H);
            maeVar2.O.add(this);
            maeVar2.L0(this.J, this.K, this.L, true);
            presentFragment(maeVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = oo6.M0(2131743389, null);
            if (this.H.has_secure_values) {
                StringBuilder l = w50.l(M0, "\n\n");
                l.append(oo6.M0(2131743390, null));
                M0 = l.toString();
            }
            String M02 = oo6.M0(2131743388, null);
            String M03 = oo6.M0(2131751358, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.X = M0;
            dfVar.V = M02;
            alertDialog$Builder.j(M03, new id5(this, b));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, null);
            }
        }
    }

    public final void t0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.x = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            if (!j0(password, false)) {
                dl.u0(getParentActivity(), oo6.M0(2131743269, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.J;
                this.I = (bArr != null && bArr.length > 0) || !this.H.has_password;
            }
            n0(this.H);
            q28.f(this.currentAccount).k(q28.s0, this.H);
        }
        if (runnable != null) {
            runnable.run();
        }
        L0();
    }

    public final void u0(TLObject tLObject, TLRPC.TL_error tL_error) {
        B0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                J0(oo6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                J0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.H;
        password.email_unconfirmed_pattern = ((chc) tLObject).email_pattern;
        z9e z9eVar = new z9e(this, this.currentAccount, password);
        z9eVar.O.add(this);
        z9eVar.L0(this.J, this.K, this.L, false);
        presentFragment(z9eVar);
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
            dl.u0(getParentActivity(), oo6.M0(2131743269, null), true);
            return;
        }
        this.J = bArr;
        this.I = true;
        if (this.e0 != null) {
            an.x1(this.r);
            this.e0.e(m0());
            return;
        }
        if (!TextUtils.isEmpty(this.H.email_unconfirmed_pattern)) {
            mae maeVar = new mae(this.currentAccount, 5, this.H);
            maeVar.L0(this.J, this.K, this.L, true);
            presentFragment(maeVar, true);
            return;
        }
        an.x1(this.r);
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
        byte[] s;
        TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) tLObject;
        y6c y6cVar = passwordsettings.secure_settings;
        byte b = 0;
        if (y6cVar != null) {
            this.L = y6cVar.secure_secret;
            o6c o6cVar = y6cVar.secure_algo;
            if (o6cVar instanceof p6c) {
                s = Utilities.m(bArr, ((p6c) o6cVar).salt);
            } else if (!(o6cVar instanceof q6c)) {
                z = false;
                an.h3(new x9e(this, z, bArr2, b));
            } else {
                byte[] bArr3 = ((q6c) o6cVar).salt;
                s = Utilities.s(bArr3, bArr, bArr3);
            }
            this.K = passwordsettings.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            y6c y6cVar2 = passwordsettings.secure_settings;
            if (!rg8.a1(y6cVar2.secure_secret, Long.valueOf(y6cVar2.secure_secret_id))) {
                vtc vtcVar = new vtc();
                vtcVar.password = m0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                vtcVar.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new y6c();
                y6c y6cVar3 = vtcVar.new_settings.new_secure_settings;
                y6cVar3.secure_secret = new byte[0];
                y6cVar3.secure_algo = new r6c();
                TL_account.passwordInputSettings passwordinputsettings2 = vtcVar.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(vtcVar, new bj2(b));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        an.h3(new x9e(this, z, bArr2, b));
    }

    public final /* synthetic */ void x0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.H = password;
            n0(password);
            q28.f(this.currentAccount).k(q28.s0, this.H);
            G0();
        }
    }

    public final void y0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new v9e(this, (byte) 2), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            D0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            J0(oo6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            J0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void z0(byte[] bArr) {
        irc ircVar = new irc();
        f5c f5cVar = this.H.current_algo;
        byte[] c = f5cVar instanceof g5c ? o4h.c(bArr, (g5c) f5cVar) : null;
        l39 l39Var = new l39(this, bArr, c, (byte) 28);
        TL_account.Password password = this.H;
        f5c f5cVar2 = password.current_algo;
        if (!(f5cVar2 instanceof g5c)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            l39Var.run(null, tL_error);
            return;
        }
        w2c d = o4h.d(c, password.srp_id, password.srp_B, (g5c) f5cVar2);
        ircVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ircVar, l39Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        l39Var.run(null, tL_error2);
    }
}
