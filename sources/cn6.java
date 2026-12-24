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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cn6 extends uya {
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
    public final zm6 V;
    public final zm6 W;
    public final byte a;
    public float a0;
    public final n48 b;
    public final /* synthetic */ cp6 b0;
    public final n7 c;
    public final dm6 d;
    public final TextView e;
    public final TextView f;
    public final fd9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final do6 w;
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
    public cn6(cp6 cp6Var, Context context, int i) {
        super(context);
        boolean z;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        this.b0 = cp6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new zm6(this, (byte) 1);
        this.W = new zm6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        fd9 fd9Var = new fd9(context);
        this.h = fd9Var;
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        fd9Var.f(R.raw.bubble, 95, 95, null);
        if (!bm.Q1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.S1()) {
                z = false;
                fd9Var.setVisibility(!z ? 8 : 0);
                addView(fd9Var, o6f.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(wi6.M0(z2 ? 2131745540 : 2131745548, null));
                addView(textView, o6f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView2, o6f.t(-2, -2, 1, 8, 5, 8, 16));
                n48 n48Var = new n48(context, null);
                this.b = n48Var;
                n48Var.setText(wi6.M0(z2 ? 2131745547 : 2131745555, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(bm.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(wi6.M0(z2 ? 2131745543 : 2131745551, null));
                n7Var.addTextChangedListener(new aj(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!wi6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new yt0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(bm.o());
                textView3.setText(wi6.M0(2131747028, null));
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = p0c.i6;
                k0cVar = ((e) cp6Var).resourceProvider;
                int u0 = p0c.u0(i2, k0cVar);
                k0cVar2 = ((e) cp6Var).resourceProvider;
                r1c.X(textView3, i2, k0cVar2);
                int M = bm.M(6.0f);
                int p1 = p0c.p1(0.12f, u0);
                int p12 = p0c.p1(0.15f, u0);
                tx9 h0 = p0c.h0(M, M, M, M, p1, p12, p12);
                n1c K = r1c.K(0.12f, i2);
                n1c K2 = r1c.K(0.15f, i2);
                k0cVar3 = ((e) cp6Var).resourceProvider;
                textView3.setBackground(h0);
                r1c.j(textView3, h0, K, K2, k0cVar3);
                cdf.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(bm.M(16.0f), bm.M(13.34f), bm.M(16.0f), bm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: bn6
                    public final /* synthetic */ cn6 b;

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
                        final cn6 cn6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = cn6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) cn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(cn6Var.getContext());
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    cn6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                cn6Var.p(true);
                                break;
                            case 1:
                                cn6Var.c(true);
                                break;
                            default:
                                cp6 cp6Var2 = cn6Var.b0;
                                do6 do6Var = cn6Var.w;
                                if (cn6Var.Q <= 0 || cn6Var.O == null) {
                                    Bundle bundle = cn6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = cn6Var.U) != null) {
                                        cp6Var2.y1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = cn6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.C3(false);
                                                if (!cn6Var.S && !cn6Var.N && !cp6Var2.u0) {
                                                    cn6Var.N = true;
                                                    do6Var.invalidate();
                                                    r1c.X(do6Var, p0c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", cn6Var.K);
                                                    bundle2.putString("ephone", cn6Var.J);
                                                    bundle2.putString("phoneFormated", cn6Var.H);
                                                    cn6Var.S = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = cn6Var.H;
                                                    tLMethod_auth_resendCode.phone_code_hash = cn6Var.I;
                                                    i4 = ((e) cp6Var2).currentAccount;
                                                    cp6Var2.K1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ym6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            cn6 cn6Var2 = cn6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.g3(new an6(cn6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.g3(new an6(cn6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            cn6Var.N = true;
                                            do6Var.invalidate();
                                            r1c.X(do6Var, p0c.C6, null);
                                            do6Var.setTextSize(1, 15.0f);
                                            int i6 = cn6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                do6Var.setText(wi6.M0(2131752572, null));
                                            } else {
                                                do6Var.setText(wi6.M0(2131745161, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", cn6Var.K);
                                            bundle3.putString("ephone", cn6Var.J);
                                            bundle3.putString("phoneFormated", cn6Var.H);
                                            bundle3.putInt("prevType", cn6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = cn6Var.H;
                                            tLMethod_auth_resendCode2.phone_code_hash = cn6Var.I;
                                            i3 = ((e) cp6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ym6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    cn6 cn6Var2 = cn6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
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
                n48Var.addView(n7Var, o6f.d(-1, -2.0f, xw7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                n48Var.e(n7Var);
                n48Var.addView(textView3, o6f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(n48Var, o6f.r(-1, -2, 1));
                addView(linearLayout, o6f.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, o6f.o(-1, -2));
                dm6 dm6Var = new dm6(cp6Var, context);
                this.d = dm6Var;
                int i3 = p0c.C6;
                r1c.G(dm6Var, i3, null);
                r1c.X(dm6Var, i3, cp6Var.getResourceProvider());
                dm6Var.setTextSize(1, 14.0f);
                dm6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                dm6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                dm6Var.setOnClickListener(new View.OnClickListener(this) { // from class: bn6
                    public final /* synthetic */ cn6 b;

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
                        final cn6 cn6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = cn6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) cn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(cn6Var.getContext());
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    cn6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                cn6Var.p(true);
                                break;
                            case 1:
                                cn6Var.c(true);
                                break;
                            default:
                                cp6 cp6Var2 = cn6Var.b0;
                                do6 do6Var = cn6Var.w;
                                if (cn6Var.Q <= 0 || cn6Var.O == null) {
                                    Bundle bundle = cn6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = cn6Var.U) != null) {
                                        cp6Var2.y1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = cn6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.C3(false);
                                                if (!cn6Var.S && !cn6Var.N && !cp6Var2.u0) {
                                                    cn6Var.N = true;
                                                    do6Var.invalidate();
                                                    r1c.X(do6Var, p0c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", cn6Var.K);
                                                    bundle2.putString("ephone", cn6Var.J);
                                                    bundle2.putString("phoneFormated", cn6Var.H);
                                                    cn6Var.S = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = cn6Var.H;
                                                    tLMethod_auth_resendCode.phone_code_hash = cn6Var.I;
                                                    i4 = ((e) cp6Var2).currentAccount;
                                                    cp6Var2.K1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ym6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            cn6 cn6Var2 = cn6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            cn6Var.N = true;
                                            do6Var.invalidate();
                                            r1c.X(do6Var, p0c.C6, null);
                                            do6Var.setTextSize(1, 15.0f);
                                            int i6 = cn6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                do6Var.setText(wi6.M0(2131752572, null));
                                            } else {
                                                do6Var.setText(wi6.M0(2131745161, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", cn6Var.K);
                                            bundle3.putString("ephone", cn6Var.J);
                                            bundle3.putString("phoneFormated", cn6Var.H);
                                            bundle3.putInt("prevType", cn6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = cn6Var.H;
                                            tLMethod_auth_resendCode2.phone_code_hash = cn6Var.I;
                                            i32 = ((e) cp6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ym6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    cn6 cn6Var2 = cn6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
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
                addView(dm6Var, o6f.t(-2, -2, 1, 0, 18, 0, 0));
                dm6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(wi6.M0(z2 ? 2131745544 : 2131745552, null));
                r1c.X(textView4, p0c.j7, cp6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, o6f.d(-1, -2.0f, xw7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-bm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(wi6.M0(z2 ? 2131745542 : 2131745550, null));
                r1c.X(textView5, p0c.s6, cp6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, o6f.d(-1, -2.0f, xw7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                do6 do6Var = new do6(this, context);
                this.w = do6Var;
                r1c.G(do6Var, i3, null);
                do6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                do6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                do6Var.setTextSize(1, 15.0f);
                do6Var.setGravity(19);
                final byte b3 = 2;
                do6Var.setOnClickListener(new View.OnClickListener(this) { // from class: bn6
                    public final /* synthetic */ cn6 b;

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
                        final cn6 cn6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                n7 n7Var2 = cn6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) cn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(cn6Var.getContext());
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    cn6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                cn6Var.p(true);
                                break;
                            case 1:
                                cn6Var.c(true);
                                break;
                            default:
                                cp6 cp6Var2 = cn6Var.b0;
                                do6 do6Var2 = cn6Var.w;
                                if (cn6Var.Q <= 0 || cn6Var.O == null) {
                                    Bundle bundle = cn6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = cn6Var.U) != null) {
                                        cp6Var2.y1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = cn6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.C3(false);
                                                if (!cn6Var.S && !cn6Var.N && !cp6Var2.u0) {
                                                    cn6Var.N = true;
                                                    do6Var2.invalidate();
                                                    r1c.X(do6Var2, p0c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", cn6Var.K);
                                                    bundle2.putString("ephone", cn6Var.J);
                                                    bundle2.putString("phoneFormated", cn6Var.H);
                                                    cn6Var.S = true;
                                                    TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                                    tLMethod_auth_resendCode.phone_number = cn6Var.H;
                                                    tLMethod_auth_resendCode.phone_code_hash = cn6Var.I;
                                                    i4 = ((e) cp6Var2).currentAccount;
                                                    cp6Var2.K1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ym6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            cn6 cn6Var2 = cn6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            cn6Var.N = true;
                                            do6Var2.invalidate();
                                            r1c.X(do6Var2, p0c.C6, null);
                                            do6Var2.setTextSize(1, 15.0f);
                                            int i6 = cn6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                do6Var2.setText(wi6.M0(2131752572, null));
                                            } else {
                                                do6Var2.setText(wi6.M0(2131745161, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", cn6Var.K);
                                            bundle3.putString("ephone", cn6Var.J);
                                            bundle3.putString("phoneFormated", cn6Var.H);
                                            bundle3.putInt("prevType", cn6Var.a);
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode2.phone_number = cn6Var.H;
                                            tLMethod_auth_resendCode2.phone_code_hash = cn6Var.I;
                                            i32 = ((e) cp6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ym6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    cn6 cn6Var2 = cn6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(do6Var, o6f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, o6f.r(-1, -1, 80));
                on9.b(do6Var);
            }
        }
        z = true;
        fd9Var.setVisibility(!z ? 8 : 0);
        addView(fd9Var, o6f.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(bm.o());
        textView6.setLineSpacing(bm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(wi6.M0(z2 ? 2131745540 : 2131745548, null));
        addView(textView6, o6f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView22, o6f.t(-2, -2, 1, 8, 5, 8, 16));
        n48 n48Var2 = new n48(context, null);
        this.b = n48Var2;
        n48Var2.setText(wi6.M0(z2 ? 2131745547 : 2131745555, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(bm.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(wi6.M0(z2 ? 2131745543 : 2131745551, null));
        n7Var2.addTextChangedListener(new aj(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!wi6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new yt0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(bm.o());
        textView32.setText(wi6.M0(2131747028, null));
        textView32.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = p0c.i6;
        k0cVar = ((e) cp6Var).resourceProvider;
        int u02 = p0c.u0(i22, k0cVar);
        k0cVar2 = ((e) cp6Var).resourceProvider;
        r1c.X(textView32, i22, k0cVar2);
        int M2 = bm.M(6.0f);
        int p13 = p0c.p1(0.12f, u02);
        int p122 = p0c.p1(0.15f, u02);
        tx9 h02 = p0c.h0(M2, M2, M2, M2, p13, p122, p122);
        n1c K3 = r1c.K(0.12f, i22);
        n1c K22 = r1c.K(0.15f, i22);
        k0cVar3 = ((e) cp6Var).resourceProvider;
        textView32.setBackground(h02);
        r1c.j(textView32, h02, K3, K22, k0cVar3);
        cdf.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(bm.M(16.0f), bm.M(13.34f), bm.M(16.0f), bm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: bn6
            public final /* synthetic */ cn6 b;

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
                final cn6 cn6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = cn6Var.c;
                        try {
                            charSequence = ((ClipboardManager) cn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(cn6Var.getContext());
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            cn6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        cn6Var.p(true);
                        break;
                    case 1:
                        cn6Var.c(true);
                        break;
                    default:
                        cp6 cp6Var2 = cn6Var.b0;
                        do6 do6Var2 = cn6Var.w;
                        if (cn6Var.Q <= 0 || cn6Var.O == null) {
                            Bundle bundle = cn6Var.T;
                            if (bundle != null && (tL_auth_sentCode = cn6Var.U) != null) {
                                cp6Var2.y1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = cn6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.C3(false);
                                        if (!cn6Var.S && !cn6Var.N && !cp6Var2.u0) {
                                            cn6Var.N = true;
                                            do6Var2.invalidate();
                                            r1c.X(do6Var2, p0c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", cn6Var.K);
                                            bundle2.putString("ephone", cn6Var.J);
                                            bundle2.putString("phoneFormated", cn6Var.H);
                                            cn6Var.S = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = cn6Var.H;
                                            tLMethod_auth_resendCode.phone_code_hash = cn6Var.I;
                                            i4 = ((e) cp6Var2).currentAccount;
                                            cp6Var2.K1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ym6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    cn6 cn6Var2 = cn6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    cn6Var.N = true;
                                    do6Var2.invalidate();
                                    r1c.X(do6Var2, p0c.C6, null);
                                    do6Var2.setTextSize(1, 15.0f);
                                    int i6 = cn6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        do6Var2.setText(wi6.M0(2131752572, null));
                                    } else {
                                        do6Var2.setText(wi6.M0(2131745161, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", cn6Var.K);
                                    bundle3.putString("ephone", cn6Var.J);
                                    bundle3.putString("phoneFormated", cn6Var.H);
                                    bundle3.putInt("prevType", cn6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = cn6Var.H;
                                    tLMethod_auth_resendCode2.phone_code_hash = cn6Var.I;
                                    i32 = ((e) cp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ym6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            cn6 cn6Var2 = cn6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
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
        n48Var2.addView(n7Var2, o6f.d(-1, -2.0f, xw7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        n48Var2.e(n7Var2);
        n48Var2.addView(textView32, o6f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(n48Var2, o6f.r(-1, -2, 1));
        addView(linearLayout2, o6f.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, o6f.o(-1, -2));
        dm6 dm6Var2 = new dm6(cp6Var, context);
        this.d = dm6Var2;
        int i32 = p0c.C6;
        r1c.G(dm6Var2, i32, null);
        r1c.X(dm6Var2, i32, cp6Var.getResourceProvider());
        dm6Var2.setTextSize(1, 14.0f);
        dm6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        dm6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        dm6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bn6
            public final /* synthetic */ cn6 b;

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
                final cn6 cn6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = cn6Var.c;
                        try {
                            charSequence = ((ClipboardManager) cn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(cn6Var.getContext());
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            cn6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        cn6Var.p(true);
                        break;
                    case 1:
                        cn6Var.c(true);
                        break;
                    default:
                        cp6 cp6Var2 = cn6Var.b0;
                        do6 do6Var2 = cn6Var.w;
                        if (cn6Var.Q <= 0 || cn6Var.O == null) {
                            Bundle bundle = cn6Var.T;
                            if (bundle != null && (tL_auth_sentCode = cn6Var.U) != null) {
                                cp6Var2.y1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = cn6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.C3(false);
                                        if (!cn6Var.S && !cn6Var.N && !cp6Var2.u0) {
                                            cn6Var.N = true;
                                            do6Var2.invalidate();
                                            r1c.X(do6Var2, p0c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", cn6Var.K);
                                            bundle2.putString("ephone", cn6Var.J);
                                            bundle2.putString("phoneFormated", cn6Var.H);
                                            cn6Var.S = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = cn6Var.H;
                                            tLMethod_auth_resendCode.phone_code_hash = cn6Var.I;
                                            i4 = ((e) cp6Var2).currentAccount;
                                            cp6Var2.K1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ym6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    cn6 cn6Var2 = cn6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    cn6Var.N = true;
                                    do6Var2.invalidate();
                                    r1c.X(do6Var2, p0c.C6, null);
                                    do6Var2.setTextSize(1, 15.0f);
                                    int i6 = cn6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        do6Var2.setText(wi6.M0(2131752572, null));
                                    } else {
                                        do6Var2.setText(wi6.M0(2131745161, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", cn6Var.K);
                                    bundle3.putString("ephone", cn6Var.J);
                                    bundle3.putString("phoneFormated", cn6Var.H);
                                    bundle3.putInt("prevType", cn6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = cn6Var.H;
                                    tLMethod_auth_resendCode2.phone_code_hash = cn6Var.I;
                                    i322 = ((e) cp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ym6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            cn6 cn6Var2 = cn6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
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
        addView(dm6Var2, o6f.t(-2, -2, 1, 0, 18, 0, 0));
        dm6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(wi6.M0(z2 ? 2131745544 : 2131745552, null));
        r1c.X(textView42, p0c.j7, cp6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, o6f.d(-1, -2.0f, xw7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-bm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(wi6.M0(z2 ? 2131745542 : 2131745550, null));
        r1c.X(textView52, p0c.s6, cp6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, o6f.d(-1, -2.0f, xw7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        do6 do6Var2 = new do6(this, context);
        this.w = do6Var2;
        r1c.G(do6Var2, i32, null);
        do6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        do6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        do6Var2.setTextSize(1, 15.0f);
        do6Var2.setGravity(19);
        final byte b32 = 2;
        do6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bn6
            public final /* synthetic */ cn6 b;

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
                final cn6 cn6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        n7 n7Var22 = cn6Var.c;
                        try {
                            charSequence = ((ClipboardManager) cn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(cn6Var.getContext());
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            cn6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        cn6Var.p(true);
                        break;
                    case 1:
                        cn6Var.c(true);
                        break;
                    default:
                        cp6 cp6Var2 = cn6Var.b0;
                        do6 do6Var22 = cn6Var.w;
                        if (cn6Var.Q <= 0 || cn6Var.O == null) {
                            Bundle bundle = cn6Var.T;
                            if (bundle != null && (tL_auth_sentCode = cn6Var.U) != null) {
                                cp6Var2.y1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = cn6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.C3(false);
                                        if (!cn6Var.S && !cn6Var.N && !cp6Var2.u0) {
                                            cn6Var.N = true;
                                            do6Var22.invalidate();
                                            r1c.X(do6Var22, p0c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", cn6Var.K);
                                            bundle2.putString("ephone", cn6Var.J);
                                            bundle2.putString("phoneFormated", cn6Var.H);
                                            cn6Var.S = true;
                                            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                                            tLMethod_auth_resendCode.phone_number = cn6Var.H;
                                            tLMethod_auth_resendCode.phone_code_hash = cn6Var.I;
                                            i4 = ((e) cp6Var2).currentAccount;
                                            cp6Var2.K1(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_resendCode, new RequestDelegate() { // from class: ym6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    cn6 cn6Var2 = cn6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    cn6Var.N = true;
                                    do6Var22.invalidate();
                                    r1c.X(do6Var22, p0c.C6, null);
                                    do6Var22.setTextSize(1, 15.0f);
                                    int i6 = cn6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        do6Var22.setText(wi6.M0(2131752572, null));
                                    } else {
                                        do6Var22.setText(wi6.M0(2131745161, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", cn6Var.K);
                                    bundle3.putString("ephone", cn6Var.J);
                                    bundle3.putString("phoneFormated", cn6Var.H);
                                    bundle3.putInt("prevType", cn6Var.a);
                                    TLMethod_auth_resendCode tLMethod_auth_resendCode2 = new TLMethod_auth_resendCode();
                                    tLMethod_auth_resendCode2.phone_number = cn6Var.H;
                                    tLMethod_auth_resendCode2.phone_code_hash = cn6Var.I;
                                    i322 = ((e) cp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tLMethod_auth_resendCode2, new RequestDelegate() { // from class: ym6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            cn6 cn6Var2 = cn6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.g3(new an6(cn6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.g3(new an6(cn6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(do6Var2, o6f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, o6f.r(-1, -1, 80));
        on9.b(do6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // uya
    public final boolean b() {
        return true;
    }

    @Override // uya
    public final boolean c(boolean z) {
        cp6 cp6Var = this.b0;
        cp6Var.H1(true, true);
        int i = this.G;
        if (i != 0) {
            cp6Var.T1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // uya
    public final void e() {
        this.S = false;
    }

    @Override // uya
    public final void g() {
        bm.r(this.V);
    }

    @Override // uya
    public String getHeaderName() {
        return wi6.M0(2131747928, "NewPassword");
    }

    @Override // uya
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
        TLMethod_auth_signIn tLMethod_auth_signIn = new TLMethod_auth_signIn();
        tLMethod_auth_signIn.phone_number = this.H;
        tLMethod_auth_signIn.phone_code = obj;
        tLMethod_auth_signIn.phone_code_hash = this.I;
        cp6 cp6Var = this.b0;
        cp6Var.K1(cp6Var.getConnectionsManager().sendRequest(tLMethod_auth_signIn, new wm6(this, tLMethod_auth_signIn, (byte) 0), 10), true);
        cp6Var.U1(true, true);
    }

    @Override // uya
    public final void i() {
        p(true);
    }

    @Override // uya
    public final void j() {
        bm.h3(new zm6(this, (byte) 3), cp6.D0);
    }

    @Override // uya
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // uya
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // uya
    public final void m(Bundle bundle, boolean z) {
        do6 do6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            r1c.X(do6Var, p0c.C6, null);
            int i = this.F;
            do6Var.setText(bm.I2(wi6.M0(i == 17 ? 2131745639 : i == 16 ? 2131745637 : i == 3 ? 2131745636 : 2131745638, null), true, bm.M(1.0f), bm.M(1.0f)));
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
        dm6 dm6Var = this.d;
        if (i2 == 17) {
            dm6Var.setVisibility(0);
            dm6Var.setText(bm.I2(wi6.M0(2131753740, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i2 == 16) {
            dm6Var.setVisibility(0);
            dm6Var.setText(bm.I2(wi6.M0(2131753739, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            dm6Var.setVisibility(0);
            dm6Var.setText(bm.I2(wi6.M0(2131753741, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else {
            dm6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        cp6 cp6Var = this.b0;
        cp6Var.u0 = false;
        do6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + mh8.g().f(mh8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            nu9.r(null, null, !z2 ? 2131745541 : 2131745549, new Object[]{str}, textView);
        } else {
            nu9.r(null, null, !z2 ? 2131745545 : 2131745553, new Object[]{str, str2}, textView);
        }
        cp6Var.W1(n7Var);
        n7Var.requestFocus();
        fd9 fd9Var = this.h;
        if (fd9Var.getAnimatedDrawable() != null) {
            fd9Var.getAnimatedDrawable().J(0, false, false);
        }
        bm.h3(new v86(fd9Var, (byte) 12), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = p0c.s6;
        r1c.X(do6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            do6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        r1c.X(do6Var, i3, null);
        do6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new xz3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * bm.M(-5.0f));
        a73 a73Var = a73.h;
        vu8.u(translationY, a73Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * bm.M(this.y ? 5.0f : -5.0f)).setInterpolator(a73Var).setDuration(290L).start();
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
        zm6 zm6Var = this.V;
        bm.r(zm6Var);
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
                a73 a73Var = a73.h;
                scaleY.setInterpolator(a73Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = bm.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(a73Var).setDuration(300L).start();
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
                    f2 = bm.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        bm.h3(zm6Var, 5000L);
    }

    public final void q() {
        do6 do6Var = this.w;
        int i = p0c.s6;
        r1c.X(do6Var, i, null);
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
            zf4.g(e, true);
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
            textView.setText(wi6.M0(!z2 ? 2131745546 : 2131745554, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(wi6.M0(!z2 ? 2131745544 : 2131745552, null));
        }
        if (!this.y && !this.E) {
            bm.E3(this.a0, n7Var, null);
            bm.E3(this.a0, textView, null);
        }
        zm6 zm6Var = this.W;
        bm.r(zm6Var);
        n(true);
        bm.h3(zm6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // uya
    public final void updateColors() {
        int i = p0c.A6;
        cp6 cp6Var = this.b0;
        this.n.setTextColor(cp6Var.getThemedColor(i));
        this.r.setTextColor(cp6Var.getThemedColor(p0c.x6));
        int themedColor = cp6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(cp6Var.getThemedColor(p0c.f6));
        n7Var.setHintTextColor(cp6Var.getThemedColor(p0c.B6));
        this.b.f();
    }
}
