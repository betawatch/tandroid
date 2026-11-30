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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements hq7 {
    public ScrollView E;
    public br4 F;
    public u6c G;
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
    public final rac W;
    public boolean X;
    public int Y;
    public wac Z;
    public yac a;
    public byte a0;
    public ra9 b;
    public String b0;
    public s59 c;
    public zac c0;
    private int changePasswordRow;
    public TextView d;
    public final rac d0;
    public TextView e;
    public TextView f;
    public TextView h;
    public xpa n;
    public TextView r;
    public EditTextBoldCursor s;
    private int turnPasswordOffRow;
    public nx7 w;
    public id x;
    public n34 y;

    public TwoStepVerificationActivity() {
        super(null);
        this.K = true;
        this.L = new byte[0];
        this.W = new rac(this, (byte) 2);
        this.Y = -1;
        this.d0 = new rac(this, (byte) 3);
    }

    public static boolean a0(TL_account.Password password, boolean z) {
        return z ? !(password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) : ((password.new_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.current_algo instanceof TLRPC.TL_passwordKdfAlgoUnknown) || (password.new_secure_algo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown)) ? false : true;
    }

    public static void e0(TL_account.Password password) {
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
        alertDialog$Builder.j(xd6.M0(2131747550, null), null);
        id idVar = alertDialog$Builder.a;
        idVar.S = str;
        idVar.U = str2;
        showDialog(idVar);
    }

    public final void B0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131742498, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(xd6.M0(2131743580, null), null);
        alertDialog$Builder.g(xd6.M0(2131750546, null), new l35(this, (byte) 1));
        vsb.X((TextView) alertDialog$Builder.o().c(-2), xrb.q7, null);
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
        rac racVar = this.d0;
        if (i != 0) {
            int currentTime = getConnectionsManager().getCurrentTime();
            int i2 = this.J.pending_reset_date;
            if (currentTime <= i2) {
                int max = Math.max(1, i2 - getConnectionsManager().getCurrentTime());
                this.h.setText(xd6.a0("RestorePasswordResetIn", null, 2131745788, max > 86400 ? xd6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? xd6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                vsb.X(this.h, xrb.D6, null);
                if (this.n.getVisibility() != 8) {
                    this.n.setVisibility(8);
                }
                if (this.h.getVisibility() != 0) {
                    this.h.setVisibility(0);
                }
                this.r.setVisibility(0);
                hl.r(racVar);
                hl.e3(racVar, 1000L);
                if (this.J == null && this.n != null && this.h.getVisibility() == 0) {
                    return;
                }
                hl.r(racVar);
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
        xpa xpaVar = this.n;
        if (i3 == 0) {
            xpaVar.l(xd6.M0(2131750543, null), false);
            this.r.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            xpaVar.l(xd6.M0(2131745812, null), false);
            this.r.setVisibility(0);
            this.n.setVisibility(0);
        }
        vsb.W(this.n, xrb.q6, null);
        hl.r(racVar);
        if (this.J == null) {
        }
        hl.r(racVar);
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
                ra9 ra9Var = this.b;
                if (ra9Var != null) {
                    ra9Var.setVisibility(0);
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
                int i = xrb.a7;
                vsb.h(i, null, view);
                this.fragmentView.setTag(Integer.valueOf(i));
                return;
            }
            ra9 ra9Var2 = this.b;
            if (ra9Var2 != null) {
                ra9Var2.setEmptyView(null);
                this.b.setVisibility(4);
                this.E.setVisibility(0);
                this.y.setVisibility(4);
            }
            if (this.s != null) {
                this.F.e(true, false);
                this.s.setVisibility(0);
                View view2 = this.fragmentView;
                int i2 = xrb.d6;
                vsb.h(i2, null, view2);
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
                hl.e3(new rac(this, b), 200L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.p7));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
        hashSet.add(Integer.valueOf(xrb.v8));
        hashSet.add(Integer.valueOf(xrb.s8));
    }

    public final void b0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(xd6.M0(2131752548, null), new l35(this, (byte) 2));
        alertDialog$Builder.g(xd6.M0(2131752549, null), null);
        String M0 = xd6.M0(2131752544, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131752550, null);
        showDialog(idVar);
    }

    public final void c0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.L;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        wec.h(this.currentAccount).t();
        this.N = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        t0(false);
        Utilities.e.c(new sac(this, updatepasswordsettings, (byte) 2));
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
        zac zacVar;
        boolean z;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 0;
        this.actionBar.setAllowOverlayTitle(false);
        final byte b2 = 1;
        if (!this.K || this.c0 != null) {
            vsb.h(xrb.d6, null, this.actionBar);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i2 = xrb.G6;
            vsb.l(aVar, 5, i2, null);
            vsb.l(this.actionBar, 1, i2, null);
            vsb.l(this.actionBar, 3, xrb.u8, null);
            this.actionBar.setCastShadows(false);
        }
        this.actionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 24));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i3 = xrb.d6;
        vsb.h(i3, null, frameLayout);
        ScrollView scrollView = new ScrollView(context);
        this.E = scrollView;
        scrollView.setFillViewport(true);
        frameLayout.addView(this.E, rwe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        this.E.addView(linearLayout, rwe.x(-1, -2, 51));
        s59 s59Var = new s59(context);
        this.c = s59Var;
        s59Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.c.d();
        s59 s59Var2 = this.c;
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                i = 0;
                s59Var2.setVisibility(i);
                linearLayout.addView(this.c, rwe.r(100, 100, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                int i4 = xrb.G6;
                vsb.X(textView, i4, null);
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                this.d.setTypeface(hl.o());
                TextView m = tn8.m(linearLayout, this.d, rwe.t(-2, -2, 1, 24, 8, 24, 0), context);
                this.e = m;
                int i5 = xrb.D6;
                vsb.X(m, i5, null);
                this.e.setTextSize(1, 15.0f);
                this.e.setGravity(1);
                this.e.setVisibility(8);
                linearLayout.addView(this.e, rwe.t(-2, -2, 1, 42, 8, 42, 0));
                nx7 nx7Var = new nx7(context, null);
                this.w = nx7Var;
                nx7Var.setText(xd6.M0(2131751073, null));
                this.w.b(1.0f, 1.0f, false);
                linearLayout.addView(this.w, rwe.t(-1, -2, 1, 24, 24, 24, 0));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.s = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                vsb.X(this.s, i4, null);
                vsb.D(this.s, xrb.H6, null);
                this.s.setBackground(null);
                this.s.setSingleLine(true);
                this.s.setInputType(lq7.M1);
                this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.s.setTypeface(Typeface.DEFAULT);
                EditTextBoldCursor editTextBoldCursor2 = this.s;
                int i6 = xrb.l6;
                vsb.v(editTextBoldCursor2, i6, null);
                this.s.setCursorWidth(1.5f);
                this.s.setContentDescription(xd6.M0(2131751073, null));
                int M = hl.M(16.0f);
                this.s.setPadding(M, M, M, M);
                this.w.addView(this.s, rwe.c(-2.0f, -1));
                this.w.e(this.s);
                this.s.setOnFocusChangeListener(new ts0(this, (byte) 20));
                this.s.setOnEditorActionListener(new j(this, (byte) 27));
                this.s.addTextChangedListener(new xj6(this, (byte) 21));
                TextView textView2 = new TextView(context);
                this.f = textView2;
                vsb.X(textView2, i5, null);
                this.f.setTextSize(1, 14.0f);
                this.f.setGravity((!xd6.a0 ? 5 : 3) | 48);
                this.f.setText(xd6.M0(2131742368, null));
                TextView m2 = tn8.m(linearLayout, this.f, rwe.t(-2, -2, (!xd6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
                this.h = m2;
                vsb.X(m2, i5, null);
                this.h.setTextSize(1, 12.0f);
                this.h.setGravity((!xd6.a0 ? 5 : 3) | 48);
                linearLayout.addView(this.h, rwe.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(80);
                linearLayout2.setClipChildren(false);
                linearLayout.addView(linearLayout2, rwe.l(1.0f, -1, 0));
                xpa xpaVar = new xpa(context);
                this.n = xpaVar;
                xpaVar.setTextSize(15);
                this.n.setGravity(19);
                this.n.setPadding(hl.M(32.0f), 0, hl.M(32.0f), 0);
                frameLayout.addView(this.n, rwe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.n.setOnClickListener(new View.OnClickListener(this) { // from class: vac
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
                                twoStepVerificationActivity.v0();
                                break;
                            case 1:
                                twoStepVerificationActivity.b0();
                                break;
                            default:
                                twoStepVerificationActivity.x0();
                                break;
                        }
                    }
                });
                er9.c(this.n);
                TextView textView3 = new TextView(context);
                this.r = textView3;
                textView3.setTextSize(1, 15.0f);
                this.r.setGravity(19);
                this.r.setPadding(hl.M(32.0f), 0, hl.M(32.0f), 0);
                this.r.setText(xd6.M0(2131752544, null));
                vsb.X(this.r, xrb.q6, null);
                this.r.setVisibility(8);
                frameLayout.addView(this.r, rwe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.r.setOnClickListener(new View.OnClickListener(this) { // from class: vac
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
                                twoStepVerificationActivity.v0();
                                break;
                            case 1:
                                twoStepVerificationActivity.b0();
                                break;
                            default:
                                twoStepVerificationActivity.x0();
                                break;
                        }
                    }
                });
                er9.c(this.r);
                br4 br4Var = new br4(this.resourceProvider, context, false);
                this.F = br4Var;
                er9.c(br4Var);
                final byte b3 = 2;
                this.F.setOnClickListener(new View.OnClickListener(this) { // from class: vac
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
                                twoStepVerificationActivity.v0();
                                break;
                            case 1:
                                twoStepVerificationActivity.b0();
                                break;
                            default:
                                twoStepVerificationActivity.x0();
                                break;
                        }
                    }
                });
                u6c u6cVar = new u6c(context);
                this.G = u6cVar;
                u6cVar.setTransformType(1);
                this.G.setProgress(0.0f);
                this.G.setColor(xrb.w0(null, xrb.O9, false));
                this.G.setDrawBackground(false);
                this.F.setContentDescription(xd6.M0(2131747973, null));
                this.F.addView(this.G, rwe.e(56, 56, 17));
                this.F.a(this.G);
                frameLayout.addView(this.F, br4.b());
                n34 n34Var = new n34(context, null);
                this.y = n34Var;
                n34Var.b();
                frameLayout.addView(this.y, rwe.c(-1.0f, -1));
                ra9 ra9Var = new ra9(context, null);
                this.b = ra9Var;
                ra9Var.setSections(true);
                this.b.setLayoutManager(new e76(1, false));
                this.b.setEmptyView(this.y);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout.addView(this.b, rwe.c(-1.0f, -1));
                ra9 ra9Var2 = this.b;
                yac yacVar = new yac(this, context);
                this.a = yacVar;
                ra9Var2.setAdapter(yacVar);
                this.b.setOnItemClickListener(new h79(this, (byte) 28));
                wac wacVar = new wac(context, null);
                this.Z = wacVar;
                wacVar.setSize(hl.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.Z.setProgressColor(xrb.w0(null, i6, false));
                this.actionBar.addView(this.Z, rwe.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
                D0();
                if (this.K || this.c0 != null) {
                    this.actionBar.setTitle(null);
                } else {
                    this.actionBar.setTitle(xd6.M0(2131743578, null));
                }
                zacVar = this.c0;
                TextView textView4 = this.d;
                if (zacVar == null) {
                    textView4.setText(xd6.M0(2131742355, null));
                    byte b4 = this.a0;
                    if (b4 == 1) {
                        this.e.setText(xd6.M0(2131746932, null));
                    } else {
                        TextView textView5 = this.e;
                        if (b4 == 2) {
                            jl9.q(null, null, 2131746935, new Object[]{this.b0}, textView5);
                        } else if (b4 == 3) {
                            jl9.q(null, null, 2131746934, new Object[]{this.b0}, textView5);
                        } else {
                            textView5.setText(xd6.M0(2131746933, null));
                        }
                    }
                    this.e.setVisibility(0);
                } else {
                    textView4.setText(xd6.M0(2131742355, null));
                    this.e.setVisibility(0);
                    this.e.setText(xd6.M0(2131748470, null));
                }
                z = this.K;
                View view = this.fragmentView;
                if (z) {
                    vsb.h(i3, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i3));
                } else {
                    int i7 = xrb.a7;
                    vsb.h(i7, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i7));
                }
                return this.fragmentView;
            }
        }
        i = 8;
        s59Var2.setVisibility(i);
        linearLayout.addView(this.c, rwe.r(100, 100, 1));
        TextView textView6 = new TextView(context);
        this.d = textView6;
        int i42 = xrb.G6;
        vsb.X(textView6, i42, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setGravity(1);
        this.d.setTypeface(hl.o());
        TextView m3 = tn8.m(linearLayout, this.d, rwe.t(-2, -2, 1, 24, 8, 24, 0), context);
        this.e = m3;
        int i52 = xrb.D6;
        vsb.X(m3, i52, null);
        this.e.setTextSize(1, 15.0f);
        this.e.setGravity(1);
        this.e.setVisibility(8);
        linearLayout.addView(this.e, rwe.t(-2, -2, 1, 42, 8, 42, 0));
        nx7 nx7Var2 = new nx7(context, null);
        this.w = nx7Var2;
        nx7Var2.setText(xd6.M0(2131751073, null));
        this.w.b(1.0f, 1.0f, false);
        linearLayout.addView(this.w, rwe.t(-1, -2, 1, 24, 24, 24, 0));
        EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
        this.s = editTextBoldCursor3;
        editTextBoldCursor3.setTextSize(1, 18.0f);
        vsb.X(this.s, i42, null);
        vsb.D(this.s, xrb.H6, null);
        this.s.setBackground(null);
        this.s.setSingleLine(true);
        this.s.setInputType(lq7.M1);
        this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.s.setTypeface(Typeface.DEFAULT);
        EditTextBoldCursor editTextBoldCursor22 = this.s;
        int i62 = xrb.l6;
        vsb.v(editTextBoldCursor22, i62, null);
        this.s.setCursorWidth(1.5f);
        this.s.setContentDescription(xd6.M0(2131751073, null));
        int M2 = hl.M(16.0f);
        this.s.setPadding(M2, M2, M2, M2);
        this.w.addView(this.s, rwe.c(-2.0f, -1));
        this.w.e(this.s);
        this.s.setOnFocusChangeListener(new ts0(this, (byte) 20));
        this.s.setOnEditorActionListener(new j(this, (byte) 27));
        this.s.addTextChangedListener(new xj6(this, (byte) 21));
        TextView textView22 = new TextView(context);
        this.f = textView22;
        vsb.X(textView22, i52, null);
        this.f.setTextSize(1, 14.0f);
        this.f.setGravity((!xd6.a0 ? 5 : 3) | 48);
        this.f.setText(xd6.M0(2131742368, null));
        TextView m22 = tn8.m(linearLayout, this.f, rwe.t(-2, -2, (!xd6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
        this.h = m22;
        vsb.X(m22, i52, null);
        this.h.setTextSize(1, 12.0f);
        this.h.setGravity((!xd6.a0 ? 5 : 3) | 48);
        linearLayout.addView(this.h, rwe.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(1);
        linearLayout22.setGravity(80);
        linearLayout22.setClipChildren(false);
        linearLayout.addView(linearLayout22, rwe.l(1.0f, -1, 0));
        xpa xpaVar2 = new xpa(context);
        this.n = xpaVar2;
        xpaVar2.setTextSize(15);
        this.n.setGravity(19);
        this.n.setPadding(hl.M(32.0f), 0, hl.M(32.0f), 0);
        frameLayout.addView(this.n, rwe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: vac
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
                        twoStepVerificationActivity.v0();
                        break;
                    case 1:
                        twoStepVerificationActivity.b0();
                        break;
                    default:
                        twoStepVerificationActivity.x0();
                        break;
                }
            }
        });
        er9.c(this.n);
        TextView textView32 = new TextView(context);
        this.r = textView32;
        textView32.setTextSize(1, 15.0f);
        this.r.setGravity(19);
        this.r.setPadding(hl.M(32.0f), 0, hl.M(32.0f), 0);
        this.r.setText(xd6.M0(2131752544, null));
        vsb.X(this.r, xrb.q6, null);
        this.r.setVisibility(8);
        frameLayout.addView(this.r, rwe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: vac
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
                        twoStepVerificationActivity.v0();
                        break;
                    case 1:
                        twoStepVerificationActivity.b0();
                        break;
                    default:
                        twoStepVerificationActivity.x0();
                        break;
                }
            }
        });
        er9.c(this.r);
        br4 br4Var2 = new br4(this.resourceProvider, context, false);
        this.F = br4Var2;
        er9.c(br4Var2);
        final byte b32 = 2;
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: vac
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
                        twoStepVerificationActivity.v0();
                        break;
                    case 1:
                        twoStepVerificationActivity.b0();
                        break;
                    default:
                        twoStepVerificationActivity.x0();
                        break;
                }
            }
        });
        u6c u6cVar2 = new u6c(context);
        this.G = u6cVar2;
        u6cVar2.setTransformType(1);
        this.G.setProgress(0.0f);
        this.G.setColor(xrb.w0(null, xrb.O9, false));
        this.G.setDrawBackground(false);
        this.F.setContentDescription(xd6.M0(2131747973, null));
        this.F.addView(this.G, rwe.e(56, 56, 17));
        this.F.a(this.G);
        frameLayout.addView(this.F, br4.b());
        n34 n34Var2 = new n34(context, null);
        this.y = n34Var2;
        n34Var2.b();
        frameLayout.addView(this.y, rwe.c(-1.0f, -1));
        ra9 ra9Var3 = new ra9(context, null);
        this.b = ra9Var3;
        ra9Var3.setSections(true);
        this.b.setLayoutManager(new e76(1, false));
        this.b.setEmptyView(this.y);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, rwe.c(-1.0f, -1));
        ra9 ra9Var22 = this.b;
        yac yacVar2 = new yac(this, context);
        this.a = yacVar2;
        ra9Var22.setAdapter(yacVar2);
        this.b.setOnItemClickListener(new h79(this, (byte) 28));
        wac wacVar2 = new wac(context, null);
        this.Z = wacVar2;
        wacVar2.setSize(hl.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setProgressColor(xrb.w0(null, i62, false));
        this.actionBar.addView(this.Z, rwe.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        D0();
        if (this.K) {
        }
        this.actionBar.setTitle(null);
        zacVar = this.c0;
        TextView textView42 = this.d;
        if (zacVar == null) {
        }
        z = this.K;
        View view2 = this.fragmentView;
        if (z) {
        }
        return this.fragmentView;
    }

    public final TLRPC.TL_inputCheckPasswordSRP d0() {
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            return null;
        }
        return vv9.d(this.L, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == lq7.p0) {
            if (objArr != null && objArr.length > 0 && (obj = objArr[0]) != null) {
                this.L = (byte[]) obj;
            }
            r0(null, false, false);
            D0();
        }
    }

    public final /* synthetic */ void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            e0(password);
            lq7.f(this.currentAccount).k(lq7.q0, this.J);
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle l = ls2.l("afterSignup", true);
        ol6 ol6Var = new ol6();
        ol6Var.s0(l);
        presentFragment(ol6Var, true);
    }

    public final /* synthetic */ void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            e0(password);
            lq7.f(this.currentAccount).k(lq7.q0, this.J);
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.y, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.D6));
        arrayList.add(new xsb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.k6));
        arrayList.add(new xsb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.l6));
        return arrayList;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new qac(this, (byte) 6), 8);
            return;
        }
        s0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                A0(xd6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                A0(xd6.M0(R.string.AppName, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.J = null;
            this.L = new byte[0];
            lq7.f(this.currentAccount).k(lq7.r0, new Object[0]);
            lq7.f(this.currentAccount).k(lq7.q0, new Object[0]);
            finishFragment();
        }
    }

    public final /* synthetic */ void i0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.J.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new qac(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = d0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new qac(this, (byte) 4), 10);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d;
    }

    public final void j0(int i) {
        if (i == this.P || i == this.changePasswordRow) {
            nbc nbcVar = new nbc(this.currentAccount, 0, this.J);
            nbcVar.K.add(this);
            nbcVar.H0(this.L, this.M, this.N, false);
            presentFragment(nbcVar);
            return;
        }
        byte b = 3;
        if (i == this.R || i == this.S) {
            nbc nbcVar2 = new nbc(this.currentAccount, 3, this.J);
            nbcVar2.K.add(this);
            nbcVar2.H0(this.L, this.M, this.N, true);
            presentFragment(nbcVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131743587, null);
            if (this.J.has_secure_values) {
                StringBuilder l = b00.l(M0, "\n\n");
                l.append(xd6.M0(2131743588, null));
                M0 = l.toString();
            }
            String M02 = xd6.M0(2131743586, null);
            String M03 = xd6.M0(2131751392, null);
            id idVar = alertDialog$Builder.a;
            idVar.U = M0;
            idVar.S = M02;
            alertDialog$Builder.j(M03, new l35(this, b));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }

    public final void k0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.H = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            if (!a0(password, false)) {
                jj.u0(getParentActivity(), xd6.M0(2131743467, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.L;
                this.K = (bArr != null && bArr.length > 0) || !this.J.has_password;
            }
            e0(this.J);
            lq7.f(this.currentAccount).k(lq7.q0, this.J);
        }
        if (runnable != null) {
            runnable.run();
        }
        D0();
    }

    public final void l0(TLObject tLObject, TLRPC.TL_error tL_error) {
        s0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                A0(xd6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                A0(xd6.M0(R.string.AppName, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.J;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        xac xacVar = new xac(this, this.currentAccount, password);
        xacVar.K.add(this);
        xacVar.H0(this.L, this.M, this.N, false);
        presentFragment(xacVar);
    }

    public final void m0(byte[] bArr, boolean z) {
        if (this.c0 == null || !z) {
            s0();
        }
        if (!z) {
            jj.u0(getParentActivity(), xd6.M0(2131743467, null), true);
            return;
        }
        this.L = bArr;
        this.K = true;
        if (this.c0 != null) {
            hl.u1(this.s);
            this.c0.g(d0());
            return;
        }
        if (!TextUtils.isEmpty(this.J.email_unconfirmed_pattern)) {
            nbc nbcVar = new nbc(this.currentAccount, 5, this.J);
            nbcVar.H0(this.L, this.M, this.N, true);
            presentFragment(nbcVar, true);
            return;
        }
        hl.u1(this.s);
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        twoStepVerificationActivity.K = true;
        twoStepVerificationActivity.L = this.L;
        twoStepVerificationActivity.J = this.J;
        twoStepVerificationActivity.N = this.N;
        twoStepVerificationActivity.M = this.M;
        presentFragment(twoStepVerificationActivity, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n0(byte[] bArr, TLObject tLObject, byte[] bArr2) {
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
                hl.d3(new bu6((Object) this, z, (Object) bArr2, (byte) 26));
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
            if (!g48.R0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
                TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
                updatepasswordsettings.password = d0();
                TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
                updatepasswordsettings.new_settings = passwordinputsettings;
                passwordinputsettings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings3 = updatepasswordsettings.new_settings.new_secure_settings;
                tL_secureSecretSettings3.secure_secret = new byte[0];
                tL_secureSecretSettings3.secure_algo = new TLRPC.TL_securePasswordKdfAlgoUnknown();
                TL_account.passwordInputSettings passwordinputsettings2 = updatepasswordsettings.new_settings;
                passwordinputsettings2.new_secure_settings.secure_secret_id = 0L;
                passwordinputsettings2.flags |= 4;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new hf2(objArr == true ? 1 : 0));
                this.N = null;
                this.M = 0L;
            }
        } else {
            this.N = null;
            this.M = 0L;
        }
        z = true;
        hl.d3(new bu6((Object) this, z, (Object) bArr2, (byte) 26));
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            e0(password);
            lq7.f(this.currentAccount).k(lq7.q0, this.J);
            x0();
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
        s59 s59Var = this.c;
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                i = 0;
                s59Var.setVisibility(i);
            }
        }
        i = 8;
        s59Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        w0(null);
        D0();
        lq7.f(this.currentAccount).b(this, lq7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        hl.r(this.d0);
        lq7.f(this.currentAccount).n(this, lq7.p0);
        this.I = true;
        id idVar = this.x;
        if (idVar != null) {
            try {
                idVar.dismiss();
            } catch (Exception e) {
                ed4.g(e, true);
            }
            this.x = null;
        }
        hl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            n34 n34Var = this.y;
            if (n34Var != null) {
                n34Var.setProgressBarColor(xrb.w0(null, xrb.h6, false));
            }
            u6c u6cVar = this.G;
            if (u6cVar != null) {
                u6cVar.setColor(xrb.w0(null, xrb.O9, false));
            }
            wac wacVar = this.Z;
            if (wacVar != null) {
                wacVar.setProgressColor(xrb.w0(null, xrb.l6, false));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            if (this.X) {
                v0();
                this.X = false;
            } else if (this.O) {
                y0();
                this.O = false;
            }
        }
    }

    public final void p0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new qac(this, (byte) 5), 8);
            return;
        }
        s0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            u0(this.w, this.s, true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            A0(xd6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            A0(xd6.M0(R.string.AppName, null), xd6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? xd6.G(intValue, "Seconds", new Object[0]) : xd6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void q0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.J.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? vv9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        yq8 yq8Var = new yq8(this, bArr, c, (byte) 27);
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            yq8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = vv9.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, yq8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        yq8Var.run(null, tL_error2);
    }

    public final void r0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.H = true;
            yac yacVar = this.a;
            if (yacVar != null) {
                yacVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new i9b(this, z2, z, runnable), 10);
    }

    public final void s0() {
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<wac, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.Z, (Property<wac, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.Z, (Property<wac, Float>) View.SCALE_Y, 0.1f));
            animatorSet.setInterpolator(v43.f);
            animatorSet.start();
            return;
        }
        id idVar = this.x;
        if (idVar == null) {
            return;
        }
        try {
            idVar.dismiss();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        this.x = null;
    }

    public final void t0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.x != null) {
            return;
        }
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<wac, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<wac, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<wac, Float>) View.SCALE_Y, 1.0f));
            animatorSet.setInterpolator(v43.f);
            animatorSet.start();
            return;
        }
        id idVar = new id(3, null, getParentActivity());
        this.x = idVar;
        idVar.j0 = false;
        if (z) {
            idVar.q(300L);
        } else {
            idVar.show();
        }
    }

    public final void u0(nx7 nx7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        nx7Var.a(1.0f);
        hl.B3(5.0f, nx7Var, new rac(this, (byte) 1));
    }

    public final void v0() {
        TL_account.Password password = this.J;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            t0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new qac(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.J.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(xd6.M0(2131745837, null), new l35(this, (byte) 5));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                String M0 = xd6.M0(2131745812, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131745791, null);
                showDialog(idVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.J.pending_reset_date) {
                b0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(xd6.M0(2131745837, null), new l35(this, (byte) 4));
            alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
            String M02 = xd6.M0(2131745812, null);
            id idVar2 = alertDialog$Builder2.a;
            idVar2.S = M02;
            idVar2.U = xd6.M0(2131745785, null);
            showDialog(idVar2);
            TextView textView = (TextView) idVar2.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }

    public final void w0(Runnable runnable) {
        byte[] bArr;
        TL_account.Password password = this.J;
        if (password == null || password.current_algo == null || (bArr = this.L) == null || bArr.length <= 0) {
            r0(runnable, true, password != null);
        } else if (runnable != null) {
            runnable.run();
        }
    }

    public final void x0() {
        if (this.K) {
            return;
        }
        String obj = this.s.getText().toString();
        byte b = 0;
        if (obj.length() == 0) {
            u0(this.w, this.s, false);
            return;
        }
        byte[] h1 = hl.h1(obj);
        t0(false);
        Utilities.e.c(new sac(this, h1, b));
    }

    public final void y0() {
        t0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new qac(this, (byte) 0));
    }

    public final void z0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        this.J = password;
        this.L = bArr;
        this.N = bArr2;
        this.M = j;
        this.K = (bArr != null && bArr.length > 0) || !password.has_password;
    }
}
