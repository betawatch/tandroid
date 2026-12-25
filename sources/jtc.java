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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class jtc extends oa {
    public ii0 I;
    public gtc M;
    public gtc N;
    public int O;
    public boolean P;
    public vwc Q;
    public boolean R;
    public final un9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public vwc w;
    public final z6c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final af S = new af(this, 5);

    public jtc(un9 un9Var, Context context, int i, int i2, boolean z, vwc vwcVar, z6c z6cVar) {
        this.d = un9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = vwcVar;
        this.x = z6cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        xrc I = yrc.I(i);
        return I != null && I.g();
    }

    @Override // tn9
    public boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        yrc G = G(vo9Var.b());
        if (i >= 10000) {
            xrc I = yrc.I(i);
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
                gtc gtcVar = (gtc) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(gtcVar.a, gtcVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final yrc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (yrc) arrayList.get(i);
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
            gtc gtcVar = (gtc) arrayList.get(i2);
            if (i >= gtcVar.a && i <= gtcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return d7c.u0(i, this.x);
    }

    public final boolean J(int i) {
        yrc G = G(i);
        yrc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        gtc gtcVar = this.N;
        if (gtcVar != null) {
            gtcVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        gtc gtcVar = new gtc();
        this.N = gtcVar;
        gtcVar.a = this.H.size();
        gtc gtcVar2 = this.N;
        gtcVar2.b = -1;
        this.L.add(gtcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        un9 un9Var = this.d;
        if (un9Var != null && un9Var.h1() && un9Var.getSectionsDrawBackground()) {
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
            case v28.S /* 30 */:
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
        un9 un9Var = this.d;
        if (un9Var == null || !un9Var.g0()) {
            Q(z);
        } else {
            un9Var.post(new mj8((byte) 20, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof w6c) {
            ((w6c) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = f8c.b;
            if (N(vo9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? d7c.b5 : d7c.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        un9 un9Var = this.d;
        if (un9Var == null || !un9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            vwc vwcVar = this.w;
            if (vwcVar != null) {
                vwcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(vo9 vo9Var, boolean z) {
        if (vo9Var != null) {
            View view = vo9Var.a;
            int i = vo9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((qh9) view).setReorder(z);
            } else {
                xrc I = yrc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(vo9Var.b()));
                }
            }
        }
    }

    public final void S() {
        un9 un9Var = this.d;
        if (un9Var != null) {
            ArrayList arrayList = un9Var.O2;
            if (arrayList == null) {
                un9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gtc gtcVar = (gtc) obj;
                un9Var.O2.add(Long.valueOf(cn.y2(gtcVar.a, gtcVar.b)));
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
        vwc vwcVar = this.w;
        if (vwcVar != null) {
            vwcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        gtc gtcVar = this.M;
        if (gtcVar != null) {
            gtcVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            gtc gtcVar2 = this.M;
            if (gtcVar2.a == gtcVar2.b) {
                this.K.remove(gtcVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        gtc gtcVar = new gtc();
        this.M = gtcVar;
        gtcVar.a = this.H.size() + (this.J ? 1 : 0);
        gtc gtcVar2 = this.M;
        gtcVar2.b = -1;
        this.K.add(gtcVar2);
    }

    @Override // zn9
    public final int b() {
        return this.H.size();
    }

    @Override // zn9
    public final int d(int i) {
        yrc G = G(i);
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(vo9 vo9Var, int i) {
        String str;
        m4c m4cVar;
        ImageReceiver imageReceiver;
        long j;
        tz5 tz5Var;
        String str2;
        yrc yrcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        un9 un9Var = this.d;
        z6c z6cVar = this.x;
        yrc G = G(i);
        yrc G2 = G(i + 1);
        yrc G3 = G(i - 1);
        if (G != null) {
            int i4 = vo9Var.f;
            View view = vo9Var.a;
            boolean J = J(i);
            P(vo9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        ap9 ap9Var = (ap9) view;
                        if (ap9Var.getChildCount() != (G.c == null ? 0 : 1) || ap9Var.getChildAt(0) != G.c) {
                            ap9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                cn.F2(view2);
                                ap9Var.addView(G.c, eff.c(-1.0f, -1));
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
                                cn.F2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? eff.c(G.A, -1) : eff.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        ftc ftcVar = (ftc) view;
                        ftcVar.setMinusHeight(G.A);
                        ftcVar.setMinusPadding(pge.a(G.z, 1));
                        if (ftcVar.getChildCount() != (G.c == null ? 0 : 1) || ftcVar.getChildAt(0) != G.c) {
                            ftcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                cn.F2(view4);
                                ftcVar.addView(G.c, eff.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        tr5 tr5Var = (tr5) view;
                        tr5Var.setText(G.m);
                        tr5Var.b(G.g);
                        break;
                    case 2:
                        fhc fhcVar = (fhc) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                fhcVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            fhcVar.getClass();
                            i57.e0(yuc.w0).g2(fhcVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            fhcVar.setEmojiStatic(i5);
                        } else {
                            fhcVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            fhcVar.a(charSequence3, G.p);
                            break;
                        } else {
                            fhcVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        w3c w3cVar = (w3c) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            w3cVar.y = w3cVar.getDefaultImageLeft();
                            w3cVar.s = w3cVar.c(false);
                            q4b q4bVar = w3cVar.a;
                            q4bVar.l(charSequence4, false);
                            q4bVar.i(null);
                            kp kpVar = w3cVar.c;
                            w3cVar.V = null;
                            kpVar.c(null, false, true);
                            w3cVar.h.setVisibility(8);
                            kpVar.setVisibility(8);
                            w3cVar.d.setVisibility(8);
                            yi9 yi9Var = w3cVar.e;
                            yi9Var.setVisibility(8);
                            yi9Var.setPadding(0, cn.M(7.0f), 0, 0);
                            w3cVar.r = J;
                            w3cVar.setWillNotDraw(!J);
                            Switch r0 = w3cVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            w3cVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            w3cVar.y = w3cVar.getDefaultImageLeft();
                            w3cVar.s = w3cVar.c(false);
                            q4b q4bVar2 = w3cVar.a;
                            q4bVar2.l(charSequence5, false);
                            q4bVar2.i(null);
                            kp kpVar2 = w3cVar.c;
                            w3cVar.V = null;
                            kpVar2.c(null, false, true);
                            w3cVar.h.setVisibility(8);
                            kpVar2.setVisibility(8);
                            w3cVar.d.setVisibility(8);
                            yi9 yi9Var2 = w3cVar.e;
                            yi9Var2.setVisibility(8);
                            yi9Var2.setPadding(0, cn.M(7.0f), 0, 0);
                            w3cVar.r = J;
                            w3cVar.setWillNotDraw(!J);
                            Switch r02 = w3cVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            w3cVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    w3cVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        w3cVar.k(charSequence6, J);
                                    } else {
                                        w3cVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                w3cVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    w3cVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    w3cVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = d7c.k6;
                            w3cVar.g(i9, i9);
                        } else if (G.s) {
                            w3cVar.g(d7c.k7, d7c.j7);
                        } else {
                            w3cVar.g(d7c.g6, d7c.A6);
                        }
                        w3cVar.h(45, G.u, true);
                        w3cVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        a4c a4cVar = (a4c) view;
                        if (a4cVar.b == G.d) {
                            a4cVar.setChecked(G.e);
                        }
                        a4cVar.e(null, G.g);
                        a4cVar.f(G.m, G.e, J);
                        a4cVar.b = G.d;
                        if (i4 == 9) {
                            f8c.h(G.e ? d7c.Z5 : d7c.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        g48 g48Var = (g48) view;
                        CharSequence charSequence9 = G.n;
                        g48Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((g48) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            m4c m4cVar2 = (m4c) view;
                            if (TextUtils.isEmpty(G.m)) {
                                m4cVar2.setFixedSize(i4 == 8 ? v28.w3 : 12);
                                m4cVar2.setText("");
                            } else {
                                m4cVar2.setFixedSize(0);
                                m4cVar2.setText(G.m);
                            }
                            if (G.r) {
                                m4cVar2.setTextGravity(17);
                                m4cVar2.getTextView().setWidth(Math.min(ss5.a(m4cVar2.getText(), m4cVar2.getTextView().getPaint()), cn.q.x - cn.M(60.0f)));
                                m4cVar2.getTextView().setPadding(0, cn.M(17.0f), 0, cn.M(17.0f));
                                m4cVar = m4cVar2;
                            } else {
                                m4cVar2.setTextGravity(8388611);
                                m4cVar2.getTextView().setMinWidth(0);
                                m4cVar2.getTextView().setMaxWidth(cn.q.x);
                                m4cVar2.getTextView().setPadding(0, cn.M(10.0f), 0, cn.M(17.0f));
                                m4cVar = m4cVar2;
                            }
                        } else if (i4 == 38) {
                            aq2 aq2Var = (aq2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            aq2Var.a.setText(charSequence10);
                            View view5 = aq2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k93.h).start();
                            if (G.r) {
                                aq2Var.setColor(d7c.k6);
                                m4cVar = aq2Var;
                            } else if (G.s) {
                                aq2Var.setColor(d7c.j7);
                                m4cVar = aq2Var;
                            } else {
                                aq2Var.setColor(d7c.A6);
                                m4cVar = aq2Var;
                            }
                        } else {
                            m4cVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!un9Var.h1()) {
                            Drawable X0 = d7c.X0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, d7c.u0(d7c.V6, z6cVar));
                            if (!this.n) {
                                m4cVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = d7c.c5;
                                m4cVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == d7c.u0(i10, z6cVar) ? new itc(i10, z6cVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            m4cVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        om3 om3Var = (om3) view;
                        int i11 = om3Var.a;
                        TextView textView = om3Var.b;
                        TextView textView2 = om3Var.c;
                        RadioButton radioButton = om3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            om3Var.a(G.g, true);
                        } else {
                            om3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            om3Var.e = J;
                            om3Var.b();
                            om3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            om3Var.e = J;
                            om3Var.b();
                            om3Var.setWillNotDraw(!J);
                        }
                        om3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        vuc vucVar = (vuc) view;
                        vucVar.g(i3, G, J);
                        if (i4 == 12) {
                            vucVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        vuc vucVar2 = (vuc) view;
                        vucVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        vucVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        vucVar2.setAddButtonVisible(!G.e);
                        vucVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        m5b m5bVar = (m5b) view;
                        m5bVar.b(G.A, null, G.q);
                        m5bVar.setMinAllowedIndex((int) G.C);
                        m5bVar.setCallback(new p0c((Object) G, (byte) 14));
                        break;
                    case 15:
                        o5b o5bVar = (o5b) view;
                        o5bVar.d(G.A, (n5b) G.H, G.D);
                        o5bVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        qh9 qh9Var = (qh9) view;
                        qh9Var.d.a(G.e, false);
                        qh9Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof uh9) {
                            qh9Var.a((uh9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        ph9 ph9Var = (ph9) view;
                        ph9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof uh9) {
                            uh9 uh9Var = (uh9) obj4;
                            le0 le0Var = ph9Var.a;
                            int[] iArr = ph9Var.r;
                            TextView textView3 = ph9Var.d;
                            ImageReceiver imageReceiver2 = ph9Var.b;
                            int i12 = yuc.w0;
                            ph9Var.c.setText(cq7.w1(i12).E1(yuc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            qh7 qh7Var = uh9Var.e;
                            if (qh7Var != null) {
                                spannableStringBuilder.append(s24.m(qh7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (uh9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = cn.q.x - cn.M(80.0f);
                                int a = uh9Var.a() - 1;
                                int i13 = s0.d;
                                SpannableString spannableString = new SpannableString("+");
                                s0 s0Var = new s0(a);
                                iArr[0] = (int) (s0Var.c.c + cn.M(10.0f));
                                spannableString.setSpan(s0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia q1 = qh7.q1(uh9Var.e);
                            if (q1 != null) {
                                TLRPC.Photo photo = q1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = mk4.y(photo.sizes, cn.M(36.0f), true, null, true);
                                    tz5 f = tz5.f(y, q1.photo);
                                    qh7 qh7Var2 = uh9Var.e;
                                    imageReceiver2.b0(f, "36_36", qh7Var2.I1, y == null ? 0L : y.size, null, qh7Var2, 0);
                                    imageReceiver2.p0(cn.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = q1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = mk4.y(document2.thumbs, cn.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = q1.document;
                                        if (y2 == null) {
                                            tz5 b2 = tz5.b(document3);
                                            j = q1.document.size;
                                            str2 = "g";
                                            tz5Var = b2;
                                        } else {
                                            tz5 f2 = tz5.f(y2, document3);
                                            j = y2.size;
                                            tz5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        qh7 qh7Var3 = uh9Var.e;
                                        imageReceiver3.b0(tz5Var, str2, qh7Var3.I1, j5, null, qh7Var3, 0);
                                        imageReceiver3.p0(cn.M(6.0f));
                                    }
                                }
                                ph9Var.s = J;
                                ph9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            le0Var.q(yuc.h(i12).f());
                            imageReceiver.T(yuc.h(i12).f(), le0Var, null);
                            imageReceiver.p0(cn.M(56.0f));
                            ph9Var.s = J;
                            ph9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        lkb lkbVar = (lkb) view;
                        int i14 = G.A;
                        zjb zjbVar = (zjb) G.H;
                        wr1 wr1Var = new wr1(this, G, b);
                        lkbVar.y = i14;
                        lkbVar.H = wr1Var;
                        lkbVar.e(zjbVar, false);
                        break;
                    case 24:
                        ((lm1) view).set((km1) G.H);
                        break;
                    case 25:
                        mm1 mm1Var = (mm1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        bo boVar = mm1Var.b;
                        z6c z6cVar2 = mm1Var.a;
                        TextView textView4 = mm1Var.c;
                        TextView textView5 = mm1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(uo6.M0(2131747989, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(uo6.M0(2131747992, null));
                                z = false;
                                yrcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                yrcVar = G;
                                textView5.setText(uo6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(uo6.M0(2131747993, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            yrcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(uo6.M0(2131747990, null));
                                    textView5.setText(uo6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = yrcVar;
                                break;
                            } else {
                                textView4.setText(uo6.M0(2131747991, null));
                                textView5.setText(uo6.Q(r4.from_date) + " - " + uo6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        f8c.X(textView5, z ? d7c.j7 : d7c.s6, z6cVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) mm1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        boVar.setText(nm1.L(spannableStringBuilder3, boVar.getPaint(), 1.1f, cn.M(0.33f), false));
                        f8c.X(boVar, c < 0 ? d7c.k7 : d7c.f8, z6cVar2);
                        mm1Var.f = J;
                        mm1Var.setWillNotDraw(!J);
                        G = yrcVar;
                    case 27:
                        xsb xsbVar = (xsb) view;
                        long j6 = xsbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            xsbVar.d(false, true);
                            xsbVar.set(G.H);
                            xsbVar.f.setVisibility(8);
                            xsbVar.h.setVisibility(0);
                            xsbVar.c(G.e, z7);
                            xsbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        xsbVar.d(false, true);
                        xsbVar.set(G.H);
                        xsbVar.f.setVisibility(8);
                        xsbVar.h.setVisibility(0);
                        xsbVar.c(G.e, z7);
                        xsbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            f8c.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            f8c.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((htc) view).setHeight(G.A);
                        break;
                    case 29:
                        j71 j71Var = (j71) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof k71) {
                            q4b q4bVar3 = j71Var.c;
                            f8b f8bVar = j71Var.b;
                            j71Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((k71) obj6).a;
                            j71Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            q4b q4bVar4 = j71Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = j71Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                p71[] p71VarArr = p71.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                q4bVar4.l(str4, false);
                            } else {
                                q4bVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(j71Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = j71Var.f;
                            i57.i(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = s24.m(spannableStringBuilder4, f8bVar.getPaint().getFontMetricsInt(), false, null, 0);
                            qh7.O5(m, j71Var.f.entities, f8bVar.getPaint().getFontMetricsInt(), false);
                            f8bVar.setText(m);
                            int i15 = j71Var.f.views;
                            if (i15 == 0) {
                                q4bVar3.l(uo6.a0(null, null, 2131747796, new Object[0]), false);
                            } else {
                                q4bVar3.l(uo6.G(i15, "Clicks", new Object[0]), false);
                            }
                            q4bVar3.requestLayout();
                            j71Var.invalidate();
                            break;
                        }
                        break;
                    case v28.S /* 30 */:
                        b5c b5cVar = (b5c) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        b5cVar.b.l(charSequence14, false);
                        b5cVar.a.setImageResource(i16);
                        b5cVar.setDivider(J);
                        f8c.h(d7c.b5, this.S, b5cVar);
                        break;
                    case 31:
                        rh5 rh5Var = (rh5) view;
                        if (!TextUtils.equals(rh5Var.getText(), G.m)) {
                            rh5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            rh5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        ub9 ub9Var = (ub9) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = uo6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof cxc) {
                                }
                                ub9Var.F0 = z8;
                                ub9Var.G0 = r11;
                                ub9Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                ub9Var.v(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                ub9Var.u(G.e, false);
                                ub9Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof cxc) {
                            }
                            ub9Var.F0 = z82;
                            ub9Var.G0 = r11;
                            ub9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            ub9Var.v(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            ub9Var.u(G.e, false);
                            ub9Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? lvc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? fh2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!fh2.T(chat) || chat.megagroup) ? uo6.H(' ', "Members", chat.participants_count) : uo6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = lvc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    cxc cxcVar = obj822 instanceof cxc ? (cxc) obj822 : null;
                                    ub9Var.F0 = z822;
                                    ub9Var.G0 = cxcVar;
                                    ub9Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    ub9Var.v(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    ub9Var.u(G.e, false);
                                    ub9Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof cxc) {
                            }
                            ub9Var.F0 = z8222;
                            ub9Var.G0 = cxcVar;
                            ub9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            ub9Var.v(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            ub9Var.u(G.e, false);
                            ub9Var.P = J;
                        }
                        break;
                    case 33:
                        am3 am3Var = (am3) view;
                        Object obj9 = G.H;
                        qh7 qh7Var4 = obj9 instanceof qh7 ? (qh7) obj9 : null;
                        am3Var.v2 = J;
                        if (qh7Var4 != null) {
                            am3Var.b0(qh7.E0(qh7Var4.k), qh7Var4, qh7Var4.k.date, false, false);
                            break;
                        } else {
                            am3Var.b0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((nt4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        hl2 hl2Var = (hl2) view;
                        hl2Var.setPad(G.i);
                        hl2Var.e(G.m, "", G.e, J, hl2Var.a == G.d);
                        hl2Var.a = G.d;
                        hl2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            gl2 gl2Var = hl2Var.w;
                            if (gl2Var != null) {
                                kp kpVar3 = (kp) gl2Var.c;
                                kpVar3.a();
                                kpVar3.setText(charSequence16);
                                View view6 = gl2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k93.h).start();
                                if (onClickListener != null) {
                                    gl2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        hl2 hl2Var2 = (hl2) view;
                        hl2Var2.setPad(G.i);
                        hl2Var2.setUserOrChat((TLObject) G.H);
                        hl2Var2.c(G.e, hl2Var2.a == G.d);
                        hl2Var2.a = G.d;
                        hl2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        z3c z3cVar = (z3c) view;
                        z3cVar.d(G.m.toString(), G.e, J, z3cVar.a == G.d);
                        z3cVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = z3cVar.getCheckBox();
                        int i17 = G.A == 0 ? d7c.G6 : d7c.l7;
                        int i18 = d7c.H6;
                        int i19 = d7c.X5;
                        checkBox.d(i17, i18, i19, i19);
                        z3cVar.a = G.d;
                        z3cVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                z3cVar.a(new wbc((Object) G, (Object) z3cVar, (byte) 21), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = z3cVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        tr5 tr5Var2 = (tr5) view;
                        tr5Var2.c(G.p, tr5Var2.a == G.d);
                        tr5Var2.a = G.d;
                        break;
                    case 43:
                        u5c u5cVar = (u5c) view;
                        u5cVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                u5cVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                u5cVar.b(charSequence17, J);
                            }
                        }
                        u5cVar.setIcon(G.k);
                        break;
                    case 44:
                        ((bj9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                xrc I = yrc.I(i4);
                if (I != null) {
                    I.b(vo9Var.a, G, J, this, un9Var instanceof ptc ? (ptc) un9Var : null);
                }
            }
            cxc cxcVar2 = G.G;
            if (cxcVar2 != null) {
                cxcVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public vo9 x(ViewGroup viewGroup, int i) {
        View ap9Var;
        View tr5Var;
        View tr5Var2;
        View g48Var;
        int i2;
        tr5 tr5Var3;
        boolean z = this.n;
        int i3 = z ? d7c.b5 : d7c.X5;
        un9 un9Var = this.d;
        z6c z6cVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    ap9Var = new ap9(context);
                    ap9Var.setTag(-33024);
                    tr5Var = ap9Var;
                    break;
                case -4:
                case -1:
                    ap9Var = new s79(context, (byte) 19);
                    if (i == -4) {
                        ap9Var.setTag(-33024);
                    }
                    tr5Var = ap9Var;
                    break;
                case -3:
                    ftc ftcVar = new ftc(context);
                    ftcVar.a = 0;
                    tr5Var = ftcVar;
                    break;
                case -2:
                    tr5Var = new s79(context, (byte) 20);
                    break;
                case 0:
                    if (!z) {
                        tr5Var = new tr5(context, z6cVar);
                        break;
                    } else {
                        tr5Var = new tr5(this.e, d7c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    tr5Var2 = new tr5(this.e, d7c.A6, 17, 15, false, this.x);
                    tr5Var = tr5Var2;
                    break;
                case 2:
                    tr5Var = new fhc(context, z6cVar);
                    break;
                case 3:
                    w3c w3cVar = new w3c(context, z6cVar);
                    w3cVar.setCompactLayout(this.s);
                    tr5Var = w3cVar;
                    break;
                case 4:
                case 9:
                    a4c a4cVar = new a4c(context, z6cVar);
                    if (i == 9) {
                        a4cVar.setDrawCheckRipple(true);
                        a4cVar.d(d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
                        a4cVar.setTypeface(cn.o());
                        a4cVar.setHeight(56);
                    }
                    tr5Var = a4cVar;
                    break;
                case 5:
                case 6:
                    g48Var = new g48(21, 60, this.x, this.e, i == 6);
                    tr5Var = g48Var;
                    break;
                case 7:
                case 8:
                default:
                    tr5Var = new m4c(context, z6cVar);
                    break;
                case 10:
                    om3 om3Var = new om3(context);
                    om3Var.f = 23;
                    TextView textView = new TextView(context);
                    om3Var.b = textView;
                    f8c.X(textView, d7c.A6, null);
                    k09.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                    boolean z2 = uo6.a0;
                    om3Var.addView(textView, eff.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    om3Var.c = textView2;
                    f8c.X(textView2, d7c.C6, null);
                    k09.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((uo6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    om3Var.addView(textView2, eff.d(-2, -1.0f, (uo6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    om3Var.d = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    f8c.O(radioButton, d7c.a7, d7c.b7, null);
                    om3Var.addView(radioButton, eff.d(22, 22.0f, (uo6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    om3Var.b();
                    om3Var.setHorizontalPadding(21);
                    tr5Var = om3Var;
                    break;
                case 11:
                case 12:
                    vuc vucVar = new vuc(context, 6, i != 12 ? 0 : 3, false);
                    vucVar.setSelfAsSavedMessages(true);
                    tr5Var = vucVar;
                    break;
                case 13:
                    tr5Var2 = new vuc(6, 0, null, this.e, false, true);
                    tr5Var = tr5Var2;
                    break;
                case 14:
                    tr5Var = new m5b(context, z6cVar);
                    break;
                case 15:
                    tr5Var = new o5b(context, z6cVar);
                    break;
                case 16:
                    tr5Var = new qh9(z6cVar, context, this.Q != null);
                    break;
                case 17:
                    tr5Var = new ph9(context, z6cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new ii0((z6c) null);
                    }
                    g48Var = new lkb(this.e, this.f, i - 18, this.I, this.h);
                    tr5Var = g48Var;
                    break;
                case 24:
                    tr5Var = new lm1(context, z6cVar);
                    break;
                case 25:
                    tr5Var = new mm1(context, z6cVar);
                    break;
                case 26:
                    tr5 tr5Var4 = new tr5(this.e, d7c.A6, 23, 20, 0, false, false, this.x);
                    tr5Var4.setTextSize(20.0f);
                    tr5Var3 = tr5Var4;
                    tr5Var = tr5Var3;
                    break;
                case 27:
                    xsb xsbVar = new xsb(context, z6cVar);
                    xsbVar.d(false, false);
                    tr5Var = xsbVar;
                    break;
                case 28:
                    ap9Var = new htc(context);
                    ap9Var.setTag(-33024);
                    tr5Var = ap9Var;
                    break;
                case 29:
                    tr5Var = new j71(context, z6cVar);
                    break;
                case v28.S /* 30 */:
                    tr5Var = new b5c(context, z6cVar);
                    break;
                case 31:
                    if (un9Var != null && un9Var.h1()) {
                        rh5 rh5Var = new rh5(28, z6cVar, context);
                        rh5Var.setNoBackground(true);
                        tr5Var = rh5Var;
                        break;
                    } else {
                        tr5Var = new rh5(context, z6cVar);
                        break;
                    }
                    break;
                case 32:
                    tr5Var = new ub9(context, null);
                    break;
                case 33:
                    tr5Var = new am3(context, true);
                    break;
                case 34:
                    nt4 nt4Var = new nt4(context, z6cVar);
                    nt4Var.setIsSingleCell(true);
                    tr5Var = nt4Var;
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
                        hl2 hl2Var = new hl2(i2, 21, this.x, this.e, true);
                        hl2Var.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                        tr5Var3 = hl2Var;
                        tr5Var = tr5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    hl2 hl2Var2 = new hl2(i2, 21, this.x, this.e, true);
                    hl2Var2.getCheckBoxRound().b(d7c.P6, d7c.a7, d7c.e7);
                    tr5Var3 = hl2Var2;
                    tr5Var = tr5Var3;
                case 38:
                    tr5Var = new aq2(context, z6cVar);
                    break;
                case 39:
                case 40:
                    tr5Var = new z3c(context);
                    break;
                case 42:
                    tr5Var3 = new tr5(this.e, d7c.F6, 21, 15, 0, false, true, this.x);
                    tr5Var = tr5Var3;
                    break;
                case 43:
                    tr5Var = new u5c(0, z6cVar, context);
                    break;
                case 44:
                    tr5Var = new bj9(context, false);
                    break;
            }
        } else {
            xrc I = yrc.I(i);
            tr5Var = I != null ? I.d(context, un9Var, this.f, z6cVar) : new View(context);
        }
        if (N(i)) {
            f8c.h(i3, this.S, tr5Var);
        }
        return new en9(tr5Var);
    }

    @Override // zn9
    public void y(vo9 vo9Var) {
        R(vo9Var, this.R);
        P(vo9Var);
    }
}
