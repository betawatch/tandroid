// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ct6 extends p5b {
    public boolean H;
    public int I;
    public int J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public Bundle P;
    public boolean Q;
    public Timer R;
    public final Object S;
    public int T;
    public double U;
    public boolean V;
    public Bundle W;
    public final byte a;
    public TLRPC.TL_auth_sentCode a0;
    public final da8 b;
    public final zs6 b0;
    public final n7 c;
    public final zs6 c0;
    public final bs6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ bv6 e0;
    public final TextView f;
    public final yi9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final du6 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ct6(bv6 bv6Var, Context context, int i) {
        super(context);
        boolean z;
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        this.e0 = bv6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new zs6(this, (byte) 1);
        this.c0 = new zs6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        yi9 yi9Var = new yi9(context);
        this.h = yi9Var;
        yi9Var.setScaleType(ImageView.ScaleType.CENTER);
        yi9Var.f(R.raw.bubble, 95, 95, null);
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                z = false;
                yi9Var.setVisibility(!z ? 8 : 0);
                addView(yi9Var, eff.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cn.o());
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(uo6.M0(z2 ? 2131745512 : 2131745520, null));
                addView(textView, eff.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView2, eff.t(-2, -2, 1, 8, 5, 8, 16));
                da8 da8Var = new da8(context, null);
                this.b = da8Var;
                da8Var.setText(uo6.M0(z2 ? 2131745519 : 2131745527, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(cn.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(uo6.M0(z2 ? 2131745515 : 2131745523, null));
                n7Var.addTextChangedListener(new bk(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!uo6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new pv0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(cn.o());
                textView3.setText(uo6.M0(2131747000, null));
                textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = d7c.i6;
                z6cVar = ((e) bv6Var).resourceProvider;
                int u0 = d7c.u0(i2, z6cVar);
                z6cVar2 = ((e) bv6Var).resourceProvider;
                f8c.X(textView3, i2, z6cVar2);
                int M = cn.M(6.0f);
                int q1 = d7c.q1(0.12f, u0);
                int q12 = d7c.q1(0.15f, u0);
                k3a h0 = d7c.h0(M, M, M, M, q1, q12, q12);
                b8c K = f8c.K(0.12f, i2);
                b8c K2 = f8c.K(0.15f, i2);
                z6cVar3 = ((e) bv6Var).resourceProvider;
                textView3.setBackground(h0);
                f8c.j(textView3, h0, K, K2, z6cVar3);
                slf.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(cn.M(16.0f), cn.M(13.34f), cn.M(16.0f), cn.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: bt6
                    public final /* synthetic */ ct6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b4 = b2;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ct6 ct6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ct6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ct6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ct6Var.getContext());
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ct6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ct6Var.p(true);
                                break;
                            case 1:
                                ct6Var.c(true);
                                break;
                            default:
                                bv6 bv6Var2 = ct6Var.e0;
                                du6 du6Var = ct6Var.w;
                                if (ct6Var.T <= 0 || ct6Var.R == null) {
                                    Bundle bundle = ct6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ct6Var.a0) != null) {
                                        bv6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ct6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cn.C3(false);
                                                if (!ct6Var.V && !ct6Var.Q && !bv6Var2.x0) {
                                                    ct6Var.Q = true;
                                                    du6Var.invalidate();
                                                    f8c.X(du6Var, d7c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ct6Var.N);
                                                    bundle2.putString("ephone", ct6Var.M);
                                                    bundle2.putString("phoneFormated", ct6Var.K);
                                                    ct6Var.V = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = ct6Var.K;
                                                    tLMethod_auth_resendCode.phone_code_hash = ct6Var.L;
                                                    i4 = ((e) bv6Var2).currentAccount;
                                                    bv6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ys6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle3 = bundle2;
                                                            ct6 ct6Var2 = ct6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    cn.g3(new at6(ct6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    cn.g3(new at6(ct6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ct6Var.Q = true;
                                            du6Var.invalidate();
                                            f8c.X(du6Var, d7c.C6, null);
                                            du6Var.setTextSize(1, 15.0f);
                                            int i6 = ct6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                du6Var.setText(uo6.M0(2131752540, null));
                                            } else {
                                                du6Var.setText(uo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ct6Var.N);
                                            bundle3.putString("ephone", ct6Var.M);
                                            bundle3.putString("phoneFormated", ct6Var.K);
                                            bundle3.putInt("prevType", ct6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = ct6Var.K;
                                            tLMethod_auth_resendCode2.phone_code_hash = ct6Var.L;
                                            i3 = ((e) bv6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ys6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ct6 ct6Var2 = ct6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                da8Var.addView(n7Var, eff.d(-1, -2.0f, v28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                da8Var.e(n7Var);
                da8Var.addView(textView3, eff.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(da8Var, eff.r(-1, -2, 1));
                addView(linearLayout, eff.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, eff.o(-1, -2));
                bs6 bs6Var = new bs6(bv6Var, context);
                this.d = bs6Var;
                int i3 = d7c.C6;
                f8c.G(bs6Var, i3, null);
                f8c.X(bs6Var, i3, bv6Var.getResourceProvider());
                bs6Var.setTextSize(1, 14.0f);
                bs6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                bs6Var.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                bs6Var.setOnClickListener(new View.OnClickListener(this) { // from class: bt6
                    public final /* synthetic */ ct6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b4 = b;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ct6 ct6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ct6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ct6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ct6Var.getContext());
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ct6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ct6Var.p(true);
                                break;
                            case 1:
                                ct6Var.c(true);
                                break;
                            default:
                                bv6 bv6Var2 = ct6Var.e0;
                                du6 du6Var = ct6Var.w;
                                if (ct6Var.T <= 0 || ct6Var.R == null) {
                                    Bundle bundle = ct6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ct6Var.a0) != null) {
                                        bv6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ct6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cn.C3(false);
                                                if (!ct6Var.V && !ct6Var.Q && !bv6Var2.x0) {
                                                    ct6Var.Q = true;
                                                    du6Var.invalidate();
                                                    f8c.X(du6Var, d7c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ct6Var.N);
                                                    bundle2.putString("ephone", ct6Var.M);
                                                    bundle2.putString("phoneFormated", ct6Var.K);
                                                    ct6Var.V = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = ct6Var.K;
                                                    tLMethod_auth_resendCode.phone_code_hash = ct6Var.L;
                                                    i4 = ((e) bv6Var2).currentAccount;
                                                    bv6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ys6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ct6 ct6Var2 = ct6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ct6Var.Q = true;
                                            du6Var.invalidate();
                                            f8c.X(du6Var, d7c.C6, null);
                                            du6Var.setTextSize(1, 15.0f);
                                            int i6 = ct6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                du6Var.setText(uo6.M0(2131752540, null));
                                            } else {
                                                du6Var.setText(uo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ct6Var.N);
                                            bundle3.putString("ephone", ct6Var.M);
                                            bundle3.putString("phoneFormated", ct6Var.K);
                                            bundle3.putInt("prevType", ct6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = ct6Var.K;
                                            tLMethod_auth_resendCode2.phone_code_hash = ct6Var.L;
                                            i32 = ((e) bv6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ys6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ct6 ct6Var2 = ct6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                addView(bs6Var, eff.t(-2, -2, 1, 0, 18, 0, 0));
                bs6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(uo6.M0(z2 ? 2131745516 : 2131745524, null));
                f8c.X(textView4, d7c.j7, bv6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, eff.d(-1, -2.0f, v28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-cn.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(uo6.M0(z2 ? 2131745514 : 2131745522, null));
                f8c.X(textView5, d7c.s6, bv6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, eff.d(-1, -2.0f, v28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                du6 du6Var = new du6(this, context);
                this.w = du6Var;
                f8c.G(du6Var, i3, null);
                du6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                du6Var.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                du6Var.setTextSize(1, 15.0f);
                du6Var.setGravity(19);
                final byte b4 = 2;
                du6Var.setOnClickListener(new View.OnClickListener(this) { // from class: bt6
                    public final /* synthetic */ ct6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b42 = b4;
                        CharSequence charSequence = null;
                        final byte b5 = 0;
                        final ct6 ct6Var = this.b;
                        final byte b6 = 1;
                        switch (b42) {
                            case 0:
                                n7 n7Var2 = ct6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ct6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ct6Var.getContext());
                                } catch (Exception e) {
                                    rk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ct6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ct6Var.p(true);
                                break;
                            case 1:
                                ct6Var.c(true);
                                break;
                            default:
                                bv6 bv6Var2 = ct6Var.e0;
                                du6 du6Var2 = ct6Var.w;
                                if (ct6Var.T <= 0 || ct6Var.R == null) {
                                    Bundle bundle = ct6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ct6Var.a0) != null) {
                                        bv6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ct6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cn.C3(false);
                                                if (!ct6Var.V && !ct6Var.Q && !bv6Var2.x0) {
                                                    ct6Var.Q = true;
                                                    du6Var2.invalidate();
                                                    f8c.X(du6Var2, d7c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ct6Var.N);
                                                    bundle2.putString("ephone", ct6Var.M);
                                                    bundle2.putString("phoneFormated", ct6Var.K);
                                                    ct6Var.V = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = ct6Var.K;
                                                    tLMethod_auth_resendCode.phone_code_hash = ct6Var.L;
                                                    i4 = ((e) bv6Var2).currentAccount;
                                                    bv6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ys6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ct6 ct6Var2 = ct6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ct6Var.Q = true;
                                            du6Var2.invalidate();
                                            f8c.X(du6Var2, d7c.C6, null);
                                            du6Var2.setTextSize(1, 15.0f);
                                            int i6 = ct6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                du6Var2.setText(uo6.M0(2131752540, null));
                                            } else {
                                                du6Var2.setText(uo6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ct6Var.N);
                                            bundle3.putString("ephone", ct6Var.M);
                                            bundle3.putString("phoneFormated", ct6Var.K);
                                            bundle3.putInt("prevType", ct6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = ct6Var.K;
                                            tLMethod_auth_resendCode2.phone_code_hash = ct6Var.L;
                                            i32 = ((e) bv6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ys6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ct6 ct6Var2 = ct6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10);
                                            break;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(du6Var, eff.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, eff.r(-1, -1, 80));
                xg8.n(du6Var);
            }
        }
        z = true;
        yi9Var.setVisibility(!z ? 8 : 0);
        addView(yi9Var, eff.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(cn.o());
        textView6.setLineSpacing(cn.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(uo6.M0(z2 ? 2131745512 : 2131745520, null));
        addView(textView6, eff.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView22, eff.t(-2, -2, 1, 8, 5, 8, 16));
        da8 da8Var2 = new da8(context, null);
        this.b = da8Var2;
        da8Var2.setText(uo6.M0(z2 ? 2131745519 : 2131745527, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(cn.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(uo6.M0(z2 ? 2131745515 : 2131745523, null));
        n7Var2.addTextChangedListener(new bk(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!uo6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new pv0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(cn.o());
        textView32.setText(uo6.M0(2131747000, null));
        textView32.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = d7c.i6;
        z6cVar = ((e) bv6Var).resourceProvider;
        int u02 = d7c.u0(i22, z6cVar);
        z6cVar2 = ((e) bv6Var).resourceProvider;
        f8c.X(textView32, i22, z6cVar2);
        int M2 = cn.M(6.0f);
        int q13 = d7c.q1(0.12f, u02);
        int q122 = d7c.q1(0.15f, u02);
        k3a h02 = d7c.h0(M2, M2, M2, M2, q13, q122, q122);
        b8c K3 = f8c.K(0.12f, i22);
        b8c K22 = f8c.K(0.15f, i22);
        z6cVar3 = ((e) bv6Var).resourceProvider;
        textView32.setBackground(h02);
        f8c.j(textView32, h02, K3, K22, z6cVar3);
        slf.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(cn.M(16.0f), cn.M(13.34f), cn.M(16.0f), cn.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: bt6
            public final /* synthetic */ ct6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b42 = b2;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ct6 ct6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ct6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ct6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ct6Var.getContext());
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ct6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ct6Var.p(true);
                        break;
                    case 1:
                        ct6Var.c(true);
                        break;
                    default:
                        bv6 bv6Var2 = ct6Var.e0;
                        du6 du6Var2 = ct6Var.w;
                        if (ct6Var.T <= 0 || ct6Var.R == null) {
                            Bundle bundle = ct6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ct6Var.a0) != null) {
                                bv6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ct6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cn.C3(false);
                                        if (!ct6Var.V && !ct6Var.Q && !bv6Var2.x0) {
                                            ct6Var.Q = true;
                                            du6Var2.invalidate();
                                            f8c.X(du6Var2, d7c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ct6Var.N);
                                            bundle2.putString("ephone", ct6Var.M);
                                            bundle2.putString("phoneFormated", ct6Var.K);
                                            ct6Var.V = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = ct6Var.K;
                                            tLMethod_auth_resendCode.phone_code_hash = ct6Var.L;
                                            i4 = ((e) bv6Var2).currentAccount;
                                            bv6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ys6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ct6 ct6Var2 = ct6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ct6Var.Q = true;
                                    du6Var2.invalidate();
                                    f8c.X(du6Var2, d7c.C6, null);
                                    du6Var2.setTextSize(1, 15.0f);
                                    int i6 = ct6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        du6Var2.setText(uo6.M0(2131752540, null));
                                    } else {
                                        du6Var2.setText(uo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ct6Var.N);
                                    bundle3.putString("ephone", ct6Var.M);
                                    bundle3.putString("phoneFormated", ct6Var.K);
                                    bundle3.putInt("prevType", ct6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = ct6Var.K;
                                    tLMethod_auth_resendCode2.phone_code_hash = ct6Var.L;
                                    i32 = ((e) bv6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ys6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ct6 ct6Var2 = ct6Var;
                                            switch (b7) {
                                                case 0:
                                                    cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        da8Var2.addView(n7Var2, eff.d(-1, -2.0f, v28.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        da8Var2.e(n7Var2);
        da8Var2.addView(textView32, eff.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(da8Var2, eff.r(-1, -2, 1));
        addView(linearLayout2, eff.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, eff.o(-1, -2));
        bs6 bs6Var2 = new bs6(bv6Var, context);
        this.d = bs6Var2;
        int i32 = d7c.C6;
        f8c.G(bs6Var2, i32, null);
        f8c.X(bs6Var2, i32, bv6Var.getResourceProvider());
        bs6Var2.setTextSize(1, 14.0f);
        bs6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        bs6Var2.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
        bs6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bt6
            public final /* synthetic */ ct6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b42 = b;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ct6 ct6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ct6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ct6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ct6Var.getContext());
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ct6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ct6Var.p(true);
                        break;
                    case 1:
                        ct6Var.c(true);
                        break;
                    default:
                        bv6 bv6Var2 = ct6Var.e0;
                        du6 du6Var2 = ct6Var.w;
                        if (ct6Var.T <= 0 || ct6Var.R == null) {
                            Bundle bundle = ct6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ct6Var.a0) != null) {
                                bv6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ct6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cn.C3(false);
                                        if (!ct6Var.V && !ct6Var.Q && !bv6Var2.x0) {
                                            ct6Var.Q = true;
                                            du6Var2.invalidate();
                                            f8c.X(du6Var2, d7c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ct6Var.N);
                                            bundle2.putString("ephone", ct6Var.M);
                                            bundle2.putString("phoneFormated", ct6Var.K);
                                            ct6Var.V = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = ct6Var.K;
                                            tLMethod_auth_resendCode.phone_code_hash = ct6Var.L;
                                            i4 = ((e) bv6Var2).currentAccount;
                                            bv6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ys6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ct6 ct6Var2 = ct6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ct6Var.Q = true;
                                    du6Var2.invalidate();
                                    f8c.X(du6Var2, d7c.C6, null);
                                    du6Var2.setTextSize(1, 15.0f);
                                    int i6 = ct6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        du6Var2.setText(uo6.M0(2131752540, null));
                                    } else {
                                        du6Var2.setText(uo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ct6Var.N);
                                    bundle3.putString("ephone", ct6Var.M);
                                    bundle3.putString("phoneFormated", ct6Var.K);
                                    bundle3.putInt("prevType", ct6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = ct6Var.K;
                                    tLMethod_auth_resendCode2.phone_code_hash = ct6Var.L;
                                    i322 = ((e) bv6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ys6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ct6 ct6Var2 = ct6Var;
                                            switch (b7) {
                                                case 0:
                                                    cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        addView(bs6Var2, eff.t(-2, -2, 1, 0, 18, 0, 0));
        bs6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(uo6.M0(z2 ? 2131745516 : 2131745524, null));
        f8c.X(textView42, d7c.j7, bv6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, eff.d(-1, -2.0f, v28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-cn.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(uo6.M0(z2 ? 2131745514 : 2131745522, null));
        f8c.X(textView52, d7c.s6, bv6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, eff.d(-1, -2.0f, v28.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        du6 du6Var2 = new du6(this, context);
        this.w = du6Var2;
        f8c.G(du6Var2, i32, null);
        du6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        du6Var2.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
        du6Var2.setTextSize(1, 15.0f);
        du6Var2.setGravity(19);
        final byte b42 = 2;
        du6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bt6
            public final /* synthetic */ ct6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b422 = b42;
                CharSequence charSequence = null;
                final byte b5 = 0;
                final ct6 ct6Var = this.b;
                final byte b6 = 1;
                switch (b422) {
                    case 0:
                        n7 n7Var22 = ct6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ct6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ct6Var.getContext());
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ct6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ct6Var.p(true);
                        break;
                    case 1:
                        ct6Var.c(true);
                        break;
                    default:
                        bv6 bv6Var2 = ct6Var.e0;
                        du6 du6Var22 = ct6Var.w;
                        if (ct6Var.T <= 0 || ct6Var.R == null) {
                            Bundle bundle = ct6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ct6Var.a0) != null) {
                                bv6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ct6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cn.C3(false);
                                        if (!ct6Var.V && !ct6Var.Q && !bv6Var2.x0) {
                                            ct6Var.Q = true;
                                            du6Var22.invalidate();
                                            f8c.X(du6Var22, d7c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ct6Var.N);
                                            bundle2.putString("ephone", ct6Var.M);
                                            bundle2.putString("phoneFormated", ct6Var.K);
                                            ct6Var.V = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = ct6Var.K;
                                            tLMethod_auth_resendCode.phone_code_hash = ct6Var.L;
                                            i4 = ((e) bv6Var2).currentAccount;
                                            bv6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ys6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ct6 ct6Var2 = ct6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ct6Var.Q = true;
                                    du6Var22.invalidate();
                                    f8c.X(du6Var22, d7c.C6, null);
                                    du6Var22.setTextSize(1, 15.0f);
                                    int i6 = ct6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        du6Var22.setText(uo6.M0(2131752540, null));
                                    } else {
                                        du6Var22.setText(uo6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ct6Var.N);
                                    bundle3.putString("ephone", ct6Var.M);
                                    bundle3.putString("phoneFormated", ct6Var.K);
                                    bundle3.putInt("prevType", ct6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = ct6Var.K;
                                    tLMethod_auth_resendCode2.phone_code_hash = ct6Var.L;
                                    i322 = ((e) bv6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ys6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ct6 ct6Var2 = ct6Var;
                                            switch (b7) {
                                                case 0:
                                                    cn.g3(new at6(ct6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cn.g3(new at6(ct6Var2, tL_error, bundle32, tLObject));
                                                    break;
                                            }
                                        }
                                    }, 10);
                                    break;
                                }
                            }
                        }
                        break;
                }
            }
        });
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(du6Var2, eff.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, eff.r(-1, -1, 80));
        xg8.n(du6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // p5b
    public final boolean b() {
        return true;
    }

    @Override // p5b
    public final boolean c(boolean z) {
        bv6 bv6Var = this.e0;
        bv6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            bv6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // p5b
    public final void d() {
        this.V = false;
    }

    @Override // p5b
    public final void g() {
        cn.r(this.b0);
    }

    @Override // p5b
    public String getHeaderName() {
        return uo6.M0(2131747900, "NewPassword");
    }

    @Override // p5b
    public final void h(String str) {
        if (this.V) {
            return;
        }
        String obj = this.c.getText().toString();
        if (obj.length() == 0) {
            r(false);
            return;
        }
        if (!o(obj)) {
            r(true);
            return;
        }
        this.V = true;
        TLMethod_auth_signIn tLMethod_auth_signIn = new TLMethod_auth_signIn();
        tLMethod_auth_signIn.phone_number = this.K;
        tLMethod_auth_signIn.phone_code = obj;
        tLMethod_auth_signIn.phone_code_hash = this.L;
        bv6 bv6Var = this.e0;
        bv6Var.R1(bv6Var.getConnectionsManager().sendRequest(tLMethod_auth_signIn, new ws6(this, tLMethod_auth_signIn, (byte) 0), 10), true);
        bv6Var.b2(true, true);
    }

    @Override // p5b
    public final void i() {
        p(true);
    }

    @Override // p5b
    public final void j() {
        cn.h3(new zs6(this, (byte) 3), bv6.G0);
    }

    @Override // p5b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // p5b
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // p5b
    public final void m(Bundle bundle, boolean z) {
        du6 du6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            f8c.X(du6Var, d7c.C6, null);
            int i = this.I;
            du6Var.setText(cn.I2(uo6.M0(i == 17 ? 2131745611 : i == 16 ? 2131745609 : i == 3 ? 2131745608 : 2131745610, null), true, cn.M(1.0f), cn.M(1.0f)));
            return;
        }
        n7 n7Var = this.c;
        n7Var.setText("");
        this.P = bundle;
        this.O = null;
        this.I = bundle.getInt("nextType");
        this.J = bundle.getInt("prevType", 0);
        this.M = bundle.getString("ephone");
        if (this.P.containsKey("beginning")) {
            this.O = this.P.getString("beginning");
        }
        this.K = bundle.getString("phoneFormated");
        this.L = bundle.getString("phoneHash");
        this.N = this.P.getString("phone");
        this.T = bundle.getInt("timeout");
        int i2 = this.J;
        bs6 bs6Var = this.d;
        if (i2 == 17) {
            bs6Var.setVisibility(0);
            bs6Var.setText(cn.I2(uo6.M0(2131753708, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else if (i2 == 16) {
            bs6Var.setVisibility(0);
            bs6Var.setText(cn.I2(uo6.M0(2131753707, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            bs6Var.setVisibility(0);
            bs6Var.setText(cn.I2(uo6.M0(2131753709, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else {
            bs6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        bv6 bv6Var = this.e0;
        bv6Var.x0 = false;
        du6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + an8.g().f(an8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            hd9.q(null, null, !z2 ? 2131745513 : 2131745521, new Object[]{str}, textView);
        } else {
            hd9.q(null, null, !z2 ? 2131745517 : 2131745525, new Object[]{str, str2}, textView);
        }
        bv6Var.d2(n7Var);
        n7Var.requestFocus();
        yi9 yi9Var = this.h;
        if (yi9Var.getAnimatedDrawable() != null) {
            yi9Var.getAnimatedDrawable().J(0, false, false);
        }
        cn.h3(new q46(yi9Var, (byte) 20), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = d7c.s6;
        f8c.X(du6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            du6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        f8c.X(du6Var, i3, null);
        du6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new x34(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * cn.M(-5.0f));
        k93 k93Var = k93.h;
        k09.u(translationY, k93Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * cn.M(this.y ? 5.0f : -5.0f)).setInterpolator(k93Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.O == null) {
            return true;
        }
        String lowerCase = s(str).toLowerCase();
        String lowerCase2 = this.O.toLowerCase();
        int min = Math.min(lowerCase.length(), lowerCase2.length());
        if (min <= 0) {
            return true;
        }
        return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
    }

    public final void p(boolean z) {
        zs6 zs6Var = this.b0;
        cn.r(zs6Var);
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        boolean z2 = TextUtils.isEmpty(this.c.getText()) && clipboardManager != null && clipboardManager.hasPrimaryClip();
        if (this.x != z2) {
            this.x = z2;
            TextView textView = this.s;
            float f = 0.9f;
            TextView textView2 = this.f;
            float f2 = 0.0f;
            if (z) {
                ViewPropertyAnimator scaleY = textView.animate().alpha(z2 ? 1.0f : 0.0f).scaleX(z2 ? 1.0f : 0.7f).scaleY(z2 ? 1.0f : 0.7f);
                k93 k93Var = k93.h;
                scaleY.setInterpolator(k93Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = cn.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(k93Var).setDuration(300L).start();
            } else {
                textView.setAlpha(z2 ? 1.0f : 0.0f);
                textView.setScaleX(z2 ? 1.0f : 0.7f);
                textView.setScaleY(z2 ? 1.0f : 0.7f);
                textView2.setScaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                textView2.setScaleY(f);
                textView2.setAlpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = cn.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        cn.h3(zs6Var, 5000L);
    }

    public final void q() {
        du6 du6Var = this.w;
        int i = d7c.s6;
        f8c.X(du6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.S) {
                Timer timer = this.R;
                if (timer != null) {
                    timer.cancel();
                    this.R = null;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void r(boolean z) {
        n7 n7Var = this.c;
        if (this.e0.getParentActivity() == null) {
            return;
        }
        try {
            n7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(uo6.M0(!z2 ? 2131745518 : 2131745526, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(uo6.M0(!z2 ? 2131745516 : 2131745524, null));
        }
        if (!this.y && !this.H) {
            cn.E3(this.d0, n7Var, null);
            cn.E3(this.d0, textView, null);
        }
        zs6 zs6Var = this.c0;
        cn.r(zs6Var);
        n(true);
        cn.h3(zs6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // p5b
    public final void updateColors() {
        int i = d7c.A6;
        bv6 bv6Var = this.e0;
        this.n.setTextColor(bv6Var.getThemedColor(i));
        this.r.setTextColor(bv6Var.getThemedColor(d7c.x6));
        int themedColor = bv6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(bv6Var.getThemedColor(d7c.f6));
        n7Var.setHintTextColor(bv6Var.getThemedColor(d7c.B6));
        this.b.f();
    }
}
