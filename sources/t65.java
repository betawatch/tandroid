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
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t65 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public omd G;
    public q61 H;
    public ta5 I;
    public final k65 J;
    public final int a;
    public final zu9 b;
    public final zi0 c;
    public final h8c d;
    public final int e;
    public final zt9 f;
    public final FrameLayout g;
    public final p65 h;
    public final d75 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final omd r;
    public final omd s;
    public final omd t;
    public final omd u;
    public final omd v;
    public final r65 w;
    public final lo4 x;
    public String z;
    public String y = "";
    public boolean E = true;

    public t65(zu9 zu9Var, zi0 zi0Var, h8c h8cVar, zt9 zt9Var) {
        final byte b = 5;
        this.J = new k65(this, b);
        up4 up4Var = new up4(this, b);
        this.b = zu9Var;
        this.c = zi0Var;
        this.d = h8cVar;
        int currentAccount = zu9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = zt9Var;
        Activity parentActivity = zu9Var.getParentActivity();
        no0 m = fie.m(h8cVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = cn.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(cn.M(58.0f));
        io0 c = zi0Var.d.c(frameLayout, fie.m(h8cVar), false);
        c.s(cn.M(23.0f));
        c.r(M);
        frameLayout.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(parentActivity);
        this.j = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(21);
        linearLayout.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        this.k = b(parentActivity, R.drawable.star_small_inner);
        this.l = b(parentActivity, R.drawable.mini_gram_14_color);
        linearLayout.addView(this.k, mgf.r(-2, -2, 5));
        linearLayout.addView(this.l, mgf.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, mgf.c(-1.0f, -2));
        anf.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b2) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b6 = b5;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b5 = b6;
                                str = null;
                                z = false;
                            }
                            final byte b7 = b5;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b7] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b4;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b7;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout2 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout2);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b3), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout2, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor.setText("");
                            break;
                        }
                }
            }
        });
        this.g = frameLayout;
        p65 p65Var = new p65(this, parentActivity, ceil);
        ko0 ko0Var = zi0Var.c;
        io0 c2 = ko0Var.c(p65Var, fie.m(h8cVar), false);
        c2.s(cn.M(18.0f));
        c2.r(ceil);
        p65Var.setBackground(c2);
        p65Var.setOrientation(1);
        p65Var.setPadding(cn.M(7.0f) + ceil, cn.M(4.0f) + ceil, ceil, cn.M(7.0f) + ceil);
        p65Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(R.drawable.outline_search_1_24);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, mgf.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(xo6.M0(2131749605, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 26));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new o65(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, mgf.d(-1, -1.0f, j38.D1, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(cn.o());
        this.n.setGravity(17);
        this.n.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.n.setText(xo6.M0(2131752024, null));
        this.n.setVisibility(8);
        anf.a(this.n);
        final byte b2 = 6;
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b6 = b5;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b5 = b6;
                                str = null;
                                z = false;
                            }
                            final byte b7 = b5;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b7] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b4;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b7;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b3), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.n, mgf.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = cn.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(cn.M(18.66f), 0, cn.M(6.0f), 0);
        this.o.setContentDescription(xo6.M0(2131752022, null));
        this.o.setVisibility(8);
        final byte b3 = 7;
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b6 = b5;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b5 = b6;
                                str = null;
                                z = false;
                            }
                            final byte b7 = b5;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b7] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b4;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b7;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b32), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.o, mgf.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        p65Var.addView(frameLayout2, mgf.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        final byte b4 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m2 = rl4.m(parentActivity, 0);
        this.r = e(parentActivity, R.drawable.mini_gift_sorting_date, xo6.M0(2131745700, null), false);
        this.s = e(parentActivity, 0, xo6.M0(2131749895, null), true);
        this.t = e(parentActivity, 0, xo6.M0(2131749891, null), true);
        this.u = e(parentActivity, 0, xo6.M0(2131749899, null), true);
        this.v = e(parentActivity, 0, xo6.M0(2131749887, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b6 = b5;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b5 = b6;
                                str = null;
                                z = false;
                            }
                            final byte b7 = b5;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b7] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b42;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b7;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b32), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b5 = 1;
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b6 = b52;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b52 = b6;
                                str = null;
                                z = false;
                            }
                            final byte b7 = b52;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b7] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b42;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b7;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b32), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b6 = 2;
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b62 = b52;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b52 = b62;
                                str = null;
                                z = false;
                            }
                            final byte b7 = b52;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b7] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b42;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b7;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b32), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b7 = 3;
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b62 = b52;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b52 = b62;
                                str = null;
                                z = false;
                            }
                            final byte b72 = b52;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b8 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b8;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b72] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b42;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b72;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b32), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b8 = 4;
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) { // from class: l65
            public final /* synthetic */ t65 b;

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
                t65 t65Var = this.b;
                switch (b22) {
                    case 0:
                        zu9 zu9Var2 = t65Var.b;
                        e5b simpleMenuOverlay = zu9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) t65Var.r.b).isAttachedToWindow()) {
                            g76 K = g76.K(zu9Var2, (LinearLayout) t65Var.r.b);
                            final zu9 zu9Var3 = t65Var.f.a;
                            pu9 pu9Var = zu9Var3.d;
                            ou9 ou9Var = pu9Var.r;
                            ou9[] ou9VarArr = {ou9.d, ou9.b, ou9.c, ou9.e};
                            int[] iArr = {2131749600, 2131749598, 2131749597, 2131749599};
                            int i = 0;
                            while (i < 4) {
                                ou9 ou9Var2 = ou9VarArr[i];
                                byte b62 = b52;
                                K.h(new bh9(zu9Var3, ou9Var2, (byte) 25), xo6.M0(iArr[i], str), ou9Var == ou9Var2 ? true : z);
                                i++;
                                b52 = b62;
                                str = null;
                                z = false;
                            }
                            final byte b72 = b52;
                            if ((pu9Var.f() ? 1 : 0) + (pu9Var.g() ? 1 : 0) + (pu9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final dd9 dd9Var = new dd9(zu9Var3, K, c8VarArr, (byte) 6);
                                if (pu9Var.h()) {
                                    final byte b82 = 0;
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b82;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749298, null), pu9Var.u);
                                    c8VarArr[b72] = K.B();
                                }
                                if (pu9Var.g()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b42;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749300, null), pu9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (pu9Var.f()) {
                                    K.h(new Runnable() { // from class: wt9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b9 = b72;
                                            dd9 dd9Var2 = dd9Var;
                                            zu9 zu9Var4 = zu9Var3;
                                            switch (b9) {
                                                case 0:
                                                    pu9 pu9Var2 = zu9Var4.d;
                                                    pu9Var2.u(pu9Var2.t, !pu9Var2.u, pu9Var2.v);
                                                    dd9Var2.run();
                                                    break;
                                                case 1:
                                                    pu9 pu9Var3 = zu9Var4.d;
                                                    pu9Var3.u(!pu9Var3.t, pu9Var3.u, pu9Var3.v);
                                                    dd9Var2.run();
                                                    break;
                                                default:
                                                    pu9 pu9Var4 = zu9Var4.d;
                                                    pu9Var4.u(pu9Var4.t, pu9Var4.u, !pu9Var4.v);
                                                    dd9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, xo6.M0(2131749297, null), pu9Var.v);
                                    c8VarArr[3] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                q61 q61Var = t65Var.H;
                                if (q61Var == null) {
                                    q61Var = new q61(t65Var, (LinearLayout) t65Var.r.b, simpleMenuOverlay);
                                    t65Var.H = q61Var;
                                }
                                K.p = new xz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.f(q61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        t65Var.c(t65Var.s, 1);
                        break;
                    case 2:
                        t65Var.c(t65Var.t, 2);
                        break;
                    case 3:
                        t65Var.c(t65Var.u, 3);
                        break;
                    case 4:
                        t65Var.c(t65Var.v, 4);
                        break;
                    case 5:
                        h8c h8cVar2 = t65Var.d;
                        FrameLayout frameLayout22 = t65Var.g;
                        zu9 zu9Var4 = t65Var.b;
                        if (!t65Var.m.hasFocus()) {
                            g76 K2 = g76.K(zu9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, xo6.M0(2131749607, null), new k65(t65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, xo6.M0(2131749608, null), new k65(t65Var, b32), false);
                            ta5 ta5Var = t65Var.I;
                            if (ta5Var == null) {
                                ta5Var = new ta5(t65Var.c, new s65(fie.m(h8cVar2)), h8cVar2, cn.M(6.0f));
                                t65Var.I = ta5Var;
                            }
                            if (!ta5Var.e(frameLayout22, t65Var.j, zu9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        t65Var.j();
                        t65Var.g();
                        cn.x1(t65Var.m);
                        t65Var.f.a.j0();
                        break;
                    default:
                        int length = t65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = t65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            t65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        m2.addView((LinearLayout) this.r.b, mgf.o(-2, 28));
        m2.addView((LinearLayout) this.s.b, mgf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        r65 r65Var = new r65(parentActivity, (LinearLayout) this.t.b);
        this.w = r65Var;
        m2.addView(r65Var, mgf.o(-2, 28));
        m2.addView((LinearLayout) this.u.b, mgf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m2.addView((LinearLayout) this.v.b, mgf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, mgf.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(cn.M(32.0f));
        p65Var.addView(frameLayout3, mgf.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = p65Var;
        this.x = new lo4(currentAccount);
        d75 d75Var = new d75(parentActivity, h8cVar, up4Var, ko0Var, ceil);
        this.i = d75Var;
        d75Var.setVisibility(8);
        Objects.requireNonNull(zt9Var);
        d75Var.x = new dp4(zt9Var, (byte) 23);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = dg9.k(context, 1, 11.0f);
        k.setTypeface(cn.o());
        k.setIncludeFontPadding(false);
        k.setSingleLine();
        k.setGravity(21);
        Drawable mutate = context.getResources().getDrawable(i).mutate();
        mutate.setBounds(0, 0, cn.M(13.0f), cn.M(13.0f));
        k.setCompoundDrawables(mutate, null, null, null);
        k.setCompoundDrawablePadding(cn.M(2.0f));
        return k;
    }

    public static String d(String str, int i, String str2, String str3) {
        return i <= 0 ? str : (i != 1 || str2 == null) ? xo6.G(i, str3, new Object[0]) : str2;
    }

    public static omd e(Context context, int i, String str, boolean z) {
        omd omdVar = new omd((byte) 6, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(i != 0 ? 9.0f : 11.0f), 0, cn.M(z ? 5.0f : 10.0f), 0);
        if (i != 0) {
            ImageView l = rl4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, mgf.t(16, 16, 16, 0, 0, 6, 0));
            omdVar.c = l;
        }
        b75 b75Var = new b75(context);
        omdVar.d = b75Var;
        b75Var.setTextSize(1, 14.0f);
        b75Var.setTypeface(cn.o());
        b75Var.setText(str);
        linearLayout.addView(b75Var, mgf.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            q65 q65Var = new q65();
            omdVar.e = q65Var;
            imageView.setImageDrawable(q65Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, mgf.t(18, 18, 16, 0, 0, 0, 0));
        }
        omdVar.b = linearLayout;
        anf.b(linearLayout, 0.03f, 1.2f);
        return omdVar;
    }

    public final void a() {
        int i = l8c.A6;
        h8c h8cVar = this.d;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.s6, h8cVar);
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
            editTextBoldCursor.setCursorColor(l8c.u0(l8c.xi, h8cVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{l8c.Z(cn.M(12.0f), l8c.q1(0.06f, u0)), l8c.W(l8c.q1(0.1f, u0), cn.M(12.0f), cn.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) l8c.d0(l8c.q1(0.1f, u0), 1, -1), cn.M(18.66f), 0, cn.M(6.0f), 0));
            imageView2.invalidate();
        }
        omd[] omdVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            omd omdVar = omdVarArr[i2];
            if (omdVar != null) {
                ((LinearLayout) omdVar.b).setBackground(new LayerDrawable(new Drawable[]{l8c.Z(cn.M(14.0f), l8c.q1(0.06f, u0)), l8c.W(l8c.q1(0.1f, u0), cn.M(14.0f), cn.M(14.0f))}));
                ImageView imageView3 = (ImageView) omdVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((b75) omdVar.d).setTextColor(u0);
                q65 q65Var = (q65) omdVar.e;
                if (q65Var != null) {
                    Paint paint = q65Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        q65Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        d75 d75Var = this.i;
        if (d75Var != null) {
            c75 c75Var = d75Var.n;
            int i4 = l8c.A6;
            h8c h8cVar2 = d75Var.d;
            d75Var.e = l8c.u0(i4, h8cVar2);
            int u03 = l8c.u0(l8c.s6, h8cVar2);
            d75Var.f = u03;
            d75Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < c75Var.getChildCount(); i5++) {
                View childAt = c75Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(d75Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(d75Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(omd omdVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = omdVar;
        zu9 zu9Var = this.f.a;
        if (i == 1) {
            zu9Var.z0();
        } else if (i == 2) {
            zu9Var.B0();
        } else if (i == 3) {
            zu9Var.y0(2);
        } else if (i == 4) {
            zu9Var.y0(3);
        }
        this.G = null;
    }

    public final void f() {
        cn.r(this.J);
        String str = this.y;
        String trim = str == null ? "" : str.trim();
        zu9 zu9Var = this.f.a;
        zu9Var.P = null;
        zu9Var.R = null;
        zu9Var.d.v(trim);
        zu9Var.L0();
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
        ArrayList arrayList = ygb.v(this.e, false).H;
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
            lo4 lo4Var = this.x;
            if (h != null) {
                lo4Var.R0(h.title);
                lo4Var.F0(h.id);
                return;
            }
            lo4Var.getClass();
            String replace = trim.trim().replace('\n', ' ');
            if (replace.isEmpty()) {
                return;
            }
            ArrayList Q0 = lo4Var.Q0();
            for (int size = Q0.size() - 1; size >= 0; size--) {
                if (((String) Q0.get(size)).equalsIgnoreCase(replace)) {
                    Q0.remove(size);
                }
            }
            Q0.add(0, replace);
            while (Q0.size() > 10) {
                rl4.v(1, Q0);
            }
            ((SharedPreferences) lo4Var.b).edit().putString("market_search_recent", TextUtils.join("\n", Q0)).apply();
        }
    }

    public final void j() {
        k65 k65Var = this.J;
        cn.r(k65Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor.getText().toString().equals(this.y)) {
            return;
        }
        editTextBoldCursor.setText(this.y);
        cn.r(k65Var);
    }

    public final void k() {
        int i = this.e;
        ygb v = ygb.v(i, false);
        ygb v2 = ygb.v(i, true);
        this.k.setText(v.e ? xo6.E(v.m().amount, ',') : "…");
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
            textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(m93.h).withEndAction(new k65(this, (byte) 0)).start();
            return;
        }
        textView.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setScaleX(0.7f);
        this.n.setScaleY(0.7f);
        this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(m93.h).withEndAction(null).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    public final void m() {
        d75 d75Var;
        byte b;
        d75 d75Var2;
        HashMap hashMap;
        LinearLayout a;
        yg0 yg0Var;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        d75 d75Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            lo4 lo4Var = this.x;
            lo4Var.getClass();
            ArrayList arrayList2 = new ArrayList(lo4Var.G0().entrySet());
            Collections.sort(arrayList2, new d53((byte) 23));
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
                    d75Var2 = d75Var3;
                    break;
                }
                Object obj3 = arrayList3.get(i3);
                i3++;
                long longValue = ((Long) obj3).longValue();
                ?? r15 = ygb.v(this.e, z).H;
                int size3 = r15.size();
                ?? r7 = z;
                while (true) {
                    if (r7 >= size3) {
                        d75Var2 = d75Var3;
                        starGift = null;
                        break;
                    }
                    Object obj4 = r15.get(r7);
                    int i4 = r7 + 1;
                    starGift = (TL_stars.StarGift) obj4;
                    d75Var2 = d75Var3;
                    if (starGift != null && starGift.id == longValue) {
                        break;
                    }
                    d75Var3 = d75Var2;
                    r7 = i4;
                }
                if (starGift != null) {
                    i2++;
                    if (i2 > 3) {
                        break;
                    }
                    if (kcf.b(starGift.title, obj)) {
                        a75 a75Var = new a75();
                        a75Var.a = starGift.id;
                        a75Var.b = starGift.title;
                        a75Var.c = starGift.getDocument();
                        arrayList.add(a75Var);
                    }
                }
                d75Var3 = d75Var2;
                z = false;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList Q0 = lo4Var.Q0();
            int size4 = Q0.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj5 = Q0.get(i5);
                i5++;
                String str = (String) obj5;
                if (h(str) == null && kcf.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            d75Var = d75Var2;
            c75 c75Var = d75Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj6 = arrayList.get(i6);
                i6++;
                a75 a75Var2 = (a75) obj6;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + a75Var2.a;
                arrayList5.add(str2);
                hashMap2.put(str2, a75Var2);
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
            for (int i8 = 0; i8 < c75Var.getChildCount(); i8++) {
                hashMap3.put((String) c75Var.getChildAt(i8).getTag(), c75Var.getChildAt(i8));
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
                    ((HashMap) c75Var.c).remove(view);
                    if (!z2 || view.getWidth() <= 0) {
                        c75Var.removeView(view);
                    } else {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        c75Var.removeView(view);
                        c75Var.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(m93.i).withEndAction(new ln4(c75Var, view, b2)).start();
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i9);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj8 = hashMap2.get(str4);
                    if (obj8 instanceof a75) {
                        a75 a75Var3 = (a75) obj8;
                        a = d75Var.a();
                        a.setPadding(cn.M(5.0f), 0, cn.M(12.0f), 0);
                        yg0 yg0Var2 = new yg0(d75Var.getContext());
                        yg0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = a75Var3.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            yg0Var2.k(xz5.b(document), "20_20_firstframe", xz5.c(ok4.y(document.thumbs, cn.M(20.0f), false, null, false), document), "20_20", hw3.f(document, l8c.U6, 0.3f, null), document);
                            yg0Var = yg0Var2;
                        } else {
                            hashMap = hashMap3;
                            yg0Var = yg0Var2;
                        }
                        a.addView(yg0Var, mgf.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(d75Var.c(a75Var3.b), mgf.r(-2, -2, 16));
                        a.setOnClickListener(new yk3(d75Var, a75Var3, (byte) 22));
                        a.setOnLongClickListener(new u0(d75Var, a75Var3, (byte) 3));
                        a.setContentDescription(a75Var3.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj8;
                        a = d75Var.a();
                        a.addView(d75Var.c(str5), mgf.r(-2, -2, 16));
                        a.setOnClickListener(new yk3(d75Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(d75Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    c75Var.addView(a, Math.min(i9, c75Var.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((m93) c75Var.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (c75Var.indexOfChild(view2) != i9) {
                        c75Var.removeView(view2);
                        c75Var.addView(view2, i9);
                    }
                }
                i9++;
                hashMap3 = hashMap;
            }
            c75Var.b = z2;
            d75Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            d75Var = d75Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        d75Var.animate().cancel();
        if (!hasFocus) {
            final byte b3 = b;
            d75Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(m93.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: m65
                public final /* synthetic */ t65 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b4 = b3;
                    t65 t65Var = this.b;
                    switch (b4) {
                        case 0:
                            t65Var.f.a.J0();
                            break;
                        default:
                            t65Var.f.a.J0();
                            break;
                    }
                }
            }).withEndAction(new k65(this, (byte) 4)).start();
            return;
        }
        this.f.a.J0();
        d75Var.setVisibility(0);
        d75Var.setAlpha(0.0f);
        d75Var.setPivotY(0.0f);
        d75Var.setPivotX(d75Var.getWidth() / 2.0f);
        d75Var.setScaleX(0.96f);
        d75Var.setScaleY(0.96f);
        final byte b4 = 0;
        d75Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(m93.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: m65
            public final /* synthetic */ t65 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b42 = b4;
                t65 t65Var = this.b;
                switch (b42) {
                    case 0:
                        t65Var.f.a.J0();
                        break;
                    default:
                        t65Var.f.a.J0();
                        break;
                }
            }
        }).withEndAction(null).start();
    }
}
