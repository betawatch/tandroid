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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class suc extends oa {
    public ii0 I;
    public puc M;
    public puc N;
    public int O;
    public boolean P;
    public dyc Q;
    public boolean R;
    public final uo9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public dyc w;
    public final h8c x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList H = new ArrayList();
    public boolean J = false;
    public final ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final af S = new af(this, 5);

    public suc(uo9 uo9Var, Context context, int i, int i2, boolean z, dyc dycVar, h8c h8cVar) {
        this.d = uo9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = dycVar;
        this.x = h8cVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        gtc I = htc.I(i);
        return I != null && I.g();
    }

    @Override // to9
    public boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        htc G = G(vp9Var.b());
        if (i >= 10000) {
            gtc I = htc.I(i);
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
                puc pucVar = (puc) arrayList.get(i);
                this.Q.a(Integer.valueOf(i), new ArrayList(this.H.subList(pucVar.a, pucVar.b + 1)));
                this.P = false;
            }
        }
    }

    public final htc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.H;
        if (i < arrayList.size()) {
            return (htc) arrayList.get(i);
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
            puc pucVar = (puc) arrayList.get(i2);
            if (i >= pucVar.a && i <= pucVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return l8c.u0(i, this.x);
    }

    public final boolean J(int i) {
        htc G = G(i);
        htc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        puc pucVar = this.N;
        if (pucVar != null) {
            pucVar.b = Math.max(0, this.H.size() - 1);
        }
    }

    public final int M() {
        puc pucVar = new puc();
        this.N = pucVar;
        pucVar.a = this.H.size();
        puc pucVar2 = this.N;
        pucVar2.b = -1;
        this.L.add(pucVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        uo9 uo9Var = this.d;
        if (uo9Var != null && uo9Var.h1() && uo9Var.getSectionsDrawBackground()) {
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
            case j38.S /* 30 */:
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
        uo9 uo9Var = this.d;
        if (uo9Var == null || !uo9Var.g0()) {
            Q(z);
        } else {
            uo9Var.post(new ad8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof e8c) {
            ((e8c) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = n9c.b;
            if (N(vp9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? l8c.b5 : l8c.X5));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        uo9 uo9Var = this.d;
        if (uo9Var == null || !uo9Var.g0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.H;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.M = null;
            this.K.clear();
            this.L.clear();
            dyc dycVar = this.w;
            if (dycVar != null) {
                dycVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(vp9 vp9Var, boolean z) {
        if (vp9Var != null) {
            View view = vp9Var.a;
            int i = vp9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((qi9) view).setReorder(z);
            } else {
                gtc I = htc.I(i);
                if (I != null) {
                    I.a(this.d, view, G(vp9Var.b()));
                }
            }
        }
    }

    public final void S() {
        uo9 uo9Var = this.d;
        if (uo9Var != null) {
            ArrayList arrayList = uo9Var.O2;
            if (arrayList == null) {
                uo9Var.O2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.K;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                puc pucVar = (puc) obj;
                uo9Var.O2.add(Long.valueOf(cn.y2(pucVar.a, pucVar.b)));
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
        dyc dycVar = this.w;
        if (dycVar != null) {
            dycVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        puc pucVar = this.M;
        if (pucVar != null) {
            pucVar.b = Math.max(0, (this.H.size() + (this.J ? 1 : 0)) - 1);
            puc pucVar2 = this.M;
            if (pucVar2.a == pucVar2.b) {
                this.K.remove(pucVar2);
            }
            this.M = null;
        }
    }

    public final void V() {
        puc pucVar = new puc();
        this.M = pucVar;
        pucVar.a = this.H.size() + (this.J ? 1 : 0);
        puc pucVar2 = this.M;
        pucVar2.b = -1;
        this.K.add(pucVar2);
    }

    @Override // zo9
    public final int b() {
        return this.H.size();
    }

    @Override // zo9
    public final int d(int i) {
        htc G = G(i);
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
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(vp9 vp9Var, int i) {
        String str;
        s5c s5cVar;
        ImageReceiver imageReceiver;
        long j;
        xz5 xz5Var;
        String str2;
        htc htcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        uo9 uo9Var = this.d;
        h8c h8cVar = this.x;
        htc G = G(i);
        htc G2 = G(i + 1);
        htc G3 = G(i - 1);
        if (G != null) {
            int i4 = vp9Var.f;
            View view = vp9Var.a;
            boolean J = J(i);
            P(vp9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        aq9 aq9Var = (aq9) view;
                        if (aq9Var.getChildCount() != (G.c == null ? 0 : 1) || aq9Var.getChildAt(0) != G.c) {
                            aq9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                cn.F2(view2);
                                aq9Var.addView(G.c, mgf.c(-1.0f, -1));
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
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? mgf.c(G.A, -1) : mgf.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        ouc oucVar = (ouc) view;
                        oucVar.setMinusHeight(G.A);
                        oucVar.setMinusPadding(the.a(G.z, 1));
                        if (oucVar.getChildCount() != (G.c == null ? 0 : 1) || oucVar.getChildAt(0) != G.c) {
                            oucVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                cn.F2(view4);
                                oucVar.addView(G.c, mgf.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        xr5 xr5Var = (xr5) view;
                        xr5Var.setText(G.m);
                        xr5Var.b(G.g);
                        break;
                    case 2:
                        pic picVar = (pic) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                picVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            picVar.getClass();
                            x57.e0(hwc.w0).g2(picVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            picVar.setEmojiStatic(i5);
                        } else {
                            picVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            picVar.a(charSequence3, G.p);
                            break;
                        } else {
                            picVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        c5c c5cVar = (c5c) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            c5cVar.y = c5cVar.getDefaultImageLeft();
                            c5cVar.s = c5cVar.c(false);
                            p5b p5bVar = c5cVar.a;
                            p5bVar.l(charSequence4, false);
                            p5bVar.i(null);
                            kp kpVar = c5cVar.c;
                            c5cVar.V = null;
                            kpVar.c(null, false, true);
                            c5cVar.h.setVisibility(8);
                            kpVar.setVisibility(8);
                            c5cVar.d.setVisibility(8);
                            yj9 yj9Var = c5cVar.e;
                            yj9Var.setVisibility(8);
                            yj9Var.setPadding(0, cn.M(7.0f), 0, 0);
                            c5cVar.r = J;
                            c5cVar.setWillNotDraw(!J);
                            Switch r0 = c5cVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            c5cVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            c5cVar.y = c5cVar.getDefaultImageLeft();
                            c5cVar.s = c5cVar.c(false);
                            p5b p5bVar2 = c5cVar.a;
                            p5bVar2.l(charSequence5, false);
                            p5bVar2.i(null);
                            kp kpVar2 = c5cVar.c;
                            c5cVar.V = null;
                            kpVar2.c(null, false, true);
                            c5cVar.h.setVisibility(8);
                            kpVar2.setVisibility(8);
                            c5cVar.d.setVisibility(8);
                            yj9 yj9Var2 = c5cVar.e;
                            yj9Var2.setVisibility(8);
                            yj9Var2.setPadding(0, cn.M(7.0f), 0, 0);
                            c5cVar.r = J;
                            c5cVar.setWillNotDraw(!J);
                            Switch r02 = c5cVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            c5cVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    c5cVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        c5cVar.k(charSequence6, J);
                                    } else {
                                        c5cVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                c5cVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    c5cVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    c5cVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = l8c.k6;
                            c5cVar.g(i9, i9);
                        } else if (G.s) {
                            c5cVar.g(l8c.k7, l8c.j7);
                        } else {
                            c5cVar.g(l8c.g6, l8c.A6);
                        }
                        c5cVar.h(45, G.u, true);
                        c5cVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        g5c g5cVar = (g5c) view;
                        if (g5cVar.b == G.d) {
                            g5cVar.setChecked(G.e);
                        }
                        g5cVar.e(null, G.g);
                        g5cVar.f(G.m, G.e, J);
                        g5cVar.b = G.d;
                        if (i4 == 9) {
                            n9c.h(G.e ? l8c.Z5 : l8c.Y5, null, view);
                            break;
                        }
                        break;
                    case 5:
                        u48 u48Var = (u48) view;
                        CharSequence charSequence9 = G.n;
                        u48Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((u48) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            s5c s5cVar2 = (s5c) view;
                            if (TextUtils.isEmpty(G.m)) {
                                s5cVar2.setFixedSize(i4 == 8 ? j38.w3 : 12);
                                s5cVar2.setText("");
                            } else {
                                s5cVar2.setFixedSize(0);
                                s5cVar2.setText(G.m);
                            }
                            if (G.r) {
                                s5cVar2.setTextGravity(17);
                                s5cVar2.getTextView().setWidth(Math.min(ws5.a(s5cVar2.getText(), s5cVar2.getTextView().getPaint()), cn.q.x - cn.M(60.0f)));
                                s5cVar2.getTextView().setPadding(0, cn.M(17.0f), 0, cn.M(17.0f));
                                s5cVar = s5cVar2;
                            } else {
                                s5cVar2.setTextGravity(8388611);
                                s5cVar2.getTextView().setMinWidth(0);
                                s5cVar2.getTextView().setMaxWidth(cn.q.x);
                                s5cVar2.getTextView().setPadding(0, cn.M(10.0f), 0, cn.M(17.0f));
                                s5cVar = s5cVar2;
                            }
                        } else if (i4 == 38) {
                            cq2 cq2Var = (cq2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            cq2Var.a.setText(charSequence10);
                            View view5 = cq2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(m93.h).start();
                            if (G.r) {
                                cq2Var.setColor(l8c.k6);
                                s5cVar = cq2Var;
                            } else if (G.s) {
                                cq2Var.setColor(l8c.j7);
                                s5cVar = cq2Var;
                            } else {
                                cq2Var.setColor(l8c.A6);
                                s5cVar = cq2Var;
                            }
                        } else {
                            s5cVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!uo9Var.h1()) {
                            Drawable X0 = l8c.X0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, l8c.u0(l8c.V6, h8cVar));
                            if (!this.n) {
                                s5cVar.setBackground(X0);
                                break;
                            } else {
                                int i10 = l8c.c5;
                                s5cVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == l8c.u0(i10, h8cVar) ? new ruc(i10, h8cVar) : new ColorDrawable(I(i10)), X0}));
                                break;
                            }
                        } else {
                            s5cVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        qm3 qm3Var = (qm3) view;
                        int i11 = qm3Var.a;
                        TextView textView = qm3Var.b;
                        TextView textView2 = qm3Var.c;
                        RadioButton radioButton = qm3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            qm3Var.a(G.g, true);
                        } else {
                            qm3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            qm3Var.e = J;
                            qm3Var.b();
                            qm3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            qm3Var.e = J;
                            qm3Var.b();
                            qm3Var.setWillNotDraw(!J);
                        }
                        qm3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        ewc ewcVar = (ewc) view;
                        ewcVar.g(i3, G, J);
                        if (i4 == 12) {
                            ewcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        ewc ewcVar2 = (ewc) view;
                        ewcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        ewcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        ewcVar2.setAddButtonVisible(!G.e);
                        ewcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        l6b l6bVar = (l6b) view;
                        l6bVar.b(G.A, null, G.q);
                        l6bVar.setMinAllowedIndex((int) G.C);
                        l6bVar.setCallback(new jzb((Object) G, (byte) 15));
                        break;
                    case 15:
                        n6b n6bVar = (n6b) view;
                        n6bVar.d(G.A, (m6b) G.H, G.D);
                        n6bVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        qi9 qi9Var = (qi9) view;
                        qi9Var.d.a(G.e, false);
                        qi9Var.setReorder(this.R);
                        Object obj3 = G.H;
                        if (obj3 instanceof ui9) {
                            qi9Var.a((ui9) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        pi9 pi9Var = (pi9) view;
                        pi9Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof ui9) {
                            ui9 ui9Var = (ui9) obj4;
                            le0 le0Var = pi9Var.a;
                            int[] iArr = pi9Var.r;
                            TextView textView3 = pi9Var.d;
                            ImageReceiver imageReceiver2 = pi9Var.b;
                            int i12 = hwc.w0;
                            pi9Var.c.setText(pq7.v1(i12).D1(hwc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            fi7 fi7Var = ui9Var.e;
                            if (fi7Var != null) {
                                spannableStringBuilder.append(u24.m(fi7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (ui9Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = cn.q.x - cn.M(80.0f);
                                int a = ui9Var.a() - 1;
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
                            TLRPC.MessageMedia q1 = fi7.q1(ui9Var.e);
                            if (q1 != null) {
                                TLRPC.Photo photo = q1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize y = ok4.y(photo.sizes, cn.M(36.0f), true, null, true);
                                    xz5 f = xz5.f(y, q1.photo);
                                    fi7 fi7Var2 = ui9Var.e;
                                    imageReceiver2.b0(f, "36_36", fi7Var2.I1, y == null ? 0L : y.size, null, fi7Var2, 0);
                                    imageReceiver2.p0(cn.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = q1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize y2 = ok4.y(document2.thumbs, cn.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = q1.document;
                                        if (y2 == null) {
                                            xz5 b2 = xz5.b(document3);
                                            j = q1.document.size;
                                            str2 = "g";
                                            xz5Var = b2;
                                        } else {
                                            xz5 f2 = xz5.f(y2, document3);
                                            j = y2.size;
                                            xz5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        fi7 fi7Var3 = ui9Var.e;
                                        imageReceiver3.b0(xz5Var, str2, fi7Var3.I1, j5, null, fi7Var3, 0);
                                        imageReceiver3.p0(cn.M(6.0f));
                                    }
                                }
                                pi9Var.s = J;
                                pi9Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            le0Var.q(hwc.h(i12).f());
                            imageReceiver.T(hwc.h(i12).f(), le0Var, null);
                            imageReceiver.p0(cn.M(56.0f));
                            pi9Var.s = J;
                            pi9Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        klb klbVar = (klb) view;
                        int i14 = G.A;
                        ykb ykbVar = (ykb) G.H;
                        yr1 yr1Var = new yr1(this, G, b);
                        klbVar.y = i14;
                        klbVar.H = yr1Var;
                        klbVar.e(ykbVar, false);
                        break;
                    case 24:
                        ((nm1) view).set((mm1) G.H);
                        break;
                    case 25:
                        om1 om1Var = (om1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        bo boVar = om1Var.b;
                        h8c h8cVar2 = om1Var.a;
                        TextView textView4 = om1Var.c;
                        TextView textView5 = om1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(xo6.M0(2131747986, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(xo6.M0(2131747989, null));
                                z = false;
                                htcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                htcVar = G;
                                textView5.setText(xo6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(xo6.M0(2131747990, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            htcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(xo6.M0(2131747987, null));
                                    textView5.setText(xo6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = htcVar;
                                break;
                            } else {
                                textView4.setText(xo6.M0(2131747988, null));
                                textView5.setText(xo6.Q(r4.from_date) + " - " + xo6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        n9c.X(textView5, z ? l8c.j7 : l8c.s6, h8cVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) om1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        boVar.setText(pm1.L(spannableStringBuilder3, boVar.getPaint(), 1.1f, cn.M(0.33f), false));
                        n9c.X(boVar, c < 0 ? l8c.k7 : l8c.f8, h8cVar2);
                        om1Var.f = J;
                        om1Var.setWillNotDraw(!J);
                        G = htcVar;
                    case 27:
                        vtb vtbVar = (vtb) view;
                        long j6 = vtbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            vtbVar.d(false, true);
                            vtbVar.set(G.H);
                            vtbVar.f.setVisibility(8);
                            vtbVar.h.setVisibility(0);
                            vtbVar.c(G.e, z7);
                            vtbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        vtbVar.d(false, true);
                        vtbVar.set(G.H);
                        vtbVar.f.setVisibility(8);
                        vtbVar.h.setVisibility(0);
                        vtbVar.c(G.e, z7);
                        vtbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            n9c.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            n9c.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((quc) view).setHeight(G.A);
                        break;
                    case 29:
                        l71 l71Var = (l71) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof m71) {
                            p5b p5bVar3 = l71Var.c;
                            e9b e9bVar = l71Var.b;
                            l71Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((m71) obj6).a;
                            l71Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            p5b p5bVar4 = l71Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = l71Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                r71[] r71VarArr = r71.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                p5bVar4.l(str4, false);
                            } else {
                                p5bVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(l71Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = l71Var.f;
                            x57.i(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = u24.m(spannableStringBuilder4, e9bVar.getPaint().getFontMetricsInt(), false, null, 0);
                            fi7.O5(m, l71Var.f.entities, e9bVar.getPaint().getFontMetricsInt(), false);
                            e9bVar.setText(m);
                            int i15 = l71Var.f.views;
                            if (i15 == 0) {
                                p5bVar3.l(xo6.a0(null, null, 2131747793, new Object[0]), false);
                            } else {
                                p5bVar3.l(xo6.G(i15, "Clicks", new Object[0]), false);
                            }
                            p5bVar3.requestLayout();
                            l71Var.invalidate();
                            break;
                        }
                        break;
                    case j38.S /* 30 */:
                        i6c i6cVar = (i6c) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        i6cVar.b.l(charSequence14, false);
                        i6cVar.a.setImageResource(i16);
                        i6cVar.setDivider(J);
                        n9c.h(l8c.b5, this.S, i6cVar);
                        break;
                    case 31:
                        vh5 vh5Var = (vh5) view;
                        if (!TextUtils.equals(vh5Var.getText(), G.m)) {
                            vh5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            vh5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        tc9 tc9Var = (tc9) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = xo6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof kyc) {
                                }
                                tc9Var.F0 = z8;
                                tc9Var.G0 = r11;
                                tc9Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                tc9Var.v(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                tc9Var.u(G.e, false);
                                tc9Var.P = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof kyc) {
                            }
                            tc9Var.F0 = z82;
                            tc9Var.G0 = r11;
                            tc9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            tc9Var.v(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            tc9Var.u(G.e, false);
                            tc9Var.P = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? uwc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? hh2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!hh2.T(chat) || chat.megagroup) ? xo6.H(' ', "Members", chat.participants_count) : xo6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = uwc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    kyc kycVar = obj822 instanceof kyc ? (kyc) obj822 : null;
                                    tc9Var.F0 = z822;
                                    tc9Var.G0 = kycVar;
                                    tc9Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    tc9Var.v(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    tc9Var.u(G.e, false);
                                    tc9Var.P = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof kyc) {
                            }
                            tc9Var.F0 = z8222;
                            tc9Var.G0 = kycVar;
                            tc9Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            tc9Var.v(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            tc9Var.u(G.e, false);
                            tc9Var.P = J;
                        }
                        break;
                    case 33:
                        cm3 cm3Var = (cm3) view;
                        Object obj9 = G.H;
                        fi7 fi7Var4 = obj9 instanceof fi7 ? (fi7) obj9 : null;
                        cm3Var.v2 = J;
                        if (fi7Var4 != null) {
                            cm3Var.b0(fi7.E0(fi7Var4.k), fi7Var4, fi7Var4.k.date, false, false);
                            break;
                        } else {
                            cm3Var.b0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((pt4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        jl2 jl2Var = (jl2) view;
                        jl2Var.setPad(G.i);
                        jl2Var.e(G.m, "", G.e, J, jl2Var.a == G.d);
                        jl2Var.a = G.d;
                        jl2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            il2 il2Var = jl2Var.w;
                            if (il2Var != null) {
                                kp kpVar3 = (kp) il2Var.c;
                                kpVar3.a();
                                kpVar3.setText(charSequence16);
                                View view6 = il2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(m93.h).start();
                                if (onClickListener != null) {
                                    il2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        jl2 jl2Var2 = (jl2) view;
                        jl2Var2.setPad(G.i);
                        jl2Var2.setUserOrChat((TLObject) G.H);
                        jl2Var2.c(G.e, jl2Var2.a == G.d);
                        jl2Var2.a = G.d;
                        jl2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        f5c f5cVar = (f5c) view;
                        f5cVar.d(G.m.toString(), G.e, J, f5cVar.a == G.d);
                        f5cVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = f5cVar.getCheckBox();
                        int i17 = G.A == 0 ? l8c.G6 : l8c.l7;
                        int i18 = l8c.H6;
                        int i19 = l8c.X5;
                        checkBox.d(i17, i18, i19, i19);
                        f5cVar.a = G.d;
                        f5cVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                f5cVar.a(new y9c((Object) G, (Object) f5cVar, (byte) 25), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = f5cVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        xr5 xr5Var2 = (xr5) view;
                        xr5Var2.c(G.p, xr5Var2.a == G.d);
                        xr5Var2.a = G.d;
                        break;
                    case 43:
                        b7c b7cVar = (b7c) view;
                        b7cVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                b7cVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                b7cVar.b(charSequence17, J);
                            }
                        }
                        b7cVar.setIcon(G.k);
                        break;
                    case 44:
                        ((bk9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                gtc I = htc.I(i4);
                if (I != null) {
                    I.b(vp9Var.a, G, J, this, uo9Var instanceof yuc ? (yuc) uo9Var : null);
                }
            }
            kyc kycVar2 = G.G;
            if (kycVar2 != null) {
                kycVar2.a(view);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public vp9 x(ViewGroup viewGroup, int i) {
        View aq9Var;
        View xr5Var;
        View xr5Var2;
        View u48Var;
        int i2;
        xr5 xr5Var3;
        boolean z = this.n;
        int i3 = z ? l8c.b5 : l8c.X5;
        uo9 uo9Var = this.d;
        h8c h8cVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            int i4 = 8;
            switch (i) {
                case -5:
                    aq9Var = new aq9(context);
                    aq9Var.setTag(-33024);
                    xr5Var = aq9Var;
                    break;
                case -4:
                case -1:
                    aq9Var = new p89(context, (byte) 19);
                    if (i == -4) {
                        aq9Var.setTag(-33024);
                    }
                    xr5Var = aq9Var;
                    break;
                case -3:
                    ouc oucVar = new ouc(context);
                    oucVar.a = 0;
                    xr5Var = oucVar;
                    break;
                case -2:
                    xr5Var = new p89(context, (byte) 20);
                    break;
                case 0:
                    if (!z) {
                        xr5Var = new xr5(context, h8cVar);
                        break;
                    } else {
                        xr5Var = new xr5(this.e, l8c.F6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    xr5Var2 = new xr5(this.e, l8c.A6, 17, 15, false, this.x);
                    xr5Var = xr5Var2;
                    break;
                case 2:
                    xr5Var = new pic(context, h8cVar);
                    break;
                case 3:
                    c5c c5cVar = new c5c(context, h8cVar);
                    c5cVar.setCompactLayout(this.s);
                    xr5Var = c5cVar;
                    break;
                case 4:
                case 9:
                    g5c g5cVar = new g5c(context, h8cVar);
                    if (i == 9) {
                        g5cVar.setDrawCheckRipple(true);
                        g5cVar.d(l8c.a6, l8c.I6, l8c.J6, l8c.K6, l8c.L6);
                        g5cVar.setTypeface(cn.o());
                        g5cVar.setHeight(56);
                    }
                    xr5Var = g5cVar;
                    break;
                case 5:
                case 6:
                    u48Var = new u48(21, 60, this.x, this.e, i == 6);
                    xr5Var = u48Var;
                    break;
                case 7:
                case 8:
                default:
                    xr5Var = new s5c(context, h8cVar);
                    break;
                case 10:
                    qm3 qm3Var = new qm3(context);
                    qm3Var.f = 23;
                    TextView textView = new TextView(context);
                    qm3Var.b = textView;
                    n9c.X(textView, l8c.A6, null);
                    j19.x(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                    boolean z2 = xo6.a0;
                    qm3Var.addView(textView, mgf.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    qm3Var.c = textView2;
                    n9c.X(textView2, l8c.C6, null);
                    j19.x(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((xo6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    qm3Var.addView(textView2, mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    qm3Var.d = radioButton;
                    radioButton.setSize(cn.M(20.0f));
                    n9c.O(radioButton, l8c.a7, l8c.b7, null);
                    qm3Var.addView(radioButton, mgf.d(22, 22.0f, (xo6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    qm3Var.b();
                    qm3Var.setHorizontalPadding(21);
                    xr5Var = qm3Var;
                    break;
                case 11:
                case 12:
                    ewc ewcVar = new ewc(context, 6, i != 12 ? 0 : 3, false);
                    ewcVar.setSelfAsSavedMessages(true);
                    xr5Var = ewcVar;
                    break;
                case 13:
                    xr5Var2 = new ewc(6, 0, null, this.e, false, true);
                    xr5Var = xr5Var2;
                    break;
                case 14:
                    xr5Var = new l6b(context, h8cVar);
                    break;
                case 15:
                    xr5Var = new n6b(context, h8cVar);
                    break;
                case 16:
                    xr5Var = new qi9(h8cVar, context, this.Q != null);
                    break;
                case 17:
                    xr5Var = new pi9(context, h8cVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.I == null) {
                        this.I = new ii0((h8c) null);
                    }
                    u48Var = new klb(this.e, this.f, i - 18, this.I, this.h);
                    xr5Var = u48Var;
                    break;
                case 24:
                    xr5Var = new nm1(context, h8cVar);
                    break;
                case 25:
                    xr5Var = new om1(context, h8cVar);
                    break;
                case 26:
                    xr5 xr5Var4 = new xr5(this.e, l8c.A6, 23, 20, 0, false, false, this.x);
                    xr5Var4.setTextSize(20.0f);
                    xr5Var3 = xr5Var4;
                    xr5Var = xr5Var3;
                    break;
                case 27:
                    vtb vtbVar = new vtb(context, h8cVar);
                    vtbVar.d(false, false);
                    xr5Var = vtbVar;
                    break;
                case 28:
                    aq9Var = new quc(context);
                    aq9Var.setTag(-33024);
                    xr5Var = aq9Var;
                    break;
                case 29:
                    xr5Var = new l71(context, h8cVar);
                    break;
                case j38.S /* 30 */:
                    xr5Var = new i6c(context, h8cVar);
                    break;
                case 31:
                    if (uo9Var != null && uo9Var.h1()) {
                        vh5 vh5Var = new vh5(28, h8cVar, context);
                        vh5Var.setNoBackground(true);
                        xr5Var = vh5Var;
                        break;
                    } else {
                        xr5Var = new vh5(context, h8cVar);
                        break;
                    }
                    break;
                case 32:
                    xr5Var = new tc9(context, null);
                    break;
                case 33:
                    xr5Var = new cm3(context, true);
                    break;
                case 34:
                    pt4 pt4Var = new pt4(context, h8cVar);
                    pt4Var.setIsSingleCell(true);
                    xr5Var = pt4Var;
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
                        jl2 jl2Var = new jl2(i2, 21, this.x, this.e, true);
                        jl2Var.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                        xr5Var3 = jl2Var;
                        xr5Var = xr5Var3;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    jl2 jl2Var2 = new jl2(i2, 21, this.x, this.e, true);
                    jl2Var2.getCheckBoxRound().b(l8c.P6, l8c.a7, l8c.e7);
                    xr5Var3 = jl2Var2;
                    xr5Var = xr5Var3;
                case 38:
                    xr5Var = new cq2(context, h8cVar);
                    break;
                case 39:
                case 40:
                    xr5Var = new f5c(context);
                    break;
                case 42:
                    xr5Var3 = new xr5(this.e, l8c.F6, 21, 15, 0, false, true, this.x);
                    xr5Var = xr5Var3;
                    break;
                case 43:
                    xr5Var = new b7c(0, h8cVar, context);
                    break;
                case 44:
                    xr5Var = new bk9(context, false);
                    break;
            }
        } else {
            gtc I = htc.I(i);
            xr5Var = I != null ? I.d(context, uo9Var, this.f, h8cVar) : new View(context);
        }
        if (N(i)) {
            n9c.h(i3, this.S, xr5Var);
        }
        return new eo9(xr5Var);
    }

    @Override // zo9
    public void y(vp9 vp9Var) {
        R(vp9Var, this.R);
        P(vp9Var);
    }
}
