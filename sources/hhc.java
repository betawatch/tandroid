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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class hhc extends na {
    public rg0 F;
    public ehc J;
    public ehc K;
    public int L;
    public boolean M;
    public fkc N;
    public boolean O;
    public final ce9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public fkc w;
    public final nvb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ud P = new ud(this, 5);

    public hhc(ce9 ce9Var, Context context, int i, int i2, boolean z, fkc fkcVar, nvb nvbVar) {
        this.d = ce9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = fkcVar;
        this.x = nvbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        xfc H = yfc.H(i);
        return H != null && H.g();
    }

    @Override // be9
    public boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        yfc G = G(ef9Var.b());
        if (i >= 10000) {
            xfc H = yfc.H(i);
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
                ehc ehcVar = (ehc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ehcVar.a, ehcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final yfc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (yfc) arrayList.get(i);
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
            ehc ehcVar = (ehc) arrayList.get(i2);
            if (i >= ehcVar.a && i <= ehcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return svb.w0(i, this.x);
    }

    public final boolean J(int i) {
        yfc G = G(i);
        yfc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        ehc ehcVar = this.K;
        if (ehcVar != null) {
            ehcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ehc ehcVar = new ehc();
        this.K = ehcVar;
        ehcVar.a = this.E.size();
        ehc ehcVar2 = this.K;
        ehcVar2.b = -1;
        this.I.add(ehcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        ce9 ce9Var = this.d;
        if (ce9Var != null && ce9Var.g1() && ce9Var.getSectionsDrawBackground()) {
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
            case yt7.S /* 30 */:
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
        ce9 ce9Var = this.d;
        if (ce9Var == null || !ce9Var.e0()) {
            Q(z);
        } else {
            ce9Var.post(new ga8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof kvb) {
            ((kvb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = qwb.b;
            if (N(ef9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? svb.h5 : svb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        ce9 ce9Var = this.d;
        if (ce9Var == null || !ce9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            fkc fkcVar = this.w;
            if (fkcVar != null) {
                fkcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(ef9 ef9Var, boolean z) {
        if (ef9Var != null) {
            View view = ef9Var.a;
            int i = ef9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((y79) view).setReorder(z);
            } else {
                xfc H = yfc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(ef9Var.b()));
                }
            }
        }
    }

    public final void S() {
        ce9 ce9Var = this.d;
        if (ce9Var != null) {
            ArrayList arrayList = ce9Var.L2;
            if (arrayList == null) {
                ce9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ehc ehcVar = (ehc) obj;
                ce9Var.L2.add(Long.valueOf(ul.w2(ehcVar.a, ehcVar.b)));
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
        fkc fkcVar = this.w;
        if (fkcVar != null) {
            fkcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ehc ehcVar = this.J;
        if (ehcVar != null) {
            ehcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ehc ehcVar2 = this.J;
            if (ehcVar2.a == ehcVar2.b) {
                this.H.remove(ehcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ehc ehcVar = new ehc();
        this.J = ehcVar;
        ehcVar.a = this.E.size() + (this.G ? 1 : 0);
        ehc ehcVar2 = this.J;
        ehcVar2.b = -1;
        this.H.add(ehcVar2);
    }

    @Override // ie9
    public final int b() {
        return this.E.size();
    }

    @Override // ie9
    public final int d(int i) {
        yfc G = G(i);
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
    @Override // ie9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(ef9 ef9Var, int i) {
        String str;
        atb atbVar;
        ImageReceiver imageReceiver;
        long j;
        sr5 sr5Var;
        String str2;
        yfc yfcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        ce9 ce9Var = this.d;
        nvb nvbVar = this.x;
        yfc G = G(i);
        yfc G2 = G(i + 1);
        yfc G3 = G(i - 1);
        if (G != null) {
            int i4 = ef9Var.f;
            View view = ef9Var.a;
            boolean J = J(i);
            P(ef9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        jf9 jf9Var = (jf9) view;
                        if (jf9Var.getChildCount() != (G.c == null ? 0 : 1) || jf9Var.getChildAt(0) != G.c) {
                            jf9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                ul.D2(view2);
                                jf9Var.addView(G.c, n0f.c(-1.0f, -1));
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
                                ul.D2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? n0f.c(G.A, -1) : n0f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        dhc dhcVar = (dhc) view;
                        dhcVar.setMinusHeight(G.A);
                        dhcVar.setMinusPadding(v1e.a(G.z, 1));
                        if (dhcVar.getChildCount() != (G.c == null ? 0 : 1) || dhcVar.getChildAt(0) != G.c) {
                            dhcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                ul.D2(view4);
                                dhcVar.addView(G.c, n0f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        vj5 vj5Var = (vj5) view;
                        vj5Var.setText(G.m);
                        vj5Var.b(G.g);
                        break;
                    case 2:
                        k5c k5cVar = (k5c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                k5cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            k5cVar.getClass();
                            yw6.d0(uic.t0).f2(k5cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            k5cVar.setEmojiStatic(i5);
                        } else {
                            k5cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            k5cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            k5cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        ksb ksbVar = (ksb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            ksbVar.x = ksbVar.getDefaultImageLeft();
                            ksbVar.s = ksbVar.c(false);
                            tta ttaVar = ksbVar.a;
                            ttaVar.l(charSequence4, false);
                            ttaVar.i(null);
                            ao aoVar = ksbVar.c;
                            ksbVar.R = null;
                            aoVar.c(null, false, true);
                            ksbVar.h.setVisibility(8);
                            aoVar.setVisibility(8);
                            ksbVar.d.setVisibility(8);
                            g99 g99Var = ksbVar.e;
                            g99Var.setVisibility(8);
                            g99Var.setPadding(0, ul.M(7.0f), 0, 0);
                            ksbVar.r = J;
                            ksbVar.setWillNotDraw(!J);
                            Switch r0 = ksbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            ksbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            ksbVar.x = ksbVar.getDefaultImageLeft();
                            ksbVar.s = ksbVar.c(false);
                            tta ttaVar2 = ksbVar.a;
                            ttaVar2.l(charSequence5, false);
                            ttaVar2.i(null);
                            ao aoVar2 = ksbVar.c;
                            ksbVar.R = null;
                            aoVar2.c(null, false, true);
                            ksbVar.h.setVisibility(8);
                            aoVar2.setVisibility(8);
                            ksbVar.d.setVisibility(8);
                            g99 g99Var2 = ksbVar.e;
                            g99Var2.setVisibility(8);
                            g99Var2.setPadding(0, ul.M(7.0f), 0, 0);
                            ksbVar.r = J;
                            ksbVar.setWillNotDraw(!J);
                            Switch r02 = ksbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            ksbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    ksbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        ksbVar.k(charSequence6, J);
                                    } else {
                                        ksbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                ksbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    ksbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    ksbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = svb.q6;
                            ksbVar.g(i9, i9);
                        } else if (G.s) {
                            ksbVar.g(svb.q7, svb.p7);
                        } else {
                            ksbVar.g(svb.m6, svb.G6);
                        }
                        ksbVar.h(45, G.u, true);
                        ksbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        osb osbVar = (osb) view;
                        if (osbVar.b == G.d) {
                            osbVar.setChecked(G.e);
                        }
                        osbVar.e(null, G.g);
                        osbVar.f(G.m, G.e, J);
                        osbVar.b = G.d;
                        if (i4 == 9) {
                            qwb.h(G.e ? svb.f6 : svb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        jv7 jv7Var = (jv7) view;
                        CharSequence charSequence9 = G.n;
                        jv7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((jv7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            atb atbVar2 = (atb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                atbVar2.setFixedSize(i4 == 8 ? yt7.w3 : 12);
                                atbVar2.setText("");
                            } else {
                                atbVar2.setFixedSize(0);
                                atbVar2.setText(G.m);
                            }
                            if (G.r) {
                                atbVar2.setTextGravity(17);
                                atbVar2.getTextView().setWidth(Math.min(uk5.a(atbVar2.getText(), atbVar2.getTextView().getPaint()), ul.q.x - ul.M(60.0f)));
                                atbVar2.getTextView().setPadding(0, ul.M(17.0f), 0, ul.M(17.0f));
                                atbVar = atbVar2;
                            } else {
                                atbVar2.setTextGravity(8388611);
                                atbVar2.getTextView().setMinWidth(0);
                                atbVar2.getTextView().setMaxWidth(ul.q.x);
                                atbVar2.getTextView().setPadding(0, ul.M(10.0f), 0, ul.M(17.0f));
                                atbVar = atbVar2;
                            }
                        } else if (i4 == 38) {
                            gn2 gn2Var = (gn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            gn2Var.a.setText(charSequence10);
                            View view5 = gn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(n63.h).start();
                            if (G.r) {
                                gn2Var.setColor(svb.q6);
                                atbVar = gn2Var;
                            } else if (G.s) {
                                gn2Var.setColor(svb.p7);
                                atbVar = gn2Var;
                            } else {
                                gn2Var.setColor(svb.G6);
                                atbVar = gn2Var;
                            }
                        } else {
                            atbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!ce9Var.g1()) {
                            Drawable W0 = svb.W0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, svb.w0(svb.b7, nvbVar));
                            if (!this.n) {
                                atbVar.setBackground(W0);
                                break;
                            } else {
                                int i10 = svb.i5;
                                atbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == svb.w0(i10, nvbVar) ? new ghc(i10, nvbVar) : new ColorDrawable(I(i10)), W0}));
                                break;
                            }
                        } else {
                            atbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        gi3 gi3Var = (gi3) view;
                        int i11 = gi3Var.a;
                        TextView textView = gi3Var.b;
                        TextView textView2 = gi3Var.c;
                        RadioButton radioButton = gi3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            gi3Var.a(G.g, true);
                        } else {
                            gi3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            gi3Var.e = J;
                            gi3Var.b();
                            gi3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            gi3Var.e = J;
                            gi3Var.b();
                            gi3Var.setWillNotDraw(!J);
                        }
                        gi3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        ric ricVar = (ric) view;
                        ricVar.g(i3, G, J);
                        if (i4 == 12) {
                            ricVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        ric ricVar2 = (ric) view;
                        ricVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        ricVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        ricVar2.setAddButtonVisible(!G.e);
                        ricVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        nua nuaVar = (nua) view;
                        nuaVar.b(G.A, null, G.q);
                        nuaVar.setMinAllowedIndex((int) G.C);
                        nuaVar.setCallback(new a1c(G, (byte) 4));
                        break;
                    case 15:
                        pua puaVar = (pua) view;
                        puaVar.d(G.A, (oua) G.H, G.D);
                        puaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        y79 y79Var = (y79) view;
                        y79Var.d.a(G.e, false);
                        y79Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof c89) {
                            y79Var.a((c89) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        x79 x79Var = (x79) view;
                        x79Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof c89) {
                            c89 c89Var = (c89) obj4;
                            uc0 uc0Var = x79Var.a;
                            int[] iArr = x79Var.r;
                            TextView textView3 = x79Var.d;
                            ImageReceiver imageReceiver2 = x79Var.b;
                            int i12 = uic.t0;
                            x79Var.c.setText(qh7.s1(i12).A1(uic.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            k97 k97Var = c89Var.e;
                            if (k97Var != null) {
                                spannableStringBuilder.append(yx3.m(k97Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (c89Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = ul.q.x - ul.M(80.0f);
                                int a = c89Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + ul.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = k97.n1(c89Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = df4.x(photo.sizes, ul.M(36.0f), true, null, true);
                                    sr5 f = sr5.f(x, n1.photo);
                                    k97 k97Var2 = c89Var.e;
                                    imageReceiver2.c0(f, "36_36", k97Var2.I1, x == null ? 0L : x.size, null, k97Var2, 0);
                                    imageReceiver2.q0(ul.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = df4.x(document2.thumbs, ul.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            sr5 b2 = sr5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            sr5Var = b2;
                                        } else {
                                            sr5 f2 = sr5.f(x2, document3);
                                            j = x2.size;
                                            sr5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        k97 k97Var3 = c89Var.e;
                                        imageReceiver3.c0(sr5Var, str2, k97Var3.I1, j5, null, k97Var3, 0);
                                        imageReceiver3.q0(ul.M(6.0f));
                                    }
                                }
                                x79Var.s = J;
                                x79Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            uc0Var.q(uic.h(i12).f());
                            imageReceiver.U(uic.h(i12).f(), uc0Var, null);
                            imageReceiver.q0(ul.M(56.0f));
                            x79Var.s = J;
                            x79Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        j9b j9bVar = (j9b) view;
                        int i14 = G.A;
                        x8b x8bVar = (x8b) G.H;
                        dq1 dq1Var = new dq1(this, G, b);
                        j9bVar.y = i14;
                        j9bVar.E = dq1Var;
                        j9bVar.e(x8bVar, false);
                        break;
                    case 24:
                        ((nk1) view).set((mk1) G.H);
                        break;
                    case 25:
                        ok1 ok1Var = (ok1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        tm tmVar = ok1Var.b;
                        nvb nvbVar2 = ok1Var.a;
                        TextView textView4 = ok1Var.c;
                        TextView textView5 = ok1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(fg6.M0(2131748099, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(fg6.M0(2131748102, null));
                                z = false;
                                yfcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                yfcVar = G;
                                textView5.setText(fg6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(fg6.M0(2131748103, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            yfcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(fg6.M0(2131748100, null));
                                    textView5.setText(fg6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = yfcVar;
                                break;
                            } else {
                                textView4.setText(fg6.M0(2131748101, null));
                                textView5.setText(fg6.Q(r4.from_date) + " - " + fg6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        qwb.X(textView5, z ? svb.p7 : svb.y6, nvbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) ok1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        tmVar.setText(pk1.L(spannableStringBuilder3, tmVar.getPaint(), 1.1f, ul.M(0.33f), false));
                        qwb.X(tmVar, c < 0 ? svb.q7 : svb.l8, nvbVar2);
                        ok1Var.f = J;
                        ok1Var.setWillNotDraw(!J);
                        G = yfcVar;
                    case 27:
                        nhb nhbVar = (nhb) view;
                        long j6 = nhbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            nhbVar.d(false, true);
                            nhbVar.set(G.H);
                            nhbVar.f.setVisibility(8);
                            nhbVar.h.setVisibility(0);
                            nhbVar.c(G.e, z7);
                            nhbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        nhbVar.d(false, true);
                        nhbVar.set(G.H);
                        nhbVar.f.setVisibility(8);
                        nhbVar.h.setVisibility(0);
                        nhbVar.c(G.e, z7);
                        nhbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            qwb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            qwb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((fhc) view).setHeight(G.A);
                        break;
                    case 29:
                        p51 p51Var = (p51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof q51) {
                            tta ttaVar3 = p51Var.c;
                            hxa hxaVar = p51Var.b;
                            p51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((q51) obj6).a;
                            p51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            tta ttaVar4 = p51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = p51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                v51[] v51VarArr = v51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                ttaVar4.l(str4, false);
                            } else {
                                ttaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(p51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = p51Var.f;
                            yw6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = yx3.m(spannableStringBuilder4, hxaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            k97.C5(m, p51Var.f.entities, hxaVar.getPaint().getFontMetricsInt(), false);
                            hxaVar.setText(m);
                            int i15 = p51Var.f.views;
                            if (i15 == 0) {
                                ttaVar3.l(fg6.a0(null, null, 2131747906, new Object[0]), false);
                            } else {
                                ttaVar3.l(fg6.G(i15, "Clicks", new Object[0]), false);
                            }
                            ttaVar3.requestLayout();
                            p51Var.invalidate();
                            break;
                        }
                        break;
                    case yt7.S /* 30 */:
                        ptb ptbVar = (ptb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        ptbVar.b.l(charSequence14, false);
                        ptbVar.a.setImageResource(i16);
                        ptbVar.setDivider(J);
                        qwb.h(svb.h5, this.P, ptbVar);
                        break;
                    case 31:
                        w95 w95Var = (w95) view;
                        if (!TextUtils.equals(w95Var.getText(), G.m)) {
                            w95Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            w95Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        c29 c29Var = (c29) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = fg6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof mkc) {
                                }
                                c29Var.C0 = z8;
                                c29Var.D0 = r11;
                                c29Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                c29Var.z(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                c29Var.x(G.e, false);
                                c29Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof mkc) {
                            }
                            c29Var.C0 = z82;
                            c29Var.D0 = r11;
                            c29Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            c29Var.z(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            c29Var.x(G.e, false);
                            c29Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? ijc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? se2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!se2.T(chat) || chat.megagroup) ? fg6.H(' ', "Members", chat.participants_count) : fg6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = ijc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    mkc mkcVar = obj822 instanceof mkc ? (mkc) obj822 : null;
                                    c29Var.C0 = z822;
                                    c29Var.D0 = mkcVar;
                                    c29Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    c29Var.z(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    c29Var.x(G.e, false);
                                    c29Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof mkc) {
                            }
                            c29Var.C0 = z8222;
                            c29Var.D0 = mkcVar;
                            c29Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            c29Var.z(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            c29Var.x(G.e, false);
                            c29Var.M = J;
                        }
                        break;
                    case 33:
                        sh3 sh3Var = (sh3) view;
                        Object obj9 = G.H;
                        k97 k97Var4 = obj9 instanceof k97 ? (k97) obj9 : null;
                        sh3Var.s2 = J;
                        if (k97Var4 != null) {
                            sh3Var.e0(k97.B0(k97Var4.k), k97Var4, k97Var4.k.date, false, false);
                            break;
                        } else {
                            sh3Var.e0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((wn4) view).setViewType(G.A);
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
                                ao aoVar3 = (ao) mi2Var.c;
                                aoVar3.a();
                                aoVar3.setText(charSequence16);
                                View view6 = mi2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(n63.h).start();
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
                        nsb nsbVar = (nsb) view;
                        nsbVar.d(G.m.toString(), G.e, J, nsbVar.a == G.d);
                        nsbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = nsbVar.getCheckBox();
                        int i17 = G.A == 0 ? svb.M6 : svb.r7;
                        int i18 = svb.N6;
                        int i19 = svb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        nsbVar.a = G.d;
                        nsbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                nsbVar.a(new x0c((Object) G, (Object) nsbVar, (byte) 18), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = nsbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        vj5 vj5Var2 = (vj5) view;
                        vj5Var2.c(G.p, vj5Var2.a == G.d);
                        vj5Var2.a = G.d;
                        break;
                    case 43:
                        iub iubVar = (iub) view;
                        iubVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                iubVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                iubVar.b(charSequence17, J);
                            }
                        }
                        iubVar.setIcon(G.k);
                        break;
                    case 44:
                        ((j99) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                xfc H2 = yfc.H(i4);
                if (H2 != null) {
                    H2.b(ef9Var.a, G, J, this, ce9Var instanceof mhc ? (mhc) ce9Var : null);
                }
            }
            mkc mkcVar2 = G.G;
            if (mkcVar2 != null) {
                mkcVar2.a(view);
            }
        }
    }

    @Override // ie9
    public ef9 x(ViewGroup viewGroup, int i) {
        View jf9Var;
        View vj5Var;
        View vj5Var2;
        osb osbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? svb.h5 : svb.d6;
        ce9 ce9Var = this.d;
        nvb nvbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    jf9Var = new jf9(context);
                    jf9Var.setTag(-33024);
                    vj5Var = jf9Var;
                    break;
                case -4:
                case -1:
                    jf9Var = new gy8(context, (byte) 20);
                    if (i == -4) {
                        jf9Var.setTag(-33024);
                    }
                    vj5Var = jf9Var;
                    break;
                case -3:
                    dhc dhcVar = new dhc(context);
                    dhcVar.a = 0;
                    vj5Var = dhcVar;
                    break;
                case -2:
                    vj5Var = new gy8(context, b);
                    break;
                case 0:
                    if (!z) {
                        vj5Var = new vj5(context, nvbVar);
                        break;
                    } else {
                        vj5Var = new vj5(this.e, svb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    vj5Var2 = new vj5(this.e, svb.G6, 17, 15, false, this.x);
                    vj5Var = vj5Var2;
                    break;
                case 2:
                    vj5Var = new k5c(context, nvbVar);
                    break;
                case 3:
                    ksb ksbVar = new ksb(context, nvbVar);
                    ksbVar.setCompactLayout(this.s);
                    vj5Var = ksbVar;
                    break;
                case 4:
                case 9:
                    osb osbVar2 = new osb(context, nvbVar);
                    if (i == 9) {
                        osbVar2.setDrawCheckRipple(true);
                        osbVar = osbVar2;
                        osbVar.d(svb.g6, svb.O6, svb.P6, svb.Q6, svb.R6);
                        osbVar.setTypeface(ul.o());
                        osbVar.setHeight(56);
                    } else {
                        osbVar = osbVar2;
                    }
                    vj5Var = osbVar;
                    break;
                case 5:
                case 6:
                    vj5Var = new jv7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    vj5Var = new atb(context, nvbVar);
                    break;
                case 10:
                    gi3 gi3Var = new gi3(context);
                    gi3Var.f = 23;
                    TextView textView = new TextView(context);
                    gi3Var.b = textView;
                    qwb.X(textView, svb.G6, null);
                    er8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((fg6.a0 ? 5 : 3) | 16);
                    boolean z2 = fg6.a0;
                    gi3Var.addView(textView, n0f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    gi3Var.c = textView2;
                    qwb.X(textView2, svb.I6, null);
                    er8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((fg6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    gi3Var.addView(textView2, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    gi3Var.d = radioButton;
                    radioButton.setSize(ul.M(20.0f));
                    qwb.O(radioButton, svb.g7, svb.h7, null);
                    gi3Var.addView(radioButton, n0f.d(22, 22.0f, (fg6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    gi3Var.b();
                    gi3Var.setHorizontalPadding(21);
                    vj5Var = gi3Var;
                    break;
                case 11:
                case 12:
                    ric ricVar = new ric(context, 6, i != 12 ? 0 : 3, false);
                    ricVar.setSelfAsSavedMessages(true);
                    vj5Var = ricVar;
                    break;
                case 13:
                    vj5Var2 = new ric(6, 0, null, this.e, false, true);
                    vj5Var = vj5Var2;
                    break;
                case 14:
                    vj5Var = new nua(context, nvbVar);
                    break;
                case 15:
                    vj5Var = new pua(context, nvbVar);
                    break;
                case 16:
                    vj5Var = new y79(nvbVar, context, this.N != null);
                    break;
                case 17:
                    vj5Var = new x79(context, nvbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new rg0((nvb) null);
                    }
                    view = new j9b(this.e, this.f, i - 18, this.F, this.h);
                    vj5Var = view;
                    break;
                case 24:
                    vj5Var = new nk1(context, nvbVar);
                    break;
                case 25:
                    vj5Var = new ok1(context, nvbVar);
                    break;
                case 26:
                    vj5 vj5Var3 = new vj5(this.e, svb.G6, 23, 20, 0, false, false, this.x);
                    vj5Var3.setTextSize(20.0f);
                    vj5Var = vj5Var3;
                    break;
                case 27:
                    nhb nhbVar = new nhb(context, nvbVar);
                    nhbVar.d(false, false);
                    vj5Var = nhbVar;
                    break;
                case 28:
                    jf9Var = new fhc(context);
                    jf9Var.setTag(-33024);
                    vj5Var = jf9Var;
                    break;
                case 29:
                    vj5Var = new p51(context, nvbVar);
                    break;
                case yt7.S /* 30 */:
                    vj5Var = new ptb(context, nvbVar);
                    break;
                case 31:
                    if (ce9Var != null && ce9Var.g1()) {
                        w95 w95Var = new w95(28, nvbVar, context);
                        w95Var.setNoBackground(true);
                        vj5Var = w95Var;
                        break;
                    } else {
                        vj5Var = new w95(context, nvbVar);
                        break;
                    }
                case 32:
                    vj5Var = new c29(context, null);
                    break;
                case 33:
                    vj5Var = new sh3(context, true);
                    break;
                case 34:
                    wn4 wn4Var = new wn4(context, nvbVar);
                    wn4Var.setIsSingleCell(true);
                    vj5Var = wn4Var;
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
                        ni2 ni2Var = new ni2(this.e, i2, 21, true, this.x);
                        ni2Var.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                        view = ni2Var;
                        vj5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ni2 ni2Var2 = new ni2(this.e, i2, 21, true, this.x);
                    ni2Var2.getCheckBoxRound().b(svb.V6, svb.g7, svb.k7);
                    view = ni2Var2;
                    vj5Var = view;
                case 38:
                    vj5Var = new gn2(context, nvbVar);
                    break;
                case 39:
                case 40:
                    vj5Var = new nsb(context);
                    break;
                case 42:
                    vj5Var = new vj5(this.e, svb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    vj5Var = new iub(0, nvbVar, context);
                    break;
                case 44:
                    vj5Var = new j99(context, false);
                    break;
            }
        } else {
            xfc H = yfc.H(i);
            vj5Var = H != null ? H.d(context, ce9Var, this.f, nvbVar) : new View(context);
        }
        if (N(i)) {
            qwb.h(i3, this.P, vj5Var);
        }
        return new md9(vj5Var);
    }

    @Override // ie9
    public void y(ef9 ef9Var) {
        R(ef9Var, this.O);
        P(ef9Var);
    }
}
