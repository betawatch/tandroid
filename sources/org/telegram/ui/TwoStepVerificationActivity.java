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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements nu7 {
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
    public ifc a;
    public String a0;
    public ye9 b;
    public jfc b0;
    public tta c;
    public final gfc c0;
    private int changePasswordRow;
    public LinearLayout d;
    public ca9 e;
    public TextView f;
    public TextView h;
    public FrameLayout n;
    public EditTextBoldCursor r;
    public ce s;
    private int turnPasswordOffRow;
    public l54 w;
    public boolean x;
    public boolean y;

    public TwoStepVerificationActivity() {
        super(null);
        this.F = true;
        this.G = new byte[0];
        this.Y = -1;
        this.c0 = new gfc(this, (byte) 0);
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
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new ffc(this, (byte) 6));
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
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        showDialog(ceVar);
    }

    public final void D0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131742425, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(jh6.M0(2131743507, null), null);
        alertDialog$Builder.g(jh6.M0(2131750548, null), new w65(this, (byte) 1));
        hxb.X((TextView) alertDialog$Builder.o().d(-2), jwb.q7, null);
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
        ifc ifcVar = this.a;
        if (ifcVar != null) {
            if (i4 != i13 || i5 != this.P || i6 != (i2 = this.T) || i7 != this.U || i8 != (i3 = this.V) || i9 != this.changePasswordRow || i10 != this.K || i11 != this.M || i12 != this.N) {
                ifcVar.f();
            } else if (i3 >= 0) {
                ifcVar.g(i3);
            } else if (i2 >= 0) {
                ifcVar.g(i2);
            }
        }
        gfc gfcVar = this.c0;
        am.r(gfcVar);
        if (this.V >= 0) {
            am.g3(gfcVar, 1000L);
        }
        if (this.fragmentView != null) {
            qta qtaVar = this.simpleActionBar;
            if (qtaVar != null) {
                qtaVar.setTitle((this.F && this.b0 == null) ? jh6.M0(2131743505, null) : null);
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
                editTextBoldCursor.setHint(jh6.M0(2131748453, null));
            } else {
                editTextBoldCursor.setHint(this.E.hint);
            }
            am.g3(new gfc(this, b), 200L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.p7));
        hashSet.add(Integer.valueOf(jwb.d7));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, b));
        tta C = this.simpleActionBar.C(1, jh6.M0(this.b0 != null ? 2131751313 : 2131747912, null), null, null);
        this.c = C;
        C.a(false, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hxb.h(jwb.a7, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setGravity(1);
        this.d.setTag(-33024);
        this.d.setLayoutParams(new lf9(-1, -2));
        ca9 ca9Var = new ca9(context);
        this.e = ca9Var;
        ca9Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.e.d();
        ca9 ca9Var2 = this.e;
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                i = 0;
                ca9Var2.setVisibility(i);
                this.d.addView(this.e, b1f.t(100, 100, 1, 0, 8, 0, 0));
                TextView textView = new TextView(context);
                this.f = textView;
                int i2 = jwb.G6;
                hxb.X(textView, i2, null);
                this.f.setTextSize(1, 20.0f);
                this.f.setGravity(1);
                this.f.setTypeface(am.o());
                TextView m = zr8.m(this.d, this.f, b1f.t(-2, -2, 1, 24, 12, 24, 0), context);
                this.h = m;
                hxb.X(m, jwb.D6, null);
                this.h.setTextSize(1, 15.0f);
                this.h.setGravity(1);
                this.h.setLineSpacing(am.M(2.0f), 1.0f);
                this.d.addView(this.h, b1f.t(-2, -2, 1, 24, 8, 24, 20));
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.n = frameLayout3;
                frameLayout3.setLayoutParams(new lf9(-1, -2));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.r = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 17.0f);
                hxb.X(this.r, i2, null);
                hxb.D(this.r, jwb.H6, null);
                this.r.setBackground(null);
                this.r.setPadding(0, 0, 0, 0);
                this.r.setSingleLine(true);
                this.r.setInputType(ru7.M1);
                this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.r.setTypeface(Typeface.DEFAULT);
                this.r.setImeOptions(268435462);
                hxb.v(this.r, jwb.l6, null);
                this.r.setCursorSize(am.M(20.0f));
                this.r.setCursorWidth(1.5f);
                this.r.setContentDescription(jh6.M0(2131751075, null));
                this.n.addView(this.r, b1f.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
                this.r.setOnEditorActionListener(new t6(this, (byte) 28));
                this.r.addTextChangedListener(new rl6(this, b));
                l54 l54Var = new l54(context, null);
                this.w = l54Var;
                l54Var.b();
                frameLayout2.addView(this.w, b1f.c(-1.0f, -1));
                ye9 ye9Var = new ye9(context, null);
                this.b = ye9Var;
                ye9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new pa6(1, false));
                this.b.setEmptyView(this.w);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout2.addView(this.b, 0, b1f.c(-1.0f, -1));
                ye9 ye9Var2 = this.b;
                ifc ifcVar = new ifc(this, context);
                this.a = ifcVar;
                ye9Var2.setAdapter(ifcVar);
                this.b.setOnItemClickListener(new cb9(this, (byte) 29));
                this.f.setText(jh6.M0(2131742282, null));
                if (this.b0 == null) {
                    byte b2 = this.Z;
                    if (b2 == 1) {
                        this.h.setText(jh6.M0(2131746871, null));
                    } else {
                        TextView textView2 = this.h;
                        if (b2 == 2) {
                            gp9.r(null, null, 2131746874, new Object[]{this.a0}, textView2);
                        } else if (b2 == 3) {
                            gp9.r(null, null, 2131746873, new Object[]{this.a0}, textView2);
                        } else {
                            textView2.setText(jh6.M0(2131746872, null));
                        }
                    }
                } else {
                    this.h.setText(jh6.M0(2131748451, null));
                }
                E0();
                return this.fragmentView;
            }
        }
        i = 8;
        ca9Var2.setVisibility(i);
        this.d.addView(this.e, b1f.t(100, 100, 1, 0, 8, 0, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        int i22 = jwb.G6;
        hxb.X(textView3, i22, null);
        this.f.setTextSize(1, 20.0f);
        this.f.setGravity(1);
        this.f.setTypeface(am.o());
        TextView m2 = zr8.m(this.d, this.f, b1f.t(-2, -2, 1, 24, 12, 24, 0), context);
        this.h = m2;
        hxb.X(m2, jwb.D6, null);
        this.h.setTextSize(1, 15.0f);
        this.h.setGravity(1);
        this.h.setLineSpacing(am.M(2.0f), 1.0f);
        this.d.addView(this.h, b1f.t(-2, -2, 1, 24, 8, 24, 20));
        FrameLayout frameLayout32 = new FrameLayout(context);
        this.n = frameLayout32;
        frameLayout32.setLayoutParams(new lf9(-1, -2));
        EditTextBoldCursor editTextBoldCursor2 = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor2;
        editTextBoldCursor2.setTextSize(1, 17.0f);
        hxb.X(this.r, i22, null);
        hxb.D(this.r, jwb.H6, null);
        this.r.setBackground(null);
        this.r.setPadding(0, 0, 0, 0);
        this.r.setSingleLine(true);
        this.r.setInputType(ru7.M1);
        this.r.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.r.setTypeface(Typeface.DEFAULT);
        this.r.setImeOptions(268435462);
        hxb.v(this.r, jwb.l6, null);
        this.r.setCursorSize(am.M(20.0f));
        this.r.setCursorWidth(1.5f);
        this.r.setContentDescription(jh6.M0(2131751075, null));
        this.n.addView(this.r, b1f.d(-1, -2.0f, 16, 21.0f, 15.0f, 21.0f, 15.0f));
        this.r.setOnEditorActionListener(new t6(this, (byte) 28));
        this.r.addTextChangedListener(new rl6(this, b));
        l54 l54Var2 = new l54(context, null);
        this.w = l54Var2;
        l54Var2.b();
        frameLayout2.addView(this.w, b1f.c(-1.0f, -1));
        ye9 ye9Var3 = new ye9(context, null);
        this.b = ye9Var3;
        ye9Var3.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new pa6(1, false));
        this.b.setEmptyView(this.w);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout2.addView(this.b, 0, b1f.c(-1.0f, -1));
        ye9 ye9Var22 = this.b;
        ifc ifcVar2 = new ifc(this, context);
        this.a = ifcVar2;
        ye9Var22.setAdapter(ifcVar2);
        this.b.setOnItemClickListener(new cb9(this, (byte) 29));
        this.f.setText(jh6.M0(2131742282, null));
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
        alertDialog$Builder.j(jh6.M0(2131752550, null), new w65(this, (byte) 2));
        alertDialog$Builder.g(jh6.M0(2131752551, null), null);
        String M0 = jh6.M0(2131752546, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131752552, null);
        showDialog(ceVar);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == ru7.r0) {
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
        djc.h(this.currentAccount).t();
        this.I = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        v0(false);
        Utilities.e.b(new nqb((Object) this, (Object) updatepasswordsettings, (byte) 22));
    }

    public final TLRPC.TL_inputCheckPasswordSRP f0() {
        TL_account.Password password = this.E;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            return null;
        }
        return sz9.d(this.G, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle k = ku2.k("afterSignup", true);
        bp6 bp6Var = new bp6();
        bp6Var.u0(k);
        presentFragment(bp6Var, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.w, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        return arrayList;
    }

    public final /* synthetic */ void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            ru7.f(this.currentAccount).k(ru7.s0, this.E);
            e0();
        }
    }

    public final /* synthetic */ void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            ru7.f(this.currentAccount).k(ru7.s0, this.E);
            e0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ffc(this, (byte) 5), 8);
            return;
        }
        u0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                C0(jh6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                C0(jh6.M0(R.string.AppName, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.E = null;
            this.G = new byte[0];
            ru7.f(this.currentAccount).k(ru7.t0, new Object[0]);
            ru7.f(this.currentAccount).k(ru7.s0, new Object[0]);
            finishFragment();
        }
    }

    public final /* synthetic */ void k0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.E.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ffc(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = f0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new ffc(this, (byte) 4), 10);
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
            tfc tfcVar = new tfc(this.currentAccount, 0, this.E);
            tfcVar.L.add(this);
            tfcVar.E0(this.G, this.H, this.I, false);
            presentFragment(tfcVar);
            return;
        }
        byte b = 3;
        if (i == this.M || i == this.N) {
            tfc tfcVar2 = new tfc(this.currentAccount, 3, this.E);
            tfcVar2.L.add(this);
            tfcVar2.E0(this.G, this.H, this.I, true);
            presentFragment(tfcVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131743514, null);
            if (this.E.has_secure_values) {
                StringBuilder l = j10.l(M0, "\n\n");
                l.append(jh6.M0(2131743515, null));
                M0 = l.toString();
            }
            String M02 = jh6.M0(2131743513, null);
            String M03 = jh6.M0(2131751394, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.U = M0;
            ceVar.S = M02;
            alertDialog$Builder.j(M03, new w65(this, b));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.x = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            if (!c0(password, false)) {
                ck.u0(getParentActivity(), jh6.M0(2131743394, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.G;
                this.F = (bArr != null && bArr.length > 0) || !this.E.has_password;
            }
            g0(this.E);
            ru7.f(this.currentAccount).k(ru7.s0, this.E);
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
                C0(jh6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                C0(jh6.M0(R.string.AppName, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.E;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        hfc hfcVar = new hfc(this, this.currentAccount, password);
        hfcVar.L.add(this);
        hfcVar.E0(this.G, this.H, this.I, false);
        presentFragment(hfcVar);
    }

    public final void o0(byte[] bArr, boolean z) {
        if (this.b0 == null || !z) {
            u0();
        }
        if (!z) {
            ck.u0(getParentActivity(), jh6.M0(2131743394, null), true);
            return;
        }
        this.G = bArr;
        this.F = true;
        if (this.b0 != null) {
            am.w1(this.r);
            this.b0.h(f0());
            return;
        }
        if (!TextUtils.isEmpty(this.E.email_unconfirmed_pattern)) {
            tfc tfcVar = new tfc(this.currentAccount, 5, this.E);
            tfcVar.E0(this.G, this.H, this.I, true);
            presentFragment(tfcVar, true);
            return;
        }
        am.w1(this.r);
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
        ca9 ca9Var = this.e;
        if (ca9Var == null) {
            return;
        }
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                i = 0;
                ca9Var.setVisibility(i);
            }
        }
        i = 8;
        ca9Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        y0(null);
        E0();
        ru7.f(this.currentAccount).b(this, ru7.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        am.r(this.c0);
        ru7.f(this.currentAccount).n(this, ru7.r0);
        this.y = true;
        ce ceVar = this.s;
        if (ceVar != null) {
            try {
                ceVar.dismiss();
            } catch (Exception e) {
                lf4.g(e, true);
            }
            this.s = null;
        }
        am.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        am.Y2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l54 l54Var = this.w;
            if (l54Var != null) {
                l54Var.setProgressBarColor(jwb.x0(null, jwb.h6, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
                am.f3(new jx6((Object) this, z, (Object) bArr2, (byte) 28));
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
            if (!m88.T0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new vg2(objArr == true ? 1 : 0));
                this.I = null;
                this.H = 0L;
            }
        } else {
            this.I = null;
            this.H = 0L;
        }
        z = true;
        am.f3(new jx6((Object) this, z, (Object) bArr2, (byte) 28));
    }

    public final /* synthetic */ void q0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.E = password;
            g0(password);
            ru7.f(this.currentAccount).k(ru7.s0, this.E);
            z0();
        }
    }

    public final void r0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ffc(this, (byte) 2), 8);
            return;
        }
        u0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            w0(true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            C0(jh6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            C0(jh6.M0(R.string.AppName, null), jh6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? jh6.G(intValue, "Seconds", new Object[0]) : jh6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void s0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.E.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? sz9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        fv8 fv8Var = new fv8(this, bArr, c, (byte) 29);
        TL_account.Password password = this.E;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            fv8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = sz9.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, fv8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        fv8Var.run(null, tL_error2);
    }

    public final void t0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.x = true;
            ifc ifcVar = this.a;
            if (ifcVar != null) {
                ifcVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new vdb(this, z2, z, runnable), 10);
    }

    public final void u0() {
        ce ceVar;
        tta ttaVar = this.c;
        if (ttaVar != null) {
            ttaVar.b(false);
        }
        if (!this.F || (ceVar = this.s) == null) {
            return;
        }
        try {
            ceVar.dismiss();
        } catch (Exception e) {
            lf4.g(e, true);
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
            tta ttaVar = this.c;
            if (ttaVar != null) {
                ttaVar.b(true);
                return;
            }
            return;
        }
        ce ceVar = new ce(3, null, getParentActivity());
        this.s = ceVar;
        ceVar.j0 = false;
        if (z) {
            ceVar.r(300L);
        } else {
            ceVar.show();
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
        am.D3(5.0f, this.n, null);
    }

    public final void x0() {
        TL_account.Password password = this.E;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            v0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new ffc(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.E.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(jh6.M0(2131745773, null), new w65(this, (byte) 5));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                String M0 = jh6.M0(2131745748, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131745727, null);
                showDialog(ceVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.E.pending_reset_date) {
                d0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(jh6.M0(2131745773, null), new w65(this, (byte) 4));
            alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
            String M02 = jh6.M0(2131745748, null);
            ce ceVar2 = alertDialog$Builder2.a;
            ceVar2.S = M02;
            ceVar2.U = jh6.M0(2131745721, null);
            showDialog(ceVar2);
            TextView textView = (TextView) ceVar2.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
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
        byte[] j1 = am.j1(obj);
        v0(false);
        Utilities.e.b(new nqb((Object) this, (Object) j1, (byte) 24));
    }
}
