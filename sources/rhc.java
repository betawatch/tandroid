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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class rhc extends na {
    public wg0 F;
    public ohc J;
    public ohc K;
    public int L;
    public boolean M;
    public qkc N;
    public boolean O;
    public final ye9 d;
    public final Context e;
    public final int f;
    public final int h;
    public final boolean n;
    public boolean s;
    public qkc w;
    public final ewb x;
    public boolean r = true;
    public final ArrayList y = new ArrayList();
    public final ArrayList E = new ArrayList();
    public boolean G = false;
    public final ArrayList H = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final yd P = new yd(this, 5);

    public rhc(ye9 ye9Var, Context context, int i, int i2, boolean z, qkc qkcVar, ewb ewbVar) {
        this.d = ye9Var;
        this.e = context;
        this.f = i;
        this.h = i2;
        this.n = z;
        this.w = qkcVar;
        this.x = ewbVar;
        O(false);
    }

    public static boolean K(int i) {
        if (i < 10000) {
            return i == 7 || i == 8 || i == 38 || i == 31 || i == -4 || i == 28 || i == 2 || i == -2;
        }
        fgc H = ggc.H(i);
        return H != null && H.g();
    }

    @Override // xe9
    public boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        ggc G = G(zf9Var.b());
        if (i >= 10000) {
            fgc H = ggc.H(i);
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
                ohc ohcVar = (ohc) arrayList.get(i);
                this.N.a(Integer.valueOf(i), new ArrayList(this.E.subList(ohcVar.a, ohcVar.b + 1)));
                this.M = false;
            }
        }
    }

    public final ggc G(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.E;
        if (i < arrayList.size()) {
            return (ggc) arrayList.get(i);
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
            ohc ohcVar = (ohc) arrayList.get(i2);
            if (i >= ohcVar.a && i <= ohcVar.b) {
                return i2;
            }
            i2++;
        }
    }

    public int I(int i) {
        return jwb.w0(i, this.x);
    }

    public final boolean J(int i) {
        ggc G = G(i);
        ggc G2 = G(i + 1);
        return (G == null || G.j || G2 == null || K(G2.a) != K(G.a)) ? false : true;
    }

    public final void L() {
        ohc ohcVar = this.K;
        if (ohcVar != null) {
            ohcVar.b = Math.max(0, this.E.size() - 1);
        }
    }

    public final int M() {
        ohc ohcVar = new ohc();
        this.K = ohcVar;
        ohcVar.a = this.E.size();
        ohc ohcVar2 = this.K;
        ohcVar2.b = -1;
        this.I.add(ohcVar2);
        return r2.size() - 1;
    }

    public final boolean N(int i) {
        if (!this.r) {
            return false;
        }
        ye9 ye9Var = this.d;
        if (ye9Var != null && ye9Var.g1() && ye9Var.getSectionsDrawBackground()) {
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
            case ru7.S /* 30 */:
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
        ye9 ye9Var = this.d;
        if (ye9Var == null || !ye9Var.e0()) {
            Q(z);
        } else {
            ye9Var.post(new cb8((byte) 21, (Object) this, z));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof bwb) {
            ((bwb) view).updateColors();
            Object tag = view.getTag(R.id.theme_generation);
            int i = hxb.b;
            if (N(zf9Var.f) && (!(tag instanceof Integer) || ((Integer) tag).intValue() != i)) {
                view.setBackgroundColor(I(this.n ? jwb.h5 : jwb.d6));
            }
            view.setTag(R.id.theme_generation, Integer.valueOf(i));
        }
    }

    public final void Q(boolean z) {
        ye9 ye9Var = this.d;
        if (ye9Var == null || !ye9Var.e0()) {
            ArrayList arrayList = this.y;
            arrayList.clear();
            ArrayList arrayList2 = this.E;
            arrayList.addAll(arrayList2);
            arrayList2.clear();
            this.J = null;
            this.H.clear();
            this.I.clear();
            qkc qkcVar = this.w;
            if (qkcVar != null) {
                qkcVar.a(arrayList2, this);
                S();
                if (z) {
                    E(arrayList, arrayList2);
                } else {
                    f();
                }
            }
        }
    }

    public final void R(zf9 zf9Var, boolean z) {
        if (zf9Var != null) {
            View view = zf9Var.a;
            int i = zf9Var.f;
            if (i < 10000) {
                if (i != 16) {
                    return;
                }
                ((u89) view).setReorder(z);
            } else {
                fgc H = ggc.H(i);
                if (H != null) {
                    H.a(this.d, view, G(zf9Var.b()));
                }
            }
        }
    }

    public final void S() {
        ye9 ye9Var = this.d;
        if (ye9Var != null) {
            ArrayList arrayList = ye9Var.L2;
            if (arrayList == null) {
                ye9Var.L2 = new ArrayList();
            } else {
                arrayList.clear();
            }
            ArrayList arrayList2 = this.H;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ohc ohcVar = (ohc) obj;
                ye9Var.L2.add(Long.valueOf(am.x2(ohcVar.a, ohcVar.b)));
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
        qkc qkcVar = this.w;
        if (qkcVar != null) {
            qkcVar.a(arrayList2, this);
        }
        S();
    }

    public final void U() {
        ohc ohcVar = this.J;
        if (ohcVar != null) {
            ohcVar.b = Math.max(0, (this.E.size() + (this.G ? 1 : 0)) - 1);
            ohc ohcVar2 = this.J;
            if (ohcVar2.a == ohcVar2.b) {
                this.H.remove(ohcVar2);
            }
            this.J = null;
        }
    }

    public final void V() {
        ohc ohcVar = new ohc();
        this.J = ohcVar;
        ohcVar.a = this.E.size() + (this.G ? 1 : 0);
        ohc ohcVar2 = this.J;
        ohcVar2.b = -1;
        this.H.add(ohcVar2);
    }

    @Override // df9
    public final int b() {
        return this.E.size();
    }

    @Override // df9
    public final int d(int i) {
        ggc G = G(i);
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void t(zf9 zf9Var, int i) {
        String str;
        rtb rtbVar;
        ImageReceiver imageReceiver;
        long j;
        vs5 vs5Var;
        String str2;
        ggc ggcVar;
        long j2;
        boolean z;
        char c;
        long j3;
        CharSequence concat;
        int i2;
        int i3 = this.f;
        ye9 ye9Var = this.d;
        ewb ewbVar = this.x;
        ggc G = G(i);
        ggc G2 = G(i + 1);
        ggc G3 = G(i - 1);
        if (G != null) {
            int i4 = zf9Var.f;
            View view = zf9Var.a;
            boolean J = J(i);
            P(zf9Var);
            if (i4 < 10000) {
                long j4 = 0;
                byte b = 2;
                str = "";
                switch (i4) {
                    case -5:
                        eg9 eg9Var = (eg9) view;
                        if (eg9Var.getChildCount() != (G.c == null ? 0 : 1) || eg9Var.getChildAt(0) != G.c) {
                            eg9Var.removeAllViews();
                            View view2 = G.c;
                            if (view2 != null) {
                                am.E2(view2);
                                eg9Var.addView(G.c, b1f.c(-1.0f, -1));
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
                                am.E2(view3);
                                frameLayout.addView(G.c, (i4 == -1 || i4 == -4) ? b1f.c(G.A, -1) : b1f.c(-2.0f, -2));
                                break;
                            }
                        }
                        break;
                    case -3:
                        nhc nhcVar = (nhc) view;
                        nhcVar.setMinusHeight(G.A);
                        nhcVar.setMinusPadding(h2e.a(G.z, 1));
                        if (nhcVar.getChildCount() != (G.c == null ? 0 : 1) || nhcVar.getChildAt(0) != G.c) {
                            nhcVar.removeAllViews();
                            View view4 = G.c;
                            if (view4 != null) {
                                am.E2(view4);
                                nhcVar.addView(G.c, b1f.c(-1.0f, -1));
                                break;
                            }
                        }
                        break;
                    case 0:
                    case 1:
                    case 26:
                        yk5 yk5Var = (yk5) view;
                        yk5Var.setText(G.m);
                        yk5Var.b(G.g);
                        break;
                    case 2:
                        y5c y5cVar = (y5c) view;
                        int i5 = G.k;
                        if (i5 == 0) {
                            int i6 = G.A;
                            if (i6 != 0) {
                                y5cVar.setEmojiSize(i6);
                            }
                            String charSequence = G.n.toString();
                            String charSequence2 = G.o.toString();
                            y5cVar.getClass();
                            rx6.d0(djc.t0).f2(y5cVar.b, charSequence, charSequence2, "90_90");
                        } else if (G.r) {
                            y5cVar.setEmojiStatic(i5);
                        } else {
                            y5cVar.setEmoji(i5);
                        }
                        boolean isEmpty = TextUtils.isEmpty(G.p);
                        CharSequence charSequence3 = G.m;
                        if (!isEmpty) {
                            y5cVar.a(charSequence3, G.p);
                            break;
                        } else {
                            y5cVar.setText(charSequence3);
                            break;
                        }
                    case 3:
                        btb btbVar = (btb) view;
                        Object obj = G.H;
                        if (obj instanceof TLRPC.Document) {
                            CharSequence charSequence4 = G.m;
                            TLRPC.Document document = (TLRPC.Document) obj;
                            btbVar.y = btbVar.getDefaultImageLeft();
                            btbVar.s = btbVar.c(false);
                            kua kuaVar = btbVar.a;
                            kuaVar.l(charSequence4, false);
                            kuaVar.i(null);
                            io ioVar = btbVar.c;
                            btbVar.S = null;
                            ioVar.c(null, false, true);
                            btbVar.h.setVisibility(8);
                            ioVar.setVisibility(8);
                            btbVar.d.setVisibility(8);
                            ca9 ca9Var = btbVar.e;
                            ca9Var.setVisibility(8);
                            ca9Var.setPadding(0, am.M(7.0f), 0, 0);
                            btbVar.r = J;
                            btbVar.setWillNotDraw(!J);
                            Switch r0 = btbVar.f;
                            if (r0 != null) {
                                r0.setVisibility(8);
                            }
                            btbVar.setValueSticker(document);
                        } else if (obj instanceof String) {
                            CharSequence charSequence5 = G.m;
                            String str3 = (String) obj;
                            btbVar.y = btbVar.getDefaultImageLeft();
                            btbVar.s = btbVar.c(false);
                            kua kuaVar2 = btbVar.a;
                            kuaVar2.l(charSequence5, false);
                            kuaVar2.i(null);
                            io ioVar2 = btbVar.c;
                            btbVar.S = null;
                            ioVar2.c(null, false, true);
                            btbVar.h.setVisibility(8);
                            ioVar2.setVisibility(8);
                            btbVar.d.setVisibility(8);
                            ca9 ca9Var2 = btbVar.e;
                            ca9Var2.setVisibility(8);
                            ca9Var2.setPadding(0, am.M(7.0f), 0, 0);
                            btbVar.r = J;
                            btbVar.setWillNotDraw(!J);
                            Switch r02 = btbVar.f;
                            if (r02 != null) {
                                r02.setVisibility(8);
                            }
                            btbVar.setValueSticker(str3);
                        } else {
                            boolean isEmpty2 = TextUtils.isEmpty(G.o);
                            Object obj2 = G.H;
                            if (isEmpty2) {
                                if (obj2 instanceof Drawable) {
                                    btbVar.p(G.m, (Drawable) obj2, J);
                                } else {
                                    int i7 = G.k;
                                    CharSequence charSequence6 = G.m;
                                    if (i7 == 0) {
                                        btbVar.k(charSequence6, J);
                                    } else {
                                        btbVar.o(i7, charSequence6, J);
                                    }
                                }
                            } else if (obj2 instanceof Drawable) {
                                btbVar.t(G.m, G.o, (Drawable) obj2, J);
                            } else {
                                int i8 = G.k;
                                CharSequence charSequence7 = G.m;
                                CharSequence charSequence8 = G.o;
                                if (i8 == 0) {
                                    btbVar.q(charSequence7, charSequence8, false, J);
                                } else {
                                    btbVar.u(charSequence7, charSequence8, false, i8, J);
                                }
                            }
                        }
                        if (G.r) {
                            int i9 = jwb.q6;
                            btbVar.g(i9, i9);
                        } else if (G.s) {
                            btbVar.g(jwb.q7, jwb.p7);
                        } else {
                            btbVar.g(jwb.m6, jwb.G6);
                        }
                        btbVar.h(45, G.u, true);
                        btbVar.i(G.g, true);
                        break;
                    case 4:
                    case 9:
                        ftb ftbVar = (ftb) view;
                        if (ftbVar.b == G.d) {
                            ftbVar.setChecked(G.e);
                        }
                        ftbVar.e(null, G.g);
                        ftbVar.f(G.m, G.e, J);
                        ftbVar.b = G.d;
                        if (i4 == 9) {
                            hxb.h(G.e ? jwb.f6 : jwb.e6, null, view);
                            break;
                        }
                        break;
                    case 5:
                        cw7 cw7Var = (cw7) view;
                        CharSequence charSequence9 = G.n;
                        cw7Var.b(G.m, G.n, 0, G.e, 0, charSequence9 != null && charSequence9.toString().contains("\n"), J, false);
                        break;
                    case 6:
                        ((cw7) view).b(G.m, G.n, 0, G.e, 0, false, J, false);
                        break;
                    case 7:
                    case 8:
                    case 38:
                        if (i4 == 7 || i4 == 8) {
                            rtb rtbVar2 = (rtb) view;
                            if (TextUtils.isEmpty(G.m)) {
                                rtbVar2.setFixedSize(i4 == 8 ? ru7.w3 : 12);
                                rtbVar2.setText("");
                            } else {
                                rtbVar2.setFixedSize(0);
                                rtbVar2.setText(G.m);
                            }
                            if (G.r) {
                                rtbVar2.setTextGravity(17);
                                rtbVar2.getTextView().setWidth(Math.min(xl5.a(rtbVar2.getText(), rtbVar2.getTextView().getPaint()), am.q.x - am.M(60.0f)));
                                rtbVar2.getTextView().setPadding(0, am.M(17.0f), 0, am.M(17.0f));
                                rtbVar = rtbVar2;
                            } else {
                                rtbVar2.setTextGravity(8388611);
                                rtbVar2.getTextView().setMinWidth(0);
                                rtbVar2.getTextView().setMaxWidth(am.q.x);
                                rtbVar2.getTextView().setPadding(0, am.M(10.0f), 0, am.M(17.0f));
                                rtbVar = rtbVar2;
                            }
                        } else if (i4 == 38) {
                            ln2 ln2Var = (ln2) view;
                            CharSequence charSequence10 = G.p;
                            boolean z2 = G.f;
                            ln2Var.a.setText(charSequence10);
                            View view5 = ln2Var.b;
                            view5.animate().cancel();
                            view5.animate().rotation(z2 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r63.h).start();
                            if (G.r) {
                                ln2Var.setColor(jwb.q6);
                                rtbVar = ln2Var;
                            } else if (G.s) {
                                ln2Var.setColor(jwb.p7);
                                rtbVar = ln2Var;
                            } else {
                                ln2Var.setColor(jwb.G6);
                                rtbVar = ln2Var;
                            }
                        } else {
                            rtbVar = null;
                        }
                        boolean z3 = (G3 == null || K(G3.a)) ? false : true;
                        boolean z4 = (G2 == null || K(G2.a)) ? false : true;
                        if (!ye9Var.g1()) {
                            Drawable W0 = jwb.W0(this.e, z3 ? z4 ? R.drawable.greydivider : R.drawable.greydivider_bottom : z4 ? R.drawable.greydivider_top : R.drawable.field_carret_empty, jwb.w0(jwb.b7, ewbVar));
                            if (!this.n) {
                                rtbVar.setBackground(W0);
                                break;
                            } else {
                                int i10 = jwb.i5;
                                rtbVar.setBackground(new LayerDrawable(new Drawable[]{I(i10) == jwb.w0(i10, ewbVar) ? new qhc(i10, ewbVar) : new ColorDrawable(I(i10)), W0}));
                                break;
                            }
                        } else {
                            rtbVar.setBackground(null);
                            break;
                        }
                        break;
                    case 10:
                        li3 li3Var = (li3) view;
                        int i11 = li3Var.a;
                        TextView textView = li3Var.b;
                        TextView textView2 = li3Var.c;
                        RadioButton radioButton = li3Var.d;
                        if (i11 == G.d) {
                            radioButton.a(G.e, true);
                            li3Var.a(G.g, true);
                        } else {
                            li3Var.a(G.g, false);
                        }
                        boolean isEmpty3 = TextUtils.isEmpty(G.o);
                        CharSequence charSequence11 = G.m;
                        if (isEmpty3) {
                            boolean z5 = G.e;
                            textView2.setVisibility(8);
                            textView.setText(charSequence11);
                            radioButton.a(z5, false);
                            li3Var.e = J;
                            li3Var.b();
                            li3Var.setWillNotDraw(!J);
                        } else {
                            CharSequence charSequence12 = G.o;
                            boolean z6 = G.e;
                            textView2.setVisibility(0);
                            textView2.setText(charSequence12);
                            textView.setText(charSequence11);
                            radioButton.a(z6, false);
                            li3Var.e = J;
                            li3Var.b();
                            li3Var.setWillNotDraw(!J);
                        }
                        li3Var.a = G.d;
                        break;
                    case 11:
                    case 12:
                        ajc ajcVar = (ajc) view;
                        ajcVar.g(i3, G, J);
                        if (i4 == 12) {
                            ajcVar.c(G.e, false);
                            break;
                        }
                        break;
                    case 13:
                        ajc ajcVar2 = (ajc) view;
                        ajcVar2.g(i3, G, J);
                        CharSequence charSequence13 = G.o;
                        ajcVar2.setQuery(charSequence13 == null ? null : charSequence13.toString().toLowerCase());
                        ajcVar2.setAddButtonVisible(!G.e);
                        ajcVar2.setCloseIcon(G.E);
                        break;
                    case 14:
                        eva evaVar = (eva) view;
                        evaVar.b(G.A, null, G.q);
                        evaVar.setMinAllowedIndex((int) G.C);
                        evaVar.setCallback(new cyb(G, (byte) 6));
                        break;
                    case 15:
                        gva gvaVar = (gva) view;
                        gvaVar.d(G.A, (fva) G.H, G.D);
                        gvaVar.setMinValueAllowed((int) G.C);
                        break;
                    case 16:
                        u89 u89Var = (u89) view;
                        u89Var.d.a(G.e, false);
                        u89Var.setReorder(this.O);
                        Object obj3 = G.H;
                        if (obj3 instanceof y89) {
                            u89Var.a((y89) obj3, null, J);
                            break;
                        }
                        break;
                    case 17:
                        t89 t89Var = (t89) view;
                        t89Var.e.a(G.e, false);
                        Object obj4 = G.H;
                        if (obj4 instanceof y89) {
                            y89 y89Var = (y89) obj4;
                            zc0 zc0Var = t89Var.a;
                            int[] iArr = t89Var.r;
                            TextView textView3 = t89Var.d;
                            ImageReceiver imageReceiver2 = t89Var.b;
                            int i12 = djc.t0;
                            t89Var.c.setText(li7.s1(i12).A1(djc.h(i12).e(), false));
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            ca7 ca7Var = y89Var.e;
                            if (ca7Var != null) {
                                spannableStringBuilder.append(ay3.m(ca7Var.v, textView3.getPaint().getFontMetricsInt(), false, null, 0));
                            }
                            if (y89Var.a() > 1) {
                                spannableStringBuilder.append((CharSequence) "  ");
                                int M = am.q.x - am.M(80.0f);
                                int a = y89Var.a() - 1;
                                int i13 = t0.d;
                                SpannableString spannableString = new SpannableString("+");
                                t0 t0Var = new t0(a);
                                iArr[0] = (int) (t0Var.c.c + am.M(10.0f));
                                spannableString.setSpan(t0Var, 0, spannableString.length(), 33);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(TextUtils.ellipsize(spannableStringBuilder, textView3.getPaint(), (M * 1.5f) - iArr[0], TextUtils.TruncateAt.END));
                                if (spannableStringBuilder2.length() > 0 && spannableStringBuilder2.charAt(spannableStringBuilder2.length() - 1) == 8230) {
                                    spannableStringBuilder2.append((CharSequence) "  ");
                                }
                                spannableStringBuilder2.append((CharSequence) spannableString);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            textView3.setText(spannableStringBuilder);
                            TLRPC.MessageMedia n1 = ca7.n1(y89Var.e);
                            if (n1 != null) {
                                TLRPC.Photo photo = n1.photo;
                                if (photo != null) {
                                    TLRPC.PhotoSize x = gf4.x(photo.sizes, am.M(36.0f), true, null, true);
                                    vs5 f = vs5.f(x, n1.photo);
                                    ca7 ca7Var2 = y89Var.e;
                                    imageReceiver2.c0(f, "36_36", ca7Var2.I1, x == null ? 0L : x.size, null, ca7Var2, 0);
                                    imageReceiver2.q0(am.M(6.0f));
                                } else {
                                    ImageReceiver imageReceiver3 = imageReceiver2;
                                    TLRPC.Document document2 = n1.document;
                                    imageReceiver = imageReceiver3;
                                    if (document2 != null) {
                                        TLRPC.PhotoSize x2 = gf4.x(document2.thumbs, am.M(36.0f), true, null, true);
                                        TLRPC.Document document3 = n1.document;
                                        if (x2 == null) {
                                            vs5 b2 = vs5.b(document3);
                                            j = n1.document.size;
                                            str2 = "g";
                                            vs5Var = b2;
                                        } else {
                                            vs5 f2 = vs5.f(x2, document3);
                                            j = x2.size;
                                            vs5Var = f2;
                                            str2 = "36_36";
                                        }
                                        long j5 = j;
                                        ca7 ca7Var3 = y89Var.e;
                                        imageReceiver3.c0(vs5Var, str2, ca7Var3.I1, j5, null, ca7Var3, 0);
                                        imageReceiver3.q0(am.M(6.0f));
                                    }
                                }
                                t89Var.s = J;
                                t89Var.invalidate();
                                break;
                            } else {
                                imageReceiver = imageReceiver2;
                            }
                            zc0Var.q(djc.h(i12).f());
                            imageReceiver.U(djc.h(i12).f(), zc0Var, null);
                            imageReceiver.q0(am.M(56.0f));
                            t89Var.s = J;
                            t89Var.invalidate();
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        aab aabVar = (aab) view;
                        int i14 = G.A;
                        o9b o9bVar = (o9b) G.H;
                        fq1 fq1Var = new fq1(this, G, b);
                        aabVar.y = i14;
                        aabVar.E = fq1Var;
                        aabVar.e(o9bVar, false);
                        break;
                    case 24:
                        ((qk1) view).set((pk1) G.H);
                        break;
                    case 25:
                        rk1 rk1Var = (rk1) view;
                        TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction = (TL_stats.BroadcastRevenueTransaction) G.H;
                        zm zmVar = rk1Var.b;
                        ewb ewbVar2 = rk1Var.a;
                        TextView textView4 = rk1Var.c;
                        TextView textView5 = rk1Var.d;
                        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal) {
                            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
                            textView4.setText(jh6.M0(2131748082, null));
                            if (tL_broadcastRevenueTransactionWithdrawal.pending) {
                                textView5.setText(jh6.M0(2131748085, null));
                                z = false;
                                ggcVar = G;
                            } else {
                                z = tL_broadcastRevenueTransactionWithdrawal.failed;
                                ggcVar = G;
                                textView5.setText(jh6.Q(tL_broadcastRevenueTransactionWithdrawal.date).concat(z ? " — ".concat(jh6.M0(2131748086, null)) : ""));
                            }
                            j2 = tL_broadcastRevenueTransactionWithdrawal.amount;
                            c = 65535;
                        } else {
                            ggcVar = G;
                            if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds)) {
                                if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund) {
                                    textView4.setText(jh6.M0(2131748083, null));
                                    textView5.setText(jh6.Q(r4.from_date));
                                    j2 = ((TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction).amount;
                                }
                                G = ggcVar;
                                break;
                            } else {
                                textView4.setText(jh6.M0(2131748084, null));
                                textView5.setText(jh6.Q(r4.from_date) + " - " + jh6.Q(r4.to_date));
                                j2 = ((TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction).amount;
                            }
                            z = false;
                            c = 1;
                        }
                        hxb.X(textView5, z ? jwb.p7 : jwb.y6, ewbVar2);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                        spannableStringBuilder3.append((CharSequence) (c < 0 ? "-" : "+"));
                        spannableStringBuilder3.append((CharSequence) "TON ");
                        spannableStringBuilder3.append((CharSequence) rk1Var.e.format(Math.abs(j2) / 1.0E9d));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder3, ".");
                        if (indexOf >= 0) {
                            spannableStringBuilder3.setSpan(new RelativeSizeSpan(1.15f), 0, indexOf + 1, 33);
                        }
                        zmVar.setText(sk1.L(spannableStringBuilder3, zmVar.getPaint(), 1.1f, am.M(0.33f), false));
                        hxb.X(zmVar, c < 0 ? jwb.q7 : jwb.l8, ewbVar2);
                        rk1Var.f = J;
                        rk1Var.setWillNotDraw(!J);
                        G = ggcVar;
                    case 27:
                        dib dibVar = (dib) view;
                        long j6 = dibVar.y;
                        Object obj5 = G.H;
                        if (!(obj5 instanceof TLRPC.User)) {
                            if (obj5 instanceof TLRPC.Chat) {
                                j3 = -((TLRPC.Chat) obj5).id;
                            }
                            boolean z7 = j6 != j4;
                            dibVar.d(false, true);
                            dibVar.set(G.H);
                            dibVar.f.setVisibility(8);
                            dibVar.h.setVisibility(0);
                            dibVar.c(G.e, z7);
                            dibVar.setDivider(J);
                            break;
                        } else {
                            j3 = ((TLRPC.User) obj5).id;
                        }
                        j4 = j3;
                        if (j6 != j4) {
                        }
                        dibVar.d(false, true);
                        dibVar.set(G.H);
                        dibVar.f.setVisibility(8);
                        dibVar.h.setVisibility(0);
                        dibVar.c(G.e, z7);
                        dibVar.setDivider(J);
                    case 28:
                        if (G.t) {
                            hxb.q(view);
                            view.setBackgroundColor(0);
                        } else if (G.k != 0) {
                            hxb.q(view);
                            view.setBackgroundColor(G.k);
                        }
                        view.setId(G.d);
                        ((phc) view).setHeight(G.A);
                        break;
                    case 29:
                        u51 u51Var = (u51) view;
                        Object obj6 = G.H;
                        if (obj6 instanceof v51) {
                            kua kuaVar3 = u51Var.c;
                            xxa xxaVar = u51Var.b;
                            u51Var.e = J;
                            TL_account.TL_businessChatLink tL_businessChatLink = ((v51) obj6).a;
                            u51Var.f = tL_businessChatLink;
                            boolean isEmpty4 = TextUtils.isEmpty(tL_businessChatLink.title);
                            kua kuaVar4 = u51Var.a;
                            TL_account.TL_businessChatLink tL_businessChatLink2 = u51Var.f;
                            if (isEmpty4) {
                                String str4 = tL_businessChatLink2.link;
                                a61[] a61VarArr = a61.e;
                                if (str4.startsWith("https://")) {
                                    str4 = str4.substring(8);
                                }
                                kuaVar4.l(str4, false);
                            } else {
                                kuaVar4.l(tL_businessChatLink2.title, false);
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(u51Var.f.message);
                            TL_account.TL_businessChatLink tL_businessChatLink3 = u51Var.f;
                            rx6.h(tL_businessChatLink3.entities, tL_businessChatLink3.message, spannableStringBuilder4, -1);
                            CharSequence m = ay3.m(spannableStringBuilder4, xxaVar.getPaint().getFontMetricsInt(), false, null, 0);
                            ca7.D5(m, u51Var.f.entities, xxaVar.getPaint().getFontMetricsInt(), false);
                            xxaVar.setText(m);
                            int i15 = u51Var.f.views;
                            if (i15 == 0) {
                                kuaVar3.l(jh6.a0(null, null, 2131747889, new Object[0]), false);
                            } else {
                                kuaVar3.l(jh6.G(i15, "Clicks", new Object[0]), false);
                            }
                            kuaVar3.requestLayout();
                            u51Var.invalidate();
                            break;
                        }
                        break;
                    case ru7.S /* 30 */:
                        gub gubVar = (gub) view;
                        CharSequence charSequence14 = G.m;
                        int i16 = G.k;
                        gubVar.b.l(charSequence14, false);
                        gubVar.a.setImageResource(i16);
                        gubVar.setDivider(J);
                        hxb.h(jwb.h5, this.P, gubVar);
                        break;
                    case 31:
                        ab5 ab5Var = (ab5) view;
                        if (!TextUtils.equals(ab5Var.getText(), G.m)) {
                            ab5Var.b(G.m, G.n, G.E);
                            break;
                        } else {
                            ab5Var.a(G.n, G.E);
                            break;
                        }
                    case 32:
                        b39 b39Var = (b39) view;
                        Object obj7 = G.H;
                        if (G.r && (obj7 instanceof TLRPC.User) && (i2 = ((TLRPC.User) obj7).bot_active_users) != 0) {
                            if (i2 != 0) {
                                concat = jh6.H(' ', "BotUsers", i2);
                                if (!(obj7 instanceof TLRPC.Chat)) {
                                }
                                String str5 = str;
                                boolean z8 = G.u;
                                Object obj8 = G.I;
                                if (obj8 instanceof xkc) {
                                }
                                b39Var.C0 = z8;
                                b39Var.D0 = r11;
                                b39Var.setRectangularAvatar(G.s);
                                CharSequence charSequence15 = G.n;
                                b39Var.x(obj7, null, str5, charSequence15 == null ? charSequence15 : concat, false, false);
                                b39Var.w(G.e, false);
                                b39Var.M = J;
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str52 = str;
                            boolean z82 = G.u;
                            Object obj82 = G.I;
                            if (obj82 instanceof xkc) {
                            }
                            b39Var.C0 = z82;
                            b39Var.D0 = r11;
                            b39Var.setRectangularAvatar(G.s);
                            CharSequence charSequence152 = G.n;
                            b39Var.x(obj7, null, str52, charSequence152 == null ? charSequence152 : concat, false, false);
                            b39Var.w(G.e, false);
                            b39Var.M = J;
                        } else {
                            if (G.J) {
                                String p = obj7 instanceof TLRPC.User ? rjc.p((TLRPC.User) obj7) : obj7 instanceof TLRPC.Chat ? ve2.K((TLRPC.Chat) obj7, false) : null;
                                if (p != null) {
                                    concat = "@".concat(p);
                                    if (!(obj7 instanceof TLRPC.Chat)) {
                                        TLRPC.Chat chat = (TLRPC.Chat) obj7;
                                        if (chat.participants_count != 0) {
                                            String H = (!ve2.T(chat) || chat.megagroup) ? jh6.H(' ', "Members", chat.participants_count) : jh6.H(' ', "Subscribers", chat.participants_count);
                                            concat = !TextUtils.isEmpty(concat) ? TextUtils.concat(concat, ", ", H) : H;
                                        }
                                        str = chat.title;
                                    } else if (obj7 instanceof TLRPC.User) {
                                        str = rjc.r((TLRPC.User) obj7);
                                    }
                                    String str522 = str;
                                    boolean z822 = G.u;
                                    Object obj822 = G.I;
                                    xkc xkcVar = obj822 instanceof xkc ? (xkc) obj822 : null;
                                    b39Var.C0 = z822;
                                    b39Var.D0 = xkcVar;
                                    b39Var.setRectangularAvatar(G.s);
                                    CharSequence charSequence1522 = G.n;
                                    b39Var.x(obj7, null, str522, charSequence1522 == null ? charSequence1522 : concat, false, false);
                                    b39Var.w(G.e, false);
                                    b39Var.M = J;
                                    break;
                                }
                            }
                            concat = "";
                            if (!(obj7 instanceof TLRPC.Chat)) {
                            }
                            String str5222 = str;
                            boolean z8222 = G.u;
                            Object obj8222 = G.I;
                            if (obj8222 instanceof xkc) {
                            }
                            b39Var.C0 = z8222;
                            b39Var.D0 = xkcVar;
                            b39Var.setRectangularAvatar(G.s);
                            CharSequence charSequence15222 = G.n;
                            b39Var.x(obj7, null, str5222, charSequence15222 == null ? charSequence15222 : concat, false, false);
                            b39Var.w(G.e, false);
                            b39Var.M = J;
                        }
                        break;
                    case 33:
                        xh3 xh3Var = (xh3) view;
                        Object obj9 = G.H;
                        ca7 ca7Var4 = obj9 instanceof ca7 ? (ca7) obj9 : null;
                        xh3Var.s2 = J;
                        if (ca7Var4 != null) {
                            xh3Var.d0(ca7.B0(ca7Var4.k), ca7Var4, ca7Var4.k.date, false, false);
                            break;
                        } else {
                            xh3Var.d0(0L, null, 0, false, false);
                            break;
                        }
                    case 34:
                        ((ao4) view).setViewType(G.A);
                        break;
                    case 35:
                    case 36:
                    case 41:
                        ri2 ri2Var = (ri2) view;
                        ri2Var.setPad(G.i);
                        ri2Var.e(G.m, "", G.e, J, ri2Var.a == G.d);
                        ri2Var.a = G.d;
                        ri2Var.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 36 || i4 == 41) {
                            boolean z9 = G.f;
                            CharSequence charSequence16 = G.p;
                            View.OnClickListener onClickListener = G.E;
                            qi2 qi2Var = ri2Var.w;
                            if (qi2Var != null) {
                                io ioVar3 = (io) qi2Var.c;
                                ioVar3.a();
                                ioVar3.setText(charSequence16);
                                View view6 = qi2Var.d;
                                view6.animate().cancel();
                                view6.animate().rotation(z9 ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r63.h).start();
                                if (onClickListener != null) {
                                    qi2Var.setOnClickListener(onClickListener);
                                    break;
                                }
                            }
                        }
                        break;
                    case 37:
                        ri2 ri2Var2 = (ri2) view;
                        ri2Var2.setPad(G.i);
                        ri2Var2.setUserOrChat((TLObject) G.H);
                        ri2Var2.c(G.e, ri2Var2.a == G.d);
                        ri2Var2.a = G.d;
                        ri2Var2.setNeedDivider(J);
                        break;
                    case 39:
                    case 40:
                        etb etbVar = (etb) view;
                        etbVar.d(G.m.toString(), G.e, J, etbVar.a == G.d);
                        etbVar.getCheckBox().setDrawIconType(G.A);
                        Switch checkBox = etbVar.getCheckBox();
                        int i17 = G.A == 0 ? jwb.M6 : jwb.r7;
                        int i18 = jwb.N6;
                        int i19 = jwb.d6;
                        checkBox.d(i17, i18, i19, i19);
                        etbVar.a = G.d;
                        etbVar.setIcon(G.u ? R.drawable.permission_locked : 0);
                        if (i4 == 40) {
                            if (!TextUtils.isEmpty(G.p)) {
                                etbVar.a(new nqb((Object) G, (Object) etbVar, (byte) 28), G.p.toString(), G.f);
                                break;
                            } else {
                                LinearLayout linearLayout = etbVar.f;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                    break;
                                }
                            }
                        }
                        break;
                    case 42:
                        yk5 yk5Var2 = (yk5) view;
                        yk5Var2.c(G.p, yk5Var2.a == G.d);
                        yk5Var2.a = G.d;
                        break;
                    case 43:
                        avb avbVar = (avb) view;
                        avbVar.getValueBackupImageView().setImageDrawable(null);
                        CharSequence charSequence17 = G.m;
                        if (charSequence17 != null) {
                            CharSequence charSequence18 = G.n;
                            if (charSequence18 != null) {
                                avbVar.c(charSequence17, charSequence18, false, J);
                            } else {
                                avbVar.b(charSequence17, J);
                            }
                        }
                        avbVar.setIcon(G.k);
                        break;
                    case 44:
                        ((fa9) view).b(G.m.toString(), G.o.toString(), J, G.e);
                        break;
                }
            } else {
                fgc H2 = ggc.H(i4);
                if (H2 != null) {
                    H2.b(zf9Var.a, G, J, this, ye9Var instanceof whc ? (whc) ye9Var : null);
                }
            }
            xkc xkcVar2 = G.G;
            if (xkcVar2 != null) {
                xkcVar2.a(view);
            }
        }
    }

    @Override // df9
    public zf9 x(ViewGroup viewGroup, int i) {
        View eg9Var;
        View yk5Var;
        View yk5Var2;
        ftb ftbVar;
        View view;
        int i2;
        boolean z = this.n;
        int i3 = z ? jwb.h5 : jwb.d6;
        ye9 ye9Var = this.d;
        ewb ewbVar = this.x;
        Context context = this.e;
        if (i < 10000) {
            byte b = 21;
            int i4 = 8;
            switch (i) {
                case -5:
                    eg9Var = new eg9(context);
                    eg9Var.setTag(-33024);
                    yk5Var = eg9Var;
                    break;
                case -4:
                case -1:
                    eg9Var = new dz8(context, (byte) 20);
                    if (i == -4) {
                        eg9Var.setTag(-33024);
                    }
                    yk5Var = eg9Var;
                    break;
                case -3:
                    nhc nhcVar = new nhc(context);
                    nhcVar.a = 0;
                    yk5Var = nhcVar;
                    break;
                case -2:
                    yk5Var = new dz8(context, b);
                    break;
                case 0:
                    if (!z) {
                        yk5Var = new yk5(context, ewbVar);
                        break;
                    } else {
                        yk5Var = new yk5(this.e, jwb.L6, 21, 15, 0, false, false, this.x);
                        break;
                    }
                case 1:
                    yk5Var2 = new yk5(this.e, jwb.G6, 17, 15, false, this.x);
                    yk5Var = yk5Var2;
                    break;
                case 2:
                    yk5Var = new y5c(context, ewbVar);
                    break;
                case 3:
                    btb btbVar = new btb(context, ewbVar);
                    btbVar.setCompactLayout(this.s);
                    yk5Var = btbVar;
                    break;
                case 4:
                case 9:
                    ftb ftbVar2 = new ftb(context, ewbVar);
                    if (i == 9) {
                        ftbVar2.setDrawCheckRipple(true);
                        ftbVar = ftbVar2;
                        ftbVar.d(jwb.g6, jwb.O6, jwb.P6, jwb.Q6, jwb.R6);
                        ftbVar.setTypeface(am.o());
                        ftbVar.setHeight(56);
                    } else {
                        ftbVar = ftbVar2;
                    }
                    yk5Var = ftbVar;
                    break;
                case 5:
                case 6:
                    yk5Var = new cw7(this.e, 21, 60, i == 6, this.x);
                    break;
                case 7:
                case 8:
                default:
                    yk5Var = new rtb(context, ewbVar);
                    break;
                case 10:
                    li3 li3Var = new li3(context);
                    li3Var.f = 23;
                    TextView textView = new TextView(context);
                    li3Var.b = textView;
                    hxb.X(textView, jwb.G6, null);
                    zr8.w(textView, 1, 16.0f, 1, 1);
                    textView.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView.setEllipsize(truncateAt);
                    textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                    boolean z2 = jh6.a0;
                    li3Var.addView(textView, b1f.d(-1, -1.0f, (z2 ? 5 : 3) | 48, z2 ? 61.0f : 23.0f, 0.0f, z2 ? 23.0f : 61.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    li3Var.c = textView2;
                    hxb.X(textView2, jwb.I6, null);
                    zr8.w(textView2, 1, 16.0f, 1, 1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(truncateAt);
                    textView2.setGravity((jh6.a0 ? 3 : 5) | 16);
                    textView2.setVisibility(8);
                    li3Var.addView(textView2, b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 48, 23.0f, 0.0f, 23.0f, 0.0f));
                    RadioButton radioButton = new RadioButton(context);
                    li3Var.d = radioButton;
                    radioButton.setSize(am.M(20.0f));
                    hxb.O(radioButton, jwb.g7, jwb.h7, null);
                    li3Var.addView(radioButton, b1f.d(22, 22.0f, (jh6.a0 ? 3 : 5) | 48, 20.0f, 15.0f, 20.0f, 0.0f));
                    li3Var.b();
                    li3Var.setHorizontalPadding(21);
                    yk5Var = li3Var;
                    break;
                case 11:
                case 12:
                    ajc ajcVar = new ajc(context, 6, i != 12 ? 0 : 3, false);
                    ajcVar.setSelfAsSavedMessages(true);
                    yk5Var = ajcVar;
                    break;
                case 13:
                    yk5Var2 = new ajc(6, 0, null, this.e, false, true);
                    yk5Var = yk5Var2;
                    break;
                case 14:
                    yk5Var = new eva(context, ewbVar);
                    break;
                case 15:
                    yk5Var = new gva(context, ewbVar);
                    break;
                case 16:
                    yk5Var = new u89(ewbVar, context, this.N != null);
                    break;
                case 17:
                    yk5Var = new t89(context, ewbVar);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    if (this.F == null) {
                        this.F = new wg0((ewb) null);
                    }
                    view = new aab(this.e, this.f, i - 18, this.F, this.h);
                    yk5Var = view;
                    break;
                case 24:
                    yk5Var = new qk1(context, ewbVar);
                    break;
                case 25:
                    yk5Var = new rk1(context, ewbVar);
                    break;
                case 26:
                    yk5 yk5Var3 = new yk5(this.e, jwb.G6, 23, 20, 0, false, false, this.x);
                    yk5Var3.setTextSize(20.0f);
                    yk5Var = yk5Var3;
                    break;
                case 27:
                    dib dibVar = new dib(context, ewbVar);
                    dibVar.d(false, false);
                    yk5Var = dibVar;
                    break;
                case 28:
                    eg9Var = new phc(context);
                    eg9Var.setTag(-33024);
                    yk5Var = eg9Var;
                    break;
                case 29:
                    yk5Var = new u51(context, ewbVar);
                    break;
                case ru7.S /* 30 */:
                    yk5Var = new gub(context, ewbVar);
                    break;
                case 31:
                    if (ye9Var != null && ye9Var.g1()) {
                        ab5 ab5Var = new ab5(28, ewbVar, context);
                        ab5Var.setNoBackground(true);
                        yk5Var = ab5Var;
                        break;
                    } else {
                        yk5Var = new ab5(context, ewbVar);
                        break;
                    }
                case 32:
                    yk5Var = new b39(context, null);
                    break;
                case 33:
                    yk5Var = new xh3(context, true);
                    break;
                case 34:
                    ao4 ao4Var = new ao4(context, ewbVar);
                    ao4Var.setIsSingleCell(true);
                    yk5Var = ao4Var;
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
                        ri2 ri2Var = new ri2(this.e, i2, 21, true, this.x);
                        ri2Var.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                        view = ri2Var;
                        yk5Var = view;
                        break;
                    } else {
                        i4 = 4;
                    }
                    i2 = i4;
                    ri2 ri2Var2 = new ri2(this.e, i2, 21, true, this.x);
                    ri2Var2.getCheckBoxRound().b(jwb.V6, jwb.g7, jwb.k7);
                    view = ri2Var2;
                    yk5Var = view;
                case 38:
                    yk5Var = new ln2(context, ewbVar);
                    break;
                case 39:
                case 40:
                    yk5Var = new etb(context);
                    break;
                case 42:
                    yk5Var = new yk5(this.e, jwb.L6, 21, 15, 0, false, true, this.x);
                    break;
                case 43:
                    yk5Var = new avb(0, ewbVar, context);
                    break;
                case 44:
                    yk5Var = new fa9(context, false);
                    break;
            }
        } else {
            fgc H = ggc.H(i);
            yk5Var = H != null ? H.d(context, ye9Var, this.f, ewbVar) : new View(context);
        }
        if (N(i)) {
            hxb.h(i3, this.P, yk5Var);
        }
        return new ie9(yk5Var);
    }

    @Override // df9
    public void y(zf9 zf9Var) {
        R(zf9Var, this.O);
        P(zf9Var);
    }
}
