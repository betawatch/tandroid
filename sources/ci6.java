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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ci6 extends xqa {
    public boolean E;
    public int F;
    public int G;
    public String H;
    public String I;
    public String J;
    public String K;
    public String L;
    public Bundle M;
    public boolean N;
    public Timer O;
    public final Object P;
    public int Q;
    public double R;
    public boolean S;
    public Bundle T;
    public TLRPC.TL_auth_sentCode U;
    public final ai6 V;
    public final ai6 W;
    public final byte a;
    public float a0;
    public final nx7 b;
    public final /* synthetic */ ak6 b0;
    public final l7 c;
    public final dh6 d;
    public final TextView e;
    public final TextView f;
    public final s59 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final bj6 w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ci6(ak6 ak6Var, Context context, int i) {
        super(context);
        boolean z;
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        this.b0 = ak6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new ai6(this, (byte) 1);
        this.W = new ai6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        s59 s59Var = new s59(context);
        this.h = s59Var;
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        s59Var.f(R.raw.bubble, 95, 95, null);
        if (!hl.N1()) {
            Point point = hl.q;
            if (point.x <= point.y || hl.P1()) {
                z = false;
                s59Var.setVisibility(!z ? 8 : 0);
                addView(s59Var, rwe.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(hl.o());
                textView.setLineSpacing(hl.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(xd6.M0(z2 ? 2131745670 : 2131745678, null));
                addView(textView, rwe.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(hl.M(2.0f), 1.0f);
                addView(textView2, rwe.t(-2, -2, 1, 8, 5, 8, 16));
                nx7 nx7Var = new nx7(context, null);
                this.b = nx7Var;
                nx7Var.setText(xd6.M0(z2 ? 2131745677 : 2131745685, null));
                l7 l7Var = new l7((byte) 4, context, this);
                this.c = l7Var;
                l7Var.setSingleLine();
                l7Var.setLines(1);
                l7Var.setCursorSize(hl.M(20.0f));
                l7Var.setCursorWidth(1.5f);
                l7Var.setImeOptions(268435461);
                l7Var.setTextSize(1, 18.0f);
                l7Var.setMaxLines(1);
                l7Var.setBackground(null);
                l7Var.setHint(xd6.M0(z2 ? 2131745673 : 2131745681, null));
                l7Var.addTextChangedListener(new gi(this));
                l7Var.setEllipsizeByGradient(true);
                l7Var.setInputType(1);
                l7Var.setTypeface(Typeface.DEFAULT);
                l7Var.setGravity(!xd6.a0 ? 5 : 3);
                l7Var.setOnFocusChangeListener(new ts0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(hl.o());
                textView3.setText(xd6.M0(2131747154, null));
                textView3.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = xrb.o6;
                trbVar = ((e) ak6Var).resourceProvider;
                int v0 = xrb.v0(i2, trbVar);
                trbVar2 = ((e) ak6Var).resourceProvider;
                vsb.X(textView3, i2, trbVar2);
                int M = hl.M(6.0f);
                int p1 = xrb.p1(0.12f, v0);
                int p12 = xrb.p1(0.15f, v0);
                hf0 i0 = xrb.i0(M, M, M, M, p1, p12, p12);
                rsb K = vsb.K(0.12f, i2);
                rsb K2 = vsb.K(0.15f, i2);
                trbVar3 = ((e) ak6Var).resourceProvider;
                textView3.setBackground(i0);
                vsb.j(textView3, i0, K, K2, trbVar3);
                c3f.b(textView3, 0.1f, 1.5f);
                l7Var.setPadding(hl.M(16.0f), hl.M(13.34f), hl.M(16.0f), hl.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
                    public final /* synthetic */ ci6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b3 = b2;
                        CharSequence charSequence = null;
                        final byte b4 = 0;
                        final ci6 ci6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = ci6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ci6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ci6Var.getContext());
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    ci6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ci6Var.p(true);
                                break;
                            case 1:
                                ci6Var.c(true);
                                break;
                            default:
                                ak6 ak6Var2 = ci6Var.b0;
                                bj6 bj6Var = ci6Var.w;
                                if (ci6Var.Q <= 0 || ci6Var.O == null) {
                                    Bundle bundle = ci6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = ci6Var.U) != null) {
                                        ak6Var2.p1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ci6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                hl.z3(false);
                                                if (!ci6Var.S && !ci6Var.N && !ak6Var2.r0) {
                                                    ci6Var.N = true;
                                                    bj6Var.invalidate();
                                                    vsb.X(bj6Var, xrb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ci6Var.K);
                                                    bundle2.putString("ephone", ci6Var.J);
                                                    bundle2.putString("phoneFormated", ci6Var.H);
                                                    ci6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ci6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = ci6Var.I;
                                                    i4 = ((e) ak6Var2).currentAccount;
                                                    ak6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: xh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            ci6 ci6Var2 = ci6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    hl.d3(new zh6(ci6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    hl.d3(new zh6(ci6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ci6Var.N = true;
                                            bj6Var.invalidate();
                                            vsb.X(bj6Var, xrb.I6, null);
                                            bj6Var.setTextSize(1, 15.0f);
                                            int i6 = ci6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                bj6Var.setText(xd6.M0(2131752570, null));
                                            } else {
                                                bj6Var.setText(xd6.M0(2131745297, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ci6Var.K);
                                            bundle3.putString("ephone", ci6Var.J);
                                            bundle3.putString("phoneFormated", ci6Var.H);
                                            bundle3.putInt("prevType", ci6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ci6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = ci6Var.I;
                                            i3 = ((e) ak6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: xh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ci6 ci6Var2 = ci6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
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
                nx7Var.addView(l7Var, rwe.d(-1, -2.0f, lq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                nx7Var.e(l7Var);
                nx7Var.addView(textView3, rwe.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(nx7Var, rwe.r(-1, -2, 1));
                addView(linearLayout, rwe.t(-1, -2, 1, 16, 3, 16, 0));
                l7Var.setOnEditorActionListener(new j(this, (byte) 14));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, rwe.o(-1, -2));
                dh6 dh6Var = new dh6(ak6Var, context);
                this.d = dh6Var;
                int i3 = xrb.I6;
                vsb.G(dh6Var, i3, null);
                vsb.X(dh6Var, i3, ak6Var.getResourceProvider());
                dh6Var.setTextSize(1, 14.0f);
                dh6Var.setLineSpacing(hl.M(2.0f), 1.0f);
                dh6Var.setPadding(hl.M(14.0f), hl.M(8.0f), hl.M(14.0f), hl.M(16.0f));
                dh6Var.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
                    public final /* synthetic */ ci6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b3 = b;
                        CharSequence charSequence = null;
                        final byte b4 = 0;
                        final ci6 ci6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = ci6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ci6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ci6Var.getContext());
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    ci6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ci6Var.p(true);
                                break;
                            case 1:
                                ci6Var.c(true);
                                break;
                            default:
                                ak6 ak6Var2 = ci6Var.b0;
                                bj6 bj6Var = ci6Var.w;
                                if (ci6Var.Q <= 0 || ci6Var.O == null) {
                                    Bundle bundle = ci6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = ci6Var.U) != null) {
                                        ak6Var2.p1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ci6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                hl.z3(false);
                                                if (!ci6Var.S && !ci6Var.N && !ak6Var2.r0) {
                                                    ci6Var.N = true;
                                                    bj6Var.invalidate();
                                                    vsb.X(bj6Var, xrb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ci6Var.K);
                                                    bundle2.putString("ephone", ci6Var.J);
                                                    bundle2.putString("phoneFormated", ci6Var.H);
                                                    ci6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ci6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = ci6Var.I;
                                                    i4 = ((e) ak6Var2).currentAccount;
                                                    ak6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: xh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            ci6 ci6Var2 = ci6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ci6Var.N = true;
                                            bj6Var.invalidate();
                                            vsb.X(bj6Var, xrb.I6, null);
                                            bj6Var.setTextSize(1, 15.0f);
                                            int i6 = ci6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                bj6Var.setText(xd6.M0(2131752570, null));
                                            } else {
                                                bj6Var.setText(xd6.M0(2131745297, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ci6Var.K);
                                            bundle3.putString("ephone", ci6Var.J);
                                            bundle3.putString("phoneFormated", ci6Var.H);
                                            bundle3.putInt("prevType", ci6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ci6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = ci6Var.I;
                                            i32 = ((e) ak6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: xh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ci6 ci6Var2 = ci6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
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
                addView(dh6Var, rwe.t(-2, -2, 1, 0, 18, 0, 0));
                dh6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(xd6.M0(z2 ? 2131745674 : 2131745682, null));
                vsb.X(textView4, xrb.p7, ak6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, rwe.d(-1, -2.0f, lq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-hl.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(xd6.M0(z2 ? 2131745672 : 2131745680, null));
                vsb.X(textView5, xrb.y6, ak6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, rwe.d(-1, -2.0f, lq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                bj6 bj6Var = new bj6(this, context);
                this.w = bj6Var;
                vsb.G(bj6Var, i3, null);
                bj6Var.setLineSpacing(hl.M(2.0f), 1.0f);
                bj6Var.setPadding(hl.M(14.0f), hl.M(8.0f), hl.M(14.0f), hl.M(16.0f));
                bj6Var.setTextSize(1, 15.0f);
                bj6Var.setGravity(19);
                final byte b3 = 2;
                bj6Var.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
                    public final /* synthetic */ ci6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        TLRPC.TL_auth_sentCode tL_auth_sentCode;
                        byte b32 = b3;
                        CharSequence charSequence = null;
                        final byte b4 = 0;
                        final ci6 ci6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                l7 l7Var2 = ci6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ci6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ci6Var.getContext());
                                } catch (Exception e) {
                                    ed4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    ci6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ci6Var.p(true);
                                break;
                            case 1:
                                ci6Var.c(true);
                                break;
                            default:
                                ak6 ak6Var2 = ci6Var.b0;
                                bj6 bj6Var2 = ci6Var.w;
                                if (ci6Var.Q <= 0 || ci6Var.O == null) {
                                    Bundle bundle = ci6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = ci6Var.U) != null) {
                                        ak6Var2.p1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ci6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                hl.z3(false);
                                                if (!ci6Var.S && !ci6Var.N && !ak6Var2.r0) {
                                                    ci6Var.N = true;
                                                    bj6Var2.invalidate();
                                                    vsb.X(bj6Var2, xrb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ci6Var.K);
                                                    bundle2.putString("ephone", ci6Var.J);
                                                    bundle2.putString("phoneFormated", ci6Var.H);
                                                    ci6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ci6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = ci6Var.I;
                                                    i4 = ((e) ak6Var2).currentAccount;
                                                    ak6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: xh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            ci6 ci6Var2 = ci6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ci6Var.N = true;
                                            bj6Var2.invalidate();
                                            vsb.X(bj6Var2, xrb.I6, null);
                                            bj6Var2.setTextSize(1, 15.0f);
                                            int i6 = ci6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                bj6Var2.setText(xd6.M0(2131752570, null));
                                            } else {
                                                bj6Var2.setText(xd6.M0(2131745297, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ci6Var.K);
                                            bundle3.putString("ephone", ci6Var.J);
                                            bundle3.putString("phoneFormated", ci6Var.H);
                                            bundle3.putInt("prevType", ci6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ci6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = ci6Var.I;
                                            i32 = ((e) ak6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: xh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ci6 ci6Var2 = ci6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(bj6Var, rwe.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, rwe.r(-1, -1, 80));
                er9.c(bj6Var);
            }
        }
        z = true;
        s59Var.setVisibility(!z ? 8 : 0);
        addView(s59Var, rwe.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(hl.o());
        textView6.setLineSpacing(hl.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(xd6.M0(z2 ? 2131745670 : 2131745678, null));
        addView(textView6, rwe.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView22, rwe.t(-2, -2, 1, 8, 5, 8, 16));
        nx7 nx7Var2 = new nx7(context, null);
        this.b = nx7Var2;
        nx7Var2.setText(xd6.M0(z2 ? 2131745677 : 2131745685, null));
        l7 l7Var2 = new l7((byte) 4, context, this);
        this.c = l7Var2;
        l7Var2.setSingleLine();
        l7Var2.setLines(1);
        l7Var2.setCursorSize(hl.M(20.0f));
        l7Var2.setCursorWidth(1.5f);
        l7Var2.setImeOptions(268435461);
        l7Var2.setTextSize(1, 18.0f);
        l7Var2.setMaxLines(1);
        l7Var2.setBackground(null);
        l7Var2.setHint(xd6.M0(z2 ? 2131745673 : 2131745681, null));
        l7Var2.addTextChangedListener(new gi(this));
        l7Var2.setEllipsizeByGradient(true);
        l7Var2.setInputType(1);
        l7Var2.setTypeface(Typeface.DEFAULT);
        l7Var2.setGravity(!xd6.a0 ? 5 : 3);
        l7Var2.setOnFocusChangeListener(new ts0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(hl.o());
        textView32.setText(xd6.M0(2131747154, null));
        textView32.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = xrb.o6;
        trbVar = ((e) ak6Var).resourceProvider;
        int v02 = xrb.v0(i22, trbVar);
        trbVar2 = ((e) ak6Var).resourceProvider;
        vsb.X(textView32, i22, trbVar2);
        int M2 = hl.M(6.0f);
        int p13 = xrb.p1(0.12f, v02);
        int p122 = xrb.p1(0.15f, v02);
        hf0 i02 = xrb.i0(M2, M2, M2, M2, p13, p122, p122);
        rsb K3 = vsb.K(0.12f, i22);
        rsb K22 = vsb.K(0.15f, i22);
        trbVar3 = ((e) ak6Var).resourceProvider;
        textView32.setBackground(i02);
        vsb.j(textView32, i02, K3, K22, trbVar3);
        c3f.b(textView32, 0.1f, 1.5f);
        l7Var2.setPadding(hl.M(16.0f), hl.M(13.34f), hl.M(16.0f), hl.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
            public final /* synthetic */ ci6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b32 = b2;
                CharSequence charSequence = null;
                final byte b4 = 0;
                final ci6 ci6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = ci6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ci6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ci6Var.getContext());
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            ci6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ci6Var.p(true);
                        break;
                    case 1:
                        ci6Var.c(true);
                        break;
                    default:
                        ak6 ak6Var2 = ci6Var.b0;
                        bj6 bj6Var2 = ci6Var.w;
                        if (ci6Var.Q <= 0 || ci6Var.O == null) {
                            Bundle bundle = ci6Var.T;
                            if (bundle != null && (tL_auth_sentCode = ci6Var.U) != null) {
                                ak6Var2.p1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ci6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        hl.z3(false);
                                        if (!ci6Var.S && !ci6Var.N && !ak6Var2.r0) {
                                            ci6Var.N = true;
                                            bj6Var2.invalidate();
                                            vsb.X(bj6Var2, xrb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ci6Var.K);
                                            bundle2.putString("ephone", ci6Var.J);
                                            bundle2.putString("phoneFormated", ci6Var.H);
                                            ci6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ci6Var.H;
                                            tL_auth_resendCode.phone_code_hash = ci6Var.I;
                                            i4 = ((e) ak6Var2).currentAccount;
                                            ak6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: xh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ci6 ci6Var2 = ci6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ci6Var.N = true;
                                    bj6Var2.invalidate();
                                    vsb.X(bj6Var2, xrb.I6, null);
                                    bj6Var2.setTextSize(1, 15.0f);
                                    int i6 = ci6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        bj6Var2.setText(xd6.M0(2131752570, null));
                                    } else {
                                        bj6Var2.setText(xd6.M0(2131745297, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ci6Var.K);
                                    bundle3.putString("ephone", ci6Var.J);
                                    bundle3.putString("phoneFormated", ci6Var.H);
                                    bundle3.putInt("prevType", ci6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ci6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = ci6Var.I;
                                    i32 = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: xh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ci6 ci6Var2 = ci6Var;
                                            switch (b6) {
                                                case 0:
                                                    hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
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
        nx7Var2.addView(l7Var2, rwe.d(-1, -2.0f, lq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        nx7Var2.e(l7Var2);
        nx7Var2.addView(textView32, rwe.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(nx7Var2, rwe.r(-1, -2, 1));
        addView(linearLayout2, rwe.t(-1, -2, 1, 16, 3, 16, 0));
        l7Var2.setOnEditorActionListener(new j(this, (byte) 14));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, rwe.o(-1, -2));
        dh6 dh6Var2 = new dh6(ak6Var, context);
        this.d = dh6Var2;
        int i32 = xrb.I6;
        vsb.G(dh6Var2, i32, null);
        vsb.X(dh6Var2, i32, ak6Var.getResourceProvider());
        dh6Var2.setTextSize(1, 14.0f);
        dh6Var2.setLineSpacing(hl.M(2.0f), 1.0f);
        dh6Var2.setPadding(hl.M(14.0f), hl.M(8.0f), hl.M(14.0f), hl.M(16.0f));
        dh6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
            public final /* synthetic */ ci6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b32 = b;
                CharSequence charSequence = null;
                final byte b4 = 0;
                final ci6 ci6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = ci6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ci6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ci6Var.getContext());
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            ci6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ci6Var.p(true);
                        break;
                    case 1:
                        ci6Var.c(true);
                        break;
                    default:
                        ak6 ak6Var2 = ci6Var.b0;
                        bj6 bj6Var2 = ci6Var.w;
                        if (ci6Var.Q <= 0 || ci6Var.O == null) {
                            Bundle bundle = ci6Var.T;
                            if (bundle != null && (tL_auth_sentCode = ci6Var.U) != null) {
                                ak6Var2.p1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ci6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        hl.z3(false);
                                        if (!ci6Var.S && !ci6Var.N && !ak6Var2.r0) {
                                            ci6Var.N = true;
                                            bj6Var2.invalidate();
                                            vsb.X(bj6Var2, xrb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ci6Var.K);
                                            bundle2.putString("ephone", ci6Var.J);
                                            bundle2.putString("phoneFormated", ci6Var.H);
                                            ci6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ci6Var.H;
                                            tL_auth_resendCode.phone_code_hash = ci6Var.I;
                                            i4 = ((e) ak6Var2).currentAccount;
                                            ak6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: xh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ci6 ci6Var2 = ci6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ci6Var.N = true;
                                    bj6Var2.invalidate();
                                    vsb.X(bj6Var2, xrb.I6, null);
                                    bj6Var2.setTextSize(1, 15.0f);
                                    int i6 = ci6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        bj6Var2.setText(xd6.M0(2131752570, null));
                                    } else {
                                        bj6Var2.setText(xd6.M0(2131745297, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ci6Var.K);
                                    bundle3.putString("ephone", ci6Var.J);
                                    bundle3.putString("phoneFormated", ci6Var.H);
                                    bundle3.putInt("prevType", ci6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ci6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = ci6Var.I;
                                    i322 = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: xh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ci6 ci6Var2 = ci6Var;
                                            switch (b6) {
                                                case 0:
                                                    hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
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
        addView(dh6Var2, rwe.t(-2, -2, 1, 0, 18, 0, 0));
        dh6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(xd6.M0(z2 ? 2131745674 : 2131745682, null));
        vsb.X(textView42, xrb.p7, ak6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, rwe.d(-1, -2.0f, lq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-hl.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(xd6.M0(z2 ? 2131745672 : 2131745680, null));
        vsb.X(textView52, xrb.y6, ak6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, rwe.d(-1, -2.0f, lq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        bj6 bj6Var2 = new bj6(this, context);
        this.w = bj6Var2;
        vsb.G(bj6Var2, i32, null);
        bj6Var2.setLineSpacing(hl.M(2.0f), 1.0f);
        bj6Var2.setPadding(hl.M(14.0f), hl.M(8.0f), hl.M(14.0f), hl.M(16.0f));
        bj6Var2.setTextSize(1, 15.0f);
        bj6Var2.setGravity(19);
        final byte b32 = 2;
        bj6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bi6
            public final /* synthetic */ ci6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                TLRPC.TL_auth_sentCode tL_auth_sentCode;
                byte b322 = b32;
                CharSequence charSequence = null;
                final byte b4 = 0;
                final ci6 ci6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        l7 l7Var22 = ci6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ci6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ci6Var.getContext());
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            ci6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ci6Var.p(true);
                        break;
                    case 1:
                        ci6Var.c(true);
                        break;
                    default:
                        ak6 ak6Var2 = ci6Var.b0;
                        bj6 bj6Var22 = ci6Var.w;
                        if (ci6Var.Q <= 0 || ci6Var.O == null) {
                            Bundle bundle = ci6Var.T;
                            if (bundle != null && (tL_auth_sentCode = ci6Var.U) != null) {
                                ak6Var2.p1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ci6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        hl.z3(false);
                                        if (!ci6Var.S && !ci6Var.N && !ak6Var2.r0) {
                                            ci6Var.N = true;
                                            bj6Var22.invalidate();
                                            vsb.X(bj6Var22, xrb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ci6Var.K);
                                            bundle2.putString("ephone", ci6Var.J);
                                            bundle2.putString("phoneFormated", ci6Var.H);
                                            ci6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ci6Var.H;
                                            tL_auth_resendCode.phone_code_hash = ci6Var.I;
                                            i4 = ((e) ak6Var2).currentAccount;
                                            ak6Var2.A1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: xh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ci6 ci6Var2 = ci6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ci6Var.N = true;
                                    bj6Var22.invalidate();
                                    vsb.X(bj6Var22, xrb.I6, null);
                                    bj6Var22.setTextSize(1, 15.0f);
                                    int i6 = ci6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        bj6Var22.setText(xd6.M0(2131752570, null));
                                    } else {
                                        bj6Var22.setText(xd6.M0(2131745297, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ci6Var.K);
                                    bundle3.putString("ephone", ci6Var.J);
                                    bundle3.putString("phoneFormated", ci6Var.H);
                                    bundle3.putInt("prevType", ci6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ci6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = ci6Var.I;
                                    i322 = ((e) ak6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: xh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ci6 ci6Var2 = ci6Var;
                                            switch (b6) {
                                                case 0:
                                                    hl.d3(new zh6(ci6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    hl.d3(new zh6(ci6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(bj6Var2, rwe.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, rwe.r(-1, -1, 80));
        er9.c(bj6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // xqa
    public final boolean b() {
        return true;
    }

    @Override // xqa
    public final boolean c(boolean z) {
        ak6 ak6Var = this.b0;
        ak6Var.x1(true, true);
        int i = this.G;
        if (i != 0) {
            ak6Var.I1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // xqa
    public final void d() {
        this.S = false;
    }

    @Override // xqa
    public final void g() {
        hl.r(this.V);
    }

    @Override // xqa
    public String getHeaderName() {
        return xd6.M0(2131748012, "NewPassword");
    }

    @Override // xqa
    public final void h(String str) {
        if (this.S) {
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
        this.S = true;
        TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
        tL_auth_signIn.phone_number = this.H;
        tL_auth_signIn.phone_code = obj;
        tL_auth_signIn.phone_code_hash = this.I;
        tL_auth_signIn.flags |= 1;
        ak6 ak6Var = this.b0;
        ak6Var.A1(ak6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new wh6(this, tL_auth_signIn, (byte) 0), 10), true);
        ak6Var.J1(true, true);
    }

    @Override // xqa
    public final void i() {
        p(true);
    }

    @Override // xqa
    public final void j() {
        hl.e3(new ai6(this, (byte) 3), ak6.A0);
    }

    @Override // xqa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // xqa
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // xqa
    public final void m(Bundle bundle, boolean z) {
        bj6 bj6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            vsb.X(bj6Var, xrb.I6, null);
            int i = this.F;
            bj6Var.setText(hl.F2(xd6.M0(i == 17 ? 2131745769 : i == 16 ? 2131745767 : i == 3 ? 2131745766 : 2131745768, null), true, hl.M(1.0f), hl.M(1.0f)));
            return;
        }
        l7 l7Var = this.c;
        l7Var.setText("");
        this.M = bundle;
        this.L = null;
        this.F = bundle.getInt("nextType");
        this.G = bundle.getInt("prevType", 0);
        this.J = bundle.getString("ephone");
        if (this.M.containsKey("beginning")) {
            this.L = this.M.getString("beginning");
        }
        this.H = bundle.getString("phoneFormated");
        this.I = bundle.getString("phoneHash");
        this.K = this.M.getString("phone");
        this.Q = bundle.getInt("timeout");
        int i2 = this.G;
        dh6 dh6Var = this.d;
        if (i2 == 17) {
            dh6Var.setVisibility(0);
            dh6Var.setText(hl.F2(xd6.M0(2131753739, null), true, hl.M(-1.0f), hl.M(1.0f)));
        } else if (i2 == 16) {
            dh6Var.setVisibility(0);
            dh6Var.setText(hl.F2(xd6.M0(2131753738, null), true, hl.M(-1.0f), hl.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            dh6Var.setVisibility(0);
            dh6Var.setText(hl.F2(xd6.M0(2131753740, null), true, hl.M(-1.0f), hl.M(1.0f)));
        } else {
            dh6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        ak6 ak6Var = this.b0;
        ak6Var.r0 = false;
        bj6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + ka8.f().e(ka8.h(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            jl9.q(null, null, !z2 ? 2131745671 : 2131745679, new Object[]{str}, textView);
        } else {
            jl9.q(null, null, !z2 ? 2131745675 : 2131745683, new Object[]{str, str2}, textView);
        }
        ak6Var.L1(l7Var);
        l7Var.requestFocus();
        s59 s59Var = this.h;
        if (s59Var.getAnimatedDrawable() != null) {
            s59Var.getAnimatedDrawable().I(0, false, false);
        }
        hl.e3(new hb6(s59Var, (byte) 7), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = xrb.y6;
        vsb.X(bj6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            bj6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        vsb.X(bj6Var, i3, null);
        bj6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new hx3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * hl.M(-5.0f));
        v43 v43Var = v43.h;
        tn8.t(translationY, v43Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * hl.M(this.y ? 5.0f : -5.0f)).setInterpolator(v43Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.L == null) {
            return true;
        }
        String lowerCase = s(str).toLowerCase();
        String lowerCase2 = this.L.toLowerCase();
        int min = Math.min(lowerCase.length(), lowerCase2.length());
        if (min <= 0) {
            return true;
        }
        return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
    }

    public final void p(boolean z) {
        ai6 ai6Var = this.V;
        hl.r(ai6Var);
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
                v43 v43Var = v43.h;
                scaleY.setInterpolator(v43Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = hl.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(v43Var).setDuration(300L).start();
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
                    f2 = hl.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        hl.e3(ai6Var, 5000L);
    }

    public final void q() {
        bj6 bj6Var = this.w;
        int i = xrb.y6;
        vsb.X(bj6Var, i, null);
        this.w.setTag(R.id.color_key_tag, Integer.valueOf(i));
        try {
            synchronized (this.P) {
                Timer timer = this.O;
                if (timer != null) {
                    timer.cancel();
                    this.O = null;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void r(boolean z) {
        l7 l7Var = this.c;
        if (this.b0.getParentActivity() == null) {
            return;
        }
        try {
            l7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(xd6.M0(!z2 ? 2131745676 : 2131745684, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(xd6.M0(!z2 ? 2131745674 : 2131745682, null));
        }
        if (!this.y && !this.E) {
            hl.B3(this.a0, l7Var, null);
            hl.B3(this.a0, textView, null);
        }
        ai6 ai6Var = this.W;
        hl.r(ai6Var);
        n(true);
        hl.e3(ai6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // xqa, qrb
    public final void updateColors() {
        int i = xrb.G6;
        ak6 ak6Var = this.b0;
        this.n.setTextColor(ak6Var.getThemedColor(i));
        this.r.setTextColor(ak6Var.getThemedColor(xrb.D6));
        int themedColor = ak6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(ak6Var.getThemedColor(xrb.l6));
        l7Var.setHintTextColor(ak6Var.getThemedColor(xrb.H6));
        this.b.f();
    }
}
