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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements jr7 {
    public ScrollView E;
    public yr4 F;
    public z7c G;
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
    public final wbc W;
    public boolean X;
    public int Y;
    public bcc Z;
    public dcc a;
    public byte a0;
    public tb9 b;
    public String b0;
    public u69 c;
    public ecc c0;
    private int changePasswordRow;
    public TextView d;
    public final wbc d0;
    public TextView e;
    public TextView f;
    public TextView h;
    public dra n;
    public TextView r;
    public EditTextBoldCursor s;
    private int turnPasswordOffRow;
    public ry7 w;
    public hd x;
    public k44 y;

    public TwoStepVerificationActivity() {
        super(null);
        this.K = true;
        this.L = new byte[0];
        this.W = new wbc(this, (byte) 2);
        this.Y = -1;
        this.d0 = new wbc(this, (byte) 3);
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
        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        showDialog(hdVar);
    }

    public final void B0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ve6.M0(2131742498, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(ve6.M0(2131743580, null), null);
        alertDialog$Builder.g(ve6.M0(2131750546, null), new j45(this, (byte) 1));
        aub.X((TextView) alertDialog$Builder.o().c(-2), ctb.q7, null);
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
        wbc wbcVar = this.d0;
        if (i != 0) {
            int currentTime = getConnectionsManager().getCurrentTime();
            int i2 = this.J.pending_reset_date;
            if (currentTime <= i2) {
                int max = Math.max(1, i2 - getConnectionsManager().getCurrentTime());
                this.h.setText(ve6.a0("RestorePasswordResetIn", null, 2131745788, max > 86400 ? ve6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? ve6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                aub.X(this.h, ctb.D6, null);
                if (this.n.getVisibility() != 8) {
                    this.n.setVisibility(8);
                }
                if (this.h.getVisibility() != 0) {
                    this.h.setVisibility(0);
                }
                this.r.setVisibility(0);
                gl.r(wbcVar);
                gl.e3(wbcVar, 1000L);
                if (this.J == null && this.n != null && this.h.getVisibility() == 0) {
                    return;
                }
                gl.r(wbcVar);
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
        dra draVar = this.n;
        if (i3 == 0) {
            draVar.l(ve6.M0(2131750543, null), false);
            this.r.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            draVar.l(ve6.M0(2131745812, null), false);
            this.r.setVisibility(0);
            this.n.setVisibility(0);
        }
        aub.W(this.n, ctb.q6, null);
        gl.r(wbcVar);
        if (this.J == null) {
        }
        gl.r(wbcVar);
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
                tb9 tb9Var = this.b;
                if (tb9Var != null) {
                    tb9Var.setVisibility(0);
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
                int i = ctb.a7;
                aub.h(i, null, view);
                this.fragmentView.setTag(Integer.valueOf(i));
                return;
            }
            tb9 tb9Var2 = this.b;
            if (tb9Var2 != null) {
                tb9Var2.setEmptyView(null);
                this.b.setVisibility(4);
                this.E.setVisibility(0);
                this.y.setVisibility(4);
            }
            if (this.s != null) {
                this.F.e(true, false);
                this.s.setVisibility(0);
                View view2 = this.fragmentView;
                int i2 = ctb.d6;
                aub.h(i2, null, view2);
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
                gl.e3(new wbc(this, b), 200L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.p7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ve6.M0(2131752548, null), new j45(this, (byte) 2));
        alertDialog$Builder.g(ve6.M0(2131752549, null), null);
        String M0 = ve6.M0(2131752544, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131752550, null);
        showDialog(hdVar);
    }

    public final void c0() {
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        byte[] bArr = this.L;
        if (bArr == null || bArr.length == 0) {
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
        }
        updatepasswordsettings.new_settings = new TL_account.passwordInputSettings();
        bgc.h(this.currentAccount).t();
        this.N = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        t0(false);
        Utilities.e.c(new xbc(this, updatepasswordsettings, (byte) 2));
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
        ecc eccVar;
        boolean z;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 0;
        this.actionBar.setAllowOverlayTitle(false);
        final byte b2 = 1;
        if (!this.K || this.c0 != null) {
            aub.h(ctb.d6, null, this.actionBar);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i2 = ctb.G6;
            aub.l(aVar, 5, i2, null);
            aub.l(this.actionBar, 1, i2, null);
            aub.l(this.actionBar, 3, ctb.u8, null);
            this.actionBar.setCastShadows(false);
        }
        this.actionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 23));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i3 = ctb.d6;
        aub.h(i3, null, frameLayout);
        ScrollView scrollView = new ScrollView(context);
        this.E = scrollView;
        scrollView.setFillViewport(true);
        frameLayout.addView(this.E, uxe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        this.E.addView(linearLayout, uxe.x(-1, -2, 51));
        u69 u69Var = new u69(context);
        this.c = u69Var;
        u69Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.c.d();
        u69 u69Var2 = this.c;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                u69Var2.setVisibility(i);
                linearLayout.addView(this.c, uxe.r(100, 100, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                int i4 = ctb.G6;
                aub.X(textView, i4, null);
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                this.d.setTypeface(gl.o());
                TextView m = yo8.m(linearLayout, this.d, uxe.t(-2, -2, 1, 24, 8, 24, 0), context);
                this.e = m;
                int i5 = ctb.D6;
                aub.X(m, i5, null);
                this.e.setTextSize(1, 15.0f);
                this.e.setGravity(1);
                this.e.setVisibility(8);
                linearLayout.addView(this.e, uxe.t(-2, -2, 1, 42, 8, 42, 0));
                ry7 ry7Var = new ry7(context, null);
                this.w = ry7Var;
                ry7Var.setText(ve6.M0(2131751073, null));
                this.w.b(1.0f, 1.0f, false);
                linearLayout.addView(this.w, uxe.t(-1, -2, 1, 24, 24, 24, 0));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.s = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                aub.X(this.s, i4, null);
                aub.D(this.s, ctb.H6, null);
                this.s.setBackground(null);
                this.s.setSingleLine(true);
                this.s.setInputType(nr7.M1);
                this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.s.setTypeface(Typeface.DEFAULT);
                EditTextBoldCursor editTextBoldCursor2 = this.s;
                int i6 = ctb.l6;
                aub.v(editTextBoldCursor2, i6, null);
                this.s.setCursorWidth(1.5f);
                this.s.setContentDescription(ve6.M0(2131751073, null));
                int M = gl.M(16.0f);
                this.s.setPadding(M, M, M, M);
                this.w.addView(this.s, uxe.c(-2.0f, -1));
                this.w.e(this.s);
                this.s.setOnFocusChangeListener(new ft0(this, (byte) 20));
                this.s.setOnEditorActionListener(new j(this, (byte) 27));
                this.s.addTextChangedListener(new vk6(this, (byte) 21));
                TextView textView2 = new TextView(context);
                this.f = textView2;
                aub.X(textView2, i5, null);
                this.f.setTextSize(1, 14.0f);
                this.f.setGravity((!ve6.a0 ? 5 : 3) | 48);
                this.f.setText(ve6.M0(2131742368, null));
                TextView m2 = yo8.m(linearLayout, this.f, uxe.t(-2, -2, (!ve6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
                this.h = m2;
                aub.X(m2, i5, null);
                this.h.setTextSize(1, 12.0f);
                this.h.setGravity((!ve6.a0 ? 5 : 3) | 48);
                linearLayout.addView(this.h, uxe.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(80);
                linearLayout2.setClipChildren(false);
                linearLayout.addView(linearLayout2, uxe.l(1.0f, -1, 0));
                dra draVar = new dra(context);
                this.n = draVar;
                draVar.setTextSize(15);
                this.n.setGravity(19);
                this.n.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                frameLayout.addView(this.n, uxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.n.setOnClickListener(new View.OnClickListener(this) { // from class: acc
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
                gs9.b(this.n);
                TextView textView3 = new TextView(context);
                this.r = textView3;
                textView3.setTextSize(1, 15.0f);
                this.r.setGravity(19);
                this.r.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
                this.r.setText(ve6.M0(2131752544, null));
                aub.X(this.r, ctb.q6, null);
                this.r.setVisibility(8);
                frameLayout.addView(this.r, uxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.r.setOnClickListener(new View.OnClickListener(this) { // from class: acc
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
                gs9.b(this.r);
                yr4 yr4Var = new yr4(this.resourceProvider, context, false);
                this.F = yr4Var;
                gs9.b(yr4Var);
                final byte b3 = 2;
                this.F.setOnClickListener(new View.OnClickListener(this) { // from class: acc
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
                z7c z7cVar = new z7c(context);
                this.G = z7cVar;
                z7cVar.setTransformType(1);
                this.G.setProgress(0.0f);
                this.G.setColor(ctb.w0(null, ctb.O9, false));
                this.G.setDrawBackground(false);
                this.F.setContentDescription(ve6.M0(2131747973, null));
                this.F.addView(this.G, uxe.e(56, 56, 17));
                this.F.a(this.G);
                frameLayout.addView(this.F, yr4.b());
                k44 k44Var = new k44(context, null);
                this.y = k44Var;
                k44Var.b();
                frameLayout.addView(this.y, uxe.c(-1.0f, -1));
                tb9 tb9Var = new tb9(context, null);
                this.b = tb9Var;
                tb9Var.setSections(true);
                this.b.setLayoutManager(new b86(1, false));
                this.b.setEmptyView(this.y);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout.addView(this.b, uxe.c(-1.0f, -1));
                tb9 tb9Var2 = this.b;
                dcc dccVar = new dcc(this, context);
                this.a = dccVar;
                tb9Var2.setAdapter(dccVar);
                this.b.setOnItemClickListener(new k89(this, (byte) 28));
                bcc bccVar = new bcc(context, null);
                this.Z = bccVar;
                bccVar.setSize(gl.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.Z.setProgressColor(ctb.w0(null, i6, false));
                this.actionBar.addView(this.Z, uxe.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
                D0();
                if (this.K || this.c0 != null) {
                    this.actionBar.setTitle(null);
                } else {
                    this.actionBar.setTitle(ve6.M0(2131743578, null));
                }
                eccVar = this.c0;
                TextView textView4 = this.d;
                if (eccVar == null) {
                    textView4.setText(ve6.M0(2131742355, null));
                    byte b4 = this.a0;
                    if (b4 == 1) {
                        this.e.setText(ve6.M0(2131746932, null));
                    } else {
                        TextView textView5 = this.e;
                        if (b4 == 2) {
                            mm9.q(null, null, 2131746935, new Object[]{this.b0}, textView5);
                        } else if (b4 == 3) {
                            mm9.q(null, null, 2131746934, new Object[]{this.b0}, textView5);
                        } else {
                            textView5.setText(ve6.M0(2131746933, null));
                        }
                    }
                    this.e.setVisibility(0);
                } else {
                    textView4.setText(ve6.M0(2131742355, null));
                    this.e.setVisibility(0);
                    this.e.setText(ve6.M0(2131748470, null));
                }
                z = this.K;
                View view = this.fragmentView;
                if (z) {
                    aub.h(i3, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i3));
                } else {
                    int i7 = ctb.a7;
                    aub.h(i7, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i7));
                }
                return this.fragmentView;
            }
        }
        i = 8;
        u69Var2.setVisibility(i);
        linearLayout.addView(this.c, uxe.r(100, 100, 1));
        TextView textView6 = new TextView(context);
        this.d = textView6;
        int i42 = ctb.G6;
        aub.X(textView6, i42, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setGravity(1);
        this.d.setTypeface(gl.o());
        TextView m3 = yo8.m(linearLayout, this.d, uxe.t(-2, -2, 1, 24, 8, 24, 0), context);
        this.e = m3;
        int i52 = ctb.D6;
        aub.X(m3, i52, null);
        this.e.setTextSize(1, 15.0f);
        this.e.setGravity(1);
        this.e.setVisibility(8);
        linearLayout.addView(this.e, uxe.t(-2, -2, 1, 42, 8, 42, 0));
        ry7 ry7Var2 = new ry7(context, null);
        this.w = ry7Var2;
        ry7Var2.setText(ve6.M0(2131751073, null));
        this.w.b(1.0f, 1.0f, false);
        linearLayout.addView(this.w, uxe.t(-1, -2, 1, 24, 24, 24, 0));
        EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
        this.s = editTextBoldCursor3;
        editTextBoldCursor3.setTextSize(1, 18.0f);
        aub.X(this.s, i42, null);
        aub.D(this.s, ctb.H6, null);
        this.s.setBackground(null);
        this.s.setSingleLine(true);
        this.s.setInputType(nr7.M1);
        this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.s.setTypeface(Typeface.DEFAULT);
        EditTextBoldCursor editTextBoldCursor22 = this.s;
        int i62 = ctb.l6;
        aub.v(editTextBoldCursor22, i62, null);
        this.s.setCursorWidth(1.5f);
        this.s.setContentDescription(ve6.M0(2131751073, null));
        int M2 = gl.M(16.0f);
        this.s.setPadding(M2, M2, M2, M2);
        this.w.addView(this.s, uxe.c(-2.0f, -1));
        this.w.e(this.s);
        this.s.setOnFocusChangeListener(new ft0(this, (byte) 20));
        this.s.setOnEditorActionListener(new j(this, (byte) 27));
        this.s.addTextChangedListener(new vk6(this, (byte) 21));
        TextView textView22 = new TextView(context);
        this.f = textView22;
        aub.X(textView22, i52, null);
        this.f.setTextSize(1, 14.0f);
        this.f.setGravity((!ve6.a0 ? 5 : 3) | 48);
        this.f.setText(ve6.M0(2131742368, null));
        TextView m22 = yo8.m(linearLayout, this.f, uxe.t(-2, -2, (!ve6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
        this.h = m22;
        aub.X(m22, i52, null);
        this.h.setTextSize(1, 12.0f);
        this.h.setGravity((!ve6.a0 ? 5 : 3) | 48);
        linearLayout.addView(this.h, uxe.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(1);
        linearLayout22.setGravity(80);
        linearLayout22.setClipChildren(false);
        linearLayout.addView(linearLayout22, uxe.l(1.0f, -1, 0));
        dra draVar2 = new dra(context);
        this.n = draVar2;
        draVar2.setTextSize(15);
        this.n.setGravity(19);
        this.n.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        frameLayout.addView(this.n, uxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: acc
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
        gs9.b(this.n);
        TextView textView32 = new TextView(context);
        this.r = textView32;
        textView32.setTextSize(1, 15.0f);
        this.r.setGravity(19);
        this.r.setPadding(gl.M(32.0f), 0, gl.M(32.0f), 0);
        this.r.setText(ve6.M0(2131752544, null));
        aub.X(this.r, ctb.q6, null);
        this.r.setVisibility(8);
        frameLayout.addView(this.r, uxe.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: acc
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
        gs9.b(this.r);
        yr4 yr4Var2 = new yr4(this.resourceProvider, context, false);
        this.F = yr4Var2;
        gs9.b(yr4Var2);
        final byte b32 = 2;
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: acc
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
        z7c z7cVar2 = new z7c(context);
        this.G = z7cVar2;
        z7cVar2.setTransformType(1);
        this.G.setProgress(0.0f);
        this.G.setColor(ctb.w0(null, ctb.O9, false));
        this.G.setDrawBackground(false);
        this.F.setContentDescription(ve6.M0(2131747973, null));
        this.F.addView(this.G, uxe.e(56, 56, 17));
        this.F.a(this.G);
        frameLayout.addView(this.F, yr4.b());
        k44 k44Var2 = new k44(context, null);
        this.y = k44Var2;
        k44Var2.b();
        frameLayout.addView(this.y, uxe.c(-1.0f, -1));
        tb9 tb9Var3 = new tb9(context, null);
        this.b = tb9Var3;
        tb9Var3.setSections(true);
        this.b.setLayoutManager(new b86(1, false));
        this.b.setEmptyView(this.y);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, uxe.c(-1.0f, -1));
        tb9 tb9Var22 = this.b;
        dcc dccVar2 = new dcc(this, context);
        this.a = dccVar2;
        tb9Var22.setAdapter(dccVar2);
        this.b.setOnItemClickListener(new k89(this, (byte) 28));
        bcc bccVar2 = new bcc(context, null);
        this.Z = bccVar2;
        bccVar2.setSize(gl.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setProgressColor(ctb.w0(null, i62, false));
        this.actionBar.addView(this.Z, uxe.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        D0();
        if (this.K) {
        }
        this.actionBar.setTitle(null);
        eccVar = this.c0;
        TextView textView42 = this.d;
        if (eccVar == null) {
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
        return xw9.d(this.L, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == nr7.p0) {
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
            nr7.f(this.currentAccount).k(nr7.q0, this.J);
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle l = et2.l("afterSignup", true);
        mm6 mm6Var = new mm6();
        mm6Var.s0(l);
        presentFragment(mm6Var, true);
    }

    public final /* synthetic */ void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            e0(password);
            nr7.f(this.currentAccount).k(nr7.q0, this.J);
            c0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.y, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.D6));
        arrayList.add(new cub(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
        arrayList.add(new cub(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
        return arrayList;
    }

    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new vbc(this, (byte) 6), 8);
            return;
        }
        s0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                A0(ve6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                A0(ve6.M0(R.string.AppName, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.J = null;
            this.L = new byte[0];
            nr7.f(this.currentAccount).k(nr7.r0, new Object[0]);
            nr7.f(this.currentAccount).k(nr7.q0, new Object[0]);
            finishFragment();
        }
    }

    public final /* synthetic */ void i0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.J.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new vbc(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = d0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new vbc(this, (byte) 4), 10);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d;
    }

    public final void j0(int i) {
        if (i == this.P || i == this.changePasswordRow) {
            scc sccVar = new scc(this.currentAccount, 0, this.J);
            sccVar.K.add(this);
            sccVar.H0(this.L, this.M, this.N, false);
            presentFragment(sccVar);
            return;
        }
        byte b = 3;
        if (i == this.R || i == this.S) {
            scc sccVar2 = new scc(this.currentAccount, 3, this.J);
            sccVar2.K.add(this);
            sccVar2.H0(this.L, this.M, this.N, true);
            presentFragment(sccVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ve6.M0(2131743587, null);
            if (this.J.has_secure_values) {
                StringBuilder l = m00.l(M0, "\n\n");
                l.append(ve6.M0(2131743588, null));
                M0 = l.toString();
            }
            String M02 = ve6.M0(2131743586, null);
            String M03 = ve6.M0(2131751392, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.U = M0;
            hdVar.S = M02;
            alertDialog$Builder.j(M03, new j45(this, b));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, null);
            }
        }
    }

    public final void k0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.H = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            if (!a0(password, false)) {
                ij.u0(getParentActivity(), ve6.M0(2131743467, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.L;
                this.K = (bArr != null && bArr.length > 0) || !this.J.has_password;
            }
            e0(this.J);
            nr7.f(this.currentAccount).k(nr7.q0, this.J);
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
                A0(ve6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                A0(ve6.M0(R.string.AppName, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.J;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        ccc cccVar = new ccc(this, this.currentAccount, password);
        cccVar.K.add(this);
        cccVar.H0(this.L, this.M, this.N, false);
        presentFragment(cccVar);
    }

    public final void m0(byte[] bArr, boolean z) {
        if (this.c0 == null || !z) {
            s0();
        }
        if (!z) {
            ij.u0(getParentActivity(), ve6.M0(2131743467, null), true);
            return;
        }
        this.L = bArr;
        this.K = true;
        if (this.c0 != null) {
            gl.u1(this.s);
            this.c0.g(d0());
            return;
        }
        if (!TextUtils.isEmpty(this.J.email_unconfirmed_pattern)) {
            scc sccVar = new scc(this.currentAccount, 5, this.J);
            sccVar.H0(this.L, this.M, this.N, true);
            presentFragment(sccVar, true);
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
                gl.d3(new zu6((Object) this, z, (Object) bArr2, (byte) 26));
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
            if (!j58.R0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new ag2(objArr == true ? 1 : 0));
                this.N = null;
                this.M = 0L;
            }
        } else {
            this.N = null;
            this.M = 0L;
        }
        z = true;
        gl.d3(new zu6((Object) this, z, (Object) bArr2, (byte) 26));
    }

    public final /* synthetic */ void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            e0(password);
            nr7.f(this.currentAccount).k(nr7.q0, this.J);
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
        u69 u69Var = this.c;
        if (!gl.N1()) {
            Point point = gl.q;
            if (point.x <= point.y || gl.P1()) {
                i = 0;
                u69Var.setVisibility(i);
            }
        }
        i = 8;
        u69Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        w0(null);
        D0();
        nr7.f(this.currentAccount).b(this, nr7.p0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl.r(this.d0);
        nr7.f(this.currentAccount).n(this, nr7.p0);
        this.I = true;
        hd hdVar = this.x;
        if (hdVar != null) {
            try {
                hdVar.dismiss();
            } catch (Exception e) {
                ae4.g(e, true);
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
            k44 k44Var = this.y;
            if (k44Var != null) {
                k44Var.setProgressBarColor(ctb.w0(null, ctb.h6, false));
            }
            z7c z7cVar = this.G;
            if (z7cVar != null) {
                z7cVar.setColor(ctb.w0(null, ctb.O9, false));
            }
            bcc bccVar = this.Z;
            if (bccVar != null) {
                bccVar.setProgressColor(ctb.w0(null, ctb.l6, false));
            }
        } catch (Exception e) {
            ae4.g(e, true);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new vbc(this, (byte) 5), 8);
            return;
        }
        s0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            u0(this.w, this.s, true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            A0(ve6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            A0(ve6.M0(R.string.AppName, null), ve6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? ve6.G(intValue, "Seconds", new Object[0]) : ve6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void q0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.J.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? xw9.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        cs8 cs8Var = new cs8(this, bArr, c, (byte) 27);
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            cs8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = xw9.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, cs8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        cs8Var.run(null, tL_error2);
    }

    public final void r0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.H = true;
            dcc dccVar = this.a;
            if (dccVar != null) {
                dccVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new mab(this, z2, z, runnable), 10);
    }

    public final void s0() {
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<bcc, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.Z, (Property<bcc, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.Z, (Property<bcc, Float>) View.SCALE_Y, 0.1f));
            animatorSet.setInterpolator(q53.f);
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
            ae4.g(e, true);
        }
        this.x = null;
    }

    public final void t0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.x != null) {
            return;
        }
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<bcc, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<bcc, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<bcc, Float>) View.SCALE_Y, 1.0f));
            animatorSet.setInterpolator(q53.f);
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

    public final void u0(ry7 ry7Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        ry7Var.a(1.0f);
        gl.B3(5.0f, ry7Var, new wbc(this, (byte) 1));
    }

    public final void v0() {
        TL_account.Password password = this.J;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            t0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new vbc(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.J.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(ve6.M0(2131745837, null), new j45(this, (byte) 5));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                String M0 = ve6.M0(2131745812, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.M0(2131745791, null);
                showDialog(hdVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.J.pending_reset_date) {
                b0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(ve6.M0(2131745837, null), new j45(this, (byte) 4));
            alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
            String M02 = ve6.M0(2131745812, null);
            hd hdVar2 = alertDialog$Builder2.a;
            hdVar2.S = M02;
            hdVar2.U = ve6.M0(2131745785, null);
            showDialog(hdVar2);
            TextView textView = (TextView) hdVar2.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, null);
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
        byte[] h1 = gl.h1(obj);
        t0(false);
        Utilities.e.c(new xbc(this, h1, b));
    }

    public final void y0() {
        t0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new vbc(this, (byte) 0));
    }

    public final void z0(TL_account.Password password, byte[] bArr, long j, byte[] bArr2) {
        this.J = password;
        this.L = bArr;
        this.N = bArr2;
        this.M = j;
        this.K = (bArr != null && bArr.length > 0) || !password.has_password;
    }
}
