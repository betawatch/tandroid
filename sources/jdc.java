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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class jdc extends la {
    public of0 F;
    public gdc J;
    public gdc K;
    public int L;
    public boolean M;
    public ggc N;
    public boolean O;
    public final ra9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public ggc w;
    public final trb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final gd P = new gd(this, 5);

    public jdc(ra9 ra9Var, Context context, int i, int i2, boolean z, ggc ggcVar, trb trbVar) {
        this.d = ra9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = ggcVar;
        this.x = trbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        zbc G = acc.G(i);
        return G != null && G.g();
    }

    @Override // qa9
    public boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        acc G = G(ub9Var.b());
        if (i >= 10000) {
            zbc G2 = acc.G(i);
            if (G2 == null || !G2.f()) {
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
                gdc gdcVar = (gdc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(gdcVar.a, gdcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final acc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (acc) arrayList.get(i);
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
            gdc gdcVar = (gdc) arrayList.get(i2);
            if (i >= gdcVar.a && i <= gdcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return xrb.v0(i, this.x);
    }

    public final boolean J(int i) {
        acc G = G(i);
        acc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        gdc gdcVar = this.K;
        if (gdcVar != null) {
            gdcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        gdc gdcVar = new gdc();
        this.K = gdcVar;
        gdcVar.a = this.E.size();
        gdc gdcVar2 = this.K;
        gdcVar2.b = -1;
        this.I.add(gdcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        ra9 ra9Var = this.d;
        if (ra9Var != null && ra9Var.f1() && ra9Var.getSectionsDrawBackground()) {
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
            case lq7.S /* 30 */:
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
        ra9 ra9Var = this.d;
        if (ra9Var == null || !ra9Var.e0()) {
            Q(z);
        } else {
            ra9Var.post(new x68((byte) 24, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof qrb) {
            ((qrb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = vsb.b;
            if (N(ub9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? xrb.h5 : xrb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        ra9 ra9Var = this.d;
        if (ra9Var == null || !ra9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            ggc ggcVar = this.w;
            if (ggcVar != null) {
                ggcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ub9 ub9Var, boolean z) {
        if (ub9Var != null) {
            View view = ub9Var.a;
            int i = ub9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((k49) view).setReorder(z);
            } else {
                zbc G = acc.G(i);
                if (G != null) {
                    G.a(this.d, view, G(ub9Var.b()));
                }
            }
        }
    }

    public final void S() {
        ra9 ra9Var = this.d;
        if (ra9Var != null) {
            ArrayList arrayList = ra9Var.L2;
            if (arrayList == null) {
                ra9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gdc gdcVar = (gdc) obj;
                ra9Var.L2.add(Long.valueOf(hl.v2(gdcVar.a, gdcVar.b)));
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
        ggc ggcVar = this.w;
        if (ggcVar != null) {
            ggcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        gdc gdcVar = this.J;
        if (gdcVar != null) {
            gdcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            gdc gdcVar2 = this.J;
            if (gdcVar2.a == gdcVar2.b) {
                this.H.remove(gdcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        gdc gdcVar = new gdc();
        this.J = gdcVar;
        gdcVar.a = this.E.size() + (this.G ? 1 : 0);
        gdc gdcVar2 = this.J;
        gdcVar2.b = -1;
        this.H.add(gdcVar2);
    }

    @Override // xa9
    public final int b() {
        return this.E.size();
    }

    @Override // xa9
    public final int d(int i) {
        acc G = G(i);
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
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022f  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(ub9 ub9Var, int i) {
        String str;
        fpb fpbVar;
        ImageReceiver imageReceiver;
        long j;
        mp5 mp5Var;
        String str2;
        acc accVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        ra9 ra9Var = this.d;
        trb trbVar = this.x;
        acc G = G(i);
        acc G2 = G(i + 1);
        acc G3 = G(i - 1);
        if (G != null) {
            int i4 = ub9Var.f;
            View view = ub9Var.a;
            boolean J = J(i);
            P(ub9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        zb9 zb9Var = (zb9) view;
                        if (zb9Var.getChildCount() != (G.c == null ? 0 : 1) || zb9Var.getChildAt(0) != G.c) {
                            zb9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                hl.C2(view2);
                                zb9Var.addView(G.c, rwe.c(-1.0f, -1));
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
                                hl.C2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? rwe.c(G.A, -1) : rwe.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        fdc fdcVar = (fdc) view;
                        fdcVar.setMinusHeight(G.A);
                        fdcVar.setMinusPadding(uxd.a(G.z, 1));
                        if (fdcVar.getChildCount() != (G.c == null ? 0 : 1) || fdcVar.getChildAt(0) != G.c) {
                            fdcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                hl.C2(view4);
                                fdcVar.addView(G.c, rwe.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        oh5 oh5Var = (oh5) view;
                        oh5Var.setText(G.m);
                        oh5Var.b(G.g);
                        break;
                    case 2:
                        n1c n1cVar = (n1c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                n1cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            n1cVar.getClass();
                            qu6.d0(wec.t0).f2(n1cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            n1cVar.setEmojiStatic(i5);
                        } else {
                            n1cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            n1cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            n1cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        pob pobVar = (pob) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            pobVar.x = pobVar.getDefaultImageLeft();
                            pobVar.s = pobVar.c(false);
                            xpa xpaVar = pobVar.a;
                            xpaVar.l(charSequence4, false);
                            xpaVar.i(null);
                            in inVar = pobVar.c;
                            pobVar.R = null;
                            inVar.c(null, false, true);
                            pobVar.h.setVisibility(8);
                            inVar.setVisibility(8);
                            pobVar.d.setVisibility(8);
                            s59 s59Var = pobVar.e;
                            s59Var.setVisibility(8);
                            s59Var.setPadding(0, hl.M(7.0f), 0, 0);
                            pobVar.r = J;
                            pobVar.setWillNotDraw(!J);
                            Switch r0 = pobVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            pobVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            pobVar.x = pobVar.getDefaultImageLeft();
                            pobVar.s = pobVar.c(false);
                            xpa xpaVar2 = pobVar.a;
                            xpaVar2.l(charSequence5, false);
                            xpaVar2.i(null);
                            in inVar2 = pobVar.c;
                            pobVar.R = null;
                            inVar2.c(null, false, true);
                            pobVar.h.setVisibility(8);
                            inVar2.setVisibility(8);
                            pobVar.d.setVisibility(8);
                            s59 s59Var2 = pobVar.e;
                            s59Var2.setVisibility(8);
                            s59Var2.setPadding(0, hl.M(7.0f), 0, 0);
                            pobVar.r = J;
                            pobVar.setWillNotDraw(!J);
                            Switch r02 = pobVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            pobVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    pobVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        pobVar.k(charSequence6, J);
                                    } else {
                                        pobVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                pobVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    pobVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    pobVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = xrb.q6;
                            pobVar.g(i9, i9);
                        } else if (G.s) {
                            pobVar.g(xrb.q7, xrb.p7);
                        } else {
                            pobVar.g(xrb.m6, xrb.G6);
                        }
                        pobVar.h(45, G.u, true);
                        pobVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        tob tobVar = (tob) view;
                        if (tobVar.b == G.d) {
                            tobVar.setChecked(G.e);
                        }
                        tobVar.e(null, G.g);
                        tobVar.f(G.m, G.e, J);
                        tobVar.b = G.d;
                        if (i4 == 9) {
                            vsb.h(G.e ? xrb.f6 : xrb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        wr7 wr7Var = (wr7) view;
                        CharSequence charSequence9 = G.n;
                        wr7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((wr7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            fpb fpbVar2 = (fpb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                fpbVar2.setFixedSize(i4 == 8 ? lq7.w3 : 12);
                                fpbVar2.setText("");
                            } else {
                                fpbVar2.setFixedSize(0);
                                fpbVar2.setText(G.m);
                            }
                            if (G.r) {
                                fpbVar2.setTextGravity(17);
                                fpbVar2.getTextView().setWidth(Math.min(ni5.a(fpbVar2.getText(), fpbVar2.getTextView().getPaint()), hl.q.x - hl.M(60.0f)));
                                fpbVar2.getTextView().setPadding(0, hl.M(17.0f), 0, hl.M(17.0f));
                                fpbVar = fpbVar2;
                            } else {
                                fpbVar2.setTextGravity(8388611);
                                fpbVar2.getTextView().setMinWidth(0);
                                fpbVar2.getTextView().setMaxWidth(hl.q.x);
                                fpbVar2.getTextView().setPadding(0, hl.M(10.0f), 0, hl.M(17.0f));
                                fpbVar = fpbVar2;
                            }
                        } else if (i4 == 38) {
                            vl2 vl2Var = (vl2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            vl2Var.a.setText(charSequence10);
                            View view5 = vl2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(v43.h).start();
                            if (G.r) {
                                vl2Var.setColor(xrb.q6);
                                fpbVar = vl2Var;
                            } else if (G.s) {
                                vl2Var.setColor(xrb.p7);
                                fpbVar = vl2Var;
                            } else {
                                vl2Var.setColor(xrb.G6);
                                fpbVar = vl2Var;
                            }
                        } else {
                            fpbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!ra9Var.f1()) {
                            Drawable V0 = xrb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, xrb.v0(xrb.b7, trbVar));
                            if (!this.n) {
                                fpbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = xrb.i5;
                                fpbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == xrb.v0(i10, trbVar) ? new idc(i10, trbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            fpbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        og3 og3Var = (og3) view;
                        int i11 = og3Var.a;
                        TextView textView = og3Var.b;
                        TextView textView2 = og3Var.c;
                        RadioButton radioButton = og3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            og3Var.a(G.g, true);
                        } else {
                            og3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            og3Var.e = J;
                            og3Var.b();
                            og3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            og3Var.e = J;
                            og3Var.b();
                            og3Var.setWillNotDraw(!J);
                        }
                        og3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        tec tecVar = (tec) view;
                        tecVar.g(i3, G, J);
                        if (i4 == 12) {
                            tecVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        tec tecVar2 = (tec) view;
                        tecVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        tecVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        tecVar2.setAddButtonVisible(!G.e);
                        tecVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        uqa uqaVar = (uqa) view;
                        uqaVar.b(G.A, null, G.q);
                        uqaVar.setMinAllowedIndex((int) G.C);
                        uqaVar.setCallback(new dxb(G, (byte) 4));
                        break;
                    case 15:
                        wqa wqaVar = (wqa) view;
                        wqaVar.d(G.A, (vqa) G.H, G.D);
                        wqaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        k49 k49Var = (k49) view;
                        k49Var.d.a(G.e, false);
                        k49Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof o49) {
                            k49Var.a((o49) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        j49 j49Var = (j49) view;
                        j49Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof o49) {
                            o49 o49Var = (o49) obj4;
                            rb0 rb0Var = j49Var.a;
                            int[] iArr = j49Var.r;
                            TextView textView3 = j49Var.d;
                            ImageReceiver imageReceiver2 = j49Var.b;
                            int i12 = wec.t0;
                            j49Var.c.setText(ef7.s1(i12).A1(wec.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            a77 a77Var = o49Var.e;
                            if (a77Var != null) {
                                spannableStringBuilder.append(bw3.m(a77Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (o49Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = hl.q.x - hl.M(80.0f);
                                int a = o49Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + hl.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia m1 = a77.m1(o49Var.e);
                            if (m1 != null) {
                                TLRPC.Photo photo = m1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = zc4.x(photo.sizes, hl.M(36.0f), true, null, true);
                                    mp5 f = mp5.f(x, m1.photo);
                                    a77 a77Var2 = o49Var.e;
                                    imageReceiver2.c0(f, "36_36", a77Var2.I1, x == null ? 0L : x.size, null, a77Var2, 0);
                                    imageReceiver2.q0(hl.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = m1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = zc4.x(document2.thumbs, hl.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = m1.document;
                                        if (x2 == null) {
                                            mp5 b2 = mp5.b(document3);
                                            j = m1.document.size;
                                            str2 = "g";
                                            mp5Var = b2;
                                        } else {
                                            mp5 f2 = mp5.f(x2, document3);
                                            j = x2.size;
                                            mp5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        a77 a77Var3 = o49Var.e;
                                        imageReceiver3.c0(mp5Var, str2, a77Var3.I1, j5, null, a77Var3, 0);
                                        imageReceiver3.q0(hl.M(6.0f));
                                    }
                                }
                                j49Var.s = J;
                                j49Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            rb0Var.q(wec.h(i12).f());
                            imageReceiver.U(wec.h(i12).f(), rb0Var, null);
                            imageReceiver.q0(hl.M(56.0f));
                            j49Var.s = J;
                            j49Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        o5b o5bVar = (o5b) view;
                        int i14 = G.A;
                        c5b c5bVar = (c5b) G.H;
                        xo1 xo1Var = new xo1(this, G, b);
                        o5bVar.y = i14;
                        o5bVar.E = xo1Var;
                        o5bVar.e(c5bVar, false);
                        break;
                    case 24:
                        ((ij1) view).set((hj1) G.H);
                        break;
                    case 25:
                        jj1 jj1Var = (jj1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        gm gmVar = jj1Var.b;
                        trb trbVar2 = jj1Var.a;
                        TextView textView4 = jj1Var.c;
                        TextView textView5 = jj1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(xd6.M0(2131748101, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(xd6.M0(2131748104, null));
                                z = false;
                                accVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                accVar = G;
                                textView5.setText(xd6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(xd6.M0(2131748105, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            accVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(xd6.M0(2131748102, null));
                                    textView5.setText(xd6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = accVar;
                                break;
                            } else {
                                textView4.setText(xd6.M0(2131748103, null));
                                textView5.setText(xd6.Q(r4.from_date) + " - " + xd6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        vsb.X(textView5, z ? xrb.p7 : xrb.y6, trbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) jj1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        gmVar.setText(kj1.L(spannableStringBuilder3, gmVar.getPaint(), 1.1f, hl.M(0.33f), false));
                        vsb.X(gmVar, c < 0 ? xrb.q7 : xrb.l8, trbVar2);
                        jj1Var.f = J;
                        jj1Var.setWillNotDraw(!J);
                        G = accVar;
                    case 27:
                        tdb tdbVar = (tdb) view;
                        long j6 = tdbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            tdbVar.d(false, true);
                            tdbVar.set(G.H);
                            tdbVar.f.setVisibility(8);
                            tdbVar.h.setVisibility(0);
                            tdbVar.c(G.e, z7);
                            tdbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        tdbVar.d(false, true);
                        tdbVar.set(G.H);
                        tdbVar.f.setVisibility(8);
                        tdbVar.h.setVisibility(0);
                        tdbVar.c(G.e, z7);
                        tdbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            vsb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            vsb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((hdc) view).setHeight(G.A);
                        break;
                    case 29:
                        m41 m41Var = (m41) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof n41) {
                            xpa xpaVar3 = m41Var.c;
                            nta ntaVar = m41Var.b;
                            m41Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((n41) obj6).a;
                            m41Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            xpa xpaVar4 = m41Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = m41Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                s41[] s41VarArr = s41.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                xpaVar4.l(str4, false);
                            } else {
                                xpaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(m41Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = m41Var.f;
                            qu6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = bw3.m(spannableStringBuilder4, ntaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            a77.A5(m, m41Var.f.entities, ntaVar.getPaint().getFontMetricsInt(), false);
                            ntaVar.setText(m);
                            int i15 = m41Var.f.views;
                            if (i15 == 0) {
                                xpaVar3.l(xd6.a0(null, null, 2131747950, new Object[0]), false);
                            } else {
                                xpaVar3.l(xd6.G(i15, "Clicks", new Object[0]), false);
                            }
                            xpaVar3.requestLayout();
                            m41Var.invalidate();
                            break;
                        }
                        break;
                    case lq7.S /* 30 */:
                        upb upbVar = (upb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        upbVar.b.l(charSequence14, false);
                        upbVar.a.setImageResource(i16);
                        upbVar.setDivider(J);
                        vsb.h(xrb.h5, this.P, upbVar);
                        break;
                    case 31:
                        p75 p75Var = (p75) view;
                        if (!TextUtils.equals(p75Var.getText(), G.m)) {
                            p75Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            p75Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        qy8 qy8Var = (qy8) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = xd6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof ngc) {
                                }
                                qy8Var.D0 = z8;
                                qy8Var.E0 = r11;
                                qy8Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                qy8Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                qy8Var.y(G.e, false);
                                qy8Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof ngc) {
                            }
                            qy8Var.D0 = z82;
                            qy8Var.E0 = r11;
                            qy8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            qy8Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            qy8Var.y(G.e, false);
                            qy8Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? jfc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? gd2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!gd2.T(chat) || chat.megagroup) ? xd6.H(' ', "Members", chat.participants_count) : xd6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = jfc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    ngc ngcVar = obj822 instanceof ngc ? (ngc) obj822 : null;
                                    qy8Var.D0 = z822;
                                    qy8Var.E0 = ngcVar;
                                    qy8Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    qy8Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    qy8Var.y(G.e, false);
                                    qy8Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof ngc) {
                            }
                            qy8Var.D0 = z8222;
                            qy8Var.E0 = ngcVar;
                            qy8Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            qy8Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            qy8Var.y(G.e, false);
                            qy8Var.N = J;
                        }
                        break;
                    case 33:
                        ag3 ag3Var = (ag3) view;
                        Object obj9 = G.H;
                        a77 a77Var4 = obj9 instanceof a77 ? (a77) obj9 : null;
                        ag3Var.t2 = J;
                        if (a77Var4 != null) {
                            ag3Var.f0(a77.B0(a77Var4.k), a77Var4, a77Var4.k.date, false, false);
                            break;
                        } else {
                            ag3Var.f0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((ul4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ch2 ch2Var = (ch2) view;
                        ch2Var.setPad(G.i);
                        ch2Var.e(G.m, "", G.e, J, ch2Var.a == G.d);
                        ch2Var.a = G.d;
                        ch2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            bh2 bh2Var = ch2Var.w;
                            if (bh2Var != null) {
                                in inVar3 = (in) bh2Var.c;
                                inVar3.a();
                                inVar3.setText(charSequence16);
                                View view6 = bh2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(v43.h).start();
                                if (onClickListener != null) {
                                    bh2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ch2 ch2Var2 = (ch2) view;
                        ch2Var2.setPad(G.i);
                        ch2Var2.setUserOrChat((TLObject) G.H);
                        ch2Var2.c(G.e, ch2Var2.a == G.d);
                        ch2Var2.a = G.d;
                        ch2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        sob sobVar = (sob) view;
                        sobVar.d(G.m.toString(), G.e, J, sobVar.a == G.d);
                        sobVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = sobVar.getCheckBox();
                        int i17 = G.A == 0 ? xrb.M6 : xrb.r7;
                        int i18 = xrb.N6;
                        int i19 = xrb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        sobVar.a = G.d;
                        sobVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                sobVar.a(new sac(G, sobVar, (byte) 6), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = sobVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        oh5 oh5Var2 = (oh5) view;
                        oh5Var2.c(G.p, oh5Var2.a == G.d);
                        oh5Var2.a = G.d;
                        break;
                    case 43:
                        oqb oqbVar = (oqb) view;
                        oqbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                oqbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                oqbVar.b(charSequence17, J);
                            }
                        }
                        oqbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((v59) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                zbc G4 = acc.G(i4);
                if (G4 != null) {
                    G4.b(ub9Var.a, G, J, this, ra9Var instanceof odc ? (odc) ra9Var : null);
                }
            }
            ngc ngcVar2 = G.G;
            if (ngcVar2 != null) {
                ngcVar2.a(view);
            }
        }
    }

    @Override // xa9
    public ub9 x(ViewGroup viewGroup, int i) {
        View zb9Var;
        View oh5Var;
        View oh5Var2;
        tob tobVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? xrb.h5 : xrb.d6;
        ra9 ra9Var = this.d;
        trb trbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    zb9Var = new zb9(context);
                    zb9Var.setTag(-33024);
                    oh5Var = zb9Var;
                    break;
                case -4:
                case -1:
                    zb9Var = new xu8(context, (byte) 20);
                    if (i == -4) {
                        zb9Var.setTag(-33024);
                    }
                    oh5Var = zb9Var;
                    break;
                case -3:
                    fdc fdcVar = new fdc(context);
                    fdcVar.a = 0;
                    oh5Var = fdcVar;
                    break;
                case -2:
                    oh5Var = new xu8(context, b);
                    break;
                case 0:
                    if (!z) {
                        oh5Var = new oh5(context, trbVar);
                        break;
                    } else {
                        oh5Var = new oh5(this.e, xrb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    oh5Var2 = new oh5(this.e, xrb.G6, 17, 15, false, this.x);
                    oh5Var = oh5Var2;
                    break;
                case 2:
                    oh5Var = new n1c(context, trbVar);
                    break;
                case 3:
                    pob pobVar = new pob(context, trbVar);
                    pobVar.setCompactLayout(this.s);
                    oh5Var = pobVar;
                    break;
                case 4:
                case 9:
                    tob tobVar2 = new tob(context, trbVar);
                    if (i == 9) {
                        tobVar2.setDrawCheckRipple(true);
                        tobVar = tobVar2;
                        tobVar.d(xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
                        tobVar.setTypeface(hl.o());
                        tobVar.setHeight(56);
                    } else {
                        tobVar = tobVar2;
                    }
                    oh5Var = tobVar;
                    break;
                case 5:
                case 6:
                    oh5Var = new wr7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    oh5Var = new fpb(context, trbVar);
                    break;
                case 10:
                    og3 og3Var = new og3(context);
                    og3Var.f = 23;
                    TextView textView = new TextView(context);
                    og3Var.b = textView;
                    vsb.X(textView, xrb.G6, null);
                    tn8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((xd6.a0 ? 5 : 3) | 16);
                    boolean z2 = xd6.a0;
                    og3Var.addView(textView, rwe.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    og3Var.c = textView2;
                    vsb.X(textView2, xrb.I6, null);
                    tn8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((xd6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    og3Var.addView(textView2, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    og3Var.d = radioButton;
                    radioButton.setSize(hl.M(20.0f));
                    vsb.O(radioButton, xrb.g7, xrb.h7, null);
                    og3Var.addView(radioButton, rwe.d(22, 22.0f, (xd6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    og3Var.b();
                    og3Var.setHorizontalPadding(21);
                    oh5Var = og3Var;
                    break;
                case 11:
                case 12:
                    tec tecVar = new tec(context, 6, i != 12 ? 0 : 3, false);
                    tecVar.setSelfAsSavedMessages(true);
                    oh5Var = tecVar;
                    break;
                case 13:
                    oh5Var2 = new tec(6, 0, null, this.e, false, true);
                    oh5Var = oh5Var2;
                    break;
                case 14:
                    oh5Var = new uqa(context, trbVar);
                    break;
                case 15:
                    oh5Var = new wqa(context, trbVar);
                    break;
                case 16:
                    oh5Var = new k49(trbVar, context, this.N != null);
                    break;
                case 17:
                    oh5Var = new j49(context, trbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new of0((trb) null);
                    }
                    view = new o5b(this.e, this.f, i - 18, this.F, this.h);
                    oh5Var = view;
                    break;
                case 24:
                    oh5Var = new ij1(context, trbVar);
                    break;
                case 25:
                    oh5Var = new jj1(context, trbVar);
                    break;
                case 26:
                    oh5 oh5Var3 = new oh5(this.e, xrb.G6, 23, 20, 0, false, false, this.x);
                    oh5Var3.setTextSize(20.0f);
                    oh5Var = oh5Var3;
                    break;
                case 27:
                    tdb tdbVar = new tdb(context, trbVar);
                    tdbVar.d(false, false);
                    oh5Var = tdbVar;
                    break;
                case 28:
                    zb9Var = new hdc(context);
                    zb9Var.setTag(-33024);
                    oh5Var = zb9Var;
                    break;
                case 29:
                    oh5Var = new m41(context, trbVar);
                    break;
                case lq7.S /* 30 */:
                    oh5Var = new upb(context, trbVar);
                    break;
                case 31:
                    if (ra9Var != null && ra9Var.f1()) {
                        p75 p75Var = new p75(28, trbVar, context);
                        p75Var.setNoBackground(true);
                        oh5Var = p75Var;
                        break;
                    } else {
                        oh5Var = new p75(context, trbVar);
                        break;
                    }
                case 32:
                    oh5Var = new qy8(context, null);
                    break;
                case 33:
                    oh5Var = new ag3(context, true);
                    break;
                case 34:
                    ul4 ul4Var = new ul4(context, trbVar);
                    ul4Var.setIsSingleCell(true);
                    oh5Var = ul4Var;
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
                        ch2 ch2Var = new ch2(this.e, i2, 21, true, this.x);
                        ch2Var.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                        view = ch2Var;
                        oh5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ch2 ch2Var2 = new ch2(this.e, i2, 21, true, this.x);
                    ch2Var2.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                    view = ch2Var2;
                    oh5Var = view;
                case 38:
                    oh5Var = new vl2(context, trbVar);
                    break;
                case 39:
                case 40:
                    oh5Var = new sob(context);
                    break;
                case 42:
                    oh5Var = new oh5(this.e, xrb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    oh5Var = new oqb(0, trbVar, context);
                    break;
                case 44:
                    oh5Var = new v59(context, false);
                    break;
            }
        } else {
            zbc G = acc.G(i);
            oh5Var = G != null ? G.d(context, ra9Var, this.f, trbVar) : new View(context);
        }
        if (N(i)) {
            vsb.h(i3, this.P, oh5Var);
        }
        return new ba9(oh5Var);
    }

    @Override // xa9
    public void y(ub9 ub9Var) {
        R(ub9Var, this.O);
        P(ub9Var);
    }
}
