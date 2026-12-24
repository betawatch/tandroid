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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class jmc extends oa {
    public wg0 F;
    public gmc J;
    public gmc K;
    public int L;
    public boolean M;
    public vpc N;
    public boolean O;
    public final bi9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public vpc w;
    public final k0c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final zd P = new zd(this, 5);

    public jmc(bi9 bi9Var, Context context, int i, int i2, boolean z, vpc vpcVar, k0c k0cVar) {
        this.d = bi9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = vpcVar;
        this.x = k0cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        xkc I = ykc.I(i);
        return I != null && I.g();
    }

    @Override // ai9
    public boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        ykc G = G(cj9Var.b());
        if (i >= 10000) {
            xkc I = ykc.I(i);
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
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                gmc gmcVar = (gmc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(gmcVar.a, gmcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final ykc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (ykc) arrayList.get(i);
        }
        return null;
    }

    public final int H(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i2 >= arrayList.size()) {
                return -1;
            }
            gmc gmcVar = (gmc) arrayList.get(i2);
            if (i >= gmcVar.a && i <= gmcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return p0c.u0(i, this.x);
    }

    public final boolean J(int i) {
        ykc G = G(i);
        ykc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        gmc gmcVar = this.K;
        if (gmcVar != null) {
            gmcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        gmc gmcVar = new gmc();
        this.K = gmcVar;
        gmcVar.a = this.E.size();
        gmc gmcVar2 = this.K;
        gmcVar2.b = -1;
        this.I.add(gmcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        bi9 bi9Var = this.d;
        if (bi9Var != null && bi9Var.h1() && bi9Var.getSectionsDrawBackground()) {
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
            case xw7.S /* 30 */:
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
        bi9 bi9Var = this.d;
        if (bi9Var == null || !bi9Var.g0()) {
            Q(z);
        } else {
            bi9Var.post(new n68((byte) 22, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof h0c) {
            ((h0c) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = r1c.b;
            if (N(cj9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? p0c.b5 : p0c.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        bi9 bi9Var = this.d;
        if (bi9Var == null || !bi9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            vpc vpcVar = this.w;
            if (vpcVar != null) {
                vpcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(cj9 cj9Var, boolean z) {
        if (cj9Var != null) {
            View view = cj9Var.a;
            int i = cj9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((wb9) view).setReorder(z);
            } else {
                xkc I = ykc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(cj9Var.b()));
                }
            }
        }
    }

    public final void S() {
        bi9 bi9Var = this.d;
        if (bi9Var != null) {
            ArrayList arrayList = bi9Var.L2;
            if (arrayList == null) {
                bi9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gmc gmcVar = (gmc) obj;
                bi9Var.L2.add(Long.valueOf(bm.y2(gmcVar.a, gmcVar.b)));
            }
        }
    }

    public final void T() {
        ArrayList arrayList = this.y;
        arrayList.clear();
        ArrayList arrayList2 = this.E;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        this.H.clear();
        this.I.clear();
        vpc vpcVar = this.w;
        if (vpcVar != null) {
            vpcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        gmc gmcVar = this.J;
        if (gmcVar != null) {
            gmcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            gmc gmcVar2 = this.J;
            if (gmcVar2.a == gmcVar2.b) {
                this.H.remove(gmcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        gmc gmcVar = new gmc();
        this.J = gmcVar;
        gmcVar.a = this.E.size() + (this.G ? 1 : 0);
        gmc gmcVar2 = this.J;
        gmcVar2.b = -1;
        this.H.add(gmcVar2);
    }

    @Override // gi9
    public final int b() {
        return this.E.size();
    }

    @Override // gi9
    public final int d(int i) {
        ykc G = G(i);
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(cj9 cj9Var, int i) {
        String str;
        wxb wxbVar;
        ImageReceiver imageReceiver;
        long j;
        gu5 gu5Var;
        String str2;
        ykc ykcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        bi9 bi9Var = this.d;
        k0c k0cVar = this.x;
        ykc G = G(i);
        ykc G2 = G(i + 1);
        ykc G3 = G(i - 1);
        if (G != null) {
            int i4 = cj9Var.f;
            View view = cj9Var.a;
            boolean J = J(i);
            P(cj9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        hj9 hj9Var = (hj9) view;
                        if (hj9Var.getChildCount() != (G.c == null ? 0 : 1) || hj9Var.getChildAt(0) != G.c) {
                            hj9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                bm.F2(view2);
                                hj9Var.addView(G.c, n6f.c(-1.0f, -1));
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
                                bm.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? n6f.c(G.A, -1) : n6f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        fmc fmcVar = (fmc) view;
                        fmcVar.setMinusHeight(G.A);
                        fmcVar.setMinusPadding(q7e.a(G.z, 1));
                        if (fmcVar.getChildCount() != (G.c == null ? 0 : 1) || fmcVar.getChildAt(0) != G.c) {
                            fmcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                bm.F2(view4);
                                fmcVar.addView(G.c, n6f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        jm5 jm5Var = (jm5) view;
                        jm5Var.setText(G.m);
                        jm5Var.b(G.g);
                        break;
                    case 2:
                        rac racVar = (rac) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                racVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            racVar.getClass();
                            uz6.e0(znc.t0).g2(racVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            racVar.setEmojiStatic(i5);
                        } else {
                            racVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            racVar.a(charSequence3, G.p);
                            break;
                        } else {
                            racVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        gxb gxbVar = (gxb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            gxbVar.y = gxbVar.getDefaultImageLeft();
                            gxbVar.s = gxbVar.c(false);
                            xxa xxaVar = gxbVar.a;
                            xxaVar.l(charSequence4, false);
                            xxaVar.i(null);
                            jo joVar = gxbVar.c;
                            gxbVar.S = null;
                            joVar.c(null, false, true);
                            gxbVar.h.setVisibility(8);
                            joVar.setVisibility(8);
                            gxbVar.d.setVisibility(8);
                            fd9 fd9Var = gxbVar.e;
                            fd9Var.setVisibility(8);
                            fd9Var.setPadding(0, bm.M(7.0f), 0, 0);
                            gxbVar.r = J;
                            gxbVar.setWillNotDraw(!J);
                            Switch r0 = gxbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            gxbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            gxbVar.y = gxbVar.getDefaultImageLeft();
                            gxbVar.s = gxbVar.c(false);
                            xxa xxaVar2 = gxbVar.a;
                            xxaVar2.l(charSequence5, false);
                            xxaVar2.i(null);
                            jo joVar2 = gxbVar.c;
                            gxbVar.S = null;
                            joVar2.c(null, false, true);
                            gxbVar.h.setVisibility(8);
                            joVar2.setVisibility(8);
                            gxbVar.d.setVisibility(8);
                            fd9 fd9Var2 = gxbVar.e;
                            fd9Var2.setVisibility(8);
                            fd9Var2.setPadding(0, bm.M(7.0f), 0, 0);
                            gxbVar.r = J;
                            gxbVar.setWillNotDraw(!J);
                            Switch r02 = gxbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            gxbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    gxbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        gxbVar.k(charSequence6, J);
                                    } else {
                                        gxbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                gxbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    gxbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    gxbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = p0c.k6;
                            gxbVar.g(i9, i9);
                        } else if (G.s) {
                            gxbVar.g(p0c.k7, p0c.j7);
                        } else {
                            gxbVar.g(p0c.g6, p0c.A6);
                        }
                        gxbVar.h(45, G.u, true);
                        gxbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        kxb kxbVar = (kxb) view;
                        if (kxbVar.b == G.d) {
                            kxbVar.setChecked(G.e);
                        }
                        kxbVar.e(null, G.g);
                        kxbVar.f(G.m, G.e, J);
                        kxbVar.b = G.d;
                        if (i4 == 9) {
                            r1c.h(G.e ? p0c.Z5 : p0c.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        iy7 iy7Var = (iy7) view;
                        CharSequence charSequence9 = G.n;
                        iy7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((iy7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            wxb wxbVar2 = (wxb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                wxbVar2.setFixedSize(i4 == 8 ? xw7.w3 : 12);
                                wxbVar2.setText("");
                            } else {
                                wxbVar2.setFixedSize(0);
                                wxbVar2.setText(G.m);
                            }
                            if (G.r) {
                                wxbVar2.setTextGravity(17);
                                wxbVar2.getTextView().setWidth(Math.min(in5.a(wxbVar2.getText(), wxbVar2.getTextView().getPaint()), bm.q.x - bm.M(60.0f)));
                                wxbVar2.getTextView().setPadding(0, bm.M(17.0f), 0, bm.M(17.0f));
                                wxbVar = wxbVar2;
                            } else {
                                wxbVar2.setTextGravity(8388611);
                                wxbVar2.getTextView().setMinWidth(0);
                                wxbVar2.getTextView().setMaxWidth(bm.q.x);
                                wxbVar2.getTextView().setPadding(0, bm.M(10.0f), 0, bm.M(17.0f));
                                wxbVar = wxbVar2;
                            }
                        } else if (i4 == 38) {
                            vn2 vn2Var = (vn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            vn2Var.a.setText(charSequence10);
                            View view5 = vn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(a73.h).start();
                            if (G.r) {
                                vn2Var.setColor(p0c.k6);
                                wxbVar = vn2Var;
                            } else if (G.s) {
                                vn2Var.setColor(p0c.j7);
                                wxbVar = vn2Var;
                            } else {
                                vn2Var.setColor(p0c.A6);
                                wxbVar = vn2Var;
                            }
                        } else {
                            wxbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!bi9Var.h1()) {
                            Drawable W0 = p0c.W0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, p0c.u0(p0c.V6, k0cVar));
                            if (!this.n) {
                                wxbVar.setBackground(W0);
                                break;
                            } else {
                                int i10 = p0c.c5;
                                wxbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == p0c.u0(i10, k0cVar) ? new imc(i10, k0cVar) : new ColorDrawable(I(i10)), W0}));
                                break;
                            }
                        } else {
                            wxbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        wi3 wi3Var = (wi3) view;
                        int i11 = wi3Var.a;
                        TextView textView = wi3Var.b;
                        TextView textView2 = wi3Var.c;
                        RadioButton radioButton = wi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            wi3Var.a(G.g, true);
                        } else {
                            wi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            wi3Var.e = J;
                            wi3Var.b();
                            wi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            wi3Var.e = J;
                            wi3Var.b();
                            wi3Var.setWillNotDraw(!J);
                        }
                        wi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        wnc wncVar = (wnc) view;
                        wncVar.g(i3, G, J);
                        if (i4 == 12) {
                            wncVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        wnc wncVar2 = (wnc) view;
                        wncVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        wncVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        wncVar2.setAddButtonVisible(!G.e);
                        wncVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        rya ryaVar = (rya) view;
                        ryaVar.b(G.A, null, G.q);
                        ryaVar.setMinAllowedIndex((int) G.C);
                        ryaVar.setCallback(new ztb(G, (byte) 10));
                        break;
                    case 15:
                        tya tyaVar = (tya) view;
                        tyaVar.d(G.A, (sya) G.H, G.D);
                        tyaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        wb9 wb9Var = (wb9) view;
                        wb9Var.d.a(G.e, false);
                        wb9Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof ac9) {
                            wb9Var.a((ac9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        vb9 vb9Var = (vb9) view;
                        vb9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof ac9) {
                            ac9 ac9Var = (ac9) obj4;
                            ad0 ad0Var = vb9Var.a;
                            int[] iArr = vb9Var.r;
                            TextView textView3 = vb9Var.d;
                            ImageReceiver imageReceiver2 = vb9Var.b;
                            int i12 = znc.t0;
                            vb9Var.c.setText(pk7.u1(i12).C1(znc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            fc7 fc7Var = ac9Var.e;
                            if (fc7Var != null) {
                                spannableStringBuilder.append(sy3.m(fc7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (ac9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = bm.q.x - bm.M(80.0f);
                                int a = ac9Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + bm.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia q1 = fc7.q1(ac9Var.e);
                            if (q1 != null) {
                                TLRPC.Photo photo = q1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = uf4.y(photo.sizes, bm.M(36.0f), true, null, true);
                                    gu5 f = gu5.f(y, q1.photo);
                                    fc7 fc7Var2 = ac9Var.e;
                                    imageReceiver2.a0(f, "36_36", fc7Var2.I1, y == null ? 0L : y.size, null, fc7Var2, 0);
                                    imageReceiver2.o0(bm.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = q1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = uf4.y(document2.thumbs, bm.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = q1.document;
                                        if (y2 == null) {
                                            gu5 b2 = gu5.b(document3);
                                            j = q1.document.size;
                                            str2 = "g";
                                            gu5Var = b2;
                                        } else {
                                            gu5 f2 = gu5.f(y2, document3);
                                            j = y2.size;
                                            gu5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        fc7 fc7Var3 = ac9Var.e;
                                        imageReceiver3.a0(gu5Var, str2, fc7Var3.I1, j5, null, fc7Var3, 0);
                                        imageReceiver3.o0(bm.M(6.0f));
                                    }
                                }
                                vb9Var.s = J;
                                vb9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            ad0Var.q(znc.h(i12).f());
                            imageReceiver.S(znc.h(i12).f(), ad0Var, null);
                            imageReceiver.o0(bm.M(56.0f));
                            vb9Var.s = J;
                            vb9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        ndb ndbVar = (ndb) view;
                        int i14 = G.A;
                        bdb bdbVar = (bdb) G.H;
                        bq1 bq1Var = new bq1(this, G, b);
                        ndbVar.y = i14;
                        ndbVar.E = bq1Var;
                        ndbVar.e(bdbVar, false);
                        break;
                    case 24:
                        ((qk1) view).set((pk1) G.H);
                        break;
                    case 25:
                        rk1 rk1Var = (rk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        an anVar = rk1Var.b;
                        k0c k0cVar2 = rk1Var.a;
                        TextView textView4 = rk1Var.c;
                        TextView textView5 = rk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(wi6.M0(2131748017, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(wi6.M0(2131748020, null));
                                z = false;
                                ykcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                ykcVar = G;
                                textView5.setText(wi6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(wi6.M0(2131748021, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            ykcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(wi6.M0(2131748018, null));
                                    textView5.setText(wi6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = ykcVar;
                                break;
                            } else {
                                textView4.setText(wi6.M0(2131748019, null));
                                textView5.setText(wi6.Q(r4.from_date) + " - " + wi6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        r1c.X(textView5, z ? p0c.j7 : p0c.s6, k0cVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) rk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        anVar.setText(sk1.L(spannableStringBuilder3, anVar.getPaint(), 1.1f, bm.M(0.33f), false));
                        r1c.X(anVar, c < 0 ? p0c.k7 : p0c.f8, k0cVar2);
                        rk1Var.f = J;
                        rk1Var.setWillNotDraw(!J);
                        G = ykcVar;
                    case 27:
                        amb ambVar = (amb) view;
                        long j6 = ambVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            ambVar.d(false, true);
                            ambVar.set(G.H);
                            ambVar.f.setVisibility(8);
                            ambVar.h.setVisibility(0);
                            ambVar.c(G.e, z7);
                            ambVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        ambVar.d(false, true);
                        ambVar.set(G.H);
                        ambVar.f.setVisibility(8);
                        ambVar.h.setVisibility(0);
                        ambVar.c(G.e, z7);
                        ambVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            r1c.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            r1c.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((hmc) view).setHeight(G.A);
                        break;
                    case 29:
                        r51 r51Var = (r51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof s51) {
                            xxa xxaVar3 = r51Var.c;
                            j1b j1bVar = r51Var.b;
                            r51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((s51) obj6).a;
                            r51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            xxa xxaVar4 = r51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = r51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                x51[] x51VarArr = x51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                xxaVar4.l(str4, false);
                            } else {
                                xxaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(r51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = r51Var.f;
                            uz6.i(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = sy3.m(spannableStringBuilder4, j1bVar.getPaint().getFontMetricsInt(), false, null, 0);
                            fc7.M5(m, r51Var.f.entities, j1bVar.getPaint().getFontMetricsInt(), false);
                            j1bVar.setText(m);
                            int i15 = r51Var.f.views;
                            if (i15 == 0) {
                                xxaVar3.l(wi6.a0(null, null, 2131747824, new Object[0]), false);
                            } else {
                                xxaVar3.l(wi6.G(i15, "Clicks", new Object[0]), false);
                            }
                            xxaVar3.requestLayout();
                            r51Var.invalidate();
                            break;
                        }
                        break;
                    case xw7.S /* 30 */:
                        myb mybVar = (myb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        mybVar.b.l(charSequence14, false);
                        mybVar.a.setImageResource(i16);
                        mybVar.setDivider(J);
                        r1c.h(p0c.b5, this.P, mybVar);
                        break;
                    case 31:
                        ec5 ec5Var = (ec5) view;
                        if (!TextUtils.equals(ec5Var.getText(), G.m)) {
                            ec5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            ec5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        d69 d69Var = (d69) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = wi6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof cqc) {
                                }
                                d69Var.C0 = z8;
                                d69Var.D0 = r11;
                                d69Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                d69Var.x(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                d69Var.v(G.e, false);
                                d69Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof cqc) {
                            }
                            d69Var.C0 = z82;
                            d69Var.D0 = r11;
                            d69Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            d69Var.x(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            d69Var.v(G.e, false);
                            d69Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? moc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? bf2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!bf2.T(chat) || chat.megagroup) ? wi6.H(' ', "Members", chat.participants_count) : wi6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = moc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    cqc cqcVar = obj822 instanceof cqc ? (cqc) obj822 : null;
                                    d69Var.C0 = z822;
                                    d69Var.D0 = cqcVar;
                                    d69Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    d69Var.x(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    d69Var.v(G.e, false);
                                    d69Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof cqc) {
                            }
                            d69Var.C0 = z8222;
                            d69Var.D0 = cqcVar;
                            d69Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            d69Var.x(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            d69Var.v(G.e, false);
                            d69Var.M = J;
                        }
                        break;
                    case 33:
                        ii3 ii3Var = (ii3) view;
                        Object obj9 = G.H;
                        fc7 fc7Var4 = obj9 instanceof fc7 ? (fc7) obj9 : null;
                        ii3Var.s2 = J;
                        if (fc7Var4 != null) {
                            ii3Var.c0(fc7.E0(fc7Var4.k), fc7Var4, fc7Var4.k.date, false, false);
                            break;
                        } else {
                            ii3Var.c0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((po4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        dj2 dj2Var = (dj2) view;
                        dj2Var.setPad(G.i);
                        dj2Var.e(G.m, "", G.e, J, dj2Var.a == G.d);
                        dj2Var.a = G.d;
                        dj2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            cj2 cj2Var = dj2Var.w;
                            if (cj2Var != null) {
                                jo joVar3 = (jo) cj2Var.c;
                                joVar3.a();
                                joVar3.setText(charSequence16);
                                View view6 = cj2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(a73.h).start();
                                if (onClickListener != null) {
                                    cj2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        dj2 dj2Var2 = (dj2) view;
                        dj2Var2.setPad(G.i);
                        dj2Var2.setUserOrChat((TLObject) G.H);
                        dj2Var2.c(G.e, dj2Var2.a == G.d);
                        dj2Var2.a = G.d;
                        dj2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        jxb jxbVar = (jxb) view;
                        jxbVar.d(G.m.toString(), G.e, J, jxbVar.a == G.d);
                        jxbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = jxbVar.getCheckBox();
                        int i17 = G.A == 0 ? p0c.G6 : p0c.l7;
                        int i18 = p0c.H6;
                        int i19 = p0c.X5;
                        checkBox.d(i17, i18, i19, i19);
                        jxbVar.a = G.d;
                        jxbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                jxbVar.a(new pfc(G, jxbVar, (byte) 10), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = jxbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        jm5 jm5Var2 = (jm5) view;
                        jm5Var2.c(G.p, jm5Var2.a == G.d);
                        jm5Var2.a = G.d;
                        break;
                    case 43:
                        fzb fzbVar = (fzb) view;
                        fzbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                fzbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                fzbVar.b(charSequence17, J);
                            }
                        }
                        fzbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((id9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                xkc I = ykc.I(i4);
                if (I != null) {
                    I.b(cj9Var.a, G, J, this, bi9Var instanceof pmc ? (pmc) bi9Var : null);
                }
            }
            cqc cqcVar2 = G.G;
            if (cqcVar2 != null) {
                cqcVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public cj9 x(ViewGroup viewGroup, int i) {
        View hj9Var;
        View jm5Var;
        View jm5Var2;
        View iy7Var;
        int i2;
        jm5 jm5Var3;
        boolean z = this.n;
        int i3 = z ? p0c.b5 : p0c.X5;
        bi9 bi9Var = this.d;
        k0c k0cVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    hj9Var = new hj9(context);
                    hj9Var.setTag(-33024);
                    jm5Var = hj9Var;
                    break;
                case -4:
                case -1:
                    hj9Var = new y19(context, (byte) 19);
                    if (i == -4) {
                        hj9Var.setTag(-33024);
                    }
                    jm5Var = hj9Var;
                    break;
                case -3:
                    fmc fmcVar = new fmc(context);
                    fmcVar.a = 0;
                    jm5Var = fmcVar;
                    break;
                case -2:
                    jm5Var = new y19(context, (byte) 20);
                    break;
                case 0:
                    if (!z) {
                        jm5Var = new jm5(context, k0cVar);
                        break;
                    } else {
                        jm5Var = new jm5(this.e, p0c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    jm5Var2 = new jm5(this.e, p0c.A6, 17, 15, false, this.x);
                    jm5Var = jm5Var2;
                    break;
                case 2:
                    jm5Var = new rac(context, k0cVar);
                    break;
                case 3:
                    gxb gxbVar = new gxb(context, k0cVar);
                    gxbVar.setCompactLayout(this.s);
                    jm5Var = gxbVar;
                    break;
                case 4:
                case 9:
                    kxb kxbVar = new kxb(context, k0cVar);
                    if (i == 9) {
                        kxbVar.setDrawCheckRipple(true);
                        kxbVar.d(p0c.a6, p0c.I6, p0c.J6, p0c.K6, p0c.L6);
                        kxbVar.setTypeface(bm.o());
                        kxbVar.setHeight(56);
                    }
                    jm5Var = kxbVar;
                    break;
                case 5:
                case 6:
                    iy7Var = new iy7(21, 60, this.x, this.e, i == 6);
                    jm5Var = iy7Var;
                    break;
                case 7:
                case 8:
                default:
                    jm5Var = new wxb(context, k0cVar);
                    break;
                case 10:
                    wi3 wi3Var = new wi3(context);
                    wi3Var.f = 23;
                    TextView textView = new TextView(context);
                    wi3Var.b = textView;
                    r1c.X(textView, p0c.A6, null);
                    vu8.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((wi6.a0 ? 5 : 3) | 16);
                    boolean z2 = wi6.a0;
                    wi3Var.addView(textView, n6f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    wi3Var.c = textView2;
                    r1c.X(textView2, p0c.C6, null);
                    vu8.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((wi6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    wi3Var.addView(textView2, n6f.d(-2, -1.0f, (wi6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    wi3Var.d = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    r1c.O(radioButton, p0c.a7, p0c.b7, null);
                    wi3Var.addView(radioButton, n6f.d(22, 22.0f, (wi6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    wi3Var.b();
                    wi3Var.setHorizontalPadding(21);
                    jm5Var = wi3Var;
                    break;
                case 11:
                case 12:
                    wnc wncVar = new wnc(context, 6, i != 12 ? 0 : 3, false);
                    wncVar.setSelfAsSavedMessages(true);
                    jm5Var = wncVar;
                    break;
                case 13:
                    jm5Var2 = new wnc(6, 0, null, this.e, false, true);
                    jm5Var = jm5Var2;
                    break;
                case 14:
                    jm5Var = new rya(context, k0cVar);
                    break;
                case 15:
                    jm5Var = new tya(context, k0cVar);
                    break;
                case 16:
                    jm5Var = new wb9(k0cVar, context, this.N != null);
                    break;
                case 17:
                    jm5Var = new vb9(context, k0cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((k0c) null);
                    }
                    iy7Var = new ndb(this.e, this.f, i - 18, this.F, this.h);
                    jm5Var = iy7Var;
                    break;
                case 24:
                    jm5Var = new qk1(context, k0cVar);
                    break;
                case 25:
                    jm5Var = new rk1(context, k0cVar);
                    break;
                case 26:
                    jm5 jm5Var4 = new jm5(this.e, p0c.A6, 23, 20, 0, false, false, this.x);
                    jm5Var4.setTextSize(20.0f);
                    jm5Var3 = jm5Var4;
                    jm5Var = jm5Var3;
                    break;
                case 27:
                    amb ambVar = new amb(context, k0cVar);
                    ambVar.d(false, false);
                    jm5Var = ambVar;
                    break;
                case 28:
                    hj9Var = new hmc(context);
                    hj9Var.setTag(-33024);
                    jm5Var = hj9Var;
                    break;
                case 29:
                    jm5Var = new r51(context, k0cVar);
                    break;
                case xw7.S /* 30 */:
                    jm5Var = new myb(context, k0cVar);
                    break;
                case 31:
                    if (bi9Var != null && bi9Var.h1()) {
                        ec5 ec5Var = new ec5(28, k0cVar, context);
                        ec5Var.setNoBackground(true);
                        jm5Var = ec5Var;
                        break;
                    } else {
                        jm5Var = new ec5(context, k0cVar);
                        break;
                    }
                    break;
                case 32:
                    jm5Var = new d69(context, null);
                    break;
                case 33:
                    jm5Var = new ii3(context, true);
                    break;
                case 34:
                    po4 po4Var = new po4(context, k0cVar);
                    po4Var.setIsSingleCell(true);
                    jm5Var = po4Var;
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
                        dj2 dj2Var = new dj2(i2, 21, this.x, this.e, true);
                        dj2Var.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                        jm5Var3 = dj2Var;
                        jm5Var = jm5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    dj2 dj2Var2 = new dj2(i2, 21, this.x, this.e, true);
                    dj2Var2.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                    jm5Var3 = dj2Var2;
                    jm5Var = jm5Var3;
                case 38:
                    jm5Var = new vn2(context, k0cVar);
                    break;
                case 39:
                case 40:
                    jm5Var = new jxb(context);
                    break;
                case 42:
                    jm5Var3 = new jm5(this.e, p0c.F6, 21, 15, 0, false, true, this.x);
                    jm5Var = jm5Var3;
                    break;
                case 43:
                    jm5Var = new fzb(0, k0cVar, context);
                    break;
                case 44:
                    jm5Var = new id9(context, false);
                    break;
            }
        } else {
            xkc I = ykc.I(i);
            jm5Var = I != null ? I.d(context, bi9Var, this.f, k0cVar) : new View(context);
        }
        if (N(i)) {
            r1c.h(i3, this.P, jm5Var);
        }
        return new lh9(jm5Var);
    }

    @Override // gi9
    public void y(cj9 cj9Var) {
        R(cj9Var, this.O);
        P(cj9Var);
    }
}
