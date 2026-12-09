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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class TwoStepVerificationActivity extends org.telegram.ui.ActionBar.e implements zu7 {
    public ScrollView E;
    public it4 F;
    public ibc G;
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
    public final kfc W;
    public boolean X;
    public int Y;
    public ofc Z;
    public qfc a;
    public byte a0;
    public hf9 b;
    public String b0;
    public la9 c;
    public rfc c0;
    private int changePasswordRow;
    public TextView d;
    public final kfc d0;
    public TextView e;
    public TextView f;
    public TextView h;
    public qua n;
    public TextView r;
    public EditTextBoldCursor s;
    private int turnPasswordOffRow;
    public c28 w;
    public de x;
    public n54 y;

    public TwoStepVerificationActivity() {
        super(null);
        this.K = true;
        this.L = new byte[0];
        this.W = new kfc(this, (byte) 2);
        this.Y = -1;
        this.d0 = new kfc(this, (byte) 3);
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
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void C0() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131742439, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.G(this.Y, "ForceSetPasswordAlertMessageShort", new Object[0]);
        alertDialog$Builder.j(kh6.M0(2131743521, null), null);
        alertDialog$Builder.g(kh6.M0(2131750547, null), new w65(this, (byte) 1));
        lxb.X((TextView) alertDialog$Builder.o().d(-2), nwb.q7, null);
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
        kfc kfcVar = this.d0;
        if (i != 0) {
            int currentTime = getConnectionsManager().getCurrentTime();
            int i2 = this.J.pending_reset_date;
            if (currentTime <= i2) {
                int max = Math.max(1, i2 - getConnectionsManager().getCurrentTime());
                this.h.setText(kh6.a0("RestorePasswordResetIn", null, 2131745732, max > 86400 ? kh6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? kh6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                lxb.X(this.h, nwb.D6, null);
                if (this.n.getVisibility() != 8) {
                    this.n.setVisibility(8);
                }
                if (this.h.getVisibility() != 0) {
                    this.h.setVisibility(0);
                }
                this.r.setVisibility(0);
                bm.r(kfcVar);
                bm.g3(kfcVar, 1000L);
                if (this.J == null && this.n != null && this.h.getVisibility() == 0) {
                    return;
                }
                bm.r(kfcVar);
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
        qua quaVar = this.n;
        if (i3 == 0) {
            quaVar.l(kh6.M0(2131750544, null), false);
            this.r.setVisibility(8);
            this.n.setVisibility(0);
        } else {
            quaVar.l(kh6.M0(2131745756, null), false);
            this.r.setVisibility(0);
            this.n.setVisibility(0);
        }
        lxb.W(this.n, nwb.q6, null);
        bm.r(kfcVar);
        if (this.J == null) {
        }
        bm.r(kfcVar);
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
                hf9 hf9Var = this.b;
                if (hf9Var != null) {
                    hf9Var.setVisibility(0);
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
                int i = nwb.a7;
                lxb.h(i, null, view);
                this.fragmentView.setTag(Integer.valueOf(i));
                return;
            }
            hf9 hf9Var2 = this.b;
            if (hf9Var2 != null) {
                hf9Var2.setEmptyView(null);
                this.b.setVisibility(4);
                this.E.setVisibility(0);
                this.y.setVisibility(4);
            }
            if (this.s != null) {
                this.F.e(true, false);
                this.s.setVisibility(0);
                View view2 = this.fragmentView;
                int i2 = nwb.d6;
                lxb.h(i2, null, view2);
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
                bm.g3(new kfc(this, b), 200L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.p7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(kh6.M0(2131752549, null), new w65(this, (byte) 2));
        alertDialog$Builder.g(kh6.M0(2131752550, null), null);
        String M0 = kh6.M0(2131752545, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131752551, null);
        showDialog(deVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fa  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        rfc rfcVar;
        boolean z;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        final byte b = 0;
        this.actionBar.setAllowOverlayTitle(false);
        final byte b2 = 1;
        if (!this.K || this.c0 != null) {
            lxb.h(nwb.d6, null, this.actionBar);
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i2 = nwb.G6;
            lxb.l(aVar, 5, i2, null);
            lxb.l(this.actionBar, 1, i2, null);
            lxb.l(this.actionBar, 3, nwb.u8, null);
            this.actionBar.setCastShadows(false);
        }
        byte b3 = 23;
        this.actionBar.setActionBarMenuOnItemClick(new vv8(this, b3));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        int i3 = nwb.d6;
        lxb.h(i3, null, frameLayout);
        ScrollView scrollView = new ScrollView(context);
        this.E = scrollView;
        scrollView.setFillViewport(true);
        frameLayout.addView(this.E, k1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        this.E.addView(linearLayout, k1f.x(-1, -2, 51));
        la9 la9Var = new la9(context);
        this.c = la9Var;
        la9Var.f(R.raw.tsv_setup_intro, 100, 100, null);
        this.c.d();
        la9 la9Var2 = this.c;
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                la9Var2.setVisibility(i);
                linearLayout.addView(this.c, k1f.r(100, 100, 1));
                TextView textView = new TextView(context);
                this.d = textView;
                int i4 = nwb.G6;
                lxb.X(textView, i4, null);
                this.d.setTextSize(1, 18.0f);
                this.d.setGravity(1);
                this.d.setTypeface(bm.o());
                TextView m = js8.m(linearLayout, this.d, k1f.t(-2, -2, 1, 24, 8, 24, 0), context);
                this.e = m;
                int i5 = nwb.D6;
                lxb.X(m, i5, null);
                this.e.setTextSize(1, 15.0f);
                this.e.setGravity(1);
                this.e.setVisibility(8);
                linearLayout.addView(this.e, k1f.t(-2, -2, 1, 42, 8, 42, 0));
                c28 c28Var = new c28(context, null);
                this.w = c28Var;
                c28Var.setText(kh6.M0(2131751074, null));
                this.w.b(1.0f, 1.0f, false);
                linearLayout.addView(this.w, k1f.t(-1, -2, 1, 24, 24, 24, 0));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                this.s = editTextBoldCursor;
                editTextBoldCursor.setTextSize(1, 18.0f);
                lxb.X(this.s, i4, null);
                lxb.D(this.s, nwb.H6, null);
                this.s.setBackground(null);
                this.s.setSingleLine(true);
                this.s.setInputType(dv7.M1);
                this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
                this.s.setTypeface(Typeface.DEFAULT);
                EditTextBoldCursor editTextBoldCursor2 = this.s;
                int i6 = nwb.l6;
                lxb.v(editTextBoldCursor2, i6, null);
                this.s.setCursorWidth(1.5f);
                this.s.setContentDescription(kh6.M0(2131751074, null));
                int M = bm.M(16.0f);
                this.s.setPadding(M, M, M, M);
                this.w.addView(this.s, k1f.c(-2.0f, -1));
                this.w.e(this.s);
                this.s.setOnFocusChangeListener(new cu0(this, (byte) 20));
                this.s.setOnEditorActionListener(new t6(this, (byte) 27));
                this.s.addTextChangedListener(new sl6(this, b3));
                TextView textView2 = new TextView(context);
                this.f = textView2;
                lxb.X(textView2, i5, null);
                this.f.setTextSize(1, 14.0f);
                this.f.setGravity((!kh6.a0 ? 5 : 3) | 48);
                this.f.setText(kh6.M0(2131742309, null));
                TextView m2 = js8.m(linearLayout, this.f, k1f.t(-2, -2, (!kh6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
                this.h = m2;
                lxb.X(m2, i5, null);
                this.h.setTextSize(1, 12.0f);
                this.h.setGravity((!kh6.a0 ? 5 : 3) | 48);
                linearLayout.addView(this.h, k1f.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(80);
                linearLayout2.setClipChildren(false);
                linearLayout.addView(linearLayout2, k1f.l(1.0f, -1, 0));
                qua quaVar = new qua(context);
                this.n = quaVar;
                quaVar.setTextSize(15);
                this.n.setGravity(19);
                this.n.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
                frameLayout.addView(this.n, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.n.setOnClickListener(new View.OnClickListener(this) { // from class: nfc
                    public final /* synthetic */ TwoStepVerificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b;
                        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                        switch (b4) {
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
                kv9.d(this.n);
                TextView textView3 = new TextView(context);
                this.r = textView3;
                textView3.setTextSize(1, 15.0f);
                this.r.setGravity(19);
                this.r.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
                this.r.setText(kh6.M0(2131752545, null));
                lxb.X(this.r, nwb.q6, null);
                this.r.setVisibility(8);
                frameLayout.addView(this.r, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
                this.r.setOnClickListener(new View.OnClickListener(this) { // from class: nfc
                    public final /* synthetic */ TwoStepVerificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b2;
                        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                        switch (b4) {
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
                kv9.d(this.r);
                it4 it4Var = new it4(this.resourceProvider, context, false);
                this.F = it4Var;
                kv9.d(it4Var);
                final byte b4 = 2;
                this.F.setOnClickListener(new View.OnClickListener(this) { // from class: nfc
                    public final /* synthetic */ TwoStepVerificationActivity b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b42 = b4;
                        TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                        switch (b42) {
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
                ibc ibcVar = new ibc(context);
                this.G = ibcVar;
                ibcVar.setTransformType(1);
                this.G.setProgress(0.0f);
                this.G.setColor(nwb.x0(null, nwb.O9, false));
                this.G.setDrawBackground(false);
                this.F.setContentDescription(kh6.M0(2131747920, null));
                this.F.addView(this.G, k1f.e(56, 56, 17));
                this.F.a(this.G);
                frameLayout.addView(this.F, it4.b());
                n54 n54Var = new n54(context, null);
                this.y = n54Var;
                n54Var.b();
                frameLayout.addView(this.y, k1f.c(-1.0f, -1));
                hf9 hf9Var = new hf9(context, null);
                this.b = hf9Var;
                hf9Var.setSections(true);
                this.b.setLayoutManager(new ra6(1, false));
                this.b.setEmptyView(this.y);
                this.b.setVerticalScrollBarEnabled(false);
                frameLayout.addView(this.b, k1f.c(-1.0f, -1));
                hf9 hf9Var2 = this.b;
                qfc qfcVar = new qfc(this, context);
                this.a = qfcVar;
                hf9Var2.setAdapter(qfcVar);
                this.b.setOnItemClickListener(new lb9(this, (byte) 29));
                ofc ofcVar = new ofc(context, null);
                this.Z = ofcVar;
                ofcVar.setSize(bm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.Z.setProgressColor(nwb.x0(null, i6, false));
                this.actionBar.addView(this.Z, k1f.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
                E0();
                if (this.K || this.c0 != null) {
                    this.actionBar.setTitle(null);
                } else {
                    this.actionBar.setTitle(kh6.M0(2131743519, null));
                }
                rfcVar = this.c0;
                TextView textView4 = this.d;
                if (rfcVar == null) {
                    textView4.setText(kh6.M0(2131742296, null));
                    byte b5 = this.a0;
                    if (b5 == 1) {
                        this.e.setText(kh6.M0(2131746879, null));
                    } else {
                        TextView textView5 = this.e;
                        if (b5 == 2) {
                            op9.r(null, null, 2131746882, new Object[]{this.b0}, textView5);
                        } else if (b5 == 3) {
                            op9.r(null, null, 2131746881, new Object[]{this.b0}, textView5);
                        } else {
                            textView5.setText(kh6.M0(2131746880, null));
                        }
                    }
                    this.e.setVisibility(0);
                } else {
                    textView4.setText(kh6.M0(2131742296, null));
                    this.e.setVisibility(0);
                    this.e.setText(kh6.M0(2131748459, null));
                }
                z = this.K;
                View view = this.fragmentView;
                if (z) {
                    lxb.h(i3, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i3));
                } else {
                    int i7 = nwb.a7;
                    lxb.h(i7, null, view);
                    this.fragmentView.setTag(Integer.valueOf(i7));
                }
                return this.fragmentView;
            }
        }
        i = 8;
        la9Var2.setVisibility(i);
        linearLayout.addView(this.c, k1f.r(100, 100, 1));
        TextView textView6 = new TextView(context);
        this.d = textView6;
        int i42 = nwb.G6;
        lxb.X(textView6, i42, null);
        this.d.setTextSize(1, 18.0f);
        this.d.setGravity(1);
        this.d.setTypeface(bm.o());
        TextView m3 = js8.m(linearLayout, this.d, k1f.t(-2, -2, 1, 24, 8, 24, 0), context);
        this.e = m3;
        int i52 = nwb.D6;
        lxb.X(m3, i52, null);
        this.e.setTextSize(1, 15.0f);
        this.e.setGravity(1);
        this.e.setVisibility(8);
        linearLayout.addView(this.e, k1f.t(-2, -2, 1, 42, 8, 42, 0));
        c28 c28Var2 = new c28(context, null);
        this.w = c28Var2;
        c28Var2.setText(kh6.M0(2131751074, null));
        this.w.b(1.0f, 1.0f, false);
        linearLayout.addView(this.w, k1f.t(-1, -2, 1, 24, 24, 24, 0));
        EditTextBoldCursor editTextBoldCursor3 = new EditTextBoldCursor(context);
        this.s = editTextBoldCursor3;
        editTextBoldCursor3.setTextSize(1, 18.0f);
        lxb.X(this.s, i42, null);
        lxb.D(this.s, nwb.H6, null);
        this.s.setBackground(null);
        this.s.setSingleLine(true);
        this.s.setInputType(dv7.M1);
        this.s.setTransformationMethod(PasswordTransformationMethod.getInstance());
        this.s.setTypeface(Typeface.DEFAULT);
        EditTextBoldCursor editTextBoldCursor22 = this.s;
        int i62 = nwb.l6;
        lxb.v(editTextBoldCursor22, i62, null);
        this.s.setCursorWidth(1.5f);
        this.s.setContentDescription(kh6.M0(2131751074, null));
        int M2 = bm.M(16.0f);
        this.s.setPadding(M2, M2, M2, M2);
        this.w.addView(this.s, k1f.c(-2.0f, -1));
        this.w.e(this.s);
        this.s.setOnFocusChangeListener(new cu0(this, (byte) 20));
        this.s.setOnEditorActionListener(new t6(this, (byte) 27));
        this.s.addTextChangedListener(new sl6(this, b3));
        TextView textView22 = new TextView(context);
        this.f = textView22;
        lxb.X(textView22, i52, null);
        this.f.setTextSize(1, 14.0f);
        this.f.setGravity((!kh6.a0 ? 5 : 3) | 48);
        this.f.setText(kh6.M0(2131742309, null));
        TextView m22 = js8.m(linearLayout, this.f, k1f.t(-2, -2, (!kh6.a0 ? 5 : 3) | 48, 40, 30, 40, 0), context);
        this.h = m22;
        lxb.X(m22, i52, null);
        this.h.setTextSize(1, 12.0f);
        this.h.setGravity((!kh6.a0 ? 5 : 3) | 48);
        linearLayout.addView(this.h, k1f.k(40.0f, 8.0f, 40.0f, 0.0f, -1, -2));
        LinearLayout linearLayout22 = new LinearLayout(context);
        linearLayout22.setOrientation(1);
        linearLayout22.setGravity(80);
        linearLayout22.setClipChildren(false);
        linearLayout.addView(linearLayout22, k1f.l(1.0f, -1, 0));
        qua quaVar2 = new qua(context);
        this.n = quaVar2;
        quaVar2.setTextSize(15);
        this.n.setGravity(19);
        this.n.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        frameLayout.addView(this.n, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: nfc
            public final /* synthetic */ TwoStepVerificationActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b;
                TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                switch (b42) {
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
        kv9.d(this.n);
        TextView textView32 = new TextView(context);
        this.r = textView32;
        textView32.setTextSize(1, 15.0f);
        this.r.setGravity(19);
        this.r.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.r.setText(kh6.M0(2131752545, null));
        lxb.X(this.r, nwb.q6, null);
        this.r.setVisibility(8);
        frameLayout.addView(this.r, k1f.d(-1, 56.0f, 80, 0.0f, 0.0f, 0.0f, 16.0f));
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: nfc
            public final /* synthetic */ TwoStepVerificationActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b2;
                TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                switch (b42) {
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
        kv9.d(this.r);
        it4 it4Var2 = new it4(this.resourceProvider, context, false);
        this.F = it4Var2;
        kv9.d(it4Var2);
        final byte b42 = 2;
        this.F.setOnClickListener(new View.OnClickListener(this) { // from class: nfc
            public final /* synthetic */ TwoStepVerificationActivity b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b422 = b42;
                TwoStepVerificationActivity twoStepVerificationActivity = this.b;
                switch (b422) {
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
        ibc ibcVar2 = new ibc(context);
        this.G = ibcVar2;
        ibcVar2.setTransformType(1);
        this.G.setProgress(0.0f);
        this.G.setColor(nwb.x0(null, nwb.O9, false));
        this.G.setDrawBackground(false);
        this.F.setContentDescription(kh6.M0(2131747920, null));
        this.F.addView(this.G, k1f.e(56, 56, 17));
        this.F.a(this.G);
        frameLayout.addView(this.F, it4.b());
        n54 n54Var2 = new n54(context, null);
        this.y = n54Var2;
        n54Var2.b();
        frameLayout.addView(this.y, k1f.c(-1.0f, -1));
        hf9 hf9Var3 = new hf9(context, null);
        this.b = hf9Var3;
        hf9Var3.setSections(true);
        this.b.setLayoutManager(new ra6(1, false));
        this.b.setEmptyView(this.y);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, k1f.c(-1.0f, -1));
        hf9 hf9Var22 = this.b;
        qfc qfcVar2 = new qfc(this, context);
        this.a = qfcVar2;
        hf9Var22.setAdapter(qfcVar2);
        this.b.setOnItemClickListener(new lb9(this, (byte) 29));
        ofc ofcVar2 = new ofc(context, null);
        this.Z = ofcVar2;
        ofcVar2.setSize(bm.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setProgressColor(nwb.x0(null, i62, false));
        this.actionBar.addView(this.Z, k1f.d(32, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        E0();
        if (this.K) {
        }
        this.actionBar.setTitle(null);
        rfcVar = this.c0;
        TextView textView42 = this.d;
        if (rfcVar == null) {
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
        njc.h(this.currentAccount).t();
        this.N = null;
        TL_account.passwordInputSettings passwordinputsettings = updatepasswordsettings.new_settings;
        passwordinputsettings.flags = 3;
        passwordinputsettings.hint = "";
        passwordinputsettings.new_password_hash = new byte[0];
        passwordinputsettings.new_algo = new TLRPC.TL_passwordKdfAlgoUnknown();
        updatepasswordsettings.new_settings.email = "";
        u0(false);
        Utilities.e.b(new rqb((Object) this, (Object) updatepasswordsettings, (byte) 24));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Object obj;
        if (i == dv7.r0) {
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
        return b0a.d(this.L, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        if (this.Y < 0) {
            super.finishFragment();
            return;
        }
        Bundle k = lu2.k("afterSignup", true);
        cp6 cp6Var = new cp6();
        cp6Var.t0(k);
        presentFragment(cp6Var, true);
    }

    public final /* synthetic */ void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            f0(password);
            dv7.f(this.currentAccount).k(dv7.s0, this.J);
            d0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.y, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D6));
        arrayList.add(new nxb(this.s, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.k6));
        arrayList.add(new nxb(this.s, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l6));
        return arrayList;
    }

    public final /* synthetic */ void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            f0(password);
            dv7.f(this.currentAccount).k(dv7.s0, this.J);
            d0();
        }
    }

    public final void i0(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jfc(this, (byte) 6), 8);
            return;
        }
        t0();
        if (tL_error != null) {
            if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                B0(kh6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                B0(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            this.J = null;
            this.L = new byte[0];
            dv7.f(this.currentAccount).k(dv7.t0, new Object[0]);
            dv7.f(this.currentAccount).k(dv7.s0, new Object[0]);
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d;
    }

    public final /* synthetic */ void j0(TL_account.updatePasswordSettings updatepasswordsettings) {
        if (updatepasswordsettings.password == null) {
            if (this.J.current_algo == null) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jfc(this, (byte) 3), 8);
                return;
            }
            updatepasswordsettings.password = e0();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new jfc(this, (byte) 4), 10);
    }

    public final void k0(int i) {
        if (i == this.P || i == this.changePasswordRow) {
            fgc fgcVar = new fgc(this.currentAccount, 0, this.J);
            fgcVar.K.add(this);
            fgcVar.I0(this.L, this.M, this.N, false);
            presentFragment(fgcVar);
            return;
        }
        byte b = 3;
        if (i == this.R || i == this.S) {
            fgc fgcVar2 = new fgc(this.currentAccount, 3, this.J);
            fgcVar2.K.add(this);
            fgcVar2.I0(this.L, this.M, this.N, true);
            presentFragment(fgcVar2);
            return;
        }
        if (i == this.turnPasswordOffRow) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = kh6.M0(2131743528, null);
            if (this.J.has_secure_values) {
                StringBuilder l = k10.l(M0, "\n\n");
                l.append(kh6.M0(2131743529, null));
                M0 = l.toString();
            }
            String M02 = kh6.M0(2131743527, null);
            String M03 = kh6.M0(2131751393, null);
            de deVar = alertDialog$Builder.a;
            deVar.U = M0;
            deVar.S = M02;
            alertDialog$Builder.j(M03, new w65(this, b));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        }
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, boolean z, boolean z2, Runnable runnable) {
        if (tL_error == null) {
            this.H = false;
            TL_account.Password password = (TL_account.Password) tLObject;
            this.J = password;
            if (!b0(password, false)) {
                dk.u0(getParentActivity(), kh6.M0(2131743408, null), true);
                return;
            }
            if (!z || z2) {
                byte[] bArr = this.L;
                this.K = (bArr != null && bArr.length > 0) || !this.J.has_password;
            }
            f0(this.J);
            dv7.f(this.currentAccount).k(dv7.s0, this.J);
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
                B0(kh6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                B0(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        TL_account.Password password = this.J;
        password.email_unconfirmed_pattern = ((TLRPC.TL_auth_passwordRecovery) tLObject).email_pattern;
        pfc pfcVar = new pfc(this, this.currentAccount, password);
        pfcVar.K.add(this);
        pfcVar.I0(this.L, this.M, this.N, false);
        presentFragment(pfcVar);
    }

    public final void n0(byte[] bArr, boolean z) {
        if (this.c0 == null || !z) {
            t0();
        }
        if (!z) {
            dk.u0(getParentActivity(), kh6.M0(2131743408, null), true);
            return;
        }
        this.L = bArr;
        this.K = true;
        if (this.c0 != null) {
            bm.w1(this.s);
            this.c0.h(e0());
            return;
        }
        if (!TextUtils.isEmpty(this.J.email_unconfirmed_pattern)) {
            fgc fgcVar = new fgc(this.currentAccount, 5, this.J);
            fgcVar.I0(this.L, this.M, this.N, true);
            presentFragment(fgcVar, true);
            return;
        }
        bm.w1(this.s);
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
                bm.f3(new ox6((Object) this, z, (Object) bArr2, (byte) 29));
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
            if (!w88.S0(tL_secureSecretSettings2.secure_secret, Long.valueOf(tL_secureSecretSettings2.secure_secret_id))) {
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, new wg2(objArr == true ? 1 : 0));
                this.N = null;
                this.M = 0L;
            }
        } else {
            this.N = null;
            this.M = 0L;
        }
        z = true;
        bm.f3(new ox6((Object) this, z, (Object) bArr2, (byte) 29));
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
        la9 la9Var = this.c;
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                i = 0;
                la9Var.setVisibility(i);
            }
        }
        i = 8;
        la9Var.setVisibility(i);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        x0(null);
        E0();
        dv7.f(this.currentAccount).b(this, dv7.r0);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        bm.r(this.d0);
        dv7.f(this.currentAccount).n(this, dv7.r0);
        this.I = true;
        de deVar = this.x;
        if (deVar != null) {
            try {
                deVar.dismiss();
            } catch (Exception e) {
                mf4.g(e, true);
            }
            this.x = null;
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
            n54 n54Var = this.y;
            if (n54Var != null) {
                n54Var.setProgressBarColor(nwb.x0(null, nwb.h6, false));
            }
            ibc ibcVar = this.G;
            if (ibcVar != null) {
                ibcVar.setColor(nwb.x0(null, nwb.O9, false));
            }
            ofc ofcVar = this.Z;
            if (ofcVar != null) {
                ofcVar.setProgressColor(nwb.x0(null, nwb.l6, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
            dv7.f(this.currentAccount).k(dv7.s0, this.J);
            y0();
        }
    }

    public final void q0(TLRPC.TL_error tL_error) {
        if ("SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jfc(this, (byte) 5), 8);
            return;
        }
        t0();
        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
            v0(this.w, this.s, true);
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            B0(kh6.M0(R.string.AppName, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            B0(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    public final /* synthetic */ void r0(byte[] bArr) {
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.J.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? b0a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        ov8 ov8Var = new ov8(this, bArr, c, (byte) 29);
        TL_account.Password password = this.J;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ov8Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = b0a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        getpasswordsettings.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, ov8Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        ov8Var.run(null, tL_error2);
    }

    public final void s0(Runnable runnable, boolean z, boolean z2) {
        if (!z2) {
            this.H = true;
            qfc qfcVar = this.a;
            if (qfcVar != null) {
                qfcVar.f();
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new aeb(this, z2, z, runnable), 10);
    }

    public final void t0() {
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<ofc, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.Z, (Property<ofc, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.Z, (Property<ofc, Float>) View.SCALE_Y, 0.1f));
            animatorSet.setInterpolator(t63.f);
            animatorSet.start();
            return;
        }
        de deVar = this.x;
        if (deVar == null) {
            return;
        }
        try {
            deVar.dismiss();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        this.x = null;
    }

    public final void u0(boolean z) {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.x != null) {
            return;
        }
        if (!this.K) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(this.Z, (Property<ofc, Float>) View.ALPHA, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<ofc, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.Z, (Property<ofc, Float>) View.SCALE_Y, 1.0f));
            animatorSet.setInterpolator(t63.f);
            animatorSet.start();
            return;
        }
        de deVar = new de(3, null, getParentActivity());
        this.x = deVar;
        deVar.j0 = false;
        if (z) {
            deVar.r(300L);
        } else {
            deVar.show();
        }
    }

    public final void v0(c28 c28Var, EditTextBoldCursor editTextBoldCursor, boolean z) {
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
        c28Var.a(1.0f);
        bm.D3(5.0f, c28Var, new kfc(this, (byte) 1));
    }

    public final void w0() {
        TL_account.Password password = this.J;
        if (password.pending_reset_date == 0 && password.has_recovery) {
            u0(true);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new jfc(this, (byte) 1), 10);
            return;
        }
        if (getParentActivity() != null) {
            if (this.J.pending_reset_date == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.j(kh6.M0(2131745781, null), new w65(this, (byte) 5));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                String M0 = kh6.M0(2131745756, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131745735, null);
                showDialog(deVar);
                return;
            }
            if (getConnectionsManager().getCurrentTime() <= this.J.pending_reset_date) {
                c0();
                return;
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder2.j(kh6.M0(2131745781, null), new w65(this, (byte) 4));
            alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
            String M02 = kh6.M0(2131745756, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M02;
            deVar2.U = kh6.M0(2131745729, null);
            showDialog(deVar2);
            TextView textView = (TextView) deVar2.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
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
        byte[] j1 = bm.j1(obj);
        u0(false);
        Utilities.e.b(new rqb((Object) this, (Object) j1, (byte) 22));
    }

    public final void z0() {
        u0(true);
        getConnectionsManager().sendRequest(new TL_account.resetPassword(), new jfc(this, (byte) 0));
    }
}
