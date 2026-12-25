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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q65 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public ValueAnimator F;
    public fld G;
    public o61 H;
    public ra5 I;
    public final h65 J;
    public final int a;
    public final zt9 b;
    public final zi0 c;
    public final z6c d;
    public final int e;
    public final ys9 f;
    public final FrameLayout g;
    public final m65 h;
    public final a75 i;
    public final LinearLayout j;
    public final TextView k;
    public final TextView l;
    public final EditTextBoldCursor m;
    public final TextView n;
    public final ImageView o;
    public final ImageView p;
    public int q;
    public final fld r;
    public final fld s;
    public final fld t;
    public final fld u;
    public final fld v;
    public final o65 w;
    public final jo4 x;
    public String z;
    public String y = "";
    public boolean E = true;

    public q65(zt9 zt9Var, zi0 zi0Var, z6c z6cVar, ys9 ys9Var) {
        final byte b = 5;
        this.J = new h65(this, b);
        sp4 sp4Var = new sp4(this, b);
        this.b = zt9Var;
        this.c = zi0Var;
        this.d = z6cVar;
        int currentAccount = zt9Var.getCurrentAccount();
        this.e = currentAccount;
        this.f = ys9Var;
        Activity parentActivity = zt9Var.getParentActivity();
        mo0 m = che.m(z6cVar);
        int ceil = (int) Math.ceil(Math.abs(m.r) + (m.n * 3.5f));
        this.a = ceil;
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        int M = cn.M(6.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setMinimumWidth(cn.M(58.0f));
        ho0 c = zi0Var.d.c(frameLayout, che.m(z6cVar), false);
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
        linearLayout.addView(this.k, eff.r(-2, -2, 5));
        linearLayout.addView(this.l, eff.t(-2, -2, 5, 0, 1, 0, 0));
        frameLayout.addView(linearLayout, eff.c(-1.0f, -2));
        slf.b(frameLayout, 0.04f, 1.5f);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b2) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b3) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b6 = b3;
                                byte b7 = b5;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b3 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b3;
                            final byte b9 = b5;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b4;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout2 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout2);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b3), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout2, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor.setText("");
                            break;
                        }
                }
            }
        });
        this.g = frameLayout;
        m65 m65Var = new m65(this, parentActivity, ceil);
        jo0 jo0Var = zi0Var.c;
        ho0 c2 = jo0Var.c(m65Var, che.m(z6cVar), false);
        c2.s(cn.M(18.0f));
        c2.r(ceil);
        m65Var.setBackground(c2);
        m65Var.setOrientation(1);
        m65Var.setPadding(cn.M(7.0f) + ceil, cn.M(4.0f) + ceil, ceil, cn.M(7.0f) + ceil);
        m65Var.setClickable(true);
        FrameLayout frameLayout2 = new FrameLayout(parentActivity);
        ImageView imageView = new ImageView(parentActivity);
        this.p = imageView;
        imageView.setImageResource(R.drawable.outline_search_1_24);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        frameLayout2.addView(imageView, eff.d(24, 24.0f, 19, 3.0f, 0.0f, 0.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(parentActivity);
        this.m = editTextBoldCursor;
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextSize(1, 15.0f);
        editTextBoldCursor.setHint(uo6.M0(2131749604, null));
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(268435459);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 26));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 13));
        editTextBoldCursor.setOnFocusChangeListener(new l65(this, editTextBoldCursor, (byte) 0));
        frameLayout2.addView(editTextBoldCursor, eff.d(-1, -1.0f, v28.D1, 37.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(parentActivity);
        this.n = textView;
        textView.setTextSize(1, 14.0f);
        this.n.setTypeface(cn.o());
        this.n.setGravity(17);
        this.n.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.n.setText(uo6.M0(2131752024, null));
        this.n.setVisibility(8);
        slf.a(this.n);
        final byte b2 = 6;
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b3) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b6 = b3;
                                byte b7 = b5;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b3 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b3;
                            final byte b9 = b5;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b4;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b3), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.n, eff.d(-2, 24.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        ImageView imageView2 = new ImageView(parentActivity);
        this.o = imageView2;
        imageView2.setScaleType(scaleType);
        f7 f7Var = new f7(this);
        f7Var.f = cn.M(6.0f);
        this.o.setImageDrawable(f7Var);
        this.o.setPadding(cn.M(18.66f), 0, cn.M(6.0f), 0);
        this.o.setContentDescription(uo6.M0(2131752022, null));
        this.o.setVisibility(8);
        final byte b3 = 7;
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b32) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b6 = b32;
                                byte b7 = b5;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b32 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b5;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b4;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b32), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        frameLayout2.addView(this.o, eff.e(54, 40, 21));
        frameLayout2.setOnClickListener(new j(editTextBoldCursor, (byte) 1));
        m65Var.addView(frameLayout2, eff.o(-1, 40));
        FrameLayout frameLayout3 = new FrameLayout(parentActivity);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(parentActivity);
        final byte b4 = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout m2 = pl4.m(parentActivity, 0);
        this.r = e(parentActivity, R.drawable.mini_gift_sorting_date, uo6.M0(2131745703, null), false);
        this.s = e(parentActivity, 0, uo6.M0(2131749894, null), true);
        this.t = e(parentActivity, 0, uo6.M0(2131749890, null), true);
        this.u = e(parentActivity, 0, uo6.M0(2131749898, null), true);
        this.v = e(parentActivity, 0, uo6.M0(2131749886, null), true);
        ((LinearLayout) this.r.b).setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b32) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b6 = b32;
                                byte b7 = b5;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b32 = b6;
                                b5 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b5;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b5), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b32), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b5 = 1;
        ((LinearLayout) this.s.b).setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b32) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b6 = b32;
                                byte b7 = b52;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b32 = b6;
                                b52 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b52;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b32), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b6 = 2;
        ((LinearLayout) this.t.b).setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b32) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b62 = b32;
                                byte b7 = b52;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b32 = b62;
                                b52 = b7;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b52;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b32), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b7 = 3;
        ((LinearLayout) this.u.b).setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b32) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b62 = b32;
                                byte b72 = b52;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b32 = b62;
                                b52 = b72;
                                str = null;
                                z = false;
                            }
                            byte b8 = b32;
                            final byte b9 = b52;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b8] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b32), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        final byte b8 = 4;
        ((LinearLayout) this.v.b).setOnClickListener(new View.OnClickListener(this) { // from class: i65
            public final /* synthetic */ q65 b;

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
                q65 q65Var = this.b;
                switch (b22) {
                    case 0:
                        zt9 zt9Var2 = q65Var.b;
                        e4b simpleMenuOverlay = zt9Var2.getSimpleMenuOverlay();
                        if (simpleMenuOverlay != null && !simpleMenuOverlay.L && ((LinearLayout) q65Var.r.b).isAttachedToWindow()) {
                            d76 K = d76.K(zt9Var2, (LinearLayout) q65Var.r.b);
                            final zt9 zt9Var3 = q65Var.f.a;
                            ot9 ot9Var = zt9Var3.d;
                            nt9 nt9Var = ot9Var.r;
                            nt9 nt9Var2 = nt9.b;
                            nt9[] nt9VarArr = {nt9.d, nt9Var2, nt9.e};
                            int i = 0;
                            while (i < b32) {
                                nt9 nt9Var3 = nt9VarArr[i];
                                byte b62 = b32;
                                byte b72 = b52;
                                K.h(new jg9(zt9Var3, nt9Var3, (byte) 22), uo6.M0(nt9Var3.a, str), (nt9Var == nt9Var3 || (nt9Var3 == nt9Var2 && nt9Var == nt9.c)) ? true : z);
                                i++;
                                b32 = b62;
                                b52 = b72;
                                str = null;
                                z = false;
                            }
                            byte b82 = b32;
                            final byte b9 = b52;
                            if ((ot9Var.f() ? 1 : 0) + (ot9Var.g() ? 1 : 0) + (ot9Var.h() ? 1 : 0) > 1) {
                                K.k();
                                c8[] c8VarArr = new c8[4];
                                final ig9 ig9Var = new ig9((Object) zt9Var3, (Object) K, (Object) c8VarArr, (byte) 5);
                                if (ot9Var.h()) {
                                    final byte b10 = 0;
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749301, null), ot9Var.u);
                                    c8VarArr[b9] = K.B();
                                }
                                if (ot9Var.g()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b42;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749303, null), ot9Var.t);
                                    c8VarArr[1] = K.B();
                                }
                                if (ot9Var.f()) {
                                    K.h(new Runnable() { // from class: ws9
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b9;
                                            ig9 ig9Var2 = ig9Var;
                                            zt9 zt9Var4 = zt9Var3;
                                            switch (b11) {
                                                case 0:
                                                    ot9 ot9Var2 = zt9Var4.d;
                                                    ot9Var2.u(ot9Var2.t, !ot9Var2.u, ot9Var2.v);
                                                    ig9Var2.run();
                                                    break;
                                                case 1:
                                                    ot9 ot9Var3 = zt9Var4.d;
                                                    ot9Var3.u(!ot9Var3.t, ot9Var3.u, ot9Var3.v);
                                                    ig9Var2.run();
                                                    break;
                                                default:
                                                    ot9 ot9Var4 = zt9Var4.d;
                                                    ot9Var4.u(ot9Var4.t, ot9Var4.u, !ot9Var4.v);
                                                    ig9Var2.run();
                                                    break;
                                            }
                                        }
                                    }, uo6.M0(2131749300, null), ot9Var.v);
                                    c8VarArr[b82] = K.B();
                                }
                            }
                            if (K.H instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                o61 o61Var = q65Var.H;
                                if (o61Var == null) {
                                    o61Var = new o61(q65Var, (LinearLayout) q65Var.r.b, simpleMenuOverlay);
                                    q65Var.H = o61Var;
                                }
                                K.p = new wz0(simpleMenuOverlay, (byte) 1);
                                simpleMenuOverlay.h(o61Var, null, (ActionBarPopupWindow$ActionBarPopupWindowLayout) K.H);
                                break;
                            }
                        }
                        break;
                    case 1:
                        q65Var.c(q65Var.s, 1);
                        break;
                    case 2:
                        q65Var.c(q65Var.t, 2);
                        break;
                    case 3:
                        q65Var.c(q65Var.u, 3);
                        break;
                    case 4:
                        q65Var.c(q65Var.v, 4);
                        break;
                    case 5:
                        z6c z6cVar2 = q65Var.d;
                        FrameLayout frameLayout22 = q65Var.g;
                        zt9 zt9Var4 = q65Var.b;
                        if (!q65Var.m.hasFocus()) {
                            d76 K2 = d76.K(zt9Var4, frameLayout22);
                            K2.b(R.drawable.market_menu_stars, uo6.M0(2131749606, null), new h65(q65Var, b52), false);
                            K2.b(R.drawable.outline_gram_24, uo6.M0(2131749607, null), new h65(q65Var, b32), false);
                            ra5 ra5Var = q65Var.I;
                            if (ra5Var == null) {
                                ra5Var = new ra5(q65Var.c, new p65(che.m(z6cVar2)), z6cVar2, cn.M(6.0f));
                                q65Var.I = ra5Var;
                            }
                            if (!ra5Var.e(frameLayout22, q65Var.j, zt9Var4.getSimpleMenuOverlay(), K2)) {
                                K2.c0();
                                break;
                            }
                        }
                        break;
                    case 6:
                        q65Var.j();
                        q65Var.g();
                        cn.x1(q65Var.m);
                        q65Var.f.a.j0();
                        break;
                    default:
                        int length = q65Var.m.length();
                        EditTextBoldCursor editTextBoldCursor2 = q65Var.m;
                        if (length <= 0) {
                            cn.x1(editTextBoldCursor2);
                            q65Var.g();
                            break;
                        } else {
                            editTextBoldCursor2.setText("");
                            break;
                        }
                }
            }
        });
        m2.addView((LinearLayout) this.r.b, eff.o(-2, 28));
        m2.addView((LinearLayout) this.s.b, eff.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        o65 o65Var = new o65(parentActivity, (LinearLayout) this.t.b);
        this.w = o65Var;
        m2.addView(o65Var, eff.o(-2, 28));
        m2.addView((LinearLayout) this.u.b, eff.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        m2.addView((LinearLayout) this.v.b, eff.k(4.0f, 0.0f, 0.0f, 0.0f, -2, 28));
        horizontalScrollView.addView(m2, new FrameLayout.LayoutParams(-2, -1));
        frameLayout3.addView(horizontalScrollView, eff.c(28.0f, -1));
        horizontalScrollView.setHorizontalFadingEdgeEnabled(true);
        horizontalScrollView.setFadingEdgeLength(cn.M(32.0f));
        m65Var.addView(frameLayout3, eff.k(0.0f, 4.0f, 6.0f, 0.0f, -1, 28));
        this.h = m65Var;
        this.x = new jo4(currentAccount);
        a75 a75Var = new a75(parentActivity, z6cVar, sp4Var, jo0Var, ceil);
        this.i = a75Var;
        a75Var.setVisibility(8);
        Objects.requireNonNull(ys9Var);
        a75Var.x = new yo4(ys9Var, (byte) 25);
        a();
        k();
    }

    public static TextView b(Context context, int i) {
        TextView k = hd9.k(context, 1, 11.0f);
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
        return i <= 0 ? str : (i != 1 || str2 == null) ? uo6.G(i, str3, new Object[0]) : str2;
    }

    public static fld e(Context context, int i, String str, boolean z) {
        fld fldVar = new fld((byte) 6, false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cn.M(i != 0 ? 9.0f : 11.0f), 0, cn.M(z ? 5.0f : 10.0f), 0);
        if (i != 0) {
            ImageView l = pl4.l(context, i);
            l.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(l, eff.t(16, 16, 16, 0, 0, 6, 0));
            fldVar.c = l;
        }
        y65 y65Var = new y65(context);
        fldVar.d = y65Var;
        y65Var.setTextSize(1, 14.0f);
        y65Var.setTypeface(cn.o());
        y65Var.setText(str);
        linearLayout.addView(y65Var, eff.r(-2, -2, 16));
        if (z) {
            ImageView imageView = new ImageView(context);
            n65 n65Var = new n65();
            fldVar.e = n65Var;
            imageView.setImageDrawable(n65Var);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            linearLayout.addView(imageView, eff.t(18, 18, 16, 0, 0, 0, 0));
        }
        fldVar.b = linearLayout;
        slf.b(linearLayout, 0.03f, 1.2f);
        return fldVar;
    }

    public final void a() {
        int i = d7c.A6;
        z6c z6cVar = this.d;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.s6, z6cVar);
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
            editTextBoldCursor.setCursorColor(d7c.u0(d7c.xi, z6cVar));
        }
        TextView textView3 = this.n;
        if (textView3 != null) {
            textView3.setTextColor(u0);
            textView3.setBackground(new LayerDrawable(new Drawable[]{d7c.Z(cn.M(12.0f), d7c.q1(0.06f, u0)), d7c.W(d7c.q1(0.1f, u0), cn.M(12.0f), cn.M(12.0f))}));
        }
        ImageView imageView2 = this.o;
        if (imageView2 != null) {
            this.q = u02;
            imageView2.setBackground(new InsetDrawable((Drawable) d7c.d0(d7c.q1(0.1f, u0), 1, -1), cn.M(18.66f), 0, cn.M(6.0f), 0));
            imageView2.invalidate();
        }
        fld[] fldVarArr = {this.r, this.s, this.t, this.u, this.v};
        int i2 = 0;
        for (int i3 = 5; i2 < i3; i3 = 5) {
            fld fldVar = fldVarArr[i2];
            if (fldVar != null) {
                ((LinearLayout) fldVar.b).setBackground(new LayerDrawable(new Drawable[]{d7c.Z(cn.M(14.0f), d7c.q1(0.06f, u0)), d7c.W(d7c.q1(0.1f, u0), cn.M(14.0f), cn.M(14.0f))}));
                ImageView imageView3 = (ImageView) fldVar.c;
                if (imageView3 != null) {
                    imageView3.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                }
                ((y65) fldVar.d).setTextColor(u0);
                n65 n65Var = (n65) fldVar.e;
                if (n65Var != null) {
                    Paint paint = n65Var.a;
                    if (paint.getColor() != u0) {
                        paint.setColor(u0);
                        n65Var.invalidateSelf();
                    }
                }
            }
            i2++;
        }
        a75 a75Var = this.i;
        if (a75Var != null) {
            z65 z65Var = a75Var.n;
            int i4 = d7c.A6;
            z6c z6cVar2 = a75Var.d;
            a75Var.e = d7c.u0(i4, z6cVar2);
            int u03 = d7c.u0(d7c.s6, z6cVar2);
            a75Var.f = u03;
            a75Var.h.setTextColor(u03);
            for (int i5 = 0; i5 < z65Var.getChildCount(); i5++) {
                View childAt = z65Var.getChildAt(i5);
                if (childAt instanceof ViewGroup) {
                    childAt.setBackground(a75Var.b());
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                        if (viewGroup.getChildAt(i6) instanceof TextView) {
                            ((TextView) viewGroup.getChildAt(i6)).setTextColor(a75Var.e);
                        }
                    }
                }
            }
        }
    }

    public final void c(fld fldVar, int i) {
        if (this.b.getParentActivity() == null) {
            return;
        }
        this.G = fldVar;
        zt9 zt9Var = this.f.a;
        if (i == 1) {
            zt9Var.y0();
        } else if (i == 2) {
            zt9Var.z0();
        } else if (i == 3) {
            zt9Var.x0(2);
        } else if (i == 4) {
            zt9Var.x0(3);
        }
        this.G = null;
    }

    public final void f() {
        cn.r(this.J);
        String str = this.y;
        String trim = str == null ? "" : str.trim();
        zt9 zt9Var = this.f.a;
        zt9Var.P = null;
        zt9Var.R = null;
        zt9Var.d.v(trim);
        zt9Var.J0();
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
        ArrayList arrayList = zfb.v(this.e, false).H;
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
            jo4 jo4Var = this.x;
            if (h != null) {
                jo4Var.R0(h.title);
                jo4Var.F0(h.id);
                return;
            }
            jo4Var.getClass();
            String replace = trim.trim().replace('\n', ' ');
            if (replace.isEmpty()) {
                return;
            }
            ArrayList Q0 = jo4Var.Q0();
            for (int size = Q0.size() - 1; size >= 0; size--) {
                if (((String) Q0.get(size)).equalsIgnoreCase(replace)) {
                    Q0.remove(size);
                }
            }
            Q0.add(0, replace);
            while (Q0.size() > 10) {
                pl4.v(1, Q0);
            }
            ((SharedPreferences) jo4Var.b).edit().putString("market_search_recent", TextUtils.join("\n", Q0)).apply();
        }
    }

    public final void j() {
        h65 h65Var = this.J;
        cn.r(h65Var);
        this.y = "";
        EditTextBoldCursor editTextBoldCursor = this.m;
        if (editTextBoldCursor.getText().toString().equals(this.y)) {
            return;
        }
        editTextBoldCursor.setText(this.y);
        cn.r(h65Var);
    }

    public final void k() {
        int i = this.e;
        zfb v = zfb.v(i, false);
        zfb v2 = zfb.v(i, true);
        this.k.setText(v.e ? uo6.E(v.m().amount, ',') : "…");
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
            textView.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setDuration(200L).setInterpolator(k93.h).withEndAction(new h65(this, (byte) 0)).start();
            return;
        }
        textView.setVisibility(0);
        this.n.setAlpha(0.0f);
        this.n.setScaleX(0.7f);
        this.n.setScaleY(0.7f);
        this.n.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(k93.h).withEndAction(null).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    public final void m() {
        a75 a75Var;
        byte b;
        a75 a75Var2;
        HashMap hashMap;
        LinearLayout a;
        yg0 yg0Var;
        TL_stars.StarGift starGift;
        EditTextBoldCursor editTextBoldCursor = this.m;
        boolean hasFocus = editTextBoldCursor.hasFocus();
        boolean z = false;
        a75 a75Var3 = this.i;
        if (hasFocus) {
            boolean z2 = this.A;
            String obj = editTextBoldCursor.getText().toString();
            ArrayList arrayList = new ArrayList();
            jo4 jo4Var = this.x;
            jo4Var.getClass();
            ArrayList arrayList2 = new ArrayList(jo4Var.G0().entrySet());
            Collections.sort(arrayList2, new b53((byte) 23));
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
                    a75Var2 = a75Var3;
                    break;
                }
                Object obj3 = arrayList3.get(i3);
                i3++;
                long longValue = ((Long) obj3).longValue();
                ?? r15 = zfb.v(this.e, z).H;
                int size3 = r15.size();
                ?? r7 = z;
                while (true) {
                    if (r7 >= size3) {
                        a75Var2 = a75Var3;
                        starGift = null;
                        break;
                    }
                    Object obj4 = r15.get(r7);
                    int i4 = r7 + 1;
                    starGift = (TL_stars.StarGift) obj4;
                    a75Var2 = a75Var3;
                    if (starGift != null && starGift.id == longValue) {
                        break;
                    }
                    a75Var3 = a75Var2;
                    r7 = i4;
                }
                if (starGift != null) {
                    i2++;
                    if (i2 > 3) {
                        break;
                    }
                    if (ebf.b(starGift.title, obj)) {
                        x65 x65Var = new x65();
                        x65Var.a = starGift.id;
                        x65Var.b = starGift.title;
                        x65Var.c = starGift.getDocument();
                        arrayList.add(x65Var);
                    }
                }
                a75Var3 = a75Var2;
                z = false;
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList Q0 = jo4Var.Q0();
            int size4 = Q0.size();
            int i5 = 0;
            while (i5 < size4) {
                Object obj5 = Q0.get(i5);
                i5++;
                String str = (String) obj5;
                if (h(str) == null && ebf.b(str, obj)) {
                    arrayList4.add(str);
                }
            }
            a75Var = a75Var2;
            z65 z65Var = a75Var.n;
            ArrayList arrayList5 = new ArrayList();
            HashMap hashMap2 = new HashMap();
            int size5 = arrayList.size();
            int i6 = 0;
            while (i6 < size5) {
                Object obj6 = arrayList.get(i6);
                i6++;
                x65 x65Var2 = (x65) obj6;
                if (arrayList5.size() >= 10) {
                    break;
                }
                String str2 = "c" + x65Var2.a;
                arrayList5.add(str2);
                hashMap2.put(str2, x65Var2);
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
            for (int i8 = 0; i8 < z65Var.getChildCount(); i8++) {
                hashMap3.put((String) z65Var.getChildAt(i8).getTag(), z65Var.getChildAt(i8));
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
                    ((HashMap) z65Var.c).remove(view);
                    if (!z2 || view.getWidth() <= 0) {
                        z65Var.removeView(view);
                    } else {
                        view.animate().cancel();
                        int left = view.getLeft();
                        int top = view.getTop();
                        z65Var.removeView(view);
                        z65Var.getOverlay().add(view);
                        view.layout(left, top, view.getMeasuredWidth() + left, view.getMeasuredHeight() + top);
                        view.animate().alpha(0.0f).scaleX(0.7f).scaleY(0.7f).setStartDelay(0L).setDuration(140L).setInterpolator(k93.i).withEndAction(new jn4(z65Var, view, b2)).start();
                    }
                }
            }
            int i9 = 0;
            while (i9 < arrayList5.size()) {
                String str4 = (String) arrayList5.get(i9);
                View view2 = (View) hashMap3.get(str4);
                if (view2 == null) {
                    Object obj8 = hashMap2.get(str4);
                    if (obj8 instanceof x65) {
                        x65 x65Var3 = (x65) obj8;
                        a = a75Var.a();
                        a.setPadding(cn.M(5.0f), 0, cn.M(12.0f), 0);
                        yg0 yg0Var2 = new yg0(a75Var.getContext());
                        yg0Var2.getImageReceiver().L(0);
                        TLRPC.Document document = x65Var3.c;
                        if (document != null) {
                            hashMap = hashMap3;
                            yg0Var2.k(tz5.b(document), "20_20_firstframe", tz5.c(mk4.y(document.thumbs, cn.M(20.0f), false, null, false), document), "20_20", fw3.f(document, d7c.U6, 0.3f, null), document);
                            yg0Var = yg0Var2;
                        } else {
                            hashMap = hashMap3;
                            yg0Var = yg0Var2;
                        }
                        a.addView(yg0Var, eff.t(20, 20, 16, 0, 0, 5, 0));
                        a.addView(a75Var.c(x65Var3.b), eff.r(-2, -2, 16));
                        a.setOnClickListener(new wk3(a75Var, x65Var3, (byte) 22));
                        a.setOnLongClickListener(new u0(a75Var, x65Var3, (byte) 3));
                        a.setContentDescription(x65Var3.b);
                    } else {
                        hashMap = hashMap3;
                        String str5 = (String) obj8;
                        a = a75Var.a();
                        a.addView(a75Var.c(str5), eff.r(-2, -2, 16));
                        a.setOnClickListener(new wk3(a75Var, str5, (byte) 21));
                        a.setOnLongClickListener(new u0(a75Var, str5, (byte) 2));
                        a.setContentDescription(str5);
                    }
                    a.setTag(str4);
                    z65Var.addView(a, Math.min(i9, z65Var.getChildCount()));
                    if (z2) {
                        a.setAlpha(0.0f);
                        a.setScaleX(0.7f);
                        a.setScaleY(0.7f);
                        a.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(60L).setDuration(220L).setInterpolator((k93) z65Var.d).start();
                    }
                } else {
                    hashMap = hashMap3;
                    if (z65Var.indexOfChild(view2) != i9) {
                        z65Var.removeView(view2);
                        z65Var.addView(view2, i9);
                    }
                }
                i9++;
                hashMap3 = hashMap;
            }
            z65Var.b = z2;
            a75Var.r = z2;
            hasFocus = !arrayList5.isEmpty();
        } else {
            a75Var = a75Var3;
            b = 1;
        }
        if (hasFocus == this.A) {
            return;
        }
        this.A = hasFocus;
        a75Var.animate().cancel();
        if (!hasFocus) {
            final byte b3 = b;
            a75Var.animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(150L).setInterpolator(k93.g).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: j65
                public final /* synthetic */ q65 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b4 = b3;
                    q65 q65Var = this.b;
                    switch (b4) {
                        case 0:
                            q65Var.f.a.H0();
                            break;
                        default:
                            q65Var.f.a.H0();
                            break;
                    }
                }
            }).withEndAction(new h65(this, (byte) 4)).start();
            return;
        }
        this.f.a.H0();
        a75Var.setVisibility(0);
        a75Var.setAlpha(0.0f);
        a75Var.setPivotY(0.0f);
        a75Var.setPivotX(a75Var.getWidth() / 2.0f);
        a75Var.setScaleX(0.96f);
        a75Var.setScaleY(0.96f);
        final byte b4 = 0;
        a75Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(220L).setInterpolator(k93.h).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: j65
            public final /* synthetic */ q65 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b42 = b4;
                q65 q65Var = this.b;
                switch (b42) {
                    case 0:
                        q65Var.f.a.H0();
                        break;
                    default:
                        q65Var.f.a.H0();
                        break;
                }
            }
        }).withEndAction(null).start();
    }
}
