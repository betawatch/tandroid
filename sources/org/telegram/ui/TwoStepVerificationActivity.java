package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements ap7 {
    public ScrollView E;
    public wq4 F;
    public n5c G;
    public boolean H;
    public boolean I;
    public TL_account.Password J;
    public boolean K;
    public byte[] L;
    public long M;
    public byte[] N;
    public boolean O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public boolean V;
    public final k9c W;
    public boolean X;
    public int Y;
    public p9c Z;
    public r9c a;
    public byte a0;
    public l99 b;
    public String b0;
    public m49 c;
    public s9c c0;
    private int changePasswordRow;
    public TextView d;
    public final k9c d0;
    public TextView e;
    public TextView f;
    public TextView h;
    public qoa n;
    public TextView r;
    public EditTextBoldCursor s;
    private int turnPasswordOffRow;
    public hw7 w;
    public hd x;
    public k34 y;

    public TwoStepVerificationActivity() {
        super(null);
        this.K = true;
        this.L = new byte[0];
        this.W = new k9c(this, (byte) 2);
        this.Y = -1;
        this.d0 = new k9c(this, (byte) 3);
    }

    public static boolean Z(TL_account.Password password, boolean z) {
        return z ? !(password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) : ((password.new_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.new_secure_algo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown)) ? false : true;
    }

    public static void d0(TL_account.Password password) {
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

    public final void A0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        showDialog(hdVar);
    }

    public final void B0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = sc6.M0(2131742571, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(sc6.M0(2131743580, null), null);
        alertDialog$Builder.g(sc6.M0(2131750546, null), new q25(this, (byte) 1));
        nrb.X((TextView) alertDialog$Builder.o().c(-2), pqb.q7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0() {
        TextView textView;
        if (this.K) {
            return;
        }
        int i = this.J.pending_reset_date;
        k9c k9cVar = this.d0;
        if (i != 0) {
            int currentTime = getConnectionsManager().getCurrentTime();
            int i2 = this.J.pending_reset_date;
            if (currentTime <= i2) {
                int max = Math.max(1, i2 - getConnectionsManager().getCurrentTime());
                this.h.setText(sc6.a0("RestorePasswordResetIn", null, 2131745788, max > 86400 ? sc6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? sc6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                nrb.X(this.h, pqb.D6, null);
                if (this.n.getVisibility() != 8) {
                    this.n.setVisibility(8);
                }
                if (this.h.getVisibility() != 0) {
                    this.h.setVisibility(0);
                }
                this.r.setVisibility(0);
                gl.r(k9cVar);
                gl.e3(k9cVar, 1000L);
                if (this.J == null && this.n != null && this.h.getVisibility() == 0) {
                    return;
                }
                gl.r(k9cVar);
                textView = this.r;
                if (textView == null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
        }
        if (this.h.getVisibility() != 8) {
            this.h.setVisibility(8);
        }
        int i3 = this.J.pending_reset_date;
        qoa qoaVar = this.n;
        if (i3 == 0) {
            qoaVar.l(sc6.M0(2131750543, null), false);
            this.r.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            qoaVar.l(sc6.M0(2131745812, null), false);
            this.r.setVisibility(0);
            this.n.setVisibility(0);
        }
        nrb.W(this.n, pqb.q6, null);
        gl.r(k9cVar);
        if (this.J == null) {
        }
        gl.r(k9cVar);
        textView = this.r;
        if (textView == null) {
        }
    }

    public final void D0() {
        TL_account.Password password;
        StringBuilder sb = new StringBuilder();
        sb.append(this.P);
        sb.append(this.Q);
        sb.append(this.changePasswordRow);
        sb.append(this.turnPasswordOffRow);
        sb.append(this.R);
        sb.append(this.S);
        sb.append(this.T);
        sb.append(this.U);
        byte b = 0;
        this.U = 0;
        this.P = -1;
        this.Q = -1;
        this.changePasswordRow = -1;
        this.turnPasswordOffRow = -1;
        this.R = -1;
        this.S = -1;
        this.T = -1;
        if (!this.H && (password = this.J) != null && this.K) {
            if (password.has_password) {
                this.changePasswordRow = 0;
                this.U = 2;
                this.turnPasswordOffRow = 1;
                if (password.has_recovery) {
                    this.U = 3;
                    this.S = 2;
                } else {
                    this.U = 3;
                    this.R = 2;
                }
                this.U = 4;
                this.T = 3;
            } else {
                this.P = 0;
                this.U = 2;
                this.Q = 1;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.P);
        sb2.append(this.Q);
        sb2.append(this.changePasswordRow);
        sb2.append(this.turnPasswordOffRow);
        sb2.append(this.R);
        sb2.append(this.S);
        sb2.append(this.T);
        sb2.append(this.U);
        if (this.a != null && !sb.toString().equals(sb2.toString())) {
            this.a.f();
        }
        if (this.fragmentView != null) {
            if (this.H || this.K) {
                l99 l99Var = this.b;
                if (l99Var != null) {
                    l99Var.setVisibility(0);
                    this.E.setVisibility(4);
                    this.b.setEmptyView(this.y);
                }
                if (this.s != null) {
                    this.F.e(false, false);
                    this.s.setVisibility(4);
                    this.d.setVisibility(4);
                    this.f.setVisibility(8);
                    this.n.setVisibility(4);
                    C0();
                }
                View view = this.fragmentView;
                int i = pqb.a7;
                nrb.h(i, null, view);
                this.fragmentView.setTag(Integer.valueOf(i));
                return;
            }
            l99 l99Var2 = this.b;
            if (l99Var2 != null) {
                l99Var2.setEmptyView(null);
                this.b.setVisibility(4);
                this.E.setVisibility(0);
                this.y.setVisibility(4);
            }
            if (this.s != null) {
                this.F.e(true, false);
                this.s.setVisibility(0);
                View view2 = this.fragmentView;
                int i2 = pqb.d6;
                nrb.h(i2, null, view2);
                this.fragmentView.setTag(Integer.valueOf(i2));
                this.d.setVisibility(0);
                this.n.setVisibility(0);
                C0();
                this.f.setVisibility(8);
                boolean isEmpty = TextUtils.isEmpty(this.J.hint);
                EditTextBoldCursor editTextBoldCursor = this.s;
                if (isEmpty) {
                    editTextBoldCursor.setHint((CharSequence) null);
                } else {
                    editTextBoldCursor.setHint(this.J.hint);
                }
                gl.e3(new k9c(this, b), 200L);
            }
        }
    }

    public final void a0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(sc6.M0(2131752548, null), new q25(this, (byte) 2));
        alertDialog$Builder.g(sc6.M0(2131752549, null), null);
        String M0 = sc6.M0(2131752544, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131752550, null);
        showDialog(hdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.p7));
        hashSet.add(Integer.valueOf(pqb.d7));
        hashSet.add(Integer.valueOf(pqb.i6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    public final void b0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.L;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        pdc.h(this.currentAccount).t();
        this.N = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        s0(false);
        Utilities.e.c(new n9c(this, updatepasswordsettings, (byte) 1));
    }

    public final TLRPC.TL_inputCheckPasswordSRP c0() {
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            return null;
        }
        return nu9.d(this.L, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fc  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        s9c s9cVar;
        boolean z;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 0;
        this.actionBar.setAllowOverlayTitle(false);
        final byte b2 = 1;
        if (!this.K || this.c0 != null) {
            nrb.h(pqb.d6, null, this.actionBar);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i2 = pqb.G6;
            nrb.l(aVar, 5, i2, null);
            nrb.l(this.actionBar, 1, i2, null);
            nrb.l(this.actionBar, 3, pqb.u8, null);
            this.actionBar.setCastShadows(false);
        }
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 24));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i3 = pqb.d6;
        nrb.h(i3, null, frameLayout);
        ScrollView scrollView = new ScrollView(context);
        this.E = scrollView;
        scrollView.setFillViewport(true);
        frameLayout.addView(this.E, que.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        this.E.addView(linearLayout, que.x(-1, -2, 51));
        m49 m49Var = new m49(context);
        this.c = m49Var;
        m49Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.c.d();
        m49 m49Var2 = this.c;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                m49Var2.setVisibility(i);
                linearLayout.addView(this.c, que.r(100, 100, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                int i4 = pqb.G6;
                nrb.X(textView, i4, null);
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                this.d.setTypeface(gl.o());
                TextView m = km8.m(linearLayout, this.d, que.t(-2, -2, 1, 24, 8, 24, 0), context);
                this.e = m;
                int i5 = pqb.D6;
                nrb.X(m, i5, null);
                this.e.setTextSize(1, 15.0f);
                this.e.setGravity(1);
                this.e.setVisibility(8);
                linearLayout.addView(this.e, que.t(-2, -2, 1, 42, 8, 42, 0));
                hw7 hw7Var = new hw7(context, null);
                this.w = hw7Var;
                hw7Var.setText(sc6.M0(2131751073, null));
                this.w.b(1.0f, 1.0f, false);
                linearLayout.addView(this.w, que.t(-1, -2, 1, 24, 24, 24, 0));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.s = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                nrb.X(this.s, i4, null);
                nrb.D(this.s, pqb.H6, null);
                this.s.setBackground(null);
                this.s.setSingleLine(true);
                this.s.setInputType(ep7.M1);
                this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.s.setTypeface(Typeface.DEFAULT);
                EditTextBoldCursor editTextBoldCursor2 = this.s;
                int i6 = pqb.l6;
                nrb.v(editTextBoldCursor2, i6, null);
                this.s.setCursorWidth(1.5f);
                this.s.setContentDescription(sc6.M0(2131751073, null));
                int M = gl.M(16.0f);
                this.s.setPadding(M, M, M, M);
                this.w.addView(this.s, que.c(-2.0f, -1));
                this.w.e(this.s);
                this.s.setOnFocusChangeListener(new ts0(this, (byte) 20));
                this.s.setOnEditorActionListener(new j(this, (byte) 27));
                this.s.addTextChangedListener(new si6(this, (byte) 21));
                TextView textView2 = new TextView(context);
                this.f = textView2;
                nrb.X(textView2, i5, null);
                this.f.setTextSize(1, 14.0f);
                this.f.setGravity((!sc6.a0 ? 5 : 3) | 48);
                this.f.setText(sc6.M0(2131742441, null));
                TextView m2 = km8.m(linearLayout, this.f, que.t(-2, -2, (!sc6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
                this.h = m2;
                nrb.X(m2, i5, null);
                this.h.setTextSize(1, 12.0f);
                this.h.setGravity((!sc6.a0 ? 5 : 3) | 48);
                linearLayout.addView(this.h, que.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(80);
                linearLayout2.setClipChildren(false);
                linearLayout.addView(linearLayout2, que.l(1.0f, -1, 0));
                qoa qoaVar = new qoa(context);
                this.n = qoaVar;
                qoaVar.setTextSize(15);
                this.n.setGravity(19);
                this.n.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                frameLayout.addView(this.n, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.n.setOnClickListener(new View.OnClickListener(this) { // from class: o9c
                    public final /* synthetic */ TwoStepVerificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b;
                        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                        switch (b3) {
                            case 0:
                                twoStepVerificationActivity.u0();
                                break;
                            case 1:
                                twoStepVerificationActivity.a0();
                                break;
                            default:
                                twoStepVerificationActivity.x0();
                                break;
                        }
                    }
                });
                uq9.c(this.n);
                TextView textView3 = new TextView(context);
                this.r = textView3;
                textView3.setTextSize(1, 15.0f);
                this.r.setGravity(19);
                this.r.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                this.r.setText(sc6.M0(2131752544, null));
                nrb.X(this.r, pqb.q6, null);
                this.r.setVisibility(8);
                frameLayout.addView(this.r, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.r.setOnClickListener(new View.OnClickListener(this) { // from class: o9c
                    public final /* synthetic */ TwoStepVerificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                        switch (b3) {
                            case 0:
                                twoStepVerificationActivity.u0();
                                break;
                            case 1:
                                twoStepVerificationActivity.a0();
                                break;
                            default:
                                twoStepVerificationActivity.x0();
                                break;
                        }
                    }
                });
                uq9.c(this.r);
                wq4 wq4Var = new wq4(this.resourceProvider, context, false);
                this.F = wq4Var;
                uq9.c(wq4Var);
                final byte b3 = 2;
                this.F.setOnClickListener(new View.OnClickListener(this) { // from class: o9c
                    public final /* synthetic */ TwoStepVerificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b32 = b3;
                        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                        switch (b32) {
                            case 0:
                                twoStepVerificationActivity.u0();
                                break;
                            case 1:
                                twoStepVerificationActivity.a0();
                                break;
                            default:
                                twoStepVerificationActivity.x0();
                                break;
                        }
                    }
                });
                n5c n5cVar = new n5c(context);
                this.G = n5cVar;
                n5cVar.setTransformType(1);
                this.G.setProgress(0.0f);
                this.G.setColor(pqb.w0(null, pqb.O9, false));
                this.G.setDrawBackground(false);
                this.F.setContentDescription(sc6.M0(2131747973, null));
                this.F.addView(this.G, que.e(56, 56, 17));
                this.F.a(this.G);
                frameLayout.addView(this.F, wq4.b());
                k34 k34Var = new k34(context, null);
                this.y = k34Var;
                k34Var.b();
                frameLayout.addView(this.y, que.c(-1.0f, -1));
                l99 l99Var = new l99(context, null);
                this.b = l99Var;
                l99Var.setSections(true);
                this.b.setLayoutManager(new a66(1, false));
                this.b.setEmptyView(this.y);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout.addView(this.b, que.c(-1.0f, -1));
                l99 l99Var2 = this.b;
                r9c r9cVar = new r9c(this, context);
                this.a = r9cVar;
                l99Var2.setAdapter(r9cVar);
                this.b.setOnItemClickListener(new b69(this, (byte) 28));
                p9c p9cVar = new p9c(context, null);
                this.Z = p9cVar;
                p9cVar.setSize(gl.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.Z.setProgressColor(pqb.w0(null, i6, false));
                this.actionBar.addView(this.Z, que.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
                D0();
                if (this.K || this.c0 != null) {
                    this.actionBar.setTitle(null);
                } else {
                    this.actionBar.setTitle(sc6.M0(2131743578, null));
                }
                s9cVar = this.c0;
                TextView textView4 = this.d;
                if (s9cVar == null) {
                    textView4.setText(sc6.M0(2131742428, null));
                    byte b4 = this.a0;
                    if (b4 == 1) {
                        this.e.setText(sc6.M0(2131746932, null));
                    } else {
                        TextView textView5 = this.e;
                        if (b4 == 2) {
                            ck9.r(null, null, 2131746935, new Object[]{this.b0}, textView5);
                        } else if (b4 == 3) {
                            ck9.r(null, null, 2131746934, new Object[]{this.b0}, textView5);
                        } else {
                            textView5.setText(sc6.M0(2131746933, null));
                        }
                    }
                    this.e.setVisibility(0);
                } else {
                    textView4.setText(sc6.M0(2131742428, null));
                    this.e.setVisibility(0);
                    this.e.setText(sc6.M0(2131748470, null));
                }
                z = this.K;
                View view = this.fragmentView;
                if (z) {
                    nrb.h(i3, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i3));
                } else {
                    int i7 = pqb.a7;
                    nrb.h(i7, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i7));
                }
                return this.fragmentView;
            }
        }
        i = 8;
        m49Var2.setVisibility(i);
        linearLayout.addView(this.c, que.r(100, 100, 1));
        TextView textView6 = new TextView(context);
        this.d = textView6;
        int i42 = pqb.G6;
        nrb.X(textView6, i42, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setGravity(1);
        this.d.setTypeface(gl.o());
        TextView m3 = km8.m(linearLayout, this.d, que.t(-2, -2, 1, 24, 8, 24, 0), context);
        this.e = m3;
        int i52 = pqb.D6;
        nrb.X(m3, i52, null);
        this.e.setTextSize(1, 15.0f);
        this.e.setGravity(1);
        this.e.setVisibility(8);
        linearLayout.addView(this.e, que.t(-2, -2, 1, 42, 8, 42, 0));
        hw7 hw7Var2 = new hw7(context, null);
        this.w = hw7Var2;
        hw7Var2.setText(sc6.M0(2131751073, null));
        this.w.b(1.0f, 1.0f, false);
        linearLayout.addView(this.w, que.t(-1, -2, 1, 24, 24, 24, 0));
        EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
        this.s = editTextBoldCursor3;
        editTextBoldCursor3.setTextSize(1, 18.0f);
        nrb.X(this.s, i42, null);
        nrb.D(this.s, pqb.H6, null);
        this.s.setBackground(null);
        this.s.setSingleLine(true);
        this.s.setInputType(ep7.M1);
        this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.s.setTypeface(Typeface.DEFAULT);
        EditTextBoldCursor editTextBoldCursor22 = this.s;
        int i62 = pqb.l6;
        nrb.v(editTextBoldCursor22, i62, null);
        this.s.setCursorWidth(1.5f);
        this.s.setContentDescription(sc6.M0(2131751073, null));
        int M2 = gl.M(16.0f);
        this.s.setPadding(M2, M2, M2, M2);
        this.w.addView(this.s, que.c(-2.0f, -1));
        this.w.e(this.s);
        this.s.setOnFocusChangeListener(new ts0(this, (byte) 20));
        this.s.setOnEditorActionListener(new j(this, (byte) 27));
        this.s.addTextChangedListener(new si6(this, (byte) 21));
        TextView textView22 = new TextView(context);
        this.f = textView22;
        nrb.X(textView22, i52, null);
        this.f.setTextSize(1, 14.0f);
        this.f.setGravity((!sc6.a0 ? 5 : 3) | 48);
        this.f.setText(sc6.M0(2131742441, null));
        TextView m22 = km8.m(linearLayout, this.f, que.t(-2, -2, (!sc6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
        this.h = m22;
        nrb.X(m22, i52, null);
        this.h.setTextSize(1, 12.0f);
        this.h.setGravity((!sc6.a0 ? 5 : 3) | 48);
        linearLayout.addView(this.h, que.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(1);
        linearLayout22.setGravity(80);
        linearLayout22.setClipChildren(false);
        linearLayout.addView(linearLayout22, que.l(1.0f, -1, 0));
        qoa qoaVar2 = new qoa(context);
        this.n = qoaVar2;
        qoaVar2.setTextSize(15);
        this.n.setGravity(19);
        this.n.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        frameLayout.addView(this.n, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: o9c
            public final /* synthetic */ TwoStepVerificationActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b;
                TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                switch (b32) {
                    case 0:
                        twoStepVerificationActivity.u0();
                        break;
                    case 1:
                        twoStepVerificationActivity.a0();
                        break;
                    default:
                        twoStepVerificationActivity.x0();
                        break;
                }
            }
        });
        uq9.c(this.n);
        TextView textView32 = new TextView(context);
        this.r = textView32;
        textView32.setTextSize(1, 15.0f);
        this.r.setGravity(19);
        this.r.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.r.setText(sc6.M0(2131752544, null));
        nrb.X(this.r, pqb.q6, null);
        this.r.setVisibility(8);
        frameLayout.addView(this.r, que.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: o9c
            public final /* synthetic */ TwoStepVerificationActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b32 = b2;
                TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                switch (b32) {
                    case 0:
                        twoStepVerificationActivity.u0();
                        break;
                    case 1:
                        twoStepVerificationActivity.a0();
                        break;
                    default:
                        twoStepVerificationActivity.x0();
                        break;
                }
            }
        });
        uq9.c(this.r);
        wq4 wq4Var2 = new wq4(this.resourceProvider, context, false);
        this.F = wq4Var2;
        uq9.c(wq4Var2);
        final byte b32 = 2;
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: o9c
            public final /* synthetic */ TwoStepVerificationActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b322 = b32;
                TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                switch (b322) {
                    case 0:
                        twoStepVerificationActivity.u0();
                        break;
                    case 1:
                        twoStepVerificationActivity.a0();
                        break;
                    default:
                        twoStepVerificationActivity.x0();
                        break;
                }
            }
        });
        n5c n5cVar2 = new n5c(context);
        this.G = n5cVar2;
        n5cVar2.setTransformType(1);
        this.G.setProgress(0.0f);
        this.G.setColor(pqb.w0(null, pqb.O9, false));
        this.G.setDrawBackground(false);
        this.F.setContentDescription(sc6.M0(2131747973, null));
        this.F.addView(this.G, que.e(56, 56, 17));
        this.F.a(this.G);
        frameLayout.addView(this.F, wq4.b());
        k34 k34Var2 = new k34(context, null);
        this.y = k34Var2;
        k34Var2.b();
        frameLayout.addView(this.y, que.c(-1.0f, -1));
        l99 l99Var3 = new l99(context, null);
        this.b = l99Var3;
        l99Var3.setSections(true);
        this.b.setLayoutManager(new a66(1, false));
        this.b.setEmptyView(this.y);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, que.c(-1.0f, -1));
        l99 l99Var22 = this.b;
        r9c r9cVar2 = new r9c(this, context);
        this.a = r9cVar2;
        l99Var22.setAdapter(r9cVar2);
        this.b.setOnItemClickListener(new b69(this, (byte) 28));
        p9c p9cVar2 = new p9c(context, null);
        this.Z = p9cVar2;
        p9cVar2.setSize(gl.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setProgressColor(pqb.w0(null, i62, false));
        this.actionBar.addView(this.Z, que.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        D0();
        if (this.K) {
        }
        this.actionBar.setTitle(null);
        s9cVar = this.c0;
        TextView textView42 = this.d;
        if (s9cVar == null) {
        }
        z = this.K;
        View view2 = this.fragmentView;
        if (z) {
        }
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == ep7.p0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.L = (byte[]) obj;
            }
            q0(null, false, false);
            D0();
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
            b0();
        }
    }

    public final /* synthetic */ void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
            b0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle l = ks2.l("afterSignup", true);
        kk6 kk6Var = new kk6();
        kk6Var.r0(l);
        presentFragment(kk6Var, true);
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new j9c(this, (byte) 6), 8);
            return;
        }
        r0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                A0(sc6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                A0(sc6.M0(R.string.AppName, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.J = null;
            this.L = new byte[0];
            ep7.f(this.currentAccount).k(ep7.r0, new Object[0]);
            ep7.f(this.currentAccount).k(ep7.q0, new Object[0]);
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new prb(this.y, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.h6));
        arrayList.add(new prb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D6));
        arrayList.add(new prb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.k6));
        arrayList.add(new prb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.l6));
        return arrayList;
    }

    public final /* synthetic */ void h0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.J.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new j9c(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = c0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new j9c(this, (byte) 4), 10);
    }

    public final void i0(int i) {
        if (i == this.P || i == this.changePasswordRow) {
            gac gacVar = new gac(this.currentAccount, 0, this.J);
            gacVar.K.add(this);
            gacVar.H0(this.L, this.M, this.N, false);
            presentFragment(gacVar);
            return;
        }
        byte b = 3;
        if (i == this.R || i == this.S) {
            gac gacVar2 = new gac(this.currentAccount, 3, this.J);
            gacVar2.K.add(this);
            gacVar2.H0(this.L, this.M, this.N, true);
            presentFragment(gacVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = sc6.M0(2131743587, null);
            if (this.J.has_secure_values) {
                StringBuilder l = b00.l(M0, "\n\n");
                l.append(sc6.M0(2131743588, null));
                M0 = l.toString();
            }
            String M02 = sc6.M0(2131743586, null);
            String M03 = sc6.M0(2131751392, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new q25(this, b));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d;
    }

    public final void j0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.H = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            if (!Z(password, false)) {
                ij.u0(getParentActivity(), sc6.M0(2131743467, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.L;
                this.K = (bArr != null && bArr.length > 0) || !this.J.has_password;
            }
            d0(this.J);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
        }
        if (runnable != null) {
            runnable.run();
        }
        D0();
    }

    public final void k0(TLObject tLObject, TLRPC.TL_error tL_error) {
        r0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                A0(sc6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                A0(sc6.M0(R.string.AppName, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.J;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        q9c q9cVar = new q9c(this, this.currentAccount, password);
        q9cVar.K.add(this);
        q9cVar.H0(this.L, this.M, this.N, false);
        presentFragment(q9cVar);
    }

    public final void l0(byte[] bArr, boolean z) {
        if (this.c0 == null || !z) {
            r0();
        }
        if (!z) {
            ij.u0(getParentActivity(), sc6.M0(2131743467, null), true);
            return;
        }
        this.L = bArr;
        this.K = true;
        if (this.c0 != null) {
            gl.u1(this.s);
            this.c0.h(c0());
            return;
        }
        if (!TextUtils.isEmpty(this.J.email_unconfirmed_pattern)) {
            gac gacVar = new gac(this.currentAccount, 5, this.J);
            gacVar.H0(this.L, this.M, this.N, true);
            presentFragment(gacVar, true);
            return;
        }
        gl.u1(this.s);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        twoStepVerificationActivity.K = true;
        twoStepVerificationActivity.L = this.L;
        twoStepVerificationActivity.J = this.J;
        twoStepVerificationActivity.N = this.N;
        twoStepVerificationActivity.M = this.M;
        presentFragment(twoStepVerificationActivity, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
        boolean z;
        byte[] s;
        TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) tLObject;
        TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings.secure_settings;
        if (tL_secureSecretSettings != null) {
            this.N = tL_secureSecretSettings.secure_secret;
            TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
            z = false;
            Object[] objArr = 0;
            if (!(securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000)) {
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                    byte[] bArr3 = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                    s = Utilities.s(bArr3, bArr, bArr3);
                }
                gl.d3(new zs6((Object) this, z, (Object) bArr2, (byte) 26));
            }
            s = Utilities.m(bArr, ((TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo).salt);
            this.M = passwordsettings.secure_settings.secure_secret_id;
            byte[] bArr4 = new byte[32];
            System.arraycopy(s, 0, bArr4, 0, 32);
            byte[] bArr5 = new byte[16];
            System.arraycopy(s, 32, bArr5, 0, 16);
            byte[] bArr6 = this.N;
            Utilities.b(bArr6, bArr4, bArr5, 0, bArr6.length, 0, 0);
            TLRPC.TL_secureSecretSettings tL_secureSecretSettings2 = passwordsettings.secure_settings;
            if (!z28.R0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                updatepasswordsettings.password = c0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                updatepasswordsettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = updatepasswordsettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new gf2(objArr == true ? 1 : 0));
                this.N = null;
                this.M = 0L;
            }
        } else {
            this.N = null;
            this.M = 0L;
        }
        z = true;
        gl.d3(new zs6((Object) this, z, (Object) bArr2, (byte) 26));
    }

    public final /* synthetic */ void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            d0(password);
            ep7.f(this.currentAccount).k(ep7.q0, this.J);
            x0();
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new j9c(this, (byte) 5), 8);
            return;
        }
        r0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            t0(this.w, this.s, true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            A0(sc6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            A0(sc6.M0(R.string.AppName, null), sc6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? sc6.G(intValue, "Seconds", new Object[0]) : sc6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.Y < 0) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        B0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        m49 m49Var = this.c;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                m49Var.setVisibility(i);
            }
        }
        i = 8;
        m49Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        w0(null);
        D0();
        ep7.f(this.currentAccount).b(this, ep7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl.r(this.d0);
        ep7.f(this.currentAccount).n(this, ep7.p0);
        this.I = true;
        hd hdVar = this.x;
        if (hdVar != null) {
            try {
                hdVar.dismiss();
            } catch (Exception e) {
                yc4.g(e, true);
            }
            this.x = null;
        }
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            k34 k34Var = this.y;
            if (k34Var != null) {
                k34Var.setProgressBarColor(pqb.w0(null, pqb.h6, false));
            }
            n5c n5cVar = this.G;
            if (n5cVar != null) {
                n5cVar.setColor(pqb.w0(null, pqb.O9, false));
            }
            p9c p9cVar = this.Z;
            if (p9cVar != null) {
                p9cVar.setProgressColor(pqb.w0(null, pqb.l6, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.X) {
                u0();
                this.X = false;
            } else if (this.O) {
                y0();
                this.O = false;
            }
        }
    }

    public final /* synthetic */ void p0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.J.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? nu9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        qp8 qp8Var = new qp8(this, bArr, c, (byte) 27);
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            qp8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = nu9.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, qp8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        qp8Var.run(null, tL_error2);
    }

    public final void q0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.H = true;
            r9c r9cVar = this.a;
            if (r9cVar != null) {
                r9cVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new b8b(this, z2, z, runnable), 10);
    }

    public final void r0() {
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<p9c, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.Z, (Property<p9c, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.Z, (Property<p9c, Float>) View.SCALE_Y, 0.1f));
            animatorSet.setInterpolator(t43.f);
            animatorSet.start();
            return;
        }
        hd hdVar = this.x;
        if (hdVar == null) {
            return;
        }
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
        }
        this.x = null;
    }

    public final void s0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.x != null) {
            return;
        }
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<p9c, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<p9c, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<p9c, Float>) View.SCALE_Y, 1.0f));
            animatorSet.setInterpolator(t43.f);
            animatorSet.start();
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        this.x = hdVar;
        hdVar.j0 = false;
        if (z) {
            hdVar.q(300L);
        } else {
            hdVar.show();
        }
    }

    public final void t0(hw7 hw7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            editTextBoldCursor.setText("");
        }
        hw7Var.a(1.0f);
        gl.B3(5.0f, hw7Var, new k9c(this, (byte) 1));
    }

    public final void u0() {
        TL_account.Password password = this.J;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            s0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new j9c(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.J.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(sc6.M0(2131745837, null), new q25(this, (byte) 5));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                String M0 = sc6.M0(2131745812, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131745791, null);
                showDialog(hdVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.J.pending_reset_date) {
                a0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(sc6.M0(2131745837, null), new q25(this, (byte) 4));
            alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
            String M02 = sc6.M0(2131745812, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            hdVar2.U = sc6.M0(2131745785, null);
            showDialog(hdVar2);
            TextView textView = (TextView) hdVar2.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }

    public final void w0(Runnable runnable) {
        byte[] bArr;
        TL_account.Password password = this.J;
        if (password == null || password.current_algo == null || (bArr = this.L) == null || bArr.length <= 0) {
            q0(runnable, true, password != null);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void x0() {
        if (this.K) {
            return;
        }
        String obj = this.s.getText().toString();
        if (obj.length() == 0) {
            t0(this.w, this.s, false);
            return;
        }
        byte[] h1 = gl.h1(obj);
        s0(false);
        Utilities.e.c(new pbb((Object) this, (Object) h1, (byte) 29));
    }

    public final void y0() {
        s0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new j9c(this, (byte) 0));
    }

    public final void z0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        this.J = password;
        this.L = bArr;
        this.N = bArr2;
        this.M = j;
        this.K = (bArr != null && bArr.length > 0) || !password.has_password;
    }
}
