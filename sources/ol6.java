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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ol6 extends hva {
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
    public final ml6 V;
    public final ml6 W;
    public final byte a;
    public float a0;
    public final r18 b;
    public final /* synthetic */ nn6 b0;
    public final n7 c;
    public final pk6 d;
    public final TextView e;
    public final TextView f;
    public final ca9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final om6 w;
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
    public ol6(nn6 nn6Var, Context context, int i) {
        super(context);
        boolean z;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        this.b0 = nn6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.E = false;
        this.P = new Object();
        this.Q = 60000;
        this.V = new ml6(this, (byte) 1);
        this.W = new ml6(this, (byte) 2);
        this.a0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        ca9 ca9Var = new ca9(context);
        this.h = ca9Var;
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        ca9Var.f(R.raw.bubble, 95, 95, null);
        if (!am.P1()) {
            Point point = am.q;
            if (point.x <= point.y || am.R1()) {
                z = false;
                ca9Var.setVisibility(!z ? 8 : 0);
                addView(ca9Var, b1f.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(am.o());
                textView.setLineSpacing(am.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(jh6.M0(z2 ? 2131745606 : 2131745614, null));
                addView(textView, b1f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(am.M(2.0f), 1.0f);
                addView(textView2, b1f.t(-2, -2, 1, 8, 5, 8, 16));
                r18 r18Var = new r18(context, null);
                this.b = r18Var;
                r18Var.setText(jh6.M0(z2 ? 2131745613 : 2131745621, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(am.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(jh6.M0(z2 ? 2131745609 : 2131745617, null));
                n7Var.addTextChangedListener(new zi(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!jh6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new cu0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(am.o());
                textView3.setText(jh6.M0(2131747093, null));
                textView3.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = jwb.o6;
                ewbVar = ((e) nn6Var).resourceProvider;
                int w0 = jwb.w0(i2, ewbVar);
                ewbVar2 = ((e) nn6Var).resourceProvider;
                hxb.X(textView3, i2, ewbVar2);
                int M = am.M(6.0f);
                int r1 = jwb.r1(0.12f, w0);
                int r12 = jwb.r1(0.15f, w0);
                pg0 i0 = jwb.i0(M, M, M, M, r1, r12, r12);
                dxb K = hxb.K(0.12f, i2);
                dxb K2 = hxb.K(0.15f, i2);
                ewbVar3 = ((e) nn6Var).resourceProvider;
                textView3.setBackground(i0);
                hxb.j(textView3, i0, K, K2, ewbVar3);
                n7f.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(am.M(16.0f), am.M(13.34f), am.M(16.0f), am.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: nl6
                    public final /* synthetic */ ol6 b;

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
                        final ol6 ol6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = ol6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ol6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ol6Var.getContext());
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ol6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ol6Var.p(true);
                                break;
                            case 1:
                                ol6Var.c(true);
                                break;
                            default:
                                nn6 nn6Var2 = ol6Var.b0;
                                om6 om6Var = ol6Var.w;
                                if (ol6Var.Q <= 0 || ol6Var.O == null) {
                                    Bundle bundle = ol6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = ol6Var.U) != null) {
                                        nn6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ol6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                am.B3(false);
                                                if (!ol6Var.S && !ol6Var.N && !nn6Var2.t0) {
                                                    ol6Var.N = true;
                                                    om6Var.invalidate();
                                                    hxb.X(om6Var, jwb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ol6Var.K);
                                                    bundle2.putString("ephone", ol6Var.J);
                                                    bundle2.putString("phoneFormated", ol6Var.H);
                                                    ol6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ol6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = ol6Var.I;
                                                    i4 = ((e) nn6Var2).currentAccount;
                                                    nn6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: jl6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            ol6 ol6Var2 = ol6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    am.f3(new ll6(ol6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    am.f3(new ll6(ol6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ol6Var.N = true;
                                            om6Var.invalidate();
                                            hxb.X(om6Var, jwb.I6, null);
                                            om6Var.setTextSize(1, 15.0f);
                                            int i6 = ol6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                om6Var.setText(jh6.M0(2131752572, null));
                                            } else {
                                                om6Var.setText(jh6.M0(2131745227, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ol6Var.K);
                                            bundle3.putString("ephone", ol6Var.J);
                                            bundle3.putString("phoneFormated", ol6Var.H);
                                            bundle3.putInt("prevType", ol6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ol6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = ol6Var.I;
                                            i3 = ((e) nn6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: jl6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ol6 ol6Var2 = ol6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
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
                r18Var.addView(n7Var, b1f.d(-1, -2.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                r18Var.e(n7Var);
                r18Var.addView(textView3, b1f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(r18Var, b1f.r(-1, -2, 1));
                addView(linearLayout, b1f.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, b1f.o(-1, -2));
                pk6 pk6Var = new pk6(nn6Var, context);
                this.d = pk6Var;
                int i3 = jwb.I6;
                hxb.G(pk6Var, i3, null);
                hxb.X(pk6Var, i3, nn6Var.getResourceProvider());
                pk6Var.setTextSize(1, 14.0f);
                pk6Var.setLineSpacing(am.M(2.0f), 1.0f);
                pk6Var.setPadding(am.M(14.0f), am.M(8.0f), am.M(14.0f), am.M(16.0f));
                pk6Var.setOnClickListener(new View.OnClickListener(this) { // from class: nl6
                    public final /* synthetic */ ol6 b;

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
                        final ol6 ol6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = ol6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ol6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ol6Var.getContext());
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ol6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ol6Var.p(true);
                                break;
                            case 1:
                                ol6Var.c(true);
                                break;
                            default:
                                nn6 nn6Var2 = ol6Var.b0;
                                om6 om6Var = ol6Var.w;
                                if (ol6Var.Q <= 0 || ol6Var.O == null) {
                                    Bundle bundle = ol6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = ol6Var.U) != null) {
                                        nn6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ol6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                am.B3(false);
                                                if (!ol6Var.S && !ol6Var.N && !nn6Var2.t0) {
                                                    ol6Var.N = true;
                                                    om6Var.invalidate();
                                                    hxb.X(om6Var, jwb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ol6Var.K);
                                                    bundle2.putString("ephone", ol6Var.J);
                                                    bundle2.putString("phoneFormated", ol6Var.H);
                                                    ol6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ol6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = ol6Var.I;
                                                    i4 = ((e) nn6Var2).currentAccount;
                                                    nn6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: jl6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            ol6 ol6Var2 = ol6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ol6Var.N = true;
                                            om6Var.invalidate();
                                            hxb.X(om6Var, jwb.I6, null);
                                            om6Var.setTextSize(1, 15.0f);
                                            int i6 = ol6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                om6Var.setText(jh6.M0(2131752572, null));
                                            } else {
                                                om6Var.setText(jh6.M0(2131745227, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ol6Var.K);
                                            bundle3.putString("ephone", ol6Var.J);
                                            bundle3.putString("phoneFormated", ol6Var.H);
                                            bundle3.putInt("prevType", ol6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ol6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = ol6Var.I;
                                            i32 = ((e) nn6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: jl6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ol6 ol6Var2 = ol6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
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
                addView(pk6Var, b1f.t(-2, -2, 1, 0, 18, 0, 0));
                pk6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(jh6.M0(z2 ? 2131745610 : 2131745618, null));
                hxb.X(textView4, jwb.p7, nn6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, b1f.d(-1, -2.0f, ru7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-am.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(jh6.M0(z2 ? 2131745608 : 2131745616, null));
                hxb.X(textView5, jwb.y6, nn6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, b1f.d(-1, -2.0f, ru7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                om6 om6Var = new om6(this, context);
                this.w = om6Var;
                hxb.G(om6Var, i3, null);
                om6Var.setLineSpacing(am.M(2.0f), 1.0f);
                om6Var.setPadding(am.M(14.0f), am.M(8.0f), am.M(14.0f), am.M(16.0f));
                om6Var.setTextSize(1, 15.0f);
                om6Var.setGravity(19);
                final byte b3 = 2;
                om6Var.setOnClickListener(new View.OnClickListener(this) { // from class: nl6
                    public final /* synthetic */ ol6 b;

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
                        final ol6 ol6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                n7 n7Var2 = ol6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ol6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ol6Var.getContext());
                                } catch (Exception e) {
                                    lf4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ol6Var.E = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ol6Var.p(true);
                                break;
                            case 1:
                                ol6Var.c(true);
                                break;
                            default:
                                nn6 nn6Var2 = ol6Var.b0;
                                om6 om6Var2 = ol6Var.w;
                                if (ol6Var.Q <= 0 || ol6Var.O == null) {
                                    Bundle bundle = ol6Var.T;
                                    if (bundle != null && (tL_auth_sentCode = ol6Var.U) != null) {
                                        nn6Var2.r1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ol6Var.F;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                am.B3(false);
                                                if (!ol6Var.S && !ol6Var.N && !nn6Var2.t0) {
                                                    ol6Var.N = true;
                                                    om6Var2.invalidate();
                                                    hxb.X(om6Var2, jwb.I6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ol6Var.K);
                                                    bundle2.putString("ephone", ol6Var.J);
                                                    bundle2.putString("phoneFormated", ol6Var.H);
                                                    ol6Var.S = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ol6Var.H;
                                                    tL_auth_resendCode.phone_code_hash = ol6Var.I;
                                                    i4 = ((e) nn6Var2).currentAccount;
                                                    nn6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: jl6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            ol6 ol6Var2 = ol6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ol6Var.N = true;
                                            om6Var2.invalidate();
                                            hxb.X(om6Var2, jwb.I6, null);
                                            om6Var2.setTextSize(1, 15.0f);
                                            int i6 = ol6Var.F;
                                            if (i6 == 4 || i6 == 11) {
                                                om6Var2.setText(jh6.M0(2131752572, null));
                                            } else {
                                                om6Var2.setText(jh6.M0(2131745227, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ol6Var.K);
                                            bundle3.putString("ephone", ol6Var.J);
                                            bundle3.putString("phoneFormated", ol6Var.H);
                                            bundle3.putInt("prevType", ol6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ol6Var.H;
                                            tL_auth_resendCode2.phone_code_hash = ol6Var.I;
                                            i32 = ((e) nn6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: jl6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ol6 ol6Var2 = ol6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(om6Var, b1f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, b1f.r(-1, -1, 80));
                op9.d(om6Var);
            }
        }
        z = true;
        ca9Var.setVisibility(!z ? 8 : 0);
        addView(ca9Var, b1f.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(am.o());
        textView6.setLineSpacing(am.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(jh6.M0(z2 ? 2131745606 : 2131745614, null));
        addView(textView6, b1f.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(am.M(2.0f), 1.0f);
        addView(textView22, b1f.t(-2, -2, 1, 8, 5, 8, 16));
        r18 r18Var2 = new r18(context, null);
        this.b = r18Var2;
        r18Var2.setText(jh6.M0(z2 ? 2131745613 : 2131745621, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(am.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(jh6.M0(z2 ? 2131745609 : 2131745617, null));
        n7Var2.addTextChangedListener(new zi(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!jh6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new cu0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(am.o());
        textView32.setText(jh6.M0(2131747093, null));
        textView32.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = jwb.o6;
        ewbVar = ((e) nn6Var).resourceProvider;
        int w02 = jwb.w0(i22, ewbVar);
        ewbVar2 = ((e) nn6Var).resourceProvider;
        hxb.X(textView32, i22, ewbVar2);
        int M2 = am.M(6.0f);
        int r13 = jwb.r1(0.12f, w02);
        int r122 = jwb.r1(0.15f, w02);
        pg0 i02 = jwb.i0(M2, M2, M2, M2, r13, r122, r122);
        dxb K3 = hxb.K(0.12f, i22);
        dxb K22 = hxb.K(0.15f, i22);
        ewbVar3 = ((e) nn6Var).resourceProvider;
        textView32.setBackground(i02);
        hxb.j(textView32, i02, K3, K22, ewbVar3);
        n7f.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(am.M(16.0f), am.M(13.34f), am.M(16.0f), am.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: nl6
            public final /* synthetic */ ol6 b;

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
                final ol6 ol6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = ol6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ol6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ol6Var.getContext());
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ol6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ol6Var.p(true);
                        break;
                    case 1:
                        ol6Var.c(true);
                        break;
                    default:
                        nn6 nn6Var2 = ol6Var.b0;
                        om6 om6Var2 = ol6Var.w;
                        if (ol6Var.Q <= 0 || ol6Var.O == null) {
                            Bundle bundle = ol6Var.T;
                            if (bundle != null && (tL_auth_sentCode = ol6Var.U) != null) {
                                nn6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ol6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        am.B3(false);
                                        if (!ol6Var.S && !ol6Var.N && !nn6Var2.t0) {
                                            ol6Var.N = true;
                                            om6Var2.invalidate();
                                            hxb.X(om6Var2, jwb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ol6Var.K);
                                            bundle2.putString("ephone", ol6Var.J);
                                            bundle2.putString("phoneFormated", ol6Var.H);
                                            ol6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ol6Var.H;
                                            tL_auth_resendCode.phone_code_hash = ol6Var.I;
                                            i4 = ((e) nn6Var2).currentAccount;
                                            nn6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: jl6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ol6 ol6Var2 = ol6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ol6Var.N = true;
                                    om6Var2.invalidate();
                                    hxb.X(om6Var2, jwb.I6, null);
                                    om6Var2.setTextSize(1, 15.0f);
                                    int i6 = ol6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        om6Var2.setText(jh6.M0(2131752572, null));
                                    } else {
                                        om6Var2.setText(jh6.M0(2131745227, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ol6Var.K);
                                    bundle3.putString("ephone", ol6Var.J);
                                    bundle3.putString("phoneFormated", ol6Var.H);
                                    bundle3.putInt("prevType", ol6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ol6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = ol6Var.I;
                                    i32 = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: jl6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ol6 ol6Var2 = ol6Var;
                                            switch (b6) {
                                                case 0:
                                                    am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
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
        r18Var2.addView(n7Var2, b1f.d(-1, -2.0f, ru7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        r18Var2.e(n7Var2);
        r18Var2.addView(textView32, b1f.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(r18Var2, b1f.r(-1, -2, 1));
        addView(linearLayout2, b1f.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, b1f.o(-1, -2));
        pk6 pk6Var2 = new pk6(nn6Var, context);
        this.d = pk6Var2;
        int i32 = jwb.I6;
        hxb.G(pk6Var2, i32, null);
        hxb.X(pk6Var2, i32, nn6Var.getResourceProvider());
        pk6Var2.setTextSize(1, 14.0f);
        pk6Var2.setLineSpacing(am.M(2.0f), 1.0f);
        pk6Var2.setPadding(am.M(14.0f), am.M(8.0f), am.M(14.0f), am.M(16.0f));
        pk6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nl6
            public final /* synthetic */ ol6 b;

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
                final ol6 ol6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = ol6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ol6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ol6Var.getContext());
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ol6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ol6Var.p(true);
                        break;
                    case 1:
                        ol6Var.c(true);
                        break;
                    default:
                        nn6 nn6Var2 = ol6Var.b0;
                        om6 om6Var2 = ol6Var.w;
                        if (ol6Var.Q <= 0 || ol6Var.O == null) {
                            Bundle bundle = ol6Var.T;
                            if (bundle != null && (tL_auth_sentCode = ol6Var.U) != null) {
                                nn6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ol6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        am.B3(false);
                                        if (!ol6Var.S && !ol6Var.N && !nn6Var2.t0) {
                                            ol6Var.N = true;
                                            om6Var2.invalidate();
                                            hxb.X(om6Var2, jwb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ol6Var.K);
                                            bundle2.putString("ephone", ol6Var.J);
                                            bundle2.putString("phoneFormated", ol6Var.H);
                                            ol6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ol6Var.H;
                                            tL_auth_resendCode.phone_code_hash = ol6Var.I;
                                            i4 = ((e) nn6Var2).currentAccount;
                                            nn6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: jl6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ol6 ol6Var2 = ol6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ol6Var.N = true;
                                    om6Var2.invalidate();
                                    hxb.X(om6Var2, jwb.I6, null);
                                    om6Var2.setTextSize(1, 15.0f);
                                    int i6 = ol6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        om6Var2.setText(jh6.M0(2131752572, null));
                                    } else {
                                        om6Var2.setText(jh6.M0(2131745227, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ol6Var.K);
                                    bundle3.putString("ephone", ol6Var.J);
                                    bundle3.putString("phoneFormated", ol6Var.H);
                                    bundle3.putInt("prevType", ol6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ol6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = ol6Var.I;
                                    i322 = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: jl6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ol6 ol6Var2 = ol6Var;
                                            switch (b6) {
                                                case 0:
                                                    am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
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
        addView(pk6Var2, b1f.t(-2, -2, 1, 0, 18, 0, 0));
        pk6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(jh6.M0(z2 ? 2131745610 : 2131745618, null));
        hxb.X(textView42, jwb.p7, nn6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, b1f.d(-1, -2.0f, ru7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-am.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(jh6.M0(z2 ? 2131745608 : 2131745616, null));
        hxb.X(textView52, jwb.y6, nn6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, b1f.d(-1, -2.0f, ru7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        om6 om6Var2 = new om6(this, context);
        this.w = om6Var2;
        hxb.G(om6Var2, i32, null);
        om6Var2.setLineSpacing(am.M(2.0f), 1.0f);
        om6Var2.setPadding(am.M(14.0f), am.M(8.0f), am.M(14.0f), am.M(16.0f));
        om6Var2.setTextSize(1, 15.0f);
        om6Var2.setGravity(19);
        final byte b32 = 2;
        om6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nl6
            public final /* synthetic */ ol6 b;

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
                final ol6 ol6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        n7 n7Var22 = ol6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ol6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ol6Var.getContext());
                        } catch (Exception e) {
                            lf4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ol6Var.E = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ol6Var.p(true);
                        break;
                    case 1:
                        ol6Var.c(true);
                        break;
                    default:
                        nn6 nn6Var2 = ol6Var.b0;
                        om6 om6Var22 = ol6Var.w;
                        if (ol6Var.Q <= 0 || ol6Var.O == null) {
                            Bundle bundle = ol6Var.T;
                            if (bundle != null && (tL_auth_sentCode = ol6Var.U) != null) {
                                nn6Var2.r1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ol6Var.F;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        am.B3(false);
                                        if (!ol6Var.S && !ol6Var.N && !nn6Var2.t0) {
                                            ol6Var.N = true;
                                            om6Var22.invalidate();
                                            hxb.X(om6Var22, jwb.I6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ol6Var.K);
                                            bundle2.putString("ephone", ol6Var.J);
                                            bundle2.putString("phoneFormated", ol6Var.H);
                                            ol6Var.S = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ol6Var.H;
                                            tL_auth_resendCode.phone_code_hash = ol6Var.I;
                                            i4 = ((e) nn6Var2).currentAccount;
                                            nn6Var2.C1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: jl6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ol6 ol6Var2 = ol6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ol6Var.N = true;
                                    om6Var22.invalidate();
                                    hxb.X(om6Var22, jwb.I6, null);
                                    om6Var22.setTextSize(1, 15.0f);
                                    int i6 = ol6Var.F;
                                    if (i6 == 4 || i6 == 11) {
                                        om6Var22.setText(jh6.M0(2131752572, null));
                                    } else {
                                        om6Var22.setText(jh6.M0(2131745227, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ol6Var.K);
                                    bundle3.putString("ephone", ol6Var.J);
                                    bundle3.putString("phoneFormated", ol6Var.H);
                                    bundle3.putInt("prevType", ol6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ol6Var.H;
                                    tL_auth_resendCode2.phone_code_hash = ol6Var.I;
                                    i322 = ((e) nn6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: jl6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ol6 ol6Var2 = ol6Var;
                                            switch (b6) {
                                                case 0:
                                                    am.f3(new ll6(ol6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    am.f3(new ll6(ol6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(om6Var2, b1f.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, b1f.r(-1, -1, 80));
        op9.d(om6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // hva
    public final boolean b() {
        return true;
    }

    @Override // hva
    public final boolean c(boolean z) {
        nn6 nn6Var = this.b0;
        nn6Var.z1(true, true);
        int i = this.G;
        if (i != 0) {
            nn6Var.L1(i, true, null, true);
            return false;
        }
        this.M = null;
        this.S = false;
        return true;
    }

    @Override // hva
    public final void d() {
        this.S = false;
    }

    @Override // hva
    public final void g() {
        am.r(this.V);
    }

    @Override // hva
    public String getHeaderName() {
        return jh6.M0(2131747993, "NewPassword");
    }

    @Override // hva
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
        nn6 nn6Var = this.b0;
        nn6Var.C1(nn6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new il6(this, tL_auth_signIn, (byte) 0), 10), true);
        nn6Var.M1(true, true);
    }

    @Override // hva
    public final void i() {
        p(true);
    }

    @Override // hva
    public final void j() {
        am.g3(new ml6(this, (byte) 3), nn6.C0);
    }

    @Override // hva
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.M = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // hva
    public final void l(Bundle bundle) {
        if (this.M != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.M);
        }
    }

    @Override // hva
    public final void m(Bundle bundle, boolean z) {
        om6 om6Var = this.w;
        if (bundle == null) {
            if (this.T == null || this.U == null) {
                return;
            }
            hxb.X(om6Var, jwb.I6, null);
            int i = this.F;
            om6Var.setText(am.H2(jh6.M0(i == 17 ? 2131745705 : i == 16 ? 2131745703 : i == 3 ? 2131745702 : 2131745704, null), true, am.M(1.0f), am.M(1.0f)));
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
        pk6 pk6Var = this.d;
        if (i2 == 17) {
            pk6Var.setVisibility(0);
            pk6Var.setText(am.H2(jh6.M0(2131753740, null), true, am.M(-1.0f), am.M(1.0f)));
        } else if (i2 == 16) {
            pk6Var.setVisibility(0);
            pk6Var.setText(am.H2(jh6.M0(2131753739, null), true, am.M(-1.0f), am.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            pk6Var.setVisibility(0);
            pk6Var.setText(am.H2(jh6.M0(2131753741, null), true, am.M(-1.0f), am.M(1.0f)));
        } else {
            pk6Var.setVisibility(8);
        }
        this.T = null;
        this.U = null;
        this.S = false;
        this.N = false;
        nn6 nn6Var = this.b0;
        nn6Var.t0 = false;
        om6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + qe8.g().f(qe8.i(this.K, false));
        String str2 = this.L;
        TextView textView = this.r;
        if (str2 == null) {
            gp9.r(null, null, !z2 ? 2131745607 : 2131745615, new Object[]{str}, textView);
        } else {
            gp9.r(null, null, !z2 ? 2131745611 : 2131745619, new Object[]{str, str2}, textView);
        }
        nn6Var.O1(n7Var);
        n7Var.requestFocus();
        ca9 ca9Var = this.h;
        if (ca9Var.getAnimatedDrawable() != null) {
            ca9Var.getAnimatedDrawable().J(0, false, false);
        }
        am.g3(new s76(ca9Var, (byte) 12), 500L);
        p(false);
        n(false);
        this.R = System.currentTimeMillis();
        int i3 = jwb.y6;
        hxb.X(om6Var, i3, null);
        int i4 = this.F;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            om6Var.setVisibility(8);
            return;
        }
        if (this.O != null) {
            return;
        }
        hxb.X(om6Var, i3, null);
        om6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.O = timer;
        timer.schedule(new gz3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * am.M(-5.0f));
        r63 r63Var = r63.h;
        zr8.t(translationY, r63Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * am.M(this.y ? 5.0f : -5.0f)).setInterpolator(r63Var).setDuration(290L).start();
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
        ml6 ml6Var = this.V;
        am.r(ml6Var);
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
                r63 r63Var = r63.h;
                scaleY.setInterpolator(r63Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = am.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(r63Var).setDuration(300L).start();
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
                    f2 = am.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        am.g3(ml6Var, 5000L);
    }

    public final void q() {
        om6 om6Var = this.w;
        int i = jwb.y6;
        hxb.X(om6Var, i, null);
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
            lf4.g(e, true);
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
            textView.setText(jh6.M0(!z2 ? 2131745612 : 2131745620, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(jh6.M0(!z2 ? 2131745610 : 2131745618, null));
        }
        if (!this.y && !this.E) {
            am.D3(this.a0, n7Var, null);
            am.D3(this.a0, textView, null);
        }
        ml6 ml6Var = this.W;
        am.r(ml6Var);
        n(true);
        am.g3(ml6Var, 10000L);
        this.a0 = -this.a0;
    }

    @Override // hva
    public final void updateColors() {
        int i = jwb.G6;
        nn6 nn6Var = this.b0;
        this.n.setTextColor(nn6Var.getThemedColor(i));
        this.r.setTextColor(nn6Var.getThemedColor(jwb.D6));
        int themedColor = nn6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(nn6Var.getThemedColor(jwb.l6));
        n7Var.setHintTextColor(nn6Var.getThemedColor(jwb.H6));
        this.b.f();
    }
}
