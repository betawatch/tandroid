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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements kv7 {
    public TL_account.Password E;
    public boolean F;
    public byte[] G;
    public long H;
    public byte[] I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public boolean Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public byte Z;
    public bhc a;
    public String a0;
    public ag9 b;
    public chc b0;
    public bva c;
    public final zgc c0;
    private int changePasswordRow;
    public LinearLayout d;
    public db9 e;
    public TextView f;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public de s;
    private int turnPasswordOffRow;
    public z54 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.F = true;
        this.G = new byte[0];
        this.Y = -1;
        this.c0 = new zgc(this, (byte) 0);
    }

    public static boolean c0(TL_account.Password password, boolean z) {
        return z ? !(password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) : ((password.new_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.new_secure_algo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown)) ? false : true;
    }

    public static void g0(TL_account.Password password) {
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.new_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
            TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow = (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo;
            byte[] bArr = new byte[tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.salt1.length + 32];
            Utilities.b.nextBytes(bArr);
            byte[] bArr2 = tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.salt1;
            System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
            tL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow.salt1 = bArr;
        }
        TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = password.new_secure_algo;
        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
            byte[] bArr3 = new byte[tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt.length + 32];
            Utilities.b.nextBytes(bArr3);
            byte[] bArr4 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt = bArr3;
        }
    }

    public final void A0() {
        v0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new ygc(this, (byte) 6));
    }

    public final void B0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        this.E = password;
        this.G = bArr;
        this.I = bArr2;
        this.H = j;
        this.F = (bArr != null && bArr.length > 0) || !password.has_password;
    }

    public final void C0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fi6.M0(2131747473, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void D0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fi6.M0(2131742405, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(fi6.M0(2131743491, null), null);
        alertDialog$Builder.g(fi6.M0(2131750548, null), new m75(this, (byte) 1));
        xyb.X((TextView) alertDialog$Builder.o().d(-2), vxb.k7, null);
    }

    public final void E0() {
        TL_account.Password password;
        int i;
        int i2;
        int i3;
        int i4 = this.W;
        int i5 = this.P;
        int i6 = this.T;
        int i7 = this.U;
        int i8 = this.V;
        int i9 = this.changePasswordRow;
        int i10 = this.K;
        int i11 = this.M;
        int i12 = this.N;
        this.W = 0;
        this.K = -1;
        this.L = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.V = -1;
        boolean z = this.x;
        byte b = 1;
        boolean z2 = (z || this.E == null || this.F) ? false : true;
        int i13 = 2;
        if (z2) {
            this.P = 0;
            this.R = 1;
            this.W = 3;
            this.S = 2;
            TL_account.Password password2 = this.E;
            if (password2 == null || password2.pending_reset_date == 0 || getConnectionsManager().getCurrentTime() > this.E.pending_reset_date) {
                int i14 = this.W;
                int i15 = i14 + 1;
                this.W = i15;
                this.T = i14;
                i13 = i15;
            } else {
                int i16 = this.W;
                int i17 = i16 + 1;
                this.U = i16;
                int i18 = i16 + 2;
                this.W = i18;
                this.V = i17;
                i13 = i18;
            }
        } else if (z || (password = this.E) == null) {
            i13 = 0;
        } else if (password.has_password) {
            this.changePasswordRow = 0;
            this.W = 2;
            this.turnPasswordOffRow = 1;
            if (password.has_recovery) {
                i = 3;
                this.W = 3;
                this.N = 2;
            } else {
                i = 3;
                this.W = 3;
                this.M = 2;
            }
            i13 = 4;
            this.W = 4;
            this.O = i;
        } else {
            this.K = 0;
            this.W = 2;
            this.L = 1;
        }
        bhc bhcVar = this.a;
        if (bhcVar != null) {
            if (i4 != i13 || i5 != this.P || i6 != (i2 = this.T) || i7 != this.U || i8 != (i3 = this.V) || i9 != this.changePasswordRow || i10 != this.K || i11 != this.M || i12 != this.N) {
                bhcVar.f();
            } else if (i3 >= 0) {
                bhcVar.g(i3);
            } else if (i2 >= 0) {
                bhcVar.g(i2);
            }
        }
        zgc zgcVar = this.c0;
        bm.r(zgcVar);
        if (this.V >= 0) {
            bm.g3(zgcVar, 1000L);
        }
        if (this.fragmentView != null) {
            yua yuaVar = this.simpleActionBar;
            if (yuaVar != null) {
                yuaVar.setTitle((this.F && this.b0 == null) ? fi6.M0(2131743489, null) : null);
            }
            this.c.c(z2, this.fragmentBeginToShow);
            if (!z2) {
                this.Q = false;
                return;
            }
            if (this.Q) {
                return;
            }
            this.Q = true;
            boolean isEmpty = TextUtils.isEmpty(this.E.hint);
            EditTextBoldCursor editTextBoldCursor = this.r;
            if (isEmpty) {
                editTextBoldCursor.setHint(fi6.M0(2131748444, null));
            } else {
                editTextBoldCursor.setHint(this.E.hint);
            }
            bm.g3(new zgc(this, b), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.v6));
        hashSet.add(Integer.valueOf(vxb.j7));
        hashSet.add(Integer.valueOf(vxb.X6));
        hashSet.add(Integer.valueOf(vxb.c6));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x026c  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        byte b = 23;
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, b));
        bva C = this.simpleActionBar.C(1, fi6.M0(this.b0 != null ? 2131751313 : 2131747896, null), null, null);
        this.c = C;
        C.a(false, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        xyb.h(vxb.U6, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setGravity(1);
        this.d.setTag(-33024);
        this.d.setLayoutParams(new ng9(-1, -2));
        db9 db9Var = new db9(context);
        this.e = db9Var;
        db9Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.e.d();
        db9 db9Var2 = this.e;
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                db9Var2.setVisibility(i);
                this.d.addView(this.e, x2f.t(100, 100, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.f = textView;
                int i2 = vxb.A6;
                xyb.X(textView, i2, null);
                this.f.setTextSize(1, 20.0f);
                this.f.setGravity(1);
                this.f.setTypeface(bm.o());
                TextView m = zs8.m(this.d, this.f, x2f.t(-2, -2, 1, 24, 12, 24, 0), context);
                this.h = m;
                xyb.X(m, vxb.x6, null);
                this.h.setTextSize(1, 15.0f);
                this.h.setGravity(1);
                this.h.setLineSpacing(bm.M(2.0f), 1.0f);
                this.d.addView(this.h, x2f.t(-2, -2, 1, 24, 8, 24, 20));
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.n = frameLayout3;
                frameLayout3.setLayoutParams(new ng9(-1, -2));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 17.0f);
                xyb.X(this.r, i2, null);
                xyb.D(this.r, vxb.B6, null);
                this.r.setBackground(null);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setSingleLine(true);
                this.r.setInputType(ov7.M1);
                this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setImeOptions(268435462);
                xyb.v(this.r, vxb.f6, null);
                this.r.setCursorSize(bm.M(20.0f));
                this.r.setCursorWidth(1.5f);
                this.r.setContentDescription(fi6.M0(2131751075, null));
                this.n.addView(this.r, x2f.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
                this.r.setOnEditorActionListener(new t6(this, (byte) 28));
                this.r.addTextChangedListener(new nm6(this, b));
                z54 z54Var = new z54(context, null);
                this.w = z54Var;
                z54Var.b();
                frameLayout2.addView(this.w, x2f.c(-1.0f, -1));
                ag9 ag9Var = new ag9(context, null);
                this.b = ag9Var;
                ag9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new lb6(1, false));
                this.b.setEmptyView(this.w);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout2.addView(this.b, 0, x2f.c(-1.0f, -1));
                ag9 ag9Var2 = this.b;
                bhc bhcVar = new bhc(this, context);
                this.a = bhcVar;
                ag9Var2.setAdapter(bhcVar);
                this.b.setOnItemClickListener(new dc9(this, (byte) 29));
                this.f.setText(fi6.M0(2131742262, null));
                if (this.b0 == null) {
                    byte b2 = this.Z;
                    if (b2 == 1) {
                        this.h.setText(fi6.M0(2131746855, null));
                    } else {
                        TextView textView2 = this.h;
                        if (b2 == 2) {
                            ms9.q(null, null, 2131746858, new Object[]{this.a0}, textView2);
                        } else if (b2 == 3) {
                            ms9.q(null, null, 2131746857, new Object[]{this.a0}, textView2);
                        } else {
                            textView2.setText(fi6.M0(2131746856, null));
                        }
                    }
                } else {
                    this.h.setText(fi6.M0(2131748442, null));
                }
                E0();
                return this.fragmentView;
            }
        }
        i = 8;
        db9Var2.setVisibility(i);
        this.d.addView(this.e, x2f.t(100, 100, 1, 0, 8, 0, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        int i22 = vxb.A6;
        xyb.X(textView3, i22, null);
        this.f.setTextSize(1, 20.0f);
        this.f.setGravity(1);
        this.f.setTypeface(bm.o());
        TextView m2 = zs8.m(this.d, this.f, x2f.t(-2, -2, 1, 24, 12, 24, 0), context);
        this.h = m2;
        xyb.X(m2, vxb.x6, null);
        this.h.setTextSize(1, 15.0f);
        this.h.setGravity(1);
        this.h.setLineSpacing(bm.M(2.0f), 1.0f);
        this.d.addView(this.h, x2f.t(-2, -2, 1, 24, 8, 24, 20));
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.n = frameLayout32;
        frameLayout32.setLayoutParams(new ng9(-1, -2));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor2;
        editTextBoldCursor2.setTextSize(1, 17.0f);
        xyb.X(this.r, i22, null);
        xyb.D(this.r, vxb.B6, null);
        this.r.setBackground(null);
        this.r.setPadding(0, 0, 0, 0);
        this.r.setSingleLine(true);
        this.r.setInputType(ov7.M1);
        this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.r.setTypeface(Typeface.DEFAULT);
        this.r.setImeOptions(268435462);
        xyb.v(this.r, vxb.f6, null);
        this.r.setCursorSize(bm.M(20.0f));
        this.r.setCursorWidth(1.5f);
        this.r.setContentDescription(fi6.M0(2131751075, null));
        this.n.addView(this.r, x2f.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
        this.r.setOnEditorActionListener(new t6(this, (byte) 28));
        this.r.addTextChangedListener(new nm6(this, b));
        z54 z54Var2 = new z54(context, null);
        this.w = z54Var2;
        z54Var2.b();
        frameLayout2.addView(this.w, x2f.c(-1.0f, -1));
        ag9 ag9Var3 = new ag9(context, null);
        this.b = ag9Var3;
        ag9Var3.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new lb6(1, false));
        this.b.setEmptyView(this.w);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout2.addView(this.b, 0, x2f.c(-1.0f, -1));
        ag9 ag9Var22 = this.b;
        bhc bhcVar2 = new bhc(this, context);
        this.a = bhcVar2;
        ag9Var22.setAdapter(bhcVar2);
        this.b.setOnItemClickListener(new dc9(this, (byte) 29));
        this.f.setText(fi6.M0(2131742262, null));
        if (this.b0 == null) {
        }
        E0();
        return this.fragmentView;
    }

    public final void d0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fi6.M0(2131752550, null), new m75(this, (byte) 2));
        alertDialog$Builder.g(fi6.M0(2131752551, null), null);
        String M0 = fi6.M0(2131752546, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131752552, null);
        showDialog(deVar);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == ov7.r0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.G = (byte[]) obj;
            }
            t0(null, false, false);
            E0();
        }
    }

    public final void e0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.G;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        wkc.h(this.currentAccount).t();
        this.I = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        v0(false);
        Utilities.e.b(new zrb((Object) this, (Object) updatepasswordsettings, (byte) 22));
    }

    public final TLRPC.TL_inputCheckPasswordSRP f0() {
        TL_account.Password password = this.E;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            return null;
        }
        return y0a.d(this.G, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle j = zu2.j("afterSignup", true);
        wp6 wp6Var = new wp6();
        wp6Var.u0(j);
        presentFragment(wp6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ag9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zyb(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b6));
        return arrayList;
    }

    public final /* synthetic */ void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            ov7.f(this.currentAccount).k(ov7.s0, this.E);
            e0();
        }
    }

    public final /* synthetic */ void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            ov7.f(this.currentAccount).k(ov7.s0, this.E);
            e0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ygc(this, (byte) 5), 8);
            return;
        }
        u0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                C0(fi6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                C0(fi6.M0(R.string.AppName, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.E = null;
            this.G = new byte[0];
            ov7.f(this.currentAccount).k(ov7.t0, new Object[0]);
            ov7.f(this.currentAccount).k(ov7.s0, new Object[0]);
            finishFragment();
        }
    }

    public final /* synthetic */ void k0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.E.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ygc(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = f0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new ygc(this, (byte) 4), 10);
    }

    public final void l0(int i) {
        if (i == this.T) {
            x0();
            return;
        }
        if (i == this.U) {
            d0();
            return;
        }
        if (i == this.K || i == this.changePasswordRow) {
            mhc mhcVar = new mhc(this.currentAccount, 0, this.E);
            mhcVar.L.add(this);
            mhcVar.E0(this.G, this.H, this.I, false);
            presentFragment(mhcVar);
            return;
        }
        byte b = 3;
        if (i == this.M || i == this.N) {
            mhc mhcVar2 = new mhc(this.currentAccount, 3, this.E);
            mhcVar2.L.add(this);
            mhcVar2.E0(this.G, this.H, this.I, true);
            presentFragment(mhcVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fi6.M0(2131743498, null);
            if (this.E.has_secure_values) {
                StringBuilder m = o40.m(M0, "\n\n");
                m.append(fi6.M0(2131743499, null));
                M0 = m.toString();
            }
            String M02 = fi6.M0(2131743497, null);
            String M03 = fi6.M0(2131751394, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new m75(this, b));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.x = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            if (!c0(password, false)) {
                dk.u0(getParentActivity(), fi6.M0(2131743378, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.G;
                this.F = (bArr != null && bArr.length > 0) || !this.E.has_password;
            }
            g0(this.E);
            ov7.f(this.currentAccount).k(ov7.s0, this.E);
        }
        if (runnable != null) {
            runnable.run();
        }
        E0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        u0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                C0(fi6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                C0(fi6.M0(R.string.AppName, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.E;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        ahc ahcVar = new ahc(this, this.currentAccount, password);
        ahcVar.L.add(this);
        ahcVar.E0(this.G, this.H, this.I, false);
        presentFragment(ahcVar);
    }

    public final void o0(byte[] bArr, boolean z) {
        if (this.b0 == null || !z) {
            u0();
        }
        if (!z) {
            dk.u0(getParentActivity(), fi6.M0(2131743378, null), true);
            return;
        }
        this.G = bArr;
        this.F = true;
        if (this.b0 != null) {
            bm.w1(this.r);
            this.b0.h(f0());
            return;
        }
        if (!TextUtils.isEmpty(this.E.email_unconfirmed_pattern)) {
            mhc mhcVar = new mhc(this.currentAccount, 5, this.E);
            mhcVar.E0(this.G, this.H, this.I, true);
            presentFragment(mhcVar, true);
            return;
        }
        bm.w1(this.r);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        twoStepVerificationActivity.F = true;
        twoStepVerificationActivity.G = this.G;
        twoStepVerificationActivity.E = this.E;
        twoStepVerificationActivity.I = this.I;
        twoStepVerificationActivity.H = this.H;
        presentFragment(twoStepVerificationActivity, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.Y < 0) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        D0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        db9 db9Var = this.e;
        if (db9Var == null) {
            return;
        }
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                db9Var.setVisibility(i);
            }
        }
        i = 8;
        db9Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0(null);
        E0();
        ov7.f(this.currentAccount).b(this, ov7.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        bm.r(this.c0);
        ov7.f(this.currentAccount).n(this, ov7.r0);
        this.y = true;
        de deVar = this.s;
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            this.s = null;
        }
        bm.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z54 z54Var = this.w;
            if (z54Var != null) {
                z54Var.setProgressBarColor(vxb.v0(null, vxb.b6, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.X) {
                x0();
                this.X = false;
            } else if (this.J) {
                A0();
                this.J = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] s;
        TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) tLObject;
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
        if (tL_secureSecretSettings != null) {
            this.I = tL_secureSecretSettings.secure_secret;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
            z = false;
            Object[] objArr = 0;
            if (!(securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000)) {
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                    byte[] bArr3 = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                    s = Utilities.s(bArr3, bArr, bArr3);
                }
                bm.f3(new ey6((Object) this, z, (Object) bArr2, (byte) 28));
            }
            s = Utilities.m(bArr, ((TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo).salt);
            this.H = passwordsettings.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            byte[] bArr6 = this.I;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings2 = passwordsettings.secure_settings;
            if (!o98.T0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                updatepasswordsettings.password = f0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                updatepasswordsettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = updatepasswordsettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new eh2(objArr == true ? 1 : 0));
                this.I = null;
                this.H = 0L;
            }
        } else {
            this.I = null;
            this.H = 0L;
        }
        z = true;
        bm.f3(new ey6((Object) this, z, (Object) bArr2, (byte) 28));
    }

    public final /* synthetic */ void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            ov7.f(this.currentAccount).k(ov7.s0, this.E);
            z0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ygc(this, (byte) 2), 8);
            return;
        }
        u0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            w0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            C0(fi6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            C0(fi6.M0(R.string.AppName, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void s0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.E.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? y0a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        ew8 ew8Var = new ew8(this, bArr, c, (byte) 29);
        TL_account.Password password = this.E;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ew8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = y0a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, ew8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        ew8Var.run(null, tL_error2);
    }

    public final void t0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            bhc bhcVar = this.a;
            if (bhcVar != null) {
                bhcVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new hfb(this, z2, z, runnable), 10);
    }

    public final void u0() {
        de deVar;
        bva bvaVar = this.c;
        if (bvaVar != null) {
            bvaVar.b(false);
        }
        if (!this.F || (deVar = this.s) == null) {
            return;
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        this.s = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.s != null) {
            return;
        }
        if (!this.F) {
            bva bvaVar = this.c;
            if (bvaVar != null) {
                bvaVar.b(true);
                return;
            }
            return;
        }
        de deVar = new de(3, null, getParentActivity());
        this.s = deVar;
        deVar.j0 = false;
        if (z) {
            deVar.r(300L);
        } else {
            deVar.show();
        }
    }

    public final void w0(boolean z) {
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
        bm.D3(5.0f, this.n, null);
    }

    public final void x0() {
        TL_account.Password password = this.E;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            v0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new ygc(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.E.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(fi6.M0(2131745757, null), new m75(this, (byte) 5));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                String M0 = fi6.M0(2131745732, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = fi6.M0(2131745711, null);
                showDialog(deVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.E.pending_reset_date) {
                d0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(fi6.M0(2131745757, null), new m75(this, (byte) 4));
            alertDialog$Builder2.g(fi6.M0(2131752564, null), null);
            String M02 = fi6.M0(2131745732, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = fi6.M0(2131745705, null);
            showDialog(deVar2);
            TextView textView = (TextView) deVar2.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }

    public final void y0(Runnable runnable) {
        byte[] bArr;
        TL_account.Password password = this.E;
        if (password == null || password.current_algo == null || (bArr = this.G) == null || bArr.length <= 0) {
            t0(runnable, true, password != null);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void z0() {
        if (this.F) {
            return;
        }
        String obj = this.r.getText().toString();
        if (obj.length() == 0) {
            w0(false);
            return;
        }
        byte[] j1 = bm.j1(obj);
        v0(false);
        Utilities.e.b(new zrb((Object) this, (Object) j1, (byte) 24));
    }
}
