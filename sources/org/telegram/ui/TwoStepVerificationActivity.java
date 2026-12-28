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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements uv7 {
    public p3d H;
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
    public m82 a;
    public boolean a0;
    public kf9 b;
    public int b0;
    public pta c;
    public byte c0;
    private int changePasswordRow;
    public LinearLayout d;
    public String d0;
    public sa9 e;
    public g2f e0;
    public TextView f;
    public final b2f f0;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public ze s;
    private int turnPasswordOffRow;
    public g64 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.I = true;
        this.J = new byte[0];
        this.b0 = -1;
        this.f0 = new b2f(this, (byte) 0);
    }

    public static boolean j0(p3d p3dVar, boolean z) {
        return z ? !(p3dVar.current_algo instanceof xhc) : ((p3dVar.new_algo instanceof xhc) || (p3dVar.current_algo instanceof xhc) || (p3dVar.new_secure_algo instanceof xmc)) ? false : true;
    }

    public static void n0(p3d p3dVar) {
        vhc vhcVar = p3dVar.new_algo;
        if (vhcVar instanceof whc) {
            whc whcVar = (whc) vhcVar;
            byte[] bArr = new byte[whcVar.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = whcVar.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            whcVar.salt1 = bArr;
        }
        umc umcVar = p3dVar.new_secure_algo;
        if (umcVar instanceof vmc) {
            vmc vmcVar = (vmc) umcVar;
            byte[] bArr3 = new byte[vmcVar.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = vmcVar.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            vmcVar.salt = bArr3;
        }
    }

    public final void A0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            m82 m82Var = this.a;
            if (m82Var != null) {
                m82Var.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new ldb(this, z2, z, runnable), 10);
    }

    public final void B0() {
        ze zeVar;
        pta ptaVar = this.c;
        if (ptaVar != null) {
            ptaVar.b(false);
        }
        if (!this.I || (zeVar = this.s) == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        this.s = null;
    }

    public final void C0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.s != null) {
            return;
        }
        if (!this.I) {
            pta ptaVar = this.c;
            if (ptaVar != null) {
                ptaVar.b(true);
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
        p3d p3dVar = this.H;
        if (p3dVar.pending_reset_date == 0 && p3dVar.has_recovery) {
            C0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hkd((byte) 17), new a2f(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.H.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(ki6.M0(2131745679, null), new g95(this, (byte) 5));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                String M0 = ki6.M0(2131745654, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131745633, null);
                showDialog(zeVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.H.pending_reset_date) {
                k0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(ki6.M0(2131745679, null), new g95(this, (byte) 4));
            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
            String M02 = ki6.M0(2131745654, null);
            ze zeVar2 = alertDialog$Builder2.a;
            zeVar2.V = M02;
            zeVar2.X = ki6.M0(2131745627, null);
            showDialog(zeVar2);
            TextView textView = (TextView) zeVar2.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        }
    }

    public final void F0(Runnable runnable) {
        byte[] bArr;
        p3d p3dVar = this.H;
        if (p3dVar == null || p3dVar.current_algo == null || (bArr = this.J) == null || bArr.length <= 0) {
            A0(runnable, true, p3dVar != null);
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
        Utilities.e.b(new joe((Object) this, (Object) k1, (byte) 16));
    }

    public final void H0() {
        C0(true);
        getConnectionsManager().sendRequest(new hkd((byte) 14), new a2f(this, (byte) 6));
    }

    public final void I0(p3d p3dVar, byte[] bArr, long j, byte[] bArr2) {
        this.H = p3dVar;
        this.J = bArr;
        this.L = bArr2;
        this.K = j;
        this.I = (bArr != null && bArr.length > 0) || !p3dVar.has_password;
    }

    public final void J0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void K0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131742294, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.G(this.b0, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ki6.M0(2131743382, null), null);
        alertDialog$Builder.g(ki6.M0(2131750512, null), new g95(this, (byte) 1));
        cke.X((TextView) alertDialog$Builder.o().d(-2), aje.k7, null);
    }

    public final void L0() {
        p3d p3dVar;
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
            p3d p3dVar2 = this.H;
            if (p3dVar2 == null || p3dVar2.pending_reset_date == 0 || getConnectionsManager().getCurrentTime() > this.H.pending_reset_date) {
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
        } else if (z || (p3dVar = this.H) == null) {
            i13 = 0;
        } else if (p3dVar.has_password) {
            this.changePasswordRow = 0;
            this.Z = 2;
            this.turnPasswordOffRow = 1;
            if (p3dVar.has_recovery) {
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
        m82 m82Var = this.a;
        if (m82Var != null) {
            if (i4 != i13 || i5 != this.S || i6 != (i2 = this.W) || i7 != this.X || i8 != (i3 = this.Y) || i9 != this.changePasswordRow || i10 != this.N || i11 != this.P || i12 != this.Q) {
                m82Var.f();
            } else if (i3 >= 0) {
                m82Var.g(i3);
            } else if (i2 >= 0) {
                m82Var.g(i2);
            }
        }
        b2f b2fVar = this.f0;
        nm.r(b2fVar);
        if (this.Y >= 0) {
            nm.i3(b2fVar, 1000L);
        }
        if (this.fragmentView != null) {
            mta mtaVar = this.simpleActionBar;
            if (mtaVar != null) {
                mtaVar.setTitle((this.I && this.e0 == null) ? ki6.M0(2131743380, null) : null);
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
                editTextBoldCursor.setHint(ki6.M0(2131748365, null));
            } else {
                editTextBoldCursor.setHint(this.H.hint);
            }
            nm.i3(new b2f(this, b), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 27));
        pta D = this.simpleActionBar.D(1, ki6.M0(this.e0 != null ? 2131751277 : 2131747819, null), null, null);
        this.c = D;
        byte b = 0;
        D.a(false, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        cke.h(aje.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setGravity(1);
        this.d.setTag(-33024);
        this.d.setLayoutParams(new wf9(-1, -2));
        sa9 sa9Var = new sa9(context);
        this.e = sa9Var;
        sa9Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.e.d();
        sa9 sa9Var2 = this.e;
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                sa9Var2.setVisibility(i);
                this.d.addView(this.e, nqh.t(100, 100, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.f = textView;
                int i2 = aje.A6;
                cke.X(textView, i2, null);
                this.f.setTextSize(1, 20.0f);
                this.f.setGravity(1);
                this.f.setTypeface(nm.o());
                TextView l = g59.l(this.d, this.f, nqh.t(-2, -2, 1, 24, 12, 24, 0), context);
                this.h = l;
                cke.X(l, aje.x6, null);
                this.h.setTextSize(1, 15.0f);
                this.h.setGravity(1);
                this.h.setLineSpacing(nm.M(2.0f), 1.0f);
                this.d.addView(this.h, nqh.t(-2, -2, 1, 24, 8, 24, 20));
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.n = frameLayout3;
                frameLayout3.setLayoutParams(new wf9(-1, -2));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 17.0f);
                cke.X(this.r, i2, null);
                cke.D(this.r, aje.B6, null);
                this.r.setBackground(null);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setSingleLine(true);
                this.r.setInputType(yv7.M1);
                this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setImeOptions(268435462);
                cke.v(this.r, aje.f6, null);
                this.r.setCursorSize(nm.M(20.0f));
                this.r.setCursorWidth(1.5f);
                this.r.setContentDescription(ki6.M0(2131751039, null));
                this.n.addView(this.r, nqh.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
                this.r.setOnEditorActionListener(new s6(this, (byte) 29));
                this.r.addTextChangedListener(new e2f(this, b));
                g64 g64Var = new g64(context, null);
                this.w = g64Var;
                g64Var.b();
                frameLayout2.addView(this.w, nqh.c(-1.0f, -1));
                kf9 kf9Var = new kf9(context, null);
                this.b = kf9Var;
                kf9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new tb6(1, false));
                this.b.setEmptyView(this.w);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout2.addView(this.b, 0, nqh.c(-1.0f, -1));
                kf9 kf9Var2 = this.b;
                m82 m82Var = new m82(this, context, (byte) 28);
                this.a = m82Var;
                kf9Var2.setAdapter(m82Var);
                this.b.setOnItemClickListener(new d2f(this, b));
                this.f.setText(ki6.M0(2131742151, null));
                if (this.e0 == null) {
                    byte b2 = this.c0;
                    if (b2 == 1) {
                        this.h.setText(ki6.M0(2131746777, null));
                    } else {
                        TextView textView2 = this.h;
                        if (b2 == 2) {
                            g59.q(null, null, 2131746780, new Object[]{this.d0}, textView2);
                        } else if (b2 == 3) {
                            g59.q(null, null, 2131746779, new Object[]{this.d0}, textView2);
                        } else {
                            textView2.setText(ki6.M0(2131746778, null));
                        }
                    }
                } else {
                    this.h.setText(ki6.M0(2131748363, null));
                }
                L0();
                return this.fragmentView;
            }
        }
        i = 8;
        sa9Var2.setVisibility(i);
        this.d.addView(this.e, nqh.t(100, 100, 1, 0, 8, 0, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        int i22 = aje.A6;
        cke.X(textView3, i22, null);
        this.f.setTextSize(1, 20.0f);
        this.f.setGravity(1);
        this.f.setTypeface(nm.o());
        TextView l2 = g59.l(this.d, this.f, nqh.t(-2, -2, 1, 24, 12, 24, 0), context);
        this.h = l2;
        cke.X(l2, aje.x6, null);
        this.h.setTextSize(1, 15.0f);
        this.h.setGravity(1);
        this.h.setLineSpacing(nm.M(2.0f), 1.0f);
        this.d.addView(this.h, nqh.t(-2, -2, 1, 24, 8, 24, 20));
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.n = frameLayout32;
        frameLayout32.setLayoutParams(new wf9(-1, -2));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor2;
        editTextBoldCursor2.setTextSize(1, 17.0f);
        cke.X(this.r, i22, null);
        cke.D(this.r, aje.B6, null);
        this.r.setBackground(null);
        this.r.setPadding(0, 0, 0, 0);
        this.r.setSingleLine(true);
        this.r.setInputType(yv7.M1);
        this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.r.setTypeface(Typeface.DEFAULT);
        this.r.setImeOptions(268435462);
        cke.v(this.r, aje.f6, null);
        this.r.setCursorSize(nm.M(20.0f));
        this.r.setCursorWidth(1.5f);
        this.r.setContentDescription(ki6.M0(2131751039, null));
        this.n.addView(this.r, nqh.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
        this.r.setOnEditorActionListener(new s6(this, (byte) 29));
        this.r.addTextChangedListener(new e2f(this, b));
        g64 g64Var2 = new g64(context, null);
        this.w = g64Var2;
        g64Var2.b();
        frameLayout2.addView(this.w, nqh.c(-1.0f, -1));
        kf9 kf9Var3 = new kf9(context, null);
        this.b = kf9Var3;
        kf9Var3.z1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new tb6(1, false));
        this.b.setEmptyView(this.w);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout2.addView(this.b, 0, nqh.c(-1.0f, -1));
        kf9 kf9Var22 = this.b;
        m82 m82Var2 = new m82(this, context, (byte) 28);
        this.a = m82Var2;
        kf9Var22.setAdapter(m82Var2);
        this.b.setOnItemClickListener(new d2f(this, b));
        this.f.setText(ki6.M0(2131742151, null));
        if (this.e0 == null) {
        }
        L0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == yv7.r0) {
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
        Bundle m = du2.m("afterSignup", true);
        dq6 dq6Var = new dq6();
        dq6Var.B0(m);
        presentFragment(dq6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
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
        alertDialog$Builder.j(ki6.M0(2131752518, null), new g95(this, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752519, null), null);
        String M0 = ki6.M0(2131752514, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131752520, null);
        showDialog(zeVar);
    }

    public final void l0() {
        ind indVar = new ind();
        byte[] bArr = this.J;
        if (bArr == null || bArr.length == 0) {
            indVar.password = new x2c();
        }
        indVar.new_settings = new q3d();
        b6f.h(this.currentAccount).t();
        this.L = null;
        q3d q3dVar = indVar.new_settings;
        q3dVar.flags = 3;
        q3dVar.hint = "";
        q3dVar.new_password_hash = new byte[0];
        q3dVar.new_algo = new xhc();
        indVar.new_settings.email = "";
        C0(false);
        Utilities.e.b(new joe((Object) this, (Object) indVar, (byte) 14));
    }

    public final y2c m0() {
        p3d p3dVar = this.H;
        vhc vhcVar = p3dVar.current_algo;
        if (!(vhcVar instanceof whc)) {
            return null;
        }
        return qwh.d(this.J, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar);
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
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
        sa9 sa9Var = this.e;
        if (sa9Var == null) {
            return;
        }
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                i = 0;
                sa9Var.setVisibility(i);
            }
        }
        i = 8;
        sa9Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        F0(null);
        L0();
        yv7.f(this.currentAccount).b(this, yv7.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        nm.r(this.f0);
        yv7.f(this.currentAccount).n(this, yv7.r0);
        this.y = true;
        ze zeVar = this.s;
        if (zeVar != null) {
            try {
                zeVar.dismiss();
            } catch (Exception e) {
                tg4.g(e, true);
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
            g64 g64Var = this.w;
            if (g64Var != null) {
                g64Var.setProgressBarColor(aje.v0(null, aje.b6, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
            l0();
        }
    }

    public final void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new a2f(this, (byte) 5), 8);
            return;
        }
        B0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                J0(ki6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.A(tL_error.text).intValue();
                J0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (emb.d(hqb.b, tLObject)) {
            this.H = null;
            this.J = new byte[0];
            yv7.f(this.currentAccount).k(yv7.t0, new Object[0]);
            yv7.f(this.currentAccount).k(yv7.s0, new Object[0]);
            finishFragment();
        }
    }

    public final void r0(ind indVar) {
        if (indVar.password == null) {
            if (this.H.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new a2f(this, (byte) 3), 8);
                return;
            }
            indVar.password = m0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, new a2f(this, (byte) 4), 10);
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
            q2f q2fVar = new q2f(this.currentAccount, 0, this.H);
            q2fVar.O.add(this);
            q2fVar.L0(this.J, this.K, this.L, false);
            presentFragment(q2fVar);
            return;
        }
        byte b = 3;
        if (i == this.P || i == this.Q) {
            q2f q2fVar2 = new q2f(this.currentAccount, 3, this.H);
            q2fVar2.O.add(this);
            q2fVar2.L0(this.J, this.K, this.L, true);
            presentFragment(q2fVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131743389, null);
            if (this.H.has_secure_values) {
                StringBuilder l = h50.l(M0, "\n\n");
                l.append(ki6.M0(2131743390, null));
                M0 = l.toString();
            }
            String M02 = ki6.M0(2131743388, null);
            String M03 = ki6.M0(2131751358, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.X = M0;
            zeVar.V = M02;
            alertDialog$Builder.j(M03, new g95(this, b));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
            }
        }
    }

    public final void t0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.x = false;
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            if (!j0(p3dVar, false)) {
                qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.J;
                this.I = (bArr != null && bArr.length > 0) || !this.H.has_password;
            }
            n0(this.H);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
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
                J0(ki6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.A(tL_error.text).intValue();
                J0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        p3d p3dVar = this.H;
        p3dVar.email_unconfirmed_pattern = ((q5d) tLObject).email_pattern;
        f2f f2fVar = new f2f(this, this.currentAccount, p3dVar);
        f2fVar.O.add(this);
        f2fVar.L0(this.J, this.K, this.L, false);
        presentFragment(f2fVar);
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
            qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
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
            q2f q2fVar = new q2f(this.currentAccount, 5, this.H);
            q2fVar.L0(this.J, this.K, this.L, true);
            presentFragment(q2fVar, true);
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
        r3d r3dVar = (r3d) tLObject;
        enc encVar = r3dVar.secure_settings;
        byte b = 0;
        if (encVar != null) {
            this.L = encVar.secure_secret;
            umc umcVar = encVar.secure_algo;
            if (umcVar instanceof vmc) {
                t = Utilities.m(bArr, ((vmc) umcVar).salt);
            } else if (!(umcVar instanceof wmc)) {
                z = false;
                nm.h3(new c2f(this, z, bArr2, b));
            } else {
                byte[] bArr3 = ((wmc) umcVar).salt;
                t = Utilities.t(bArr3, bArr, bArr3);
            }
            this.K = r3dVar.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(t, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(t, 32, bArr5, 0, 16);
            byte[] bArr6 = this.L;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            enc encVar2 = r3dVar.secure_settings;
            if (!u98.a1(encVar2.secure_secret, Long.valueOf(encVar2.secure_secret_id))) {
                ind indVar = new ind();
                indVar.password = m0();
                q3d q3dVar = new q3d();
                indVar.new_settings = q3dVar;
                q3dVar.new_secure_settings = new enc();
                enc encVar3 = indVar.new_settings.new_secure_settings;
                encVar3.secure_secret = new byte[0];
                encVar3.secure_algo = new xmc();
                q3d q3dVar2 = indVar.new_settings;
                q3dVar2.new_secure_settings.secure_secret_id = 0L;
                q3dVar2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, new ag1((byte) 2));
                this.L = null;
                this.K = 0L;
            }
        } else {
            this.L = null;
            this.K = 0L;
        }
        z = true;
        nm.h3(new c2f(this, z, bArr2, b));
    }

    public final /* synthetic */ void x0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            p3d p3dVar = (p3d) tLObject;
            this.H = p3dVar;
            n0(p3dVar);
            yv7.f(this.currentAccount).k(yv7.s0, this.H);
            G0();
        }
    }

    public final void y0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new a2f(this, (byte) 2), 8);
            return;
        }
        B0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            D0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            J0(ki6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.A(tL_error.text).intValue();
            J0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final void z0(byte[] bArr) {
        xkd xkdVar = new xkd();
        vhc vhcVar = this.H.current_algo;
        byte[] c = vhcVar instanceof whc ? qwh.c(bArr, (whc) vhcVar) : null;
        zv8 zv8Var = new zv8(this, bArr, c, (byte) 28);
        p3d p3dVar = this.H;
        vhc vhcVar2 = p3dVar.current_algo;
        if (!(vhcVar2 instanceof whc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            zv8Var.run(null, tL_error);
            return;
        }
        y2c d = qwh.d(c, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar2);
        xkdVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(xkdVar, zv8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        zv8Var.run(null, tL_error2);
    }
}
