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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements as7 {
    public ScrollView E;
    public rs4 F;
    public u8c G;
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
    public final ucc W;
    public boolean X;
    public int Y;
    public ycc Z;
    public adc a;
    public byte a0;
    public mc9 b;
    public String b0;
    public o79 c;
    public bdc c0;
    private int changePasswordRow;
    public TextView d;
    public final ucc d0;
    public TextView e;
    public TextView f;
    public TextView h;
    public ura n;
    public TextView r;
    public EditTextBoldCursor s;
    private int turnPasswordOffRow;
    public iz7 w;
    public pd x;
    public e54 y;

    public TwoStepVerificationActivity() {
        super(null);
        this.K = true;
        this.L = new byte[0];
        this.W = new ucc(this, (byte) 2);
        this.Y = -1;
        this.d0 = new ucc(this, (byte) 3);
    }

    public static boolean b0(TL_account.Password password, boolean z) {
        return z ? !(password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) : ((password.new_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.new_secure_algo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown)) ? false : true;
    }

    public static void f0(TL_account.Password password) {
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

    public final void A0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        this.J = password;
        this.L = bArr;
        this.N = bArr2;
        this.M = j;
        this.K = (bArr != null && bArr.length > 0) || !password.has_password;
    }

    public final void B0(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(pf6.M0(2131747545, null), null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = str;
        pdVar.U = str2;
        showDialog(pdVar);
    }

    public final void C0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(2131742492, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(pf6.M0(2131743574, null), null);
        alertDialog$Builder.g(pf6.M0(2131750546, null), new d55(this, (byte) 1));
        vub.X((TextView) alertDialog$Builder.o().c(-2), xtb.q7, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        TextView textView;
        if (this.K) {
            return;
        }
        int i = this.J.pending_reset_date;
        ucc uccVar = this.d0;
        if (i != 0) {
            int currentTime = getConnectionsManager().getCurrentTime();
            int i2 = this.J.pending_reset_date;
            if (currentTime <= i2) {
                int max = Math.max(1, i2 - getConnectionsManager().getCurrentTime());
                this.h.setText(pf6.a0("RestorePasswordResetIn", null, 2131745783, max > 86400 ? pf6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? pf6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                vub.X(this.h, xtb.D6, null);
                if (this.n.getVisibility() != 8) {
                    this.n.setVisibility(8);
                }
                if (this.h.getVisibility() != 0) {
                    this.h.setVisibility(0);
                }
                this.r.setVisibility(0);
                ol.r(uccVar);
                ol.e3(uccVar, 1000L);
                if (this.J == null && this.n != null && this.h.getVisibility() == 0) {
                    return;
                }
                ol.r(uccVar);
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
        ura uraVar = this.n;
        if (i3 == 0) {
            uraVar.l(pf6.M0(2131750543, null), false);
            this.r.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            uraVar.l(pf6.M0(2131745807, null), false);
            this.r.setVisibility(0);
            this.n.setVisibility(0);
        }
        vub.W(this.n, xtb.q6, null);
        ol.r(uccVar);
        if (this.J == null) {
        }
        ol.r(uccVar);
        textView = this.r;
        if (textView == null) {
        }
    }

    public final void E0() {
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
                mc9 mc9Var = this.b;
                if (mc9Var != null) {
                    mc9Var.setVisibility(0);
                    this.E.setVisibility(4);
                    this.b.setEmptyView(this.y);
                }
                if (this.s != null) {
                    this.F.e(false, false);
                    this.s.setVisibility(4);
                    this.d.setVisibility(4);
                    this.f.setVisibility(8);
                    this.n.setVisibility(4);
                    D0();
                }
                View view = this.fragmentView;
                int i = xtb.a7;
                vub.h(i, null, view);
                this.fragmentView.setTag(Integer.valueOf(i));
                return;
            }
            mc9 mc9Var2 = this.b;
            if (mc9Var2 != null) {
                mc9Var2.setEmptyView(null);
                this.b.setVisibility(4);
                this.E.setVisibility(0);
                this.y.setVisibility(4);
            }
            if (this.s != null) {
                this.F.e(true, false);
                this.s.setVisibility(0);
                View view2 = this.fragmentView;
                int i2 = xtb.d6;
                vub.h(i2, null, view2);
                this.fragmentView.setTag(Integer.valueOf(i2));
                this.d.setVisibility(0);
                this.n.setVisibility(0);
                D0();
                this.f.setVisibility(8);
                boolean isEmpty = TextUtils.isEmpty(this.J.hint);
                EditTextBoldCursor editTextBoldCursor = this.s;
                if (isEmpty) {
                    editTextBoldCursor.setHint((CharSequence) null);
                } else {
                    editTextBoldCursor.setHint(this.J.hint);
                }
                ol.e3(new ucc(this, b), 200L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.B6));
        hashSet.add(Integer.valueOf(xtb.p7));
        hashSet.add(Integer.valueOf(xtb.d7));
        hashSet.add(Integer.valueOf(xtb.i6));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(pf6.M0(2131752548, null), new d55(this, (byte) 2));
        alertDialog$Builder.g(pf6.M0(2131752549, null), null);
        String M0 = pf6.M0(2131752544, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131752550, null);
        showDialog(pdVar);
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
        bdc bdcVar;
        boolean z;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 0;
        this.actionBar.setAllowOverlayTitle(false);
        final byte b2 = 1;
        if (!this.K || this.c0 != null) {
            vub.h(xtb.d6, null, this.actionBar);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i2 = xtb.G6;
            vub.l(aVar, 5, i2, null);
            vub.l(this.actionBar, 1, i2, null);
            vub.l(this.actionBar, 3, xtb.u8, null);
            this.actionBar.setCastShadows(false);
        }
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 23));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i3 = xtb.d6;
        vub.h(i3, null, frameLayout);
        ScrollView scrollView = new ScrollView(context);
        this.E = scrollView;
        scrollView.setFillViewport(true);
        frameLayout.addView(this.E, tye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        this.E.addView(linearLayout, tye.x(-1, -2, 51));
        o79 o79Var = new o79(context);
        this.c = o79Var;
        o79Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.c.d();
        o79 o79Var2 = this.c;
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                o79Var2.setVisibility(i);
                linearLayout.addView(this.c, tye.r(100, 100, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                int i4 = xtb.G6;
                vub.X(textView, i4, null);
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                this.d.setTypeface(ol.o());
                TextView m = op8.m(linearLayout, this.d, tye.t(-2, -2, 1, 24, 8, 24, 0), context);
                this.e = m;
                int i5 = xtb.D6;
                vub.X(m, i5, null);
                this.e.setTextSize(1, 15.0f);
                this.e.setGravity(1);
                this.e.setVisibility(8);
                linearLayout.addView(this.e, tye.t(-2, -2, 1, 42, 8, 42, 0));
                iz7 iz7Var = new iz7(context, null);
                this.w = iz7Var;
                iz7Var.setText(pf6.M0(2131751073, null));
                this.w.b(1.0f, 1.0f, false);
                linearLayout.addView(this.w, tye.t(-1, -2, 1, 24, 24, 24, 0));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.s = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                vub.X(this.s, i4, null);
                vub.D(this.s, xtb.H6, null);
                this.s.setBackground(null);
                this.s.setSingleLine(true);
                this.s.setInputType(es7.M1);
                this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.s.setTypeface(Typeface.DEFAULT);
                EditTextBoldCursor editTextBoldCursor2 = this.s;
                int i6 = xtb.l6;
                vub.v(editTextBoldCursor2, i6, null);
                this.s.setCursorWidth(1.5f);
                this.s.setContentDescription(pf6.M0(2131751073, null));
                int M = ol.M(16.0f);
                this.s.setPadding(M, M, M, M);
                this.w.addView(this.s, tye.c(-2.0f, -1));
                this.w.e(this.s);
                this.s.setOnFocusChangeListener(new rt0(this, (byte) 20));
                this.s.setOnEditorActionListener(new j(this, (byte) 27));
                this.s.addTextChangedListener(new pl6(this, (byte) 21));
                TextView textView2 = new TextView(context);
                this.f = textView2;
                vub.X(textView2, i5, null);
                this.f.setTextSize(1, 14.0f);
                this.f.setGravity((!pf6.a0 ? 5 : 3) | 48);
                this.f.setText(pf6.M0(2131742362, null));
                TextView m2 = op8.m(linearLayout, this.f, tye.t(-2, -2, (!pf6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
                this.h = m2;
                vub.X(m2, i5, null);
                this.h.setTextSize(1, 12.0f);
                this.h.setGravity((!pf6.a0 ? 5 : 3) | 48);
                linearLayout.addView(this.h, tye.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(80);
                linearLayout2.setClipChildren(false);
                linearLayout.addView(linearLayout2, tye.l(1.0f, -1, 0));
                ura uraVar = new ura(context);
                this.n = uraVar;
                uraVar.setTextSize(15);
                this.n.setGravity(19);
                this.n.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
                frameLayout.addView(this.n, tye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.n.setOnClickListener(new View.OnClickListener(this) { // from class: xcc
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
                                twoStepVerificationActivity.w0();
                                break;
                            case 1:
                                twoStepVerificationActivity.c0();
                                break;
                            default:
                                twoStepVerificationActivity.y0();
                                break;
                        }
                    }
                });
                ys9.b(this.n);
                TextView textView3 = new TextView(context);
                this.r = textView3;
                textView3.setTextSize(1, 15.0f);
                this.r.setGravity(19);
                this.r.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
                this.r.setText(pf6.M0(2131752544, null));
                vub.X(this.r, xtb.q6, null);
                this.r.setVisibility(8);
                frameLayout.addView(this.r, tye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.r.setOnClickListener(new View.OnClickListener(this) { // from class: xcc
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
                                twoStepVerificationActivity.w0();
                                break;
                            case 1:
                                twoStepVerificationActivity.c0();
                                break;
                            default:
                                twoStepVerificationActivity.y0();
                                break;
                        }
                    }
                });
                ys9.b(this.r);
                rs4 rs4Var = new rs4(this.resourceProvider, context, false);
                this.F = rs4Var;
                ys9.b(rs4Var);
                final byte b3 = 2;
                this.F.setOnClickListener(new View.OnClickListener(this) { // from class: xcc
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
                                twoStepVerificationActivity.w0();
                                break;
                            case 1:
                                twoStepVerificationActivity.c0();
                                break;
                            default:
                                twoStepVerificationActivity.y0();
                                break;
                        }
                    }
                });
                u8c u8cVar = new u8c(context);
                this.G = u8cVar;
                u8cVar.setTransformType(1);
                this.G.setProgress(0.0f);
                this.G.setColor(xtb.w0(null, xtb.O9, false));
                this.G.setDrawBackground(false);
                this.F.setContentDescription(pf6.M0(2131747968, null));
                this.F.addView(this.G, tye.e(56, 56, 17));
                this.F.a(this.G);
                frameLayout.addView(this.F, rs4.b());
                e54 e54Var = new e54(context, null);
                this.y = e54Var;
                e54Var.b();
                frameLayout.addView(this.y, tye.c(-1.0f, -1));
                mc9 mc9Var = new mc9(context, null);
                this.b = mc9Var;
                mc9Var.setSections(true);
                this.b.setLayoutManager(new v86(1, false));
                this.b.setEmptyView(this.y);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout.addView(this.b, tye.c(-1.0f, -1));
                mc9 mc9Var2 = this.b;
                adc adcVar = new adc(this, context);
                this.a = adcVar;
                mc9Var2.setAdapter(adcVar);
                this.b.setOnItemClickListener(new d99(this, (byte) 28));
                ycc yccVar = new ycc(context, null);
                this.Z = yccVar;
                yccVar.setSize(ol.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.Z.setProgressColor(xtb.w0(null, i6, false));
                this.actionBar.addView(this.Z, tye.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
                E0();
                if (this.K || this.c0 != null) {
                    this.actionBar.setTitle(null);
                } else {
                    this.actionBar.setTitle(pf6.M0(2131743572, null));
                }
                bdcVar = this.c0;
                TextView textView4 = this.d;
                if (bdcVar == null) {
                    textView4.setText(pf6.M0(2131742349, null));
                    byte b4 = this.a0;
                    if (b4 == 1) {
                        this.e.setText(pf6.M0(2131746927, null));
                    } else {
                        TextView textView5 = this.e;
                        if (b4 == 2) {
                            dn9.r(null, null, 2131746930, new Object[]{this.b0}, textView5);
                        } else if (b4 == 3) {
                            dn9.r(null, null, 2131746929, new Object[]{this.b0}, textView5);
                        } else {
                            textView5.setText(pf6.M0(2131746928, null));
                        }
                    }
                    this.e.setVisibility(0);
                } else {
                    textView4.setText(pf6.M0(2131742349, null));
                    this.e.setVisibility(0);
                    this.e.setText(pf6.M0(2131748467, null));
                }
                z = this.K;
                View view = this.fragmentView;
                if (z) {
                    vub.h(i3, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i3));
                } else {
                    int i7 = xtb.a7;
                    vub.h(i7, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i7));
                }
                return this.fragmentView;
            }
        }
        i = 8;
        o79Var2.setVisibility(i);
        linearLayout.addView(this.c, tye.r(100, 100, 1));
        TextView textView6 = new TextView(context);
        this.d = textView6;
        int i42 = xtb.G6;
        vub.X(textView6, i42, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setGravity(1);
        this.d.setTypeface(ol.o());
        TextView m3 = op8.m(linearLayout, this.d, tye.t(-2, -2, 1, 24, 8, 24, 0), context);
        this.e = m3;
        int i52 = xtb.D6;
        vub.X(m3, i52, null);
        this.e.setTextSize(1, 15.0f);
        this.e.setGravity(1);
        this.e.setVisibility(8);
        linearLayout.addView(this.e, tye.t(-2, -2, 1, 42, 8, 42, 0));
        iz7 iz7Var2 = new iz7(context, null);
        this.w = iz7Var2;
        iz7Var2.setText(pf6.M0(2131751073, null));
        this.w.b(1.0f, 1.0f, false);
        linearLayout.addView(this.w, tye.t(-1, -2, 1, 24, 24, 24, 0));
        EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
        this.s = editTextBoldCursor3;
        editTextBoldCursor3.setTextSize(1, 18.0f);
        vub.X(this.s, i42, null);
        vub.D(this.s, xtb.H6, null);
        this.s.setBackground(null);
        this.s.setSingleLine(true);
        this.s.setInputType(es7.M1);
        this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.s.setTypeface(Typeface.DEFAULT);
        EditTextBoldCursor editTextBoldCursor22 = this.s;
        int i62 = xtb.l6;
        vub.v(editTextBoldCursor22, i62, null);
        this.s.setCursorWidth(1.5f);
        this.s.setContentDescription(pf6.M0(2131751073, null));
        int M2 = ol.M(16.0f);
        this.s.setPadding(M2, M2, M2, M2);
        this.w.addView(this.s, tye.c(-2.0f, -1));
        this.w.e(this.s);
        this.s.setOnFocusChangeListener(new rt0(this, (byte) 20));
        this.s.setOnEditorActionListener(new j(this, (byte) 27));
        this.s.addTextChangedListener(new pl6(this, (byte) 21));
        TextView textView22 = new TextView(context);
        this.f = textView22;
        vub.X(textView22, i52, null);
        this.f.setTextSize(1, 14.0f);
        this.f.setGravity((!pf6.a0 ? 5 : 3) | 48);
        this.f.setText(pf6.M0(2131742362, null));
        TextView m22 = op8.m(linearLayout, this.f, tye.t(-2, -2, (!pf6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
        this.h = m22;
        vub.X(m22, i52, null);
        this.h.setTextSize(1, 12.0f);
        this.h.setGravity((!pf6.a0 ? 5 : 3) | 48);
        linearLayout.addView(this.h, tye.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(1);
        linearLayout22.setGravity(80);
        linearLayout22.setClipChildren(false);
        linearLayout.addView(linearLayout22, tye.l(1.0f, -1, 0));
        ura uraVar2 = new ura(context);
        this.n = uraVar2;
        uraVar2.setTextSize(15);
        this.n.setGravity(19);
        this.n.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        frameLayout.addView(this.n, tye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: xcc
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
                        twoStepVerificationActivity.w0();
                        break;
                    case 1:
                        twoStepVerificationActivity.c0();
                        break;
                    default:
                        twoStepVerificationActivity.y0();
                        break;
                }
            }
        });
        ys9.b(this.n);
        TextView textView32 = new TextView(context);
        this.r = textView32;
        textView32.setTextSize(1, 15.0f);
        this.r.setGravity(19);
        this.r.setPadding(ol.M(32.0f), 0, ol.M(32.0f), 0);
        this.r.setText(pf6.M0(2131752544, null));
        vub.X(this.r, xtb.q6, null);
        this.r.setVisibility(8);
        frameLayout.addView(this.r, tye.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: xcc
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
                        twoStepVerificationActivity.w0();
                        break;
                    case 1:
                        twoStepVerificationActivity.c0();
                        break;
                    default:
                        twoStepVerificationActivity.y0();
                        break;
                }
            }
        });
        ys9.b(this.r);
        rs4 rs4Var2 = new rs4(this.resourceProvider, context, false);
        this.F = rs4Var2;
        ys9.b(rs4Var2);
        final byte b32 = 2;
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: xcc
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
                        twoStepVerificationActivity.w0();
                        break;
                    case 1:
                        twoStepVerificationActivity.c0();
                        break;
                    default:
                        twoStepVerificationActivity.y0();
                        break;
                }
            }
        });
        u8c u8cVar2 = new u8c(context);
        this.G = u8cVar2;
        u8cVar2.setTransformType(1);
        this.G.setProgress(0.0f);
        this.G.setColor(xtb.w0(null, xtb.O9, false));
        this.G.setDrawBackground(false);
        this.F.setContentDescription(pf6.M0(2131747968, null));
        this.F.addView(this.G, tye.e(56, 56, 17));
        this.F.a(this.G);
        frameLayout.addView(this.F, rs4.b());
        e54 e54Var2 = new e54(context, null);
        this.y = e54Var2;
        e54Var2.b();
        frameLayout.addView(this.y, tye.c(-1.0f, -1));
        mc9 mc9Var3 = new mc9(context, null);
        this.b = mc9Var3;
        mc9Var3.setSections(true);
        this.b.setLayoutManager(new v86(1, false));
        this.b.setEmptyView(this.y);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, tye.c(-1.0f, -1));
        mc9 mc9Var22 = this.b;
        adc adcVar2 = new adc(this, context);
        this.a = adcVar2;
        mc9Var22.setAdapter(adcVar2);
        this.b.setOnItemClickListener(new d99(this, (byte) 28));
        ycc yccVar2 = new ycc(context, null);
        this.Z = yccVar2;
        yccVar2.setSize(ol.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setProgressColor(xtb.w0(null, i62, false));
        this.actionBar.addView(this.Z, tye.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        E0();
        if (this.K) {
        }
        this.actionBar.setTitle(null);
        bdcVar = this.c0;
        TextView textView42 = this.d;
        if (bdcVar == null) {
        }
        z = this.K;
        View view2 = this.fragmentView;
        if (z) {
        }
        return this.fragmentView;
    }

    public final void d0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.L;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        ygc.h(this.currentAccount).t();
        this.N = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        u0(false);
        Utilities.e.c(new cac(this, updatepasswordsettings, (byte) 3));
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == es7.p0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.L = (byte[]) obj;
            }
            s0(null, false, false);
            E0();
        }
    }

    public final TLRPC.TL_inputCheckPasswordSRP e0() {
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            return null;
        }
        return ox9.d(this.L, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle l = wt2.l("afterSignup", true);
        fn6 fn6Var = new fn6();
        fn6Var.t0(l);
        presentFragment(fn6Var, true);
    }

    public final /* synthetic */ void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            f0(password);
            es7.f(this.currentAccount).k(es7.q0, this.J);
            d0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xub(this.y, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.h6));
        arrayList.add(new xub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.D6));
        arrayList.add(new xub(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.k6));
        arrayList.add(new xub(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.l6));
        return arrayList;
    }

    public final /* synthetic */ void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            f0(password);
            es7.f(this.currentAccount).k(es7.q0, this.J);
            d0();
        }
    }

    public final void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new tcc(this, (byte) 6), 8);
            return;
        }
        t0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                B0(pf6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                B0(pf6.M0(R.string.AppName, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.J = null;
            this.L = new byte[0];
            es7.f(this.currentAccount).k(es7.r0, new Object[0]);
            es7.f(this.currentAccount).k(es7.q0, new Object[0]);
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lo2.h(xtb.w0(null, xtb.d6, true)) > 0.699999988079071d;
    }

    public final /* synthetic */ void j0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.J.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new tcc(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = e0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new tcc(this, (byte) 4), 10);
    }

    public final void k0(int i) {
        if (i == this.P || i == this.changePasswordRow) {
            pdc pdcVar = new pdc(this.currentAccount, 0, this.J);
            pdcVar.K.add(this);
            pdcVar.I0(this.L, this.M, this.N, false);
            presentFragment(pdcVar);
            return;
        }
        byte b = 3;
        if (i == this.R || i == this.S) {
            pdc pdcVar2 = new pdc(this.currentAccount, 3, this.J);
            pdcVar2.K.add(this);
            pdcVar2.I0(this.L, this.M, this.N, true);
            presentFragment(pdcVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = pf6.M0(2131743581, null);
            if (this.J.has_secure_values) {
                StringBuilder l = z00.l(M0, "\n\n");
                l.append(pf6.M0(2131743582, null));
                M0 = l.toString();
            }
            String M02 = pf6.M0(2131743580, null);
            String M03 = pf6.M0(2131751392, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.U = M0;
            pdVar.S = M02;
            alertDialog$Builder.j(M03, new d55(this, b));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, null);
            }
        }
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.H = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            if (!b0(password, false)) {
                qj.u0(getParentActivity(), pf6.M0(2131743461, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.L;
                this.K = (bArr != null && bArr.length > 0) || !this.J.has_password;
            }
            f0(this.J);
            es7.f(this.currentAccount).k(es7.q0, this.J);
        }
        if (runnable != null) {
            runnable.run();
        }
        E0();
    }

    public final void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        t0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                B0(pf6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                B0(pf6.M0(R.string.AppName, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.J;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        zcc zccVar = new zcc(this, this.currentAccount, password);
        zccVar.K.add(this);
        zccVar.I0(this.L, this.M, this.N, false);
        presentFragment(zccVar);
    }

    public final void n0(byte[] bArr, boolean z) {
        if (this.c0 == null || !z) {
            t0();
        }
        if (!z) {
            qj.u0(getParentActivity(), pf6.M0(2131743461, null), true);
            return;
        }
        this.L = bArr;
        this.K = true;
        if (this.c0 != null) {
            ol.u1(this.s);
            this.c0.g(e0());
            return;
        }
        if (!TextUtils.isEmpty(this.J.email_unconfirmed_pattern)) {
            pdc pdcVar = new pdc(this.currentAccount, 5, this.J);
            pdcVar.I0(this.L, this.M, this.N, true);
            presentFragment(pdcVar, true);
            return;
        }
        ol.u1(this.s);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        twoStepVerificationActivity.K = true;
        twoStepVerificationActivity.L = this.L;
        twoStepVerificationActivity.J = this.J;
        twoStepVerificationActivity.N = this.N;
        twoStepVerificationActivity.M = this.M;
        presentFragment(twoStepVerificationActivity, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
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
                ol.d3(new sv6((Object) this, z, (Object) bArr2, (byte) 26));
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
            if (!b68.S0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                updatepasswordsettings.password = e0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                updatepasswordsettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = updatepasswordsettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new ng2(objArr == true ? 1 : 0));
                this.N = null;
                this.M = 0L;
            }
        } else {
            this.N = null;
            this.M = 0L;
        }
        z = true;
        ol.d3(new sv6((Object) this, z, (Object) bArr2, (byte) 26));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (this.Y < 0) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        C0();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        o79 o79Var = this.c;
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                o79Var.setVisibility(i);
            }
        }
        i = 8;
        o79Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        x0(null);
        E0();
        es7.f(this.currentAccount).b(this, es7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        ol.r(this.d0);
        es7.f(this.currentAccount).n(this, es7.p0);
        this.I = true;
        pd pdVar = this.x;
        if (pdVar != null) {
            try {
                pdVar.dismiss();
            } catch (Exception e) {
                ve4.g(e, true);
            }
            this.x = null;
        }
        ol.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ol.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e54 e54Var = this.y;
            if (e54Var != null) {
                e54Var.setProgressBarColor(xtb.w0(null, xtb.h6, false));
            }
            u8c u8cVar = this.G;
            if (u8cVar != null) {
                u8cVar.setColor(xtb.w0(null, xtb.O9, false));
            }
            ycc yccVar = this.Z;
            if (yccVar != null) {
                yccVar.setProgressColor(xtb.w0(null, xtb.l6, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.X) {
                w0();
                this.X = false;
            } else if (this.O) {
                z0();
                this.O = false;
            }
        }
    }

    public final /* synthetic */ void p0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            f0(password);
            es7.f(this.currentAccount).k(es7.q0, this.J);
            y0();
        }
    }

    public final void q0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new tcc(this, (byte) 5), 8);
            return;
        }
        t0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            v0(this.w, this.s, true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            B0(pf6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            B0(pf6.M0(R.string.AppName, null), pf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? pf6.G(intValue, "Seconds", new Object[0]) : pf6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void r0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.J.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? ox9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        ts8 ts8Var = new ts8(this, bArr, c, (byte) 27);
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ts8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = ox9.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, ts8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        ts8Var.run(null, tL_error2);
    }

    public final void s0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.H = true;
            adc adcVar = this.a;
            if (adcVar != null) {
                adcVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gbb(this, z2, z, runnable), 10);
    }

    public final void t0() {
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<ycc, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.Z, (Property<ycc, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.Z, (Property<ycc, Float>) View.SCALE_Y, 0.1f));
            animatorSet.setInterpolator(j63.f);
            animatorSet.start();
            return;
        }
        pd pdVar = this.x;
        if (pdVar == null) {
            return;
        }
        try {
            pdVar.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        this.x = null;
    }

    public final void u0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.x != null) {
            return;
        }
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<ycc, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<ycc, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<ycc, Float>) View.SCALE_Y, 1.0f));
            animatorSet.setInterpolator(j63.f);
            animatorSet.start();
            return;
        }
        pd pdVar = new pd(3, null, getParentActivity());
        this.x = pdVar;
        pdVar.j0 = false;
        if (z) {
            pdVar.q(300L);
        } else {
            pdVar.show();
        }
    }

    public final void v0(iz7 iz7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        iz7Var.a(1.0f);
        ol.B3(5.0f, iz7Var, new ucc(this, (byte) 1));
    }

    public final void w0() {
        TL_account.Password password = this.J;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            u0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new tcc(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.J.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(pf6.M0(2131745832, null), new d55(this, (byte) 5));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                String M0 = pf6.M0(2131745807, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131745786, null);
                showDialog(pdVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.J.pending_reset_date) {
                c0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(pf6.M0(2131745832, null), new d55(this, (byte) 4));
            alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
            String M02 = pf6.M0(2131745807, null);
            pd pdVar2 = alertDialog$Builder2.a;
            pdVar2.S = M02;
            pdVar2.U = pf6.M0(2131745780, null);
            showDialog(pdVar2);
            TextView textView = (TextView) pdVar2.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, null);
            }
        }
    }

    public final void x0(Runnable runnable) {
        byte[] bArr;
        TL_account.Password password = this.J;
        if (password == null || password.current_algo == null || (bArr = this.L) == null || bArr.length <= 0) {
            s0(runnable, true, password != null);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void y0() {
        if (this.K) {
            return;
        }
        String obj = this.s.getText().toString();
        if (obj.length() == 0) {
            v0(this.w, this.s, false);
            return;
        }
        byte[] h1 = ol.h1(obj);
        u0(false);
        Utilities.e.c(new cac(this, h1, (byte) 1));
    }

    public final void z0() {
        u0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new tcc(this, (byte) 0));
    }
}
