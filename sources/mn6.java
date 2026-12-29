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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mn6 extends axa {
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
    public y8d a0;
    public final w48 b;
    public final in6 b0;
    public final l7 c;
    public final in6 c0;
    public final lm6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ kp6 e0;
    public final TextView f;
    public final lc9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final no6 w;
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
    public mn6(kp6 kp6Var, Context context, int i) {
        super(context);
        boolean z;
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        this.e0 = kp6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new in6(this, (byte) 1);
        this.c0 = new in6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        lc9 lc9Var = new lc9(context);
        this.h = lc9Var;
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        lc9Var.f(R.raw.bubble, 95, 95, null);
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                z = false;
                lc9Var.setVisibility(!z ? 8 : 0);
                addView(lc9Var, euh.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(nm.o());
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(fj6.M0(z2 ? 2131745479 : 2131745487, null));
                addView(textView, euh.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView2, euh.t(-2, -2, 1, 8, 5, 8, 16));
                w48 w48Var = new w48(context, null);
                this.b = w48Var;
                w48Var.setText(fj6.M0(z2 ? 2131745486 : 2131745494, null));
                byte b4 = 4;
                l7 l7Var = new l7((byte) 4, context, this);
                this.c = l7Var;
                l7Var.setSingleLine();
                l7Var.setLines(1);
                l7Var.setCursorSize(nm.M(20.0f));
                l7Var.setCursorWidth(1.5f);
                l7Var.setImeOptions(268435461);
                l7Var.setTextSize(1, 18.0f);
                l7Var.setMaxLines(1);
                l7Var.setBackground(null);
                l7Var.setHint(fj6.M0(z2 ? 2131745482 : 2131745490, null));
                l7Var.addTextChangedListener(new rj(this, b4));
                l7Var.setEllipsizeByGradient(true);
                l7Var.setInputType(1);
                l7Var.setTypeface(Typeface.DEFAULT);
                l7Var.setGravity(!fj6.a0 ? 5 : 3);
                l7Var.setOnFocusChangeListener(new lu0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(nm.o());
                textView3.setText(fj6.M0(2131746967, null));
                textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = yle.i6;
                uleVar = ((e) kp6Var).resourceProvider;
                int u0 = yle.u0(i2, uleVar);
                uleVar2 = ((e) kp6Var).resourceProvider;
                ane.X(textView3, i2, uleVar2);
                int M = nm.M(6.0f);
                int q1 = yle.q1(0.12f, u0);
                int q12 = yle.q1(0.15f, u0);
                qw9 h0 = yle.h0(M, M, M, M, q1, q12, q12);
                wme K = ane.K(0.12f, i2);
                wme K2 = ane.K(0.15f, i2);
                uleVar3 = ((e) kp6Var).resourceProvider;
                textView3.setBackground(h0);
                ane.j(textView3, h0, K, K2, uleVar3);
                u0i.b(textView3, 0.1f, 1.5f);
                l7Var.setPadding(nm.M(16.0f), nm.M(13.34f), nm.M(16.0f), nm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: kn6
                    public final /* synthetic */ mn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        y8d y8dVar;
                        byte b5 = b2;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final mn6 mn6Var = this.b;
                        final byte b7 = 1;
                        switch (b5) {
                            case 0:
                                l7 l7Var2 = mn6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) mn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mn6Var.getContext());
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    mn6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                mn6Var.q(true);
                                break;
                            case 1:
                                mn6Var.c(true);
                                break;
                            default:
                                kp6 kp6Var2 = mn6Var.e0;
                                no6 no6Var = mn6Var.w;
                                if (mn6Var.T <= 0 || mn6Var.R == null) {
                                    Bundle bundle = mn6Var.W;
                                    if (bundle != null && (y8dVar = mn6Var.a0) != null) {
                                        kp6Var2.F1(bundle, y8dVar, true);
                                        break;
                                    } else {
                                        int i5 = mn6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                nm.D3(false);
                                                if (!mn6Var.V && !mn6Var.Q && !kp6Var2.x0) {
                                                    mn6Var.Q = true;
                                                    no6Var.invalidate();
                                                    ane.X(no6Var, yle.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", mn6Var.N);
                                                    bundle2.putString("ephone", mn6Var.M);
                                                    bundle2.putString("phoneFormated", mn6Var.K);
                                                    mn6Var.V = true;
                                                    rrd rrdVar = new rrd();
                                                    rrdVar.phone_number = mn6Var.K;
                                                    rrdVar.phone_code_hash = mn6Var.L;
                                                    i4 = ((e) kp6Var2).currentAccount;
                                                    kp6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new RequestDelegate() { // from class: hn6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b8 = b7;
                                                            Bundle bundle3 = bundle2;
                                                            mn6 mn6Var2 = mn6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    nm.h3(new jn6(mn6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    nm.h3(new jn6(mn6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            mn6Var.Q = true;
                                            no6Var.invalidate();
                                            ane.X(no6Var, yle.C6, null);
                                            no6Var.setTextSize(1, 15.0f);
                                            int i6 = mn6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                no6Var.setText(fj6.M0(2131752540, null));
                                            } else {
                                                no6Var.setText(fj6.M0(2131745100, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", mn6Var.N);
                                            bundle3.putString("ephone", mn6Var.M);
                                            bundle3.putString("phoneFormated", mn6Var.K);
                                            bundle3.putInt("prevType", mn6Var.a);
                                            rrd rrdVar2 = new rrd();
                                            rrdVar2.phone_number = mn6Var.K;
                                            rrdVar2.phone_code_hash = mn6Var.L;
                                            i3 = ((e) kp6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(rrdVar2, new RequestDelegate() { // from class: hn6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    mn6 mn6Var2 = mn6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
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
                w48Var.addView(l7Var, euh.d(-1, -2.0f, ex7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                w48Var.e(l7Var);
                w48Var.addView(textView3, euh.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(w48Var, euh.r(-1, -2, 1));
                addView(linearLayout, euh.t(-1, -2, 1, 16, 3, 16, 0));
                l7Var.setOnEditorActionListener(new s6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, euh.o(-1, -2));
                lm6 lm6Var = new lm6(kp6Var, context);
                this.d = lm6Var;
                int i3 = yle.C6;
                ane.G(lm6Var, i3, null);
                ane.X(lm6Var, i3, kp6Var.getResourceProvider());
                lm6Var.setTextSize(1, 14.0f);
                lm6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                lm6Var.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                lm6Var.setOnClickListener(new View.OnClickListener(this) { // from class: kn6
                    public final /* synthetic */ mn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        y8d y8dVar;
                        byte b5 = b;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final mn6 mn6Var = this.b;
                        final byte b7 = 1;
                        switch (b5) {
                            case 0:
                                l7 l7Var2 = mn6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) mn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mn6Var.getContext());
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    mn6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                mn6Var.q(true);
                                break;
                            case 1:
                                mn6Var.c(true);
                                break;
                            default:
                                kp6 kp6Var2 = mn6Var.e0;
                                no6 no6Var = mn6Var.w;
                                if (mn6Var.T <= 0 || mn6Var.R == null) {
                                    Bundle bundle = mn6Var.W;
                                    if (bundle != null && (y8dVar = mn6Var.a0) != null) {
                                        kp6Var2.F1(bundle, y8dVar, true);
                                        break;
                                    } else {
                                        int i5 = mn6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                nm.D3(false);
                                                if (!mn6Var.V && !mn6Var.Q && !kp6Var2.x0) {
                                                    mn6Var.Q = true;
                                                    no6Var.invalidate();
                                                    ane.X(no6Var, yle.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", mn6Var.N);
                                                    bundle2.putString("ephone", mn6Var.M);
                                                    bundle2.putString("phoneFormated", mn6Var.K);
                                                    mn6Var.V = true;
                                                    rrd rrdVar = new rrd();
                                                    rrdVar.phone_number = mn6Var.K;
                                                    rrdVar.phone_code_hash = mn6Var.L;
                                                    i4 = ((e) kp6Var2).currentAccount;
                                                    kp6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new RequestDelegate() { // from class: hn6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b8 = b7;
                                                            Bundle bundle32 = bundle2;
                                                            mn6 mn6Var2 = mn6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            mn6Var.Q = true;
                                            no6Var.invalidate();
                                            ane.X(no6Var, yle.C6, null);
                                            no6Var.setTextSize(1, 15.0f);
                                            int i6 = mn6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                no6Var.setText(fj6.M0(2131752540, null));
                                            } else {
                                                no6Var.setText(fj6.M0(2131745100, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", mn6Var.N);
                                            bundle3.putString("ephone", mn6Var.M);
                                            bundle3.putString("phoneFormated", mn6Var.K);
                                            bundle3.putInt("prevType", mn6Var.a);
                                            rrd rrdVar2 = new rrd();
                                            rrdVar2.phone_number = mn6Var.K;
                                            rrdVar2.phone_code_hash = mn6Var.L;
                                            i32 = ((e) kp6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(rrdVar2, new RequestDelegate() { // from class: hn6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    mn6 mn6Var2 = mn6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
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
                addView(lm6Var, euh.t(-2, -2, 1, 0, 18, 0, 0));
                lm6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(fj6.M0(z2 ? 2131745483 : 2131745491, null));
                ane.X(textView4, yle.j7, kp6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, euh.d(-1, -2.0f, ex7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-nm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(fj6.M0(z2 ? 2131745481 : 2131745489, null));
                ane.X(textView5, yle.s6, kp6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, euh.d(-1, -2.0f, ex7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                no6 no6Var = new no6(this, context);
                this.w = no6Var;
                ane.G(no6Var, i3, null);
                no6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                no6Var.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                no6Var.setTextSize(1, 15.0f);
                no6Var.setGravity(19);
                final byte b5 = 2;
                no6Var.setOnClickListener(new View.OnClickListener(this) { // from class: kn6
                    public final /* synthetic */ mn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        y8d y8dVar;
                        byte b52 = b5;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final mn6 mn6Var = this.b;
                        final byte b7 = 1;
                        switch (b52) {
                            case 0:
                                l7 l7Var2 = mn6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) mn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mn6Var.getContext());
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    mn6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                mn6Var.q(true);
                                break;
                            case 1:
                                mn6Var.c(true);
                                break;
                            default:
                                kp6 kp6Var2 = mn6Var.e0;
                                no6 no6Var2 = mn6Var.w;
                                if (mn6Var.T <= 0 || mn6Var.R == null) {
                                    Bundle bundle = mn6Var.W;
                                    if (bundle != null && (y8dVar = mn6Var.a0) != null) {
                                        kp6Var2.F1(bundle, y8dVar, true);
                                        break;
                                    } else {
                                        int i5 = mn6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                nm.D3(false);
                                                if (!mn6Var.V && !mn6Var.Q && !kp6Var2.x0) {
                                                    mn6Var.Q = true;
                                                    no6Var2.invalidate();
                                                    ane.X(no6Var2, yle.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", mn6Var.N);
                                                    bundle2.putString("ephone", mn6Var.M);
                                                    bundle2.putString("phoneFormated", mn6Var.K);
                                                    mn6Var.V = true;
                                                    rrd rrdVar = new rrd();
                                                    rrdVar.phone_number = mn6Var.K;
                                                    rrdVar.phone_code_hash = mn6Var.L;
                                                    i4 = ((e) kp6Var2).currentAccount;
                                                    kp6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new RequestDelegate() { // from class: hn6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b8 = b7;
                                                            Bundle bundle32 = bundle2;
                                                            mn6 mn6Var2 = mn6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            mn6Var.Q = true;
                                            no6Var2.invalidate();
                                            ane.X(no6Var2, yle.C6, null);
                                            no6Var2.setTextSize(1, 15.0f);
                                            int i6 = mn6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                no6Var2.setText(fj6.M0(2131752540, null));
                                            } else {
                                                no6Var2.setText(fj6.M0(2131745100, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", mn6Var.N);
                                            bundle3.putString("ephone", mn6Var.M);
                                            bundle3.putString("phoneFormated", mn6Var.K);
                                            bundle3.putInt("prevType", mn6Var.a);
                                            rrd rrdVar2 = new rrd();
                                            rrdVar2.phone_number = mn6Var.K;
                                            rrdVar2.phone_code_hash = mn6Var.L;
                                            i32 = ((e) kp6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(rrdVar2, new RequestDelegate() { // from class: hn6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    mn6 mn6Var2 = mn6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(no6Var, euh.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, euh.r(-1, -1, 80));
                cc7.b(no6Var);
            }
        }
        z = true;
        lc9Var.setVisibility(!z ? 8 : 0);
        addView(lc9Var, euh.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(nm.o());
        textView6.setLineSpacing(nm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(fj6.M0(z2 ? 2131745479 : 2131745487, null));
        addView(textView6, euh.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView22, euh.t(-2, -2, 1, 8, 5, 8, 16));
        w48 w48Var2 = new w48(context, null);
        this.b = w48Var2;
        w48Var2.setText(fj6.M0(z2 ? 2131745486 : 2131745494, null));
        byte b42 = 4;
        l7 l7Var2 = new l7((byte) 4, context, this);
        this.c = l7Var2;
        l7Var2.setSingleLine();
        l7Var2.setLines(1);
        l7Var2.setCursorSize(nm.M(20.0f));
        l7Var2.setCursorWidth(1.5f);
        l7Var2.setImeOptions(268435461);
        l7Var2.setTextSize(1, 18.0f);
        l7Var2.setMaxLines(1);
        l7Var2.setBackground(null);
        l7Var2.setHint(fj6.M0(z2 ? 2131745482 : 2131745490, null));
        l7Var2.addTextChangedListener(new rj(this, b42));
        l7Var2.setEllipsizeByGradient(true);
        l7Var2.setInputType(1);
        l7Var2.setTypeface(Typeface.DEFAULT);
        l7Var2.setGravity(!fj6.a0 ? 5 : 3);
        l7Var2.setOnFocusChangeListener(new lu0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(nm.o());
        textView32.setText(fj6.M0(2131746967, null));
        textView32.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = yle.i6;
        uleVar = ((e) kp6Var).resourceProvider;
        int u02 = yle.u0(i22, uleVar);
        uleVar2 = ((e) kp6Var).resourceProvider;
        ane.X(textView32, i22, uleVar2);
        int M2 = nm.M(6.0f);
        int q13 = yle.q1(0.12f, u02);
        int q122 = yle.q1(0.15f, u02);
        qw9 h02 = yle.h0(M2, M2, M2, M2, q13, q122, q122);
        wme K3 = ane.K(0.12f, i22);
        wme K22 = ane.K(0.15f, i22);
        uleVar3 = ((e) kp6Var).resourceProvider;
        textView32.setBackground(h02);
        ane.j(textView32, h02, K3, K22, uleVar3);
        u0i.b(textView32, 0.1f, 1.5f);
        l7Var2.setPadding(nm.M(16.0f), nm.M(13.34f), nm.M(16.0f), nm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: kn6
            public final /* synthetic */ mn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                y8d y8dVar;
                byte b52 = b2;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final mn6 mn6Var = this.b;
                final byte b7 = 1;
                switch (b52) {
                    case 0:
                        l7 l7Var22 = mn6Var.c;
                        try {
                            charSequence = ((ClipboardManager) mn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mn6Var.getContext());
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            mn6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        mn6Var.q(true);
                        break;
                    case 1:
                        mn6Var.c(true);
                        break;
                    default:
                        kp6 kp6Var2 = mn6Var.e0;
                        no6 no6Var2 = mn6Var.w;
                        if (mn6Var.T <= 0 || mn6Var.R == null) {
                            Bundle bundle = mn6Var.W;
                            if (bundle != null && (y8dVar = mn6Var.a0) != null) {
                                kp6Var2.F1(bundle, y8dVar, true);
                                break;
                            } else {
                                int i5 = mn6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        nm.D3(false);
                                        if (!mn6Var.V && !mn6Var.Q && !kp6Var2.x0) {
                                            mn6Var.Q = true;
                                            no6Var2.invalidate();
                                            ane.X(no6Var2, yle.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", mn6Var.N);
                                            bundle2.putString("ephone", mn6Var.M);
                                            bundle2.putString("phoneFormated", mn6Var.K);
                                            mn6Var.V = true;
                                            rrd rrdVar = new rrd();
                                            rrdVar.phone_number = mn6Var.K;
                                            rrdVar.phone_code_hash = mn6Var.L;
                                            i4 = ((e) kp6Var2).currentAccount;
                                            kp6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new RequestDelegate() { // from class: hn6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    mn6 mn6Var2 = mn6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    mn6Var.Q = true;
                                    no6Var2.invalidate();
                                    ane.X(no6Var2, yle.C6, null);
                                    no6Var2.setTextSize(1, 15.0f);
                                    int i6 = mn6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        no6Var2.setText(fj6.M0(2131752540, null));
                                    } else {
                                        no6Var2.setText(fj6.M0(2131745100, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", mn6Var.N);
                                    bundle3.putString("ephone", mn6Var.M);
                                    bundle3.putString("phoneFormated", mn6Var.K);
                                    bundle3.putInt("prevType", mn6Var.a);
                                    rrd rrdVar2 = new rrd();
                                    rrdVar2.phone_number = mn6Var.K;
                                    rrdVar2.phone_code_hash = mn6Var.L;
                                    i32 = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(rrdVar2, new RequestDelegate() { // from class: hn6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            mn6 mn6Var2 = mn6Var;
                                            switch (b8) {
                                                case 0:
                                                    nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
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
        w48Var2.addView(l7Var2, euh.d(-1, -2.0f, ex7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        w48Var2.e(l7Var2);
        w48Var2.addView(textView32, euh.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(w48Var2, euh.r(-1, -2, 1));
        addView(linearLayout2, euh.t(-1, -2, 1, 16, 3, 16, 0));
        l7Var2.setOnEditorActionListener(new s6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, euh.o(-1, -2));
        lm6 lm6Var2 = new lm6(kp6Var, context);
        this.d = lm6Var2;
        int i32 = yle.C6;
        ane.G(lm6Var2, i32, null);
        ane.X(lm6Var2, i32, kp6Var.getResourceProvider());
        lm6Var2.setTextSize(1, 14.0f);
        lm6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        lm6Var2.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
        lm6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: kn6
            public final /* synthetic */ mn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                y8d y8dVar;
                byte b52 = b;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final mn6 mn6Var = this.b;
                final byte b7 = 1;
                switch (b52) {
                    case 0:
                        l7 l7Var22 = mn6Var.c;
                        try {
                            charSequence = ((ClipboardManager) mn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mn6Var.getContext());
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            mn6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        mn6Var.q(true);
                        break;
                    case 1:
                        mn6Var.c(true);
                        break;
                    default:
                        kp6 kp6Var2 = mn6Var.e0;
                        no6 no6Var2 = mn6Var.w;
                        if (mn6Var.T <= 0 || mn6Var.R == null) {
                            Bundle bundle = mn6Var.W;
                            if (bundle != null && (y8dVar = mn6Var.a0) != null) {
                                kp6Var2.F1(bundle, y8dVar, true);
                                break;
                            } else {
                                int i5 = mn6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        nm.D3(false);
                                        if (!mn6Var.V && !mn6Var.Q && !kp6Var2.x0) {
                                            mn6Var.Q = true;
                                            no6Var2.invalidate();
                                            ane.X(no6Var2, yle.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", mn6Var.N);
                                            bundle2.putString("ephone", mn6Var.M);
                                            bundle2.putString("phoneFormated", mn6Var.K);
                                            mn6Var.V = true;
                                            rrd rrdVar = new rrd();
                                            rrdVar.phone_number = mn6Var.K;
                                            rrdVar.phone_code_hash = mn6Var.L;
                                            i4 = ((e) kp6Var2).currentAccount;
                                            kp6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new RequestDelegate() { // from class: hn6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    mn6 mn6Var2 = mn6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    mn6Var.Q = true;
                                    no6Var2.invalidate();
                                    ane.X(no6Var2, yle.C6, null);
                                    no6Var2.setTextSize(1, 15.0f);
                                    int i6 = mn6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        no6Var2.setText(fj6.M0(2131752540, null));
                                    } else {
                                        no6Var2.setText(fj6.M0(2131745100, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", mn6Var.N);
                                    bundle3.putString("ephone", mn6Var.M);
                                    bundle3.putString("phoneFormated", mn6Var.K);
                                    bundle3.putInt("prevType", mn6Var.a);
                                    rrd rrdVar2 = new rrd();
                                    rrdVar2.phone_number = mn6Var.K;
                                    rrdVar2.phone_code_hash = mn6Var.L;
                                    i322 = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(rrdVar2, new RequestDelegate() { // from class: hn6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            mn6 mn6Var2 = mn6Var;
                                            switch (b8) {
                                                case 0:
                                                    nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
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
        addView(lm6Var2, euh.t(-2, -2, 1, 0, 18, 0, 0));
        lm6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(fj6.M0(z2 ? 2131745483 : 2131745491, null));
        ane.X(textView42, yle.j7, kp6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, euh.d(-1, -2.0f, ex7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-nm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(fj6.M0(z2 ? 2131745481 : 2131745489, null));
        ane.X(textView52, yle.s6, kp6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, euh.d(-1, -2.0f, ex7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        no6 no6Var2 = new no6(this, context);
        this.w = no6Var2;
        ane.G(no6Var2, i32, null);
        no6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        no6Var2.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
        no6Var2.setTextSize(1, 15.0f);
        no6Var2.setGravity(19);
        final byte b52 = 2;
        no6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: kn6
            public final /* synthetic */ mn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                y8d y8dVar;
                byte b522 = b52;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final mn6 mn6Var = this.b;
                final byte b7 = 1;
                switch (b522) {
                    case 0:
                        l7 l7Var22 = mn6Var.c;
                        try {
                            charSequence = ((ClipboardManager) mn6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mn6Var.getContext());
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            mn6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        mn6Var.q(true);
                        break;
                    case 1:
                        mn6Var.c(true);
                        break;
                    default:
                        kp6 kp6Var2 = mn6Var.e0;
                        no6 no6Var22 = mn6Var.w;
                        if (mn6Var.T <= 0 || mn6Var.R == null) {
                            Bundle bundle = mn6Var.W;
                            if (bundle != null && (y8dVar = mn6Var.a0) != null) {
                                kp6Var2.F1(bundle, y8dVar, true);
                                break;
                            } else {
                                int i5 = mn6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        nm.D3(false);
                                        if (!mn6Var.V && !mn6Var.Q && !kp6Var2.x0) {
                                            mn6Var.Q = true;
                                            no6Var22.invalidate();
                                            ane.X(no6Var22, yle.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", mn6Var.N);
                                            bundle2.putString("ephone", mn6Var.M);
                                            bundle2.putString("phoneFormated", mn6Var.K);
                                            mn6Var.V = true;
                                            rrd rrdVar = new rrd();
                                            rrdVar.phone_number = mn6Var.K;
                                            rrdVar.phone_code_hash = mn6Var.L;
                                            i4 = ((e) kp6Var2).currentAccount;
                                            kp6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(rrdVar, new RequestDelegate() { // from class: hn6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    mn6 mn6Var2 = mn6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    mn6Var.Q = true;
                                    no6Var22.invalidate();
                                    ane.X(no6Var22, yle.C6, null);
                                    no6Var22.setTextSize(1, 15.0f);
                                    int i6 = mn6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        no6Var22.setText(fj6.M0(2131752540, null));
                                    } else {
                                        no6Var22.setText(fj6.M0(2131745100, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", mn6Var.N);
                                    bundle3.putString("ephone", mn6Var.M);
                                    bundle3.putString("phoneFormated", mn6Var.K);
                                    bundle3.putInt("prevType", mn6Var.a);
                                    rrd rrdVar2 = new rrd();
                                    rrdVar2.phone_number = mn6Var.K;
                                    rrdVar2.phone_code_hash = mn6Var.L;
                                    i322 = ((e) kp6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(rrdVar2, new RequestDelegate() { // from class: hn6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            mn6 mn6Var2 = mn6Var;
                                            switch (b8) {
                                                case 0:
                                                    nm.h3(new jn6(mn6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    nm.h3(new jn6(mn6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(no6Var2, euh.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, euh.r(-1, -1, 80));
        cc7.b(no6Var2);
    }

    public static String t(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // axa
    public final boolean b() {
        return true;
    }

    @Override // axa
    public final boolean c(boolean z) {
        kp6 kp6Var = this.e0;
        kp6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            kp6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // axa
    public final void e() {
        this.V = false;
    }

    @Override // axa
    public final void g() {
        nm.r(this.b0);
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131747867, "NewPassword");
    }

    @Override // axa
    public final void h(String str) {
        if (this.V) {
            return;
        }
        String obj = this.c.getText().toString();
        byte b = 0;
        if (obj.length() == 0) {
            s(false);
            return;
        }
        if (!o(obj)) {
            s(true);
            return;
        }
        this.V = true;
        vrd vrdVar = new vrd();
        vrdVar.phone_number = this.K;
        vrdVar.phone_code = obj;
        vrdVar.phone_code_hash = this.L;
        kp6 kp6Var = this.e0;
        kp6Var.R1(kp6Var.getConnectionsManager().sendRequest(vrdVar, new fn6(this, vrdVar, b), 10), true);
        kp6Var.b2(true, true);
    }

    @Override // axa
    public final void i() {
        q(true);
    }

    @Override // axa
    public final void j() {
        nm.i3(new in6(this, (byte) 3), kp6.G0);
    }

    @Override // axa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // axa
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // axa
    public final void m(Bundle bundle, boolean z) {
        no6 no6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            ane.X(no6Var, yle.C6, null);
            int i = this.I;
            no6Var.setText(nm.J2(fj6.M0(i == 17 ? 2131745578 : i == 16 ? 2131745576 : i == 3 ? 2131745575 : 2131745577, null), true, nm.M(1.0f), nm.M(1.0f)));
            return;
        }
        l7 l7Var = this.c;
        l7Var.setText("");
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
        lm6 lm6Var = this.d;
        if (i2 == 17) {
            lm6Var.setVisibility(0);
            lm6Var.setText(nm.J2(fj6.M0(2131753708, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i2 == 16) {
            lm6Var.setVisibility(0);
            lm6Var.setText(nm.J2(fj6.M0(2131753707, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            lm6Var.setVisibility(0);
            lm6Var.setText(nm.J2(fj6.M0(2131753709, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else {
            lm6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        kp6 kp6Var = this.e0;
        kp6Var.x0 = false;
        no6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + kh8.g().f(kh8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            y69.q(null, null, !z2 ? 2131745480 : 2131745488, new Object[]{str}, textView);
        } else {
            y69.q(null, null, !z2 ? 2131745484 : 2131745492, new Object[]{str, str2}, textView);
        }
        kp6Var.d2(l7Var);
        l7Var.requestFocus();
        lc9 lc9Var = this.h;
        if (lc9Var.getAnimatedDrawable() != null) {
            lc9Var.getAnimatedDrawable().J(0, false, false);
        }
        nm.i3(new yy5(lc9Var, (byte) 22), 500L);
        q(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = yle.s6;
        ane.X(no6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            no6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        ane.X(no6Var, i3, null);
        no6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new s04(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * nm.M(-5.0f));
        i63 i63Var = i63.h;
        nu8.u(translationY, i63Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * nm.M(this.y ? 5.0f : -5.0f)).setInterpolator(i63Var).setDuration(290L).start();
    }

    public final boolean o(String str) {
        if (this.O == null) {
            return true;
        }
        String lowerCase = t(str).toLowerCase();
        String lowerCase2 = this.O.toLowerCase();
        int min = Math.min(lowerCase.length(), lowerCase2.length());
        if (min <= 0) {
            return true;
        }
        return TextUtils.equals(lowerCase.substring(0, min), lowerCase2.substring(0, min));
    }

    public final void q(boolean z) {
        in6 in6Var = this.b0;
        nm.r(in6Var);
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
                i63 i63Var = i63.h;
                scaleY.setInterpolator(i63Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = nm.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(i63Var).setDuration(300L).start();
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
                    f2 = nm.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        nm.i3(in6Var, 5000L);
    }

    public final void r() {
        no6 no6Var = this.w;
        int i = yle.s6;
        ane.X(no6Var, i, null);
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
            ug4.g(e, true);
        }
    }

    public final void s(boolean z) {
        l7 l7Var = this.c;
        if (this.e0.getParentActivity() == null) {
            return;
        }
        try {
            l7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        boolean z2 = this.a != 16;
        TextView textView = this.e;
        if (z) {
            textView.setText(fj6.M0(!z2 ? 2131745485 : 2131745493, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(fj6.M0(!z2 ? 2131745483 : 2131745491, null));
        }
        if (!this.y && !this.H) {
            nm.F3(this.d0, l7Var, null);
            nm.F3(this.d0, textView, null);
        }
        in6 in6Var = this.c0;
        nm.r(in6Var);
        n(true);
        nm.i3(in6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // axa
    public final void updateColors() {
        int i = yle.A6;
        kp6 kp6Var = this.e0;
        this.n.setTextColor(kp6Var.getThemedColor(i));
        this.r.setTextColor(kp6Var.getThemedColor(yle.x6));
        int themedColor = kp6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(kp6Var.getThemedColor(yle.f6));
        l7Var.setHintTextColor(kp6Var.getThemedColor(yle.B6));
        this.b.f();
    }
}
