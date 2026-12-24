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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ft6 extends o6b {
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
    public final ab8 b;
    public final ct6 b0;
    public final n7 c;
    public final ct6 c0;
    public final es6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ ev6 e0;
    public final TextView f;
    public final yj9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final gu6 w;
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
    public ft6(ev6 ev6Var, Context context, int i) {
        super(context);
        boolean z;
        h8c h8cVar;
        h8c h8cVar2;
        h8c h8cVar3;
        this.e0 = ev6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new ct6(this, (byte) 1);
        this.c0 = new ct6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        yj9 yj9Var = new yj9(context);
        this.h = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        yj9Var.f(R.raw.bubble, 95, 95, null);
        if (!cn.Q1()) {
            Point point = cn.q;
            if (point.x <= point.y || cn.S1()) {
                z = false;
                yj9Var.setVisibility(!z ? 8 : 0);
                addView(yj9Var, mgf.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cn.o());
                textView.setLineSpacing(cn.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(xo6.M0(z2 ? 2131745509 : 2131745517, null));
                addView(textView, mgf.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(cn.M(2.0f), 1.0f);
                addView(textView2, mgf.t(-2, -2, 1, 8, 5, 8, 16));
                ab8 ab8Var = new ab8(context, null);
                this.b = ab8Var;
                ab8Var.setText(xo6.M0(z2 ? 2131745516 : 2131745524, null));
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
                n7Var.setHint(xo6.M0(z2 ? 2131745512 : 2131745520, null));
                n7Var.addTextChangedListener(new bk(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!xo6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new qv0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(cn.o());
                textView3.setText(xo6.M0(2131746997, null));
                textView3.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = l8c.i6;
                h8cVar = ((e) ev6Var).resourceProvider;
                int u0 = l8c.u0(i2, h8cVar);
                h8cVar2 = ((e) ev6Var).resourceProvider;
                n9c.X(textView3, i2, h8cVar2);
                int M = cn.M(6.0f);
                int q1 = l8c.q1(0.12f, u0);
                int q12 = l8c.q1(0.15f, u0);
                l4a h0 = l8c.h0(M, M, M, M, q1, q12, q12);
                j9c K = n9c.K(0.12f, i2);
                j9c K2 = n9c.K(0.15f, i2);
                h8cVar3 = ((e) ev6Var).resourceProvider;
                textView3.setBackground(h0);
                n9c.j(textView3, h0, K, K2, h8cVar3);
                anf.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(cn.M(16.0f), cn.M(13.34f), cn.M(16.0f), cn.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: et6
                    public final /* synthetic */ ft6 b;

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
                        final ft6 ft6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ft6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ft6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ft6Var.getContext());
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ft6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ft6Var.p(true);
                                break;
                            case 1:
                                ft6Var.c(true);
                                break;
                            default:
                                ev6 ev6Var2 = ft6Var.e0;
                                gu6 gu6Var = ft6Var.w;
                                if (ft6Var.T <= 0 || ft6Var.R == null) {
                                    Bundle bundle = ft6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ft6Var.a0) != null) {
                                        ev6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ft6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cn.C3(false);
                                                if (!ft6Var.V && !ft6Var.Q && !ev6Var2.x0) {
                                                    ft6Var.Q = true;
                                                    gu6Var.invalidate();
                                                    n9c.X(gu6Var, l8c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ft6Var.N);
                                                    bundle2.putString("ephone", ft6Var.M);
                                                    bundle2.putString("phoneFormated", ft6Var.K);
                                                    ft6Var.V = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = ft6Var.K;
                                                    tLMethod_auth_resendCode.phone_code_hash = ft6Var.L;
                                                    i4 = ((e) ev6Var2).currentAccount;
                                                    ev6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: bt6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle3 = bundle2;
                                                            ft6 ft6Var2 = ft6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    cn.g3(new dt6(ft6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    cn.g3(new dt6(ft6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ft6Var.Q = true;
                                            gu6Var.invalidate();
                                            n9c.X(gu6Var, l8c.C6, null);
                                            gu6Var.setTextSize(1, 15.0f);
                                            int i6 = ft6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                gu6Var.setText(xo6.M0(2131752540, null));
                                            } else {
                                                gu6Var.setText(xo6.M0(2131745130, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ft6Var.N);
                                            bundle3.putString("ephone", ft6Var.M);
                                            bundle3.putString("phoneFormated", ft6Var.K);
                                            bundle3.putInt("prevType", ft6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = ft6Var.K;
                                            tLMethod_auth_resendCode2.phone_code_hash = ft6Var.L;
                                            i3 = ((e) ev6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: bt6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ft6 ft6Var2 = ft6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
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
                ab8Var.addView(n7Var, mgf.d(-1, -2.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                ab8Var.e(n7Var);
                ab8Var.addView(textView3, mgf.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(ab8Var, mgf.r(-1, -2, 1));
                addView(linearLayout, mgf.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, mgf.o(-1, -2));
                es6 es6Var = new es6(ev6Var, context);
                this.d = es6Var;
                int i3 = l8c.C6;
                n9c.G(es6Var, i3, null);
                n9c.X(es6Var, i3, ev6Var.getResourceProvider());
                es6Var.setTextSize(1, 14.0f);
                es6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                es6Var.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                es6Var.setOnClickListener(new View.OnClickListener(this) { // from class: et6
                    public final /* synthetic */ ft6 b;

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
                        final ft6 ft6Var = this.b;
                        final byte b6 = 1;
                        switch (b4) {
                            case 0:
                                n7 n7Var2 = ft6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ft6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ft6Var.getContext());
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ft6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ft6Var.p(true);
                                break;
                            case 1:
                                ft6Var.c(true);
                                break;
                            default:
                                ev6 ev6Var2 = ft6Var.e0;
                                gu6 gu6Var = ft6Var.w;
                                if (ft6Var.T <= 0 || ft6Var.R == null) {
                                    Bundle bundle = ft6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ft6Var.a0) != null) {
                                        ev6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ft6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cn.C3(false);
                                                if (!ft6Var.V && !ft6Var.Q && !ev6Var2.x0) {
                                                    ft6Var.Q = true;
                                                    gu6Var.invalidate();
                                                    n9c.X(gu6Var, l8c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ft6Var.N);
                                                    bundle2.putString("ephone", ft6Var.M);
                                                    bundle2.putString("phoneFormated", ft6Var.K);
                                                    ft6Var.V = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = ft6Var.K;
                                                    tLMethod_auth_resendCode.phone_code_hash = ft6Var.L;
                                                    i4 = ((e) ev6Var2).currentAccount;
                                                    ev6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: bt6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ft6 ft6Var2 = ft6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ft6Var.Q = true;
                                            gu6Var.invalidate();
                                            n9c.X(gu6Var, l8c.C6, null);
                                            gu6Var.setTextSize(1, 15.0f);
                                            int i6 = ft6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                gu6Var.setText(xo6.M0(2131752540, null));
                                            } else {
                                                gu6Var.setText(xo6.M0(2131745130, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ft6Var.N);
                                            bundle3.putString("ephone", ft6Var.M);
                                            bundle3.putString("phoneFormated", ft6Var.K);
                                            bundle3.putInt("prevType", ft6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = ft6Var.K;
                                            tLMethod_auth_resendCode2.phone_code_hash = ft6Var.L;
                                            i32 = ((e) ev6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: bt6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ft6 ft6Var2 = ft6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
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
                addView(es6Var, mgf.t(-2, -2, 1, 0, 18, 0, 0));
                es6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(xo6.M0(z2 ? 2131745513 : 2131745521, null));
                n9c.X(textView4, l8c.j7, ev6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, mgf.d(-1, -2.0f, j38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-cn.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(xo6.M0(z2 ? 2131745511 : 2131745519, null));
                n9c.X(textView5, l8c.s6, ev6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, mgf.d(-1, -2.0f, j38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                gu6 gu6Var = new gu6(this, context);
                this.w = gu6Var;
                n9c.G(gu6Var, i3, null);
                gu6Var.setLineSpacing(cn.M(2.0f), 1.0f);
                gu6Var.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
                gu6Var.setTextSize(1, 15.0f);
                gu6Var.setGravity(19);
                final byte b4 = 2;
                gu6Var.setOnClickListener(new View.OnClickListener(this) { // from class: et6
                    public final /* synthetic */ ft6 b;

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
                        final ft6 ft6Var = this.b;
                        final byte b6 = 1;
                        switch (b42) {
                            case 0:
                                n7 n7Var2 = ft6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ft6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ft6Var.getContext());
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ft6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ft6Var.p(true);
                                break;
                            case 1:
                                ft6Var.c(true);
                                break;
                            default:
                                ev6 ev6Var2 = ft6Var.e0;
                                gu6 gu6Var2 = ft6Var.w;
                                if (ft6Var.T <= 0 || ft6Var.R == null) {
                                    Bundle bundle = ft6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ft6Var.a0) != null) {
                                        ev6Var2.F1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ft6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cn.C3(false);
                                                if (!ft6Var.V && !ft6Var.Q && !ev6Var2.x0) {
                                                    ft6Var.Q = true;
                                                    gu6Var2.invalidate();
                                                    n9c.X(gu6Var2, l8c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ft6Var.N);
                                                    bundle2.putString("ephone", ft6Var.M);
                                                    bundle2.putString("phoneFormated", ft6Var.K);
                                                    ft6Var.V = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = ft6Var.K;
                                                    tLMethod_auth_resendCode.phone_code_hash = ft6Var.L;
                                                    i4 = ((e) ev6Var2).currentAccount;
                                                    ev6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: bt6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b7 = b6;
                                                            Bundle bundle32 = bundle2;
                                                            ft6 ft6Var2 = ft6Var;
                                                            switch (b7) {
                                                                case 0:
                                                                    cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ft6Var.Q = true;
                                            gu6Var2.invalidate();
                                            n9c.X(gu6Var2, l8c.C6, null);
                                            gu6Var2.setTextSize(1, 15.0f);
                                            int i6 = ft6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                gu6Var2.setText(xo6.M0(2131752540, null));
                                            } else {
                                                gu6Var2.setText(xo6.M0(2131745130, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ft6Var.N);
                                            bundle3.putString("ephone", ft6Var.M);
                                            bundle3.putString("phoneFormated", ft6Var.K);
                                            bundle3.putInt("prevType", ft6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = ft6Var.K;
                                            tLMethod_auth_resendCode2.phone_code_hash = ft6Var.L;
                                            i32 = ((e) ev6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: bt6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b5;
                                                    Bundle bundle32 = bundle3;
                                                    ft6 ft6Var2 = ft6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(gu6Var, mgf.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, mgf.r(-1, -1, 80));
                xh8.n(gu6Var);
            }
        }
        z = true;
        yj9Var.setVisibility(!z ? 8 : 0);
        addView(yj9Var, mgf.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(cn.o());
        textView6.setLineSpacing(cn.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(xo6.M0(z2 ? 2131745509 : 2131745517, null));
        addView(textView6, mgf.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(cn.M(2.0f), 1.0f);
        addView(textView22, mgf.t(-2, -2, 1, 8, 5, 8, 16));
        ab8 ab8Var2 = new ab8(context, null);
        this.b = ab8Var2;
        ab8Var2.setText(xo6.M0(z2 ? 2131745516 : 2131745524, null));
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
        n7Var2.setHint(xo6.M0(z2 ? 2131745512 : 2131745520, null));
        n7Var2.addTextChangedListener(new bk(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!xo6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new qv0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(cn.o());
        textView32.setText(xo6.M0(2131746997, null));
        textView32.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = l8c.i6;
        h8cVar = ((e) ev6Var).resourceProvider;
        int u02 = l8c.u0(i22, h8cVar);
        h8cVar2 = ((e) ev6Var).resourceProvider;
        n9c.X(textView32, i22, h8cVar2);
        int M2 = cn.M(6.0f);
        int q13 = l8c.q1(0.12f, u02);
        int q122 = l8c.q1(0.15f, u02);
        l4a h02 = l8c.h0(M2, M2, M2, M2, q13, q122, q122);
        j9c K3 = n9c.K(0.12f, i22);
        j9c K22 = n9c.K(0.15f, i22);
        h8cVar3 = ((e) ev6Var).resourceProvider;
        textView32.setBackground(h02);
        n9c.j(textView32, h02, K3, K22, h8cVar3);
        anf.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(cn.M(16.0f), cn.M(13.34f), cn.M(16.0f), cn.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: et6
            public final /* synthetic */ ft6 b;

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
                final ft6 ft6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ft6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ft6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ft6Var.getContext());
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ft6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ft6Var.p(true);
                        break;
                    case 1:
                        ft6Var.c(true);
                        break;
                    default:
                        ev6 ev6Var2 = ft6Var.e0;
                        gu6 gu6Var2 = ft6Var.w;
                        if (ft6Var.T <= 0 || ft6Var.R == null) {
                            Bundle bundle = ft6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ft6Var.a0) != null) {
                                ev6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ft6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cn.C3(false);
                                        if (!ft6Var.V && !ft6Var.Q && !ev6Var2.x0) {
                                            ft6Var.Q = true;
                                            gu6Var2.invalidate();
                                            n9c.X(gu6Var2, l8c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ft6Var.N);
                                            bundle2.putString("ephone", ft6Var.M);
                                            bundle2.putString("phoneFormated", ft6Var.K);
                                            ft6Var.V = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = ft6Var.K;
                                            tLMethod_auth_resendCode.phone_code_hash = ft6Var.L;
                                            i4 = ((e) ev6Var2).currentAccount;
                                            ev6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: bt6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ft6 ft6Var2 = ft6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ft6Var.Q = true;
                                    gu6Var2.invalidate();
                                    n9c.X(gu6Var2, l8c.C6, null);
                                    gu6Var2.setTextSize(1, 15.0f);
                                    int i6 = ft6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        gu6Var2.setText(xo6.M0(2131752540, null));
                                    } else {
                                        gu6Var2.setText(xo6.M0(2131745130, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ft6Var.N);
                                    bundle3.putString("ephone", ft6Var.M);
                                    bundle3.putString("phoneFormated", ft6Var.K);
                                    bundle3.putInt("prevType", ft6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = ft6Var.K;
                                    tLMethod_auth_resendCode2.phone_code_hash = ft6Var.L;
                                    i32 = ((e) ev6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: bt6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ft6 ft6Var2 = ft6Var;
                                            switch (b7) {
                                                case 0:
                                                    cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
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
        ab8Var2.addView(n7Var2, mgf.d(-1, -2.0f, j38.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        ab8Var2.e(n7Var2);
        ab8Var2.addView(textView32, mgf.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(ab8Var2, mgf.r(-1, -2, 1));
        addView(linearLayout2, mgf.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, mgf.o(-1, -2));
        es6 es6Var2 = new es6(ev6Var, context);
        this.d = es6Var2;
        int i32 = l8c.C6;
        n9c.G(es6Var2, i32, null);
        n9c.X(es6Var2, i32, ev6Var.getResourceProvider());
        es6Var2.setTextSize(1, 14.0f);
        es6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        es6Var2.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
        es6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: et6
            public final /* synthetic */ ft6 b;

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
                final ft6 ft6Var = this.b;
                final byte b6 = 1;
                switch (b42) {
                    case 0:
                        n7 n7Var22 = ft6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ft6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ft6Var.getContext());
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ft6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ft6Var.p(true);
                        break;
                    case 1:
                        ft6Var.c(true);
                        break;
                    default:
                        ev6 ev6Var2 = ft6Var.e0;
                        gu6 gu6Var2 = ft6Var.w;
                        if (ft6Var.T <= 0 || ft6Var.R == null) {
                            Bundle bundle = ft6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ft6Var.a0) != null) {
                                ev6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ft6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cn.C3(false);
                                        if (!ft6Var.V && !ft6Var.Q && !ev6Var2.x0) {
                                            ft6Var.Q = true;
                                            gu6Var2.invalidate();
                                            n9c.X(gu6Var2, l8c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ft6Var.N);
                                            bundle2.putString("ephone", ft6Var.M);
                                            bundle2.putString("phoneFormated", ft6Var.K);
                                            ft6Var.V = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = ft6Var.K;
                                            tLMethod_auth_resendCode.phone_code_hash = ft6Var.L;
                                            i4 = ((e) ev6Var2).currentAccount;
                                            ev6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: bt6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ft6 ft6Var2 = ft6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ft6Var.Q = true;
                                    gu6Var2.invalidate();
                                    n9c.X(gu6Var2, l8c.C6, null);
                                    gu6Var2.setTextSize(1, 15.0f);
                                    int i6 = ft6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        gu6Var2.setText(xo6.M0(2131752540, null));
                                    } else {
                                        gu6Var2.setText(xo6.M0(2131745130, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ft6Var.N);
                                    bundle3.putString("ephone", ft6Var.M);
                                    bundle3.putString("phoneFormated", ft6Var.K);
                                    bundle3.putInt("prevType", ft6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = ft6Var.K;
                                    tLMethod_auth_resendCode2.phone_code_hash = ft6Var.L;
                                    i322 = ((e) ev6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: bt6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ft6 ft6Var2 = ft6Var;
                                            switch (b7) {
                                                case 0:
                                                    cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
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
        addView(es6Var2, mgf.t(-2, -2, 1, 0, 18, 0, 0));
        es6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(xo6.M0(z2 ? 2131745513 : 2131745521, null));
        n9c.X(textView42, l8c.j7, ev6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, mgf.d(-1, -2.0f, j38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-cn.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(xo6.M0(z2 ? 2131745511 : 2131745519, null));
        n9c.X(textView52, l8c.s6, ev6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, mgf.d(-1, -2.0f, j38.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        gu6 gu6Var2 = new gu6(this, context);
        this.w = gu6Var2;
        n9c.G(gu6Var2, i32, null);
        gu6Var2.setLineSpacing(cn.M(2.0f), 1.0f);
        gu6Var2.setPadding(cn.M(14.0f), cn.M(8.0f), cn.M(14.0f), cn.M(16.0f));
        gu6Var2.setTextSize(1, 15.0f);
        gu6Var2.setGravity(19);
        final byte b42 = 2;
        gu6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: et6
            public final /* synthetic */ ft6 b;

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
                final ft6 ft6Var = this.b;
                final byte b6 = 1;
                switch (b422) {
                    case 0:
                        n7 n7Var22 = ft6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ft6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ft6Var.getContext());
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ft6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ft6Var.p(true);
                        break;
                    case 1:
                        ft6Var.c(true);
                        break;
                    default:
                        ev6 ev6Var2 = ft6Var.e0;
                        gu6 gu6Var22 = ft6Var.w;
                        if (ft6Var.T <= 0 || ft6Var.R == null) {
                            Bundle bundle = ft6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ft6Var.a0) != null) {
                                ev6Var2.F1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ft6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cn.C3(false);
                                        if (!ft6Var.V && !ft6Var.Q && !ev6Var2.x0) {
                                            ft6Var.Q = true;
                                            gu6Var22.invalidate();
                                            n9c.X(gu6Var22, l8c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ft6Var.N);
                                            bundle2.putString("ephone", ft6Var.M);
                                            bundle2.putString("phoneFormated", ft6Var.K);
                                            ft6Var.V = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = ft6Var.K;
                                            tLMethod_auth_resendCode.phone_code_hash = ft6Var.L;
                                            i4 = ((e) ev6Var2).currentAccount;
                                            ev6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: bt6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b7 = b6;
                                                    Bundle bundle32 = bundle2;
                                                    ft6 ft6Var2 = ft6Var;
                                                    switch (b7) {
                                                        case 0:
                                                            cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ft6Var.Q = true;
                                    gu6Var22.invalidate();
                                    n9c.X(gu6Var22, l8c.C6, null);
                                    gu6Var22.setTextSize(1, 15.0f);
                                    int i6 = ft6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        gu6Var22.setText(xo6.M0(2131752540, null));
                                    } else {
                                        gu6Var22.setText(xo6.M0(2131745130, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ft6Var.N);
                                    bundle3.putString("ephone", ft6Var.M);
                                    bundle3.putString("phoneFormated", ft6Var.K);
                                    bundle3.putInt("prevType", ft6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = ft6Var.K;
                                    tLMethod_auth_resendCode2.phone_code_hash = ft6Var.L;
                                    i322 = ((e) ev6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: bt6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b7 = b5;
                                            Bundle bundle32 = bundle3;
                                            ft6 ft6Var2 = ft6Var;
                                            switch (b7) {
                                                case 0:
                                                    cn.g3(new dt6(ft6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cn.g3(new dt6(ft6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(gu6Var2, mgf.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, mgf.r(-1, -1, 80));
        xh8.n(gu6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // o6b
    public final boolean b() {
        return true;
    }

    @Override // o6b
    public final boolean c(boolean z) {
        ev6 ev6Var = this.e0;
        ev6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            ev6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // o6b
    public final void d() {
        this.V = false;
    }

    @Override // o6b
    public final void g() {
        cn.r(this.b0);
    }

    @Override // o6b
    public String getHeaderName() {
        return xo6.M0(2131747897, "NewPassword");
    }

    @Override // o6b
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
        ev6 ev6Var = this.e0;
        ev6Var.R1(ev6Var.getConnectionsManager().sendRequest(tLMethod_auth_signIn, new zs6(this, tLMethod_auth_signIn, (byte) 0), 10), true);
        ev6Var.b2(true, true);
    }

    @Override // o6b
    public final void i() {
        p(true);
    }

    @Override // o6b
    public final void j() {
        cn.h3(new ct6(this, (byte) 3), ev6.G0);
    }

    @Override // o6b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // o6b
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // o6b
    public final void m(Bundle bundle, boolean z) {
        gu6 gu6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            n9c.X(gu6Var, l8c.C6, null);
            int i = this.I;
            gu6Var.setText(cn.I2(xo6.M0(i == 17 ? 2131745608 : i == 16 ? 2131745606 : i == 3 ? 2131745605 : 2131745607, null), true, cn.M(1.0f), cn.M(1.0f)));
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
        es6 es6Var = this.d;
        if (i2 == 17) {
            es6Var.setVisibility(0);
            es6Var.setText(cn.I2(xo6.M0(2131753708, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else if (i2 == 16) {
            es6Var.setVisibility(0);
            es6Var.setText(cn.I2(xo6.M0(2131753707, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            es6Var.setVisibility(0);
            es6Var.setText(cn.I2(xo6.M0(2131753709, null), true, cn.M(-1.0f), cn.M(1.0f)));
        } else {
            es6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        ev6 ev6Var = this.e0;
        ev6Var.x0 = false;
        gu6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + ao8.g().f(ao8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            dg9.r(null, null, !z2 ? 2131745510 : 2131745518, new Object[]{str}, textView);
        } else {
            dg9.r(null, null, !z2 ? 2131745514 : 2131745522, new Object[]{str, str2}, textView);
        }
        ev6Var.d2(n7Var);
        n7Var.requestFocus();
        yj9 yj9Var = this.h;
        if (yj9Var.getAnimatedDrawable() != null) {
            yj9Var.getAnimatedDrawable().J(0, false, false);
        }
        cn.h3(new u46(yj9Var, (byte) 18), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = l8c.s6;
        n9c.X(gu6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            gu6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        n9c.X(gu6Var, i3, null);
        gu6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new z34(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * cn.M(-5.0f));
        m93 m93Var = m93.h;
        j19.u(translationY, m93Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * cn.M(this.y ? 5.0f : -5.0f)).setInterpolator(m93Var).setDuration(290L).start();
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
        ct6 ct6Var = this.b0;
        cn.r(ct6Var);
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
                m93 m93Var = m93.h;
                scaleY.setInterpolator(m93Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = cn.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(m93Var).setDuration(300L).start();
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
        cn.h3(ct6Var, 5000L);
    }

    public final void q() {
        gu6 gu6Var = this.w;
        int i = l8c.s6;
        n9c.X(gu6Var, i, null);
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
            tk4.g(e, true);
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
            textView.setText(xo6.M0(!z2 ? 2131745515 : 2131745523, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(xo6.M0(!z2 ? 2131745513 : 2131745521, null));
        }
        if (!this.y && !this.H) {
            cn.E3(this.d0, n7Var, null);
            cn.E3(this.d0, textView, null);
        }
        ct6 ct6Var = this.c0;
        cn.r(ct6Var);
        n(true);
        cn.h3(ct6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // o6b
    public final void updateColors() {
        int i = l8c.A6;
        ev6 ev6Var = this.e0;
        this.n.setTextColor(ev6Var.getThemedColor(i));
        this.r.setTextColor(ev6Var.getThemedColor(l8c.x6));
        int themedColor = ev6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(ev6Var.getThemedColor(l8c.f6));
        n7Var.setHintTextColor(ev6Var.getThemedColor(l8c.B6));
        this.b.f();
    }
}
