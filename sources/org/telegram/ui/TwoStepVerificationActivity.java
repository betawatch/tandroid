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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements ax7 {
    public j6d H;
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
    public n82 a;
    public boolean a0;
    public ch9 b;
    public int b0;
    public jva c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public lc9 e;
    public y5f e0;
    public TextView f;
    public final t5f f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public ze s;
    private int turnPasswordOffRow;
    public h64 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new t5f(this, (byte) 0);
    }

    public static boolean j0(j6d j6dVar, boolean z) {
        return z ? !(j6dVar.current_algo instanceof pkc) : ((j6dVar.new_algo instanceof pkc) || (j6dVar.current_algo instanceof pkc) || (j6dVar.new_secure_algo instanceof ppc)) ? false : true;
    }

    public static void n0(j6d j6dVar) {
        nkc nkcVar = j6dVar.new_algo;
        if (nkcVar instanceof okc) {
            okc okcVar = (okc) nkcVar;
            byte[] bArr = new byte[okcVar.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = okcVar.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            okcVar.salt1 = bArr;
        }
        mpc mpcVar = j6dVar.new_secure_algo;
        if (mpcVar instanceof npc) {
            npc npcVar = (npc) mpcVar;
            byte[] bArr3 = new byte[npcVar.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = npcVar.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            npcVar.salt = bArr3;
        }
    }

    public final void A0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            n82 n82Var = this.a;
            if (n82Var != null) {
                n82Var.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new ffb(this, z2, z, runnable), 10);
    }

    public final void B0() {
        ze zeVar;
        jva jvaVar = this.c;
        if (jvaVar != null) {
            jvaVar.b(false);
        }
        if (!this.I || (zeVar = this.s) == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        this.s = null;
    }

    public final void C0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.s != null) {
            return;
        }
        if (!this.I) {
            jva jvaVar = this.c;
            if (jvaVar != null) {
                jvaVar.b(true);
                return;
            }
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.s = zeVar;
        zeVar.m0 = false;
        if (z) {
            zeVar.r(300L);
        } else {
            zeVar.show();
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
        nm.F3(5.0f, this.n, null);
    }

    public final void E0() {
        j6d j6dVar = this.H;
        if (j6dVar.pending_reset_date == 0 && j6dVar.has_recovery) {
            C0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 17), new s5f(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.H.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(fj6.M0(2131745646, null), new h95(this, (byte) 5));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                String M0 = fj6.M0(2131745621, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131745600, null);
                showDialog(zeVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
                k0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(fj6.M0(2131745646, null), new h95(this, (byte) 4));
            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
            String M02 = fj6.M0(2131745621, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M02;
            zeVar2.X = fj6.M0(2131745594, null);
            showDialog(zeVar2);
            TextView textView = (TextView) zeVar2.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        }
    }

    public final void F0(Runnable runnable) {
        byte[] bArr;
        j6d j6dVar = this.H;
        if (j6dVar == null || j6dVar.current_algo == null || (bArr = this.J) == null || bArr.length <= 0) {
            A0(runnable, true, j6dVar != null);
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
        byte[] k1 = nm.k1(obj);
        C0(false);
        Utilities.e.b(new lne((Object) this, (Object) k1, (byte) 22));
    }

    public final void H0() {
        C0(true);
        getConnectionsManager().sendRequest(new cnd((byte) 14), new s5f(this, (byte) 6));
    }

    public final void I0(j6d j6dVar, byte[] bArr, long j, byte[] bArr2) {
        this.H = j6dVar;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        this.I = (bArr != null && bArr.length > 0) || !j6dVar.has_password;
    }

    public final void J0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131742259, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(fj6.M0(2131743348, null), null);
        alertDialog$Builder.g(fj6.M0(2131750512, null), new h95(this, (byte) 1));
        ane.X((TextView) alertDialog$Builder.o().d(-2), yle.k7, null);
    }

    public final void L0() {
        j6d j6dVar;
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
            j6d j6dVar2 = this.H;
            if (j6dVar2 == null || j6dVar2.pending_reset_date == 0 || getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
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
        } else if (z || (j6dVar = this.H) == null) {
            i13 = 0;
        } else if (j6dVar.has_password) {
            this.changePasswordRow = 0;
            this.Z = 2;
            this.turnPasswordOffRow = 1;
            if (j6dVar.has_recovery) {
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
        n82 n82Var = this.a;
        if (n82Var != null) {
            if (i4 != i13 || i5 != this.S || i6 != (i2 = this.W) || i7 != this.X || i8 != (i3 = this.Y) || i9 != this.changePasswordRow || i10 != this.N || i11 != this.P || i12 != this.Q) {
                n82Var.f();
            } else if (i3 >= 0) {
                n82Var.g(i3);
            } else if (i2 >= 0) {
                n82Var.g(i2);
            }
        }
        t5f t5fVar = this.f0;
        nm.r(t5fVar);
        if (this.Y >= 0) {
            nm.i3(t5fVar, 1000L);
        }
        if (this.fragmentView != null) {
            gva gvaVar = this.simpleActionBar;
            if (gvaVar != null) {
                gvaVar.setTitle((this.I && this.e0 == null) ? fj6.M0(2131743346, null) : null);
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
                editTextBoldCursor.setHint(fj6.M0(2131748332, null));
            } else {
                editTextBoldCursor.setHint(this.H.hint);
            }
            nm.i3(new t5f(this, b), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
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
        byte b = 28;
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, b));
        jva D = this.simpleActionBar.D(1, fj6.M0(this.e0 != null ? 2131751277 : 2131747786, null), null, null);
        this.c = D;
        byte b2 = 0;
        D.a(false, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ane.h(yle.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setGravity(1);
        this.d.setTag(-33024);
        this.d.setLayoutParams(new oh9(-1, -2));
        lc9 lc9Var = new lc9(context);
        this.e = lc9Var;
        lc9Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.e.d();
        lc9 lc9Var2 = this.e;
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                lc9Var2.setVisibility(i);
                this.d.addView(this.e, euh.t(100, 100, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.f = textView;
                int i2 = yle.A6;
                ane.X(textView, i2, null);
                this.f.setTextSize(1, 20.0f);
                this.f.setGravity(1);
                this.f.setTypeface(nm.o());
                TextView l = y69.l(this.d, this.f, euh.t(-2, -2, 1, 24, 12, 24, 0), context);
                this.h = l;
                ane.X(l, yle.x6, null);
                this.h.setTextSize(1, 15.0f);
                this.h.setGravity(1);
                this.h.setLineSpacing(nm.M(2.0f), 1.0f);
                this.d.addView(this.h, euh.t(-2, -2, 1, 24, 8, 24, 20));
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.n = frameLayout3;
                frameLayout3.setLayoutParams(new oh9(-1, -2));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 17.0f);
                ane.X(this.r, i2, null);
                ane.D(this.r, yle.B6, null);
                this.r.setBackground(null);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setSingleLine(true);
                this.r.setInputType(ex7.M1);
                this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setImeOptions(268435462);
                ane.v(this.r, yle.f6, null);
                this.r.setCursorSize(nm.M(20.0f));
                this.r.setCursorWidth(1.5f);
                this.r.setContentDescription(fj6.M0(2131751039, null));
                this.n.addView(this.r, euh.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
                this.r.setOnEditorActionListener(new s6(this, (byte) 29));
                this.r.addTextChangedListener(new w5f(this, b2));
                h64 h64Var = new h64(context, null);
                this.w = h64Var;
                h64Var.b();
                frameLayout2.addView(this.w, euh.c(-1.0f, -1));
                ch9 ch9Var = new ch9(context, null);
                this.b = ch9Var;
                ch9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new xb6(1, false));
                this.b.setEmptyView(this.w);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout2.addView(this.b, 0, euh.c(-1.0f, -1));
                ch9 ch9Var2 = this.b;
                n82 n82Var = new n82(this, context, b);
                this.a = n82Var;
                ch9Var2.setAdapter(n82Var);
                this.b.setOnItemClickListener(new v5f(this, b2));
                this.f.setText(fj6.M0(2131742116, null));
                if (this.e0 == null) {
                    byte b3 = this.c0;
                    if (b3 == 1) {
                        this.h.setText(fj6.M0(2131746744, null));
                    } else {
                        TextView textView2 = this.h;
                        if (b3 == 2) {
                            y69.q(null, null, 2131746747, new Object[]{this.d0}, textView2);
                        } else if (b3 == 3) {
                            y69.q(null, null, 2131746746, new Object[]{this.d0}, textView2);
                        } else {
                            textView2.setText(fj6.M0(2131746745, null));
                        }
                    }
                } else {
                    this.h.setText(fj6.M0(2131748330, null));
                }
                L0();
                return this.fragmentView;
            }
        }
        i = 8;
        lc9Var2.setVisibility(i);
        this.d.addView(this.e, euh.t(100, 100, 1, 0, 8, 0, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        int i22 = yle.A6;
        ane.X(textView3, i22, null);
        this.f.setTextSize(1, 20.0f);
        this.f.setGravity(1);
        this.f.setTypeface(nm.o());
        TextView l2 = y69.l(this.d, this.f, euh.t(-2, -2, 1, 24, 12, 24, 0), context);
        this.h = l2;
        ane.X(l2, yle.x6, null);
        this.h.setTextSize(1, 15.0f);
        this.h.setGravity(1);
        this.h.setLineSpacing(nm.M(2.0f), 1.0f);
        this.d.addView(this.h, euh.t(-2, -2, 1, 24, 8, 24, 20));
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.n = frameLayout32;
        frameLayout32.setLayoutParams(new oh9(-1, -2));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor2;
        editTextBoldCursor2.setTextSize(1, 17.0f);
        ane.X(this.r, i22, null);
        ane.D(this.r, yle.B6, null);
        this.r.setBackground(null);
        this.r.setPadding(0, 0, 0, 0);
        this.r.setSingleLine(true);
        this.r.setInputType(ex7.M1);
        this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.r.setTypeface(Typeface.DEFAULT);
        this.r.setImeOptions(268435462);
        ane.v(this.r, yle.f6, null);
        this.r.setCursorSize(nm.M(20.0f));
        this.r.setCursorWidth(1.5f);
        this.r.setContentDescription(fj6.M0(2131751039, null));
        this.n.addView(this.r, euh.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
        this.r.setOnEditorActionListener(new s6(this, (byte) 29));
        this.r.addTextChangedListener(new w5f(this, b2));
        h64 h64Var2 = new h64(context, null);
        this.w = h64Var2;
        h64Var2.b();
        frameLayout2.addView(this.w, euh.c(-1.0f, -1));
        ch9 ch9Var3 = new ch9(context, null);
        this.b = ch9Var3;
        ch9Var3.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new xb6(1, false));
        this.b.setEmptyView(this.w);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout2.addView(this.b, 0, euh.c(-1.0f, -1));
        ch9 ch9Var22 = this.b;
        n82 n82Var2 = new n82(this, context, b);
        this.a = n82Var2;
        ch9Var22.setAdapter(n82Var2);
        this.b.setOnItemClickListener(new v5f(this, b2));
        this.f.setText(fj6.M0(2131742116, null));
        if (this.e0 == null) {
        }
        L0();
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == ex7.r0) {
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
        Bundle m = eu2.m("afterSignup", true);
        yq6 yq6Var = new yq6();
        yq6Var.B0(m);
        presentFragment(yq6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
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
        alertDialog$Builder.j(fj6.M0(2131752518, null), new h95(this, (byte) 2));
        alertDialog$Builder.g(fj6.M0(2131752519, null), null);
        String M0 = fj6.M0(2131752514, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131752520, null);
        showDialog(zeVar);
    }

    public final void l0() {
        dqd dqdVar = new dqd();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            dqdVar.password = new o5c();
        }
        dqdVar.new_settings = new k6d();
        t9f.h(this.currentAccount).t();
        this.L = null;
        k6d k6dVar = dqdVar.new_settings;
        k6dVar.flags = 3;
        k6dVar.hint = "";
        k6dVar.new_password_hash = new byte[0];
        k6dVar.new_algo = new pkc();
        dqdVar.new_settings.email = "";
        C0(false);
        Utilities.e.b(new lne((Object) this, (Object) dqdVar, (byte) 20));
    }

    public final p5c m0() {
        j6d j6dVar = this.H;
        nkc nkcVar = j6dVar.current_algo;
        if (!(nkcVar instanceof okc)) {
            return null;
        }
        return i0i.d(this.J, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar);
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            j6d j6dVar = (j6d) tLObject;
            this.H = j6dVar;
            n0(j6dVar);
            ex7.f(this.currentAccount).k(ex7.s0, this.H);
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
        lc9 lc9Var = this.e;
        if (lc9Var == null) {
            return;
        }
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                lc9Var.setVisibility(i);
            }
        }
        i = 8;
        lc9Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        F0(null);
        L0();
        ex7.f(this.currentAccount).b(this, ex7.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        nm.r(this.f0);
        ex7.f(this.currentAccount).n(this, ex7.r0);
        this.y = true;
        ze zeVar = this.s;
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Exception e) {
                ug4.g(e, true);
            }
            this.s = null;
        }
        nm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h64 h64Var = this.w;
            if (h64Var != null) {
                h64Var.setProgressBarColor(yle.v0(null, yle.b6, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
            j6d j6dVar = (j6d) tLObject;
            this.H = j6dVar;
            n0(j6dVar);
            ex7.f(this.currentAccount).k(ex7.s0, this.H);
            l0();
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new s5f(this, (byte) 5), 8);
            return;
        }
        B0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                J0(fj6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.A(tL_error.text).intValue();
                J0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (mob.d(psb.b, tLObject)) {
            this.H = null;
            this.J = new byte[0];
            ex7.f(this.currentAccount).k(ex7.t0, new Object[0]);
            ex7.f(this.currentAccount).k(ex7.s0, new Object[0]);
            finishFragment();
        }
    }

    public final void r0(dqd dqdVar) {
        if (dqdVar.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new s5f(this, (byte) 3), 8);
                return;
            }
            dqdVar.password = m0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dqdVar, new s5f(this, (byte) 4), 10);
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
            i6f i6fVar = new i6f(this.currentAccount, 0, this.H);
            i6fVar.O.add(this);
            i6fVar.L0(this.J, this.K, this.L, false);
            presentFragment(i6fVar);
            return;
        }
        byte b = 3;
        if (i == this.P || i == this.Q) {
            i6f i6fVar2 = new i6f(this.currentAccount, 3, this.H);
            i6fVar2.O.add(this);
            i6fVar2.L0(this.J, this.K, this.L, true);
            presentFragment(i6fVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(2131743355, null);
            if (this.H.has_secure_values) {
                StringBuilder l = h50.l(M0, "\n\n");
                l.append(fj6.M0(2131743356, null));
                M0 = l.toString();
            }
            String M02 = fj6.M0(2131743354, null);
            String M03 = fj6.M0(2131751358, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            zeVar.V = M02;
            alertDialog$Builder.j(M03, new h95(this, b));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        }
    }

    public final void t0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.x = false;
            j6d j6dVar = (j6d) tLObject;
            this.H = j6dVar;
            if (!j0(j6dVar, false)) {
                qk.u0(getParentActivity(), fj6.M0(2131743235, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.J;
                this.I = (bArr != null && bArr.length > 0) || !this.H.has_password;
            }
            n0(this.H);
            ex7.f(this.currentAccount).k(ex7.s0, this.H);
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
                J0(fj6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.A(tL_error.text).intValue();
                J0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        j6d j6dVar = this.H;
        j6dVar.email_unconfirmed_pattern = ((k8d) tLObject).email_pattern;
        x5f x5fVar = new x5f(this, this.currentAccount, j6dVar);
        x5fVar.O.add(this);
        x5fVar.L0(this.J, this.K, this.L, false);
        presentFragment(x5fVar);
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
            qk.u0(getParentActivity(), fj6.M0(2131743235, null), true);
            return;
        }
        this.J = bArr;
        this.I = true;
        if (this.e0 != null) {
            nm.x1(this.r);
            this.e0.f(m0());
            return;
        }
        if (!TextUtils.isEmpty(this.H.email_unconfirmed_pattern)) {
            i6f i6fVar = new i6f(this.currentAccount, 5, this.H);
            i6fVar.L0(this.J, this.K, this.L, true);
            presentFragment(i6fVar, true);
            return;
        }
        nm.x1(this.r);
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
        l6d l6dVar = (l6d) tLObject;
        wpc wpcVar = l6dVar.secure_settings;
        byte b = 0;
        if (wpcVar != null) {
            this.L = wpcVar.secure_secret;
            mpc mpcVar = wpcVar.secure_algo;
            if (mpcVar instanceof npc) {
                t = Utilities.m(bArr, ((npc) mpcVar).salt);
            } else if (!(mpcVar instanceof opc)) {
                z = false;
                nm.h3(new u5f(this, z, bArr2, b));
            } else {
                byte[] bArr3 = ((opc) mpcVar).salt;
                t = Utilities.t(bArr3, bArr, bArr3);
            }
            this.K = l6dVar.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(t, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(t, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            wpc wpcVar2 = l6dVar.secure_settings;
            if (!mb8.a1(wpcVar2.secure_secret, Long.valueOf(wpcVar2.secure_secret_id))) {
                dqd dqdVar = new dqd();
                dqdVar.password = m0();
                k6d k6dVar = new k6d();
                dqdVar.new_settings = k6dVar;
                k6dVar.new_secure_settings = new wpc();
                wpc wpcVar3 = dqdVar.new_settings.new_secure_settings;
                wpcVar3.secure_secret = new byte[0];
                wpcVar3.secure_algo = new ppc();
                k6d k6dVar2 = dqdVar.new_settings;
                k6dVar2.new_secure_settings.secure_secret_id = 0L;
                k6dVar2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(dqdVar, new bg1((byte) 2));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        nm.h3(new u5f(this, z, bArr2, b));
    }

    public final /* synthetic */ void x0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            j6d j6dVar = (j6d) tLObject;
            this.H = j6dVar;
            n0(j6dVar);
            ex7.f(this.currentAccount).k(ex7.s0, this.H);
            G0();
        }
    }

    public final void y0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new s5f(this, (byte) 2), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            D0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            J0(fj6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.A(tL_error.text).intValue();
            J0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void z0(byte[] bArr) {
        snd sndVar = new snd();
        nkc nkcVar = this.H.current_algo;
        byte[] c = nkcVar instanceof okc ? i0i.c(bArr, (okc) nkcVar) : null;
        xve xveVar = new xve(this, bArr, c, (byte) 1);
        j6d j6dVar = this.H;
        nkc nkcVar2 = j6dVar.current_algo;
        if (!(nkcVar2 instanceof okc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            xveVar.run(null, tL_error);
            return;
        }
        p5c d = i0i.d(c, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar2);
        sndVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(sndVar, xveVar, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        xveVar.run(null, tL_error2);
    }
}
