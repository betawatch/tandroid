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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public class lfc extends la {
    public mg0 F;
    public ifc J;
    public ifc K;
    public int L;
    public boolean M;
    public jic N;
    public boolean O;
    public final mc9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public jic w;
    public final stb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final od P = new od(this, 5);

    public lfc(mc9 mc9Var, Context context, int i, int i2, boolean z, jic jicVar, stb stbVar) {
        this.d = mc9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = jicVar;
        this.x = stbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        bec H = cec.H(i);
        return H != null && H.g();
    }

    @Override // lc9
    public boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        cec G = G(pd9Var.b());
        if (i >= 10000) {
            bec H = cec.H(i);
            if (H == null || !H.f()) {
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
                ifc ifcVar = (ifc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ifcVar.a, ifcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final cec G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (cec) arrayList.get(i);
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
            ifc ifcVar = (ifc) arrayList.get(i2);
            if (i >= ifcVar.a && i <= ifcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return wtb.v0(i, this.x);
    }

    public final boolean J(int i) {
        cec G = G(i);
        cec G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        ifc ifcVar = this.K;
        if (ifcVar != null) {
            ifcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ifc ifcVar = new ifc();
        this.K = ifcVar;
        ifcVar.a = this.E.size();
        ifc ifcVar2 = this.K;
        ifcVar2.b = -1;
        this.I.add(ifcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        mc9 mc9Var = this.d;
        if (mc9Var != null && mc9Var.g1() && mc9Var.getSectionsDrawBackground()) {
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
            case es7.S /* 30 */:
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
        mc9 mc9Var = this.d;
        if (mc9Var == null || !mc9Var.e0()) {
            Q(z);
        } else {
            mc9Var.post(new r88((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ptb) {
            ((ptb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = uub.b;
            if (N(pd9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? wtb.h5 : wtb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        mc9 mc9Var = this.d;
        if (mc9Var == null || !mc9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            jic jicVar = this.w;
            if (jicVar != null) {
                jicVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(pd9 pd9Var, boolean z) {
        if (pd9Var != null) {
            View view = pd9Var.a;
            int i = pd9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((g69) view).setReorder(z);
            } else {
                bec H = cec.H(i);
                if (H != null) {
                    H.a(this.d, view, G(pd9Var.b()));
                }
            }
        }
    }

    public final void S() {
        mc9 mc9Var = this.d;
        if (mc9Var != null) {
            ArrayList arrayList = mc9Var.L2;
            if (arrayList == null) {
                mc9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ifc ifcVar = (ifc) obj;
                mc9Var.L2.add(Long.valueOf(pl.w2(ifcVar.a, ifcVar.b)));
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
        jic jicVar = this.w;
        if (jicVar != null) {
            jicVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ifc ifcVar = this.J;
        if (ifcVar != null) {
            ifcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ifc ifcVar2 = this.J;
            if (ifcVar2.a == ifcVar2.b) {
                this.H.remove(ifcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ifc ifcVar = new ifc();
        this.J = ifcVar;
        ifcVar.a = this.E.size() + (this.G ? 1 : 0);
        ifc ifcVar2 = this.J;
        ifcVar2.b = -1;
        this.H.add(ifcVar2);
    }

    @Override // sc9
    public final int b() {
        return this.E.size();
    }

    @Override // sc9
    public final int d(int i) {
        cec G = G(i);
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
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(pd9 pd9Var, int i) {
        String str;
        grb grbVar;
        ImageReceiver imageReceiver;
        long j;
        er5 er5Var;
        String str2;
        cec cecVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        mc9 mc9Var = this.d;
        stb stbVar = this.x;
        cec G = G(i);
        cec G2 = G(i + 1);
        cec G3 = G(i - 1);
        if (G != null) {
            int i4 = pd9Var.f;
            View view = pd9Var.a;
            boolean J = J(i);
            P(pd9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        ud9 ud9Var = (ud9) view;
                        if (ud9Var.getChildCount() != (G.c == null ? 0 : 1) || ud9Var.getChildAt(0) != G.c) {
                            ud9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                pl.D2(view2);
                                ud9Var.addView(G.c, sye.c(-1.0f, -1));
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
                                pl.D2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? sye.c(G.A, -1) : sye.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        hfc hfcVar = (hfc) view;
                        hfcVar.setMinusHeight(G.A);
                        hfcVar.setMinusPadding(a0e.a(G.z, 1));
                        if (hfcVar.getChildCount() != (G.c == null ? 0 : 1) || hfcVar.getChildAt(0) != G.c) {
                            hfcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                pl.D2(view4);
                                hfcVar.addView(G.c, sye.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        hj5 hj5Var = (hj5) view;
                        hj5Var.setText(G.m);
                        hj5Var.b(G.g);
                        break;
                    case 2:
                        p3c p3cVar = (p3c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                p3cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            p3cVar.getClass();
                            iw6.d0(ygc.t0).f2(p3cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            p3cVar.setEmojiStatic(i5);
                        } else {
                            p3cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            p3cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            p3cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        qqb qqbVar = (qqb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            qqbVar.x = qqbVar.getDefaultImageLeft();
                            qqbVar.s = qqbVar.c(false);
                            ura uraVar = qqbVar.a;
                            uraVar.l(charSequence4, false);
                            uraVar.i(null);
                            vn vnVar = qqbVar.c;
                            qqbVar.R = null;
                            vnVar.c(null, false, true);
                            qqbVar.h.setVisibility(8);
                            vnVar.setVisibility(8);
                            qqbVar.d.setVisibility(8);
                            o79 o79Var = qqbVar.e;
                            o79Var.setVisibility(8);
                            o79Var.setPadding(0, pl.M(7.0f), 0, 0);
                            qqbVar.r = J;
                            qqbVar.setWillNotDraw(!J);
                            Switch r0 = qqbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            qqbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            qqbVar.x = qqbVar.getDefaultImageLeft();
                            qqbVar.s = qqbVar.c(false);
                            ura uraVar2 = qqbVar.a;
                            uraVar2.l(charSequence5, false);
                            uraVar2.i(null);
                            vn vnVar2 = qqbVar.c;
                            qqbVar.R = null;
                            vnVar2.c(null, false, true);
                            qqbVar.h.setVisibility(8);
                            vnVar2.setVisibility(8);
                            qqbVar.d.setVisibility(8);
                            o79 o79Var2 = qqbVar.e;
                            o79Var2.setVisibility(8);
                            o79Var2.setPadding(0, pl.M(7.0f), 0, 0);
                            qqbVar.r = J;
                            qqbVar.setWillNotDraw(!J);
                            Switch r02 = qqbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            qqbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    qqbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        qqbVar.k(charSequence6, J);
                                    } else {
                                        qqbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                qqbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    qqbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    qqbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = wtb.q6;
                            qqbVar.g(i9, i9);
                        } else if (G.s) {
                            qqbVar.g(wtb.q7, wtb.p7);
                        } else {
                            qqbVar.g(wtb.m6, wtb.G6);
                        }
                        qqbVar.h(45, G.u, true);
                        qqbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        uqb uqbVar = (uqb) view;
                        if (uqbVar.b == G.d) {
                            uqbVar.setChecked(G.e);
                        }
                        uqbVar.e(null, G.g);
                        uqbVar.f(G.m, G.e, J);
                        uqbVar.b = G.d;
                        if (i4 == 9) {
                            uub.h(G.e ? wtb.f6 : wtb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        qt7 qt7Var = (qt7) view;
                        CharSequence charSequence9 = G.n;
                        qt7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((qt7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            grb grbVar2 = (grb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                grbVar2.setFixedSize(i4 == 8 ? es7.w3 : 12);
                                grbVar2.setText("");
                            } else {
                                grbVar2.setFixedSize(0);
                                grbVar2.setText(G.m);
                            }
                            if (G.r) {
                                grbVar2.setTextGravity(17);
                                grbVar2.getTextView().setWidth(Math.min(gk5.a(grbVar2.getText(), grbVar2.getTextView().getPaint()), pl.q.x - pl.M(60.0f)));
                                grbVar2.getTextView().setPadding(0, pl.M(17.0f), 0, pl.M(17.0f));
                                grbVar = grbVar2;
                            } else {
                                grbVar2.setTextGravity(8388611);
                                grbVar2.getTextView().setMinWidth(0);
                                grbVar2.getTextView().setMaxWidth(pl.q.x);
                                grbVar2.getTextView().setPadding(0, pl.M(10.0f), 0, pl.M(17.0f));
                                grbVar = grbVar2;
                            }
                        } else if (i4 == 38) {
                            dn2 dn2Var = (dn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            dn2Var.a.setText(charSequence10);
                            View view5 = dn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k63.h).start();
                            if (G.r) {
                                dn2Var.setColor(wtb.q6);
                                grbVar = dn2Var;
                            } else if (G.s) {
                                dn2Var.setColor(wtb.p7);
                                grbVar = dn2Var;
                            } else {
                                dn2Var.setColor(wtb.G6);
                                grbVar = dn2Var;
                            }
                        } else {
                            grbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!mc9Var.g1()) {
                            Drawable V0 = wtb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, wtb.v0(wtb.b7, stbVar));
                            if (!this.n) {
                                grbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = wtb.i5;
                                grbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == wtb.v0(i10, stbVar) ? new kfc(i10, stbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            grbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        bi3 bi3Var = (bi3) view;
                        int i11 = bi3Var.a;
                        TextView textView = bi3Var.b;
                        TextView textView2 = bi3Var.c;
                        RadioButton radioButton = bi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            bi3Var.a(G.g, true);
                        } else {
                            bi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            bi3Var.e = J;
                            bi3Var.b();
                            bi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            bi3Var.e = J;
                            bi3Var.b();
                            bi3Var.setWillNotDraw(!J);
                        }
                        bi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        vgc vgcVar = (vgc) view;
                        vgcVar.g(i3, G, J);
                        if (i4 == 12) {
                            vgcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        vgc vgcVar2 = (vgc) view;
                        vgcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        vgcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        vgcVar2.setAddButtonVisible(!G.e);
                        vgcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        ssa ssaVar = (ssa) view;
                        ssaVar.b(G.A, null, G.q);
                        ssaVar.setMinAllowedIndex((int) G.C);
                        ssaVar.setCallback(new dzb(G, (byte) 4));
                        break;
                    case 15:
                        usa usaVar = (usa) view;
                        usaVar.d(G.A, (tsa) G.H, G.D);
                        usaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        g69 g69Var = (g69) view;
                        g69Var.d.a(G.e, false);
                        g69Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof k69) {
                            g69Var.a((k69) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        f69 f69Var = (f69) view;
                        f69Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof k69) {
                            k69 k69Var = (k69) obj4;
                            pc0 pc0Var = f69Var.a;
                            int[] iArr = f69Var.r;
                            TextView textView3 = f69Var.d;
                            ImageReceiver imageReceiver2 = f69Var.b;
                            int i12 = ygc.t0;
                            f69Var.c.setText(ah7.s1(i12).A1(ygc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            u87 u87Var = k69Var.e;
                            if (u87Var != null) {
                                spannableStringBuilder.append(tx3.m(u87Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (k69Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = pl.q.x - pl.M(80.0f);
                                int a = k69Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + pl.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = u87.n1(k69Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = qe4.x(photo.sizes, pl.M(36.0f), true, null, true);
                                    er5 f = er5.f(x, n1.photo);
                                    u87 u87Var2 = k69Var.e;
                                    imageReceiver2.c0(f, "36_36", u87Var2.I1, x == null ? 0L : x.size, null, u87Var2, 0);
                                    imageReceiver2.q0(pl.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = qe4.x(document2.thumbs, pl.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            er5 b2 = er5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            er5Var = b2;
                                        } else {
                                            er5 f2 = er5.f(x2, document3);
                                            j = x2.size;
                                            er5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        u87 u87Var3 = k69Var.e;
                                        imageReceiver3.c0(er5Var, str2, u87Var3.I1, j5, null, u87Var3, 0);
                                        imageReceiver3.q0(pl.M(6.0f));
                                    }
                                }
                                f69Var.s = J;
                                f69Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            pc0Var.q(ygc.h(i12).f());
                            imageReceiver.U(ygc.h(i12).f(), pc0Var, null);
                            imageReceiver.q0(pl.M(56.0f));
                            f69Var.s = J;
                            f69Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        n7b n7bVar = (n7b) view;
                        int i14 = G.A;
                        b7b b7bVar = (b7b) G.H;
                        yp1 yp1Var = new yp1(this, G, b);
                        n7bVar.y = i14;
                        n7bVar.E = yp1Var;
                        n7bVar.e(b7bVar, false);
                        break;
                    case 24:
                        ((ik1) view).set((hk1) G.H);
                        break;
                    case 25:
                        jk1 jk1Var = (jk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        om omVar = jk1Var.b;
                        stb stbVar2 = jk1Var.a;
                        TextView textView4 = jk1Var.c;
                        TextView textView5 = jk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(qf6.M0(2131748098, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(qf6.M0(2131748101, null));
                                z = false;
                                cecVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                cecVar = G;
                                textView5.setText(qf6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(qf6.M0(2131748102, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            cecVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(qf6.M0(2131748099, null));
                                    textView5.setText(qf6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = cecVar;
                                break;
                            } else {
                                textView4.setText(qf6.M0(2131748100, null));
                                textView5.setText(qf6.Q(r4.from_date) + " - " + qf6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        uub.X(textView5, z ? wtb.p7 : wtb.y6, stbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) jk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        omVar.setText(kk1.L(spannableStringBuilder3, omVar.getPaint(), 1.1f, pl.M(0.33f), false));
                        uub.X(omVar, c < 0 ? wtb.q7 : wtb.l8, stbVar2);
                        jk1Var.f = J;
                        jk1Var.setWillNotDraw(!J);
                        G = cecVar;
                    case 27:
                        rfb rfbVar = (rfb) view;
                        long j6 = rfbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            rfbVar.d(false, true);
                            rfbVar.set(G.H);
                            rfbVar.f.setVisibility(8);
                            rfbVar.h.setVisibility(0);
                            rfbVar.c(G.e, z7);
                            rfbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        rfbVar.d(false, true);
                        rfbVar.set(G.H);
                        rfbVar.f.setVisibility(8);
                        rfbVar.h.setVisibility(0);
                        rfbVar.c(G.e, z7);
                        rfbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            uub.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            uub.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((jfc) view).setHeight(G.A);
                        break;
                    case 29:
                        k51 k51Var = (k51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof l51) {
                            ura uraVar3 = k51Var.c;
                            lva lvaVar = k51Var.b;
                            k51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((l51) obj6).a;
                            k51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            ura uraVar4 = k51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = k51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                q51[] q51VarArr = q51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                uraVar4.l(str4, false);
                            } else {
                                uraVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(k51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = k51Var.f;
                            iw6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = tx3.m(spannableStringBuilder4, lvaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            u87.C5(m, k51Var.f.entities, lvaVar.getPaint().getFontMetricsInt(), false);
                            lvaVar.setText(m);
                            int i15 = k51Var.f.views;
                            if (i15 == 0) {
                                uraVar3.l(qf6.a0(null, null, 2131747945, new Object[0]), false);
                            } else {
                                uraVar3.l(qf6.G(i15, "Clicks", new Object[0]), false);
                            }
                            uraVar3.requestLayout();
                            k51Var.invalidate();
                            break;
                        }
                        break;
                    case es7.S /* 30 */:
                        vrb vrbVar = (vrb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        vrbVar.b.l(charSequence14, false);
                        vrbVar.a.setImageResource(i16);
                        vrbVar.setDivider(J);
                        uub.h(wtb.h5, this.P, vrbVar);
                        break;
                    case 31:
                        i95 i95Var = (i95) view;
                        if (!TextUtils.equals(i95Var.getText(), G.m)) {
                            i95Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            i95Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        m09 m09Var = (m09) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = qf6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof qic) {
                                }
                                m09Var.D0 = z8;
                                m09Var.E0 = r11;
                                m09Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                m09Var.y(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                m09Var.x(G.e, false);
                                m09Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof qic) {
                            }
                            m09Var.D0 = z82;
                            m09Var.E0 = r11;
                            m09Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            m09Var.y(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            m09Var.x(G.e, false);
                            m09Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? mhc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? oe2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!oe2.T(chat) || chat.megagroup) ? qf6.H(' ', "Members", chat.participants_count) : qf6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = mhc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    qic qicVar = obj822 instanceof qic ? (qic) obj822 : null;
                                    m09Var.D0 = z822;
                                    m09Var.E0 = qicVar;
                                    m09Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    m09Var.y(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    m09Var.x(G.e, false);
                                    m09Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof qic) {
                            }
                            m09Var.D0 = z8222;
                            m09Var.E0 = qicVar;
                            m09Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            m09Var.y(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            m09Var.x(G.e, false);
                            m09Var.N = J;
                        }
                        break;
                    case 33:
                        nh3 nh3Var = (nh3) view;
                        Object obj9 = G.H;
                        u87 u87Var4 = obj9 instanceof u87 ? (u87) obj9 : null;
                        nh3Var.t2 = J;
                        if (u87Var4 != null) {
                            nh3Var.f0(u87.B0(u87Var4.k), u87Var4, u87Var4.k.date, false, false);
                            break;
                        } else {
                            nh3Var.f0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((mn4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ji2 ji2Var = (ji2) view;
                        ji2Var.setPad(G.i);
                        ji2Var.e(G.m, "", G.e, J, ji2Var.a == G.d);
                        ji2Var.a = G.d;
                        ji2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            ii2 ii2Var = ji2Var.w;
                            if (ii2Var != null) {
                                vn vnVar3 = (vn) ii2Var.c;
                                vnVar3.a();
                                vnVar3.setText(charSequence16);
                                View view6 = ii2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k63.h).start();
                                if (onClickListener != null) {
                                    ii2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ji2 ji2Var2 = (ji2) view;
                        ji2Var2.setPad(G.i);
                        ji2Var2.setUserOrChat((TLObject) G.H);
                        ji2Var2.c(G.e, ji2Var2.a == G.d);
                        ji2Var2.a = G.d;
                        ji2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        tqb tqbVar = (tqb) view;
                        tqbVar.d(G.m.toString(), G.e, J, tqbVar.a == G.d);
                        tqbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = tqbVar.getCheckBox();
                        int i17 = G.A == 0 ? wtb.M6 : wtb.r7;
                        int i18 = wtb.N6;
                        int i19 = wtb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        tqbVar.a = G.d;
                        tqbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                tqbVar.a(new cac(G, tqbVar, (byte) 7), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = tqbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        hj5 hj5Var2 = (hj5) view;
                        hj5Var2.c(G.p, hj5Var2.a == G.d);
                        hj5Var2.a = G.d;
                        break;
                    case 43:
                        osb osbVar = (osb) view;
                        osbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                osbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                osbVar.b(charSequence17, J);
                            }
                        }
                        osbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((r79) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                bec H2 = cec.H(i4);
                if (H2 != null) {
                    H2.b(pd9Var.a, G, J, this, mc9Var instanceof qfc ? (qfc) mc9Var : null);
                }
            }
            qic qicVar2 = G.G;
            if (qicVar2 != null) {
                qicVar2.a(view);
            }
        }
    }

    @Override // sc9
    public pd9 x(ViewGroup viewGroup, int i) {
        View ud9Var;
        View hj5Var;
        View hj5Var2;
        uqb uqbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? wtb.h5 : wtb.d6;
        mc9 mc9Var = this.d;
        stb stbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    ud9Var = new ud9(context);
                    ud9Var.setTag(-33024);
                    hj5Var = ud9Var;
                    break;
                case -4:
                case -1:
                    ud9Var = new sw8(context, (byte) 20);
                    if (i == -4) {
                        ud9Var.setTag(-33024);
                    }
                    hj5Var = ud9Var;
                    break;
                case -3:
                    hfc hfcVar = new hfc(context);
                    hfcVar.a = 0;
                    hj5Var = hfcVar;
                    break;
                case -2:
                    hj5Var = new sw8(context, b);
                    break;
                case 0:
                    if (!z) {
                        hj5Var = new hj5(context, stbVar);
                        break;
                    } else {
                        hj5Var = new hj5(this.e, wtb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    hj5Var2 = new hj5(this.e, wtb.G6, 17, 15, false, this.x);
                    hj5Var = hj5Var2;
                    break;
                case 2:
                    hj5Var = new p3c(context, stbVar);
                    break;
                case 3:
                    qqb qqbVar = new qqb(context, stbVar);
                    qqbVar.setCompactLayout(this.s);
                    hj5Var = qqbVar;
                    break;
                case 4:
                case 9:
                    uqb uqbVar2 = new uqb(context, stbVar);
                    if (i == 9) {
                        uqbVar2.setDrawCheckRipple(true);
                        uqbVar = uqbVar2;
                        uqbVar.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
                        uqbVar.setTypeface(pl.o());
                        uqbVar.setHeight(56);
                    } else {
                        uqbVar = uqbVar2;
                    }
                    hj5Var = uqbVar;
                    break;
                case 5:
                case 6:
                    hj5Var = new qt7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    hj5Var = new grb(context, stbVar);
                    break;
                case 10:
                    bi3 bi3Var = new bi3(context);
                    bi3Var.f = 23;
                    TextView textView = new TextView(context);
                    bi3Var.b = textView;
                    uub.X(textView, wtb.G6, null);
                    op8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((qf6.a0 ? 5 : 3) | 16);
                    boolean z2 = qf6.a0;
                    bi3Var.addView(textView, sye.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    bi3Var.c = textView2;
                    uub.X(textView2, wtb.I6, null);
                    op8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((qf6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    bi3Var.addView(textView2, sye.d(-2, -1.0f, (qf6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    bi3Var.d = radioButton;
                    radioButton.setSize(pl.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, null);
                    bi3Var.addView(radioButton, sye.d(22, 22.0f, (qf6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    bi3Var.b();
                    bi3Var.setHorizontalPadding(21);
                    hj5Var = bi3Var;
                    break;
                case 11:
                case 12:
                    vgc vgcVar = new vgc(context, 6, i != 12 ? 0 : 3, false);
                    vgcVar.setSelfAsSavedMessages(true);
                    hj5Var = vgcVar;
                    break;
                case 13:
                    hj5Var2 = new vgc(6, 0, null, this.e, false, true);
                    hj5Var = hj5Var2;
                    break;
                case 14:
                    hj5Var = new ssa(context, stbVar);
                    break;
                case 15:
                    hj5Var = new usa(context, stbVar);
                    break;
                case 16:
                    hj5Var = new g69(stbVar, context, this.N != null);
                    break;
                case 17:
                    hj5Var = new f69(context, stbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new mg0((stb) null);
                    }
                    view = new n7b(this.e, this.f, i - 18, this.F, this.h);
                    hj5Var = view;
                    break;
                case 24:
                    hj5Var = new ik1(context, stbVar);
                    break;
                case 25:
                    hj5Var = new jk1(context, stbVar);
                    break;
                case 26:
                    hj5 hj5Var3 = new hj5(this.e, wtb.G6, 23, 20, 0, false, false, this.x);
                    hj5Var3.setTextSize(20.0f);
                    hj5Var = hj5Var3;
                    break;
                case 27:
                    rfb rfbVar = new rfb(context, stbVar);
                    rfbVar.d(false, false);
                    hj5Var = rfbVar;
                    break;
                case 28:
                    ud9Var = new jfc(context);
                    ud9Var.setTag(-33024);
                    hj5Var = ud9Var;
                    break;
                case 29:
                    hj5Var = new k51(context, stbVar);
                    break;
                case es7.S /* 30 */:
                    hj5Var = new vrb(context, stbVar);
                    break;
                case 31:
                    if (mc9Var != null && mc9Var.g1()) {
                        i95 i95Var = new i95(28, stbVar, context);
                        i95Var.setNoBackground(true);
                        hj5Var = i95Var;
                        break;
                    } else {
                        hj5Var = new i95(context, stbVar);
                        break;
                    }
                case 32:
                    hj5Var = new m09(context, null);
                    break;
                case 33:
                    hj5Var = new nh3(context, true);
                    break;
                case 34:
                    mn4 mn4Var = new mn4(context, stbVar);
                    mn4Var.setIsSingleCell(true);
                    hj5Var = mn4Var;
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
                        ji2 ji2Var = new ji2(this.e, i2, 21, true, this.x);
                        ji2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                        view = ji2Var;
                        hj5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ji2 ji2Var2 = new ji2(this.e, i2, 21, true, this.x);
                    ji2Var2.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                    view = ji2Var2;
                    hj5Var = view;
                case 38:
                    hj5Var = new dn2(context, stbVar);
                    break;
                case 39:
                case 40:
                    hj5Var = new tqb(context);
                    break;
                case 42:
                    hj5Var = new hj5(this.e, wtb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    hj5Var = new osb(0, stbVar, context);
                    break;
                case 44:
                    hj5Var = new r79(context, false);
                    break;
            }
        } else {
            bec H = cec.H(i);
            hj5Var = H != null ? H.d(context, mc9Var, this.f, stbVar) : new View(context);
        }
        if (N(i)) {
            uub.h(i3, this.P, hj5Var);
        }
        return new wb9(hj5Var);
    }

    @Override // sc9
    public void y(pd9 pd9Var) {
        R(pd9Var, this.O);
        P(pd9Var);
    }
}
