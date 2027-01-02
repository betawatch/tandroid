// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cy4 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public m7g G;
    public q41 H;
    public w15 I;
    public final tx4 J;
    public final int a;
    public final zd9 b;
    public final wh0 c;
    public final ave d;
    public final int e;
    public final i88 f;
    public final FrameLayout g;
    public final yx4 h;
    public final my4 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final m7g r;
    public final m7g s;
    public final m7g t;
    public final m7g u;
    public final m7g v;
    public final ay4 w;
    public final gm4 x;
    public String z;
    public String y = "";
    public boolean E = true;

    public cy4(zd9 zd9Var, wh0 wh0Var, ave aveVar, i88 i88Var) {
        final byte b = 5;
        this.J = new tx4(this, b);
        se3 se3Var = new se3((Object) this, (byte) 10);
        this.b = zd9Var;
        this.c = wh0Var;
        this.d = aveVar;
        int currentAccount = zd9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = i88Var;
        Activity parentActivity = zd9Var.getParentActivity();
        en0 m = n3h.m(aveVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = pm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(pm.M(58.0f));
        zm0 c = wh0Var.d.c(frameLayout, n3h.m(aveVar), false);
        c.s(pm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
        this.k = b(parentActivity, R.drawable.star_small_inner);
        this.l = b(parentActivity, R.drawable.mini_gram_14_color);
        linearLayout.addView(this.k, f2i.r(-2, -2, 5));
        linearLayout.addView(this.l, f2i.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, f2i.c(-1.0f, -2));
        bai.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                String str = null;
                byte b3 = 3;
                boolean z = false;
                final byte b4 = 1;
                byte b5 = 2;
                cy4 cy4Var = this.b;
                switch (b2) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b3) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b6 = b3;
                                byte b7 = b5;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b3 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b3;
                            final byte b9 = b5;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b4;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout2 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout2);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b3), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout2, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor.setText("");
                            break;
                        }
                }
            }
        });
        this.g = frameLayout;
        yx4 yx4Var = new yx4(this, parentActivity, ceil);
        bn0 bn0Var = wh0Var.c;
        zm0 c2 = bn0Var.c(yx4Var, n3h.m(aveVar), false);
        c2.s(pm.M(18.0f));
        c2.r(ceil);
        yx4Var.setBackground(c2);
        yx4Var.setOrientation(1);
        yx4Var.setPadding(pm.M(7.0f) + ceil, pm.M(4.0f) + ceil, ceil, pm.M(7.0f) + ceil);
        yx4Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(R.drawable.outline_search_1_24);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, f2i.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(md6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(pm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new jx4(this, (byte) 1));
        editTextBoldCursor.setOnEditorActionListener(new u6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new xx4(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, f2i.d(-1, -1.0f, jq7.D1, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(pm.o());
        this.n.setGravity(17);
        this.n.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.n.setText(md6.M0(2131752024, null));
        this.n.setVisibility(8);
        bai.a(this.n);
        final byte b2 = 6;
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                String str = null;
                byte b3 = 3;
                boolean z = false;
                final byte b4 = 1;
                byte b5 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b3) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b6 = b3;
                                byte b7 = b5;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b3 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b3;
                            final byte b9 = b5;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b4;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b3), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.n, f2i.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = pm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(pm.M(18.66f), 0, pm.M(6.0f), 0);
        this.o.setContentDescription(md6.M0(2131752022, null));
        this.o.setVisibility(8);
        final byte b3 = 7;
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                String str = null;
                byte b32 = 3;
                boolean z = false;
                final byte b4 = 1;
                byte b5 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b32) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b6 = b32;
                                byte b7 = b5;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b32 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b5;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b4;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b32), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.o, f2i.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        yx4Var.addView(frameLayout2, f2i.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        final byte b4 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout n = vd4.n(parentActivity, 0);
        this.r = e(parentActivity, R.drawable.mini_gift_sorting_date, md6.M0(2131745670, null), false);
        this.s = e(parentActivity, 0, md6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, md6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, md6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, md6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                String str = null;
                byte b32 = 3;
                boolean z = false;
                final byte b42 = 1;
                byte b5 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b32) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b6 = b32;
                                byte b7 = b5;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b32 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b5;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b32), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b5 = 1;
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b5;
                String str = null;
                byte b32 = 3;
                boolean z = false;
                final byte b42 = 1;
                byte b52 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b32) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b6 = b32;
                                byte b7 = b52;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b32 = b6;
                                b52 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b52;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b32), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b6 = 2;
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b6;
                String str = null;
                byte b32 = 3;
                boolean z = false;
                final byte b42 = 1;
                byte b52 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b32) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b62 = b32;
                                byte b7 = b52;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b32 = b62;
                                b52 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b52;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b32), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b7 = 3;
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b7;
                String str = null;
                byte b32 = 3;
                boolean z = false;
                final byte b42 = 1;
                byte b52 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b32) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b62 = b32;
                                byte b72 = b52;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b32 = b62;
                                b52 = b72;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b52;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b32), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b8 = 4;
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) { // from class: ux4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b8;
                String str = null;
                byte b32 = 3;
                boolean z = false;
                final byte b42 = 1;
                byte b52 = 2;
                cy4 cy4Var = this.b;
                switch (b22) {
                    case 0:
                        zd9 zd9Var2 = cy4Var.b;
                        bka simpleMenuOverlay = zd9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) cy4Var.r.b).isAttachedToWindow()) {
                            uv5 K = uv5.K(zd9Var2, (LinearLayout) cy4Var.r.b);
                            final zd9 zd9Var3 = (zd9) cy4Var.f.b;
                            pd9 pd9Var = zd9Var3.d;
                            od9 od9Var = pd9Var.s;
                            od9 od9Var2 = od9.b;
                            od9[] od9VarArr = {od9.d, od9Var2, od9.e};
                            int i = 0;
                            while (i < b32) {
                                od9 od9Var3 = od9VarArr[i];
                                byte b62 = b32;
                                byte b72 = b52;
                                K.h(new u09(zd9Var3, od9Var3, (byte) 26), md6.M0(od9Var3.a, str), (od9Var == od9Var3 || (od9Var3 == od9Var2 && od9Var == od9.c)) ? true : z);
                                i++;
                                b32 = b62;
                                b52 = b72;
                                str = null;
                                z = false;
                            }
                            byte b82 = b32;
                            final byte b9 = b52;
                            if ((pd9Var.f() ? 1 : 0) + (pd9Var.g() ? 1 : 0) + (pd9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final qv8 qv8Var = new qv8(zd9Var3, K, c8VarArr, (byte) 7);
                                if (pd9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749301, null), pd9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                                if (pd9Var.g()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749303, null), pd9Var.u);
                                    c8VarArr[1] = K.B();
                                }
                                if (pd9Var.f()) {
                                    K.h(new Runnable() { // from class: yc9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            qv8 qv8Var2 = qv8Var;
                                            zd9 zd9Var4 = zd9Var3;
                                            switch (b11) {
                                                case 0:
                                                    pd9 pd9Var2 = zd9Var4.d;
                                                    pd9Var2.v(pd9Var2.u, !pd9Var2.v, pd9Var2.w);
                                                    qv8Var2.run();
                                                    break;
                                                case 1:
                                                    pd9 pd9Var3 = zd9Var4.d;
                                                    pd9Var3.v(!pd9Var3.u, pd9Var3.v, pd9Var3.w);
                                                    qv8Var2.run();
                                                    break;
                                                default:
                                                    pd9 pd9Var4 = zd9Var4.d;
                                                    pd9Var4.v(pd9Var4.u, pd9Var4.v, !pd9Var4.w);
                                                    qv8Var2.run();
                                                    break;
                                            }
                                        }
                                    }, md6.M0(2131749300, null), pd9Var.w);
                                    c8VarArr[b82] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q41 q41Var = cy4Var.H;
                                if (q41Var == null) {
                                    q41Var = new q41(cy4Var, (LinearLayout) cy4Var.r.b, simpleMenuOverlay);
                                    cy4Var.H = q41Var;
                                }
                                K.p = new cy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(q41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        cy4Var.c(cy4Var.s, 1);
                        break;
                    case 2:
                        cy4Var.c(cy4Var.t, 2);
                        break;
                    case 3:
                        cy4Var.c(cy4Var.u, 3);
                        break;
                    case 4:
                        cy4Var.c(cy4Var.v, 4);
                        break;
                    case 5:
                        ave aveVar2 = cy4Var.d;
                        FrameLayout frameLayout22 = cy4Var.g;
                        zd9 zd9Var4 = cy4Var.b;
                        if (!cy4Var.m.hasFocus()) {
                            uv5 K2 = uv5.K(zd9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, md6.M0(2131749606, null), new tx4(cy4Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, md6.M0(2131749607, null), new tx4(cy4Var, b32), false);
                            w15 w15Var = cy4Var.I;
                            if (w15Var == null) {
                                w15Var = new w15(cy4Var.c, new by4(n3h.m(aveVar2)), aveVar2, pm.M(6.0f));
                                cy4Var.I = w15Var;
                            }
                            if (!w15Var.e(frameLayout22, cy4Var.j, zd9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        cy4Var.j();
                        cy4Var.g();
                        pm.x1(cy4Var.m);
                        ((zd9) cy4Var.f.b).g0();
                        break;
                    default:
                        int length = cy4Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = cy4Var.m;
                        if (length <= 0) {
                            pm.x1(editTextBoldCursor2);
                            cy4Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        n.addView((LinearLayout) this.r.b, f2i.o(-2, 28));
        n.addView((LinearLayout) this.s.b, f2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        ay4 ay4Var = new ay4(parentActivity, (LinearLayout) this.t.b);
        this.w = ay4Var;
        n.addView(ay4Var, f2i.o(-2, 28));
        n.addView((LinearLayout) this.u.b, f2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        n.addView((LinearLayout) this.v.b, f2i.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(n, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, f2i.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(pm.M(32.0f));
        yx4Var.addView(frameLayout3, f2i.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = yx4Var;
        this.x = new gm4(currentAccount);
        my4 my4Var = new my4(parentActivity, aveVar, se3Var, bn0Var, ceil);
        this.i = my4Var;
        my4Var.setVisibility(8);
        Objects.requireNonNull(i88Var);
        my4Var.x = new sh4(i88Var, (byte) 21);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = s98.k(context, 1, 11.0f);
        k.setTypeface(pm.o());
        k.setIncludeFontPadding(false);
        k.setSingleLine();
        k.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, pm.M(13.0f), pm.M(13.0f));
        k.setCompoundDrawables(mutate, null, null, null);
        k.setCompoundDrawablePadding(pm.M(2.0f));
        return k;
    }

    public static String d(String str, int i, String str2, String str3) {
        return i <= 0 ? str : (i != 1 || str2 == null) ? md6.G(i, str3, new Object[0]) : str2;
    }

    public static m7g e(Context context, int i, String str, boolean z) {
        m7g m7gVar = new m7g((byte) 7, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(pm.M(i != 0 ? 9.0f : 11.0f), 0, pm.M(z ? 5.0f : 10.0f), 0);
        if (i != 0) {
            ImageView m = vd4.m(context, i);
            m.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(m, f2i.t(16, 16, 16, 0, 0, 6, 0));
            m7gVar.c = m;
        }
        ky4 ky4Var = new ky4(context);
        m7gVar.d = ky4Var;
        ky4Var.setTextSize(1, 14.0f);
        ky4Var.setTypeface(pm.o());
        ky4Var.setText(str);
        linearLayout.addView(ky4Var, f2i.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            zx4 zx4Var = new zx4();
            m7gVar.e = zx4Var;
            imageView.setImageDrawable(zx4Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, f2i.t(18, 18, 16, 0, 0, 0, 0));
        }
        m7gVar.b = linearLayout;
        bai.b(linearLayout, 0.03f, 1.2f);
        return m7gVar;
    }

    public final void a() {
        int i = eve.A6;
        ave aveVar = this.d;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.s6, aveVar);
        TextView textView = this.k;
        if (textView != null) {
            textView.setTextColor(u0);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setTextColor(u0);
        }
        ImageView imageView = this.p;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
        }
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.setTextColor(u0);
            editTextBoldCursor.setHintTextColor(u02);
            editTextBoldCursor.setCursorColor(eve.u0(eve.xi, aveVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{eve.Z(pm.M(12.0f), eve.q1(0.06f, u0)), eve.W(eve.q1(0.1f, u0), pm.M(12.0f), pm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) eve.d0(eve.q1(0.1f, u0), 1, -1), pm.M(18.66f), 0, pm.M(6.0f), 0));
            imageView2.invalidate();
        }
        m7g[] m7gVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            m7g m7gVar = m7gVarArr[i2];
            if (m7gVar != null) {
                ((LinearLayout) m7gVar.b).setBackground(new LayerDrawable(new Drawable[]{eve.Z(pm.M(14.0f), eve.q1(0.06f, u0)), eve.W(eve.q1(0.1f, u0), pm.M(14.0f), pm.M(14.0f))}));
                ImageView imageView3 = (ImageView) m7gVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((ky4) m7gVar.d).setTextColor(u0);
                zx4 zx4Var = (zx4) m7gVar.e;
                if (zx4Var != null) {
                    Paint paint = zx4Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        zx4Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        my4 my4Var = this.i;
        if (my4Var != null) {
            ly4 ly4Var = my4Var.n;
            int i4 = eve.A6;
            ave aveVar2 = my4Var.d;
            my4Var.e = eve.u0(i4, aveVar2);
            int u03 = eve.u0(eve.s6, aveVar2);
            my4Var.f = u03;
            my4Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < ly4Var.getChildCount(); i5++) {
                View childAt = ly4Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(my4Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(my4Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(m7g m7gVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = m7gVar;
        zd9 zd9Var = (zd9) this.f.b;
        if (i == 1) {
            zd9Var.w0();
        } else if (i == 2) {
            zd9Var.x0();
        } else if (i == 3) {
            zd9Var.v0(2);
        } else if (i == 4) {
            zd9Var.v0(3);
        }
        this.G = null;
    }

    public final void f() {
        pm.r(this.J);
        String str = this.y;
        String trim = str == null ? "" : str.trim();
        zd9 zd9Var = (zd9) this.f.b;
        zd9Var.O = null;
        zd9Var.d.w(trim);
        zd9Var.E0();
    }

    public final void g() {
        View fragmentView = this.b.getFragmentView();
        if (fragmentView != null) {
            fragmentView.setFocusableInTouchMode(true);
            fragmentView.requestFocus();
        }
        this.m.clearFocus();
    }

    public final cwc h(String str) {
        String str2;
        String trim = str.trim();
        int i = 0;
        ArrayList arrayList = nva.v(this.e, false).H;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cwc cwcVar = (cwc) obj;
            if (cwcVar != null && cwcVar.availability_resale > 0 && (str2 = cwcVar.title) != null && str2.trim().equalsIgnoreCase(trim)) {
                return cwcVar;
            }
        }
        return null;
    }

    public final void i(String str) {
        if (str != null) {
            String trim = str.trim();
            if (trim.isEmpty() || trim.equalsIgnoreCase(this.z)) {
                return;
            }
            this.z = trim;
            cwc h = h(trim);
            gm4 gm4Var = this.x;
            if (h != null) {
                gm4Var.e(h.title);
                gm4Var.a(h.id);
                return;
            }
            gm4Var.getClass();
            String replace = trim.trim().replace('\n', ' ');
            if (replace.isEmpty()) {
                return;
            }
            ArrayList d = gm4Var.d();
            for (int size = d.size() - 1; size >= 0; size--) {
                if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                    d.remove(size);
                }
            }
            d.add(0, replace);
            while (d.size() > 10) {
                vd4.w(1, d);
            }
            gm4Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
        }
    }

    public final void j() {
        tx4 tx4Var = this.J;
        pm.r(tx4Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor.getText().toString().equals(this.y)) {
            return;
        }
        editTextBoldCursor.setText(this.y);
        pm.r(tx4Var);
    }

    public final void k() {
        int i = this.e;
        nva v = nva.v(i, false);
        nva v2 = nva.v(i, true);
        this.k.setText(v.e ? md6.E(v.m().amount, ',') : "…");
        boolean z = v2.e;
        TextView textView = this.l;
        if (z) {
            textView.setText(v2.p().o(2).d());
        } else {
            textView.setText("…");
        }
    }

    public final void l() {
        boolean z = !this.m.hasFocus() && (this.D || this.m.getText().toString().trim().length() > 0);
        if (this.C == z) {
            return;
        }
        this.C = z;
        this.n.animate().cancel();
        TextView textView = this.n;
        if (!z) {
            textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(q33.h).withEndAction(new tx4(this, (byte) 0)).start();
            return;
        }
        textView.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setScaleX(0.7f);
        this.n.setScaleY(0.7f);
        this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(q33.h).withEndAction(null).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    public final void m() {
        my4 my4Var;
        byte b;
        my4 my4Var2;
        HashMap hashMap;
        LinearLayout a;
        vf0 vf0Var;
        cwc cwcVar;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        my4 my4Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            gm4 gm4Var = this.x;
            gm4Var.getClass();
            ArrayList arrayList2 = new ArrayList(gm4Var.b().entrySet());
            Collections.sort(arrayList2, new mz2((byte) 24));
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            b = 1;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                arrayList3.add((Long) ((Map.Entry) obj2).getKey());
            }
            int size2 = arrayList3.size();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    my4Var2 = my4Var3;
                    break;
                }
                Object obj3 = arrayList3.get(i3);
                i3++;
                long longValue = ((Long) obj3).longValue();
                ?? r15 = nva.v(this.e, z).H;
                int size3 = r15.size();
                ?? r7 = z;
                while (true) {
                    if (r7 >= size3) {
                        my4Var2 = my4Var3;
                        cwcVar = null;
                        break;
                    }
                    Object obj4 = r15.get(r7);
                    int i4 = r7 + 1;
                    cwcVar = (cwc) obj4;
                    my4Var2 = my4Var3;
                    if (cwcVar != null && cwcVar.id == longValue) {
                        break;
                    }
                    my4Var3 = my4Var2;
                    r7 = i4;
                }
                if (cwcVar != null) {
                    i2++;
                    if (i2 > 3) {
                        break;
                    }
                    if (lyh.b(cwcVar.title, obj)) {
                        jy4 jy4Var = new jy4();
                        jy4Var.a = cwcVar.id;
                        jy4Var.b = cwcVar.title;
                        jy4Var.c = vci.b(cwcVar);
                        arrayList.add(jy4Var);
                    }
                }
                my4Var3 = my4Var2;
                z = false;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = gm4Var.d();
            int size4 = d.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj5 = d.get(i5);
                i5++;
                String str = (String) obj5;
                if (h(str) == null && lyh.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            my4Var = my4Var2;
            ly4 ly4Var = my4Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj6 = arrayList.get(i6);
                i6++;
                jy4 jy4Var2 = (jy4) obj6;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + jy4Var2.a;
                arrayList5.add(str2);
                hashMap2.put(str2, jy4Var2);
            }
            int size6 = arrayList4.size();
            int i7 = 0;
            while (i7 < size6) {
                Object obj7 = arrayList4.get(i7);
                i7++;
                String str3 = (String) obj7;
                if (arrayList5.size() >= 10) {
                    break;
                }
                StringBuilder sb = new StringBuilder("q");
                sb.append(str3 == null ? "" : str3.toLowerCase(Locale.ROOT));
                String sb2 = sb.toString();
                if (!hashMap2.containsKey(sb2)) {
                    arrayList5.add(sb2);
                    hashMap2.put(sb2, str3);
                }
            }
            HashMap hashMap3 = new HashMap();
            for (int i8 = 0; i8 < ly4Var.getChildCount(); i8++) {
                hashMap3.put((String) ly4Var.getChildAt(i8).getTag(), ly4Var.getChildAt(i8));
            }
            for (Map.Entry entry : hashMap3.entrySet()) {
                if (!hashMap2.containsKey(entry.getKey())) {
                    View view = (View) entry.getValue();
                    ((HashMap) ly4Var.c).remove(view);
                    if (!z2 || view.getWidth() <= 0) {
                        ly4Var.removeView(view);
                    } else {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        ly4Var.removeView(view);
                        ly4Var.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(q33.i).withEndAction(new of4(ly4Var, view, (byte) 22)).start();
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i9);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj8 = hashMap2.get(str4);
                    if (obj8 instanceof jy4) {
                        jy4 jy4Var3 = (jy4) obj8;
                        a = my4Var.a();
                        a.setPadding(pm.M(5.0f), 0, pm.M(12.0f), 0);
                        vf0 vf0Var2 = new vf0(my4Var.getContext());
                        vf0Var2.getImageReceiver().L(0);
                        dsb dsbVar = jy4Var3.c;
                        if (dsbVar != null) {
                            hashMap = hashMap3;
                            vf0Var2.k(vo5.b(dsbVar), "20_20_firstframe", vo5.c(sc4.y(dsbVar.thumbs, pm.M(20.0f), false, null, false), dsbVar), "20_20", iuh.e(dsbVar, eve.U6, 0.3f, null), dsbVar);
                            vf0Var = vf0Var2;
                        } else {
                            hashMap = hashMap3;
                            vf0Var = vf0Var2;
                        }
                        a.addView(vf0Var, f2i.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(my4Var.c(jy4Var3.b), f2i.r(-2, -2, 16));
                        a.setOnClickListener(new sf3(my4Var, jy4Var3, (byte) 21));
                        a.setOnLongClickListener(new u0(my4Var, jy4Var3, (byte) 3));
                        a.setContentDescription(jy4Var3.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj8;
                        a = my4Var.a();
                        a.addView(my4Var.c(str5), f2i.r(-2, -2, 16));
                        a.setOnClickListener(new sf3(my4Var, str5, (byte) 20));
                        a.setOnLongClickListener(new u0(my4Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    ly4Var.addView(a, Math.min(i9, ly4Var.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((q33) ly4Var.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (ly4Var.indexOfChild(view2) != i9) {
                        ly4Var.removeView(view2);
                        ly4Var.addView(view2, i9);
                    }
                }
                i9++;
                hashMap3 = hashMap;
            }
            ly4Var.b = z2;
            my4Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            my4Var = my4Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        my4Var.animate().cancel();
        if (!hasFocus) {
            final byte b2 = b;
            my4Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(q33.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vx4
                public final /* synthetic */ cy4 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b3 = b2;
                    cy4 cy4Var = this.b;
                    switch (b3) {
                        case 0:
                            ((zd9) cy4Var.f.b).C0();
                            break;
                        default:
                            ((zd9) cy4Var.f.b).C0();
                            break;
                    }
                }
            }).withEndAction(new tx4(this, (byte) 4)).start();
            return;
        }
        ((zd9) this.f.b).C0();
        my4Var.setVisibility(0);
        my4Var.setAlpha(0.0f);
        my4Var.setPivotY(0.0f);
        my4Var.setPivotX(my4Var.getWidth() / 2.0f);
        my4Var.setScaleX(0.96f);
        my4Var.setScaleY(0.96f);
        final byte b3 = 0;
        my4Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(q33.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vx4
            public final /* synthetic */ cy4 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b32 = b3;
                cy4 cy4Var = this.b;
                switch (b32) {
                    case 0:
                        ((zd9) cy4Var.f.b).C0();
                        break;
                    default:
                        ((zd9) cy4Var.f.b).C0();
                        break;
                }
            }
        }).withEndAction(null).start();
    }
}
