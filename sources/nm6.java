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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nm6 extends twa {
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
    public final lm6 V;
    public final lm6 W;
    public final byte a;
    public float a0;
    public final y28 b;
    public final /* synthetic */ lo6 b0;
    public final n7 c;
    public final ol6 d;
    public final TextView e;
    public final TextView f;
    public final hb9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final nn6 w;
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
    public nm6(lo6 lo6Var, Context context, int i) {
        super(context);
        boolean z;
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        this.b0 = lo6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new lm6(this, (byte) 1);
        this.W = new lm6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        hb9 hb9Var = new hb9(context);
        this.h = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.CENTER);
        hb9Var.f(R.raw.bubble, 95, 95, null);
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                z = false;
                hb9Var.setVisibility(!z ? 8 : 0);
                addView(hb9Var, j3f.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(ii6.M0(z2 ? 2131745590 : 2131745598, null));
                addView(textView, j3f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView2, j3f.t(-2, -2, 1, 8, 5, 8, 16));
                y28 y28Var = new y28(context, null);
                this.b = y28Var;
                y28Var.setText(ii6.M0(z2 ? 2131745597 : 2131745605, null));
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
                n7Var.setHint(ii6.M0(z2 ? 2131745593 : 2131745601, null));
                n7Var.addTextChangedListener(new aj(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!ii6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new cu0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(bm.o());
                textView3.setText(ii6.M0(2131747077, null));
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = eyb.i6;
                aybVar = ((e) lo6Var).resourceProvider;
                int u0 = eyb.u0(i2, aybVar);
                aybVar2 = ((e) lo6Var).resourceProvider;
                gzb.X(textView3, i2, aybVar2);
                int M = bm.M(6.0f);
                int p1 = eyb.p1(0.12f, u0);
                int p12 = eyb.p1(0.15f, u0);
                xv9 g0 = eyb.g0(M, M, M, M, p1, p12, p12);
                czb K = gzb.K(0.12f, i2);
                czb K2 = gzb.K(0.15f, i2);
                aybVar3 = ((e) lo6Var).resourceProvider;
                textView3.setBackground(g0);
                gzb.j(textView3, g0, K, K2, aybVar3);
                t9f.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(bm.M(16.0f), bm.M(13.34f), bm.M(16.0f), bm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: mm6
                    public final /* synthetic */ nm6 b;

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
                        final nm6 nm6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = nm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) nm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nm6Var.getContext());
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    nm6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                nm6Var.p(true);
                                break;
                            case 1:
                                nm6Var.c(true);
                                break;
                            default:
                                lo6 lo6Var2 = nm6Var.b0;
                                nn6 nn6Var = nm6Var.w;
                                if (nm6Var.Q <= 0 || nm6Var.O == null) {
                                    Bundle bundle = nm6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = nm6Var.U) != null) {
                                        lo6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = nm6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.B3(false);
                                                if (!nm6Var.S && !nm6Var.N && !lo6Var2.t0) {
                                                    nm6Var.N = true;
                                                    nn6Var.invalidate();
                                                    gzb.X(nn6Var, eyb.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", nm6Var.K);
                                                    bundle2.putString("ephone", nm6Var.J);
                                                    bundle2.putString("phoneFormated", nm6Var.H);
                                                    nm6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = nm6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = nm6Var.I;
                                                    i4 = ((e) lo6Var2).currentAccount;
                                                    lo6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: im6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            nm6 nm6Var2 = nm6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.f3(new km6(nm6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.f3(new km6(nm6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            nm6Var.N = true;
                                            nn6Var.invalidate();
                                            gzb.X(nn6Var, eyb.C6, null);
                                            nn6Var.setTextSize(1, 15.0f);
                                            int i6 = nm6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                nn6Var.setText(ii6.M0(2131752572, null));
                                            } else {
                                                nn6Var.setText(ii6.M0(2131745211, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", nm6Var.K);
                                            bundle3.putString("ephone", nm6Var.J);
                                            bundle3.putString("phoneFormated", nm6Var.H);
                                            bundle3.putInt("prevType", nm6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = nm6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = nm6Var.I;
                                            i3 = ((e) lo6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: im6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    nm6 nm6Var2 = nm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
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
                y28Var.addView(n7Var, j3f.d(-1, -2.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                y28Var.e(n7Var);
                y28Var.addView(textView3, j3f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(y28Var, j3f.r(-1, -2, 1));
                addView(linearLayout, j3f.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, j3f.o(-1, -2));
                ol6 ol6Var = new ol6(lo6Var, context);
                this.d = ol6Var;
                int i3 = eyb.C6;
                gzb.G(ol6Var, i3, null);
                gzb.X(ol6Var, i3, lo6Var.getResourceProvider());
                ol6Var.setTextSize(1, 14.0f);
                ol6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                ol6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                ol6Var.setOnClickListener(new View.OnClickListener(this) { // from class: mm6
                    public final /* synthetic */ nm6 b;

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
                        final nm6 nm6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = nm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) nm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nm6Var.getContext());
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    nm6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                nm6Var.p(true);
                                break;
                            case 1:
                                nm6Var.c(true);
                                break;
                            default:
                                lo6 lo6Var2 = nm6Var.b0;
                                nn6 nn6Var = nm6Var.w;
                                if (nm6Var.Q <= 0 || nm6Var.O == null) {
                                    Bundle bundle = nm6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = nm6Var.U) != null) {
                                        lo6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = nm6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.B3(false);
                                                if (!nm6Var.S && !nm6Var.N && !lo6Var2.t0) {
                                                    nm6Var.N = true;
                                                    nn6Var.invalidate();
                                                    gzb.X(nn6Var, eyb.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", nm6Var.K);
                                                    bundle2.putString("ephone", nm6Var.J);
                                                    bundle2.putString("phoneFormated", nm6Var.H);
                                                    nm6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = nm6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = nm6Var.I;
                                                    i4 = ((e) lo6Var2).currentAccount;
                                                    lo6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: im6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            nm6 nm6Var2 = nm6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            nm6Var.N = true;
                                            nn6Var.invalidate();
                                            gzb.X(nn6Var, eyb.C6, null);
                                            nn6Var.setTextSize(1, 15.0f);
                                            int i6 = nm6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                nn6Var.setText(ii6.M0(2131752572, null));
                                            } else {
                                                nn6Var.setText(ii6.M0(2131745211, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", nm6Var.K);
                                            bundle3.putString("ephone", nm6Var.J);
                                            bundle3.putString("phoneFormated", nm6Var.H);
                                            bundle3.putInt("prevType", nm6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = nm6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = nm6Var.I;
                                            i32 = ((e) lo6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: im6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    nm6 nm6Var2 = nm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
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
                addView(ol6Var, j3f.t(-2, -2, 1, 0, 18, 0, 0));
                ol6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(ii6.M0(z2 ? 2131745594 : 2131745602, null));
                gzb.X(textView4, eyb.j7, lo6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, j3f.d(-1, -2.0f, sv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-bm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(ii6.M0(z2 ? 2131745592 : 2131745600, null));
                gzb.X(textView5, eyb.s6, lo6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, j3f.d(-1, -2.0f, sv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                nn6 nn6Var = new nn6(this, context);
                this.w = nn6Var;
                gzb.G(nn6Var, i3, null);
                nn6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                nn6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                nn6Var.setTextSize(1, 15.0f);
                nn6Var.setGravity(19);
                final byte b3 = 2;
                nn6Var.setOnClickListener(new View.OnClickListener(this) { // from class: mm6
                    public final /* synthetic */ nm6 b;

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
                        final nm6 nm6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                n7 n7Var2 = nm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) nm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nm6Var.getContext());
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    nm6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                nm6Var.p(true);
                                break;
                            case 1:
                                nm6Var.c(true);
                                break;
                            default:
                                lo6 lo6Var2 = nm6Var.b0;
                                nn6 nn6Var2 = nm6Var.w;
                                if (nm6Var.Q <= 0 || nm6Var.O == null) {
                                    Bundle bundle = nm6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = nm6Var.U) != null) {
                                        lo6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = nm6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.B3(false);
                                                if (!nm6Var.S && !nm6Var.N && !lo6Var2.t0) {
                                                    nm6Var.N = true;
                                                    nn6Var2.invalidate();
                                                    gzb.X(nn6Var2, eyb.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", nm6Var.K);
                                                    bundle2.putString("ephone", nm6Var.J);
                                                    bundle2.putString("phoneFormated", nm6Var.H);
                                                    nm6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = nm6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = nm6Var.I;
                                                    i4 = ((e) lo6Var2).currentAccount;
                                                    lo6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: im6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            nm6 nm6Var2 = nm6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            nm6Var.N = true;
                                            nn6Var2.invalidate();
                                            gzb.X(nn6Var2, eyb.C6, null);
                                            nn6Var2.setTextSize(1, 15.0f);
                                            int i6 = nm6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                nn6Var2.setText(ii6.M0(2131752572, null));
                                            } else {
                                                nn6Var2.setText(ii6.M0(2131745211, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", nm6Var.K);
                                            bundle3.putString("ephone", nm6Var.J);
                                            bundle3.putString("phoneFormated", nm6Var.H);
                                            bundle3.putInt("prevType", nm6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = nm6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = nm6Var.I;
                                            i32 = ((e) lo6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: im6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    nm6 nm6Var2 = nm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(nn6Var, j3f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, j3f.r(-1, -1, 80));
                cn9.e(nn6Var);
            }
        }
        z = true;
        hb9Var.setVisibility(!z ? 8 : 0);
        addView(hb9Var, j3f.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(bm.o());
        textView6.setLineSpacing(bm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(ii6.M0(z2 ? 2131745590 : 2131745598, null));
        addView(textView6, j3f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView22, j3f.t(-2, -2, 1, 8, 5, 8, 16));
        y28 y28Var2 = new y28(context, null);
        this.b = y28Var2;
        y28Var2.setText(ii6.M0(z2 ? 2131745597 : 2131745605, null));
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
        n7Var2.setHint(ii6.M0(z2 ? 2131745593 : 2131745601, null));
        n7Var2.addTextChangedListener(new aj(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!ii6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new cu0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(bm.o());
        textView32.setText(ii6.M0(2131747077, null));
        textView32.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = eyb.i6;
        aybVar = ((e) lo6Var).resourceProvider;
        int u02 = eyb.u0(i22, aybVar);
        aybVar2 = ((e) lo6Var).resourceProvider;
        gzb.X(textView32, i22, aybVar2);
        int M2 = bm.M(6.0f);
        int p13 = eyb.p1(0.12f, u02);
        int p122 = eyb.p1(0.15f, u02);
        xv9 g02 = eyb.g0(M2, M2, M2, M2, p13, p122, p122);
        czb K3 = gzb.K(0.12f, i22);
        czb K22 = gzb.K(0.15f, i22);
        aybVar3 = ((e) lo6Var).resourceProvider;
        textView32.setBackground(g02);
        gzb.j(textView32, g02, K3, K22, aybVar3);
        t9f.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(bm.M(16.0f), bm.M(13.34f), bm.M(16.0f), bm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: mm6
            public final /* synthetic */ nm6 b;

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
                final nm6 nm6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = nm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) nm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nm6Var.getContext());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            nm6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        nm6Var.p(true);
                        break;
                    case 1:
                        nm6Var.c(true);
                        break;
                    default:
                        lo6 lo6Var2 = nm6Var.b0;
                        nn6 nn6Var2 = nm6Var.w;
                        if (nm6Var.Q <= 0 || nm6Var.O == null) {
                            Bundle bundle = nm6Var.T;
                            if (bundle != null && (tL_auth_sentCode = nm6Var.U) != null) {
                                lo6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = nm6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.B3(false);
                                        if (!nm6Var.S && !nm6Var.N && !lo6Var2.t0) {
                                            nm6Var.N = true;
                                            nn6Var2.invalidate();
                                            gzb.X(nn6Var2, eyb.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", nm6Var.K);
                                            bundle2.putString("ephone", nm6Var.J);
                                            bundle2.putString("phoneFormated", nm6Var.H);
                                            nm6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = nm6Var.H;
                                            tL_auth_resendCode.phone_code_hash = nm6Var.I;
                                            i4 = ((e) lo6Var2).currentAccount;
                                            lo6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: im6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    nm6 nm6Var2 = nm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    nm6Var.N = true;
                                    nn6Var2.invalidate();
                                    gzb.X(nn6Var2, eyb.C6, null);
                                    nn6Var2.setTextSize(1, 15.0f);
                                    int i6 = nm6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        nn6Var2.setText(ii6.M0(2131752572, null));
                                    } else {
                                        nn6Var2.setText(ii6.M0(2131745211, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", nm6Var.K);
                                    bundle3.putString("ephone", nm6Var.J);
                                    bundle3.putString("phoneFormated", nm6Var.H);
                                    bundle3.putInt("prevType", nm6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = nm6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = nm6Var.I;
                                    i32 = ((e) lo6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: im6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            nm6 nm6Var2 = nm6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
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
        y28Var2.addView(n7Var2, j3f.d(-1, -2.0f, sv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        y28Var2.e(n7Var2);
        y28Var2.addView(textView32, j3f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(y28Var2, j3f.r(-1, -2, 1));
        addView(linearLayout2, j3f.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, j3f.o(-1, -2));
        ol6 ol6Var2 = new ol6(lo6Var, context);
        this.d = ol6Var2;
        int i32 = eyb.C6;
        gzb.G(ol6Var2, i32, null);
        gzb.X(ol6Var2, i32, lo6Var.getResourceProvider());
        ol6Var2.setTextSize(1, 14.0f);
        ol6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        ol6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        ol6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mm6
            public final /* synthetic */ nm6 b;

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
                final nm6 nm6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = nm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) nm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nm6Var.getContext());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            nm6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        nm6Var.p(true);
                        break;
                    case 1:
                        nm6Var.c(true);
                        break;
                    default:
                        lo6 lo6Var2 = nm6Var.b0;
                        nn6 nn6Var2 = nm6Var.w;
                        if (nm6Var.Q <= 0 || nm6Var.O == null) {
                            Bundle bundle = nm6Var.T;
                            if (bundle != null && (tL_auth_sentCode = nm6Var.U) != null) {
                                lo6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = nm6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.B3(false);
                                        if (!nm6Var.S && !nm6Var.N && !lo6Var2.t0) {
                                            nm6Var.N = true;
                                            nn6Var2.invalidate();
                                            gzb.X(nn6Var2, eyb.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", nm6Var.K);
                                            bundle2.putString("ephone", nm6Var.J);
                                            bundle2.putString("phoneFormated", nm6Var.H);
                                            nm6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = nm6Var.H;
                                            tL_auth_resendCode.phone_code_hash = nm6Var.I;
                                            i4 = ((e) lo6Var2).currentAccount;
                                            lo6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: im6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    nm6 nm6Var2 = nm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    nm6Var.N = true;
                                    nn6Var2.invalidate();
                                    gzb.X(nn6Var2, eyb.C6, null);
                                    nn6Var2.setTextSize(1, 15.0f);
                                    int i6 = nm6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        nn6Var2.setText(ii6.M0(2131752572, null));
                                    } else {
                                        nn6Var2.setText(ii6.M0(2131745211, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", nm6Var.K);
                                    bundle3.putString("ephone", nm6Var.J);
                                    bundle3.putString("phoneFormated", nm6Var.H);
                                    bundle3.putInt("prevType", nm6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = nm6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = nm6Var.I;
                                    i322 = ((e) lo6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: im6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            nm6 nm6Var2 = nm6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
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
        addView(ol6Var2, j3f.t(-2, -2, 1, 0, 18, 0, 0));
        ol6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(ii6.M0(z2 ? 2131745594 : 2131745602, null));
        gzb.X(textView42, eyb.j7, lo6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, j3f.d(-1, -2.0f, sv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-bm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(ii6.M0(z2 ? 2131745592 : 2131745600, null));
        gzb.X(textView52, eyb.s6, lo6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, j3f.d(-1, -2.0f, sv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        nn6 nn6Var2 = new nn6(this, context);
        this.w = nn6Var2;
        gzb.G(nn6Var2, i32, null);
        nn6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        nn6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        nn6Var2.setTextSize(1, 15.0f);
        nn6Var2.setGravity(19);
        final byte b32 = 2;
        nn6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mm6
            public final /* synthetic */ nm6 b;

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
                final nm6 nm6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        n7 n7Var22 = nm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) nm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(nm6Var.getContext());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            nm6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        nm6Var.p(true);
                        break;
                    case 1:
                        nm6Var.c(true);
                        break;
                    default:
                        lo6 lo6Var2 = nm6Var.b0;
                        nn6 nn6Var22 = nm6Var.w;
                        if (nm6Var.Q <= 0 || nm6Var.O == null) {
                            Bundle bundle = nm6Var.T;
                            if (bundle != null && (tL_auth_sentCode = nm6Var.U) != null) {
                                lo6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = nm6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.B3(false);
                                        if (!nm6Var.S && !nm6Var.N && !lo6Var2.t0) {
                                            nm6Var.N = true;
                                            nn6Var22.invalidate();
                                            gzb.X(nn6Var22, eyb.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", nm6Var.K);
                                            bundle2.putString("ephone", nm6Var.J);
                                            bundle2.putString("phoneFormated", nm6Var.H);
                                            nm6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = nm6Var.H;
                                            tL_auth_resendCode.phone_code_hash = nm6Var.I;
                                            i4 = ((e) lo6Var2).currentAccount;
                                            lo6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: im6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    nm6 nm6Var2 = nm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    nm6Var.N = true;
                                    nn6Var22.invalidate();
                                    gzb.X(nn6Var22, eyb.C6, null);
                                    nn6Var22.setTextSize(1, 15.0f);
                                    int i6 = nm6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        nn6Var22.setText(ii6.M0(2131752572, null));
                                    } else {
                                        nn6Var22.setText(ii6.M0(2131745211, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", nm6Var.K);
                                    bundle3.putString("ephone", nm6Var.J);
                                    bundle3.putString("phoneFormated", nm6Var.H);
                                    bundle3.putInt("prevType", nm6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = nm6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = nm6Var.I;
                                    i322 = ((e) lo6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: im6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            nm6 nm6Var2 = nm6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.f3(new km6(nm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.f3(new km6(nm6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(nn6Var2, j3f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, j3f.r(-1, -1, 80));
        cn9.e(nn6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // twa
    public final boolean b() {
        return true;
    }

    @Override // twa
    public final boolean c(boolean z) {
        lo6 lo6Var = this.b0;
        lo6Var.z1(true, true);
        int i = this.G;
        if (i != 0) {
            lo6Var.L1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // twa
    public final void d() {
        this.S = false;
    }

    @Override // twa
    public final void g() {
        bm.r(this.V);
    }

    @Override // twa
    public String getHeaderName() {
        return ii6.M0(2131747977, "NewPassword");
    }

    @Override // twa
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
        lo6 lo6Var = this.b0;
        lo6Var.C1(lo6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new hm6(this, tL_auth_signIn, (byte) 0), 10), true);
        lo6Var.M1(true, true);
    }

    @Override // twa
    public final void i() {
        p(true);
    }

    @Override // twa
    public final void j() {
        bm.g3(new lm6(this, (byte) 3), lo6.C0);
    }

    @Override // twa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // twa
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // twa
    public final void m(Bundle bundle, boolean z) {
        nn6 nn6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            gzb.X(nn6Var, eyb.C6, null);
            int i = this.F;
            nn6Var.setText(bm.H2(ii6.M0(i == 17 ? 2131745689 : i == 16 ? 2131745687 : i == 3 ? 2131745686 : 2131745688, null), true, bm.M(1.0f), bm.M(1.0f)));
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
        ol6 ol6Var = this.d;
        if (i2 == 17) {
            ol6Var.setVisibility(0);
            ol6Var.setText(bm.H2(ii6.M0(2131753740, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i2 == 16) {
            ol6Var.setVisibility(0);
            ol6Var.setText(bm.H2(ii6.M0(2131753739, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            ol6Var.setVisibility(0);
            ol6Var.setText(bm.H2(ii6.M0(2131753741, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else {
            ol6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        lo6 lo6Var = this.b0;
        lo6Var.t0 = false;
        nn6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + wf8.g().f(wf8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            qs9.q(null, null, !z2 ? 2131745591 : 2131745599, new Object[]{str}, textView);
        } else {
            qs9.q(null, null, !z2 ? 2131745595 : 2131745603, new Object[]{str, str2}, textView);
        }
        lo6Var.O1(n7Var);
        n7Var.requestFocus();
        hb9 hb9Var = this.h;
        if (hb9Var.getAnimatedDrawable() != null) {
            hb9Var.getAnimatedDrawable().J(0, false, false);
        }
        bm.g3(new g86(hb9Var, (byte) 12), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = eyb.s6;
        gzb.X(nn6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            nn6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        gzb.X(nn6Var, i3, null);
        nn6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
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
        f73 f73Var = f73.h;
        dt8.u(translationY, f73Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * bm.M(this.y ? 5.0f : -5.0f)).setInterpolator(f73Var).setDuration(290L).start();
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
        lm6 lm6Var = this.V;
        bm.r(lm6Var);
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
                f73 f73Var = f73.h;
                scaleY.setInterpolator(f73Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = bm.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(f73Var).setDuration(300L).start();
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
        bm.g3(lm6Var, 5000L);
    }

    public final void q() {
        nn6 nn6Var = this.w;
        int i = eyb.s6;
        gzb.X(nn6Var, i, null);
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
            cg4.g(e, true);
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
            textView.setText(ii6.M0(!z2 ? 2131745596 : 2131745604, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(ii6.M0(!z2 ? 2131745594 : 2131745602, null));
        }
        if (!this.y && !this.E) {
            bm.D3(this.a0, n7Var, null);
            bm.D3(this.a0, textView, null);
        }
        lm6 lm6Var = this.W;
        bm.r(lm6Var);
        n(true);
        bm.g3(lm6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // twa
    public final void updateColors() {
        int i = eyb.A6;
        lo6 lo6Var = this.b0;
        this.n.setTextColor(lo6Var.getThemedColor(i));
        this.r.setTextColor(lo6Var.getThemedColor(eyb.x6));
        int themedColor = lo6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(lo6Var.getThemedColor(eyb.f6));
        n7Var.setHintTextColor(lo6Var.getThemedColor(eyb.B6));
        this.b.f();
    }
}
