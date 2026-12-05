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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fk6 extends hua {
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
    public final dk6 V;
    public final dk6 W;
    public final byte a;
    public float a0;
    public final q08 b;
    public final /* synthetic */ dm6 b0;
    public final m7 c;
    public final gj6 d;
    public final TextView e;
    public final TextView f;
    public final x89 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final el6 w;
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
    public fk6(dm6 dm6Var, Context context, int i) {
        super(context);
        boolean z;
        hvb hvbVar;
        hvb hvbVar2;
        hvb hvbVar3;
        this.b0 = dm6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new dk6(this, (byte) 1);
        this.W = new dk6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        x89 x89Var = new x89(context);
        this.h = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        x89Var.f(R.raw.bubble, 95, 95, null);
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                z = false;
                x89Var.setVisibility(!z ? 8 : 0);
                addView(x89Var, j0f.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pl.o());
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(ag6.M0(z2 ? 2131745622 : 2131745630, null));
                addView(textView, j0f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView2, j0f.t(-2, -2, 1, 8, 5, 8, 16));
                q08 q08Var = new q08(context, null);
                this.b = q08Var;
                q08Var.setText(ag6.M0(z2 ? 2131745629 : 2131745637, null));
                m7 m7Var = new m7((byte) 4, context, this);
                this.c = m7Var;
                m7Var.setSingleLine();
                m7Var.setLines(1);
                m7Var.setCursorSize(pl.M(20.0f));
                m7Var.setCursorWidth(1.5f);
                m7Var.setImeOptions(268435461);
                m7Var.setTextSize(1, 18.0f);
                m7Var.setMaxLines(1);
                m7Var.setBackground(null);
                m7Var.setHint(ag6.M0(z2 ? 2131745625 : 2131745633, null));
                m7Var.addTextChangedListener(new oi(this));
                m7Var.setEllipsizeByGradient(true);
                m7Var.setInputType(1);
                m7Var.setTypeface(Typeface.DEFAULT);
                m7Var.setGravity(!ag6.a0 ? 5 : 3);
                m7Var.setOnFocusChangeListener(new st0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(pl.o());
                textView3.setText(ag6.M0(2131747109, null));
                textView3.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = lvb.o6;
                hvbVar = ((e) dm6Var).resourceProvider;
                int v0 = lvb.v0(i2, hvbVar);
                hvbVar2 = ((e) dm6Var).resourceProvider;
                jwb.X(textView3, i2, hvbVar2);
                int M = pl.M(6.0f);
                int p1 = lvb.p1(0.12f, v0);
                int p12 = lvb.p1(0.15f, v0);
                fg0 i0 = lvb.i0(M, M, M, M, p1, p12, p12);
                fwb K = jwb.K(0.12f, i2);
                fwb K2 = jwb.K(0.15f, i2);
                hvbVar3 = ((e) dm6Var).resourceProvider;
                textView3.setBackground(i0);
                jwb.j(textView3, i0, K, K2, hvbVar3);
                x6f.b(textView3, 0.1f, 1.5f);
                m7Var.setPadding(pl.M(16.0f), pl.M(13.34f), pl.M(16.0f), pl.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: ek6
                    public final /* synthetic */ fk6 b;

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
                        final fk6 fk6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                m7 m7Var2 = fk6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) fk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fk6Var.getContext());
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = m7Var2.getText();
                                    fk6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, m7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, m7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                fk6Var.p(true);
                                break;
                            case 1:
                                fk6Var.c(true);
                                break;
                            default:
                                dm6 dm6Var2 = fk6Var.b0;
                                el6 el6Var = fk6Var.w;
                                if (fk6Var.Q <= 0 || fk6Var.O == null) {
                                    Bundle bundle = fk6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = fk6Var.U) != null) {
                                        dm6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = fk6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pl.A3(false);
                                                if (!fk6Var.S && !fk6Var.N && !dm6Var2.r0) {
                                                    fk6Var.N = true;
                                                    el6Var.invalidate();
                                                    jwb.X(el6Var, lvb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", fk6Var.K);
                                                    bundle2.putString("ephone", fk6Var.J);
                                                    bundle2.putString("phoneFormated", fk6Var.H);
                                                    fk6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = fk6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = fk6Var.I;
                                                    i4 = ((e) dm6Var2).currentAccount;
                                                    dm6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: ak6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            fk6 fk6Var2 = fk6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    pl.e3(new ck6(fk6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    pl.e3(new ck6(fk6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            fk6Var.N = true;
                                            el6Var.invalidate();
                                            jwb.X(el6Var, lvb.I6, null);
                                            el6Var.setTextSize(1, 15.0f);
                                            int i6 = fk6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                el6Var.setText(ag6.M0(2131752570, null));
                                            } else {
                                                el6Var.setText(ag6.M0(2131745249, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", fk6Var.K);
                                            bundle3.putString("ephone", fk6Var.J);
                                            bundle3.putString("phoneFormated", fk6Var.H);
                                            bundle3.putInt("prevType", fk6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = fk6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = fk6Var.I;
                                            i3 = ((e) dm6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: ak6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    fk6 fk6Var2 = fk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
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
                q08Var.addView(m7Var, j0f.d(-1, -2.0f, rt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                q08Var.e(m7Var);
                q08Var.addView(textView3, j0f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(q08Var, j0f.r(-1, -2, 1));
                addView(linearLayout, j0f.t(-1, -2, 1, 16, 3, 16, 0));
                m7Var.setOnEditorActionListener(new s6(this, (byte) 13));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, j0f.o(-1, -2));
                gj6 gj6Var = new gj6(dm6Var, context);
                this.d = gj6Var;
                int i3 = lvb.I6;
                jwb.G(gj6Var, i3, null);
                jwb.X(gj6Var, i3, dm6Var.getResourceProvider());
                gj6Var.setTextSize(1, 14.0f);
                gj6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                gj6Var.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
                gj6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ek6
                    public final /* synthetic */ fk6 b;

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
                        final fk6 fk6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                m7 m7Var2 = fk6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) fk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fk6Var.getContext());
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = m7Var2.getText();
                                    fk6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, m7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, m7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                fk6Var.p(true);
                                break;
                            case 1:
                                fk6Var.c(true);
                                break;
                            default:
                                dm6 dm6Var2 = fk6Var.b0;
                                el6 el6Var = fk6Var.w;
                                if (fk6Var.Q <= 0 || fk6Var.O == null) {
                                    Bundle bundle = fk6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = fk6Var.U) != null) {
                                        dm6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = fk6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pl.A3(false);
                                                if (!fk6Var.S && !fk6Var.N && !dm6Var2.r0) {
                                                    fk6Var.N = true;
                                                    el6Var.invalidate();
                                                    jwb.X(el6Var, lvb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", fk6Var.K);
                                                    bundle2.putString("ephone", fk6Var.J);
                                                    bundle2.putString("phoneFormated", fk6Var.H);
                                                    fk6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = fk6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = fk6Var.I;
                                                    i4 = ((e) dm6Var2).currentAccount;
                                                    dm6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: ak6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            fk6 fk6Var2 = fk6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            fk6Var.N = true;
                                            el6Var.invalidate();
                                            jwb.X(el6Var, lvb.I6, null);
                                            el6Var.setTextSize(1, 15.0f);
                                            int i6 = fk6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                el6Var.setText(ag6.M0(2131752570, null));
                                            } else {
                                                el6Var.setText(ag6.M0(2131745249, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", fk6Var.K);
                                            bundle3.putString("ephone", fk6Var.J);
                                            bundle3.putString("phoneFormated", fk6Var.H);
                                            bundle3.putInt("prevType", fk6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = fk6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = fk6Var.I;
                                            i32 = ((e) dm6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: ak6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    fk6 fk6Var2 = fk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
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
                addView(gj6Var, j0f.t(-2, -2, 1, 0, 18, 0, 0));
                gj6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(ag6.M0(z2 ? 2131745626 : 2131745634, null));
                jwb.X(textView4, lvb.p7, dm6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, j0f.d(-1, -2.0f, rt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-pl.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(ag6.M0(z2 ? 2131745624 : 2131745632, null));
                jwb.X(textView5, lvb.y6, dm6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, j0f.d(-1, -2.0f, rt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                el6 el6Var = new el6(this, context);
                this.w = el6Var;
                jwb.G(el6Var, i3, null);
                el6Var.setLineSpacing(pl.M(2.0f), 1.0f);
                el6Var.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
                el6Var.setTextSize(1, 15.0f);
                el6Var.setGravity(19);
                final byte b3 = 2;
                el6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ek6
                    public final /* synthetic */ fk6 b;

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
                        final fk6 fk6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                m7 m7Var2 = fk6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) fk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fk6Var.getContext());
                                } catch (Exception e) {
                                    ef4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = m7Var2.getText();
                                    fk6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, m7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, m7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                fk6Var.p(true);
                                break;
                            case 1:
                                fk6Var.c(true);
                                break;
                            default:
                                dm6 dm6Var2 = fk6Var.b0;
                                el6 el6Var2 = fk6Var.w;
                                if (fk6Var.Q <= 0 || fk6Var.O == null) {
                                    Bundle bundle = fk6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = fk6Var.U) != null) {
                                        dm6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = fk6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pl.A3(false);
                                                if (!fk6Var.S && !fk6Var.N && !dm6Var2.r0) {
                                                    fk6Var.N = true;
                                                    el6Var2.invalidate();
                                                    jwb.X(el6Var2, lvb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", fk6Var.K);
                                                    bundle2.putString("ephone", fk6Var.J);
                                                    bundle2.putString("phoneFormated", fk6Var.H);
                                                    fk6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = fk6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = fk6Var.I;
                                                    i4 = ((e) dm6Var2).currentAccount;
                                                    dm6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: ak6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            fk6 fk6Var2 = fk6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            fk6Var.N = true;
                                            el6Var2.invalidate();
                                            jwb.X(el6Var2, lvb.I6, null);
                                            el6Var2.setTextSize(1, 15.0f);
                                            int i6 = fk6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                el6Var2.setText(ag6.M0(2131752570, null));
                                            } else {
                                                el6Var2.setText(ag6.M0(2131745249, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", fk6Var.K);
                                            bundle3.putString("ephone", fk6Var.J);
                                            bundle3.putString("phoneFormated", fk6Var.H);
                                            bundle3.putInt("prevType", fk6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = fk6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = fk6Var.I;
                                            i32 = ((e) dm6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: ak6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    fk6 fk6Var2 = fk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(el6Var, j0f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, j0f.r(-1, -1, 80));
                du9.d(el6Var);
            }
        }
        z = true;
        x89Var.setVisibility(!z ? 8 : 0);
        addView(x89Var, j0f.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(pl.o());
        textView6.setLineSpacing(pl.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(ag6.M0(z2 ? 2131745622 : 2131745630, null));
        addView(textView6, j0f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView22, j0f.t(-2, -2, 1, 8, 5, 8, 16));
        q08 q08Var2 = new q08(context, null);
        this.b = q08Var2;
        q08Var2.setText(ag6.M0(z2 ? 2131745629 : 2131745637, null));
        m7 m7Var2 = new m7((byte) 4, context, this);
        this.c = m7Var2;
        m7Var2.setSingleLine();
        m7Var2.setLines(1);
        m7Var2.setCursorSize(pl.M(20.0f));
        m7Var2.setCursorWidth(1.5f);
        m7Var2.setImeOptions(268435461);
        m7Var2.setTextSize(1, 18.0f);
        m7Var2.setMaxLines(1);
        m7Var2.setBackground(null);
        m7Var2.setHint(ag6.M0(z2 ? 2131745625 : 2131745633, null));
        m7Var2.addTextChangedListener(new oi(this));
        m7Var2.setEllipsizeByGradient(true);
        m7Var2.setInputType(1);
        m7Var2.setTypeface(Typeface.DEFAULT);
        m7Var2.setGravity(!ag6.a0 ? 5 : 3);
        m7Var2.setOnFocusChangeListener(new st0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(pl.o());
        textView32.setText(ag6.M0(2131747109, null));
        textView32.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = lvb.o6;
        hvbVar = ((e) dm6Var).resourceProvider;
        int v02 = lvb.v0(i22, hvbVar);
        hvbVar2 = ((e) dm6Var).resourceProvider;
        jwb.X(textView32, i22, hvbVar2);
        int M2 = pl.M(6.0f);
        int p13 = lvb.p1(0.12f, v02);
        int p122 = lvb.p1(0.15f, v02);
        fg0 i02 = lvb.i0(M2, M2, M2, M2, p13, p122, p122);
        fwb K3 = jwb.K(0.12f, i22);
        fwb K22 = jwb.K(0.15f, i22);
        hvbVar3 = ((e) dm6Var).resourceProvider;
        textView32.setBackground(i02);
        jwb.j(textView32, i02, K3, K22, hvbVar3);
        x6f.b(textView32, 0.1f, 1.5f);
        m7Var2.setPadding(pl.M(16.0f), pl.M(13.34f), pl.M(16.0f), pl.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: ek6
            public final /* synthetic */ fk6 b;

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
                final fk6 fk6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        m7 m7Var22 = fk6Var.c;
                        try {
                            charSequence = ((ClipboardManager) fk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fk6Var.getContext());
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = m7Var22.getText();
                            fk6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, m7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, m7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        fk6Var.p(true);
                        break;
                    case 1:
                        fk6Var.c(true);
                        break;
                    default:
                        dm6 dm6Var2 = fk6Var.b0;
                        el6 el6Var2 = fk6Var.w;
                        if (fk6Var.Q <= 0 || fk6Var.O == null) {
                            Bundle bundle = fk6Var.T;
                            if (bundle != null && (tL_auth_sentCode = fk6Var.U) != null) {
                                dm6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = fk6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pl.A3(false);
                                        if (!fk6Var.S && !fk6Var.N && !dm6Var2.r0) {
                                            fk6Var.N = true;
                                            el6Var2.invalidate();
                                            jwb.X(el6Var2, lvb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", fk6Var.K);
                                            bundle2.putString("ephone", fk6Var.J);
                                            bundle2.putString("phoneFormated", fk6Var.H);
                                            fk6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = fk6Var.H;
                                            tL_auth_resendCode.phone_code_hash = fk6Var.I;
                                            i4 = ((e) dm6Var2).currentAccount;
                                            dm6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: ak6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    fk6 fk6Var2 = fk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    fk6Var.N = true;
                                    el6Var2.invalidate();
                                    jwb.X(el6Var2, lvb.I6, null);
                                    el6Var2.setTextSize(1, 15.0f);
                                    int i6 = fk6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        el6Var2.setText(ag6.M0(2131752570, null));
                                    } else {
                                        el6Var2.setText(ag6.M0(2131745249, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", fk6Var.K);
                                    bundle3.putString("ephone", fk6Var.J);
                                    bundle3.putString("phoneFormated", fk6Var.H);
                                    bundle3.putInt("prevType", fk6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = fk6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = fk6Var.I;
                                    i32 = ((e) dm6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: ak6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            fk6 fk6Var2 = fk6Var;
                                            switch (b6) {
                                                case 0:
                                                    pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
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
        q08Var2.addView(m7Var2, j0f.d(-1, -2.0f, rt7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        q08Var2.e(m7Var2);
        q08Var2.addView(textView32, j0f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(q08Var2, j0f.r(-1, -2, 1));
        addView(linearLayout2, j0f.t(-1, -2, 1, 16, 3, 16, 0));
        m7Var2.setOnEditorActionListener(new s6(this, (byte) 13));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, j0f.o(-1, -2));
        gj6 gj6Var2 = new gj6(dm6Var, context);
        this.d = gj6Var2;
        int i32 = lvb.I6;
        jwb.G(gj6Var2, i32, null);
        jwb.X(gj6Var2, i32, dm6Var.getResourceProvider());
        gj6Var2.setTextSize(1, 14.0f);
        gj6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        gj6Var2.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
        gj6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ek6
            public final /* synthetic */ fk6 b;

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
                final fk6 fk6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        m7 m7Var22 = fk6Var.c;
                        try {
                            charSequence = ((ClipboardManager) fk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fk6Var.getContext());
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = m7Var22.getText();
                            fk6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, m7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, m7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        fk6Var.p(true);
                        break;
                    case 1:
                        fk6Var.c(true);
                        break;
                    default:
                        dm6 dm6Var2 = fk6Var.b0;
                        el6 el6Var2 = fk6Var.w;
                        if (fk6Var.Q <= 0 || fk6Var.O == null) {
                            Bundle bundle = fk6Var.T;
                            if (bundle != null && (tL_auth_sentCode = fk6Var.U) != null) {
                                dm6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = fk6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pl.A3(false);
                                        if (!fk6Var.S && !fk6Var.N && !dm6Var2.r0) {
                                            fk6Var.N = true;
                                            el6Var2.invalidate();
                                            jwb.X(el6Var2, lvb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", fk6Var.K);
                                            bundle2.putString("ephone", fk6Var.J);
                                            bundle2.putString("phoneFormated", fk6Var.H);
                                            fk6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = fk6Var.H;
                                            tL_auth_resendCode.phone_code_hash = fk6Var.I;
                                            i4 = ((e) dm6Var2).currentAccount;
                                            dm6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: ak6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    fk6 fk6Var2 = fk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    fk6Var.N = true;
                                    el6Var2.invalidate();
                                    jwb.X(el6Var2, lvb.I6, null);
                                    el6Var2.setTextSize(1, 15.0f);
                                    int i6 = fk6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        el6Var2.setText(ag6.M0(2131752570, null));
                                    } else {
                                        el6Var2.setText(ag6.M0(2131745249, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", fk6Var.K);
                                    bundle3.putString("ephone", fk6Var.J);
                                    bundle3.putString("phoneFormated", fk6Var.H);
                                    bundle3.putInt("prevType", fk6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = fk6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = fk6Var.I;
                                    i322 = ((e) dm6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: ak6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            fk6 fk6Var2 = fk6Var;
                                            switch (b6) {
                                                case 0:
                                                    pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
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
        addView(gj6Var2, j0f.t(-2, -2, 1, 0, 18, 0, 0));
        gj6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(ag6.M0(z2 ? 2131745626 : 2131745634, null));
        jwb.X(textView42, lvb.p7, dm6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, j0f.d(-1, -2.0f, rt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-pl.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(ag6.M0(z2 ? 2131745624 : 2131745632, null));
        jwb.X(textView52, lvb.y6, dm6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, j0f.d(-1, -2.0f, rt7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        el6 el6Var2 = new el6(this, context);
        this.w = el6Var2;
        jwb.G(el6Var2, i32, null);
        el6Var2.setLineSpacing(pl.M(2.0f), 1.0f);
        el6Var2.setPadding(pl.M(14.0f), pl.M(8.0f), pl.M(14.0f), pl.M(16.0f));
        el6Var2.setTextSize(1, 15.0f);
        el6Var2.setGravity(19);
        final byte b32 = 2;
        el6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: ek6
            public final /* synthetic */ fk6 b;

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
                final fk6 fk6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        m7 m7Var22 = fk6Var.c;
                        try {
                            charSequence = ((ClipboardManager) fk6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fk6Var.getContext());
                        } catch (Exception e) {
                            ef4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = m7Var22.getText();
                            fk6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, m7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, m7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        fk6Var.p(true);
                        break;
                    case 1:
                        fk6Var.c(true);
                        break;
                    default:
                        dm6 dm6Var2 = fk6Var.b0;
                        el6 el6Var22 = fk6Var.w;
                        if (fk6Var.Q <= 0 || fk6Var.O == null) {
                            Bundle bundle = fk6Var.T;
                            if (bundle != null && (tL_auth_sentCode = fk6Var.U) != null) {
                                dm6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = fk6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pl.A3(false);
                                        if (!fk6Var.S && !fk6Var.N && !dm6Var2.r0) {
                                            fk6Var.N = true;
                                            el6Var22.invalidate();
                                            jwb.X(el6Var22, lvb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", fk6Var.K);
                                            bundle2.putString("ephone", fk6Var.J);
                                            bundle2.putString("phoneFormated", fk6Var.H);
                                            fk6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = fk6Var.H;
                                            tL_auth_resendCode.phone_code_hash = fk6Var.I;
                                            i4 = ((e) dm6Var2).currentAccount;
                                            dm6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: ak6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    fk6 fk6Var2 = fk6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    fk6Var.N = true;
                                    el6Var22.invalidate();
                                    jwb.X(el6Var22, lvb.I6, null);
                                    el6Var22.setTextSize(1, 15.0f);
                                    int i6 = fk6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        el6Var22.setText(ag6.M0(2131752570, null));
                                    } else {
                                        el6Var22.setText(ag6.M0(2131745249, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", fk6Var.K);
                                    bundle3.putString("ephone", fk6Var.J);
                                    bundle3.putString("phoneFormated", fk6Var.H);
                                    bundle3.putInt("prevType", fk6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = fk6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = fk6Var.I;
                                    i322 = ((e) dm6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: ak6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            fk6 fk6Var2 = fk6Var;
                                            switch (b6) {
                                                case 0:
                                                    pl.e3(new ck6(fk6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    pl.e3(new ck6(fk6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(el6Var2, j0f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, j0f.r(-1, -1, 80));
        du9.d(el6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // hua
    public final boolean b() {
        return true;
    }

    @Override // hua
    public final boolean c(boolean z) {
        dm6 dm6Var = this.b0;
        dm6Var.y1(true, true);
        int i = this.G;
        if (i != 0) {
            dm6Var.J1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // hua
    public final void e() {
        this.S = false;
    }

    @Override // hua
    public final void g() {
        pl.r(this.V);
    }

    @Override // hua
    public String getHeaderName() {
        return ag6.M0(2131748009, "NewPassword");
    }

    @Override // hua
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
        dm6 dm6Var = this.b0;
        dm6Var.B1(dm6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new zj6(this, tL_auth_signIn, (byte) 0), 10), true);
        dm6Var.K1(true, true);
    }

    @Override // hua
    public final void i() {
        p(true);
    }

    @Override // hua
    public final void j() {
        pl.f3(new dk6(this, (byte) 3), dm6.A0);
    }

    @Override // hua
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // hua
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // hua
    public final void m(Bundle bundle, boolean z) {
        el6 el6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            jwb.X(el6Var, lvb.I6, null);
            int i = this.F;
            el6Var.setText(pl.G2(ag6.M0(i == 17 ? 2131745721 : i == 16 ? 2131745719 : i == 3 ? 2131745718 : 2131745720, null), true, pl.M(1.0f), pl.M(1.0f)));
            return;
        }
        m7 m7Var = this.c;
        m7Var.setText("");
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
        gj6 gj6Var = this.d;
        if (i2 == 17) {
            gj6Var.setVisibility(0);
            gj6Var.setText(pl.G2(ag6.M0(2131753739, null), true, pl.M(-1.0f), pl.M(1.0f)));
        } else if (i2 == 16) {
            gj6Var.setVisibility(0);
            gj6Var.setText(pl.G2(ag6.M0(2131753738, null), true, pl.M(-1.0f), pl.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            gj6Var.setVisibility(0);
            gj6Var.setText(pl.G2(ag6.M0(2131753740, null), true, pl.M(-1.0f), pl.M(1.0f)));
        } else {
            gj6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        dm6 dm6Var = this.b0;
        dm6Var.r0 = false;
        el6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + nd8.g().f(nd8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            io9.q(null, null, !z2 ? 2131745623 : 2131745631, new Object[]{str}, textView);
        } else {
            io9.q(null, null, !z2 ? 2131745627 : 2131745635, new Object[]{str, str2}, textView);
        }
        dm6Var.M1(m7Var);
        m7Var.requestFocus();
        x89 x89Var = this.h;
        if (x89Var.getAnimatedDrawable() != null) {
            x89Var.getAnimatedDrawable().J(0, false, false);
        }
        pl.f3(new ka6(x89Var, (byte) 10), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = lvb.y6;
        jwb.X(el6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            el6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        jwb.X(el6Var, i3, null);
        el6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new az3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * pl.M(-5.0f));
        j63 j63Var = j63.h;
        xq8.t(translationY, j63Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * pl.M(this.y ? 5.0f : -5.0f)).setInterpolator(j63Var).setDuration(290L).start();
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
        dk6 dk6Var = this.V;
        pl.r(dk6Var);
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
                j63 j63Var = j63.h;
                scaleY.setInterpolator(j63Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = pl.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(j63Var).setDuration(300L).start();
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
                    f2 = pl.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        pl.f3(dk6Var, 5000L);
    }

    public final void q() {
        el6 el6Var = this.w;
        int i = lvb.y6;
        jwb.X(el6Var, i, null);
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
            ef4.g(e, true);
        }
    }

    public final void r(boolean z) {
        m7 m7Var = this.c;
        if (this.b0.getParentActivity() == null) {
            return;
        }
        try {
            m7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(ag6.M0(!z2 ? 2131745628 : 2131745636, null));
        } else if (TextUtils.isEmpty(m7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(ag6.M0(!z2 ? 2131745626 : 2131745634, null));
        }
        if (!this.y && !this.E) {
            pl.C3(this.a0, m7Var, null);
            pl.C3(this.a0, textView, null);
        }
        dk6 dk6Var = this.W;
        pl.r(dk6Var);
        n(true);
        pl.f3(dk6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // hua
    public final void updateColors() {
        int i = lvb.G6;
        dm6 dm6Var = this.b0;
        this.n.setTextColor(dm6Var.getThemedColor(i));
        this.r.setTextColor(dm6Var.getThemedColor(lvb.D6));
        int themedColor = dm6Var.getThemedColor(i);
        m7 m7Var = this.c;
        m7Var.setTextColor(themedColor);
        m7Var.setCursorColor(dm6Var.getThemedColor(lvb.l6));
        m7Var.setHintTextColor(dm6Var.getThemedColor(lvb.H6));
        this.b.f();
    }
}
