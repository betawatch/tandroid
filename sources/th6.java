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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class th6 extends ypa {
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
    public final rh6 V;
    public final rh6 W;
    public final byte a;
    public float a0;
    public final qw7 b;
    public final /* synthetic */ rj6 b0;
    public final l7 c;
    public final tg6 d;
    public final TextView e;
    public final TextView f;
    public final t49 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final si6 w;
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
    public th6(rj6 rj6Var, Context context, int i) {
        super(context);
        boolean z;
        wqb wqbVar;
        wqb wqbVar2;
        wqb wqbVar3;
        this.b0 = rj6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new rh6(this, (byte) 1);
        this.W = new rh6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        t49 t49Var = new t49(context);
        this.h = t49Var;
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        t49Var.f(R.raw.bubble, 95, 95, null);
        if (!hm.M1()) {
            Point point = hm.q;
            if (point.x <= point.y || hm.O1()) {
                z = false;
                t49Var.setVisibility(!z ? 8 : 0);
                addView(t49Var, dve.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(hm.o());
                textView.setLineSpacing(hm.L(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(nd6.M0(z2 ? 2131745646 : 2131745654, null));
                addView(textView, dve.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(hm.L(2.0f), 1.0f);
                addView(textView2, dve.t(-2, -2, 1, 8, 5, 8, 16));
                qw7 qw7Var = new qw7(context, null);
                this.b = qw7Var;
                qw7Var.setText(nd6.M0(z2 ? 2131745653 : 2131745661, null));
                l7 l7Var = new l7((byte) 4, context, this);
                this.c = l7Var;
                l7Var.setSingleLine();
                l7Var.setLines(1);
                l7Var.setCursorSize(hm.L(20.0f));
                l7Var.setCursorWidth(1.5f);
                l7Var.setImeOptions(268435461);
                l7Var.setTextSize(1, 18.0f);
                l7Var.setMaxLines(1);
                l7Var.setBackground(null);
                l7Var.setHint(nd6.M0(z2 ? 2131745649 : 2131745657, null));
                l7Var.addTextChangedListener(new gj(this));
                l7Var.setEllipsizeByGradient(true);
                l7Var.setInputType(1);
                l7Var.setTypeface(Typeface.DEFAULT);
                l7Var.setGravity(!nd6.a0 ? 5 : 3);
                l7Var.setOnFocusChangeListener(new ut0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(hm.o());
                textView3.setText(nd6.M0(2131747130, null));
                textView3.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
                textView3.setGravity(17);
                int i2 = brb.o6;
                wqbVar = ((e) rj6Var).resourceProvider;
                int v0 = brb.v0(i2, wqbVar);
                wqbVar2 = ((e) rj6Var).resourceProvider;
                asb.X(textView3, i2, wqbVar2);
                int L = hm.L(6.0f);
                int p1 = brb.p1(0.12f, v0);
                int p12 = brb.p1(0.15f, v0);
                hg0 i0 = brb.i0(L, L, L, L, p1, p12, p12);
                wrb K = asb.K(0.12f, i2);
                wrb K2 = asb.K(0.15f, i2);
                wqbVar3 = ((e) rj6Var).resourceProvider;
                textView3.setBackground(i0);
                asb.j(textView3, i0, K, K2, wqbVar3);
                s1f.b(textView3, 0.1f, 1.5f);
                l7Var.setPadding(hm.L(16.0f), hm.L(13.34f), hm.L(16.0f), hm.L(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: sh6
                    public final /* synthetic */ th6 b;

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
                        final th6 th6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = th6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) th6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(th6Var.getContext());
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    th6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                th6Var.p(true);
                                break;
                            case 1:
                                th6Var.c(true);
                                break;
                            default:
                                rj6 rj6Var2 = th6Var.b0;
                                si6 si6Var = th6Var.w;
                                if (th6Var.Q <= 0 || th6Var.O == null) {
                                    Bundle bundle = th6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = th6Var.U) != null) {
                                        rj6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = th6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                hm.y3(false);
                                                if (!th6Var.S && !th6Var.N && !rj6Var2.r0) {
                                                    th6Var.N = true;
                                                    si6Var.invalidate();
                                                    asb.X(si6Var, brb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", th6Var.K);
                                                    bundle2.putString("ephone", th6Var.J);
                                                    bundle2.putString("phoneFormated", th6Var.H);
                                                    th6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = th6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = th6Var.I;
                                                    i4 = ((e) rj6Var2).currentAccount;
                                                    rj6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: oh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            th6 th6Var2 = th6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    hm.c3(new qh6(th6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    hm.c3(new qh6(th6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            th6Var.N = true;
                                            si6Var.invalidate();
                                            asb.X(si6Var, brb.I6, null);
                                            si6Var.setTextSize(1, 15.0f);
                                            int i6 = th6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                si6Var.setText(nd6.M0(2131752546, null));
                                            } else {
                                                si6Var.setText(nd6.M0(2131745273, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", th6Var.K);
                                            bundle3.putString("ephone", th6Var.J);
                                            bundle3.putString("phoneFormated", th6Var.H);
                                            bundle3.putInt("prevType", th6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = th6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = th6Var.I;
                                            i3 = ((e) rj6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: oh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    th6 th6Var2 = th6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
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
                qw7Var.addView(l7Var, dve.d(-1, -2.0f, op7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                qw7Var.e(l7Var);
                qw7Var.addView(textView3, dve.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(qw7Var, dve.r(-1, -2, 1));
                addView(linearLayout, dve.t(-1, -2, 1, 16, 3, 16, 0));
                l7Var.setOnEditorActionListener(new j(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, dve.o(-1, -2));
                tg6 tg6Var = new tg6(rj6Var, context);
                this.d = tg6Var;
                int i3 = brb.I6;
                asb.G(tg6Var, i3, null);
                asb.X(tg6Var, i3, rj6Var.getResourceProvider());
                tg6Var.setTextSize(1, 14.0f);
                tg6Var.setLineSpacing(hm.L(2.0f), 1.0f);
                tg6Var.setPadding(hm.L(14.0f), hm.L(8.0f), hm.L(14.0f), hm.L(16.0f));
                tg6Var.setOnClickListener(new View.OnClickListener(this) { // from class: sh6
                    public final /* synthetic */ th6 b;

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
                        final th6 th6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                l7 l7Var2 = th6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) th6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(th6Var.getContext());
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    th6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                th6Var.p(true);
                                break;
                            case 1:
                                th6Var.c(true);
                                break;
                            default:
                                rj6 rj6Var2 = th6Var.b0;
                                si6 si6Var = th6Var.w;
                                if (th6Var.Q <= 0 || th6Var.O == null) {
                                    Bundle bundle = th6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = th6Var.U) != null) {
                                        rj6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = th6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                hm.y3(false);
                                                if (!th6Var.S && !th6Var.N && !rj6Var2.r0) {
                                                    th6Var.N = true;
                                                    si6Var.invalidate();
                                                    asb.X(si6Var, brb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", th6Var.K);
                                                    bundle2.putString("ephone", th6Var.J);
                                                    bundle2.putString("phoneFormated", th6Var.H);
                                                    th6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = th6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = th6Var.I;
                                                    i4 = ((e) rj6Var2).currentAccount;
                                                    rj6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: oh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            th6 th6Var2 = th6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            th6Var.N = true;
                                            si6Var.invalidate();
                                            asb.X(si6Var, brb.I6, null);
                                            si6Var.setTextSize(1, 15.0f);
                                            int i6 = th6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                si6Var.setText(nd6.M0(2131752546, null));
                                            } else {
                                                si6Var.setText(nd6.M0(2131745273, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", th6Var.K);
                                            bundle3.putString("ephone", th6Var.J);
                                            bundle3.putString("phoneFormated", th6Var.H);
                                            bundle3.putInt("prevType", th6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = th6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = th6Var.I;
                                            i32 = ((e) rj6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: oh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    th6 th6Var2 = th6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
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
                addView(tg6Var, dve.t(-2, -2, 1, 0, 18, 0, 0));
                tg6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(nd6.M0(z2 ? 2131745650 : 2131745658, null));
                asb.X(textView4, brb.p7, rj6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, dve.d(-1, -2.0f, op7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-hm.L(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(nd6.M0(z2 ? 2131745648 : 2131745656, null));
                asb.X(textView5, brb.y6, rj6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, dve.d(-1, -2.0f, op7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                si6 si6Var = new si6(this, context);
                this.w = si6Var;
                asb.G(si6Var, i3, null);
                si6Var.setLineSpacing(hm.L(2.0f), 1.0f);
                si6Var.setPadding(hm.L(14.0f), hm.L(8.0f), hm.L(14.0f), hm.L(16.0f));
                si6Var.setTextSize(1, 15.0f);
                si6Var.setGravity(19);
                final byte b3 = 2;
                si6Var.setOnClickListener(new View.OnClickListener(this) { // from class: sh6
                    public final /* synthetic */ th6 b;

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
                        final th6 th6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                l7 l7Var2 = th6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) th6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(th6Var.getContext());
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    th6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                th6Var.p(true);
                                break;
                            case 1:
                                th6Var.c(true);
                                break;
                            default:
                                rj6 rj6Var2 = th6Var.b0;
                                si6 si6Var2 = th6Var.w;
                                if (th6Var.Q <= 0 || th6Var.O == null) {
                                    Bundle bundle = th6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = th6Var.U) != null) {
                                        rj6Var2.q1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = th6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                hm.y3(false);
                                                if (!th6Var.S && !th6Var.N && !rj6Var2.r0) {
                                                    th6Var.N = true;
                                                    si6Var2.invalidate();
                                                    asb.X(si6Var2, brb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", th6Var.K);
                                                    bundle2.putString("ephone", th6Var.J);
                                                    bundle2.putString("phoneFormated", th6Var.H);
                                                    th6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = th6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = th6Var.I;
                                                    i4 = ((e) rj6Var2).currentAccount;
                                                    rj6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: oh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            th6 th6Var2 = th6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            th6Var.N = true;
                                            si6Var2.invalidate();
                                            asb.X(si6Var2, brb.I6, null);
                                            si6Var2.setTextSize(1, 15.0f);
                                            int i6 = th6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                si6Var2.setText(nd6.M0(2131752546, null));
                                            } else {
                                                si6Var2.setText(nd6.M0(2131745273, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", th6Var.K);
                                            bundle3.putString("ephone", th6Var.J);
                                            bundle3.putString("phoneFormated", th6Var.H);
                                            bundle3.putInt("prevType", th6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = th6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = th6Var.I;
                                            i32 = ((e) rj6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: oh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    th6 th6Var2 = th6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(si6Var, dve.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, dve.r(-1, -1, 80));
                gq9.c(si6Var);
            }
        }
        z = true;
        t49Var.setVisibility(!z ? 8 : 0);
        addView(t49Var, dve.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(hm.o());
        textView6.setLineSpacing(hm.L(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(nd6.M0(z2 ? 2131745646 : 2131745654, null));
        addView(textView6, dve.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView22, dve.t(-2, -2, 1, 8, 5, 8, 16));
        qw7 qw7Var2 = new qw7(context, null);
        this.b = qw7Var2;
        qw7Var2.setText(nd6.M0(z2 ? 2131745653 : 2131745661, null));
        l7 l7Var2 = new l7((byte) 4, context, this);
        this.c = l7Var2;
        l7Var2.setSingleLine();
        l7Var2.setLines(1);
        l7Var2.setCursorSize(hm.L(20.0f));
        l7Var2.setCursorWidth(1.5f);
        l7Var2.setImeOptions(268435461);
        l7Var2.setTextSize(1, 18.0f);
        l7Var2.setMaxLines(1);
        l7Var2.setBackground(null);
        l7Var2.setHint(nd6.M0(z2 ? 2131745649 : 2131745657, null));
        l7Var2.addTextChangedListener(new gj(this));
        l7Var2.setEllipsizeByGradient(true);
        l7Var2.setInputType(1);
        l7Var2.setTypeface(Typeface.DEFAULT);
        l7Var2.setGravity(!nd6.a0 ? 5 : 3);
        l7Var2.setOnFocusChangeListener(new ut0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(hm.o());
        textView32.setText(nd6.M0(2131747130, null));
        textView32.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
        textView32.setGravity(17);
        int i22 = brb.o6;
        wqbVar = ((e) rj6Var).resourceProvider;
        int v02 = brb.v0(i22, wqbVar);
        wqbVar2 = ((e) rj6Var).resourceProvider;
        asb.X(textView32, i22, wqbVar2);
        int L2 = hm.L(6.0f);
        int p13 = brb.p1(0.12f, v02);
        int p122 = brb.p1(0.15f, v02);
        hg0 i02 = brb.i0(L2, L2, L2, L2, p13, p122, p122);
        wrb K3 = asb.K(0.12f, i22);
        wrb K22 = asb.K(0.15f, i22);
        wqbVar3 = ((e) rj6Var).resourceProvider;
        textView32.setBackground(i02);
        asb.j(textView32, i02, K3, K22, wqbVar3);
        s1f.b(textView32, 0.1f, 1.5f);
        l7Var2.setPadding(hm.L(16.0f), hm.L(13.34f), hm.L(16.0f), hm.L(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: sh6
            public final /* synthetic */ th6 b;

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
                final th6 th6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = th6Var.c;
                        try {
                            charSequence = ((ClipboardManager) th6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(th6Var.getContext());
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            th6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        th6Var.p(true);
                        break;
                    case 1:
                        th6Var.c(true);
                        break;
                    default:
                        rj6 rj6Var2 = th6Var.b0;
                        si6 si6Var2 = th6Var.w;
                        if (th6Var.Q <= 0 || th6Var.O == null) {
                            Bundle bundle = th6Var.T;
                            if (bundle != null && (tL_auth_sentCode = th6Var.U) != null) {
                                rj6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = th6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        hm.y3(false);
                                        if (!th6Var.S && !th6Var.N && !rj6Var2.r0) {
                                            th6Var.N = true;
                                            si6Var2.invalidate();
                                            asb.X(si6Var2, brb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", th6Var.K);
                                            bundle2.putString("ephone", th6Var.J);
                                            bundle2.putString("phoneFormated", th6Var.H);
                                            th6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = th6Var.H;
                                            tL_auth_resendCode.phone_code_hash = th6Var.I;
                                            i4 = ((e) rj6Var2).currentAccount;
                                            rj6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: oh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    th6 th6Var2 = th6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    th6Var.N = true;
                                    si6Var2.invalidate();
                                    asb.X(si6Var2, brb.I6, null);
                                    si6Var2.setTextSize(1, 15.0f);
                                    int i6 = th6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        si6Var2.setText(nd6.M0(2131752546, null));
                                    } else {
                                        si6Var2.setText(nd6.M0(2131745273, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", th6Var.K);
                                    bundle3.putString("ephone", th6Var.J);
                                    bundle3.putString("phoneFormated", th6Var.H);
                                    bundle3.putInt("prevType", th6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = th6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = th6Var.I;
                                    i32 = ((e) rj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: oh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            th6 th6Var2 = th6Var;
                                            switch (b6) {
                                                case 0:
                                                    hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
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
        qw7Var2.addView(l7Var2, dve.d(-1, -2.0f, op7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        qw7Var2.e(l7Var2);
        qw7Var2.addView(textView32, dve.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(qw7Var2, dve.r(-1, -2, 1));
        addView(linearLayout2, dve.t(-1, -2, 1, 16, 3, 16, 0));
        l7Var2.setOnEditorActionListener(new j(this, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, dve.o(-1, -2));
        tg6 tg6Var2 = new tg6(rj6Var, context);
        this.d = tg6Var2;
        int i32 = brb.I6;
        asb.G(tg6Var2, i32, null);
        asb.X(tg6Var2, i32, rj6Var.getResourceProvider());
        tg6Var2.setTextSize(1, 14.0f);
        tg6Var2.setLineSpacing(hm.L(2.0f), 1.0f);
        tg6Var2.setPadding(hm.L(14.0f), hm.L(8.0f), hm.L(14.0f), hm.L(16.0f));
        tg6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: sh6
            public final /* synthetic */ th6 b;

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
                final th6 th6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        l7 l7Var22 = th6Var.c;
                        try {
                            charSequence = ((ClipboardManager) th6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(th6Var.getContext());
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            th6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        th6Var.p(true);
                        break;
                    case 1:
                        th6Var.c(true);
                        break;
                    default:
                        rj6 rj6Var2 = th6Var.b0;
                        si6 si6Var2 = th6Var.w;
                        if (th6Var.Q <= 0 || th6Var.O == null) {
                            Bundle bundle = th6Var.T;
                            if (bundle != null && (tL_auth_sentCode = th6Var.U) != null) {
                                rj6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = th6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        hm.y3(false);
                                        if (!th6Var.S && !th6Var.N && !rj6Var2.r0) {
                                            th6Var.N = true;
                                            si6Var2.invalidate();
                                            asb.X(si6Var2, brb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", th6Var.K);
                                            bundle2.putString("ephone", th6Var.J);
                                            bundle2.putString("phoneFormated", th6Var.H);
                                            th6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = th6Var.H;
                                            tL_auth_resendCode.phone_code_hash = th6Var.I;
                                            i4 = ((e) rj6Var2).currentAccount;
                                            rj6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: oh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    th6 th6Var2 = th6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    th6Var.N = true;
                                    si6Var2.invalidate();
                                    asb.X(si6Var2, brb.I6, null);
                                    si6Var2.setTextSize(1, 15.0f);
                                    int i6 = th6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        si6Var2.setText(nd6.M0(2131752546, null));
                                    } else {
                                        si6Var2.setText(nd6.M0(2131745273, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", th6Var.K);
                                    bundle3.putString("ephone", th6Var.J);
                                    bundle3.putString("phoneFormated", th6Var.H);
                                    bundle3.putInt("prevType", th6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = th6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = th6Var.I;
                                    i322 = ((e) rj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: oh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            th6 th6Var2 = th6Var;
                                            switch (b6) {
                                                case 0:
                                                    hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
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
        addView(tg6Var2, dve.t(-2, -2, 1, 0, 18, 0, 0));
        tg6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(nd6.M0(z2 ? 2131745650 : 2131745658, null));
        asb.X(textView42, brb.p7, rj6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, dve.d(-1, -2.0f, op7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-hm.L(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(nd6.M0(z2 ? 2131745648 : 2131745656, null));
        asb.X(textView52, brb.y6, rj6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, dve.d(-1, -2.0f, op7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        si6 si6Var2 = new si6(this, context);
        this.w = si6Var2;
        asb.G(si6Var2, i32, null);
        si6Var2.setLineSpacing(hm.L(2.0f), 1.0f);
        si6Var2.setPadding(hm.L(14.0f), hm.L(8.0f), hm.L(14.0f), hm.L(16.0f));
        si6Var2.setTextSize(1, 15.0f);
        si6Var2.setGravity(19);
        final byte b32 = 2;
        si6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: sh6
            public final /* synthetic */ th6 b;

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
                final th6 th6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        l7 l7Var22 = th6Var.c;
                        try {
                            charSequence = ((ClipboardManager) th6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(th6Var.getContext());
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            th6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        th6Var.p(true);
                        break;
                    case 1:
                        th6Var.c(true);
                        break;
                    default:
                        rj6 rj6Var2 = th6Var.b0;
                        si6 si6Var22 = th6Var.w;
                        if (th6Var.Q <= 0 || th6Var.O == null) {
                            Bundle bundle = th6Var.T;
                            if (bundle != null && (tL_auth_sentCode = th6Var.U) != null) {
                                rj6Var2.q1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = th6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        hm.y3(false);
                                        if (!th6Var.S && !th6Var.N && !rj6Var2.r0) {
                                            th6Var.N = true;
                                            si6Var22.invalidate();
                                            asb.X(si6Var22, brb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", th6Var.K);
                                            bundle2.putString("ephone", th6Var.J);
                                            bundle2.putString("phoneFormated", th6Var.H);
                                            th6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = th6Var.H;
                                            tL_auth_resendCode.phone_code_hash = th6Var.I;
                                            i4 = ((e) rj6Var2).currentAccount;
                                            rj6Var2.B1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: oh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    th6 th6Var2 = th6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    th6Var.N = true;
                                    si6Var22.invalidate();
                                    asb.X(si6Var22, brb.I6, null);
                                    si6Var22.setTextSize(1, 15.0f);
                                    int i6 = th6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        si6Var22.setText(nd6.M0(2131752546, null));
                                    } else {
                                        si6Var22.setText(nd6.M0(2131745273, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", th6Var.K);
                                    bundle3.putString("ephone", th6Var.J);
                                    bundle3.putString("phoneFormated", th6Var.H);
                                    bundle3.putInt("prevType", th6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = th6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = th6Var.I;
                                    i322 = ((e) rj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: oh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            th6 th6Var2 = th6Var;
                                            switch (b6) {
                                                case 0:
                                                    hm.c3(new qh6(th6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    hm.c3(new qh6(th6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(si6Var2, dve.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, dve.r(-1, -1, 80));
        gq9.c(si6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // ypa
    public final boolean b() {
        return true;
    }

    @Override // ypa
    public final boolean c(boolean z) {
        rj6 rj6Var = this.b0;
        rj6Var.y1(true, true);
        int i = this.G;
        if (i != 0) {
            rj6Var.J1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // ypa
    public final void d() {
        this.S = false;
    }

    @Override // ypa
    public final void g() {
        hm.r(this.V);
    }

    @Override // ypa
    public String getHeaderName() {
        return nd6.M0(2131747988, "NewPassword");
    }

    @Override // ypa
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
        rj6 rj6Var = this.b0;
        rj6Var.B1(rj6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new nh6(this, tL_auth_signIn, (byte) 0), 10), true);
        rj6Var.K1(true, true);
    }

    @Override // ypa
    public final void i() {
        p(true);
    }

    @Override // ypa
    public final void j() {
        hm.d3(new rh6(this, (byte) 3), rj6.A0);
    }

    @Override // ypa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // ypa
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // ypa
    public final void m(Bundle bundle, boolean z) {
        si6 si6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            asb.X(si6Var, brb.I6, null);
            int i = this.F;
            si6Var.setText(hm.E2(nd6.M0(i == 17 ? 2131745745 : i == 16 ? 2131745743 : i == 3 ? 2131745742 : 2131745744, null), true, hm.L(1.0f), hm.L(1.0f)));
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
        tg6 tg6Var = this.d;
        if (i2 == 17) {
            tg6Var.setVisibility(0);
            tg6Var.setText(hm.E2(nd6.M0(2131753715, null), true, hm.L(-1.0f), hm.L(1.0f)));
        } else if (i2 == 16) {
            tg6Var.setVisibility(0);
            tg6Var.setText(hm.E2(nd6.M0(2131753714, null), true, hm.L(-1.0f), hm.L(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            tg6Var.setVisibility(0);
            tg6Var.setText(hm.E2(nd6.M0(2131753716, null), true, hm.L(-1.0f), hm.L(1.0f)));
        } else {
            tg6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        rj6 rj6Var = this.b0;
        rj6Var.r0 = false;
        si6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + o98.f().e(o98.h(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            mk9.r(null, null, !z2 ? 2131745647 : 2131745655, new Object[]{str}, textView);
        } else {
            mk9.r(null, null, !z2 ? 2131745651 : 2131745659, new Object[]{str, str2}, textView);
        }
        rj6Var.M1(l7Var);
        l7Var.requestFocus();
        t49 t49Var = this.h;
        if (t49Var.getAnimatedDrawable() != null) {
            t49Var.getAnimatedDrawable().I(0, false, false);
        }
        hm.d3(new z76(t49Var, (byte) 10), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = brb.y6;
        asb.X(si6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            si6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        asb.X(si6Var, i3, null);
        si6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new by3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * hm.L(-5.0f));
        r53 r53Var = r53.h;
        um8.t(translationY, r53Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * hm.L(this.y ? 5.0f : -5.0f)).setInterpolator(r53Var).setDuration(290L).start();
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
        rh6 rh6Var = this.V;
        hm.r(rh6Var);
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
                r53 r53Var = r53.h;
                scaleY.setInterpolator(r53Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = hm.L(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(r53Var).setDuration(300L).start();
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
                    f2 = hm.L(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        hm.d3(rh6Var, 5000L);
    }

    public final void q() {
        si6 si6Var = this.w;
        int i = brb.y6;
        asb.X(si6Var, i, null);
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
            fd4.g(e, true);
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
            textView.setText(nd6.M0(!z2 ? 2131745652 : 2131745660, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(nd6.M0(!z2 ? 2131745650 : 2131745658, null));
        }
        if (!this.y && !this.E) {
            hm.A3(this.a0, l7Var, null);
            hm.A3(this.a0, textView, null);
        }
        rh6 rh6Var = this.W;
        hm.r(rh6Var);
        n(true);
        hm.d3(rh6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // ypa
    public final void updateColors() {
        int i = brb.G6;
        rj6 rj6Var = this.b0;
        this.n.setTextColor(rj6Var.getThemedColor(i));
        this.r.setTextColor(rj6Var.getThemedColor(brb.D6));
        int themedColor = rj6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(rj6Var.getThemedColor(brb.l6));
        l7Var.setHintTextColor(rj6Var.getThemedColor(brb.H6));
        this.b.f();
    }
}
