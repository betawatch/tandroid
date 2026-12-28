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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qm6 extends fva {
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
    public e6d a0;
    public final f38 b;
    public final nm6 b0;
    public final l7 c;
    public final nm6 c0;
    public final ql6 d;
    public float d0;
    public final TextView e;
    public final /* synthetic */ po6 e0;
    public final TextView f;
    public final sa9 h;
    public final TextView n;
    public final TextView r;
    public final TextView s;
    public final sn6 w;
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
    public qm6(po6 po6Var, Context context, int i) {
        super(context);
        boolean z;
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        this.e0 = po6Var;
        final byte b = 1;
        this.x = true;
        final byte b2 = 0;
        this.y = false;
        this.H = false;
        this.S = new Object();
        this.T = 60000;
        this.b0 = new nm6(this, (byte) 1);
        this.c0 = new nm6(this, (byte) 2);
        this.d0 = -3.0f;
        this.a = i;
        byte b3 = 16;
        boolean z2 = i != 16;
        setOrientation(1);
        sa9 sa9Var = new sa9(context);
        this.h = sa9Var;
        sa9Var.setScaleType(ImageView.ScaleType.CENTER);
        sa9Var.f(R.raw.bubble, 95, 95, null);
        if (!nm.Q1()) {
            Point point = nm.q;
            if (point.x <= point.y || nm.S1()) {
                z = false;
                sa9Var.setVisibility(!z ? 8 : 0);
                addView(sa9Var, nqh.t(95, 95, 1, 0, 10, 0, 5));
                TextView textView = new TextView(context);
                this.n = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(nm.o());
                textView.setLineSpacing(nm.M(2.0f), 1.0f);
                textView.setGravity(49);
                textView.setText(ki6.M0(z2 ? 2131745512 : 2131745520, null));
                addView(textView, nqh.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
                TextView textView2 = new TextView(context);
                this.r = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(1);
                textView2.setLineSpacing(nm.M(2.0f), 1.0f);
                addView(textView2, nqh.t(-2, -2, 1, 8, 5, 8, 16));
                f38 f38Var = new f38(context, null);
                this.b = f38Var;
                f38Var.setText(ki6.M0(z2 ? 2131745519 : 2131745527, null));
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
                l7Var.setHint(ki6.M0(z2 ? 2131745515 : 2131745523, null));
                l7Var.addTextChangedListener(new rj(this, b4));
                l7Var.setEllipsizeByGradient(true);
                l7Var.setInputType(1);
                l7Var.setTypeface(Typeface.DEFAULT);
                l7Var.setGravity(!ki6.a0 ? 5 : 3);
                l7Var.setOnFocusChangeListener(new lu0(this, (byte) 9));
                TextView textView3 = new TextView(context);
                this.s = textView3;
                textView3.setTextSize(1, 12.0f);
                textView3.setTypeface(nm.o());
                textView3.setText(ki6.M0(2131747000, null));
                textView3.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                textView3.setGravity(17);
                int i2 = aje.i6;
                wieVar = ((e) po6Var).resourceProvider;
                int u0 = aje.u0(i2, wieVar);
                wieVar2 = ((e) po6Var).resourceProvider;
                cke.X(textView3, i2, wieVar2);
                int M = nm.M(6.0f);
                int q1 = aje.q1(0.12f, u0);
                int q12 = aje.q1(0.15f, u0);
                wu9 h0 = aje.h0(M, M, M, M, q1, q12, q12);
                yje K = cke.K(0.12f, i2);
                yje K2 = cke.K(0.15f, i2);
                wieVar3 = ((e) po6Var).resourceProvider;
                textView3.setBackground(h0);
                cke.j(textView3, h0, K, K2, wieVar3);
                cxh.b(textView3, 0.1f, 1.5f);
                l7Var.setPadding(nm.M(16.0f), nm.M(13.34f), nm.M(16.0f), nm.M(13.34f));
                textView3.setOnClickListener(new View.OnClickListener(this) { // from class: pm6
                    public final /* synthetic */ qm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3;
                        int i4;
                        e6d e6dVar;
                        byte b5 = b2;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final qm6 qm6Var = this.b;
                        final byte b7 = 1;
                        switch (b5) {
                            case 0:
                                l7 l7Var2 = qm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) qm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qm6Var.getContext());
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    qm6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                qm6Var.q(true);
                                break;
                            case 1:
                                qm6Var.c(true);
                                break;
                            default:
                                po6 po6Var2 = qm6Var.e0;
                                sn6 sn6Var = qm6Var.w;
                                if (qm6Var.T <= 0 || qm6Var.R == null) {
                                    Bundle bundle = qm6Var.W;
                                    if (bundle != null && (e6dVar = qm6Var.a0) != null) {
                                        po6Var2.F1(bundle, e6dVar, true);
                                        break;
                                    } else {
                                        int i5 = qm6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                nm.D3(false);
                                                if (!qm6Var.V && !qm6Var.Q && !po6Var2.x0) {
                                                    qm6Var.Q = true;
                                                    sn6Var.invalidate();
                                                    cke.X(sn6Var, aje.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", qm6Var.N);
                                                    bundle2.putString("ephone", qm6Var.M);
                                                    bundle2.putString("phoneFormated", qm6Var.K);
                                                    qm6Var.V = true;
                                                    wod wodVar = new wod();
                                                    wodVar.phone_number = qm6Var.K;
                                                    wodVar.phone_code_hash = qm6Var.L;
                                                    i4 = ((e) po6Var2).currentAccount;
                                                    po6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(wodVar, new RequestDelegate() { // from class: mm6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b8 = b7;
                                                            Bundle bundle3 = bundle2;
                                                            qm6 qm6Var2 = qm6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    nm.h3(new om6(qm6Var2, tLObject, bundle3, tL_error));
                                                                    break;
                                                                default:
                                                                    nm.h3(new om6(qm6Var2, tL_error, bundle3, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qm6Var.Q = true;
                                            sn6Var.invalidate();
                                            cke.X(sn6Var, aje.C6, null);
                                            sn6Var.setTextSize(1, 15.0f);
                                            int i6 = qm6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                sn6Var.setText(ki6.M0(2131752540, null));
                                            } else {
                                                sn6Var.setText(ki6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", qm6Var.N);
                                            bundle3.putString("ephone", qm6Var.M);
                                            bundle3.putString("phoneFormated", qm6Var.K);
                                            bundle3.putInt("prevType", qm6Var.a);
                                            wod wodVar2 = new wod();
                                            wodVar2.phone_number = qm6Var.K;
                                            wodVar2.phone_code_hash = qm6Var.L;
                                            i3 = ((e) po6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i3).sendRequest(wodVar2, new RequestDelegate() { // from class: mm6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    qm6 qm6Var2 = qm6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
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
                f38Var.addView(l7Var, nqh.d(-1, -2.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
                f38Var.e(l7Var);
                f38Var.addView(textView3, nqh.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.addView(f38Var, nqh.r(-1, -2, 1));
                addView(linearLayout, nqh.t(-1, -2, 1, 16, 3, 16, 0));
                l7Var.setOnEditorActionListener(new s6(this, b3));
                FrameLayout frameLayout = new FrameLayout(context);
                linearLayout.addView(frameLayout, nqh.o(-1, -2));
                ql6 ql6Var = new ql6(po6Var, context);
                this.d = ql6Var;
                int i3 = aje.C6;
                cke.G(ql6Var, i3, null);
                cke.X(ql6Var, i3, po6Var.getResourceProvider());
                ql6Var.setTextSize(1, 14.0f);
                ql6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                ql6Var.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                ql6Var.setOnClickListener(new View.OnClickListener(this) { // from class: pm6
                    public final /* synthetic */ qm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        e6d e6dVar;
                        byte b5 = b;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final qm6 qm6Var = this.b;
                        final byte b7 = 1;
                        switch (b5) {
                            case 0:
                                l7 l7Var2 = qm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) qm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qm6Var.getContext());
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    qm6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                qm6Var.q(true);
                                break;
                            case 1:
                                qm6Var.c(true);
                                break;
                            default:
                                po6 po6Var2 = qm6Var.e0;
                                sn6 sn6Var = qm6Var.w;
                                if (qm6Var.T <= 0 || qm6Var.R == null) {
                                    Bundle bundle = qm6Var.W;
                                    if (bundle != null && (e6dVar = qm6Var.a0) != null) {
                                        po6Var2.F1(bundle, e6dVar, true);
                                        break;
                                    } else {
                                        int i5 = qm6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                nm.D3(false);
                                                if (!qm6Var.V && !qm6Var.Q && !po6Var2.x0) {
                                                    qm6Var.Q = true;
                                                    sn6Var.invalidate();
                                                    cke.X(sn6Var, aje.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", qm6Var.N);
                                                    bundle2.putString("ephone", qm6Var.M);
                                                    bundle2.putString("phoneFormated", qm6Var.K);
                                                    qm6Var.V = true;
                                                    wod wodVar = new wod();
                                                    wodVar.phone_number = qm6Var.K;
                                                    wodVar.phone_code_hash = qm6Var.L;
                                                    i4 = ((e) po6Var2).currentAccount;
                                                    po6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(wodVar, new RequestDelegate() { // from class: mm6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b8 = b7;
                                                            Bundle bundle32 = bundle2;
                                                            qm6 qm6Var2 = qm6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qm6Var.Q = true;
                                            sn6Var.invalidate();
                                            cke.X(sn6Var, aje.C6, null);
                                            sn6Var.setTextSize(1, 15.0f);
                                            int i6 = qm6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                sn6Var.setText(ki6.M0(2131752540, null));
                                            } else {
                                                sn6Var.setText(ki6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", qm6Var.N);
                                            bundle3.putString("ephone", qm6Var.M);
                                            bundle3.putString("phoneFormated", qm6Var.K);
                                            bundle3.putInt("prevType", qm6Var.a);
                                            wod wodVar2 = new wod();
                                            wodVar2.phone_number = qm6Var.K;
                                            wodVar2.phone_code_hash = qm6Var.L;
                                            i32 = ((e) po6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(wodVar2, new RequestDelegate() { // from class: mm6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    qm6 qm6Var2 = qm6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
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
                addView(ql6Var, nqh.t(-2, -2, 1, 0, 18, 0, 0));
                ql6Var.setVisibility(8);
                TextView textView4 = new TextView(context);
                this.e = textView4;
                textView4.setPivotX(0.0f);
                textView4.setPivotY(0.0f);
                textView4.setText(ki6.M0(z2 ? 2131745516 : 2131745524, null));
                cke.X(textView4, aje.j7, po6Var.getResourceProvider());
                textView4.setTextSize(1, 13.0f);
                frameLayout.addView(textView4, nqh.d(-1, -2.0f, yv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                textView4.setAlpha(0.0f);
                textView4.setScaleX(0.8f);
                textView4.setScaleY(0.8f);
                textView4.setTranslationY(-nm.M(4.0f));
                TextView textView5 = new TextView(context);
                this.f = textView5;
                textView5.setPivotX(0.0f);
                textView5.setPivotY(0.0f);
                textView5.setText(ki6.M0(z2 ? 2131745514 : 2131745522, null));
                cke.X(textView5, aje.s6, po6Var.getResourceProvider());
                textView5.setTextSize(1, 13.0f);
                frameLayout.addView(textView5, nqh.d(-1, -2.0f, yv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
                sn6 sn6Var = new sn6(this, context);
                this.w = sn6Var;
                cke.G(sn6Var, i3, null);
                sn6Var.setLineSpacing(nm.M(2.0f), 1.0f);
                sn6Var.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
                sn6Var.setTextSize(1, 15.0f);
                sn6Var.setGravity(19);
                final byte b5 = 2;
                sn6Var.setOnClickListener(new View.OnClickListener(this) { // from class: pm6
                    public final /* synthetic */ qm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32;
                        int i4;
                        e6d e6dVar;
                        byte b52 = b5;
                        CharSequence charSequence = null;
                        final byte b6 = 0;
                        final qm6 qm6Var = this.b;
                        final byte b7 = 1;
                        switch (b52) {
                            case 0:
                                l7 l7Var2 = qm6Var.c;
                                try {
                                    charSequence = ((ClipboardManager) qm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qm6Var.getContext());
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                if (charSequence != null) {
                                    Editable text = l7Var2.getText();
                                    qm6Var.H = true;
                                    if (text != null) {
                                        int max = Math.max(0, l7Var2.getSelectionStart());
                                        text.replace(max, Math.max(max, l7Var2.getSelectionEnd()), charSequence);
                                    }
                                }
                                qm6Var.q(true);
                                break;
                            case 1:
                                qm6Var.c(true);
                                break;
                            default:
                                po6 po6Var2 = qm6Var.e0;
                                sn6 sn6Var2 = qm6Var.w;
                                if (qm6Var.T <= 0 || qm6Var.R == null) {
                                    Bundle bundle = qm6Var.W;
                                    if (bundle != null && (e6dVar = qm6Var.a0) != null) {
                                        po6Var2.F1(bundle, e6dVar, true);
                                        break;
                                    } else {
                                        int i5 = qm6Var.I;
                                        if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                            if (i5 == 3) {
                                                nm.D3(false);
                                                if (!qm6Var.V && !qm6Var.Q && !po6Var2.x0) {
                                                    qm6Var.Q = true;
                                                    sn6Var2.invalidate();
                                                    cke.X(sn6Var2, aje.C6, null);
                                                    final Bundle bundle2 = new Bundle();
                                                    bundle2.putString("phone", qm6Var.N);
                                                    bundle2.putString("ephone", qm6Var.M);
                                                    bundle2.putString("phoneFormated", qm6Var.K);
                                                    qm6Var.V = true;
                                                    wod wodVar = new wod();
                                                    wodVar.phone_number = qm6Var.K;
                                                    wodVar.phone_code_hash = qm6Var.L;
                                                    i4 = ((e) po6Var2).currentAccount;
                                                    po6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(wodVar, new RequestDelegate() { // from class: mm6
                                                        @Override // org.telegram.tgnet.RequestDelegate
                                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                            byte b8 = b7;
                                                            Bundle bundle32 = bundle2;
                                                            qm6 qm6Var2 = qm6Var;
                                                            switch (b8) {
                                                                case 0:
                                                                    nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                                    break;
                                                                default:
                                                                    nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
                                                                    break;
                                                            }
                                                        }
                                                    }, 10), true);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qm6Var.Q = true;
                                            sn6Var2.invalidate();
                                            cke.X(sn6Var2, aje.C6, null);
                                            sn6Var2.setTextSize(1, 15.0f);
                                            int i6 = qm6Var.I;
                                            if (i6 == 4 || i6 == 11) {
                                                sn6Var2.setText(ki6.M0(2131752540, null));
                                            } else {
                                                sn6Var2.setText(ki6.M0(2131745133, null));
                                            }
                                            final Bundle bundle3 = new Bundle();
                                            bundle3.putString("phone", qm6Var.N);
                                            bundle3.putString("ephone", qm6Var.M);
                                            bundle3.putString("phoneFormated", qm6Var.K);
                                            bundle3.putInt("prevType", qm6Var.a);
                                            wod wodVar2 = new wod();
                                            wodVar2.phone_number = qm6Var.K;
                                            wodVar2.phone_code_hash = qm6Var.L;
                                            i32 = ((e) po6Var2).currentAccount;
                                            ConnectionsManager.getInstance(i32).sendRequest(wodVar2, new RequestDelegate() { // from class: mm6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b6;
                                                    Bundle bundle32 = bundle3;
                                                    qm6 qm6Var2 = qm6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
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
                frameLayout2.addView(sn6Var, nqh.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
                addView(frameLayout2, nqh.r(-1, -1, 80));
                wa7.b(sn6Var);
            }
        }
        z = true;
        sa9Var.setVisibility(!z ? 8 : 0);
        addView(sa9Var, nqh.t(95, 95, 1, 0, 10, 0, 5));
        TextView textView6 = new TextView(context);
        this.n = textView6;
        textView6.setTextSize(1, 18.0f);
        textView6.setTypeface(nm.o());
        textView6.setLineSpacing(nm.M(2.0f), 1.0f);
        textView6.setGravity(49);
        textView6.setText(ki6.M0(z2 ? 2131745512 : 2131745520, null));
        addView(textView6, nqh.t(-2, -2, 1, 8, !z ? 25 : 0, 8, 0));
        TextView textView22 = new TextView(context);
        this.r = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(1);
        textView22.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView22, nqh.t(-2, -2, 1, 8, 5, 8, 16));
        f38 f38Var2 = new f38(context, null);
        this.b = f38Var2;
        f38Var2.setText(ki6.M0(z2 ? 2131745519 : 2131745527, null));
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
        l7Var2.setHint(ki6.M0(z2 ? 2131745515 : 2131745523, null));
        l7Var2.addTextChangedListener(new rj(this, b42));
        l7Var2.setEllipsizeByGradient(true);
        l7Var2.setInputType(1);
        l7Var2.setTypeface(Typeface.DEFAULT);
        l7Var2.setGravity(!ki6.a0 ? 5 : 3);
        l7Var2.setOnFocusChangeListener(new lu0(this, (byte) 9));
        TextView textView32 = new TextView(context);
        this.s = textView32;
        textView32.setTextSize(1, 12.0f);
        textView32.setTypeface(nm.o());
        textView32.setText(ki6.M0(2131747000, null));
        textView32.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        textView32.setGravity(17);
        int i22 = aje.i6;
        wieVar = ((e) po6Var).resourceProvider;
        int u02 = aje.u0(i22, wieVar);
        wieVar2 = ((e) po6Var).resourceProvider;
        cke.X(textView32, i22, wieVar2);
        int M2 = nm.M(6.0f);
        int q13 = aje.q1(0.12f, u02);
        int q122 = aje.q1(0.15f, u02);
        wu9 h02 = aje.h0(M2, M2, M2, M2, q13, q122, q122);
        yje K3 = cke.K(0.12f, i22);
        yje K22 = cke.K(0.15f, i22);
        wieVar3 = ((e) po6Var).resourceProvider;
        textView32.setBackground(h02);
        cke.j(textView32, h02, K3, K22, wieVar3);
        cxh.b(textView32, 0.1f, 1.5f);
        l7Var2.setPadding(nm.M(16.0f), nm.M(13.34f), nm.M(16.0f), nm.M(13.34f));
        textView32.setOnClickListener(new View.OnClickListener(this) { // from class: pm6
            public final /* synthetic */ qm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32;
                int i4;
                e6d e6dVar;
                byte b52 = b2;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final qm6 qm6Var = this.b;
                final byte b7 = 1;
                switch (b52) {
                    case 0:
                        l7 l7Var22 = qm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) qm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qm6Var.getContext());
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            qm6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        qm6Var.q(true);
                        break;
                    case 1:
                        qm6Var.c(true);
                        break;
                    default:
                        po6 po6Var2 = qm6Var.e0;
                        sn6 sn6Var2 = qm6Var.w;
                        if (qm6Var.T <= 0 || qm6Var.R == null) {
                            Bundle bundle = qm6Var.W;
                            if (bundle != null && (e6dVar = qm6Var.a0) != null) {
                                po6Var2.F1(bundle, e6dVar, true);
                                break;
                            } else {
                                int i5 = qm6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        nm.D3(false);
                                        if (!qm6Var.V && !qm6Var.Q && !po6Var2.x0) {
                                            qm6Var.Q = true;
                                            sn6Var2.invalidate();
                                            cke.X(sn6Var2, aje.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", qm6Var.N);
                                            bundle2.putString("ephone", qm6Var.M);
                                            bundle2.putString("phoneFormated", qm6Var.K);
                                            qm6Var.V = true;
                                            wod wodVar = new wod();
                                            wodVar.phone_number = qm6Var.K;
                                            wodVar.phone_code_hash = qm6Var.L;
                                            i4 = ((e) po6Var2).currentAccount;
                                            po6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(wodVar, new RequestDelegate() { // from class: mm6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    qm6 qm6Var2 = qm6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    qm6Var.Q = true;
                                    sn6Var2.invalidate();
                                    cke.X(sn6Var2, aje.C6, null);
                                    sn6Var2.setTextSize(1, 15.0f);
                                    int i6 = qm6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        sn6Var2.setText(ki6.M0(2131752540, null));
                                    } else {
                                        sn6Var2.setText(ki6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", qm6Var.N);
                                    bundle3.putString("ephone", qm6Var.M);
                                    bundle3.putString("phoneFormated", qm6Var.K);
                                    bundle3.putInt("prevType", qm6Var.a);
                                    wod wodVar2 = new wod();
                                    wodVar2.phone_number = qm6Var.K;
                                    wodVar2.phone_code_hash = qm6Var.L;
                                    i32 = ((e) po6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i32).sendRequest(wodVar2, new RequestDelegate() { // from class: mm6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            qm6 qm6Var2 = qm6Var;
                                            switch (b8) {
                                                case 0:
                                                    nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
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
        f38Var2.addView(l7Var2, nqh.d(-1, -2.0f, yv7.D1, 0.0f, 0.0f, 0.0f, 0.0f));
        f38Var2.e(l7Var2);
        f38Var2.addView(textView32, nqh.d(-2, 26.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(f38Var2, nqh.r(-1, -2, 1));
        addView(linearLayout2, nqh.t(-1, -2, 1, 16, 3, 16, 0));
        l7Var2.setOnEditorActionListener(new s6(this, b3));
        FrameLayout frameLayout3 = new FrameLayout(context);
        linearLayout2.addView(frameLayout3, nqh.o(-1, -2));
        ql6 ql6Var2 = new ql6(po6Var, context);
        this.d = ql6Var2;
        int i32 = aje.C6;
        cke.G(ql6Var2, i32, null);
        cke.X(ql6Var2, i32, po6Var.getResourceProvider());
        ql6Var2.setTextSize(1, 14.0f);
        ql6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        ql6Var2.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
        ql6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pm6
            public final /* synthetic */ qm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                e6d e6dVar;
                byte b52 = b;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final qm6 qm6Var = this.b;
                final byte b7 = 1;
                switch (b52) {
                    case 0:
                        l7 l7Var22 = qm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) qm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qm6Var.getContext());
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            qm6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        qm6Var.q(true);
                        break;
                    case 1:
                        qm6Var.c(true);
                        break;
                    default:
                        po6 po6Var2 = qm6Var.e0;
                        sn6 sn6Var2 = qm6Var.w;
                        if (qm6Var.T <= 0 || qm6Var.R == null) {
                            Bundle bundle = qm6Var.W;
                            if (bundle != null && (e6dVar = qm6Var.a0) != null) {
                                po6Var2.F1(bundle, e6dVar, true);
                                break;
                            } else {
                                int i5 = qm6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        nm.D3(false);
                                        if (!qm6Var.V && !qm6Var.Q && !po6Var2.x0) {
                                            qm6Var.Q = true;
                                            sn6Var2.invalidate();
                                            cke.X(sn6Var2, aje.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", qm6Var.N);
                                            bundle2.putString("ephone", qm6Var.M);
                                            bundle2.putString("phoneFormated", qm6Var.K);
                                            qm6Var.V = true;
                                            wod wodVar = new wod();
                                            wodVar.phone_number = qm6Var.K;
                                            wodVar.phone_code_hash = qm6Var.L;
                                            i4 = ((e) po6Var2).currentAccount;
                                            po6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(wodVar, new RequestDelegate() { // from class: mm6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    qm6 qm6Var2 = qm6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    qm6Var.Q = true;
                                    sn6Var2.invalidate();
                                    cke.X(sn6Var2, aje.C6, null);
                                    sn6Var2.setTextSize(1, 15.0f);
                                    int i6 = qm6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        sn6Var2.setText(ki6.M0(2131752540, null));
                                    } else {
                                        sn6Var2.setText(ki6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", qm6Var.N);
                                    bundle3.putString("ephone", qm6Var.M);
                                    bundle3.putString("phoneFormated", qm6Var.K);
                                    bundle3.putInt("prevType", qm6Var.a);
                                    wod wodVar2 = new wod();
                                    wodVar2.phone_number = qm6Var.K;
                                    wodVar2.phone_code_hash = qm6Var.L;
                                    i322 = ((e) po6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(wodVar2, new RequestDelegate() { // from class: mm6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            qm6 qm6Var2 = qm6Var;
                                            switch (b8) {
                                                case 0:
                                                    nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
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
        addView(ql6Var2, nqh.t(-2, -2, 1, 0, 18, 0, 0));
        ql6Var2.setVisibility(8);
        TextView textView42 = new TextView(context);
        this.e = textView42;
        textView42.setPivotX(0.0f);
        textView42.setPivotY(0.0f);
        textView42.setText(ki6.M0(z2 ? 2131745516 : 2131745524, null));
        cke.X(textView42, aje.j7, po6Var.getResourceProvider());
        textView42.setTextSize(1, 13.0f);
        frameLayout3.addView(textView42, nqh.d(-1, -2.0f, yv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        textView42.setAlpha(0.0f);
        textView42.setScaleX(0.8f);
        textView42.setScaleY(0.8f);
        textView42.setTranslationY(-nm.M(4.0f));
        TextView textView52 = new TextView(context);
        this.f = textView52;
        textView52.setPivotX(0.0f);
        textView52.setPivotY(0.0f);
        textView52.setText(ki6.M0(z2 ? 2131745514 : 2131745522, null));
        cke.X(textView52, aje.s6, po6Var.getResourceProvider());
        textView52.setTextSize(1, 13.0f);
        frameLayout3.addView(textView52, nqh.d(-1, -2.0f, yv7.D1, 16.0f, 8.0f, 16.0f, 8.0f));
        sn6 sn6Var2 = new sn6(this, context);
        this.w = sn6Var2;
        cke.G(sn6Var2, i32, null);
        sn6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        sn6Var2.setPadding(nm.M(14.0f), nm.M(8.0f), nm.M(14.0f), nm.M(16.0f));
        sn6Var2.setTextSize(1, 15.0f);
        sn6Var2.setGravity(19);
        final byte b52 = 2;
        sn6Var2.setOnClickListener(new View.OnClickListener(this) { // from class: pm6
            public final /* synthetic */ qm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322;
                int i4;
                e6d e6dVar;
                byte b522 = b52;
                CharSequence charSequence = null;
                final byte b6 = 0;
                final qm6 qm6Var = this.b;
                final byte b7 = 1;
                switch (b522) {
                    case 0:
                        l7 l7Var22 = qm6Var.c;
                        try {
                            charSequence = ((ClipboardManager) qm6Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(qm6Var.getContext());
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        if (charSequence != null) {
                            Editable text = l7Var22.getText();
                            qm6Var.H = true;
                            if (text != null) {
                                int max = Math.max(0, l7Var22.getSelectionStart());
                                text.replace(max, Math.max(max, l7Var22.getSelectionEnd()), charSequence);
                            }
                        }
                        qm6Var.q(true);
                        break;
                    case 1:
                        qm6Var.c(true);
                        break;
                    default:
                        po6 po6Var2 = qm6Var.e0;
                        sn6 sn6Var22 = qm6Var.w;
                        if (qm6Var.T <= 0 || qm6Var.R == null) {
                            Bundle bundle = qm6Var.W;
                            if (bundle != null && (e6dVar = qm6Var.a0) != null) {
                                po6Var2.F1(bundle, e6dVar, true);
                                break;
                            } else {
                                int i5 = qm6Var.I;
                                if (i5 != 4 && i5 != 2 && i5 != 11 && i5 != 15) {
                                    if (i5 == 3) {
                                        nm.D3(false);
                                        if (!qm6Var.V && !qm6Var.Q && !po6Var2.x0) {
                                            qm6Var.Q = true;
                                            sn6Var22.invalidate();
                                            cke.X(sn6Var22, aje.C6, null);
                                            final Bundle bundle2 = new Bundle();
                                            bundle2.putString("phone", qm6Var.N);
                                            bundle2.putString("ephone", qm6Var.M);
                                            bundle2.putString("phoneFormated", qm6Var.K);
                                            qm6Var.V = true;
                                            wod wodVar = new wod();
                                            wodVar.phone_number = qm6Var.K;
                                            wodVar.phone_code_hash = qm6Var.L;
                                            i4 = ((e) po6Var2).currentAccount;
                                            po6Var2.R1(ConnectionsManager.getInstance(i4).sendRequest(wodVar, new RequestDelegate() { // from class: mm6
                                                @Override // org.telegram.tgnet.RequestDelegate
                                                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                                    byte b8 = b7;
                                                    Bundle bundle32 = bundle2;
                                                    qm6 qm6Var2 = qm6Var;
                                                    switch (b8) {
                                                        case 0:
                                                            nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                            break;
                                                        default:
                                                            nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
                                                            break;
                                                    }
                                                }
                                            }, 10), true);
                                            break;
                                        }
                                    }
                                } else {
                                    qm6Var.Q = true;
                                    sn6Var22.invalidate();
                                    cke.X(sn6Var22, aje.C6, null);
                                    sn6Var22.setTextSize(1, 15.0f);
                                    int i6 = qm6Var.I;
                                    if (i6 == 4 || i6 == 11) {
                                        sn6Var22.setText(ki6.M0(2131752540, null));
                                    } else {
                                        sn6Var22.setText(ki6.M0(2131745133, null));
                                    }
                                    final Bundle bundle3 = new Bundle();
                                    bundle3.putString("phone", qm6Var.N);
                                    bundle3.putString("ephone", qm6Var.M);
                                    bundle3.putString("phoneFormated", qm6Var.K);
                                    bundle3.putInt("prevType", qm6Var.a);
                                    wod wodVar2 = new wod();
                                    wodVar2.phone_number = qm6Var.K;
                                    wodVar2.phone_code_hash = qm6Var.L;
                                    i322 = ((e) po6Var2).currentAccount;
                                    ConnectionsManager.getInstance(i322).sendRequest(wodVar2, new RequestDelegate() { // from class: mm6
                                        @Override // org.telegram.tgnet.RequestDelegate
                                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                            byte b8 = b6;
                                            Bundle bundle32 = bundle3;
                                            qm6 qm6Var2 = qm6Var;
                                            switch (b8) {
                                                case 0:
                                                    nm.h3(new om6(qm6Var2, tLObject, bundle32, tL_error));
                                                    break;
                                                default:
                                                    nm.h3(new om6(qm6Var2, tL_error, bundle32, tLObject));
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
        frameLayout22.addView(sn6Var2, nqh.d(-1, 56.0f, 80, 6.0f, 0.0f, 60.0f, 28.0f));
        addView(frameLayout22, nqh.r(-1, -1, 80));
        wa7.b(sn6Var2);
    }

    public static String t(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) <= ' ') {
            i++;
        }
        return (i > 0 || length < str.length()) ? str.substring(i, length) : str;
    }

    @Override // fva
    public final boolean b() {
        return true;
    }

    @Override // fva
    public final boolean c(boolean z) {
        po6 po6Var = this.e0;
        po6Var.O1(true, true);
        int i = this.J;
        if (i != 0) {
            po6Var.a2(i, true, null, true);
            return false;
        }
        this.P = null;
        this.V = false;
        return true;
    }

    @Override // fva
    public final void e() {
        this.V = false;
    }

    @Override // fva
    public final void g() {
        nm.r(this.b0);
    }

    @Override // fva
    public String getHeaderName() {
        return ki6.M0(2131747900, "NewPassword");
    }

    @Override // fva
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
        apd apdVar = new apd();
        apdVar.phone_number = this.K;
        apdVar.phone_code = obj;
        apdVar.phone_code_hash = this.L;
        po6 po6Var = this.e0;
        po6Var.R1(po6Var.getConnectionsManager().sendRequest(apdVar, new km6(this, apdVar, b), 10), true);
        po6Var.b2(true, true);
    }

    @Override // fva
    public final void i() {
        q(true);
    }

    @Override // fva
    public final void j() {
        nm.i3(new nm6(this, (byte) 3), po6.G0);
    }

    @Override // fva
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_word" + ((int) this.a));
        this.P = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // fva
    public final void l(Bundle bundle) {
        if (this.P != null) {
            bundle.putBundle("recoveryview_word" + ((int) this.a), this.P);
        }
    }

    @Override // fva
    public final void m(Bundle bundle, boolean z) {
        sn6 sn6Var = this.w;
        if (bundle == null) {
            if (this.W == null || this.a0 == null) {
                return;
            }
            cke.X(sn6Var, aje.C6, null);
            int i = this.I;
            sn6Var.setText(nm.J2(ki6.M0(i == 17 ? 2131745611 : i == 16 ? 2131745609 : i == 3 ? 2131745608 : 2131745610, null), true, nm.M(1.0f), nm.M(1.0f)));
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
        ql6 ql6Var = this.d;
        if (i2 == 17) {
            ql6Var.setVisibility(0);
            ql6Var.setText(nm.J2(ki6.M0(2131753708, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i2 == 16) {
            ql6Var.setVisibility(0);
            ql6Var.setText(nm.J2(ki6.M0(2131753707, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 3 || i2 == 15) {
            ql6Var.setVisibility(0);
            ql6Var.setText(nm.J2(ki6.M0(2131753709, null), true, nm.M(-1.0f), nm.M(1.0f)));
        } else {
            ql6Var.setVisibility(8);
        }
        this.W = null;
        this.a0 = null;
        this.V = false;
        this.Q = false;
        po6 po6Var = this.e0;
        po6Var.x0 = false;
        sn6Var.invalidate();
        boolean z2 = this.a != 16;
        String str = "+" + sf8.g().f(sf8.i(this.N, false));
        String str2 = this.O;
        TextView textView = this.r;
        if (str2 == null) {
            g59.q(null, null, !z2 ? 2131745513 : 2131745521, new Object[]{str}, textView);
        } else {
            g59.q(null, null, !z2 ? 2131745517 : 2131745525, new Object[]{str, str2}, textView);
        }
        po6Var.d2(l7Var);
        l7Var.requestFocus();
        sa9 sa9Var = this.h;
        if (sa9Var.getAnimatedDrawable() != null) {
            sa9Var.getAnimatedDrawable().J(0, false, false);
        }
        nm.i3(new xy5(sa9Var, (byte) 20), 500L);
        q(false);
        n(false);
        this.U = System.currentTimeMillis();
        int i3 = aje.s6;
        cke.X(sn6Var, i3, null);
        int i4 = this.I;
        if (i4 != 2 && i4 != 4 && i4 != 3) {
            sn6Var.setVisibility(8);
            return;
        }
        if (this.R != null) {
            return;
        }
        cke.X(sn6Var, i3, null);
        sn6Var.setTag(R.id.color_key_tag, Integer.valueOf(i3));
        Timer timer = new Timer();
        this.R = timer;
        timer.schedule(new r04(this, (byte) 1), 0L, 1000L);
    }

    public final void n(boolean z) {
        this.y = z;
        float f = 0.0f;
        float f2 = z ? 1.0f : 0.0f;
        this.b.a(f2);
        float f3 = (f2 * 0.1f) + 0.9f;
        ViewPropertyAnimator translationY = this.e.animate().scaleX(f3).scaleY(f3).alpha(f2).translationY((1.0f - f2) * nm.M(-5.0f));
        h63 h63Var = h63.h;
        vs8.u(translationY, h63Var, 290L);
        if (this.x && !this.y) {
            f = 1.0f;
        }
        float f4 = (0.1f * f) + 0.9f;
        this.f.animate().scaleX(f4).scaleY(f4).alpha(f).translationY((1.0f - f) * nm.M(this.y ? 5.0f : -5.0f)).setInterpolator(h63Var).setDuration(290L).start();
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
        nm6 nm6Var = this.b0;
        nm.r(nm6Var);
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
                h63 h63Var = h63.h;
                scaleY.setInterpolator(h63Var).setDuration(300L).start();
                ViewPropertyAnimator scaleX = textView2.animate().scaleX((!this.x || this.y) ? 0.9f : 1.0f);
                if (this.x && !this.y) {
                    f = 1.0f;
                }
                ViewPropertyAnimator alpha = scaleX.scaleY(f).alpha((!this.x || this.y) ? 0.0f : 1.0f);
                if (!this.x || this.y) {
                    f2 = nm.M(this.y ? 5.0f : -5.0f);
                }
                alpha.translationY(f2).setInterpolator(h63Var).setDuration(300L).start();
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
        nm.i3(nm6Var, 5000L);
    }

    public final void r() {
        sn6 sn6Var = this.w;
        int i = aje.s6;
        cke.X(sn6Var, i, null);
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
            tg4.g(e, true);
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
            textView.setText(ki6.M0(!z2 ? 2131745518 : 2131745526, null));
        } else if (TextUtils.isEmpty(l7Var.getText())) {
            textView.setText("");
        } else {
            textView.setText(ki6.M0(!z2 ? 2131745516 : 2131745524, null));
        }
        if (!this.y && !this.H) {
            nm.F3(this.d0, l7Var, null);
            nm.F3(this.d0, textView, null);
        }
        nm6 nm6Var = this.c0;
        nm.r(nm6Var);
        n(true);
        nm.i3(nm6Var, 10000L);
        this.d0 = -this.d0;
    }

    @Override // fva
    public final void updateColors() {
        int i = aje.A6;
        po6 po6Var = this.e0;
        this.n.setTextColor(po6Var.getThemedColor(i));
        this.r.setTextColor(po6Var.getThemedColor(aje.x6));
        int themedColor = po6Var.getThemedColor(i);
        l7 l7Var = this.c;
        l7Var.setTextColor(themedColor);
        l7Var.setCursorColor(po6Var.getThemedColor(aje.f6));
        l7Var.setHintTextColor(po6Var.getThemedColor(aje.B6));
        this.b.f();
    }
}
