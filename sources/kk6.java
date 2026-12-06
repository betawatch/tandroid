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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kk6 extends qua {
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
    public final ik6 V;
    public final ik6 W;
    public final byte a;
    public float a0;
    public final x08 b;
    public final /* synthetic */ im6 b0;
    public final n7 c;
    public final lj6 d;
    public final TextView e;
    public final TextView f;
    public final g99 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final jl6 w;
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
    public kk6(im6 im6Var, Context context, int i) {
        super(context);
        boolean z;
        nvb nvbVar;
        nvb nvbVar2;
        nvb nvbVar3;
        this.b0 = im6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new ik6(this, (byte) 1);
        this.W = new ik6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        g99 g99Var = new g99(context);
        this.h = g99Var;
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        g99Var.f(R.raw.bubble, 95, 95, null);
        if (!ul.O1()) {
            Point point = ul.q;
            if (point.x <= point.y || ul.Q1()) {
                z = false;
                g99Var.setVisibility(!z ? 8 : 0);
                addView(g99Var, n0f.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(ul.o());
                textView.setLineSpacing(ul.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(fg6.M0(z2 ? 2131745623 : 2131745631, null));
                addView(textView, n0f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(ul.M(2.0f), 1.0f);
                addView(textView2, n0f.t(-2, -2, 1, 8, 5, 8, 16));
                x08 x08Var = new x08(context, null);
                this.b = x08Var;
                x08Var.setText(fg6.M0(z2 ? 2131745630 : 2131745638, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(ul.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(fg6.M0(z2 ? 2131745626 : 2131745634, null));
                n7Var.addTextChangedListener(new ui(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!fg6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new xt0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(ul.o());
                textView3.setText(fg6.M0(2131747110, null));
                textView3.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = svb.o6;
                nvbVar = ((e) im6Var).resourceProvider;
                int w0 = svb.w0(i2, nvbVar);
                nvbVar2 = ((e) im6Var).resourceProvider;
                qwb.X(textView3, i2, nvbVar2);
                int M = ul.M(6.0f);
                int r1 = svb.r1(0.12f, w0);
                int r12 = svb.r1(0.15f, w0);
                kg0 i0 = svb.i0(M, M, M, M, r1, r12, r12);
                mwb K = qwb.K(0.12f, i2);
                mwb K2 = qwb.K(0.15f, i2);
                nvbVar3 = ((e) im6Var).resourceProvider;
                textView3.setBackground(i0);
                qwb.j(textView3, i0, K, K2, nvbVar3);
                b7f.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(ul.M(16.0f), ul.M(13.34f), ul.M(16.0f), ul.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: jk6
                    public final /* synthetic */ kk6 b;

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
                        final kk6 kk6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = kk6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) kk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(kk6Var.getContext());
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    kk6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                kk6Var.p(true);
                                break;
                            case 1:
                                kk6Var.c(true);
                                break;
                            default:
                                im6 im6Var2 = kk6Var.b0;
                                jl6 jl6Var = kk6Var.w;
                                if (kk6Var.Q <= 0 || kk6Var.O == null) {
                                    Bundle bundle = kk6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = kk6Var.U) != null) {
                                        im6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = kk6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                ul.A3(false);
                                                if (!kk6Var.S && !kk6Var.N && !im6Var2.r0) {
                                                    kk6Var.N = true;
                                                    jl6Var.invalidate();
                                                    qwb.X(jl6Var, svb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", kk6Var.K);
                                                    bundle2.putString("ephone", kk6Var.J);
                                                    bundle2.putString("phoneFormated", kk6Var.H);
                                                    kk6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = kk6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = kk6Var.I;
                                                    i4 = ((e) im6Var2).currentAccount;
                                                    im6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: fk6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            kk6 kk6Var2 = kk6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    ul.e3(new hk6(kk6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    ul.e3(new hk6(kk6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            kk6Var.N = true;
                                            jl6Var.invalidate();
                                            qwb.X(jl6Var, svb.I6, null);
                                            jl6Var.setTextSize(1, 15.0f);
                                            int i6 = kk6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                jl6Var.setText(fg6.M0(2131752571, null));
                                            } else {
                                                jl6Var.setText(fg6.M0(2131745250, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", kk6Var.K);
                                            bundle3.putString("ephone", kk6Var.J);
                                            bundle3.putString("phoneFormated", kk6Var.H);
                                            bundle3.putInt("prevType", kk6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = kk6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = kk6Var.I;
                                            i3 = ((e) im6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: fk6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    kk6 kk6Var2 = kk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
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
                x08Var.addView(n7Var, n0f.d(-1, -2.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                x08Var.e(n7Var);
                x08Var.addView(textView3, n0f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(x08Var, n0f.r(-1, -2, 1));
                addView(linearLayout, n0f.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, (byte) 13));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, n0f.o(-1, -2));
                lj6 lj6Var = new lj6(im6Var, context);
                this.d = lj6Var;
                int i3 = svb.I6;
                qwb.G(lj6Var, i3, null);
                qwb.X(lj6Var, i3, im6Var.getResourceProvider());
                lj6Var.setTextSize(1, 14.0f);
                lj6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                lj6Var.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
                lj6Var.setOnClickListener(new View.OnClickListener(this) { // from class: jk6
                    public final /* synthetic */ kk6 b;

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
                        final kk6 kk6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = kk6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) kk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(kk6Var.getContext());
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    kk6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                kk6Var.p(true);
                                break;
                            case 1:
                                kk6Var.c(true);
                                break;
                            default:
                                im6 im6Var2 = kk6Var.b0;
                                jl6 jl6Var = kk6Var.w;
                                if (kk6Var.Q <= 0 || kk6Var.O == null) {
                                    Bundle bundle = kk6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = kk6Var.U) != null) {
                                        im6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = kk6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                ul.A3(false);
                                                if (!kk6Var.S && !kk6Var.N && !im6Var2.r0) {
                                                    kk6Var.N = true;
                                                    jl6Var.invalidate();
                                                    qwb.X(jl6Var, svb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", kk6Var.K);
                                                    bundle2.putString("ephone", kk6Var.J);
                                                    bundle2.putString("phoneFormated", kk6Var.H);
                                                    kk6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = kk6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = kk6Var.I;
                                                    i4 = ((e) im6Var2).currentAccount;
                                                    im6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: fk6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            kk6 kk6Var2 = kk6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            kk6Var.N = true;
                                            jl6Var.invalidate();
                                            qwb.X(jl6Var, svb.I6, null);
                                            jl6Var.setTextSize(1, 15.0f);
                                            int i6 = kk6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                jl6Var.setText(fg6.M0(2131752571, null));
                                            } else {
                                                jl6Var.setText(fg6.M0(2131745250, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", kk6Var.K);
                                            bundle3.putString("ephone", kk6Var.J);
                                            bundle3.putString("phoneFormated", kk6Var.H);
                                            bundle3.putInt("prevType", kk6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = kk6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = kk6Var.I;
                                            i32 = ((e) im6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: fk6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    kk6 kk6Var2 = kk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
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
                addView(lj6Var, n0f.t(-2, -2, 1, 0, 18, 0, 0));
                lj6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(fg6.M0(z2 ? 2131745627 : 2131745635, null));
                qwb.X(textView4, svb.p7, im6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, n0f.d(-1, -2.0f, yt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-ul.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(fg6.M0(z2 ? 2131745625 : 2131745633, null));
                qwb.X(textView5, svb.y6, im6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, n0f.d(-1, -2.0f, yt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                jl6 jl6Var = new jl6(this, context);
                this.w = jl6Var;
                qwb.G(jl6Var, i3, null);
                jl6Var.setLineSpacing(ul.M(2.0f), 1.0f);
                jl6Var.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
                jl6Var.setTextSize(1, 15.0f);
                jl6Var.setGravity(19);
                final byte b3 = 2;
                jl6Var.setOnClickListener(new View.OnClickListener(this) { // from class: jk6
                    public final /* synthetic */ kk6 b;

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
                        final kk6 kk6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                n7 n7Var2 = kk6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) kk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(kk6Var.getContext());
                                } catch (Exception e) {
                                    if4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    kk6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                kk6Var.p(true);
                                break;
                            case 1:
                                kk6Var.c(true);
                                break;
                            default:
                                im6 im6Var2 = kk6Var.b0;
                                jl6 jl6Var2 = kk6Var.w;
                                if (kk6Var.Q <= 0 || kk6Var.O == null) {
                                    Bundle bundle = kk6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = kk6Var.U) != null) {
                                        im6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = kk6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                ul.A3(false);
                                                if (!kk6Var.S && !kk6Var.N && !im6Var2.r0) {
                                                    kk6Var.N = true;
                                                    jl6Var2.invalidate();
                                                    qwb.X(jl6Var2, svb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", kk6Var.K);
                                                    bundle2.putString("ephone", kk6Var.J);
                                                    bundle2.putString("phoneFormated", kk6Var.H);
                                                    kk6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = kk6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = kk6Var.I;
                                                    i4 = ((e) im6Var2).currentAccount;
                                                    im6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: fk6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            kk6 kk6Var2 = kk6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            kk6Var.N = true;
                                            jl6Var2.invalidate();
                                            qwb.X(jl6Var2, svb.I6, null);
                                            jl6Var2.setTextSize(1, 15.0f);
                                            int i6 = kk6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                jl6Var2.setText(fg6.M0(2131752571, null));
                                            } else {
                                                jl6Var2.setText(fg6.M0(2131745250, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", kk6Var.K);
                                            bundle3.putString("ephone", kk6Var.J);
                                            bundle3.putString("phoneFormated", kk6Var.H);
                                            bundle3.putInt("prevType", kk6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = kk6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = kk6Var.I;
                                            i32 = ((e) im6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: fk6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    kk6 kk6Var2 = kk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(jl6Var, n0f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, n0f.r(-1, -1, 80));
                ou9.e(jl6Var);
            }
        }
        z = true;
        g99Var.setVisibility(!z ? 8 : 0);
        addView(g99Var, n0f.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(ul.o());
        textView6.setLineSpacing(ul.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(fg6.M0(z2 ? 2131745623 : 2131745631, null));
        addView(textView6, n0f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView22, n0f.t(-2, -2, 1, 8, 5, 8, 16));
        x08 x08Var2 = new x08(context, null);
        this.b = x08Var2;
        x08Var2.setText(fg6.M0(z2 ? 2131745630 : 2131745638, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(ul.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(fg6.M0(z2 ? 2131745626 : 2131745634, null));
        n7Var2.addTextChangedListener(new ui(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!fg6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new xt0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(ul.o());
        textView32.setText(fg6.M0(2131747110, null));
        textView32.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = svb.o6;
        nvbVar = ((e) im6Var).resourceProvider;
        int w02 = svb.w0(i22, nvbVar);
        nvbVar2 = ((e) im6Var).resourceProvider;
        qwb.X(textView32, i22, nvbVar2);
        int M2 = ul.M(6.0f);
        int r13 = svb.r1(0.12f, w02);
        int r122 = svb.r1(0.15f, w02);
        kg0 i02 = svb.i0(M2, M2, M2, M2, r13, r122, r122);
        mwb K3 = qwb.K(0.12f, i22);
        mwb K22 = qwb.K(0.15f, i22);
        nvbVar3 = ((e) im6Var).resourceProvider;
        textView32.setBackground(i02);
        qwb.j(textView32, i02, K3, K22, nvbVar3);
        b7f.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(ul.M(16.0f), ul.M(13.34f), ul.M(16.0f), ul.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: jk6
            public final /* synthetic */ kk6 b;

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
                final kk6 kk6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = kk6Var.c;
                        try {
                            charSequence = ((ClipboardManager) kk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(kk6Var.getContext());
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            kk6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        kk6Var.p(true);
                        break;
                    case 1:
                        kk6Var.c(true);
                        break;
                    default:
                        im6 im6Var2 = kk6Var.b0;
                        jl6 jl6Var2 = kk6Var.w;
                        if (kk6Var.Q <= 0 || kk6Var.O == null) {
                            Bundle bundle = kk6Var.T;
                            if (bundle != null && (tL_auth_sentCode = kk6Var.U) != null) {
                                im6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = kk6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        ul.A3(false);
                                        if (!kk6Var.S && !kk6Var.N && !im6Var2.r0) {
                                            kk6Var.N = true;
                                            jl6Var2.invalidate();
                                            qwb.X(jl6Var2, svb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", kk6Var.K);
                                            bundle2.putString("ephone", kk6Var.J);
                                            bundle2.putString("phoneFormated", kk6Var.H);
                                            kk6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = kk6Var.H;
                                            tL_auth_resendCode.phone_code_hash = kk6Var.I;
                                            i4 = ((e) im6Var2).currentAccount;
                                            im6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: fk6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    kk6 kk6Var2 = kk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    kk6Var.N = true;
                                    jl6Var2.invalidate();
                                    qwb.X(jl6Var2, svb.I6, null);
                                    jl6Var2.setTextSize(1, 15.0f);
                                    int i6 = kk6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        jl6Var2.setText(fg6.M0(2131752571, null));
                                    } else {
                                        jl6Var2.setText(fg6.M0(2131745250, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", kk6Var.K);
                                    bundle3.putString("ephone", kk6Var.J);
                                    bundle3.putString("phoneFormated", kk6Var.H);
                                    bundle3.putInt("prevType", kk6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = kk6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = kk6Var.I;
                                    i32 = ((e) im6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: fk6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            kk6 kk6Var2 = kk6Var;
                                            switch (b6) {
                                                case 0:
                                                    ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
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
        x08Var2.addView(n7Var2, n0f.d(-1, -2.0f, yt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        x08Var2.e(n7Var2);
        x08Var2.addView(textView32, n0f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(x08Var2, n0f.r(-1, -2, 1));
        addView(linearLayout2, n0f.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, (byte) 13));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, n0f.o(-1, -2));
        lj6 lj6Var2 = new lj6(im6Var, context);
        this.d = lj6Var2;
        int i32 = svb.I6;
        qwb.G(lj6Var2, i32, null);
        qwb.X(lj6Var2, i32, im6Var.getResourceProvider());
        lj6Var2.setTextSize(1, 14.0f);
        lj6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
        lj6Var2.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
        lj6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: jk6
            public final /* synthetic */ kk6 b;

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
                final kk6 kk6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = kk6Var.c;
                        try {
                            charSequence = ((ClipboardManager) kk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(kk6Var.getContext());
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            kk6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        kk6Var.p(true);
                        break;
                    case 1:
                        kk6Var.c(true);
                        break;
                    default:
                        im6 im6Var2 = kk6Var.b0;
                        jl6 jl6Var2 = kk6Var.w;
                        if (kk6Var.Q <= 0 || kk6Var.O == null) {
                            Bundle bundle = kk6Var.T;
                            if (bundle != null && (tL_auth_sentCode = kk6Var.U) != null) {
                                im6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = kk6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        ul.A3(false);
                                        if (!kk6Var.S && !kk6Var.N && !im6Var2.r0) {
                                            kk6Var.N = true;
                                            jl6Var2.invalidate();
                                            qwb.X(jl6Var2, svb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", kk6Var.K);
                                            bundle2.putString("ephone", kk6Var.J);
                                            bundle2.putString("phoneFormated", kk6Var.H);
                                            kk6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = kk6Var.H;
                                            tL_auth_resendCode.phone_code_hash = kk6Var.I;
                                            i4 = ((e) im6Var2).currentAccount;
                                            im6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: fk6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    kk6 kk6Var2 = kk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    kk6Var.N = true;
                                    jl6Var2.invalidate();
                                    qwb.X(jl6Var2, svb.I6, null);
                                    jl6Var2.setTextSize(1, 15.0f);
                                    int i6 = kk6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        jl6Var2.setText(fg6.M0(2131752571, null));
                                    } else {
                                        jl6Var2.setText(fg6.M0(2131745250, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", kk6Var.K);
                                    bundle3.putString("ephone", kk6Var.J);
                                    bundle3.putString("phoneFormated", kk6Var.H);
                                    bundle3.putInt("prevType", kk6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = kk6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = kk6Var.I;
                                    i322 = ((e) im6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: fk6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            kk6 kk6Var2 = kk6Var;
                                            switch (b6) {
                                                case 0:
                                                    ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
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
        addView(lj6Var2, n0f.t(-2, -2, 1, 0, 18, 0, 0));
        lj6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(fg6.M0(z2 ? 2131745627 : 2131745635, null));
        qwb.X(textView42, svb.p7, im6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, n0f.d(-1, -2.0f, yt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-ul.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(fg6.M0(z2 ? 2131745625 : 2131745633, null));
        qwb.X(textView52, svb.y6, im6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, n0f.d(-1, -2.0f, yt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        jl6 jl6Var2 = new jl6(this, context);
        this.w = jl6Var2;
        qwb.G(jl6Var2, i32, null);
        jl6Var2.setLineSpacing(ul.M(2.0f), 1.0f);
        jl6Var2.setPadding(ul.M(14.0f), ul.M(8.0f), ul.M(14.0f), ul.M(16.0f));
        jl6Var2.setTextSize(1, 15.0f);
        jl6Var2.setGravity(19);
        final byte b32 = 2;
        jl6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: jk6
            public final /* synthetic */ kk6 b;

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
                final kk6 kk6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        n7 n7Var22 = kk6Var.c;
                        try {
                            charSequence = ((ClipboardManager) kk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(kk6Var.getContext());
                        } catch (Exception e) {
                            if4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            kk6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        kk6Var.p(true);
                        break;
                    case 1:
                        kk6Var.c(true);
                        break;
                    default:
                        im6 im6Var2 = kk6Var.b0;
                        jl6 jl6Var22 = kk6Var.w;
                        if (kk6Var.Q <= 0 || kk6Var.O == null) {
                            Bundle bundle = kk6Var.T;
                            if (bundle != null && (tL_auth_sentCode = kk6Var.U) != null) {
                                im6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = kk6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        ul.A3(false);
                                        if (!kk6Var.S && !kk6Var.N && !im6Var2.r0) {
                                            kk6Var.N = true;
                                            jl6Var22.invalidate();
                                            qwb.X(jl6Var22, svb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", kk6Var.K);
                                            bundle2.putString("ephone", kk6Var.J);
                                            bundle2.putString("phoneFormated", kk6Var.H);
                                            kk6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = kk6Var.H;
                                            tL_auth_resendCode.phone_code_hash = kk6Var.I;
                                            i4 = ((e) im6Var2).currentAccount;
                                            im6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: fk6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    kk6 kk6Var2 = kk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    kk6Var.N = true;
                                    jl6Var22.invalidate();
                                    qwb.X(jl6Var22, svb.I6, null);
                                    jl6Var22.setTextSize(1, 15.0f);
                                    int i6 = kk6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        jl6Var22.setText(fg6.M0(2131752571, null));
                                    } else {
                                        jl6Var22.setText(fg6.M0(2131745250, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", kk6Var.K);
                                    bundle3.putString("ephone", kk6Var.J);
                                    bundle3.putString("phoneFormated", kk6Var.H);
                                    bundle3.putInt("prevType", kk6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = kk6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = kk6Var.I;
                                    i322 = ((e) im6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: fk6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            kk6 kk6Var2 = kk6Var;
                                            switch (b6) {
                                                case 0:
                                                    ul.e3(new hk6(kk6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    ul.e3(new hk6(kk6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(jl6Var2, n0f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, n0f.r(-1, -1, 80));
        ou9.e(jl6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // qua
    public final boolean b() {
        return true;
    }

    @Override // qua
    public final boolean c(boolean z) {
        im6 im6Var = this.b0;
        im6Var.y1(true, true);
        int i = this.G;
        if (i != 0) {
            im6Var.J1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // qua
    public final void d() {
        this.S = false;
    }

    @Override // qua
    public final void g() {
        ul.r(this.V);
    }

    @Override // qua
    public String getHeaderName() {
        return fg6.M0(2131748010, "NewPassword");
    }

    @Override // qua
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
        im6 im6Var = this.b0;
        im6Var.B1(im6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new ek6(this, tL_auth_signIn, (byte) 0), 10), true);
        im6Var.K1(true, true);
    }

    @Override // qua
    public final void i() {
        p(true);
    }

    @Override // qua
    public final void j() {
        ul.f3(new ik6(this, (byte) 3), im6.A0);
    }

    @Override // qua
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // qua
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // qua
    public final void m(Bundle bundle, boolean z) {
        jl6 jl6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            qwb.X(jl6Var, svb.I6, null);
            int i = this.F;
            jl6Var.setText(ul.G2(fg6.M0(i == 17 ? 2131745722 : i == 16 ? 2131745720 : i == 3 ? 2131745719 : 2131745721, null), true, ul.M(1.0f), ul.M(1.0f)));
            return;
        }
        n7 n7Var = this.c;
        n7Var.setText("");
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
        lj6 lj6Var = this.d;
        if (i2 == 17) {
            lj6Var.setVisibility(0);
            lj6Var.setText(ul.G2(fg6.M0(2131753739, null), true, ul.M(-1.0f), ul.M(1.0f)));
        } else if (i2 == 16) {
            lj6Var.setVisibility(0);
            lj6Var.setText(ul.G2(fg6.M0(2131753738, null), true, ul.M(-1.0f), ul.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            lj6Var.setVisibility(0);
            lj6Var.setText(ul.G2(fg6.M0(2131753740, null), true, ul.M(-1.0f), ul.M(1.0f)));
        } else {
            lj6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        im6 im6Var = this.b0;
        im6Var.r0 = false;
        jl6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + ud8.g().f(ud8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            to9.r(null, null, !z2 ? 2131745624 : 2131745632, new Object[]{str}, textView);
        } else {
            to9.r(null, null, !z2 ? 2131745628 : 2131745636, new Object[]{str, str2}, textView);
        }
        im6Var.M1(n7Var);
        n7Var.requestFocus();
        g99 g99Var = this.h;
        if (g99Var.getAnimatedDrawable() != null) {
            g99Var.getAnimatedDrawable().J(0, false, false);
        }
        ul.f3(new pa6(g99Var, (byte) 10), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = svb.y6;
        qwb.X(jl6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            jl6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        qwb.X(jl6Var, i3, null);
        jl6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new ez3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * ul.M(-5.0f));
        n63 n63Var = n63.h;
        er8.t(translationY, n63Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * ul.M(this.y ? 5.0f : -5.0f)).setInterpolator(n63Var).setDuration(290L).start();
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
        ik6 ik6Var = this.V;
        ul.r(ik6Var);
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
                n63 n63Var = n63.h;
                scaleY.setInterpolator(n63Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = ul.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(n63Var).setDuration(300L).start();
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
                    f2 = ul.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        ul.f3(ik6Var, 5000L);
    }

    public final void q() {
        jl6 jl6Var = this.w;
        int i = svb.y6;
        qwb.X(jl6Var, i, null);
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
            if4.g(e, true);
        }
    }

    public final void r(boolean z) {
        n7 n7Var = this.c;
        if (this.b0.getParentActivity() == null) {
            return;
        }
        try {
            n7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(fg6.M0(!z2 ? 2131745629 : 2131745637, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(fg6.M0(!z2 ? 2131745627 : 2131745635, null));
        }
        if (!this.y && !this.E) {
            ul.C3(this.a0, n7Var, null);
            ul.C3(this.a0, textView, null);
        }
        ik6 ik6Var = this.W;
        ul.r(ik6Var);
        n(true);
        ul.f3(ik6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // qua
    public final void updateColors() {
        int i = svb.G6;
        im6 im6Var = this.b0;
        this.n.setTextColor(im6Var.getThemedColor(i));
        this.r.setTextColor(im6Var.getThemedColor(svb.D6));
        int themedColor = im6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(im6Var.getThemedColor(svb.l6));
        n7Var.setHintTextColor(im6Var.getThemedColor(svb.H6));
        this.b.f();
    }
}
