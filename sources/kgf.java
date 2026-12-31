// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class kgf extends oa {
    public gh0 I;
    public hgf M;
    public hgf N;
    public int O;
    public boolean P;
    public rjf Q;
    public boolean R;
    public final rb9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public rjf w;
    public final wue x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final xe S = new xe(this, 5);

    public kgf(rb9 rb9Var, Context context, int i, int i2, boolean z, rjf rjfVar, wue wueVar) {
        this.d = rb9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = rjfVar;
        this.x = wueVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        zef I = aff.I(i);
        return I != null && I.g();
    }

    @Override // qb9
    public boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        aff G = G(rc9Var.b());
        if (i >= 10000) {
            zef I = aff.I(i);
            if (I == null || !I.f()) {
                return false;
            }
        } else if (i != 3 && i != 5 && i != 6 && i != 30 && i != 4 && i != 10 && i != 44 && i != 11 && i != 12 && i != 17 && i != 16 && i != 29 && i != 27 && i != 32 && i != 33 && i != 35 && i != 36 && i != 37 && i != 41 && i != 39 && i != 40 && i != 38) {
            return false;
        }
        return G == null || G.g;
    }

    public final void F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                hgf hgfVar = (hgf) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(hgfVar.a, hgfVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final aff G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (aff) arrayList.get(i);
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
            hgf hgfVar = (hgf) arrayList.get(i2);
            if (i >= hgfVar.a && i <= hgfVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return ave.u0(i, this.x);
    }

    public final boolean J(int i) {
        aff G = G(i);
        aff G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        hgf hgfVar = this.N;
        if (hgfVar != null) {
            hgfVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        hgf hgfVar = new hgf();
        this.N = hgfVar;
        hgfVar.a = this.H.size();
        hgf hgfVar2 = this.N;
        hgfVar2.b = -1;
        this.L.add(hgfVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        rb9 rb9Var = this.d;
        if (rb9Var != null && rb9Var.h1() && rb9Var.getSectionsDrawBackground()) {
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
            case 27:
            case 28:
            case 29:
            case ws7.S /* 30 */:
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
            case 25:
            case 26:
            case 31:
            case 38:
            default:
                return false;
        }
    }

    public void O(boolean z) {
        rb9 rb9Var = this.d;
        if (rb9Var == null || !rb9Var.g0()) {
            Q(z);
        } else {
            rb9Var.post(new xw7((Object) this, z, (byte) 22));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof tue) {
            ((tue) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = bwe.b;
            if (N(rc9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? ave.b5 : ave.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        rb9 rb9Var = this.d;
        if (rb9Var == null || !rb9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            rjf rjfVar = this.w;
            if (rjfVar != null) {
                rjfVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(rc9 rc9Var, boolean z) {
        if (rc9Var != null) {
            View view = rc9Var.a;
            int i = rc9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((x59) view).setReorder(z);
            } else {
                zef I = aff.I(i);
                if (I != null) {
                    I.a(this.d, view, G(rc9Var.b()));
                }
            }
        }
    }

    public final void S() {
        rb9 rb9Var = this.d;
        if (rb9Var != null) {
            ArrayList arrayList = rb9Var.O2;
            if (arrayList == null) {
                rb9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hgf hgfVar = (hgf) obj;
                rb9Var.O2.add(Long.valueOf(pm.y2(hgfVar.a, hgfVar.b)));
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
        rjf rjfVar = this.w;
        if (rjfVar != null) {
            rjfVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hgf hgfVar = this.M;
        if (hgfVar != null) {
            hgfVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            hgf hgfVar2 = this.M;
            if (hgfVar2.a == hgfVar2.b) {
                this.K.remove(hgfVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        hgf hgfVar = new hgf();
        this.M = hgfVar;
        hgfVar.a = this.H.size() + (this.J ? 1 : 0);
        hgf hgfVar2 = this.M;
        hgfVar2.b = -1;
        this.K.add(hgfVar2);
    }

    @Override // vb9
    public final int b() {
        return this.H.size();
    }

    @Override // vb9
    public final int d(int i) {
        aff G = G(i);
        if (G == null) {
            return 0;
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022f  */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v32 */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(rc9 rc9Var, int i) {
        hse hseVar;
        ?? r6;
        ImageReceiver imageReceiver;
        long j;
        tq5 tq5Var;
        String str;
        long j2;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        rb9 rb9Var = this.d;
        wue wueVar = this.x;
        aff G = G(i);
        aff G2 = G(i + 1);
        aff G3 = G(i - 1);
        if (G != null) {
            int i4 = rc9Var.f;
            View view = rc9Var.a;
            boolean J = J(i);
            P(rc9Var);
            if (i4 < 10000) {
                long j3 = 0;
                byte b = 2;
                String str2 = "";
                switch (i4) {
                    case -5:
                        wc9 wc9Var = (wc9) view;
                        if (wc9Var.getChildCount() != (G.c == null ? 0 : 1) || wc9Var.getChildAt(0) != G.c) {
                            wc9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                pm.F2(view2);
                                wc9Var.addView(G.c, g2i.c(-1.0f, -1));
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
                                pm.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? g2i.c(G.A, -1) : g2i.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        ggf ggfVar = (ggf) view;
                        ggfVar.setMinusHeight(G.A);
                        ggfVar.setMinusPadding(o3h.a(G.z, 1));
                        if (ggfVar.getChildCount() != (G.c == null ? 0 : 1) || ggfVar.getChildAt(0) != G.c) {
                            ggfVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                pm.F2(view4);
                                ggfVar.addView(G.c, g2i.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        xi5 xi5Var = (xi5) view;
                        xi5Var.setText(G.m);
                        xi5Var.b(G.g);
                        break;
                    case 2:
                        q4f q4fVar = (q4f) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                q4fVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            q4fVar.getClass();
                            cw6.e0(zhf.w0).g2(q4fVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            q4fVar.setEmojiStatic(i5);
                        } else {
                            q4fVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            q4fVar.a(charSequence3, G.p);
                            break;
                        } else {
                            q4fVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        rre rreVar = (rre) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            rreVar.y = rreVar.getDefaultImageLeft();
                            rreVar.s = rreVar.c(false);
                            kpa kpaVar = rreVar.a;
                            kpaVar.l(charSequence4, false);
                            kpaVar.i(null);
                            xo xoVar = rreVar.c;
                            rreVar.V = null;
                            xoVar.c(null, false, true);
                            rreVar.h.setVisibility(8);
                            xoVar.setVisibility(8);
                            rreVar.d.setVisibility(8);
                            d79 d79Var = rreVar.e;
                            d79Var.setVisibility(8);
                            d79Var.setPadding(0, pm.M(7.0f), 0, 0);
                            rreVar.r = J;
                            rreVar.setWillNotDraw(!J);
                            Switch r1 = rreVar.f;
                            if (r1 != null) {
                                r1.setVisibility(8);
                            }
                            rreVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            rreVar.y = rreVar.getDefaultImageLeft();
                            rreVar.s = rreVar.c(false);
                            kpa kpaVar2 = rreVar.a;
                            kpaVar2.l(charSequence5, false);
                            kpaVar2.i(null);
                            xo xoVar2 = rreVar.c;
                            rreVar.V = null;
                            xoVar2.c(null, false, true);
                            rreVar.h.setVisibility(8);
                            xoVar2.setVisibility(8);
                            rreVar.d.setVisibility(8);
                            d79 d79Var2 = rreVar.e;
                            d79Var2.setVisibility(8);
                            d79Var2.setPadding(0, pm.M(7.0f), 0, 0);
                            rreVar.r = J;
                            rreVar.setWillNotDraw(!J);
                            Switch r12 = rreVar.f;
                            if (r12 != null) {
                                r12.setVisibility(8);
                            }
                            rreVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    rreVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        rreVar.k(charSequence6, J);
                                    } else {
                                        rreVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                rreVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    rreVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    rreVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = ave.k6;
                            rreVar.g(i9, i9);
                        } else if (G.s) {
                            rreVar.g(ave.k7, ave.j7);
                        } else {
                            rreVar.g(ave.g6, ave.A6);
                        }
                        rreVar.h(45, G.u, true);
                        rreVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        vre vreVar = (vre) view;
                        if (vreVar.b == G.d) {
                            vreVar.setChecked(G.e);
                        }
                        vreVar.e(null, G.g);
                        vreVar.f(G.m, G.e, J);
                        vreVar.setCheckBoxIcon(G.u ? R.drawable.permission_locked : 0);
                        vreVar.b = G.d;
                        if (i4 == 9) {
                            bwe.h(G.e ? ave.Z5 : ave.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        iu7 iu7Var = (iu7) view;
                        CharSequence charSequence9 = G.n;
                        iu7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((iu7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            hse hseVar2 = (hse) view;
                            if (TextUtils.isEmpty(G.m)) {
                                hseVar2.setFixedSize(i4 == 8 ? ws7.w3 : 12);
                                hseVar2.setText("");
                            } else {
                                hseVar2.setFixedSize(0);
                                hseVar2.setText(G.m);
                            }
                            if (G.r) {
                                hseVar2.setTextGravity(17);
                                hseVar2.getTextView().setWidth(Math.min(wj5.a(hseVar2.getText(), hseVar2.getTextView().getPaint()), pm.q.x - pm.M(60.0f)));
                                hseVar2.getTextView().setPadding(0, pm.M(17.0f), 0, pm.M(17.0f));
                                hseVar = hseVar2;
                            } else {
                                hseVar2.setTextGravity(8388611);
                                hseVar2.getTextView().setMinWidth(0);
                                hseVar2.getTextView().setMaxWidth(pm.q.x);
                                hseVar2.getTextView().setPadding(0, pm.M(10.0f), 0, pm.M(17.0f));
                                hseVar = hseVar2;
                            }
                        } else if (i4 == 38) {
                            sl2 sl2Var = (sl2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z = G.f;
                            sl2Var.a.setText(charSequence10);
                            View view5 = sl2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h).start();
                            if (G.r) {
                                sl2Var.setColor(ave.k6);
                                hseVar = sl2Var;
                            } else if (G.s) {
                                sl2Var.setColor(ave.j7);
                                hseVar = sl2Var;
                            } else {
                                sl2Var.setColor(ave.A6);
                                hseVar = sl2Var;
                            }
                        } else {
                            hseVar = null;
                        }
                        boolean z2 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z3 = (G2 == null || K(G2.a)) ? false : true;
                        if (!rb9Var.h1()) {
                            Drawable X0 = ave.X0(this.e, z2 ? z3 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z3 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, ave.u0(ave.V6, wueVar));
                            if (!this.n) {
                                hseVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = ave.c5;
                                hseVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == ave.u0(i10, wueVar) ? new jgf(i10, wueVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            hseVar.setBackground(null);
                            break;
                        }
                    case 10:
                        vh3 vh3Var = (vh3) view;
                        int i11 = vh3Var.a;
                        TextView textView = vh3Var.b;
                        TextView textView2 = vh3Var.c;
                        RadioButton radioButton = vh3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            vh3Var.a(G.g, true);
                            r6 = 0;
                        } else {
                            r6 = 0;
                            vh3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z4 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z4, r6);
                            vh3Var.e = J;
                            vh3Var.b();
                            vh3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z5 = G.e;
                            textView2.setVisibility(r6);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z5, r6);
                            vh3Var.e = J;
                            vh3Var.b();
                            vh3Var.setWillNotDraw(!J);
                        }
                        vh3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        whf whfVar = (whf) view;
                        whfVar.g(i3, G, J);
                        if (i4 == 12) {
                            whfVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        whf whfVar2 = (whf) view;
                        whfVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        whfVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        whfVar2.setAddButtonVisible(!G.e);
                        whfVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        fqa fqaVar = (fqa) view;
                        fqaVar.b(G.A, null, G.q);
                        fqaVar.setMinAllowedIndex((int) G.C);
                        fqaVar.setCallback(new i9b((Object) G, (byte) 20));
                        break;
                    case 15:
                        hqa hqaVar = (hqa) view;
                        hqaVar.d(G.A, (gqa) G.H, G.D);
                        hqaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        x59 x59Var = (x59) view;
                        x59Var.d.a(G.e, false);
                        x59Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof b69) {
                            x59Var.a((b69) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        w59 w59Var = (w59) view;
                        w59Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof b69) {
                            b69 b69Var = (b69) obj4;
                            nd0 nd0Var = w59Var.a;
                            int[] iArr = w59Var.r;
                            TextView textView3 = w59Var.d;
                            ImageReceiver imageReceiver2 = w59Var.b;
                            int i12 = zhf.w0;
                            w59Var.c.setText(gg7.w1(i12).E1(zhf.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            z77 z77Var = b69Var.e;
                            if (z77Var != null) {
                                spannableStringBuilder.append(wx3.m(z77Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (b69Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = pm.q.x - pm.M(80.0f);
                                int a = b69Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + pm.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            mfc r13 = z77.r1(b69Var.e);
                            if (r13 != null) {
                                TLRPC.Photo photo = r13.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = le4.y(photo.sizes, pm.M(36.0f), true, null, true);
                                    tq5 f = tq5.f(y, r13.photo);
                                    z77 z77Var2 = b69Var.e;
                                    imageReceiver2.a0(f, "36_36", z77Var2.I1, y == null ? 0L : y.size, null, z77Var2, 0);
                                    imageReceiver2.o0(pm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = r13.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = le4.y(document2.thumbs, pm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = r13.document;
                                        if (y2 == null) {
                                            tq5 c = tq5.c(document3);
                                            j = r13.document.size;
                                            str = "g";
                                            tq5Var = c;
                                        } else {
                                            tq5 f2 = tq5.f(y2, document3);
                                            j = y2.size;
                                            tq5Var = f2;
                                            str = "36_36";
                                        }
                                        long j4 = j;
                                        z77 z77Var3 = b69Var.e;
                                        imageReceiver3.a0(tq5Var, str, z77Var3.I1, j4, null, z77Var3, 0);
                                        imageReceiver3.o0(pm.M(6.0f));
                                    }
                                }
                                w59Var.s = J;
                                w59Var.invalidate();
                                G = G;
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            nd0Var.p(zhf.h(i12).f());
                            imageReceiver.S(zhf.h(i12).f(), nd0Var, null);
                            imageReceiver.o0(pm.M(56.0f));
                            w59Var.s = J;
                            w59Var.invalidate();
                            G = G;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        s4b s4bVar = (s4b) view;
                        int i14 = G.A;
                        g4b g4bVar = (g4b) G.H;
                        qp1 qp1Var = new qp1(this, G, b);
                        s4bVar.y = i14;
                        s4bVar.H = qp1Var;
                        s4bVar.e(g4bVar, false);
                        break;
                    case 24:
                        ((fk1) view).set((ek1) G.H);
                        break;
                    case 27:
                        scb scbVar = (scb) view;
                        long j5 = scbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof s8d)) {
                            if (obj5 instanceof iqb) {
                                j2 = -((iqb) obj5).id;
                            }
                            boolean z6 = j5 != j3;
                            scbVar.d(false, true);
                            scbVar.set(G.H);
                            scbVar.f.setVisibility(8);
                            scbVar.h.setVisibility(0);
                            scbVar.c(G.e, z6);
                            scbVar.setDivider(J);
                            break;
                        } else {
                            j2 = ((s8d) obj5).id;
                        }
                        j3 = j2;
                        if (j5 != j3) {
                        }
                        scbVar.d(false, true);
                        scbVar.set(G.H);
                        scbVar.f.setVisibility(8);
                        scbVar.h.setVisibility(0);
                        scbVar.c(G.e, z6);
                        scbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            bwe.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            bwe.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((igf) view).setHeight(G.A);
                        break;
                    case 29:
                        r51 r51Var = (r51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof s51) {
                            kpa kpaVar3 = r51Var.c;
                            ysa ysaVar = r51Var.b;
                            r51Var.e = J;
                            lnb lnbVar = ((s51) obj6).a;
                            r51Var.f = lnbVar;
                            boolean isEmpty4 = TextUtils.isEmpty(lnbVar.title);
                            kpa kpaVar4 = r51Var.a;
                            lnb lnbVar2 = r51Var.f;
                            if (isEmpty4) {
                                String str4 = lnbVar2.link;
                                x51[] x51VarArr = x51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                kpaVar4.l(str4, false);
                            } else {
                                kpaVar4.l(lnbVar2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r51Var.f.message);
                            lnb lnbVar3 = r51Var.f;
                            cw6.j(lnbVar3.entities, lnbVar3.message, spannableStringBuilder3, -1);
                            CharSequence m = wx3.m(spannableStringBuilder3, ysaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            z77.Q5(m, r51Var.f.entities, ysaVar.getPaint().getFontMetricsInt(), false);
                            ysaVar.setText(m);
                            int i15 = r51Var.f.views;
                            if (i15 == 0) {
                                kpaVar3.l(rf6.a0(null, null, 2131747763, new Object[0]), false);
                            } else {
                                kpaVar3.l(rf6.G(i15, "Clicks", new Object[0]), false);
                            }
                            kpaVar3.requestLayout();
                            r51Var.invalidate();
                            break;
                        }
                        break;
                    case ws7.S /* 30 */:
                        wse wseVar = (wse) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        wseVar.b.l(charSequence14, false);
                        wseVar.a.setImageResource(i16);
                        wseVar.setDivider(J);
                        bwe.h(ave.b5, this.S, wseVar);
                        break;
                    case 31:
                        qa5 qa5Var = (qa5) view;
                        if (!TextUtils.equals(qa5Var.getText(), G.m)) {
                            qa5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            qa5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        f09 f09Var = (f09) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof s8d) && (i2 = ((s8d) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = rf6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof iqb)) {
                                }
                                String str5 = str2;
                                boolean z7 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof yjf) {
                                }
                                f09Var.F0 = z7;
                                f09Var.G0 = r11;
                                f09Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                f09Var.v(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                f09Var.u(G.e, false);
                                f09Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof iqb)) {
                            }
                            String str52 = str2;
                            boolean z72 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof yjf) {
                            }
                            f09Var.F0 = z72;
                            f09Var.G0 = r11;
                            f09Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            f09Var.v(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            f09Var.u(G.e, false);
                            f09Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof s8d ? iif.p((s8d) obj7) : obj7 instanceof iqb ? gd2.K(false, (iqb) obj7) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof iqb)) {
                                        iqb iqbVar = (iqb) obj7;
                                        if (iqbVar.participants_count != 0) {
                                            String H = (!gd2.T(iqbVar) || iqbVar.megagroup) ? rf6.H(' ', "Members", iqbVar.participants_count) : rf6.H(' ', "Subscribers", iqbVar.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str2 = iqbVar.title;
                                    } else if (obj7 instanceof s8d) {
                                        str2 = iif.r((s8d) obj7);
                                    }
                                    String str522 = str2;
                                    boolean z722 = G.u;
                                    Object obj822 = G.I;
                                    yjf yjfVar = obj822 instanceof yjf ? (yjf) obj822 : null;
                                    f09Var.F0 = z722;
                                    f09Var.G0 = yjfVar;
                                    f09Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    f09Var.v(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    f09Var.u(G.e, false);
                                    f09Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof iqb)) {
                            }
                            String str5222 = str2;
                            boolean z7222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof yjf) {
                            }
                            f09Var.F0 = z7222;
                            f09Var.G0 = yjfVar;
                            f09Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            f09Var.v(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            f09Var.u(G.e, false);
                            f09Var.P = J;
                        }
                        break;
                    case 33:
                        hh3 hh3Var = (hh3) view;
                        Object obj9 = G.H;
                        z77 z77Var4 = obj9 instanceof z77 ? (z77) obj9 : null;
                        hh3Var.w2 = J;
                        if (z77Var4 != null) {
                            hh3Var.b0(z77.E0(z77Var4.k), z77Var4, z77Var4.k.date, false, false);
                            break;
                        } else {
                            hh3Var.b0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((zm4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        bh2 bh2Var = (bh2) view;
                        bh2Var.setPad(G.i);
                        bh2Var.e(G.m, "", G.e, J, bh2Var.a == G.d);
                        bh2Var.a = G.d;
                        bh2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z8 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            ah2 ah2Var = bh2Var.w;
                            if (ah2Var != null) {
                                xo xoVar3 = (xo) ah2Var.c;
                                xoVar3.a();
                                xoVar3.setText(charSequence16);
                                View view6 = ah2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z8 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h).start();
                                if (onClickListener != null) {
                                    ah2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        bh2 bh2Var2 = (bh2) view;
                        bh2Var2.setPad(G.i);
                        bh2Var2.setUserOrChat((TLObject) G.H);
                        bh2Var2.c(G.e, bh2Var2.a == G.d);
                        bh2Var2.a = G.d;
                        bh2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        ure ureVar = (ure) view;
                        ureVar.d(G.m.toString(), G.e, J, ureVar.a == G.d);
                        ureVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = ureVar.getCheckBox();
                        int i17 = G.A == 0 ? ave.G6 : ave.l7;
                        int i18 = ave.H6;
                        int i19 = ave.X5;
                        checkBox.d(i17, i18, i19, i19);
                        ureVar.a = G.d;
                        ureVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                ureVar.a(new mwe((Object) G, (Object) ureVar, (byte) 26), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = ureVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        xi5 xi5Var2 = (xi5) view;
                        xi5Var2.c(G.p, xi5Var2.a == G.d);
                        xi5Var2.a = G.d;
                        break;
                    case 43:
                        pte pteVar = (pte) view;
                        pteVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                pteVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                pteVar.b(charSequence17, J);
                            }
                        }
                        pteVar.setIcon(G.k);
                        break;
                    case 44:
                        ((g79) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                zef I = aff.I(i4);
                if (I != null) {
                    I.b(rc9Var.a, G, J, this, rb9Var instanceof pgf ? (pgf) rb9Var : null);
                }
            }
            yjf yjfVar2 = G.G;
            if (yjfVar2 != null) {
                yjfVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public rc9 x(ViewGroup viewGroup, int i) {
        View wc9Var;
        View xi5Var;
        View xi5Var2;
        View iu7Var;
        int i2;
        xi5 xi5Var3;
        boolean z = this.n;
        int i3 = z ? ave.b5 : ave.X5;
        rb9 rb9Var = this.d;
        wue wueVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    wc9Var = new wc9(context);
                    wc9Var.setTag(-33024);
                    xi5Var = wc9Var;
                    break;
                case -4:
                case -1:
                    wc9Var = new yi8(context, (byte) 26);
                    if (i == -4) {
                        wc9Var.setTag(-33024);
                    }
                    xi5Var = wc9Var;
                    break;
                case -3:
                    ggf ggfVar = new ggf(context);
                    ggfVar.a = 0;
                    xi5Var = ggfVar;
                    break;
                case -2:
                    xi5Var = new yi8(context, (byte) 27);
                    break;
                case 0:
                    if (!z) {
                        xi5Var = new xi5(context, wueVar);
                        break;
                    } else {
                        xi5Var = new xi5(this.e, ave.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    xi5Var2 = new xi5(this.e, ave.A6, 17, 15, false, this.x);
                    xi5Var = xi5Var2;
                    break;
                case 2:
                    xi5Var = new q4f(context, wueVar);
                    break;
                case 3:
                    rre rreVar = new rre(context, wueVar);
                    rreVar.setCompactLayout(this.s);
                    xi5Var = rreVar;
                    break;
                case 4:
                case 9:
                    vre vreVar = new vre(context, wueVar);
                    if (i == 9) {
                        vreVar.setDrawCheckRipple(true);
                        vreVar.d(ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
                        vreVar.setTypeface(pm.o());
                        vreVar.setHeight(56);
                    }
                    xi5Var = vreVar;
                    break;
                case 5:
                case 6:
                    iu7Var = new iu7(21, 60, this.x, this.e, i == 6);
                    xi5Var = iu7Var;
                    break;
                case 7:
                case 8:
                case 25:
                default:
                    xi5Var = new hse(context, wueVar);
                    break;
                case 10:
                    vh3 vh3Var = new vh3(context);
                    vh3Var.f = 23;
                    TextView textView = new TextView(context);
                    vh3Var.b = textView;
                    bwe.X(textView, ave.A6, null);
                    qp8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                    boolean z2 = rf6.a0;
                    vh3Var.addView(textView, g2i.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    vh3Var.c = textView2;
                    bwe.X(textView2, ave.C6, null);
                    qp8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((rf6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    vh3Var.addView(textView2, g2i.d(-2, -1.0f, (rf6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    vh3Var.d = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    bwe.O(radioButton, ave.a7, ave.b7, null);
                    vh3Var.addView(radioButton, g2i.d(22, 22.0f, (rf6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    vh3Var.b();
                    vh3Var.setHorizontalPadding(21);
                    xi5Var = vh3Var;
                    break;
                case 11:
                case 12:
                    whf whfVar = new whf(context, 6, i != 12 ? 0 : 3, false);
                    whfVar.setSelfAsSavedMessages(true);
                    xi5Var = whfVar;
                    break;
                case 13:
                    xi5Var2 = new whf(6, 0, null, this.e, false, true);
                    xi5Var = xi5Var2;
                    break;
                case 14:
                    xi5Var = new fqa(context, wueVar);
                    break;
                case 15:
                    xi5Var = new hqa(context, wueVar);
                    break;
                case 16:
                    xi5Var = new x59(wueVar, context, this.Q != null);
                    break;
                case 17:
                    xi5Var = new w59(context, wueVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new gh0((wue) null);
                    }
                    iu7Var = new s4b(this.e, this.f, i - 18, this.I, this.h);
                    xi5Var = iu7Var;
                    break;
                case 24:
                    xi5Var = new fk1(context, wueVar);
                    break;
                case 26:
                    xi5 xi5Var4 = new xi5(this.e, ave.A6, 23, 20, 0, false, false, this.x);
                    xi5Var4.setTextSize(20.0f);
                    xi5Var3 = xi5Var4;
                    xi5Var = xi5Var3;
                    break;
                case 27:
                    scb scbVar = new scb(context, wueVar);
                    scbVar.d(false, false);
                    xi5Var = scbVar;
                    break;
                case 28:
                    wc9Var = new igf(context);
                    wc9Var.setTag(-33024);
                    xi5Var = wc9Var;
                    break;
                case 29:
                    xi5Var = new r51(context, wueVar);
                    break;
                case ws7.S /* 30 */:
                    xi5Var = new wse(context, wueVar);
                    break;
                case 31:
                    if (rb9Var != null && rb9Var.h1()) {
                        qa5 qa5Var = new qa5(28, wueVar, context);
                        qa5Var.setNoBackground(true);
                        xi5Var = qa5Var;
                        break;
                    } else {
                        xi5Var = new qa5(context, wueVar);
                        break;
                    }
                    break;
                case 32:
                    xi5Var = new f09(context, null);
                    break;
                case 33:
                    xi5Var = new hh3(context, true);
                    break;
                case 34:
                    zm4 zm4Var = new zm4(context, wueVar);
                    zm4Var.setIsSingleCell(true);
                    xi5Var = zm4Var;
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
                        bh2 bh2Var = new bh2(i2, 21, this.x, this.e, true);
                        bh2Var.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                        xi5Var3 = bh2Var;
                        xi5Var = xi5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    bh2 bh2Var2 = new bh2(i2, 21, this.x, this.e, true);
                    bh2Var2.getCheckBoxRound().b(ave.P6, ave.a7, ave.e7);
                    xi5Var3 = bh2Var2;
                    xi5Var = xi5Var3;
                case 38:
                    xi5Var = new sl2(context, wueVar);
                    break;
                case 39:
                case 40:
                    xi5Var = new ure(context);
                    break;
                case 42:
                    xi5Var3 = new xi5(this.e, ave.F6, 21, 15, 0, false, true, this.x);
                    xi5Var = xi5Var3;
                    break;
                case 43:
                    xi5Var = new pte(0, wueVar, context);
                    break;
                case 44:
                    xi5Var = new g79(context, false);
                    break;
            }
        } else {
            zef I = aff.I(i);
            xi5Var = I != null ? I.d(context, rb9Var, this.f, wueVar) : new View(context);
        }
        if (N(i)) {
            bwe.h(i3, this.S, xi5Var);
        }
        return new bb9(xi5Var);
    }

    @Override // vb9
    public void y(rc9 rc9Var) {
        R(rc9Var, this.R);
        P(rc9Var);
    }
}
