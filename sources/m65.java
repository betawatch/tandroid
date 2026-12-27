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
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m65 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public e4f G;
    public j61 H;
    public ma5 I;
    public final d65 J;
    public final int a;
    public final vt9 b;
    public final wi0 c;
    public final bqd d;
    public final int e;
    public final ts9 f;
    public final FrameLayout g;
    public final i65 h;
    public final w65 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final e4f r;
    public final e4f s;
    public final e4f t;
    public final e4f u;
    public final e4f v;
    public final k65 w;
    public final iu4 x;
    public String z;
    public String y = "";
    public boolean E = true;

    public m65(vt9 vt9Var, wi0 wi0Var, bqd bqdVar, ts9 ts9Var) {
        final byte b = 5;
        this.J = new d65(this, b);
        yo4 yo4Var = new yo4((Object) this, (byte) 4);
        this.b = vt9Var;
        this.c = wi0Var;
        this.d = bqdVar;
        int currentAccount = vt9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = ts9Var;
        Activity parentActivity = vt9Var.getParentActivity();
        jo0 m = d0g.m(bqdVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = an.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(an.M(58.0f));
        eo0 c = wi0Var.d.c(frameLayout, d0g.m(bqdVar), false);
        c.s(an.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
        this.k = b(parentActivity, R.drawable.star_small_inner);
        this.l = b(parentActivity, R.drawable.mini_gram_14_color);
        linearLayout.addView(this.k, hyg.r(-2, -2, 5));
        linearLayout.addView(this.l, hyg.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, hyg.c(-1.0f, -2));
        y4h.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                String str = null;
                byte b3 = 4;
                byte b4 = 3;
                boolean z = false;
                final byte b5 = 1;
                byte b6 = 2;
                m65 m65Var = this.b;
                switch (b2) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b4) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b7 = b4;
                                byte b8 = b6;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b4 = b7;
                                b6 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b4;
                            final byte b10 = b6;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b3);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b5;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout2 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout2);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b4), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout2, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor.setText("");
                            break;
                        }
                }
            }
        });
        this.g = frameLayout;
        i65 i65Var = new i65(this, parentActivity, ceil);
        go0 go0Var = wi0Var.c;
        eo0 c2 = go0Var.c(i65Var, d0g.m(bqdVar), false);
        c2.s(an.M(18.0f));
        c2.r(ceil);
        i65Var.setBackground(c2);
        i65Var.setOrientation(1);
        i65Var.setPadding(an.M(7.0f) + ceil, an.M(4.0f) + ceil, ceil, an.M(7.0f) + ceil);
        i65Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(R.drawable.outline_search_1_24);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, hyg.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(oo6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(an.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 26));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new h65(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, hyg.d(-1, -1.0f, q28.D1, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(an.o());
        this.n.setGravity(17);
        this.n.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.n.setText(oo6.M0(2131752024, null));
        this.n.setVisibility(8);
        y4h.a(this.n);
        final byte b2 = 6;
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                String str = null;
                byte b3 = 4;
                byte b4 = 3;
                boolean z = false;
                final byte b5 = 1;
                byte b6 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b4) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b7 = b4;
                                byte b8 = b6;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b4 = b7;
                                b6 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b4;
                            final byte b10 = b6;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b3);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b5;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b4), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.n, hyg.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = an.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(an.M(18.66f), 0, an.M(6.0f), 0);
        this.o.setContentDescription(oo6.M0(2131752022, null));
        this.o.setVisibility(8);
        final byte b3 = 7;
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                String str = null;
                byte b32 = 4;
                byte b4 = 3;
                boolean z = false;
                final byte b5 = 1;
                byte b6 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b4) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b7 = b4;
                                byte b8 = b6;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b4 = b7;
                                b6 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b4;
                            final byte b10 = b6;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b32);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b5;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b4), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.o, hyg.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        i65Var.addView(frameLayout2, hyg.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        final byte b4 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m2 = jl4.m(parentActivity, 0);
        this.r = e(parentActivity, R.drawable.mini_gift_sorting_date, oo6.M0(2131745703, null), false);
        this.s = e(parentActivity, 0, oo6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, oo6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, oo6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, oo6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b4;
                String str = null;
                byte b32 = 4;
                byte b42 = 3;
                boolean z = false;
                final byte b5 = 1;
                byte b6 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b42) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b7 = b42;
                                byte b8 = b6;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b42 = b7;
                                b6 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b42;
                            final byte b10 = b6;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b32);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b5;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b42), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b5 = 1;
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b5;
                String str = null;
                byte b32 = 4;
                byte b42 = 3;
                boolean z = false;
                final byte b52 = 1;
                byte b6 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b42) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b7 = b42;
                                byte b8 = b6;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b42 = b7;
                                b6 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b42;
                            final byte b10 = b6;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b32);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b52;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b42), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b6 = 2;
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b6;
                String str = null;
                byte b32 = 4;
                byte b42 = 3;
                boolean z = false;
                final byte b52 = 1;
                byte b62 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b42) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b7 = b42;
                                byte b8 = b62;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b42 = b7;
                                b62 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b42;
                            final byte b10 = b62;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b32);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b52;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b62), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b42), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b7 = 3;
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b7;
                String str = null;
                byte b32 = 4;
                byte b42 = 3;
                boolean z = false;
                final byte b52 = 1;
                byte b62 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b42) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b72 = b42;
                                byte b8 = b62;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b42 = b72;
                                b62 = b8;
                                str = null;
                                z = false;
                            }
                            byte b9 = b42;
                            final byte b10 = b62;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b32);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b52;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b62), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b42), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b8 = 4;
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) { // from class: e65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b8;
                String str = null;
                byte b32 = 4;
                byte b42 = 3;
                boolean z = false;
                final byte b52 = 1;
                byte b62 = 2;
                m65 m65Var = this.b;
                switch (b22) {
                    case 0:
                        vt9 vt9Var2 = m65Var.b;
                        x3b simpleMenuOverlay = vt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) m65Var.r.b).isAttachedToWindow()) {
                            w66 K = w66.K(vt9Var2, (LinearLayout) m65Var.r.b);
                            final vt9 vt9Var3 = m65Var.f.a;
                            kt9 kt9Var = vt9Var3.d;
                            jt9 jt9Var = kt9Var.r;
                            jt9 jt9Var2 = jt9.b;
                            jt9[] jt9VarArr = {jt9.d, jt9Var2, jt9.e};
                            int i = 0;
                            while (i < b42) {
                                jt9 jt9Var3 = jt9VarArr[i];
                                byte b72 = b42;
                                byte b82 = b62;
                                K.h(new eg9(vt9Var3, jt9Var3, (byte) 21), oo6.M0(jt9Var3.a, str), (jt9Var == jt9Var3 || (jt9Var3 == jt9Var2 && jt9Var == jt9.c)) ? true : z);
                                i++;
                                b42 = b72;
                                b62 = b82;
                                str = null;
                                z = false;
                            }
                            byte b9 = b42;
                            final byte b10 = b62;
                            if ((kt9Var.f() ? 1 : 0) + (kt9Var.g() ? 1 : 0) + (kt9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dg9 dg9Var = new dg9(vt9Var3, K, c8VarArr, b32);
                                if (kt9Var.h()) {
                                    final byte b11 = 0;
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749301, null), kt9Var.u);
                                    c8VarArr[b10] = K.B();
                                }
                                if (kt9Var.g()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b52;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749303, null), kt9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (kt9Var.f()) {
                                    K.h(new Runnable() { // from class: qs9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b10;
                                            dg9 dg9Var2 = dg9Var;
                                            vt9 vt9Var4 = vt9Var3;
                                            switch (b12) {
                                                case 0:
                                                    kt9 kt9Var2 = vt9Var4.d;
                                                    kt9Var2.u(kt9Var2.t, !kt9Var2.u, kt9Var2.v);
                                                    dg9Var2.run();
                                                    break;
                                                case 1:
                                                    kt9 kt9Var3 = vt9Var4.d;
                                                    kt9Var3.u(!kt9Var3.t, kt9Var3.u, kt9Var3.v);
                                                    dg9Var2.run();
                                                    break;
                                                default:
                                                    kt9 kt9Var4 = vt9Var4.d;
                                                    kt9Var4.u(kt9Var4.t, kt9Var4.u, !kt9Var4.v);
                                                    dg9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, oo6.M0(2131749300, null), kt9Var.v);
                                    c8VarArr[b9] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                j61 j61Var = m65Var.H;
                                if (j61Var == null) {
                                    j61Var = new j61(m65Var, (LinearLayout) m65Var.r.b, simpleMenuOverlay);
                                    m65Var.H = j61Var;
                                }
                                K.p = new sz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(j61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        m65Var.c(m65Var.s, 1);
                        break;
                    case 2:
                        m65Var.c(m65Var.t, 2);
                        break;
                    case 3:
                        m65Var.c(m65Var.u, 3);
                        break;
                    case 4:
                        m65Var.c(m65Var.v, 4);
                        break;
                    case 5:
                        bqd bqdVar2 = m65Var.d;
                        FrameLayout frameLayout22 = m65Var.g;
                        vt9 vt9Var4 = m65Var.b;
                        if (!m65Var.m.hasFocus()) {
                            w66 K2 = w66.K(vt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, oo6.M0(2131749606, null), new d65(m65Var, b62), false);
                            K2.b(R.drawable.outline_gram_24, oo6.M0(2131749607, null), new d65(m65Var, b42), false);
                            ma5 ma5Var = m65Var.I;
                            if (ma5Var == null) {
                                ma5Var = new ma5(m65Var.c, new l65(d0g.m(bqdVar2)), bqdVar2, an.M(6.0f));
                                m65Var.I = ma5Var;
                            }
                            if (!ma5Var.e(frameLayout22, m65Var.j, vt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        m65Var.j();
                        m65Var.g();
                        an.x1(m65Var.m);
                        m65Var.f.a.j0();
                        break;
                    default:
                        int length = m65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = m65Var.m;
                        if (length <= 0) {
                            an.x1(editTextBoldCursor2);
                            m65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        m2.addView((LinearLayout) this.r.b, hyg.o(-2, 28));
        m2.addView((LinearLayout) this.s.b, hyg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        k65 k65Var = new k65(parentActivity, (LinearLayout) this.t.b);
        this.w = k65Var;
        m2.addView(k65Var, hyg.o(-2, 28));
        m2.addView((LinearLayout) this.u.b, hyg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m2.addView((LinearLayout) this.v.b, hyg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, hyg.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(an.M(32.0f));
        i65Var.addView(frameLayout3, hyg.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = i65Var;
        this.x = new iu4(currentAccount);
        w65 w65Var = new w65(parentActivity, bqdVar, yo4Var, go0Var, ceil);
        this.i = w65Var;
        w65Var.setVisibility(8);
        Objects.requireNonNull(ts9Var);
        w65Var.x = new ap4(ts9Var, (byte) 23);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = dd9.k(context, 1, 11.0f);
        k.setTypeface(an.o());
        k.setIncludeFontPadding(false);
        k.setSingleLine();
        k.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, an.M(13.0f), an.M(13.0f));
        k.setCompoundDrawables(mutate, null, null, null);
        k.setCompoundDrawablePadding(an.M(2.0f));
        return k;
    }

    public static String d(String str, int i, String str2, String str3) {
        return i <= 0 ? str : (i != 1 || str2 == null) ? oo6.G(i, str3, new Object[0]) : str2;
    }

    public static e4f e(Context context, int i, String str, boolean z) {
        e4f e4fVar = new e4f((byte) 6, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(i != 0 ? 9.0f : 11.0f), 0, an.M(z ? 5.0f : 10.0f), 0);
        if (i != 0) {
            ImageView l = jl4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, hyg.t(16, 16, 16, 0, 0, 6, 0));
            e4fVar.c = l;
        }
        u65 u65Var = new u65(context);
        e4fVar.d = u65Var;
        u65Var.setTextSize(1, 14.0f);
        u65Var.setTypeface(an.o());
        u65Var.setText(str);
        linearLayout.addView(u65Var, hyg.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            j65 j65Var = new j65();
            e4fVar.e = j65Var;
            imageView.setImageDrawable(j65Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, hyg.t(18, 18, 16, 0, 0, 0, 0));
        }
        e4fVar.b = linearLayout;
        y4h.b(linearLayout, 0.03f, 1.2f);
        return e4fVar;
    }

    public final void a() {
        int i = fqd.A6;
        bqd bqdVar = this.d;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.s6, bqdVar);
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
            editTextBoldCursor.setCursorColor(fqd.u0(fqd.xi, bqdVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{fqd.Z(an.M(12.0f), fqd.q1(0.06f, u0)), fqd.W(fqd.q1(0.1f, u0), an.M(12.0f), an.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) fqd.d0(fqd.q1(0.1f, u0), 1, -1), an.M(18.66f), 0, an.M(6.0f), 0));
            imageView2.invalidate();
        }
        e4f[] e4fVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            e4f e4fVar = e4fVarArr[i2];
            if (e4fVar != null) {
                ((LinearLayout) e4fVar.b).setBackground(new LayerDrawable(new Drawable[]{fqd.Z(an.M(14.0f), fqd.q1(0.06f, u0)), fqd.W(fqd.q1(0.1f, u0), an.M(14.0f), an.M(14.0f))}));
                ImageView imageView3 = (ImageView) e4fVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((u65) e4fVar.d).setTextColor(u0);
                j65 j65Var = (j65) e4fVar.e;
                if (j65Var != null) {
                    Paint paint = j65Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        j65Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        w65 w65Var = this.i;
        if (w65Var != null) {
            v65 v65Var = w65Var.n;
            int i4 = fqd.A6;
            bqd bqdVar2 = w65Var.d;
            w65Var.e = fqd.u0(i4, bqdVar2);
            int u03 = fqd.u0(fqd.s6, bqdVar2);
            w65Var.f = u03;
            w65Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < v65Var.getChildCount(); i5++) {
                View childAt = v65Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(w65Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(w65Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(e4f e4fVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = e4fVar;
        vt9 vt9Var = this.f.a;
        if (i == 1) {
            vt9Var.x0();
        } else if (i == 2) {
            vt9Var.y0();
        } else if (i == 3) {
            vt9Var.w0(2);
        } else if (i == 4) {
            vt9Var.w0(3);
        }
        this.G = null;
    }

    public final void f() {
        an.r(this.J);
        String str = this.y;
        String trim = str == null ? "" : str.trim();
        vt9 vt9Var = this.f.a;
        vt9Var.O = null;
        vt9Var.Q = null;
        vt9Var.d.v(trim);
        vt9Var.H0();
    }

    public final void g() {
        View fragmentView = this.b.getFragmentView();
        if (fragmentView != null) {
            fragmentView.setFocusableInTouchMode(true);
            fragmentView.requestFocus();
        }
        this.m.clearFocus();
    }

    public final TL_stars.StarGift h(String str) {
        String str2;
        String trim = str.trim();
        int i = 0;
        ArrayList arrayList = tfb.v(this.e, false).H;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (starGift != null && starGift.availability_resale > 0 && (str2 = starGift.title) != null && str2.trim().equalsIgnoreCase(trim)) {
                return starGift;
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
            TL_stars.StarGift h = h(trim);
            iu4 iu4Var = this.x;
            if (h != null) {
                iu4Var.e(h.title);
                iu4Var.a(h.id);
                return;
            }
            iu4Var.getClass();
            String replace = trim.trim().replace('\n', ' ');
            if (replace.isEmpty()) {
                return;
            }
            ArrayList d = iu4Var.d();
            for (int size = d.size() - 1; size >= 0; size--) {
                if (((String) d.get(size)).equalsIgnoreCase(replace)) {
                    d.remove(size);
                }
            }
            d.add(0, replace);
            while (d.size() > 10) {
                jl4.v(1, d);
            }
            iu4Var.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
        }
    }

    public final void j() {
        d65 d65Var = this.J;
        an.r(d65Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor.getText().toString().equals(this.y)) {
            return;
        }
        editTextBoldCursor.setText(this.y);
        an.r(d65Var);
    }

    public final void k() {
        int i = this.e;
        tfb v = tfb.v(i, false);
        tfb v2 = tfb.v(i, true);
        this.k.setText(v.e ? oo6.E(v.m().amount, ',') : "…");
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
            textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(c93.h).withEndAction(new d65(this, (byte) 0)).start();
            return;
        }
        textView.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setScaleX(0.7f);
        this.n.setScaleY(0.7f);
        this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(c93.h).withEndAction(null).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    public final void m() {
        w65 w65Var;
        byte b;
        w65 w65Var2;
        HashMap hashMap;
        LinearLayout a;
        vg0 vg0Var;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        w65 w65Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            iu4 iu4Var = this.x;
            iu4Var.getClass();
            ArrayList arrayList2 = new ArrayList(iu4Var.b().entrySet());
            Collections.sort(arrayList2, new u43((byte) 23));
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
                    w65Var2 = w65Var3;
                    break;
                }
                Object obj3 = arrayList3.get(i3);
                i3++;
                long longValue = ((Long) obj3).longValue();
                ?? r15 = tfb.v(this.e, z).H;
                int size3 = r15.size();
                ?? r7 = z;
                while (true) {
                    if (r7 >= size3) {
                        w65Var2 = w65Var3;
                        starGift = null;
                        break;
                    }
                    Object obj4 = r15.get(r7);
                    int i4 = r7 + 1;
                    starGift = (TL_stars.StarGift) obj4;
                    w65Var2 = w65Var3;
                    if (starGift != null && starGift.id == longValue) {
                        break;
                    }
                    w65Var3 = w65Var2;
                    r7 = i4;
                }
                if (starGift != null) {
                    i2++;
                    if (i2 > 3) {
                        break;
                    }
                    if (fug.b(starGift.title, obj)) {
                        t65 t65Var = new t65();
                        t65Var.a = starGift.id;
                        t65Var.b = starGift.title;
                        t65Var.c = starGift.getDocument();
                        arrayList.add(t65Var);
                    }
                }
                w65Var3 = w65Var2;
                z = false;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList d = iu4Var.d();
            int size4 = d.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj5 = d.get(i5);
                i5++;
                String str = (String) obj5;
                if (h(str) == null && fug.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            w65Var = w65Var2;
            v65 v65Var = w65Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj6 = arrayList.get(i6);
                i6++;
                t65 t65Var2 = (t65) obj6;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + t65Var2.a;
                arrayList5.add(str2);
                hashMap2.put(str2, t65Var2);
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
            for (int i8 = 0; i8 < v65Var.getChildCount(); i8++) {
                hashMap3.put((String) v65Var.getChildAt(i8).getTag(), v65Var.getChildAt(i8));
            }
            Iterator it = hashMap3.entrySet().iterator();
            while (true) {
                byte b2 = 22;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashMap2.containsKey(entry.getKey())) {
                    View view = (View) entry.getValue();
                    ((HashMap) v65Var.c).remove(view);
                    if (!z2 || view.getWidth() <= 0) {
                        v65Var.removeView(view);
                    } else {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        v65Var.removeView(view);
                        v65Var.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(c93.i).withEndAction(new dn4(v65Var, view, b2)).start();
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i9);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj8 = hashMap2.get(str4);
                    if (obj8 instanceof t65) {
                        t65 t65Var3 = (t65) obj8;
                        a = w65Var.a();
                        a.setPadding(an.M(5.0f), 0, an.M(12.0f), 0);
                        vg0 vg0Var2 = new vg0(w65Var.getContext());
                        vg0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = t65Var3.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            vg0Var2.k(mz5.b(document), "20_20_firstframe", mz5.c(gk4.y(document.thumbs, an.M(20.0f), false, null, false), document), "20_20", aw3.f(document, fqd.U6, 0.3f, null), document);
                            vg0Var = vg0Var2;
                        } else {
                            hashMap = hashMap3;
                            vg0Var = vg0Var2;
                        }
                        a.addView(vg0Var, hyg.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(w65Var.c(t65Var3.b), hyg.r(-2, -2, 16));
                        a.setOnClickListener(new pk3(w65Var, t65Var3, (byte) 22));
                        a.setOnLongClickListener(new u0(w65Var, t65Var3, (byte) 3));
                        a.setContentDescription(t65Var3.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj8;
                        a = w65Var.a();
                        a.addView(w65Var.c(str5), hyg.r(-2, -2, 16));
                        a.setOnClickListener(new pk3(w65Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(w65Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    v65Var.addView(a, Math.min(i9, v65Var.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((c93) v65Var.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (v65Var.indexOfChild(view2) != i9) {
                        v65Var.removeView(view2);
                        v65Var.addView(view2, i9);
                    }
                }
                i9++;
                hashMap3 = hashMap;
            }
            v65Var.b = z2;
            w65Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            w65Var = w65Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        w65Var.animate().cancel();
        if (!hasFocus) {
            final byte b3 = b;
            w65Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(c93.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: f65
                public final /* synthetic */ m65 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b4 = b3;
                    m65 m65Var = this.b;
                    switch (b4) {
                        case 0:
                            m65Var.f.a.F0();
                            break;
                        default:
                            m65Var.f.a.F0();
                            break;
                    }
                }
            }).withEndAction(new d65(this, (byte) 4)).start();
            return;
        }
        this.f.a.F0();
        w65Var.setVisibility(0);
        w65Var.setAlpha(0.0f);
        w65Var.setPivotY(0.0f);
        w65Var.setPivotX(w65Var.getWidth() / 2.0f);
        w65Var.setScaleX(0.96f);
        w65Var.setScaleY(0.96f);
        final byte b4 = 0;
        w65Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(c93.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: f65
            public final /* synthetic */ m65 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b42 = b4;
                m65 m65Var = this.b;
                switch (b42) {
                    case 0:
                        m65Var.f.a.F0();
                        break;
                    default:
                        m65Var.f.a.F0();
                        break;
                }
            }
        }).withEndAction(null).start();
    }
}
