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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ur6 extends r4b {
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
    public final l98 b;
    public final sr6 b0;
    public final n7 c;
    public final sr6 c0;
    public final vq6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ ut6 e0;
    public final TextView f;
    public final ei9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final ws6 w;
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
    public ur6(ut6 ut6Var, Context context, int i) {
        super(context);
        boolean z;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        this.e0 = ut6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new sr6(this, (byte) 1);
        this.c0 = new sr6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        boolean z2 = i != 16;
        setOrientation(1);
        ei9 ei9Var = new ei9(context);
        this.h = ei9Var;
        ei9Var.setScaleType(ImageView.ScaleType.CENTER);
        ei9Var.f(R.raw.bubble, 95, 95, null);
        if (!cm.P1()) {
            Point point = cm.q;
            if (point.x <= point.y || cm.R1()) {
                z = false;
                ei9Var.setVisibility(!z ? 8 : 0);
                addView(ei9Var, zdf.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cm.o());
                textView.setLineSpacing(cm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(on6.M0(z2 ? 2131745554 : 2131745562, null));
                addView(textView, zdf.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                addView(textView2, zdf.t(-2, -2, 1, 8, 5, 8, 16));
                l98 l98Var = new l98(context, null);
                this.b = l98Var;
                l98Var.setText(on6.M0(z2 ? 2131745561 : 2131745569, null));
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(cm.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(on6.M0(z2 ? 2131745557 : 2131745565, null));
                n7Var.addTextChangedListener(new bj(this));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!on6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new qu0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(cm.o());
                textView3.setText(on6.M0(2131747041, null));
                textView3.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = j6c.i6;
                f6cVar = ((e) ut6Var).resourceProvider;
                int u0 = j6c.u0(i2, f6cVar);
                f6cVar2 = ((e) ut6Var).resourceProvider;
                m7c.X(textView3, i2, f6cVar2);
                int M = cm.M(6.0f);
                int p1 = j6c.p1(0.12f, u0);
                int p12 = j6c.p1(0.15f, u0);
                w2a g0 = j6c.g0(M, M, M, M, p1, p12, p12);
                i7c K = m7c.K(0.12f, i2);
                i7c K2 = m7c.K(0.15f, i2);
                f6cVar3 = ((e) ut6Var).resourceProvider;
                textView3.setBackground(g0);
                m7c.j(textView3, g0, K, K2, f6cVar3);
                nkf.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(cm.M(16.0f), cm.M(13.34f), cm.M(16.0f), cm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: tr6
                    public final /* synthetic */ ur6 b;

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
                        final ur6 ur6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = ur6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ur6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ur6Var.getContext());
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ur6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ur6Var.p(true);
                                break;
                            case 1:
                                ur6Var.c(true);
                                break;
                            default:
                                ut6 ut6Var2 = ur6Var.e0;
                                ws6 ws6Var = ur6Var.w;
                                if (ur6Var.T <= 0 || ur6Var.R == null) {
                                    Bundle bundle = ur6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ur6Var.a0) != null) {
                                        ut6Var2.y1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ur6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cm.B3(false);
                                                if (!ur6Var.V && !ur6Var.Q && !ut6Var2.w0) {
                                                    ur6Var.Q = true;
                                                    ws6Var.invalidate();
                                                    m7c.X(ws6Var, j6c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ur6Var.N);
                                                    bundle2.putString("ephone", ur6Var.M);
                                                    bundle2.putString("phoneFormated", ur6Var.K);
                                                    ur6Var.V = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ur6Var.K;
                                                    tL_auth_resendCode.phone_code_hash = ur6Var.L;
                                                    i4 = ((e) ut6Var2).currentAccount;
                                                    ut6Var2.J1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: pr6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle3 = bundle2;
                                                            ur6 ur6Var2 = ur6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    cm.f3(new rr6(ur6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    cm.f3(new rr6(ur6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ur6Var.Q = true;
                                            ws6Var.invalidate();
                                            m7c.X(ws6Var, j6c.C6, null);
                                            ws6Var.setTextSize(1, 15.0f);
                                            int i6 = ur6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                ws6Var.setText(on6.M0(2131752572, null));
                                            } else {
                                                ws6Var.setText(on6.M0(2131745175, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ur6Var.N);
                                            bundle3.putString("ephone", ur6Var.M);
                                            bundle3.putString("phoneFormated", ur6Var.K);
                                            bundle3.putInt("prevType", ur6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ur6Var.K;
                                            tL_auth_resendCode2.phone_code_hash = ur6Var.L;
                                            i3 = ((e) ut6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: pr6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ur6 ur6Var2 = ur6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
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
                l98Var.addView(n7Var, zdf.d(-1, -2.0f, v18.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                l98Var.e(n7Var);
                l98Var.addView(textView3, zdf.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(l98Var, zdf.r(-1, -2, 1));
                addView(linearLayout, zdf.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new t6(this, (byte) 15));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, zdf.o(-1, -2));
                vq6 vq6Var = new vq6(ut6Var, context);
                this.d = vq6Var;
                int i3 = j6c.C6;
                m7c.G(vq6Var, i3, null);
                m7c.X(vq6Var, i3, ut6Var.getResourceProvider());
                vq6Var.setTextSize(1, 14.0f);
                vq6Var.setLineSpacing(cm.M(2.0f), 1.0f);
                vq6Var.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
                vq6Var.setOnClickListener(new View.OnClickListener(this) { // from class: tr6
                    public final /* synthetic */ ur6 b;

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
                        final ur6 ur6Var = this.b;
                        final byte b5 = 1;
                        switch (b3) {
                            case 0:
                                n7 n7Var2 = ur6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ur6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ur6Var.getContext());
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ur6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ur6Var.p(true);
                                break;
                            case 1:
                                ur6Var.c(true);
                                break;
                            default:
                                ut6 ut6Var2 = ur6Var.e0;
                                ws6 ws6Var = ur6Var.w;
                                if (ur6Var.T <= 0 || ur6Var.R == null) {
                                    Bundle bundle = ur6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ur6Var.a0) != null) {
                                        ut6Var2.y1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ur6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cm.B3(false);
                                                if (!ur6Var.V && !ur6Var.Q && !ut6Var2.w0) {
                                                    ur6Var.Q = true;
                                                    ws6Var.invalidate();
                                                    m7c.X(ws6Var, j6c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ur6Var.N);
                                                    bundle2.putString("ephone", ur6Var.M);
                                                    bundle2.putString("phoneFormated", ur6Var.K);
                                                    ur6Var.V = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ur6Var.K;
                                                    tL_auth_resendCode.phone_code_hash = ur6Var.L;
                                                    i4 = ((e) ut6Var2).currentAccount;
                                                    ut6Var2.J1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: pr6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            ur6 ur6Var2 = ur6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ur6Var.Q = true;
                                            ws6Var.invalidate();
                                            m7c.X(ws6Var, j6c.C6, null);
                                            ws6Var.setTextSize(1, 15.0f);
                                            int i6 = ur6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                ws6Var.setText(on6.M0(2131752572, null));
                                            } else {
                                                ws6Var.setText(on6.M0(2131745175, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ur6Var.N);
                                            bundle3.putString("ephone", ur6Var.M);
                                            bundle3.putString("phoneFormated", ur6Var.K);
                                            bundle3.putInt("prevType", ur6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ur6Var.K;
                                            tL_auth_resendCode2.phone_code_hash = ur6Var.L;
                                            i32 = ((e) ut6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: pr6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ur6 ur6Var2 = ur6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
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
                addView(vq6Var, zdf.t(-2, -2, 1, 0, 18, 0, 0));
                vq6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(on6.M0(z2 ? 2131745558 : 2131745566, null));
                m7c.X(textView4, j6c.j7, ut6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, zdf.d(-1, -2.0f, v18.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-cm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(on6.M0(z2 ? 2131745556 : 2131745564, null));
                m7c.X(textView5, j6c.s6, ut6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, zdf.d(-1, -2.0f, v18.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                ws6 ws6Var = new ws6(this, context);
                this.w = ws6Var;
                m7c.G(ws6Var, i3, null);
                ws6Var.setLineSpacing(cm.M(2.0f), 1.0f);
                ws6Var.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
                ws6Var.setTextSize(1, 15.0f);
                ws6Var.setGravity(19);
                final byte b3 = 2;
                ws6Var.setOnClickListener(new View.OnClickListener(this) { // from class: tr6
                    public final /* synthetic */ ur6 b;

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
                        final ur6 ur6Var = this.b;
                        final byte b5 = 1;
                        switch (b32) {
                            case 0:
                                n7 n7Var2 = ur6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) ur6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ur6Var.getContext());
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    ur6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                ur6Var.p(true);
                                break;
                            case 1:
                                ur6Var.c(true);
                                break;
                            default:
                                ut6 ut6Var2 = ur6Var.e0;
                                ws6 ws6Var2 = ur6Var.w;
                                if (ur6Var.T <= 0 || ur6Var.R == null) {
                                    Bundle bundle = ur6Var.W;
                                    if (bundle != null && (tL_auth_sentCode = ur6Var.a0) != null) {
                                        ut6Var2.y1(bundle, tL_auth_sentCode, true);
                                        break;
                                    } else {
                                        int i5 = ur6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                cm.B3(false);
                                                if (!ur6Var.V && !ur6Var.Q && !ut6Var2.w0) {
                                                    ur6Var.Q = true;
                                                    ws6Var2.invalidate();
                                                    m7c.X(ws6Var2, j6c.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", ur6Var.N);
                                                    bundle2.putString("ephone", ur6Var.M);
                                                    bundle2.putString("phoneFormated", ur6Var.K);
                                                    ur6Var.V = true;
                                                    TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                                    tL_auth_resendCode.phone_number = ur6Var.K;
                                                    tL_auth_resendCode.phone_code_hash = ur6Var.L;
                                                    i4 = ((e) ut6Var2).currentAccount;
                                                    ut6Var2.J1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: pr6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b6 = b5;
                                                            Bundle bundle32 = bundle2;
                                                            ur6 ur6Var2 = ur6Var;
                                                            switch (b6) {
                                                                case 0:
                                                                    cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            ur6Var.Q = true;
                                            ws6Var2.invalidate();
                                            m7c.X(ws6Var2, j6c.C6, null);
                                            ws6Var2.setTextSize(1, 15.0f);
                                            int i6 = ur6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                ws6Var2.setText(on6.M0(2131752572, null));
                                            } else {
                                                ws6Var2.setText(on6.M0(2131745175, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", ur6Var.N);
                                            bundle3.putString("ephone", ur6Var.M);
                                            bundle3.putString("phoneFormated", ur6Var.K);
                                            bundle3.putInt("prevType", ur6Var.a);
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode2.phone_number = ur6Var.K;
                                            tL_auth_resendCode2.phone_code_hash = ur6Var.L;
                                            i32 = ((e) ut6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: pr6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b4;
                                                    Bundle bundle32 = bundle3;
                                                    ur6 ur6Var2 = ur6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(ws6Var, zdf.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, zdf.r(-1, -1, 80));
                e29.w(ws6Var);
            }
        }
        z = true;
        ei9Var.setVisibility(!z ? 8 : 0);
        addView(ei9Var, zdf.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(cm.o());
        textView6.setLineSpacing(cm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(on6.M0(z2 ? 2131745554 : 2131745562, null));
        addView(textView6, zdf.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView22, zdf.t(-2, -2, 1, 8, 5, 8, 16));
        l98 l98Var2 = new l98(context, null);
        this.b = l98Var2;
        l98Var2.setText(on6.M0(z2 ? 2131745561 : 2131745569, null));
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(cm.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(on6.M0(z2 ? 2131745557 : 2131745565, null));
        n7Var2.addTextChangedListener(new bj(this));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!on6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new qu0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(cm.o());
        textView32.setText(on6.M0(2131747041, null));
        textView32.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = j6c.i6;
        f6cVar = ((e) ut6Var).resourceProvider;
        int u02 = j6c.u0(i22, f6cVar);
        f6cVar2 = ((e) ut6Var).resourceProvider;
        m7c.X(textView32, i22, f6cVar2);
        int M2 = cm.M(6.0f);
        int p13 = j6c.p1(0.12f, u02);
        int p122 = j6c.p1(0.15f, u02);
        w2a g02 = j6c.g0(M2, M2, M2, M2, p13, p122, p122);
        i7c K3 = m7c.K(0.12f, i22);
        i7c K22 = m7c.K(0.15f, i22);
        f6cVar3 = ((e) ut6Var).resourceProvider;
        textView32.setBackground(g02);
        m7c.j(textView32, g02, K3, K22, f6cVar3);
        nkf.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(cm.M(16.0f), cm.M(13.34f), cm.M(16.0f), cm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: tr6
            public final /* synthetic */ ur6 b;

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
                final ur6 ur6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = ur6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ur6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ur6Var.getContext());
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ur6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ur6Var.p(true);
                        break;
                    case 1:
                        ur6Var.c(true);
                        break;
                    default:
                        ut6 ut6Var2 = ur6Var.e0;
                        ws6 ws6Var2 = ur6Var.w;
                        if (ur6Var.T <= 0 || ur6Var.R == null) {
                            Bundle bundle = ur6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ur6Var.a0) != null) {
                                ut6Var2.y1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ur6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cm.B3(false);
                                        if (!ur6Var.V && !ur6Var.Q && !ut6Var2.w0) {
                                            ur6Var.Q = true;
                                            ws6Var2.invalidate();
                                            m7c.X(ws6Var2, j6c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ur6Var.N);
                                            bundle2.putString("ephone", ur6Var.M);
                                            bundle2.putString("phoneFormated", ur6Var.K);
                                            ur6Var.V = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ur6Var.K;
                                            tL_auth_resendCode.phone_code_hash = ur6Var.L;
                                            i4 = ((e) ut6Var2).currentAccount;
                                            ut6Var2.J1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: pr6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ur6 ur6Var2 = ur6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ur6Var.Q = true;
                                    ws6Var2.invalidate();
                                    m7c.X(ws6Var2, j6c.C6, null);
                                    ws6Var2.setTextSize(1, 15.0f);
                                    int i6 = ur6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        ws6Var2.setText(on6.M0(2131752572, null));
                                    } else {
                                        ws6Var2.setText(on6.M0(2131745175, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ur6Var.N);
                                    bundle3.putString("ephone", ur6Var.M);
                                    bundle3.putString("phoneFormated", ur6Var.K);
                                    bundle3.putInt("prevType", ur6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ur6Var.K;
                                    tL_auth_resendCode2.phone_code_hash = ur6Var.L;
                                    i32 = ((e) ut6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: pr6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ur6 ur6Var2 = ur6Var;
                                            switch (b6) {
                                                case 0:
                                                    cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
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
        l98Var2.addView(n7Var2, zdf.d(-1, -2.0f, v18.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        l98Var2.e(n7Var2);
        l98Var2.addView(textView32, zdf.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(l98Var2, zdf.r(-1, -2, 1));
        addView(linearLayout2, zdf.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new t6(this, (byte) 15));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, zdf.o(-1, -2));
        vq6 vq6Var2 = new vq6(ut6Var, context);
        this.d = vq6Var2;
        int i32 = j6c.C6;
        m7c.G(vq6Var2, i32, null);
        m7c.X(vq6Var2, i32, ut6Var.getResourceProvider());
        vq6Var2.setTextSize(1, 14.0f);
        vq6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
        vq6Var2.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
        vq6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tr6
            public final /* synthetic */ ur6 b;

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
                final ur6 ur6Var = this.b;
                final byte b5 = 1;
                switch (b32) {
                    case 0:
                        n7 n7Var22 = ur6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ur6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ur6Var.getContext());
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ur6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ur6Var.p(true);
                        break;
                    case 1:
                        ur6Var.c(true);
                        break;
                    default:
                        ut6 ut6Var2 = ur6Var.e0;
                        ws6 ws6Var2 = ur6Var.w;
                        if (ur6Var.T <= 0 || ur6Var.R == null) {
                            Bundle bundle = ur6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ur6Var.a0) != null) {
                                ut6Var2.y1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ur6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cm.B3(false);
                                        if (!ur6Var.V && !ur6Var.Q && !ut6Var2.w0) {
                                            ur6Var.Q = true;
                                            ws6Var2.invalidate();
                                            m7c.X(ws6Var2, j6c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ur6Var.N);
                                            bundle2.putString("ephone", ur6Var.M);
                                            bundle2.putString("phoneFormated", ur6Var.K);
                                            ur6Var.V = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ur6Var.K;
                                            tL_auth_resendCode.phone_code_hash = ur6Var.L;
                                            i4 = ((e) ut6Var2).currentAccount;
                                            ut6Var2.J1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: pr6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ur6 ur6Var2 = ur6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ur6Var.Q = true;
                                    ws6Var2.invalidate();
                                    m7c.X(ws6Var2, j6c.C6, null);
                                    ws6Var2.setTextSize(1, 15.0f);
                                    int i6 = ur6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        ws6Var2.setText(on6.M0(2131752572, null));
                                    } else {
                                        ws6Var2.setText(on6.M0(2131745175, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ur6Var.N);
                                    bundle3.putString("ephone", ur6Var.M);
                                    bundle3.putString("phoneFormated", ur6Var.K);
                                    bundle3.putInt("prevType", ur6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ur6Var.K;
                                    tL_auth_resendCode2.phone_code_hash = ur6Var.L;
                                    i322 = ((e) ut6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: pr6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ur6 ur6Var2 = ur6Var;
                                            switch (b6) {
                                                case 0:
                                                    cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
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
        addView(vq6Var2, zdf.t(-2, -2, 1, 0, 18, 0, 0));
        vq6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(on6.M0(z2 ? 2131745558 : 2131745566, null));
        m7c.X(textView42, j6c.j7, ut6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, zdf.d(-1, -2.0f, v18.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-cm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(on6.M0(z2 ? 2131745556 : 2131745564, null));
        m7c.X(textView52, j6c.s6, ut6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, zdf.d(-1, -2.0f, v18.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        ws6 ws6Var2 = new ws6(this, context);
        this.w = ws6Var2;
        m7c.G(ws6Var2, i32, null);
        ws6Var2.setLineSpacing(cm.M(2.0f), 1.0f);
        ws6Var2.setPadding(cm.M(14.0f), cm.M(8.0f), cm.M(14.0f), cm.M(16.0f));
        ws6Var2.setTextSize(1, 15.0f);
        ws6Var2.setGravity(19);
        final byte b32 = 2;
        ws6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: tr6
            public final /* synthetic */ ur6 b;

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
                final ur6 ur6Var = this.b;
                final byte b5 = 1;
                switch (b322) {
                    case 0:
                        n7 n7Var22 = ur6Var.c;
                        try {
                            charSequence = ((ClipboardManager) ur6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(ur6Var.getContext());
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            ur6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        ur6Var.p(true);
                        break;
                    case 1:
                        ur6Var.c(true);
                        break;
                    default:
                        ut6 ut6Var2 = ur6Var.e0;
                        ws6 ws6Var22 = ur6Var.w;
                        if (ur6Var.T <= 0 || ur6Var.R == null) {
                            Bundle bundle = ur6Var.W;
                            if (bundle != null && (tL_auth_sentCode = ur6Var.a0) != null) {
                                ut6Var2.y1(bundle, tL_auth_sentCode, true);
                                break;
                            } else {
                                int i5 = ur6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        cm.B3(false);
                                        if (!ur6Var.V && !ur6Var.Q && !ut6Var2.w0) {
                                            ur6Var.Q = true;
                                            ws6Var22.invalidate();
                                            m7c.X(ws6Var22, j6c.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", ur6Var.N);
                                            bundle2.putString("ephone", ur6Var.M);
                                            bundle2.putString("phoneFormated", ur6Var.K);
                                            ur6Var.V = true;
                                            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                                            tL_auth_resendCode.phone_number = ur6Var.K;
                                            tL_auth_resendCode.phone_code_hash = ur6Var.L;
                                            i4 = ((e) ut6Var2).currentAccount;
                                            ut6Var2.J1(ConnectionsManager.getInstance(i4).sendRequest(tL_auth_resendCode, new RequestDelegate() { // from class: pr6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b6 = b5;
                                                    Bundle bundle32 = bundle2;
                                                    ur6 ur6Var2 = ur6Var;
                                                    switch (b6) {
                                                        case 0:
                                                            cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    ur6Var.Q = true;
                                    ws6Var22.invalidate();
                                    m7c.X(ws6Var22, j6c.C6, null);
                                    ws6Var22.setTextSize(1, 15.0f);
                                    int i6 = ur6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        ws6Var22.setText(on6.M0(2131752572, null));
                                    } else {
                                        ws6Var22.setText(on6.M0(2131745175, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", ur6Var.N);
                                    bundle3.putString("ephone", ur6Var.M);
                                    bundle3.putString("phoneFormated", ur6Var.K);
                                    bundle3.putInt("prevType", ur6Var.a);
                                    TLRPC.TL_auth_resendCode tL_auth_resendCode2 = new TLRPC.TL_auth_resendCode();
                                    tL_auth_resendCode2.phone_number = ur6Var.K;
                                    tL_auth_resendCode2.phone_code_hash = ur6Var.L;
                                    i322 = ((e) ut6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(tL_auth_resendCode2, new RequestDelegate() { // from class: pr6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b6 = b4;
                                            Bundle bundle32 = bundle3;
                                            ur6 ur6Var2 = ur6Var;
                                            switch (b6) {
                                                case 0:
                                                    cm.f3(new rr6(ur6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    cm.f3(new rr6(ur6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(ws6Var2, zdf.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, zdf.r(-1, -1, 80));
        e29.w(ws6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // r4b
    public final boolean b() {
        return true;
    }

    @Override // r4b
    public final boolean c(boolean z) {
        ut6 ut6Var = this.e0;
        ut6Var.G1(true, true);
        int i = this.J;
        if (i != 0) {
            ut6Var.S1(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // r4b
    public final void d() {
        this.V = false;
    }

    @Override // r4b
    public final void g() {
        cm.r(this.b0);
    }

    @Override // r4b
    public String getHeaderName() {
        return on6.M0(2131747941, "NewPassword");
    }

    @Override // r4b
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
        TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
        tL_auth_signIn.phone_number = this.K;
        tL_auth_signIn.phone_code = obj;
        tL_auth_signIn.phone_code_hash = this.L;
        tL_auth_signIn.flags |= 1;
        ut6 ut6Var = this.e0;
        ut6Var.J1(ut6Var.getConnectionsManager().sendRequest(tL_auth_signIn, new or6(this, tL_auth_signIn, (byte) 0), 10), true);
        ut6Var.T1(true, true);
    }

    @Override // r4b
    public final void i() {
        p(true);
    }

    @Override // r4b
    public final void j() {
        cm.g3(new sr6(this, (byte) 3), ut6.F0);
    }

    @Override // r4b
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // r4b
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // r4b
    public final void m(Bundle bundle, boolean z) {
        ws6 ws6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            m7c.X(ws6Var, j6c.C6, null);
            int i = this.I;
            ws6Var.setText(cm.H2(on6.M0(i == 17 ? 2131745653 : i == 16 ? 2131745651 : i == 3 ? 2131745650 : 2131745652, null), true, cm.M(1.0f), cm.M(1.0f)));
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
        vq6 vq6Var = this.d;
        if (i2 == 17) {
            vq6Var.setVisibility(0);
            vq6Var.setText(cm.H2(on6.M0(2131753740, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else if (i2 == 16) {
            vq6Var.setVisibility(0);
            vq6Var.setText(cm.H2(on6.M0(2131753739, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            vq6Var.setVisibility(0);
            vq6Var.setText(cm.H2(on6.M0(2131753741, null), true, cm.M(-1.0f), cm.M(1.0f)));
        } else {
            vq6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        ut6 ut6Var = this.e0;
        ut6Var.w0 = false;
        ws6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + om8.g().f(om8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            le9.r(null, null, !z2 ? 2131745555 : 2131745563, new Object[]{str}, textView);
        } else {
            le9.r(null, null, !z2 ? 2131745559 : 2131745567, new Object[]{str, str2}, textView);
        }
        ut6Var.V1(n7Var);
        n7Var.requestFocus();
        ei9 ei9Var = this.h;
        if (ei9Var.getAnimatedDrawable() != null) {
            ei9Var.getAnimatedDrawable().J(0, false, false);
        }
        cm.g3(new nd6(ei9Var, (byte) 12), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = j6c.s6;
        m7c.X(ws6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            ws6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        m7c.X(ws6Var, i3, null);
        ws6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new r24(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * cm.M(-5.0f));
        i83 i83Var = i83.h;
        wz8.u(translationY, i83Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * cm.M(this.y ? 5.0f : -5.0f)).setInterpolator(i83Var).setDuration(290L).start();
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
        sr6 sr6Var = this.b0;
        cm.r(sr6Var);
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
                i83 i83Var = i83.h;
                scaleY.setInterpolator(i83Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = cm.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(i83Var).setDuration(300L).start();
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
                    f2 = cm.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        cm.g3(sr6Var, 5000L);
    }

    public final void q() {
        ws6 ws6Var = this.w;
        int i = j6c.s6;
        m7c.X(ws6Var, i, null);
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
            pj4.g(e, true);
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
            textView.setText(on6.M0(!z2 ? 2131745560 : 2131745568, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(on6.M0(!z2 ? 2131745558 : 2131745566, null));
        }
        if (!this.y && !this.H) {
            cm.D3(this.d0, n7Var, null);
            cm.D3(this.d0, textView, null);
        }
        sr6 sr6Var = this.c0;
        cm.r(sr6Var);
        n(true);
        cm.g3(sr6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // r4b
    public final void updateColors() {
        int i = j6c.A6;
        ut6 ut6Var = this.e0;
        this.n.setTextColor(ut6Var.getThemedColor(i));
        this.r.setTextColor(ut6Var.getThemedColor(j6c.x6));
        int themedColor = ut6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(ut6Var.getThemedColor(j6c.f6));
        n7Var.setHintTextColor(ut6Var.getThemedColor(j6c.B6));
        this.b.f();
    }
}
