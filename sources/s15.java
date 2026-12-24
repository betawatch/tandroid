// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class s15 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public xcd G;
    public w41 H;
    public g55 I;
    public final j15 J;
    public final int a;
    public final ho9 b;
    public final oh0 c;
    public final k0c d;
    public final int e;
    public final fn9 f;
    public final FrameLayout g;
    public final o15 h;
    public final c25 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final xcd r;
    public final xcd s;
    public final xcd t;
    public final xcd u;
    public final xcd v;
    public final q15 w;
    public final pr4 x;
    public String z;
    public String y = "";
    public boolean E = true;

    public s15(ho9 ho9Var, oh0 oh0Var, k0c k0cVar, fn9 fn9Var) {
        final byte b = 5;
        this.J = new j15(this, b);
        en4 en4Var = new en4((Object) this, (byte) 3);
        this.b = ho9Var;
        this.c = oh0Var;
        this.d = k0cVar;
        int currentAccount = ho9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = fn9Var;
        Activity parentActivity = ho9Var.getParentActivity();
        vm0 m = v7e.m(k0cVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = bm.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(bm.M(58.0f));
        qm0 c = oh0Var.d.c(frameLayout, v7e.m(k0cVar), false);
        c.s(bm.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        this.k = b(parentActivity, R.drawable.star_small_inner);
        this.l = b(parentActivity, R.drawable.mini_gram_14_color);
        linearLayout.addView(this.k, n6f.r(-2, -2, 5));
        linearLayout.addView(this.l, n6f.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, n6f.c(-1.0f, -2));
        bdf.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b2) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b7 = b6;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b6 = b7;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b6;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b3);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b5;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout2 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout2);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b4), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout2, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor.setText("");
                            break;
                        }
                }
            }
        });
        this.g = frameLayout;
        o15 o15Var = new o15(this, parentActivity, ceil);
        sm0 sm0Var = oh0Var.c;
        qm0 c2 = sm0Var.c(o15Var, v7e.m(k0cVar), false);
        c2.s(bm.M(18.0f));
        c2.r(ceil);
        o15Var.setBackground(c2);
        o15Var.setOrientation(1);
        o15Var.setPadding(bm.M(7.0f) + ceil, bm.M(4.0f) + ceil, ceil, bm.M(7.0f) + ceil);
        o15Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(R.drawable.outline_search_1_24);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, n6f.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(wi6.M0(2131749638, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 25));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 12));
        editTextBoldCursor.setOnFocusChangeListener(new n15(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, n6f.d(-1, -1.0f, xw7.D1, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(bm.o());
        this.n.setGravity(17);
        this.n.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.n.setText(wi6.M0(2131752057, null));
        this.n.setVisibility(8);
        bdf.a(this.n);
        final byte b2 = 6;
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b7 = b6;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b6 = b7;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b6;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b3);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b5;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b4), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.n, n6f.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = bm.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(bm.M(18.66f), 0, bm.M(6.0f), 0);
        this.o.setContentDescription(wi6.M0(2131752055, null));
        this.o.setVisibility(8);
        final byte b3 = 7;
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b7 = b6;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b6 = b7;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b6;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b32);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b5;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b4), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.o, n6f.e(54, 40, 21));
        frameLayout2.setOnClickListener(new k(editTextBoldCursor, (byte) 1));
        o15Var.addView(frameLayout2, n6f.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        final byte b4 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout k = xu2.k(parentActivity, 0);
        this.r = e(parentActivity, R.drawable.mini_gift_sorting_date, wi6.M0(2131745731, null), false);
        this.s = e(parentActivity, 0, wi6.M0(2131749928, null), true);
        this.t = e(parentActivity, 0, wi6.M0(2131749924, null), true);
        this.u = e(parentActivity, 0, wi6.M0(2131749932, null), true);
        this.v = e(parentActivity, 0, wi6.M0(2131749920, null), true);
        ((LinearLayout) this.r.a).setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b7 = b6;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b6 = b7;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b6;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b32);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b5;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b42), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b5 = 1;
        ((LinearLayout) this.s.a).setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b7 = b6;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b6 = b7;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b6;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b32);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b52;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b6), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b42), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b6 = 2;
        ((LinearLayout) this.t.a).setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b7 = b62;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b62 = b7;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b62;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b32);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b52;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b62), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b42), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b7 = 3;
        ((LinearLayout) this.u.a).setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b72 = b62;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b62 = b72;
                                str = null;
                                z = false;
                            }
                            final byte b8 = b62;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b32);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b8] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b52;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b8;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b62), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b42), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b8 = 4;
        ((LinearLayout) this.v.a).setOnClickListener(new View.OnClickListener(this) { // from class: k15
            public final /* synthetic */ s15 b;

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
                s15 s15Var = this.b;
                switch (b22) {
                    case 0:
                        ho9 ho9Var2 = s15Var.b;
                        mxa simpleMenuOverlay = ho9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.I && ((LinearLayout) s15Var.r.a).isAttachedToWindow()) {
                            g16 K = g16.K(ho9Var2, (LinearLayout) s15Var.r.a);
                            final ho9 ho9Var3 = s15Var.f.a;
                            wn9 wn9Var = ho9Var3.d;
                            vn9 vn9Var = wn9Var.r;
                            vn9[] vn9VarArr = {vn9.d, vn9.b, vn9.c, vn9.e};
                            int[] iArr = {2131749633, 2131749631, 2131749630, 2131749632};
                            int i = 0;
                            while (i < 4) {
                                vn9 vn9Var2 = vn9VarArr[i];
                                byte b72 = b62;
                                K.h(new yc9(ho9Var3, vn9Var2, (byte) 13), wi6.M0(iArr[i], str), vn9Var == vn9Var2 ? true : z);
                                i++;
                                b62 = b72;
                                str = null;
                                z = false;
                            }
                            final byte b82 = b62;
                            if ((wn9Var.f() ? 1 : 0) + (wn9Var.g() ? 1 : 0) + (wn9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final za9 za9Var = new za9(ho9Var3, K, c8VarArr, b32);
                                if (wn9Var.h()) {
                                    final byte b9 = 0;
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b9;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749331, null), wn9Var.u);
                                    c8VarArr[b82] = K.B();
                                }
                                if (wn9Var.g()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b52;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749333, null), wn9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (wn9Var.f()) {
                                    K.h(new Runnable() { // from class: cn9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b10 = b82;
                                            za9 za9Var2 = za9Var;
                                            ho9 ho9Var4 = ho9Var3;
                                            switch (b10) {
                                                case 0:
                                                    wn9 wn9Var2 = ho9Var4.d;
                                                    wn9Var2.u(wn9Var2.t, !wn9Var2.u, wn9Var2.v);
                                                    za9Var2.run();
                                                    break;
                                                case 1:
                                                    wn9 wn9Var3 = ho9Var4.d;
                                                    wn9Var3.u(!wn9Var3.t, wn9Var3.u, wn9Var3.v);
                                                    za9Var2.run();
                                                    break;
                                                default:
                                                    wn9 wn9Var4 = ho9Var4.d;
                                                    wn9Var4.u(wn9Var4.t, wn9Var4.u, !wn9Var4.v);
                                                    za9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, wi6.M0(2131749330, null), wn9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                w41 w41Var = s15Var.H;
                                if (w41Var == null) {
                                    w41Var = new w41(s15Var, (LinearLayout) s15Var.r.a, simpleMenuOverlay);
                                    s15Var.H = w41Var;
                                }
                                K.p = new gy0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(w41Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        s15Var.c(s15Var.s, 1);
                        break;
                    case 2:
                        s15Var.c(s15Var.t, 2);
                        break;
                    case 3:
                        s15Var.c(s15Var.u, 3);
                        break;
                    case 4:
                        s15Var.c(s15Var.v, 4);
                        break;
                    case 5:
                        k0c k0cVar2 = s15Var.d;
                        FrameLayout frameLayout22 = s15Var.g;
                        ho9 ho9Var4 = s15Var.b;
                        if (!s15Var.m.hasFocus()) {
                            g16 K2 = g16.K(ho9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, wi6.M0(2131749640, null), new j15(s15Var, b62), false);
                            K2.b(R.drawable.outline_gram_24, wi6.M0(2131749641, null), new j15(s15Var, b42), false);
                            g55 g55Var = s15Var.I;
                            if (g55Var == null) {
                                g55Var = new g55(s15Var.c, new r15(v7e.m(k0cVar2)), k0cVar2, bm.M(6.0f));
                                s15Var.I = g55Var;
                            }
                            if (!g55Var.d(frameLayout22, s15Var.j, ho9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        s15Var.j();
                        s15Var.g();
                        bm.x1(s15Var.m);
                        s15Var.f.a.c0();
                        break;
                    default:
                        int length = s15Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = s15Var.m;
                        if (length <= 0) {
                            bm.x1(editTextBoldCursor2);
                            s15Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        k.addView((LinearLayout) this.r.a, n6f.o(-2, 28));
        k.addView((LinearLayout) this.s.a, n6f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        q15 q15Var = new q15(parentActivity, (LinearLayout) this.t.a);
        this.w = q15Var;
        k.addView(q15Var, n6f.o(-2, 28));
        k.addView((LinearLayout) this.u.a, n6f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        k.addView((LinearLayout) this.v.a, n6f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(k, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, n6f.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(bm.M(32.0f));
        o15Var.addView(frameLayout3, n6f.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = o15Var;
        this.x = new pr4(currentAccount);
        c25 c25Var = new c25(parentActivity, k0cVar, en4Var, sm0Var, ceil);
        this.i = c25Var;
        c25Var.setVisibility(8);
        Objects.requireNonNull(fn9Var);
        c25Var.x = new mn4(fn9Var, (byte) 17);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 11.0f);
        textView.setTypeface(bm.o());
        textView.setIncludeFontPadding(false);
        textView.setSingleLine();
        textView.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, bm.M(13.0f), bm.M(13.0f));
        textView.setCompoundDrawables(mutate, null, null, null);
        textView.setCompoundDrawablePadding(bm.M(2.0f));
        return textView;
    }

    public static String d(String str, int i, String str2, String str3) {
        return i <= 0 ? str : (i != 1 || str2 == null) ? wi6.G(i, str3, new Object[0]) : str2;
    }

    public static xcd e(Context context, int i, String str, boolean z) {
        xcd xcdVar = new xcd();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(bm.M(i != 0 ? 9.0f : 11.0f), 0, bm.M(z ? 5.0f : 10.0f), 0);
        if (i != 0) {
            ImageView k = ho4.k(context, i);
            k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(k, n6f.t(16, 16, 16, 0, 0, 6, 0));
            xcdVar.b = k;
        }
        a25 a25Var = new a25(context);
        xcdVar.c = a25Var;
        a25Var.setTextSize(1, 14.0f);
        a25Var.setTypeface(bm.o());
        a25Var.setText(str);
        linearLayout.addView(a25Var, n6f.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            p15 p15Var = new p15();
            xcdVar.d = p15Var;
            imageView.setImageDrawable(p15Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, n6f.t(18, 18, 16, 0, 0, 0, 0));
        }
        xcdVar.a = linearLayout;
        bdf.b(linearLayout, 0.03f, 1.2f);
        return xcdVar;
    }

    public final void a() {
        int i = p0c.A6;
        k0c k0cVar = this.d;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.s6, k0cVar);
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
            editTextBoldCursor.setCursorColor(p0c.u0(p0c.xi, k0cVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{p0c.Z(bm.M(12.0f), p0c.p1(0.06f, u0)), p0c.W(p0c.p1(0.1f, u0), bm.M(12.0f), bm.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) p0c.d0(p0c.p1(0.1f, u0), 1, -1), bm.M(18.66f), 0, bm.M(6.0f), 0));
            imageView2.invalidate();
        }
        xcd[] xcdVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            xcd xcdVar = xcdVarArr[i2];
            if (xcdVar != null) {
                ((LinearLayout) xcdVar.a).setBackground(new LayerDrawable(new Drawable[]{p0c.Z(bm.M(14.0f), p0c.p1(0.06f, u0)), p0c.W(p0c.p1(0.1f, u0), bm.M(14.0f), bm.M(14.0f))}));
                ImageView imageView3 = (ImageView) xcdVar.b;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((a25) xcdVar.c).setTextColor(u0);
                p15 p15Var = (p15) xcdVar.d;
                if (p15Var != null) {
                    Paint paint = p15Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        p15Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        c25 c25Var = this.i;
        if (c25Var != null) {
            b25 b25Var = c25Var.n;
            int i4 = p0c.A6;
            k0c k0cVar2 = c25Var.d;
            c25Var.e = p0c.u0(i4, k0cVar2);
            int u03 = p0c.u0(p0c.s6, k0cVar2);
            c25Var.f = u03;
            c25Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < b25Var.getChildCount(); i5++) {
                View childAt = b25Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(c25Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(c25Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(xcd xcdVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = xcdVar;
        ho9 ho9Var = this.f.a;
        if (i == 1) {
            ho9Var.s0();
        } else if (i == 2) {
            ho9Var.u0();
        } else if (i == 3) {
            ho9Var.r0(2);
        } else if (i == 4) {
            ho9Var.r0(3);
        }
        this.G = null;
    }

    public final void f() {
        bm.r(this.J);
        String str = this.y;
        String trim = str == null ? "" : str.trim();
        ho9 ho9Var = this.f.a;
        ho9Var.M = null;
        ho9Var.O = null;
        ho9Var.d.v(trim);
        ho9Var.E0();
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
        ArrayList arrayList = a9b.v(this.e, false).H;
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
            pr4 pr4Var = this.x;
            if (h != null) {
                pr4Var.E(h.title);
                pr4Var.r(h.id);
                return;
            }
            pr4Var.getClass();
            String replace = trim.trim().replace('\n', ' ');
            if (replace.isEmpty()) {
                return;
            }
            ArrayList y = pr4Var.y();
            for (int size = y.size() - 1; size >= 0; size--) {
                if (((String) y.get(size)).equalsIgnoreCase(replace)) {
                    y.remove(size);
                }
            }
            y.add(0, replace);
            while (y.size() > 10) {
                ho4.v(1, y);
            }
            ((SharedPreferences) pr4Var.b).edit().putString("market_search_recent", TextUtils.join("\n", y)).apply();
        }
    }

    public final void j() {
        j15 j15Var = this.J;
        bm.r(j15Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor.getText().toString().equals(this.y)) {
            return;
        }
        editTextBoldCursor.setText(this.y);
        bm.r(j15Var);
    }

    public final void k() {
        int i = this.e;
        a9b v = a9b.v(i, false);
        a9b v2 = a9b.v(i, true);
        this.k.setText(v.e ? wi6.E(v.m().amount, ',') : "…");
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
            textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(a73.h).withEndAction(new j15(this, (byte) 0)).start();
            return;
        }
        textView.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setScaleX(0.7f);
        this.n.setScaleY(0.7f);
        this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(a73.h).withEndAction(null).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    public final void m() {
        c25 c25Var;
        byte b;
        c25 c25Var2;
        HashMap hashMap;
        LinearLayout a;
        mf0 mf0Var;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        c25 c25Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            pr4 pr4Var = this.x;
            pr4Var.getClass();
            ArrayList arrayList2 = new ArrayList(pr4Var.s().entrySet());
            Collections.sort(arrayList2, new t23((byte) 23));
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
                    c25Var2 = c25Var3;
                    break;
                }
                Object obj3 = arrayList3.get(i3);
                i3++;
                long longValue = ((Long) obj3).longValue();
                ?? r15 = a9b.v(this.e, z).H;
                int size3 = r15.size();
                ?? r7 = z;
                while (true) {
                    if (r7 >= size3) {
                        c25Var2 = c25Var3;
                        starGift = null;
                        break;
                    }
                    Object obj4 = r15.get(r7);
                    int i4 = r7 + 1;
                    starGift = (TL_stars.StarGift) obj4;
                    c25Var2 = c25Var3;
                    if (starGift != null && starGift.id == longValue) {
                        break;
                    }
                    c25Var3 = c25Var2;
                    r7 = i4;
                }
                if (starGift != null) {
                    i2++;
                    if (i2 > 3) {
                        break;
                    }
                    if (d2f.b(starGift.title, obj)) {
                        z15 z15Var = new z15();
                        z15Var.a = starGift.id;
                        z15Var.b = starGift.title;
                        z15Var.c = starGift.getDocument();
                        arrayList.add(z15Var);
                    }
                }
                c25Var3 = c25Var2;
                z = false;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList y = pr4Var.y();
            int size4 = y.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj5 = y.get(i5);
                i5++;
                String str = (String) obj5;
                if (h(str) == null && d2f.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            c25Var = c25Var2;
            b25 b25Var = c25Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj6 = arrayList.get(i6);
                i6++;
                z15 z15Var2 = (z15) obj6;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + z15Var2.a;
                arrayList5.add(str2);
                hashMap2.put(str2, z15Var2);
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
            for (int i8 = 0; i8 < b25Var.getChildCount(); i8++) {
                hashMap3.put((String) b25Var.getChildAt(i8).getTag(), b25Var.getChildAt(i8));
            }
            for (Map.Entry entry : hashMap3.entrySet()) {
                if (!hashMap2.containsKey(entry.getKey())) {
                    View view = (View) entry.getValue();
                    ((HashMap) b25Var.c).remove(view);
                    if (!z2 || view.getWidth() <= 0) {
                        b25Var.removeView(view);
                    } else {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        b25Var.removeView(view);
                        b25Var.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(a73.i).withEndAction(new pi4(b25Var, view, (byte) 14)).start();
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i9);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj8 = hashMap2.get(str4);
                    if (obj8 instanceof z15) {
                        z15 z15Var3 = (z15) obj8;
                        a = c25Var.a();
                        a.setPadding(bm.M(5.0f), 0, bm.M(12.0f), 0);
                        mf0 mf0Var2 = new mf0(c25Var.getContext());
                        mf0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = z15Var3.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            mf0Var2.k(gu5.b(document), "20_20_firstframe", gu5.c(uf4.y(document.thumbs, bm.M(20.0f), false, null, false), document), "20_20", os3.f(document, p0c.U6, 0.3f, null), document);
                            mf0Var = mf0Var2;
                        } else {
                            hashMap = hashMap3;
                            mf0Var = mf0Var2;
                        }
                        a.addView(mf0Var, n6f.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(c25Var.c(z15Var3.b), n6f.r(-2, -2, 16));
                        a.setOnClickListener(new bh3(c25Var, z15Var3, (byte) 22));
                        a.setOnLongClickListener(new v0(c25Var, z15Var3, (byte) 3));
                        a.setContentDescription(z15Var3.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj8;
                        a = c25Var.a();
                        a.addView(c25Var.c(str5), n6f.r(-2, -2, 16));
                        a.setOnClickListener(new bh3(c25Var, str5, (byte) 21));
                        a.setOnLongClickListener(new v0(c25Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    b25Var.addView(a, Math.min(i9, b25Var.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((a73) b25Var.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (b25Var.indexOfChild(view2) != i9) {
                        b25Var.removeView(view2);
                        b25Var.addView(view2, i9);
                    }
                }
                i9++;
                hashMap3 = hashMap;
            }
            b25Var.b = z2;
            c25Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            c25Var = c25Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        c25Var.animate().cancel();
        if (!hasFocus) {
            final byte b2 = b;
            c25Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(a73.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l15
                public final /* synthetic */ s15 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b3 = b2;
                    s15 s15Var = this.b;
                    switch (b3) {
                        case 0:
                            s15Var.f.a.C0();
                            break;
                        default:
                            s15Var.f.a.C0();
                            break;
                    }
                }
            }).withEndAction(new j15(this, (byte) 4)).start();
            return;
        }
        this.f.a.C0();
        c25Var.setVisibility(0);
        c25Var.setAlpha(0.0f);
        c25Var.setPivotY(0.0f);
        c25Var.setPivotX(c25Var.getWidth() / 2.0f);
        c25Var.setScaleX(0.96f);
        c25Var.setScaleY(0.96f);
        final byte b3 = 0;
        c25Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(a73.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: l15
            public final /* synthetic */ s15 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b32 = b3;
                s15 s15Var = this.b;
                switch (b32) {
                    case 0:
                        s15Var.f.a.C0();
                        break;
                    default:
                        s15Var.f.a.C0();
                        break;
                }
            }
        }).withEndAction(null).start();
    }
}
