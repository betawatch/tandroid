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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class kfc extends la {
    public lg0 F;
    public hfc J;
    public hfc K;
    public int L;
    public boolean M;
    public iic N;
    public boolean O;
    public final lc9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public iic w;
    public final rtb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final nd P = new nd(this, 5);

    public kfc(lc9 lc9Var, Context context, int i, int i2, boolean z, iic iicVar, rtb rtbVar) {
        this.d = lc9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = iicVar;
        this.x = rtbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        aec H = bec.H(i);
        return H != null && H.g();
    }

    @Override // kc9
    public boolean D(od9 od9Var) {
        int i = od9Var.f;
        bec G = G(od9Var.b());
        if (i >= 10000) {
            aec H = bec.H(i);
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
                hfc hfcVar = (hfc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(hfcVar.a, hfcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final bec G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (bec) arrayList.get(i);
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
            hfc hfcVar = (hfc) arrayList.get(i2);
            if (i >= hfcVar.a && i <= hfcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return wtb.v0(i, this.x);
    }

    public final boolean J(int i) {
        bec G = G(i);
        bec G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        hfc hfcVar = this.K;
        if (hfcVar != null) {
            hfcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        hfc hfcVar = new hfc();
        this.K = hfcVar;
        hfcVar.a = this.E.size();
        hfc hfcVar2 = this.K;
        hfcVar2.b = -1;
        this.I.add(hfcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        lc9 lc9Var = this.d;
        if (lc9Var != null && lc9Var.g1() && lc9Var.getSectionsDrawBackground()) {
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
            case ds7.S /* 30 */:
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
        lc9 lc9Var = this.d;
        if (lc9Var == null || !lc9Var.e0()) {
            Q(z);
        } else {
            lc9Var.post(new q88((byte) 24, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof otb) {
            ((otb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = uub.b;
            if (N(od9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? wtb.h5 : wtb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        lc9 lc9Var = this.d;
        if (lc9Var == null || !lc9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            iic iicVar = this.w;
            if (iicVar != null) {
                iicVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(od9 od9Var, boolean z) {
        if (od9Var != null) {
            View view = od9Var.a;
            int i = od9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((f69) view).setReorder(z);
            } else {
                aec H = bec.H(i);
                if (H != null) {
                    H.a(this.d, view, G(od9Var.b()));
                }
            }
        }
    }

    public final void S() {
        lc9 lc9Var = this.d;
        if (lc9Var != null) {
            ArrayList arrayList = lc9Var.L2;
            if (arrayList == null) {
                lc9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                hfc hfcVar = (hfc) obj;
                lc9Var.L2.add(Long.valueOf(ol.v2(hfcVar.a, hfcVar.b)));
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
        iic iicVar = this.w;
        if (iicVar != null) {
            iicVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        hfc hfcVar = this.J;
        if (hfcVar != null) {
            hfcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            hfc hfcVar2 = this.J;
            if (hfcVar2.a == hfcVar2.b) {
                this.H.remove(hfcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        hfc hfcVar = new hfc();
        this.J = hfcVar;
        hfcVar.a = this.E.size() + (this.G ? 1 : 0);
        hfc hfcVar2 = this.J;
        hfcVar2.b = -1;
        this.H.add(hfcVar2);
    }

    @Override // rc9
    public final int b() {
        return this.E.size();
    }

    @Override // rc9
    public final int d(int i) {
        bec G = G(i);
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(od9 od9Var, int i) {
        String str;
        frb frbVar;
        ImageReceiver imageReceiver;
        long j;
        cr5 cr5Var;
        String str2;
        bec becVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        lc9 lc9Var = this.d;
        rtb rtbVar = this.x;
        bec G = G(i);
        bec G2 = G(i + 1);
        bec G3 = G(i - 1);
        if (G != null) {
            int i4 = od9Var.f;
            View view = od9Var.a;
            boolean J = J(i);
            P(od9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        td9 td9Var = (td9) view;
                        if (td9Var.getChildCount() != (G.c == null ? 0 : 1) || td9Var.getChildAt(0) != G.c) {
                            td9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                ol.C2(view2);
                                td9Var.addView(G.c, sye.c(-1.0f, -1));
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
                                ol.C2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? sye.c(G.A, -1) : sye.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        gfc gfcVar = (gfc) view;
                        gfcVar.setMinusHeight(G.A);
                        gfcVar.setMinusPadding(a0e.a(G.z, 1));
                        if (gfcVar.getChildCount() != (G.c == null ? 0 : 1) || gfcVar.getChildAt(0) != G.c) {
                            gfcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                ol.C2(view4);
                                gfcVar.addView(G.c, sye.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        fj5 fj5Var = (fj5) view;
                        fj5Var.setText(G.m);
                        fj5Var.b(G.g);
                        break;
                    case 2:
                        o3c o3cVar = (o3c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                o3cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            o3cVar.getClass();
                            gw6.d0(xgc.t0).f2(o3cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            o3cVar.setEmojiStatic(i5);
                        } else {
                            o3cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            o3cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            o3cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        pqb pqbVar = (pqb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            pqbVar.x = pqbVar.getDefaultImageLeft();
                            pqbVar.s = pqbVar.c(false);
                            tra traVar = pqbVar.a;
                            traVar.l(charSequence4, false);
                            traVar.i(null);
                            un unVar = pqbVar.c;
                            pqbVar.R = null;
                            unVar.c(null, false, true);
                            pqbVar.h.setVisibility(8);
                            unVar.setVisibility(8);
                            pqbVar.d.setVisibility(8);
                            n79 n79Var = pqbVar.e;
                            n79Var.setVisibility(8);
                            n79Var.setPadding(0, ol.M(7.0f), 0, 0);
                            pqbVar.r = J;
                            pqbVar.setWillNotDraw(!J);
                            Switch r0 = pqbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            pqbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            pqbVar.x = pqbVar.getDefaultImageLeft();
                            pqbVar.s = pqbVar.c(false);
                            tra traVar2 = pqbVar.a;
                            traVar2.l(charSequence5, false);
                            traVar2.i(null);
                            un unVar2 = pqbVar.c;
                            pqbVar.R = null;
                            unVar2.c(null, false, true);
                            pqbVar.h.setVisibility(8);
                            unVar2.setVisibility(8);
                            pqbVar.d.setVisibility(8);
                            n79 n79Var2 = pqbVar.e;
                            n79Var2.setVisibility(8);
                            n79Var2.setPadding(0, ol.M(7.0f), 0, 0);
                            pqbVar.r = J;
                            pqbVar.setWillNotDraw(!J);
                            Switch r02 = pqbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            pqbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    pqbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        pqbVar.k(charSequence6, J);
                                    } else {
                                        pqbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                pqbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    pqbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    pqbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = wtb.q6;
                            pqbVar.g(i9, i9);
                        } else if (G.s) {
                            pqbVar.g(wtb.q7, wtb.p7);
                        } else {
                            pqbVar.g(wtb.m6, wtb.G6);
                        }
                        pqbVar.h(45, G.u, true);
                        pqbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        tqb tqbVar = (tqb) view;
                        if (tqbVar.b == G.d) {
                            tqbVar.setChecked(G.e);
                        }
                        tqbVar.e(null, G.g);
                        tqbVar.f(G.m, G.e, J);
                        tqbVar.b = G.d;
                        if (i4 == 9) {
                            uub.h(G.e ? wtb.f6 : wtb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        pt7 pt7Var = (pt7) view;
                        CharSequence charSequence9 = G.n;
                        pt7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((pt7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            frb frbVar2 = (frb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                frbVar2.setFixedSize(i4 == 8 ? ds7.w3 : 12);
                                frbVar2.setText("");
                            } else {
                                frbVar2.setFixedSize(0);
                                frbVar2.setText(G.m);
                            }
                            if (G.r) {
                                frbVar2.setTextGravity(17);
                                frbVar2.getTextView().setWidth(Math.min(ek5.a(frbVar2.getText(), frbVar2.getTextView().getPaint()), ol.q.x - ol.M(60.0f)));
                                frbVar2.getTextView().setPadding(0, ol.M(17.0f), 0, ol.M(17.0f));
                                frbVar = frbVar2;
                            } else {
                                frbVar2.setTextGravity(8388611);
                                frbVar2.getTextView().setMinWidth(0);
                                frbVar2.getTextView().setMaxWidth(ol.q.x);
                                frbVar2.getTextView().setPadding(0, ol.M(10.0f), 0, ol.M(17.0f));
                                frbVar = frbVar2;
                            }
                        } else if (i4 == 38) {
                            cn2 cn2Var = (cn2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            cn2Var.a.setText(charSequence10);
                            View view5 = cn2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h).start();
                            if (G.r) {
                                cn2Var.setColor(wtb.q6);
                                frbVar = cn2Var;
                            } else if (G.s) {
                                cn2Var.setColor(wtb.p7);
                                frbVar = cn2Var;
                            } else {
                                cn2Var.setColor(wtb.G6);
                                frbVar = cn2Var;
                            }
                        } else {
                            frbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!lc9Var.g1()) {
                            Drawable V0 = wtb.V0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, wtb.v0(wtb.b7, rtbVar));
                            if (!this.n) {
                                frbVar.setBackground(V0);
                                break;
                            } else {
                                int i10 = wtb.i5;
                                frbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == wtb.v0(i10, rtbVar) ? new jfc(i10, rtbVar) : new ColorDrawable(I(i10)), V0}));
                                break;
                            }
                        } else {
                            frbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        ai3 ai3Var = (ai3) view;
                        int i11 = ai3Var.a;
                        TextView textView = ai3Var.b;
                        TextView textView2 = ai3Var.c;
                        RadioButton radioButton = ai3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            ai3Var.a(G.g, true);
                        } else {
                            ai3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            ai3Var.e = J;
                            ai3Var.b();
                            ai3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            ai3Var.e = J;
                            ai3Var.b();
                            ai3Var.setWillNotDraw(!J);
                        }
                        ai3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        ugc ugcVar = (ugc) view;
                        ugcVar.g(i3, G, J);
                        if (i4 == 12) {
                            ugcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        ugc ugcVar2 = (ugc) view;
                        ugcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        ugcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        ugcVar2.setAddButtonVisible(!G.e);
                        ugcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        rsa rsaVar = (rsa) view;
                        rsaVar.b(G.A, null, G.q);
                        rsaVar.setMinAllowedIndex((int) G.C);
                        rsaVar.setCallback(new dzb(G, (byte) 4));
                        break;
                    case 15:
                        tsa tsaVar = (tsa) view;
                        tsaVar.d(G.A, (ssa) G.H, G.D);
                        tsaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        f69 f69Var = (f69) view;
                        f69Var.d.a(G.e, false);
                        f69Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof j69) {
                            f69Var.a((j69) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        e69 e69Var = (e69) view;
                        e69Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof j69) {
                            j69 j69Var = (j69) obj4;
                            oc0 oc0Var = e69Var.a;
                            int[] iArr = e69Var.r;
                            TextView textView3 = e69Var.d;
                            ImageReceiver imageReceiver2 = e69Var.b;
                            int i12 = xgc.t0;
                            e69Var.c.setText(yg7.s1(i12).A1(xgc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            s87 s87Var = j69Var.e;
                            if (s87Var != null) {
                                spannableStringBuilder.append(sx3.m(s87Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (j69Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = ol.q.x - ol.M(80.0f);
                                int a = j69Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + ol.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia m1 = s87.m1(j69Var.e);
                            if (m1 != null) {
                                TLRPC.Photo photo = m1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = pe4.x(photo.sizes, ol.M(36.0f), true, null, true);
                                    cr5 f = cr5.f(x, m1.photo);
                                    s87 s87Var2 = j69Var.e;
                                    imageReceiver2.c0(f, "36_36", s87Var2.I1, x == null ? 0L : x.size, null, s87Var2, 0);
                                    imageReceiver2.q0(ol.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = m1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = pe4.x(document2.thumbs, ol.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = m1.document;
                                        if (x2 == null) {
                                            cr5 b2 = cr5.b(document3);
                                            j = m1.document.size;
                                            str2 = "g";
                                            cr5Var = b2;
                                        } else {
                                            cr5 f2 = cr5.f(x2, document3);
                                            j = x2.size;
                                            cr5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        s87 s87Var3 = j69Var.e;
                                        imageReceiver3.c0(cr5Var, str2, s87Var3.I1, j5, null, s87Var3, 0);
                                        imageReceiver3.q0(ol.M(6.0f));
                                    }
                                }
                                e69Var.s = J;
                                e69Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            oc0Var.q(xgc.h(i12).f());
                            imageReceiver.U(xgc.h(i12).f(), oc0Var, null);
                            imageReceiver.q0(ol.M(56.0f));
                            e69Var.s = J;
                            e69Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        m7b m7bVar = (m7b) view;
                        int i14 = G.A;
                        a7b a7bVar = (a7b) G.H;
                        wp1 wp1Var = new wp1(this, G, b);
                        m7bVar.y = i14;
                        m7bVar.E = wp1Var;
                        m7bVar.e(a7bVar, false);
                        break;
                    case 24:
                        ((hk1) view).set((gk1) G.H);
                        break;
                    case 25:
                        ik1 ik1Var = (ik1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        nm nmVar = ik1Var.b;
                        rtb rtbVar2 = ik1Var.a;
                        TextView textView4 = ik1Var.c;
                        TextView textView5 = ik1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(of6.M0(2131748098, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(of6.M0(2131748101, null));
                                z = false;
                                becVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                becVar = G;
                                textView5.setText(of6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(of6.M0(2131748102, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            becVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(of6.M0(2131748099, null));
                                    textView5.setText(of6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = becVar;
                                break;
                            } else {
                                textView4.setText(of6.M0(2131748100, null));
                                textView5.setText(of6.Q(r4.from_date) + " - " + of6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        uub.X(textView5, z ? wtb.p7 : wtb.y6, rtbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) ik1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        nmVar.setText(jk1.L(spannableStringBuilder3, nmVar.getPaint(), 1.1f, ol.M(0.33f), false));
                        uub.X(nmVar, c < 0 ? wtb.q7 : wtb.l8, rtbVar2);
                        ik1Var.f = J;
                        ik1Var.setWillNotDraw(!J);
                        G = becVar;
                    case 27:
                        qfb qfbVar = (qfb) view;
                        long j6 = qfbVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            qfbVar.d(false, true);
                            qfbVar.set(G.H);
                            qfbVar.f.setVisibility(8);
                            qfbVar.h.setVisibility(0);
                            qfbVar.c(G.e, z7);
                            qfbVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        qfbVar.d(false, true);
                        qfbVar.set(G.H);
                        qfbVar.f.setVisibility(8);
                        qfbVar.h.setVisibility(0);
                        qfbVar.c(G.e, z7);
                        qfbVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            uub.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            uub.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((ifc) view).setHeight(G.A);
                        break;
                    case 29:
                        j51 j51Var = (j51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof k51) {
                            tra traVar3 = j51Var.c;
                            kva kvaVar = j51Var.b;
                            j51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((k51) obj6).a;
                            j51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            tra traVar4 = j51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = j51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                p51[] p51VarArr = p51.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                traVar4.l(str4, false);
                            } else {
                                traVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(j51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = j51Var.f;
                            gw6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = sx3.m(spannableStringBuilder4, kvaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            s87.B5(m, j51Var.f.entities, kvaVar.getPaint().getFontMetricsInt(), false);
                            kvaVar.setText(m);
                            int i15 = j51Var.f.views;
                            if (i15 == 0) {
                                traVar3.l(of6.a0(null, null, 2131747945, new Object[0]), false);
                            } else {
                                traVar3.l(of6.G(i15, "Clicks", new Object[0]), false);
                            }
                            traVar3.requestLayout();
                            j51Var.invalidate();
                            break;
                        }
                        break;
                    case ds7.S /* 30 */:
                        urb urbVar = (urb) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        urbVar.b.l(charSequence14, false);
                        urbVar.a.setImageResource(i16);
                        urbVar.setDivider(J);
                        uub.h(wtb.h5, this.P, urbVar);
                        break;
                    case 31:
                        g95 g95Var = (g95) view;
                        if (!TextUtils.equals(g95Var.getText(), G.m)) {
                            g95Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            g95Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        k09 k09Var = (k09) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = of6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof pic) {
                                }
                                k09Var.D0 = z8;
                                k09Var.E0 = r11;
                                k09Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                k09Var.y(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                k09Var.x(G.e, false);
                                k09Var.N = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof pic) {
                            }
                            k09Var.D0 = z82;
                            k09Var.E0 = r11;
                            k09Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            k09Var.y(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            k09Var.x(G.e, false);
                            k09Var.N = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? lhc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? ne2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!ne2.T(chat) || chat.megagroup) ? of6.H(' ', "Members", chat.participants_count) : of6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = lhc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    pic picVar = obj822 instanceof pic ? (pic) obj822 : null;
                                    k09Var.D0 = z822;
                                    k09Var.E0 = picVar;
                                    k09Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    k09Var.y(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    k09Var.x(G.e, false);
                                    k09Var.N = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof pic) {
                            }
                            k09Var.D0 = z8222;
                            k09Var.E0 = picVar;
                            k09Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            k09Var.y(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            k09Var.x(G.e, false);
                            k09Var.N = J;
                        }
                        break;
                    case 33:
                        mh3 mh3Var = (mh3) view;
                        Object obj9 = G.H;
                        s87 s87Var4 = obj9 instanceof s87 ? (s87) obj9 : null;
                        mh3Var.t2 = J;
                        if (s87Var4 != null) {
                            mh3Var.f0(s87.B0(s87Var4.k), s87Var4, s87Var4.k.date, false, false);
                            break;
                        } else {
                            mh3Var.f0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((kn4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ii2 ii2Var = (ii2) view;
                        ii2Var.setPad(G.i);
                        ii2Var.e(G.m, "", G.e, J, ii2Var.a == G.d);
                        ii2Var.a = G.d;
                        ii2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            hi2 hi2Var = ii2Var.w;
                            if (hi2Var != null) {
                                un unVar3 = (un) hi2Var.c;
                                unVar3.a();
                                unVar3.setText(charSequence16);
                                View view6 = hi2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h).start();
                                if (onClickListener != null) {
                                    hi2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ii2 ii2Var2 = (ii2) view;
                        ii2Var2.setPad(G.i);
                        ii2Var2.setUserOrChat((TLObject) G.H);
                        ii2Var2.c(G.e, ii2Var2.a == G.d);
                        ii2Var2.a = G.d;
                        ii2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        sqb sqbVar = (sqb) view;
                        sqbVar.d(G.m.toString(), G.e, J, sqbVar.a == G.d);
                        sqbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = sqbVar.getCheckBox();
                        int i17 = G.A == 0 ? wtb.M6 : wtb.r7;
                        int i18 = wtb.N6;
                        int i19 = wtb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        sqbVar.a = G.d;
                        sqbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                sqbVar.a(new bac(G, sqbVar, (byte) 7), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = sqbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        fj5 fj5Var2 = (fj5) view;
                        fj5Var2.c(G.p, fj5Var2.a == G.d);
                        fj5Var2.a = G.d;
                        break;
                    case 43:
                        nsb nsbVar = (nsb) view;
                        nsbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                nsbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                nsbVar.b(charSequence17, J);
                            }
                        }
                        nsbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((q79) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                aec H2 = bec.H(i4);
                if (H2 != null) {
                    H2.b(od9Var.a, G, J, this, lc9Var instanceof pfc ? (pfc) lc9Var : null);
                }
            }
            pic picVar2 = G.G;
            if (picVar2 != null) {
                picVar2.a(view);
            }
        }
    }

    @Override // rc9
    public od9 x(ViewGroup viewGroup, int i) {
        View td9Var;
        View fj5Var;
        View fj5Var2;
        tqb tqbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? wtb.h5 : wtb.d6;
        lc9 lc9Var = this.d;
        rtb rtbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    td9Var = new td9(context);
                    td9Var.setTag(-33024);
                    fj5Var = td9Var;
                    break;
                case -4:
                case -1:
                    td9Var = new rw8(context, (byte) 20);
                    if (i == -4) {
                        td9Var.setTag(-33024);
                    }
                    fj5Var = td9Var;
                    break;
                case -3:
                    gfc gfcVar = new gfc(context);
                    gfcVar.a = 0;
                    fj5Var = gfcVar;
                    break;
                case -2:
                    fj5Var = new rw8(context, b);
                    break;
                case 0:
                    if (!z) {
                        fj5Var = new fj5(context, rtbVar);
                        break;
                    } else {
                        fj5Var = new fj5(this.e, wtb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    fj5Var2 = new fj5(this.e, wtb.G6, 17, 15, false, this.x);
                    fj5Var = fj5Var2;
                    break;
                case 2:
                    fj5Var = new o3c(context, rtbVar);
                    break;
                case 3:
                    pqb pqbVar = new pqb(context, rtbVar);
                    pqbVar.setCompactLayout(this.s);
                    fj5Var = pqbVar;
                    break;
                case 4:
                case 9:
                    tqb tqbVar2 = new tqb(context, rtbVar);
                    if (i == 9) {
                        tqbVar2.setDrawCheckRipple(true);
                        tqbVar = tqbVar2;
                        tqbVar.d(wtb.g6, wtb.O6, wtb.P6, wtb.Q6, wtb.R6);
                        tqbVar.setTypeface(ol.o());
                        tqbVar.setHeight(56);
                    } else {
                        tqbVar = tqbVar2;
                    }
                    fj5Var = tqbVar;
                    break;
                case 5:
                case 6:
                    fj5Var = new pt7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    fj5Var = new frb(context, rtbVar);
                    break;
                case 10:
                    ai3 ai3Var = new ai3(context);
                    ai3Var.f = 23;
                    TextView textView = new TextView(context);
                    ai3Var.b = textView;
                    uub.X(textView, wtb.G6, null);
                    np8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((of6.a0 ? 5 : 3) | 16);
                    boolean z2 = of6.a0;
                    ai3Var.addView(textView, sye.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ai3Var.c = textView2;
                    uub.X(textView2, wtb.I6, null);
                    np8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((of6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    ai3Var.addView(textView2, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    ai3Var.d = radioButton;
                    radioButton.setSize(ol.M(20.0f));
                    uub.O(radioButton, wtb.g7, wtb.h7, null);
                    ai3Var.addView(radioButton, sye.d(22, 22.0f, (of6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    ai3Var.b();
                    ai3Var.setHorizontalPadding(21);
                    fj5Var = ai3Var;
                    break;
                case 11:
                case 12:
                    ugc ugcVar = new ugc(context, 6, i != 12 ? 0 : 3, false);
                    ugcVar.setSelfAsSavedMessages(true);
                    fj5Var = ugcVar;
                    break;
                case 13:
                    fj5Var2 = new ugc(6, 0, null, this.e, false, true);
                    fj5Var = fj5Var2;
                    break;
                case 14:
                    fj5Var = new rsa(context, rtbVar);
                    break;
                case 15:
                    fj5Var = new tsa(context, rtbVar);
                    break;
                case 16:
                    fj5Var = new f69(rtbVar, context, this.N != null);
                    break;
                case 17:
                    fj5Var = new e69(context, rtbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new lg0((rtb) null);
                    }
                    view = new m7b(this.e, this.f, i - 18, this.F, this.h);
                    fj5Var = view;
                    break;
                case 24:
                    fj5Var = new hk1(context, rtbVar);
                    break;
                case 25:
                    fj5Var = new ik1(context, rtbVar);
                    break;
                case 26:
                    fj5 fj5Var3 = new fj5(this.e, wtb.G6, 23, 20, 0, false, false, this.x);
                    fj5Var3.setTextSize(20.0f);
                    fj5Var = fj5Var3;
                    break;
                case 27:
                    qfb qfbVar = new qfb(context, rtbVar);
                    qfbVar.d(false, false);
                    fj5Var = qfbVar;
                    break;
                case 28:
                    td9Var = new ifc(context);
                    td9Var.setTag(-33024);
                    fj5Var = td9Var;
                    break;
                case 29:
                    fj5Var = new j51(context, rtbVar);
                    break;
                case ds7.S /* 30 */:
                    fj5Var = new urb(context, rtbVar);
                    break;
                case 31:
                    if (lc9Var != null && lc9Var.g1()) {
                        g95 g95Var = new g95(28, rtbVar, context);
                        g95Var.setNoBackground(true);
                        fj5Var = g95Var;
                        break;
                    } else {
                        fj5Var = new g95(context, rtbVar);
                        break;
                    }
                case 32:
                    fj5Var = new k09(context, null);
                    break;
                case 33:
                    fj5Var = new mh3(context, true);
                    break;
                case 34:
                    kn4 kn4Var = new kn4(context, rtbVar);
                    kn4Var.setIsSingleCell(true);
                    fj5Var = kn4Var;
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
                        ii2 ii2Var = new ii2(this.e, i2, 21, true, this.x);
                        ii2Var.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                        view = ii2Var;
                        fj5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ii2 ii2Var2 = new ii2(this.e, i2, 21, true, this.x);
                    ii2Var2.getCheckBoxRound().b(wtb.V6, wtb.g7, wtb.k7);
                    view = ii2Var2;
                    fj5Var = view;
                case 38:
                    fj5Var = new cn2(context, rtbVar);
                    break;
                case 39:
                case 40:
                    fj5Var = new sqb(context);
                    break;
                case 42:
                    fj5Var = new fj5(this.e, wtb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    fj5Var = new nsb(0, rtbVar, context);
                    break;
                case 44:
                    fj5Var = new q79(context, false);
                    break;
            }
        } else {
            aec H = bec.H(i);
            fj5Var = H != null ? H.d(context, lc9Var, this.f, rtbVar) : new View(context);
        }
        if (N(i)) {
            uub.h(i3, this.P, fj5Var);
        }
        return new vb9(fj5Var);
    }

    @Override // rc9
    public void y(od9 od9Var) {
        R(od9Var, this.O);
        P(od9Var);
    }
}
