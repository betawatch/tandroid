// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class o4f extends ma {
    public mh0 I;
    public l4f M;
    public l4f N;
    public int O;
    public boolean P;
    public w7f Q;
    public boolean R;
    public final kf9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public w7f w;
    public final wie x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ve S = new ve(this, 5);

    public o4f(kf9 kf9Var, Context context, int i, int i2, boolean z, w7f w7fVar, wie wieVar) {
        this.d = kf9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = w7fVar;
        this.x = wieVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        c3f I = d3f.I(i);
        return I != null && I.g();
    }

    @Override // jf9
    public boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        d3f G = G(kg9Var.b());
        if (i >= 10000) {
            c3f I = d3f.I(i);
            if (I == null || !I.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 25 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
            return false;
        }
        return G == null || G.g;
    }

    public final void F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                l4f l4fVar = (l4f) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(l4fVar.a, l4fVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final d3f G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (d3f) arrayList.get(i);
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            l4f l4fVar = (l4f) arrayList.get(i2);
            if (i >= l4fVar.a && i <= l4fVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return aje.u0(i, this.x);
    }

    public final boolean J(int i) {
        d3f G = G(i);
        d3f G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        l4f l4fVar = this.N;
        if (l4fVar != null) {
            l4fVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        l4f l4fVar = new l4f();
        this.N = l4fVar;
        l4fVar.a = this.H.size();
        l4f l4fVar2 = this.N;
        l4fVar2.b = -1;
        this.L.add(l4fVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        kf9 kf9Var = this.d;
        if (kf9Var != null && kf9Var.h1() && kf9Var.getSectionsDrawBackground()) {
            return false;
        }
        if (i >= 10000) {
            return true;
        }
        switch (i) {
            case -5:
            case -3:
            case 0:
            case 1:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 27:
            case 28:
            case 29:
            case yv7.S /* 30 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
                return true;
            case -4:
            case -2:
            case -1:
            case 2:
            case 7:
            case 8:
            case 26:
            case 31:
            case 38:
            default:
                return false;
        }
    }

    public void O(boolean z) {
        kf9 kf9Var = this.d;
        if (kf9Var == null || !kf9Var.g0()) {
            Q(z);
        } else {
            kf9Var.post(new dc8((Object) this, z, (byte) 20));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof tie) {
            ((tie) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = cke.b;
            if (N(kg9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? aje.b5 : aje.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        kf9 kf9Var = this.d;
        if (kf9Var == null || !kf9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            w7f w7fVar = this.w;
            if (w7fVar != null) {
                w7fVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(kg9 kg9Var, boolean z) {
        if (kg9Var != null) {
            View view = kg9Var.a;
            int i = kg9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((l99) view).setReorder(z);
            } else {
                c3f I = d3f.I(i);
                if (I != null) {
                    I.a(this.d, view, G(kg9Var.b()));
                }
            }
        }
    }

    public final void S() {
        kf9 kf9Var = this.d;
        if (kf9Var != null) {
            ArrayList arrayList = kf9Var.O2;
            if (arrayList == null) {
                kf9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                l4f l4fVar = (l4f) obj;
                kf9Var.O2.add(Long.valueOf(nm.y2(l4fVar.a, l4fVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.H;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.K.clear();
        this.L.clear();
        w7f w7fVar = this.w;
        if (w7fVar != null) {
            w7fVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        l4f l4fVar = this.M;
        if (l4fVar != null) {
            l4fVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            l4f l4fVar2 = this.M;
            if (l4fVar2.a == l4fVar2.b) {
                this.K.remove(l4fVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        l4f l4fVar = new l4f();
        this.M = l4fVar;
        l4fVar.a = this.H.size() + (this.J ? 1 : 0);
        l4f l4fVar2 = this.M;
        l4fVar2.b = -1;
        this.K.add(l4fVar2);
    }

    @Override // of9
    public final int b() {
        return this.H.size();
    }

    @Override // of9
    public final int d(int i) {
        d3f G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0230  */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(kg9 kg9Var, int i) {
        String str;
        jge jgeVar;
        ImageReceiver imageReceiver;
        long j;
        yt5 yt5Var;
        String str2;
        d3f d3fVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        kf9 kf9Var = this.d;
        wie wieVar = this.x;
        d3f G = G(i);
        d3f G2 = G(i + 1);
        d3f G3 = G(i - 1);
        if (G != null) {
            int i4 = kg9Var.f;
            View view = kg9Var.a;
            boolean J = J(i);
            P(kg9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        pg9 pg9Var = (pg9) view;
                        if (pg9Var.getChildCount() != (G.c == null ? 0 : 1) || pg9Var.getChildAt(0) != G.c) {
                            pg9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                nm.F2(view2);
                                pg9Var.addView(G.c, nqh.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case -4:
                    case -2:
                    case -1:
                        FrameLayout frameLayout = (FrameLayout) view;
                        frameLayout.setClipChildren(!G.e);
                        frameLayout.setClipToPadding(!G.e);
                        if (frameLayout.getChildCount() != (G.c == null ? 0 : 1) || frameLayout.getChildAt(0) != G.c) {
                            frameLayout.removeAllViews();
                            View view3 = G.c;
                            if (view3 != null) {
                                nm.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? nqh.c(G.A, -1) : nqh.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        k4f k4fVar = (k4f) view;
                        k4fVar.setMinusHeight(G.A);
                        k4fVar.setMinusPadding(esg.a(G.z, 1));
                        if (k4fVar.getChildCount() != (G.c == null ? 0 : 1) || k4fVar.getChildAt(0) != G.c) {
                            k4fVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                nm.F2(view4);
                                k4fVar.addView(G.c, nqh.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        zl5 zl5Var = (zl5) view;
                        zl5Var.setText(G.m);
                        zl5Var.b(G.g);
                        break;
                    case 2:
                        sse sseVar = (sse) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                sseVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            sseVar.getClass();
                            sy6.e0(b6f.w0).g2(sseVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            sseVar.setEmojiStatic(i5);
                        } else {
                            sseVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            sseVar.a(charSequence3, G.p);
                            break;
                        } else {
                            sseVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        tfe tfeVar = (tfe) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            tfeVar.y = tfeVar.getDefaultImageLeft();
                            tfeVar.s = tfeVar.c(false);
                            hua huaVar = tfeVar.a;
                            huaVar.l(charSequence4, false);
                            huaVar.i(null);
                            vo voVar = tfeVar.c;
                            tfeVar.V = null;
                            voVar.c(null, false, true);
                            tfeVar.h.setVisibility(8);
                            voVar.setVisibility(8);
                            tfeVar.d.setVisibility(8);
                            sa9 sa9Var = tfeVar.e;
                            sa9Var.setVisibility(8);
                            sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
                            tfeVar.r = J;
                            tfeVar.setWillNotDraw(!J);
                            Switch r0 = tfeVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            tfeVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            tfeVar.y = tfeVar.getDefaultImageLeft();
                            tfeVar.s = tfeVar.c(false);
                            hua huaVar2 = tfeVar.a;
                            huaVar2.l(charSequence5, false);
                            huaVar2.i(null);
                            vo voVar2 = tfeVar.c;
                            tfeVar.V = null;
                            voVar2.c(null, false, true);
                            tfeVar.h.setVisibility(8);
                            voVar2.setVisibility(8);
                            tfeVar.d.setVisibility(8);
                            sa9 sa9Var2 = tfeVar.e;
                            sa9Var2.setVisibility(8);
                            sa9Var2.setPadding(0, nm.M(7.0f), 0, 0);
                            tfeVar.r = J;
                            tfeVar.setWillNotDraw(!J);
                            Switch r02 = tfeVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            tfeVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    tfeVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        tfeVar.k(charSequence6, J);
                                    } else {
                                        tfeVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                tfeVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    tfeVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    tfeVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = aje.k6;
                            tfeVar.g(i9, i9);
                        } else if (G.s) {
                            tfeVar.g(aje.k7, aje.j7);
                        } else {
                            tfeVar.g(aje.g6, aje.A6);
                        }
                        tfeVar.h(45, G.u, true);
                        tfeVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        xfe xfeVar = (xfe) view;
                        if (xfeVar.b == G.d) {
                            xfeVar.setChecked(G.e);
                        }
                        xfeVar.e(null, G.g);
                        xfeVar.f(G.m, G.e, J);
                        xfeVar.b = G.d;
                        if (i4 == 9) {
                            cke.h(G.e ? aje.Z5 : aje.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        kx7 kx7Var = (kx7) view;
                        CharSequence charSequence9 = G.n;
                        kx7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((kx7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            jge jgeVar2 = (jge) view;
                            if (TextUtils.isEmpty(G.m)) {
                                jgeVar2.setFixedSize(i4 == 8 ? yv7.w3 : 12);
                                jgeVar2.setText("");
                            } else {
                                jgeVar2.setFixedSize(0);
                                jgeVar2.setText(G.m);
                            }
                            if (G.r) {
                                jgeVar2.setTextGravity(17);
                                jgeVar2.getTextView().setWidth(Math.min(ym5.a(jgeVar2.getText(), jgeVar2.getTextView().getPaint()), nm.q.x - nm.M(60.0f)));
                                jgeVar2.getTextView().setPadding(0, nm.M(17.0f), 0, nm.M(17.0f));
                                jgeVar = jgeVar2;
                            } else {
                                jgeVar2.setTextGravity(8388611);
                                jgeVar2.getTextView().setMinWidth(0);
                                jgeVar2.getTextView().setMaxWidth(nm.q.x);
                                jgeVar2.getTextView().setPadding(0, nm.M(10.0f), 0, nm.M(17.0f));
                                jgeVar = jgeVar2;
                            }
                        } else if (i4 == 38) {
                            fn2 fn2Var = (fn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            fn2Var.a.setText(charSequence10);
                            View view5 = fn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(h63.h).start();
                            if (G.r) {
                                fn2Var.setColor(aje.k6);
                                jgeVar = fn2Var;
                            } else if (G.s) {
                                fn2Var.setColor(aje.j7);
                                jgeVar = fn2Var;
                            } else {
                                fn2Var.setColor(aje.A6);
                                jgeVar = fn2Var;
                            }
                        } else {
                            jgeVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!kf9Var.h1()) {
                            Drawable X0 = aje.X0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, aje.u0(aje.V6, wieVar));
                            if (!this.n) {
                                jgeVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = aje.c5;
                                jgeVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == aje.u0(i10, wieVar) ? new n4f(i10, wieVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            jgeVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        lj3 lj3Var = (lj3) view;
                        int i11 = lj3Var.a;
                        TextView textView = lj3Var.b;
                        TextView textView2 = lj3Var.c;
                        RadioButton radioButton = lj3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            lj3Var.a(G.g, true);
                        } else {
                            lj3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            lj3Var.e = J;
                            lj3Var.b();
                            lj3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            lj3Var.e = J;
                            lj3Var.b();
                            lj3Var.setWillNotDraw(!J);
                        }
                        lj3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        y5f y5fVar = (y5f) view;
                        y5fVar.g(i3, G, J);
                        if (i4 == 12) {
                            y5fVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        y5f y5fVar2 = (y5f) view;
                        y5fVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        y5fVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        y5fVar2.setAddButtonVisible(!G.e);
                        y5fVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        cva cvaVar = (cva) view;
                        cvaVar.b(G.A, null, G.q);
                        cvaVar.setMinAllowedIndex((int) G.C);
                        cvaVar.setCallback(new uce((Object) G, (byte) 14));
                        break;
                    case 15:
                        eva evaVar = (eva) view;
                        evaVar.d(G.A, (dva) G.H, G.D);
                        evaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        l99 l99Var = (l99) view;
                        l99Var.d.a(G.e, false);
                        l99Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof p99) {
                            l99Var.a((p99) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        k99 k99Var = (k99) view;
                        k99Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof p99) {
                            p99 p99Var = (p99) obj4;
                            sd0 sd0Var = k99Var.a;
                            int[] iArr = k99Var.r;
                            TextView textView3 = k99Var.d;
                            ImageReceiver imageReceiver2 = k99Var.b;
                            int i12 = b6f.w0;
                            k99Var.c.setText(gj7.w1(i12).E1(b6f.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            xa7 xa7Var = p99Var.e;
                            if (xa7Var != null) {
                                spannableStringBuilder.append(nz3.m(xa7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (p99Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = nm.q.x - nm.M(80.0f);
                                int a = p99Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + nm.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia r1 = xa7.r1(p99Var.e);
                            if (r1 != null) {
                                TLRPC.Photo photo = r1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = og4.y(photo.sizes, nm.M(36.0f), true, null, true);
                                    yt5 f = yt5.f(y, r1.photo);
                                    xa7 xa7Var2 = p99Var.e;
                                    imageReceiver2.a0(f, "36_36", xa7Var2.I1, y == null ? 0L : y.size, null, xa7Var2, 0);
                                    imageReceiver2.o0(nm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = r1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = og4.y(document2.thumbs, nm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = r1.document;
                                        if (y2 == null) {
                                            yt5 b2 = yt5.b(document3);
                                            j = r1.document.size;
                                            str2 = "g";
                                            yt5Var = b2;
                                        } else {
                                            yt5 f2 = yt5.f(y2, document3);
                                            j = y2.size;
                                            yt5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        xa7 xa7Var3 = p99Var.e;
                                        imageReceiver3.a0(yt5Var, str2, xa7Var3.I1, j5, null, xa7Var3, 0);
                                        imageReceiver3.o0(nm.M(6.0f));
                                    }
                                }
                                k99Var.s = J;
                                k99Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            sd0Var.p(b6f.h(i12).f());
                            imageReceiver.S(b6f.h(i12).f(), sd0Var, null);
                            imageReceiver.o0(nm.M(56.0f));
                            k99Var.s = J;
                            k99Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        y9b y9bVar = (y9b) view;
                        int i14 = G.A;
                        m9b m9bVar = (m9b) G.H;
                        hq1 hq1Var = new hq1(this, G, b);
                        y9bVar.y = i14;
                        y9bVar.H = hq1Var;
                        y9bVar.e(m9bVar, false);
                        break;
                    case 24:
                        ((wk1) view).set((vk1) G.H);
                        break;
                    case 25:
                        xk1 xk1Var = (xk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        mn mnVar = xk1Var.b;
                        wie wieVar2 = xk1Var.a;
                        TextView textView4 = xk1Var.c;
                        TextView textView5 = xk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(ki6.M0(2131747989, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(ki6.M0(2131747992, null));
                                z = false;
                                d3fVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                d3fVar = G;
                                textView5.setText(ki6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(ki6.M0(2131747993, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            d3fVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(ki6.M0(2131747990, null));
                                    textView5.setText(ki6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = d3fVar;
                                break;
                            } else {
                                textView4.setText(ki6.M0(2131747991, null));
                                textView5.setText(ki6.Q(r4.from_date) + " - " + ki6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        cke.X(textView5, z ? aje.j7 : aje.s6, wieVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) xk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        mnVar.setText(yk1.L(spannableStringBuilder3, mnVar.getPaint(), 1.1f, nm.M(0.33f), false));
                        cke.X(mnVar, c < 0 ? aje.k7 : aje.f8, wieVar2);
                        xk1Var.f = J;
                        xk1Var.setWillNotDraw(!J);
                        G = d3fVar;
                    case 27:
                        bib bibVar = (bib) view;
                        long j6 = bibVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof qzc)) {
                            if (obj5 instanceof tub) {
                                j3 = -((tub) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            bibVar.d(false, true);
                            bibVar.set(G.H);
                            bibVar.f.setVisibility(8);
                            bibVar.h.setVisibility(0);
                            bibVar.c(G.e, z7);
                            bibVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((qzc) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        bibVar.d(false, true);
                        bibVar.set(G.H);
                        bibVar.f.setVisibility(8);
                        bibVar.h.setVisibility(0);
                        bibVar.c(G.e, z7);
                        bibVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            cke.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            cke.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((m4f) view).setHeight(G.A);
                        break;
                    case 29:
                        c61 c61Var = (c61) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof d61) {
                            hua huaVar3 = c61Var.c;
                            vxa vxaVar = c61Var.b;
                            c61Var.e = J;
                            wrb wrbVar = ((d61) obj6).a;
                            c61Var.f = wrbVar;
                            boolean isEmpty4 = TextUtils.isEmpty(wrbVar.title);
                            hua huaVar4 = c61Var.a;
                            wrb wrbVar2 = c61Var.f;
                            if (isEmpty4) {
                                String str4 = wrbVar2.link;
                                i61[] i61VarArr = i61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                huaVar4.l(str4, false);
                            } else {
                                huaVar4.l(wrbVar2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(c61Var.f.message);
                            wrb wrbVar3 = c61Var.f;
                            sy6.j(wrbVar3.entities, wrbVar3.message, spannableStringBuilder4, -1);
                            CharSequence m = nz3.m(spannableStringBuilder4, vxaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            xa7.P5(m, c61Var.f.entities, vxaVar.getPaint().getFontMetricsInt(), false);
                            vxaVar.setText(m);
                            int i15 = c61Var.f.views;
                            if (i15 == 0) {
                                huaVar3.l(ki6.a0(null, null, 2131747796, new Object[0]), false);
                            } else {
                                huaVar3.l(ki6.G(i15, "Clicks", new Object[0]), false);
                            }
                            huaVar3.requestLayout();
                            c61Var.invalidate();
                            break;
                        }
                        break;
                    case yv7.S /* 30 */:
                        yge ygeVar = (yge) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        ygeVar.b.l(charSequence14, false);
                        ygeVar.a.setImageResource(i16);
                        ygeVar.setDivider(J);
                        cke.h(aje.b5, this.S, ygeVar);
                        break;
                    case 31:
                        id5 id5Var = (id5) view;
                        if (!TextUtils.equals(id5Var.getText(), G.m)) {
                            id5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            id5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        t39 t39Var = (t39) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof qzc) && (i2 = ((qzc) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = ki6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof tub)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof d8f) {
                                }
                                t39Var.F0 = z8;
                                t39Var.G0 = r11;
                                t39Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                t39Var.w(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                t39Var.v(G.e, false);
                                t39Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof tub)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof d8f) {
                            }
                            t39Var.F0 = z82;
                            t39Var.G0 = r11;
                            t39Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            t39Var.w(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            t39Var.v(G.e, false);
                            t39Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof qzc ? n6f.p((qzc) obj7) : obj7 instanceof tub ? pe2.K((tub) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof tub)) {
                                        tub tubVar = (tub) obj7;
                                        if (tubVar.participants_count != 0) {
                                            String H = (!pe2.T(tubVar) || tubVar.megagroup) ? ki6.H(' ', "Members", tubVar.participants_count) : ki6.H(' ', "Subscribers", tubVar.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = tubVar.title;
                                    } else if (obj7 instanceof qzc) {
                                        str = n6f.r((qzc) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    d8f d8fVar = obj822 instanceof d8f ? (d8f) obj822 : null;
                                    t39Var.F0 = z822;
                                    t39Var.G0 = d8fVar;
                                    t39Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    t39Var.w(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    t39Var.v(G.e, false);
                                    t39Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof tub)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof d8f) {
                            }
                            t39Var.F0 = z8222;
                            t39Var.G0 = d8fVar;
                            t39Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            t39Var.w(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            t39Var.v(G.e, false);
                            t39Var.P = J;
                        }
                        break;
                    case 33:
                        xi3 xi3Var = (xi3) view;
                        Object obj9 = G.H;
                        xa7 xa7Var4 = obj9 instanceof xa7 ? (xa7) obj9 : null;
                        xi3Var.w2 = J;
                        if (xa7Var4 != null) {
                            xi3Var.d0(xa7.E0(xa7Var4.k), xa7Var4, xa7Var4.k.date, false, false);
                            break;
                        } else {
                            xi3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((kp4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ni2 ni2Var = (ni2) view;
                        ni2Var.setPad(G.i);
                        ni2Var.e(G.m, "", G.e, J, ni2Var.a == G.d);
                        ni2Var.a = G.d;
                        ni2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            mi2 mi2Var = ni2Var.w;
                            if (mi2Var != null) {
                                vo voVar3 = (vo) mi2Var.c;
                                voVar3.a();
                                voVar3.setText(charSequence16);
                                View view6 = mi2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(h63.h).start();
                                if (onClickListener != null) {
                                    mi2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ni2 ni2Var2 = (ni2) view;
                        ni2Var2.setPad(G.i);
                        ni2Var2.setUserOrChat((TLObject) G.H);
                        ni2Var2.c(G.e, ni2Var2.a == G.d);
                        ni2Var2.a = G.d;
                        ni2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        wfe wfeVar = (wfe) view;
                        wfeVar.d(G.m.toString(), G.e, J, wfeVar.a == G.d);
                        wfeVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = wfeVar.getCheckBox();
                        int i17 = G.A == 0 ? aje.G6 : aje.l7;
                        int i18 = aje.H6;
                        int i19 = aje.X5;
                        checkBox.d(i17, i18, i19, i19);
                        wfeVar.a = G.d;
                        wfeVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                wfeVar.a(new joe((Object) G, (Object) wfeVar, (byte) 20), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = wfeVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        zl5 zl5Var2 = (zl5) view;
                        zl5Var2.c(G.p, zl5Var2.a == G.d);
                        zl5Var2.a = G.d;
                        break;
                    case 43:
                        rhe rheVar = (rhe) view;
                        rheVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                rheVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                rheVar.b(charSequence17, J);
                            }
                        }
                        rheVar.setIcon(G.k);
                        break;
                    case 44:
                        ((va9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                c3f I = d3f.I(i4);
                if (I != null) {
                    I.b(kg9Var.a, G, J, this, kf9Var instanceof t4f ? (t4f) kf9Var : null);
                }
            }
            d8f d8fVar2 = G.G;
            if (d8fVar2 != null) {
                d8fVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public kg9 x(ViewGroup viewGroup, int i) {
        View pg9Var;
        View zl5Var;
        View zl5Var2;
        View kx7Var;
        int i2;
        zl5 zl5Var3;
        boolean z = this.n;
        int i3 = z ? aje.b5 : aje.X5;
        kf9 kf9Var = this.d;
        wie wieVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    pg9Var = new pg9(context);
                    pg9Var.setTag(-33024);
                    zl5Var = pg9Var;
                    break;
                case -4:
                case -1:
                    pg9Var = new am8(context, (byte) 26);
                    if (i == -4) {
                        pg9Var.setTag(-33024);
                    }
                    zl5Var = pg9Var;
                    break;
                case -3:
                    k4f k4fVar = new k4f(context);
                    k4fVar.a = 0;
                    zl5Var = k4fVar;
                    break;
                case -2:
                    zl5Var = new am8(context, (byte) 27);
                    break;
                case 0:
                    if (!z) {
                        zl5Var = new zl5(context, wieVar);
                        break;
                    } else {
                        zl5Var = new zl5(this.e, aje.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    zl5Var2 = new zl5(this.e, aje.A6, 17, 15, false, this.x);
                    zl5Var = zl5Var2;
                    break;
                case 2:
                    zl5Var = new sse(context, wieVar);
                    break;
                case 3:
                    tfe tfeVar = new tfe(context, wieVar);
                    tfeVar.setCompactLayout(this.s);
                    zl5Var = tfeVar;
                    break;
                case 4:
                case 9:
                    xfe xfeVar = new xfe(context, wieVar);
                    if (i == 9) {
                        xfeVar.setDrawCheckRipple(true);
                        xfeVar.d(aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
                        xfeVar.setTypeface(nm.o());
                        xfeVar.setHeight(56);
                    }
                    zl5Var = xfeVar;
                    break;
                case 5:
                case 6:
                    kx7Var = new kx7(21, 60, this.x, this.e, i == 6);
                    zl5Var = kx7Var;
                    break;
                case 7:
                case 8:
                default:
                    zl5Var = new jge(context, wieVar);
                    break;
                case 10:
                    lj3 lj3Var = new lj3(context);
                    lj3Var.f = 23;
                    TextView textView = new TextView(context);
                    lj3Var.b = textView;
                    cke.X(textView, aje.A6, null);
                    vs8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                    boolean z2 = ki6.a0;
                    lj3Var.addView(textView, nqh.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    lj3Var.c = textView2;
                    cke.X(textView2, aje.C6, null);
                    vs8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((ki6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    lj3Var.addView(textView2, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    lj3Var.d = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    cke.O(radioButton, aje.a7, aje.b7, null);
                    lj3Var.addView(radioButton, nqh.d(22, 22.0f, (ki6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    lj3Var.b();
                    lj3Var.setHorizontalPadding(21);
                    zl5Var = lj3Var;
                    break;
                case 11:
                case 12:
                    y5f y5fVar = new y5f(context, 6, i != 12 ? 0 : 3, false);
                    y5fVar.setSelfAsSavedMessages(true);
                    zl5Var = y5fVar;
                    break;
                case 13:
                    zl5Var2 = new y5f(6, 0, null, this.e, false, true);
                    zl5Var = zl5Var2;
                    break;
                case 14:
                    zl5Var = new cva(context, wieVar);
                    break;
                case 15:
                    zl5Var = new eva(context, wieVar);
                    break;
                case 16:
                    zl5Var = new l99(wieVar, context, this.Q != null);
                    break;
                case 17:
                    zl5Var = new k99(context, wieVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new mh0((wie) null);
                    }
                    kx7Var = new y9b(this.e, this.f, i - 18, this.I, this.h);
                    zl5Var = kx7Var;
                    break;
                case 24:
                    zl5Var = new wk1(context, wieVar);
                    break;
                case 25:
                    zl5Var = new xk1(context, wieVar);
                    break;
                case 26:
                    zl5 zl5Var4 = new zl5(this.e, aje.A6, 23, 20, 0, false, false, this.x);
                    zl5Var4.setTextSize(20.0f);
                    zl5Var3 = zl5Var4;
                    zl5Var = zl5Var3;
                    break;
                case 27:
                    bib bibVar = new bib(context, wieVar);
                    bibVar.d(false, false);
                    zl5Var = bibVar;
                    break;
                case 28:
                    pg9Var = new m4f(context);
                    pg9Var.setTag(-33024);
                    zl5Var = pg9Var;
                    break;
                case 29:
                    zl5Var = new c61(context, wieVar);
                    break;
                case yv7.S /* 30 */:
                    zl5Var = new yge(context, wieVar);
                    break;
                case 31:
                    if (kf9Var != null && kf9Var.h1()) {
                        id5 id5Var = new id5(28, wieVar, context);
                        id5Var.setNoBackground(true);
                        zl5Var = id5Var;
                        break;
                    } else {
                        zl5Var = new id5(context, wieVar);
                        break;
                    }
                    break;
                case 32:
                    zl5Var = new t39(context, null);
                    break;
                case 33:
                    zl5Var = new xi3(context, true);
                    break;
                case 34:
                    kp4 kp4Var = new kp4(context, wieVar);
                    kp4Var.setIsSingleCell(true);
                    zl5Var = kp4Var;
                    break;
                case 35:
                case 36:
                case 37:
                case 41:
                    if (i != 35) {
                        if (i == 36) {
                            i2 = 6;
                        } else if (i == 37) {
                            i4 = 7;
                        } else if (i != 41) {
                            i2 = 0;
                        }
                        ni2 ni2Var = new ni2(i2, 21, this.x, this.e, true);
                        ni2Var.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                        zl5Var3 = ni2Var;
                        zl5Var = zl5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ni2 ni2Var2 = new ni2(i2, 21, this.x, this.e, true);
                    ni2Var2.getCheckBoxRound().b(aje.P6, aje.a7, aje.e7);
                    zl5Var3 = ni2Var2;
                    zl5Var = zl5Var3;
                case 38:
                    zl5Var = new fn2(context, wieVar);
                    break;
                case 39:
                case 40:
                    zl5Var = new wfe(context);
                    break;
                case 42:
                    zl5Var3 = new zl5(this.e, aje.F6, 21, 15, 0, false, true, this.x);
                    zl5Var = zl5Var3;
                    break;
                case 43:
                    zl5Var = new rhe(0, wieVar, context);
                    break;
                case 44:
                    zl5Var = new va9(context, false);
                    break;
            }
        } else {
            c3f I = d3f.I(i);
            zl5Var = I != null ? I.d(context, kf9Var, this.f, wieVar) : new View(context);
        }
        if (N(i)) {
            cke.h(i3, this.S, zl5Var);
        }
        return new ue9(zl5Var);
    }

    @Override // of9
    public void y(kg9 kg9Var) {
        R(kg9Var, this.R);
        P(kg9Var);
    }
}
