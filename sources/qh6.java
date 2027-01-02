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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qh6 extends mla {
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
    public dhd a0;
    public final wx7 b;
    public final nh6 b0;
    public final n7 c;
    public final nh6 c0;
    public final pg6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ pj6 e0;
    public final TextView f;
    public final p39 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final si6 w;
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
    public qh6(pj6 pj6Var, Context context, int i) {
        super(context);
        boolean z;
        ave aveVar;
        ave aveVar2;
        ave aveVar3;
        this.e0 = pj6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new nh6(this, (byte) 1);
        this.c0 = new nh6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        p39 p39Var = new p39(context);
        this.h = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.f(R.raw.bubble, 95, 95, null);
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                z = false;
                p39Var.setVisibility(!z ? 8 : 0);
                addView(p39Var, f2i.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pm.o());
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(md6.M0(z2 ? 2131745479 : 2131745487, null));
                addView(textView, f2i.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView2, f2i.t(-2, -2, 1, 8, 5, 8, 16));
                wx7 wx7Var = new wx7(context, null);
                this.b = wx7Var;
                wx7Var.setText(md6.M0(z2 ? 2131745486 : 2131745494, null));
                byte b4 = 4;
                n7 n7Var = new n7((byte) 4, context, this);
                this.c = n7Var;
                n7Var.setSingleLine();
                n7Var.setLines(1);
                n7Var.setCursorSize(pm.M(20.0f));
                n7Var.setCursorWidth(1.5f);
                n7Var.setImeOptions(268435461);
                n7Var.setTextSize(1, 18.0f);
                n7Var.setMaxLines(1);
                n7Var.setBackground(null);
                n7Var.setHint(md6.M0(z2 ? 2131745482 : 2131745490, null));
                n7Var.addTextChangedListener(new tj(this, b4));
                n7Var.setEllipsizeByGradient(true);
                n7Var.setInputType(1);
                n7Var.setTypeface(Typeface.DEFAULT);
                n7Var.setGravity(!md6.a0 ? 5 : 3);
                n7Var.setOnFocusChangeListener(new xt0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(pm.o());
                textView3.setText(md6.M0(2131746967, null));
                textView3.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = eve.i6;
                aveVar = ((e) pj6Var).resourceProvider;
                int u0 = eve.u0(i2, aveVar);
                aveVar2 = ((e) pj6Var).resourceProvider;
                fwe.X(textView3, i2, aveVar2);
                int M = pm.M(6.0f);
                int q1 = eve.q1(0.12f, u0);
                int q12 = eve.q1(0.15f, u0);
                km9 h0 = eve.h0(M, M, M, M, q1, q12, q12);
                bwe K = fwe.K(0.12f, i2);
                bwe K2 = fwe.K(0.15f, i2);
                aveVar3 = ((e) pj6Var).resourceProvider;
                textView3.setBackground(h0);
                fwe.j(textView3, h0, K, K2, aveVar3);
                bai.b(textView3, 0.1f, 1.5f);
                n7Var.setPadding(pm.M(16.0f), pm.M(13.34f), pm.M(16.0f), pm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: oh6
                    public final /* synthetic */ qh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        dhd dhdVar;
                        byte b5 = b2;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final qh6 qh6Var = this.b;
                        final byte b7 = 1;
                        switch (b5) {
                            case 0:
                                n7 n7Var2 = qh6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) qh6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qh6Var.getContext());
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    qh6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                qh6Var.p(true);
                                break;
                            case 1:
                                qh6Var.c(true);
                                break;
                            default:
                                pj6 pj6Var2 = qh6Var.e0;
                                si6 si6Var = qh6Var.w;
                                if (qh6Var.T <= 0 || qh6Var.R == null) {
                                    Bundle bundle = qh6Var.W;
                                    if (bundle != null && (dhdVar = qh6Var.a0) != null) {
                                        pj6Var2.F1(bundle, dhdVar, true);
                                        break;
                                    } else {
                                        int i5 = qh6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pm.D3(false);
                                                if (!qh6Var.V && !qh6Var.Q && !pj6Var2.x0) {
                                                    qh6Var.Q = true;
                                                    si6Var.invalidate();
                                                    fwe.X(si6Var, eve.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", qh6Var.N);
                                                    bundle2.putString("ephone", qh6Var.M);
                                                    bundle2.putString("phoneFormated", qh6Var.K);
                                                    qh6Var.V = true;
                                                    y0e y0eVar = new y0e();
                                                    y0eVar.phone_number = qh6Var.K;
                                                    y0eVar.phone_code_hash = qh6Var.L;
                                                    i4 = ((e) pj6Var2).currentAccount;
                                                    pj6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(y0eVar, new RequestDelegate() { // from class: kh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                                            byte b8 = b7;
                                                            Bundle bundle3 = bundle2;
                                                            qh6 qh6Var2 = qh6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    pm.h3(new mh6(qh6Var2, tLObject, bundle3, bvbVar));
                                                                    break;
                                                                default:
                                                                    pm.h3(new mh6(qh6Var2, bvbVar, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qh6Var.Q = true;
                                            si6Var.invalidate();
                                            fwe.X(si6Var, eve.C6, null);
                                            si6Var.setTextSize(1, 15.0f);
                                            int i6 = qh6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                si6Var.setText(md6.M0(2131752540, null));
                                            } else {
                                                si6Var.setText(md6.M0(2131745100, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", qh6Var.N);
                                            bundle3.putString("ephone", qh6Var.M);
                                            bundle3.putString("phoneFormated", qh6Var.K);
                                            bundle3.putInt("prevType", qh6Var.a);
                                            y0e y0eVar2 = new y0e();
                                            y0eVar2.phone_number = qh6Var.K;
                                            y0eVar2.phone_code_hash = qh6Var.L;
                                            i3 = ((e) pj6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(y0eVar2, new RequestDelegate() { // from class: kh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, bvb bvbVar) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    qh6 qh6Var2 = qh6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                            break;
                                                        default:
                                                            pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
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
                wx7Var.addView(n7Var, f2i.d(-1, -2.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                wx7Var.e(n7Var);
                wx7Var.addView(textView3, f2i.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(wx7Var, f2i.r(-1, -2, 1));
                addView(linearLayout, f2i.t(-1, -2, 1, 16, 3, 16, 0));
                n7Var.setOnEditorActionListener(new u6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, f2i.o(-1, -2));
                pg6 pg6Var = new pg6(pj6Var, context);
                this.d = pg6Var;
                int i3 = eve.C6;
                fwe.G(pg6Var, i3, null);
                fwe.X(pg6Var, i3, pj6Var.getResourceProvider());
                pg6Var.setTextSize(1, 14.0f);
                pg6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                pg6Var.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
                pg6Var.setOnClickListener(new View.OnClickListener(this) { // from class: oh6
                    public final /* synthetic */ qh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        dhd dhdVar;
                        byte b5 = b;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final qh6 qh6Var = this.b;
                        final byte b7 = 1;
                        switch (b5) {
                            case 0:
                                n7 n7Var2 = qh6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) qh6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qh6Var.getContext());
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    qh6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                qh6Var.p(true);
                                break;
                            case 1:
                                qh6Var.c(true);
                                break;
                            default:
                                pj6 pj6Var2 = qh6Var.e0;
                                si6 si6Var = qh6Var.w;
                                if (qh6Var.T <= 0 || qh6Var.R == null) {
                                    Bundle bundle = qh6Var.W;
                                    if (bundle != null && (dhdVar = qh6Var.a0) != null) {
                                        pj6Var2.F1(bundle, dhdVar, true);
                                        break;
                                    } else {
                                        int i5 = qh6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pm.D3(false);
                                                if (!qh6Var.V && !qh6Var.Q && !pj6Var2.x0) {
                                                    qh6Var.Q = true;
                                                    si6Var.invalidate();
                                                    fwe.X(si6Var, eve.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", qh6Var.N);
                                                    bundle2.putString("ephone", qh6Var.M);
                                                    bundle2.putString("phoneFormated", qh6Var.K);
                                                    qh6Var.V = true;
                                                    y0e y0eVar = new y0e();
                                                    y0eVar.phone_number = qh6Var.K;
                                                    y0eVar.phone_code_hash = qh6Var.L;
                                                    i4 = ((e) pj6Var2).currentAccount;
                                                    pj6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(y0eVar, new RequestDelegate() { // from class: kh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                                            byte b8 = b7;
                                                            Bundle bundle32 = bundle2;
                                                            qh6 qh6Var2 = qh6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                                    break;
                                                                default:
                                                                    pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qh6Var.Q = true;
                                            si6Var.invalidate();
                                            fwe.X(si6Var, eve.C6, null);
                                            si6Var.setTextSize(1, 15.0f);
                                            int i6 = qh6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                si6Var.setText(md6.M0(2131752540, null));
                                            } else {
                                                si6Var.setText(md6.M0(2131745100, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", qh6Var.N);
                                            bundle3.putString("ephone", qh6Var.M);
                                            bundle3.putString("phoneFormated", qh6Var.K);
                                            bundle3.putInt("prevType", qh6Var.a);
                                            y0e y0eVar2 = new y0e();
                                            y0eVar2.phone_number = qh6Var.K;
                                            y0eVar2.phone_code_hash = qh6Var.L;
                                            i32 = ((e) pj6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(y0eVar2, new RequestDelegate() { // from class: kh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, bvb bvbVar) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    qh6 qh6Var2 = qh6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                            break;
                                                        default:
                                                            pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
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
                addView(pg6Var, f2i.t(-2, -2, 1, 0, 18, 0, 0));
                pg6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(md6.M0(z2 ? 2131745483 : 2131745491, null));
                fwe.X(textView4, eve.j7, pj6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, f2i.d(-1, -2.0f, jq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-pm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(md6.M0(z2 ? 2131745481 : 2131745489, null));
                fwe.X(textView5, eve.s6, pj6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, f2i.d(-1, -2.0f, jq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                si6 si6Var = new si6(this, context);
                this.w = si6Var;
                fwe.G(si6Var, i3, null);
                si6Var.setLineSpacing(pm.M(2.0f), 1.0f);
                si6Var.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
                si6Var.setTextSize(1, 15.0f);
                si6Var.setGravity(19);
                final byte b5 = 2;
                si6Var.setOnClickListener(new View.OnClickListener(this) { // from class: oh6
                    public final /* synthetic */ qh6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        dhd dhdVar;
                        byte b52 = b5;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final qh6 qh6Var = this.b;
                        final byte b7 = 1;
                        switch (b52) {
                            case 0:
                                n7 n7Var2 = qh6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) qh6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qh6Var.getContext());
                                } catch (Exception e) {
                                    xc4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = n7Var2.getText();
                                    qh6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, n7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, n7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                qh6Var.p(true);
                                break;
                            case 1:
                                qh6Var.c(true);
                                break;
                            default:
                                pj6 pj6Var2 = qh6Var.e0;
                                si6 si6Var2 = qh6Var.w;
                                if (qh6Var.T <= 0 || qh6Var.R == null) {
                                    Bundle bundle = qh6Var.W;
                                    if (bundle != null && (dhdVar = qh6Var.a0) != null) {
                                        pj6Var2.F1(bundle, dhdVar, true);
                                        break;
                                    } else {
                                        int i5 = qh6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                pm.D3(false);
                                                if (!qh6Var.V && !qh6Var.Q && !pj6Var2.x0) {
                                                    qh6Var.Q = true;
                                                    si6Var2.invalidate();
                                                    fwe.X(si6Var2, eve.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", qh6Var.N);
                                                    bundle2.putString("ephone", qh6Var.M);
                                                    bundle2.putString("phoneFormated", qh6Var.K);
                                                    qh6Var.V = true;
                                                    y0e y0eVar = new y0e();
                                                    y0eVar.phone_number = qh6Var.K;
                                                    y0eVar.phone_code_hash = qh6Var.L;
                                                    i4 = ((e) pj6Var2).currentAccount;
                                                    pj6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(y0eVar, new RequestDelegate() { // from class: kh6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                                            byte b8 = b7;
                                                            Bundle bundle32 = bundle2;
                                                            qh6 qh6Var2 = qh6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                                    break;
                                                                default:
                                                                    pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qh6Var.Q = true;
                                            si6Var2.invalidate();
                                            fwe.X(si6Var2, eve.C6, null);
                                            si6Var2.setTextSize(1, 15.0f);
                                            int i6 = qh6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                si6Var2.setText(md6.M0(2131752540, null));
                                            } else {
                                                si6Var2.setText(md6.M0(2131745100, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", qh6Var.N);
                                            bundle3.putString("ephone", qh6Var.M);
                                            bundle3.putString("phoneFormated", qh6Var.K);
                                            bundle3.putInt("prevType", qh6Var.a);
                                            y0e y0eVar2 = new y0e();
                                            y0eVar2.phone_number = qh6Var.K;
                                            y0eVar2.phone_code_hash = qh6Var.L;
                                            i32 = ((e) pj6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(y0eVar2, new RequestDelegate() { // from class: kh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, bvb bvbVar) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    qh6 qh6Var2 = qh6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                            break;
                                                        default:
                                                            pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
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
                frameLayout2.addView(si6Var, f2i.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, f2i.r(-1, -1, 80));
                mlf.b(si6Var);
            }
        }
        z = true;
        p39Var.setVisibility(!z ? 8 : 0);
        addView(p39Var, f2i.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(pm.o());
        textView6.setLineSpacing(pm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(md6.M0(z2 ? 2131745479 : 2131745487, null));
        addView(textView6, f2i.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView22, f2i.t(-2, -2, 1, 8, 5, 8, 16));
        wx7 wx7Var2 = new wx7(context, null);
        this.b = wx7Var2;
        wx7Var2.setText(md6.M0(z2 ? 2131745486 : 2131745494, null));
        byte b42 = 4;
        n7 n7Var2 = new n7((byte) 4, context, this);
        this.c = n7Var2;
        n7Var2.setSingleLine();
        n7Var2.setLines(1);
        n7Var2.setCursorSize(pm.M(20.0f));
        n7Var2.setCursorWidth(1.5f);
        n7Var2.setImeOptions(268435461);
        n7Var2.setTextSize(1, 18.0f);
        n7Var2.setMaxLines(1);
        n7Var2.setBackground(null);
        n7Var2.setHint(md6.M0(z2 ? 2131745482 : 2131745490, null));
        n7Var2.addTextChangedListener(new tj(this, b42));
        n7Var2.setEllipsizeByGradient(true);
        n7Var2.setInputType(1);
        n7Var2.setTypeface(Typeface.DEFAULT);
        n7Var2.setGravity(!md6.a0 ? 5 : 3);
        n7Var2.setOnFocusChangeListener(new xt0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(pm.o());
        textView32.setText(md6.M0(2131746967, null));
        textView32.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = eve.i6;
        aveVar = ((e) pj6Var).resourceProvider;
        int u02 = eve.u0(i22, aveVar);
        aveVar2 = ((e) pj6Var).resourceProvider;
        fwe.X(textView32, i22, aveVar2);
        int M2 = pm.M(6.0f);
        int q13 = eve.q1(0.12f, u02);
        int q122 = eve.q1(0.15f, u02);
        km9 h02 = eve.h0(M2, M2, M2, M2, q13, q122, q122);
        bwe K3 = fwe.K(0.12f, i22);
        bwe K22 = fwe.K(0.15f, i22);
        aveVar3 = ((e) pj6Var).resourceProvider;
        textView32.setBackground(h02);
        fwe.j(textView32, h02, K3, K22, aveVar3);
        bai.b(textView32, 0.1f, 1.5f);
        n7Var2.setPadding(pm.M(16.0f), pm.M(13.34f), pm.M(16.0f), pm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: oh6
            public final /* synthetic */ qh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                dhd dhdVar;
                byte b52 = b2;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final qh6 qh6Var = this.b;
                final byte b7 = 1;
                switch (b52) {
                    case 0:
                        n7 n7Var22 = qh6Var.c;
                        try {
                            charSequence = ((ClipboardManager) qh6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qh6Var.getContext());
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            qh6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        qh6Var.p(true);
                        break;
                    case 1:
                        qh6Var.c(true);
                        break;
                    default:
                        pj6 pj6Var2 = qh6Var.e0;
                        si6 si6Var2 = qh6Var.w;
                        if (qh6Var.T <= 0 || qh6Var.R == null) {
                            Bundle bundle = qh6Var.W;
                            if (bundle != null && (dhdVar = qh6Var.a0) != null) {
                                pj6Var2.F1(bundle, dhdVar, true);
                                break;
                            } else {
                                int i5 = qh6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pm.D3(false);
                                        if (!qh6Var.V && !qh6Var.Q && !pj6Var2.x0) {
                                            qh6Var.Q = true;
                                            si6Var2.invalidate();
                                            fwe.X(si6Var2, eve.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", qh6Var.N);
                                            bundle2.putString("ephone", qh6Var.M);
                                            bundle2.putString("phoneFormated", qh6Var.K);
                                            qh6Var.V = true;
                                            y0e y0eVar = new y0e();
                                            y0eVar.phone_number = qh6Var.K;
                                            y0eVar.phone_code_hash = qh6Var.L;
                                            i4 = ((e) pj6Var2).currentAccount;
                                            pj6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(y0eVar, new RequestDelegate() { // from class: kh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, bvb bvbVar) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    qh6 qh6Var2 = qh6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                            break;
                                                        default:
                                                            pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    qh6Var.Q = true;
                                    si6Var2.invalidate();
                                    fwe.X(si6Var2, eve.C6, null);
                                    si6Var2.setTextSize(1, 15.0f);
                                    int i6 = qh6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        si6Var2.setText(md6.M0(2131752540, null));
                                    } else {
                                        si6Var2.setText(md6.M0(2131745100, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", qh6Var.N);
                                    bundle3.putString("ephone", qh6Var.M);
                                    bundle3.putString("phoneFormated", qh6Var.K);
                                    bundle3.putInt("prevType", qh6Var.a);
                                    y0e y0eVar2 = new y0e();
                                    y0eVar2.phone_number = qh6Var.K;
                                    y0eVar2.phone_code_hash = qh6Var.L;
                                    i32 = ((e) pj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(y0eVar2, new RequestDelegate() { // from class: kh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            qh6 qh6Var2 = qh6Var;
                                            switch (b8) {
                                                case 0:
                                                    pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                    break;
                                                default:
                                                    pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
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
        wx7Var2.addView(n7Var2, f2i.d(-1, -2.0f, jq7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        wx7Var2.e(n7Var2);
        wx7Var2.addView(textView32, f2i.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(wx7Var2, f2i.r(-1, -2, 1));
        addView(linearLayout2, f2i.t(-1, -2, 1, 16, 3, 16, 0));
        n7Var2.setOnEditorActionListener(new u6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, f2i.o(-1, -2));
        pg6 pg6Var2 = new pg6(pj6Var, context);
        this.d = pg6Var2;
        int i32 = eve.C6;
        fwe.G(pg6Var2, i32, null);
        fwe.X(pg6Var2, i32, pj6Var.getResourceProvider());
        pg6Var2.setTextSize(1, 14.0f);
        pg6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        pg6Var2.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
        pg6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: oh6
            public final /* synthetic */ qh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                dhd dhdVar;
                byte b52 = b;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final qh6 qh6Var = this.b;
                final byte b7 = 1;
                switch (b52) {
                    case 0:
                        n7 n7Var22 = qh6Var.c;
                        try {
                            charSequence = ((ClipboardManager) qh6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qh6Var.getContext());
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            qh6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        qh6Var.p(true);
                        break;
                    case 1:
                        qh6Var.c(true);
                        break;
                    default:
                        pj6 pj6Var2 = qh6Var.e0;
                        si6 si6Var2 = qh6Var.w;
                        if (qh6Var.T <= 0 || qh6Var.R == null) {
                            Bundle bundle = qh6Var.W;
                            if (bundle != null && (dhdVar = qh6Var.a0) != null) {
                                pj6Var2.F1(bundle, dhdVar, true);
                                break;
                            } else {
                                int i5 = qh6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pm.D3(false);
                                        if (!qh6Var.V && !qh6Var.Q && !pj6Var2.x0) {
                                            qh6Var.Q = true;
                                            si6Var2.invalidate();
                                            fwe.X(si6Var2, eve.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", qh6Var.N);
                                            bundle2.putString("ephone", qh6Var.M);
                                            bundle2.putString("phoneFormated", qh6Var.K);
                                            qh6Var.V = true;
                                            y0e y0eVar = new y0e();
                                            y0eVar.phone_number = qh6Var.K;
                                            y0eVar.phone_code_hash = qh6Var.L;
                                            i4 = ((e) pj6Var2).currentAccount;
                                            pj6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(y0eVar, new RequestDelegate() { // from class: kh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, bvb bvbVar) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    qh6 qh6Var2 = qh6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                            break;
                                                        default:
                                                            pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    qh6Var.Q = true;
                                    si6Var2.invalidate();
                                    fwe.X(si6Var2, eve.C6, null);
                                    si6Var2.setTextSize(1, 15.0f);
                                    int i6 = qh6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        si6Var2.setText(md6.M0(2131752540, null));
                                    } else {
                                        si6Var2.setText(md6.M0(2131745100, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", qh6Var.N);
                                    bundle3.putString("ephone", qh6Var.M);
                                    bundle3.putString("phoneFormated", qh6Var.K);
                                    bundle3.putInt("prevType", qh6Var.a);
                                    y0e y0eVar2 = new y0e();
                                    y0eVar2.phone_number = qh6Var.K;
                                    y0eVar2.phone_code_hash = qh6Var.L;
                                    i322 = ((e) pj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(y0eVar2, new RequestDelegate() { // from class: kh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            qh6 qh6Var2 = qh6Var;
                                            switch (b8) {
                                                case 0:
                                                    pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                    break;
                                                default:
                                                    pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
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
        addView(pg6Var2, f2i.t(-2, -2, 1, 0, 18, 0, 0));
        pg6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(md6.M0(z2 ? 2131745483 : 2131745491, null));
        fwe.X(textView42, eve.j7, pj6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, f2i.d(-1, -2.0f, jq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-pm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(md6.M0(z2 ? 2131745481 : 2131745489, null));
        fwe.X(textView52, eve.s6, pj6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, f2i.d(-1, -2.0f, jq7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        si6 si6Var2 = new si6(this, context);
        this.w = si6Var2;
        fwe.G(si6Var2, i32, null);
        si6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        si6Var2.setPadding(pm.M(14.0f), pm.M(8.0f), pm.M(14.0f), pm.M(16.0f));
        si6Var2.setTextSize(1, 15.0f);
        si6Var2.setGravity(19);
        final byte b52 = 2;
        si6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: oh6
            public final /* synthetic */ qh6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                dhd dhdVar;
                byte b522 = b52;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final qh6 qh6Var = this.b;
                final byte b7 = 1;
                switch (b522) {
                    case 0:
                        n7 n7Var22 = qh6Var.c;
                        try {
                            charSequence = ((ClipboardManager) qh6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qh6Var.getContext());
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = n7Var22.getText();
                            qh6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, n7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, n7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        qh6Var.p(true);
                        break;
                    case 1:
                        qh6Var.c(true);
                        break;
                    default:
                        pj6 pj6Var2 = qh6Var.e0;
                        si6 si6Var22 = qh6Var.w;
                        if (qh6Var.T <= 0 || qh6Var.R == null) {
                            Bundle bundle = qh6Var.W;
                            if (bundle != null && (dhdVar = qh6Var.a0) != null) {
                                pj6Var2.F1(bundle, dhdVar, true);
                                break;
                            } else {
                                int i5 = qh6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        pm.D3(false);
                                        if (!qh6Var.V && !qh6Var.Q && !pj6Var2.x0) {
                                            qh6Var.Q = true;
                                            si6Var22.invalidate();
                                            fwe.X(si6Var22, eve.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", qh6Var.N);
                                            bundle2.putString("ephone", qh6Var.M);
                                            bundle2.putString("phoneFormated", qh6Var.K);
                                            qh6Var.V = true;
                                            y0e y0eVar = new y0e();
                                            y0eVar.phone_number = qh6Var.K;
                                            y0eVar.phone_code_hash = qh6Var.L;
                                            i4 = ((e) pj6Var2).currentAccount;
                                            pj6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(y0eVar, new RequestDelegate() { // from class: kh6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, bvb bvbVar) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    qh6 qh6Var2 = qh6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                            break;
                                                        default:
                                                            pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    qh6Var.Q = true;
                                    si6Var22.invalidate();
                                    fwe.X(si6Var22, eve.C6, null);
                                    si6Var22.setTextSize(1, 15.0f);
                                    int i6 = qh6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        si6Var22.setText(md6.M0(2131752540, null));
                                    } else {
                                        si6Var22.setText(md6.M0(2131745100, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", qh6Var.N);
                                    bundle3.putString("ephone", qh6Var.M);
                                    bundle3.putString("phoneFormated", qh6Var.K);
                                    bundle3.putInt("prevType", qh6Var.a);
                                    y0e y0eVar2 = new y0e();
                                    y0eVar2.phone_number = qh6Var.K;
                                    y0eVar2.phone_code_hash = qh6Var.L;
                                    i322 = ((e) pj6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(y0eVar2, new RequestDelegate() { // from class: kh6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, bvb bvbVar) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            qh6 qh6Var2 = qh6Var;
                                            switch (b8) {
                                                case 0:
                                                    pm.h3(new mh6(qh6Var2, tLObject, bundle32, bvbVar));
                                                    break;
                                                default:
                                                    pm.h3(new mh6(qh6Var2, bvbVar, bundle32, tLObject));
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
        frameLayout22.addView(si6Var2, f2i.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, f2i.r(-1, -1, 80));
        mlf.b(si6Var2);
    }

    public static String s(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // mla
    public final boolean b() {
        return true;
    }

    @Override // mla
    public final boolean c(boolean z) {
        pj6 pj6Var = this.e0;
        pj6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            pj6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // mla
    public final void d() {
        this.V = false;
    }

    @Override // mla
    public final void f() {
        pm.r(this.b0);
    }

    @Override // mla
    public String getHeaderName() {
        return md6.M0(2131747867, "NewPassword");
    }

    @Override // mla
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
        c1e c1eVar = new c1e();
        c1eVar.phone_number = this.K;
        c1eVar.phone_code = obj;
        c1eVar.phone_code_hash = this.L;
        pj6 pj6Var = this.e0;
        pj6Var.R1(pj6Var.getConnectionsManager().sendRequest(c1eVar, new jh6(this, c1eVar, (byte) 0), 10), true);
        pj6Var.b2(true, true);
    }

    @Override // mla
    public final void i() {
        p(true);
    }

    @Override // mla
    public final void j() {
        pm.i3(new nh6(this, (byte) 3), pj6.G0);
    }

    @Override // mla
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // mla
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // mla
    public final void m(Bundle bundle, boolean z) {
        si6 si6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            fwe.X(si6Var, eve.C6, null);
            int i = this.I;
            si6Var.setText(pm.J2(md6.M0(i == 17 ? 2131745578 : i == 16 ? 2131745576 : i == 3 ? 2131745575 : 2131745577, null), true, pm.M(1.0f), pm.M(1.0f)));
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
        pg6 pg6Var = this.d;
        if (i2 == 17) {
            pg6Var.setVisibility(0);
            pg6Var.setText(pm.J2(md6.M0(2131753708, null), true, pm.M(-1.0f), pm.M(1.0f)));
        } else if (i2 == 16) {
            pg6Var.setVisibility(0);
            pg6Var.setText(pm.J2(md6.M0(2131753707, null), true, pm.M(-1.0f), pm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            pg6Var.setVisibility(0);
            pg6Var.setText(pm.J2(md6.M0(2131753709, null), true, pm.M(-1.0f), pm.M(1.0f)));
        } else {
            pg6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        pj6 pj6Var = this.e0;
        pj6Var.x0 = false;
        si6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + x98.g().f(x98.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            s98.p(null, null, !z2 ? 2131745480 : 2131745488, new Object[]{str}, textView);
        } else {
            s98.p(null, null, !z2 ? 2131745484 : 2131745492, new Object[]{str, str2}, textView);
        }
        pj6Var.d2(n7Var);
        n7Var.requestFocus();
        p39 p39Var = this.h;
        if (p39Var.getAnimatedDrawable() != null) {
            p39Var.getAnimatedDrawable().J(0, false, false);
        }
        pm.i3(new rw5(p39Var, (byte) 18), 500L);
        p(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = eve.s6;
        fwe.X(si6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            si6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        fwe.X(si6Var, i3, null);
        si6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new ox3(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * pm.M(-5.0f));
        q33 q33Var = q33.h;
        qm8.u(translationY, q33Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * pm.M(this.y ? 5.0f : -5.0f)).setInterpolator(q33Var).setDuration(290L).start();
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
        nh6 nh6Var = this.b0;
        pm.r(nh6Var);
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
                q33 q33Var = q33.h;
                scaleY.setInterpolator(q33Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = pm.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(q33Var).setDuration(300L).start();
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
                    f2 = pm.M(this.y ? 5.0f : -5.0f);
                }
                textView2.setTranslationY(f2);
            }
        }
        pm.i3(nh6Var, 5000L);
    }

    public final void q() {
        si6 si6Var = this.w;
        int i = eve.s6;
        fwe.X(si6Var, i, null);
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
            xc4.g(e, true);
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
            textView.setText(md6.M0(!z2 ? 2131745485 : 2131745493, null));
        } else if (TextUtils.isEmpty(n7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(md6.M0(!z2 ? 2131745483 : 2131745491, null));
        }
        if (!this.y && !this.H) {
            pm.F3(this.d0, n7Var, null);
            pm.F3(this.d0, textView, null);
        }
        nh6 nh6Var = this.c0;
        pm.r(nh6Var);
        n(true);
        pm.i3(nh6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // mla
    public final void updateColors() {
        int i = eve.A6;
        pj6 pj6Var = this.e0;
        this.n.setTextColor(pj6Var.getThemedColor(i));
        this.r.setTextColor(pj6Var.getThemedColor(eve.x6));
        int themedColor = pj6Var.getThemedColor(i);
        n7 n7Var = this.c;
        n7Var.setTextColor(themedColor);
        n7Var.setCursorColor(pj6Var.getThemedColor(eve.f6));
        n7Var.setHintTextColor(pj6Var.getThemedColor(eve.B6));
        this.b.f();
    }
}
