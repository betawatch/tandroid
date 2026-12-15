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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pm6 extends vwa {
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
    public final nm6 V;
    public final nm6 W;
    public final byte a;
    public float a0;
    public final b38 b;
    public final /* synthetic */ no6 b0;
    public final n7 c;
    public final ql6 d;
    public final TextView e;
    public final TextView f;
    public final jb9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final pn6 w;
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
    public pm6(no6 no6Var, Context context, int i) {
        super(context);
        boolean z;
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        this.b0 = no6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new nm6(this, (byte) 1);
        this.W = new nm6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        jb9 jb9Var = new jb9(context);
        this.h = jb9Var;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        jb9Var.f(R.raw.bubble, 95, 95, null);
        if (!bm.P1()) {
            Point point = bm.q;
            if (point.x <= point.y || bm.R1()) {
                z = false;
                jb9Var.setVisibility(!z ? 8 : 0);
                addView(jb9Var, l3f.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(bm.o());
                textView.setLineSpacing(bm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(ki6.M0(z2 ? 2131745590 : 2131745598, null));
                addView(textView, l3f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(bm.M(2.0f), 1.0f);
                addView(textView2, l3f.t(-2, -2, 1, 8, 5, 8, 16));
                b38 b38Var = new b38(context, null);
                this.b = b38Var;
                b38Var.setText(ki6.M0(z2 ? 2131745597 : 2131745605, null));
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
                n7Var.setHint(ki6.M0(z2 ? 2131745593 : 2131745601, null));
                n7Var.addTextChangedListener(new aj(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!ki6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new cu0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(bm.o());
                textView3.setText(ki6.M0(2131747077, null));
                textView3.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = gyb.i6;
                cybVar = ((e) no6Var).resourceProvider;
                int u0 = gyb.u0(i2, cybVar);
                cybVar2 = ((e) no6Var).resourceProvider;
                izb.X(textView3, i2, cybVar2);
                int M = bm.M(6.0f);
                int p1 = gyb.p1(0.12f, u0);
                int p12 = gyb.p1(0.15f, u0);
                zv9 g0 = gyb.g0(M, M, M, M, p1, p12, p12);
                ezb K = izb.K(0.12f, i2);
                ezb K2 = izb.K(0.15f, i2);
                cybVar3 = ((e) no6Var).resourceProvider;
                textView3.setBackground(g0);
                izb.j(textView3, g0, K, K2, cybVar3);
                v9f.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(bm.M(16.0f), bm.M(13.34f), bm.M(16.0f), bm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: om6
                    public final /* synthetic */ pm6 b;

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
                        final pm6 pm6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = pm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) pm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pm6Var.getContext());
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    pm6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                pm6Var.p(true);
                                break;
                            case 1:
                                pm6Var.c(true);
                                break;
                            default:
                                no6 no6Var2 = pm6Var.b0;
                                pn6 pn6Var = pm6Var.w;
                                if (pm6Var.Q <= 0 || pm6Var.O == null) {
                                    Bundle bundle = pm6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = pm6Var.U) != null) {
                                        no6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = pm6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.B3(false);
                                                if (!pm6Var.S && !pm6Var.N && !no6Var2.t0) {
                                                    pm6Var.N = true;
                                                    pn6Var.invalidate();
                                                    izb.X(pn6Var, gyb.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", pm6Var.K);
                                                    bundle2.putString("ephone", pm6Var.J);
                                                    bundle2.putString("phoneFormated", pm6Var.H);
                                                    pm6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = pm6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = pm6Var.I;
                                                    i4 = ((e) no6Var2).currentAccount;
                                                    no6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: km6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            pm6 pm6Var2 = pm6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.f3(new mm6(pm6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.f3(new mm6(pm6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            pm6Var.N = true;
                                            pn6Var.invalidate();
                                            izb.X(pn6Var, gyb.C6, null);
                                            pn6Var.setTextSize(1, 15.0f);
                                            int i6 = pm6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                pn6Var.setText(ki6.M0(2131752572, null));
                                            } else {
                                                pn6Var.setText(ki6.M0(2131745211, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", pm6Var.K);
                                            bundle3.putString("ephone", pm6Var.J);
                                            bundle3.putString("phoneFormated", pm6Var.H);
                                            bundle3.putInt("prevType", pm6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = pm6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = pm6Var.I;
                                            i3 = ((e) no6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: km6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    pm6 pm6Var2 = pm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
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
                b38Var.addView(n7Var, l3f.d(-1, -2.0f, uv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                b38Var.e(n7Var);
                b38Var.addView(textView3, l3f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(b38Var, l3f.r(-1, -2, 1));
                addView(linearLayout, l3f.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, l3f.o(-1, -2));
                ql6 ql6Var = new ql6(no6Var, context);
                this.d = ql6Var;
                int i3 = gyb.C6;
                izb.G(ql6Var, i3, null);
                izb.X(ql6Var, i3, no6Var.getResourceProvider());
                ql6Var.setTextSize(1, 14.0f);
                ql6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                ql6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                ql6Var.setOnClickListener(new View.OnClickListener(this) { // from class: om6
                    public final /* synthetic */ pm6 b;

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
                        final pm6 pm6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = pm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) pm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pm6Var.getContext());
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    pm6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                pm6Var.p(true);
                                break;
                            case 1:
                                pm6Var.c(true);
                                break;
                            default:
                                no6 no6Var2 = pm6Var.b0;
                                pn6 pn6Var = pm6Var.w;
                                if (pm6Var.Q <= 0 || pm6Var.O == null) {
                                    Bundle bundle = pm6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = pm6Var.U) != null) {
                                        no6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = pm6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.B3(false);
                                                if (!pm6Var.S && !pm6Var.N && !no6Var2.t0) {
                                                    pm6Var.N = true;
                                                    pn6Var.invalidate();
                                                    izb.X(pn6Var, gyb.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", pm6Var.K);
                                                    bundle2.putString("ephone", pm6Var.J);
                                                    bundle2.putString("phoneFormated", pm6Var.H);
                                                    pm6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = pm6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = pm6Var.I;
                                                    i4 = ((e) no6Var2).currentAccount;
                                                    no6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: km6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            pm6 pm6Var2 = pm6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            pm6Var.N = true;
                                            pn6Var.invalidate();
                                            izb.X(pn6Var, gyb.C6, null);
                                            pn6Var.setTextSize(1, 15.0f);
                                            int i6 = pm6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                pn6Var.setText(ki6.M0(2131752572, null));
                                            } else {
                                                pn6Var.setText(ki6.M0(2131745211, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", pm6Var.K);
                                            bundle3.putString("ephone", pm6Var.J);
                                            bundle3.putString("phoneFormated", pm6Var.H);
                                            bundle3.putInt("prevType", pm6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = pm6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = pm6Var.I;
                                            i32 = ((e) no6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: km6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    pm6 pm6Var2 = pm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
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
                addView(ql6Var, l3f.t(-2, -2, 1, 0, 18, 0, 0));
                ql6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(ki6.M0(z2 ? 2131745594 : 2131745602, null));
                izb.X(textView4, gyb.j7, no6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, l3f.d(-1, -2.0f, uv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-bm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(ki6.M0(z2 ? 2131745592 : 2131745600, null));
                izb.X(textView5, gyb.s6, no6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, l3f.d(-1, -2.0f, uv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                pn6 pn6Var = new pn6(this, context);
                this.w = pn6Var;
                izb.G(pn6Var, i3, null);
                pn6Var.setLineSpacing(bm.M(2.0f), 1.0f);
                pn6Var.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
                pn6Var.setTextSize(1, 15.0f);
                pn6Var.setGravity(19);
                final byte b3 = 2;
                pn6Var.setOnClickListener(new View.OnClickListener(this) { // from class: om6
                    public final /* synthetic */ pm6 b;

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
                        final pm6 pm6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                n7 n7Var2 = pm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) pm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pm6Var.getContext());
                                } catch (Exception e) {
                                    cg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    pm6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                pm6Var.p(true);
                                break;
                            case 1:
                                pm6Var.c(true);
                                break;
                            default:
                                no6 no6Var2 = pm6Var.b0;
                                pn6 pn6Var2 = pm6Var.w;
                                if (pm6Var.Q <= 0 || pm6Var.O == null) {
                                    Bundle bundle = pm6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = pm6Var.U) != null) {
                                        no6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = pm6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                bm.B3(false);
                                                if (!pm6Var.S && !pm6Var.N && !no6Var2.t0) {
                                                    pm6Var.N = true;
                                                    pn6Var2.invalidate();
                                                    izb.X(pn6Var2, gyb.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", pm6Var.K);
                                                    bundle2.putString("ephone", pm6Var.J);
                                                    bundle2.putString("phoneFormated", pm6Var.H);
                                                    pm6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = pm6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = pm6Var.I;
                                                    i4 = ((e) no6Var2).currentAccount;
                                                    no6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: km6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            pm6 pm6Var2 = pm6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            pm6Var.N = true;
                                            pn6Var2.invalidate();
                                            izb.X(pn6Var2, gyb.C6, null);
                                            pn6Var2.setTextSize(1, 15.0f);
                                            int i6 = pm6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                pn6Var2.setText(ki6.M0(2131752572, null));
                                            } else {
                                                pn6Var2.setText(ki6.M0(2131745211, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", pm6Var.K);
                                            bundle3.putString("ephone", pm6Var.J);
                                            bundle3.putString("phoneFormated", pm6Var.H);
                                            bundle3.putInt("prevType", pm6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = pm6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = pm6Var.I;
                                            i32 = ((e) no6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: km6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    pm6 pm6Var2 = pm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(pn6Var, l3f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, l3f.r(-1, -1, 80));
                en9.e(pn6Var);
            }
        }
        z = true;
        jb9Var.setVisibility(!z ? 8 : 0);
        addView(jb9Var, l3f.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(bm.o());
        textView6.setLineSpacing(bm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(ki6.M0(z2 ? 2131745590 : 2131745598, null));
        addView(textView6, l3f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView22, l3f.t(-2, -2, 1, 8, 5, 8, 16));
        b38 b38Var2 = new b38(context, null);
        this.b = b38Var2;
        b38Var2.setText(ki6.M0(z2 ? 2131745597 : 2131745605, null));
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
        n7Var2.setHint(ki6.M0(z2 ? 2131745593 : 2131745601, null));
        n7Var2.addTextChangedListener(new aj(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!ki6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new cu0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(bm.o());
        textView32.setText(ki6.M0(2131747077, null));
        textView32.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = gyb.i6;
        cybVar = ((e) no6Var).resourceProvider;
        int u02 = gyb.u0(i22, cybVar);
        cybVar2 = ((e) no6Var).resourceProvider;
        izb.X(textView32, i22, cybVar2);
        int M2 = bm.M(6.0f);
        int p13 = gyb.p1(0.12f, u02);
        int p122 = gyb.p1(0.15f, u02);
        zv9 g02 = gyb.g0(M2, M2, M2, M2, p13, p122, p122);
        ezb K3 = izb.K(0.12f, i22);
        ezb K22 = izb.K(0.15f, i22);
        cybVar3 = ((e) no6Var).resourceProvider;
        textView32.setBackground(g02);
        izb.j(textView32, g02, K3, K22, cybVar3);
        v9f.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(bm.M(16.0f), bm.M(13.34f), bm.M(16.0f), bm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: om6
            public final /* synthetic */ pm6 b;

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
                final pm6 pm6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = pm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) pm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pm6Var.getContext());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            pm6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        pm6Var.p(true);
                        break;
                    case 1:
                        pm6Var.c(true);
                        break;
                    default:
                        no6 no6Var2 = pm6Var.b0;
                        pn6 pn6Var2 = pm6Var.w;
                        if (pm6Var.Q <= 0 || pm6Var.O == null) {
                            Bundle bundle = pm6Var.T;
                            if (bundle != null && (tL_auth_sentCode = pm6Var.U) != null) {
                                no6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = pm6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.B3(false);
                                        if (!pm6Var.S && !pm6Var.N && !no6Var2.t0) {
                                            pm6Var.N = true;
                                            pn6Var2.invalidate();
                                            izb.X(pn6Var2, gyb.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", pm6Var.K);
                                            bundle2.putString("ephone", pm6Var.J);
                                            bundle2.putString("phoneFormated", pm6Var.H);
                                            pm6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = pm6Var.H;
                                            tL_auth_resendCode.phone_code_hash = pm6Var.I;
                                            i4 = ((e) no6Var2).currentAccount;
                                            no6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: km6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    pm6 pm6Var2 = pm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    pm6Var.N = true;
                                    pn6Var2.invalidate();
                                    izb.X(pn6Var2, gyb.C6, null);
                                    pn6Var2.setTextSize(1, 15.0f);
                                    int i6 = pm6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        pn6Var2.setText(ki6.M0(2131752572, null));
                                    } else {
                                        pn6Var2.setText(ki6.M0(2131745211, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", pm6Var.K);
                                    bundle3.putString("ephone", pm6Var.J);
                                    bundle3.putString("phoneFormated", pm6Var.H);
                                    bundle3.putInt("prevType", pm6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = pm6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = pm6Var.I;
                                    i32 = ((e) no6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: km6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            pm6 pm6Var2 = pm6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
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
        b38Var2.addView(n7Var2, l3f.d(-1, -2.0f, uv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        b38Var2.e(n7Var2);
        b38Var2.addView(textView32, l3f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(b38Var2, l3f.r(-1, -2, 1));
        addView(linearLayout2, l3f.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, l3f.o(-1, -2));
        ql6 ql6Var2 = new ql6(no6Var, context);
        this.d = ql6Var2;
        int i32 = gyb.C6;
        izb.G(ql6Var2, i32, null);
        izb.X(ql6Var2, i32, no6Var.getResourceProvider());
        ql6Var2.setTextSize(1, 14.0f);
        ql6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        ql6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        ql6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: om6
            public final /* synthetic */ pm6 b;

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
                final pm6 pm6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = pm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) pm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pm6Var.getContext());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            pm6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        pm6Var.p(true);
                        break;
                    case 1:
                        pm6Var.c(true);
                        break;
                    default:
                        no6 no6Var2 = pm6Var.b0;
                        pn6 pn6Var2 = pm6Var.w;
                        if (pm6Var.Q <= 0 || pm6Var.O == null) {
                            Bundle bundle = pm6Var.T;
                            if (bundle != null && (tL_auth_sentCode = pm6Var.U) != null) {
                                no6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = pm6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.B3(false);
                                        if (!pm6Var.S && !pm6Var.N && !no6Var2.t0) {
                                            pm6Var.N = true;
                                            pn6Var2.invalidate();
                                            izb.X(pn6Var2, gyb.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", pm6Var.K);
                                            bundle2.putString("ephone", pm6Var.J);
                                            bundle2.putString("phoneFormated", pm6Var.H);
                                            pm6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = pm6Var.H;
                                            tL_auth_resendCode.phone_code_hash = pm6Var.I;
                                            i4 = ((e) no6Var2).currentAccount;
                                            no6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: km6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    pm6 pm6Var2 = pm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    pm6Var.N = true;
                                    pn6Var2.invalidate();
                                    izb.X(pn6Var2, gyb.C6, null);
                                    pn6Var2.setTextSize(1, 15.0f);
                                    int i6 = pm6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        pn6Var2.setText(ki6.M0(2131752572, null));
                                    } else {
                                        pn6Var2.setText(ki6.M0(2131745211, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", pm6Var.K);
                                    bundle3.putString("ephone", pm6Var.J);
                                    bundle3.putString("phoneFormated", pm6Var.H);
                                    bundle3.putInt("prevType", pm6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = pm6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = pm6Var.I;
                                    i322 = ((e) no6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: km6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            pm6 pm6Var2 = pm6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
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
        addView(ql6Var2, l3f.t(-2, -2, 1, 0, 18, 0, 0));
        ql6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(ki6.M0(z2 ? 2131745594 : 2131745602, null));
        izb.X(textView42, gyb.j7, no6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, l3f.d(-1, -2.0f, uv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-bm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(ki6.M0(z2 ? 2131745592 : 2131745600, null));
        izb.X(textView52, gyb.s6, no6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, l3f.d(-1, -2.0f, uv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        pn6 pn6Var2 = new pn6(this, context);
        this.w = pn6Var2;
        izb.G(pn6Var2, i32, null);
        pn6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        pn6Var2.setPadding(bm.M(14.0f), bm.M(8.0f), bm.M(14.0f), bm.M(16.0f));
        pn6Var2.setTextSize(1, 15.0f);
        pn6Var2.setGravity(19);
        final byte b32 = 2;
        pn6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: om6
            public final /* synthetic */ pm6 b;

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
                final pm6 pm6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        n7 n7Var22 = pm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) pm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(pm6Var.getContext());
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            pm6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        pm6Var.p(true);
                        break;
                    case 1:
                        pm6Var.c(true);
                        break;
                    default:
                        no6 no6Var2 = pm6Var.b0;
                        pn6 pn6Var22 = pm6Var.w;
                        if (pm6Var.Q <= 0 || pm6Var.O == null) {
                            Bundle bundle = pm6Var.T;
                            if (bundle != null && (tL_auth_sentCode = pm6Var.U) != null) {
                                no6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = pm6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        bm.B3(false);
                                        if (!pm6Var.S && !pm6Var.N && !no6Var2.t0) {
                                            pm6Var.N = true;
                                            pn6Var22.invalidate();
                                            izb.X(pn6Var22, gyb.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", pm6Var.K);
                                            bundle2.putString("ephone", pm6Var.J);
                                            bundle2.putString("phoneFormated", pm6Var.H);
                                            pm6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = pm6Var.H;
                                            tL_auth_resendCode.phone_code_hash = pm6Var.I;
                                            i4 = ((e) no6Var2).currentAccount;
                                            no6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: km6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    pm6 pm6Var2 = pm6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    pm6Var.N = true;
                                    pn6Var22.invalidate();
                                    izb.X(pn6Var22, gyb.C6, null);
                                    pn6Var22.setTextSize(1, 15.0f);
                                    int i6 = pm6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        pn6Var22.setText(ki6.M0(2131752572, null));
                                    } else {
                                        pn6Var22.setText(ki6.M0(2131745211, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", pm6Var.K);
                                    bundle3.putString("ephone", pm6Var.J);
                                    bundle3.putString("phoneFormated", pm6Var.H);
                                    bundle3.putInt("prevType", pm6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = pm6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = pm6Var.I;
                                    i322 = ((e) no6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: km6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            pm6 pm6Var2 = pm6Var;
                                            switch (b6) {
                                                case 0:
                                                    bm.f3(new mm6(pm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    bm.f3(new mm6(pm6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(pn6Var2, l3f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, l3f.r(-1, -1, 80));
        en9.e(pn6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // vwa
    public final boolean b() {
        return true;
    }

    @Override // vwa
    public final boolean c(boolean z) {
        no6 no6Var = this.b0;
        no6Var.z1(true, true);
        int i = this.G;
        if (i != 0) {
            no6Var.L1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // vwa
    public final void d() {
        this.S = false;
    }

    @Override // vwa
    public final void g() {
        bm.r(this.V);
    }

    @Override // vwa
    public String getHeaderName() {
        return ki6.M0(2131747977, "NewPassword");
    }

    @Override // vwa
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
        no6 no6Var = this.b0;
        no6Var.C1(no6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new jm6(this, tL_auth_signIn, (byte) 0), 10), true);
        no6Var.M1(true, true);
    }

    @Override // vwa
    public final void i() {
        p(true);
    }

    @Override // vwa
    public final void j() {
        bm.g3(new nm6(this, (byte) 3), no6.C0);
    }

    @Override // vwa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // vwa
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // vwa
    public final void m(Bundle bundle, boolean z) {
        pn6 pn6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            izb.X(pn6Var, gyb.C6, null);
            int i = this.F;
            pn6Var.setText(bm.H2(ki6.M0(i == 17 ? 2131745689 : i == 16 ? 2131745687 : i == 3 ? 2131745686 : 2131745688, null), true, bm.M(1.0f), bm.M(1.0f)));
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
        ql6 ql6Var = this.d;
        if (i2 == 17) {
            ql6Var.setVisibility(0);
            ql6Var.setText(bm.H2(ki6.M0(2131753740, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i2 == 16) {
            ql6Var.setVisibility(0);
            ql6Var.setText(bm.H2(ki6.M0(2131753739, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            ql6Var.setVisibility(0);
            ql6Var.setText(bm.H2(ki6.M0(2131753741, null), true, bm.M(-1.0f), bm.M(1.0f)));
        } else {
            ql6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        no6 no6Var = this.b0;
        no6Var.t0 = false;
        pn6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + yf8.g().f(yf8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            ss9.q(null, null, !z2 ? 2131745591 : 2131745599, new Object[]{str}, textView);
        } else {
            ss9.q(null, null, !z2 ? 2131745595 : 2131745603, new Object[]{str, str2}, textView);
        }
        no6Var.O1(n7Var);
        n7Var.requestFocus();
        jb9 jb9Var = this.h;
        if (jb9Var.getAnimatedDrawable() != null) {
            jb9Var.getAnimatedDrawable().J(0, false, false);
        }
        bm.g3(new g76(jb9Var, (byte) 13), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = gyb.s6;
        izb.X(pn6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            pn6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        izb.X(pn6Var, i3, null);
        pn6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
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
        ft8.u(translationY, f73Var, 290L);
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
        nm6 nm6Var = this.V;
        bm.r(nm6Var);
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
        bm.g3(nm6Var, 5000L);
    }

    public final void q() {
        pn6 pn6Var = this.w;
        int i = gyb.s6;
        izb.X(pn6Var, i, null);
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
            textView.setText(ki6.M0(!z2 ? 2131745596 : 2131745604, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(ki6.M0(!z2 ? 2131745594 : 2131745602, null));
        }
        if (!this.y && !this.E) {
            bm.D3(this.a0, n7Var, null);
            bm.D3(this.a0, textView, null);
        }
        nm6 nm6Var = this.W;
        bm.r(nm6Var);
        n(true);
        bm.g3(nm6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // vwa
    public final void updateColors() {
        int i = gyb.A6;
        no6 no6Var = this.b0;
        this.n.setTextColor(no6Var.getThemedColor(i));
        this.r.setTextColor(no6Var.getThemedColor(gyb.x6));
        int themedColor = no6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(no6Var.getThemedColor(gyb.f6));
        n7Var.setHintTextColor(no6Var.getThemedColor(gyb.B6));
        this.b.f();
    }
}
